// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ex8 {
    public static final ex8 a = new ex8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = v54.a;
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
            hk5 hk5Var = new hk5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                oad.f("Null processName");
                return null;
            }
            hk5Var.e = str2;
            hk5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (hk5Var.d | 1);
            hk5Var.b = runningAppProcessInfo.importance;
            hk5Var.d = (byte) (b | 2);
            hk5Var.c = by5.a(str2, str);
            hk5Var.d = (byte) (hk5Var.d | 4);
            arrayList3.add(hk5Var.a());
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
        hk5 hk5Var = new hk5();
        hk5Var.e = str;
        hk5Var.a = myPid;
        byte b = (byte) (hk5Var.d | 1);
        hk5Var.b = 0;
        hk5Var.c = false;
        hk5Var.d = (byte) (((byte) (b | 2)) | 4);
        return hk5Var.a();
    }
}
