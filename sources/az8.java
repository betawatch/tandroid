// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class az8 {
    public static final az8 a = new az8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = w54.a;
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
        ArrayList arrayList3 = new ArrayList(eo2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            xk5 xk5Var = new xk5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                hed.f("Null processName");
                return null;
            }
            xk5Var.e = str2;
            xk5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (xk5Var.d | 1);
            xk5Var.b = runningAppProcessInfo.importance;
            xk5Var.d = (byte) (b | 2);
            xk5Var.c = ry5.a(str2, str);
            xk5Var.d = (byte) (xk5Var.d | 4);
            arrayList3.add(xk5Var.a());
        }
        return arrayList3;
    }

    public final f23 b(Context context) {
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
            if (((ma0) ((f23) obj)).b == myPid) {
                break;
            }
        }
        f23 f23Var = (f23) obj;
        if (f23Var != null) {
            return f23Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        xk5 xk5Var = new xk5();
        xk5Var.e = str;
        xk5Var.a = myPid;
        byte b = (byte) (xk5Var.d | 1);
        xk5Var.b = 0;
        xk5Var.c = false;
        xk5Var.d = (byte) (((byte) (b | 2)) | 4);
        return xk5Var.a();
    }
}
