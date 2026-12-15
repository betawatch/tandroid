// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hx8 {
    public static final hx8 a = new hx8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = x54.a;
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
            jk5 jk5Var = new jk5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                xad.f("Null processName");
                return null;
            }
            jk5Var.e = str2;
            jk5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (jk5Var.d | 1);
            jk5Var.b = runningAppProcessInfo.importance;
            jk5Var.d = (byte) (b | 2);
            jk5Var.c = dy5.a(str2, str);
            jk5Var.d = (byte) (jk5Var.d | 4);
            arrayList3.add(jk5Var.a());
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
        jk5 jk5Var = new jk5();
        jk5Var.e = str;
        jk5Var.a = myPid;
        byte b = (byte) (jk5Var.d | 1);
        jk5Var.b = 0;
        jk5Var.c = false;
        jk5Var.d = (byte) (((byte) (b | 2)) | 4);
        return jk5Var.a();
    }
}
