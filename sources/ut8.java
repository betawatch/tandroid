// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ut8 {
    public static final ut8 a = new ut8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = a54.a;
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
        ArrayList arrayList3 = new ArrayList(ln2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            th5 th5Var = new th5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                g7d.j("Null processName");
                return null;
            }
            th5Var.e = str2;
            th5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (th5Var.d | 1);
            th5Var.b = runningAppProcessInfo.importance;
            th5Var.d = (byte) (b | 2);
            th5Var.c = ov5.a(str2, str);
            th5Var.d = (byte) (th5Var.d | 4);
            arrayList3.add(th5Var.a());
        }
        return arrayList3;
    }

    public final n13 b(Context context) {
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
            if (((aa0) ((n13) obj)).b == myPid) {
                break;
            }
        }
        n13 n13Var = (n13) obj;
        if (n13Var != null) {
            return n13Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        th5 th5Var = new th5();
        th5Var.e = str;
        th5Var.a = myPid;
        byte b = (byte) (th5Var.d | 1);
        th5Var.b = 0;
        th5Var.c = false;
        th5Var.d = (byte) (((byte) (b | 2)) | 4);
        return th5Var.a();
    }
}
