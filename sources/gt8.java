// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gt8 {
    public static final gt8 a = new gt8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = f44.a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (((ActivityManager.RunningAppProcessInfo) obj2).uid == i) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(xm2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            zg5 zg5Var = new zg5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                u5d.j("Null processName");
                return null;
            }
            zg5Var.e = str2;
            zg5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (zg5Var.d | 1);
            zg5Var.b = runningAppProcessInfo.importance;
            zg5Var.d = (byte) (b | 2);
            zg5Var.c = uu5.a(str2, str);
            zg5Var.d = (byte) (zg5Var.d | 4);
            arrayList3.add(zg5Var.a());
        }
        return arrayList3;
    }

    public final u03 b(Context context) {
        Object obj;
        String str;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList a2 = a(context);
        int size = a2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = a2.get(i);
            i++;
            if (((n90) ((u03) obj)).b == myPid) {
                break;
            }
        }
        u03 u03Var = (u03) obj;
        if (u03Var != null) {
            return u03Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        zg5 zg5Var = new zg5();
        zg5Var.e = str;
        zg5Var.a = myPid;
        byte b = (byte) (zg5Var.d | 1);
        zg5Var.b = 0;
        zg5Var.c = false;
        zg5Var.d = (byte) (((byte) (b | 2)) | 4);
        return zg5Var.a();
    }
}
