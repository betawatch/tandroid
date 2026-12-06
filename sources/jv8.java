// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jv8 {
    public static final jv8 a = new jv8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = f54.a;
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
        ArrayList arrayList3 = new ArrayList(pn2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            ji5 ji5Var = new ji5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                i8d.i("Null processName");
                return null;
            }
            ji5Var.e = str2;
            ji5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (ji5Var.d | 1);
            ji5Var.b = runningAppProcessInfo.importance;
            ji5Var.d = (byte) (b | 2);
            ji5Var.c = dw5.a(str2, str);
            ji5Var.d = (byte) (ji5Var.d | 4);
            arrayList3.add(ji5Var.a());
        }
        return arrayList3;
    }

    public final s13 b(Context context) {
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
            if (((ga0) ((s13) obj)).b == myPid) {
                break;
            }
        }
        s13 s13Var = (s13) obj;
        if (s13Var != null) {
            return s13Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        ji5 ji5Var = new ji5();
        ji5Var.e = str;
        ji5Var.a = myPid;
        byte b = (byte) (ji5Var.d | 1);
        ji5Var.b = 0;
        ji5Var.c = false;
        ji5Var.d = (byte) (((byte) (b | 2)) | 4);
        return ji5Var.a();
    }
}
