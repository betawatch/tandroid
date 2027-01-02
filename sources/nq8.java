// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nq8 {
    public static final nq8 a = new nq8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = m24.a;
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
        ArrayList arrayList3 = new ArrayList(fl2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            sf5 sf5Var = new sf5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                tag.j("Null processName");
                return null;
            }
            sf5Var.e = str2;
            sf5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (sf5Var.d | 1);
            sf5Var.b = runningAppProcessInfo.importance;
            sf5Var.d = (byte) (b | 2);
            sf5Var.c = mt5.a(str2, str);
            sf5Var.d = (byte) (sf5Var.d | 4);
            arrayList3.add(sf5Var.a());
        }
        return arrayList3;
    }

    public final yy2 b(Context context) {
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
            if (((za0) ((yy2) obj)).b == myPid) {
                break;
            }
        }
        yy2 yy2Var = (yy2) obj;
        if (yy2Var != null) {
            return yy2Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        sf5 sf5Var = new sf5();
        sf5Var.e = str;
        sf5Var.a = myPid;
        byte b = (byte) (sf5Var.d | 1);
        sf5Var.b = 0;
        sf5Var.c = false;
        sf5Var.d = (byte) (((byte) (b | 2)) | 4);
        return sf5Var.a();
    }
}
