// default package

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class t23 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final js5 b;
    public final ds c;
    public final rq4 d;
    public final ud1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        ds1.r(5, hashMap, "armeabi", 6, "armeabi-v7a");
        ds1.r(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public t23(Context context, js5 js5Var, ds dsVar, rq4 rq4Var, ud1 ud1Var) {
        this.a = context;
        this.b = js5Var;
        this.c = dsVar;
        this.d = rq4Var;
        this.e = ud1Var;
    }

    public static ha0 c(q9d q9dVar, int i) {
        String str = (String) q9dVar.b;
        String str2 = (String) q9dVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) q9dVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        q9d q9dVar2 = (q9d) q9dVar.d;
        if (i >= 8) {
            q9d q9dVar3 = q9dVar2;
            while (q9dVar3 != null) {
                q9dVar3 = (q9d) q9dVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            zad.f("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        ha0 c = (q9dVar2 == null || i3 != 0) ? null : c(q9dVar2, i + 1);
        if (b == 1) {
            return new ha0(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        trb.b(zu2.m("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            ka0 ka0Var = new ka0();
            ka0Var.e = i;
            ka0Var.f = (byte) (ka0Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            ka0Var.a = max;
            byte b = (byte) (ka0Var.f | 1);
            ka0Var.b = str;
            ka0Var.c = fileName;
            ka0Var.d = j;
            ka0Var.f = (byte) (b | 2);
            arrayList.add(ka0Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static ia0 e() {
        return new ia0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        ds dsVar = this.c;
        String str = dsVar.e;
        if (str == null) {
            zad.f("Null name");
            return null;
        }
        String str2 = dsVar.b;
        if (b == 3) {
            return Collections.singletonList(new ga0(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        trb.b(zu2.m("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oa0 b(int i) {
        boolean z;
        Float f2;
        long j;
        Intent registerReceiver;
        int intExtra;
        int intExtra2;
        Context context = this.a;
        boolean z2 = false;
        try {
            registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (IllegalStateException e) {
            e = e;
            z = false;
        }
        if (registerReceiver != null) {
            int intExtra3 = registerReceiver.getIntExtra("status", -1);
            z = intExtra3 != -1 && (intExtra3 == 2 || intExtra3 == 5);
            try {
                intExtra = registerReceiver.getIntExtra("level", -1);
                intExtra2 = registerReceiver.getIntExtra("scale", -1);
            } catch (IllegalStateException e2) {
                e = e2;
                Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e);
                f2 = null;
                if (f2 != null) {
                }
                if (z) {
                }
                if (!up2.h()) {
                }
                long a = up2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                na0 na0Var = new na0();
                na0Var.a = r5;
                na0Var.b = r0;
                byte b = (byte) (na0Var.g | 1);
                na0Var.c = z2;
                na0Var.d = i;
                na0Var.e = j;
                na0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                na0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return na0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!up2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = up2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                na0 na0Var2 = new na0();
                na0Var2.a = valueOf;
                na0Var2.b = i2;
                byte b2 = (byte) (na0Var2.g | 1);
                na0Var2.c = z2;
                na0Var2.d = i;
                na0Var2.e = j;
                na0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                na0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return na0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!up2.h()) {
            z2 = true;
        }
        long a22 = up2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        na0 na0Var22 = new na0();
        na0Var22.a = valueOf;
        na0Var22.b = i2;
        byte b22 = (byte) (na0Var22.g | 1);
        na0Var22.c = z2;
        na0Var22.d = i;
        na0Var22.e = j;
        na0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        na0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return na0Var22.a();
    }
}
