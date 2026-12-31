// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qt8 {
    public static final qt8 a = new qt8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = f44.a;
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
        ArrayList arrayList3 = new ArrayList(bm2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            oh5 oh5Var = new oh5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                scg.i("Null processName");
                return null;
            }
            oh5Var.e = str2;
            oh5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (oh5Var.d | 1);
            oh5Var.b = runningAppProcessInfo.importance;
            oh5Var.d = (byte) (b | 2);
            oh5Var.c = lv5.a(str2, str);
            oh5Var.d = (byte) (oh5Var.d | 4);
            arrayList3.add(oh5Var.a());
        }
        return arrayList3;
    }

    public final yz2 b(Context context) {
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
            if (((ab0) ((yz2) obj)).b == myPid) {
                break;
            }
        }
        yz2 yz2Var = (yz2) obj;
        if (yz2Var != null) {
            return yz2Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        oh5 oh5Var = new oh5();
        oh5Var.e = str;
        oh5Var.a = myPid;
        byte b = (byte) (oh5Var.d | 1);
        oh5Var.b = 0;
        oh5Var.c = false;
        oh5Var.d = (byte) (((byte) (b | 2)) | 4);
        return oh5Var.a();
    }
}
