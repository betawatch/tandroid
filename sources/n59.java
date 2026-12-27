// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n59 {
    public static final n59 a = new n59();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = s94.a;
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
        ArrayList arrayList3 = new ArrayList(dq2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            cq5 cq5Var = new cq5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                yaf.i("Null processName");
                return null;
            }
            cq5Var.e = str2;
            cq5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (cq5Var.d | 1);
            cq5Var.b = runningAppProcessInfo.importance;
            cq5Var.d = (byte) (b | 2);
            cq5Var.c = i46.a(str2, str);
            cq5Var.d = (byte) (cq5Var.d | 4);
            arrayList3.add(cq5Var.a());
        }
        return arrayList3;
    }

    public final h43 b(Context context) {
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
            if (((vb0) ((h43) obj)).b == myPid) {
                break;
            }
        }
        h43 h43Var = (h43) obj;
        if (h43Var != null) {
            return h43Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        cq5 cq5Var = new cq5();
        cq5Var.e = str;
        cq5Var.a = myPid;
        byte b = (byte) (cq5Var.d | 1);
        cq5Var.b = 0;
        cq5Var.c = false;
        cq5Var.d = (byte) (((byte) (b | 2)) | 4);
        return cq5Var.a();
    }
}
