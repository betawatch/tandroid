// default package

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ev8 {
    public static final ev8 a = new ev8();

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = b54.a;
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
        ArrayList arrayList3 = new ArrayList(ln2.c(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            di5 di5Var = new di5();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                b8d.i("Null processName");
                return null;
            }
            di5Var.e = str2;
            di5Var.a = runningAppProcessInfo.pid;
            byte b = (byte) (di5Var.d | 1);
            di5Var.b = runningAppProcessInfo.importance;
            di5Var.d = (byte) (b | 2);
            di5Var.c = yv5.a(str2, str);
            di5Var.d = (byte) (di5Var.d | 4);
            arrayList3.add(di5Var.a());
        }
        return arrayList3;
    }

    public final n13 b(Context context) {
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
            if (((ba0) ((n13) obj)).b == myPid) {
                break;
            }
        }
        n13 n13Var = (n13) obj;
        if (n13Var != null) {
            return n13Var;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || (str = Application.getProcessName()) == null) {
            str = "";
        }
        di5 di5Var = new di5();
        di5Var.e = str;
        di5Var.a = myPid;
        byte b = (byte) (di5Var.d | 1);
        di5Var.b = 0;
        di5Var.c = false;
        di5Var.d = (byte) (((byte) (b | 2)) | 4);
        return di5Var.a();
    }
}
