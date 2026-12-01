// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ft8 {
    public static final ft8 a = new ft8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = g44.a;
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
            ah5 ah5Var = new ah5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                s5d.j("Null processName");
                return null;
            }
            ah5Var.e = str2;
            ah5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (ah5Var.d | 1);
            ah5Var.b = runningAppProcessInfo.importance;
            ah5Var.d = (byte) (b | 2);
            ah5Var.c = vu5.a(str2, str);
            ah5Var.d = (byte) (ah5Var.d | 4);
            arrayList3.add(ah5Var.a());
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
        ah5 ah5Var = new ah5();
        ah5Var.e = str;
        ah5Var.a = myPid;
        byte b = (byte) (ah5Var.d | 1);
        ah5Var.b = 0;
        ah5Var.c = false;
        ah5Var.d = (byte) (((byte) (b | 2)) | 4);
        return ah5Var.a();
    }
}
