// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s59 {
    public static final s59 a = new s59();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = y94.a;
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
        ArrayList arrayList3 = new ArrayList(lq2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            lq5 lq5Var = new lq5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                uod.j("Null processName");
                return null;
            }
            lq5Var.e = str2;
            lq5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (lq5Var.d | 1);
            lq5Var.b = runningAppProcessInfo.importance;
            lq5Var.d = (byte) (b | 2);
            lq5Var.c = q46.a(str2, str);
            lq5Var.d = (byte) (lq5Var.d | 4);
            arrayList3.add(lq5Var.a());
        }
        return arrayList3;
    }

    public final p43 b(Context context) {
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
            if (((xb0) ((p43) obj)).b == myPid) {
                break;
            }
        }
        p43 p43Var = (p43) obj;
        if (p43Var != null) {
            return p43Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        lq5 lq5Var = new lq5();
        lq5Var.e = str;
        lq5Var.a = myPid;
        byte b = (byte) (lq5Var.d | 1);
        lq5Var.b = 0;
        lq5Var.c = false;
        lq5Var.d = (byte) (((byte) (b | 2)) | 4);
        return lq5Var.a();
    }
}
