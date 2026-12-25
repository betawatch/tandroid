// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class t49 {
    public static final t49 a = new t49();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = w94.a;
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
        ArrayList arrayList3 = new ArrayList(jq2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            hq5 hq5Var = new hq5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                pod.j("Null processName");
                return null;
            }
            hq5Var.e = str2;
            hq5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (hq5Var.d | 1);
            hq5Var.b = runningAppProcessInfo.importance;
            hq5Var.d = (byte) (b | 2);
            hq5Var.c = n46.a(str2, str);
            hq5Var.d = (byte) (hq5Var.d | 4);
            arrayList3.add(hq5Var.a());
        }
        return arrayList3;
    }

    public final n43 b(Context context) {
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
            if (((xb0) ((n43) obj)).b == myPid) {
                break;
            }
        }
        n43 n43Var = (n43) obj;
        if (n43Var != null) {
            return n43Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        hq5 hq5Var = new hq5();
        hq5Var.e = str;
        hq5Var.a = myPid;
        byte b = (byte) (hq5Var.d | 1);
        hq5Var.b = 0;
        hq5Var.c = false;
        hq5Var.d = (byte) (((byte) (b | 2)) | 4);
        return hq5Var.a();
    }
}
