// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fw8 {
    public static final fw8 a = new fw8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = h54.a;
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
        ArrayList arrayList3 = new ArrayList(un2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            mj5 mj5Var = new mj5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                t8d.i("Null processName");
                return null;
            }
            mj5Var.e = str2;
            mj5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (mj5Var.d | 1);
            mj5Var.b = runningAppProcessInfo.importance;
            mj5Var.d = (byte) (b | 2);
            mj5Var.c = fx5.a(str2, str);
            mj5Var.d = (byte) (mj5Var.d | 4);
            arrayList3.add(mj5Var.a());
        }
        return arrayList3;
    }

    public final v13 b(Context context) {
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
            if (((la0) ((v13) obj)).b == myPid) {
                break;
            }
        }
        v13 v13Var = (v13) obj;
        if (v13Var != null) {
            return v13Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        mj5 mj5Var = new mj5();
        mj5Var.e = str;
        mj5Var.a = myPid;
        byte b = (byte) (mj5Var.d | 1);
        mj5Var.b = 0;
        mj5Var.c = false;
        mj5Var.d = (byte) (((byte) (b | 2)) | 4);
        return mj5Var.a();
    }
}
