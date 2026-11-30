// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tq8 {
    public static final tq8 a = new tq8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = g34.a;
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
        ArrayList arrayList3 = new ArrayList(dm2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            ye5 ye5Var = new ye5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                m6d.h("Null processName");
                return null;
            }
            ye5Var.e = str2;
            ye5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (ye5Var.d | 1);
            ye5Var.b = runningAppProcessInfo.importance;
            ye5Var.d = (byte) (b | 2);
            ye5Var.c = us5.a(str2, str);
            ye5Var.d = (byte) (ye5Var.d | 4);
            arrayList3.add(ye5Var.a());
        }
        return arrayList3;
    }

    public final a03 b(Context context) {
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
            if (((d90) ((a03) obj)).b == myPid) {
                break;
            }
        }
        a03 a03Var = (a03) obj;
        if (a03Var != null) {
            return a03Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        ye5 ye5Var = new ye5();
        ye5Var.e = str;
        ye5Var.a = myPid;
        byte b = (byte) (ye5Var.d | 1);
        ye5Var.b = 0;
        ye5Var.c = false;
        ye5Var.d = (byte) (((byte) (b | 2)) | 4);
        return ye5Var.a();
    }
}
