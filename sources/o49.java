// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o49 {
    public static final o49 a = new o49();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = r94.a;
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
        ArrayList arrayList3 = new ArrayList(cq2.d(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            aq5 aq5Var = new aq5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                j9f.i("Null processName");
                return null;
            }
            aq5Var.e = str2;
            aq5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (aq5Var.d | 1);
            aq5Var.b = runningAppProcessInfo.importance;
            aq5Var.d = (byte) (b | 2);
            aq5Var.c = g46.a(str2, str);
            aq5Var.d = (byte) (aq5Var.d | 4);
            arrayList3.add(aq5Var.a());
        }
        return arrayList3;
    }

    public final g43 b(Context context) {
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
            if (((vb0) ((g43) obj)).b == myPid) {
                break;
            }
        }
        g43 g43Var = (g43) obj;
        if (g43Var != null) {
            return g43Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        aq5 aq5Var = new aq5();
        aq5Var.e = str;
        aq5Var.a = myPid;
        byte b = (byte) (aq5Var.d | 1);
        aq5Var.b = 0;
        aq5Var.c = false;
        aq5Var.d = (byte) (((byte) (b | 2)) | 4);
        return aq5Var.a();
    }
}
