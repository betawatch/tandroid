// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ar8 {
    public static final ar8 a = new ar8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = c44.a;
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
        ArrayList arrayList3 = new ArrayList(bn2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            tf5 tf5Var = new tf5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                w3d.j("Null processName");
                return null;
            }
            tf5Var.e = str2;
            tf5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (tf5Var.d | 1);
            tf5Var.b = runningAppProcessInfo.importance;
            tf5Var.d = (byte) (b | 2);
            tf5Var.c = pt5.a(str2, str);
            tf5Var.d = (byte) (tf5Var.d | 4);
            arrayList3.add(tf5Var.a());
        }
        return arrayList3;
    }

    public final w03 b(Context context) {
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
            if (((da0) ((w03) obj)).b == myPid) {
                break;
            }
        }
        w03 w03Var = (w03) obj;
        if (w03Var != null) {
            return w03Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        tf5 tf5Var = new tf5();
        tf5Var.e = str;
        tf5Var.a = myPid;
        byte b = (byte) (tf5Var.d | 1);
        tf5Var.b = 0;
        tf5Var.c = false;
        tf5Var.d = (byte) (((byte) (b | 2)) | 4);
        return tf5Var.a();
    }
}
