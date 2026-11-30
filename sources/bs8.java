// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bs8 {
    public static final bs8 a = new bs8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = j34.a;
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
        ArrayList arrayList3 = new ArrayList(em2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            cg5 cg5Var = new cg5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                p4d.j("Null processName");
                return null;
            }
            cg5Var.e = str2;
            cg5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (cg5Var.d | 1);
            cg5Var.b = runningAppProcessInfo.importance;
            cg5Var.d = (byte) (b | 2);
            cg5Var.c = xt5.a(str2, str);
            cg5Var.d = (byte) (cg5Var.d | 4);
            arrayList3.add(cg5Var.a());
        }
        return arrayList3;
    }

    public final b03 b(Context context) {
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
            if (((d90) ((b03) obj)).b == myPid) {
                break;
            }
        }
        b03 b03Var = (b03) obj;
        if (b03Var != null) {
            return b03Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        cg5 cg5Var = new cg5();
        cg5Var.e = str;
        cg5Var.a = myPid;
        byte b = (byte) (cg5Var.d | 1);
        cg5Var.b = 0;
        cg5Var.c = false;
        cg5Var.d = (byte) (((byte) (b | 2)) | 4);
        return cg5Var.a();
    }
}
