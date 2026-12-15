// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kx8 {
    public static final kx8 a = new kx8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = y54.a;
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
        ArrayList arrayList3 = new ArrayList(go2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            mk5 mk5Var = new mk5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                bbd.f("Null processName");
                return null;
            }
            mk5Var.e = str2;
            mk5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (mk5Var.d | 1);
            mk5Var.b = runningAppProcessInfo.importance;
            mk5Var.d = (byte) (b | 2);
            mk5Var.c = gy5.a(str2, str);
            mk5Var.d = (byte) (mk5Var.d | 4);
            arrayList3.add(mk5Var.a());
        }
        return arrayList3;
    }

    public final h23 b(Context context) {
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
            if (((ma0) ((h23) obj)).b == myPid) {
                break;
            }
        }
        h23 h23Var = (h23) obj;
        if (h23Var != null) {
            return h23Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        mk5 mk5Var = new mk5();
        mk5Var.e = str;
        mk5Var.a = myPid;
        byte b = (byte) (mk5Var.d | 1);
        mk5Var.b = 0;
        mk5Var.c = false;
        mk5Var.d = (byte) (((byte) (b | 2)) | 4);
        return mk5Var.a();
    }
}
