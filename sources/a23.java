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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class a23 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final up5 b;
    public final qr c;
    public final em4 d;
    public final hd1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        dq1.q(5, hashMap, "armeabi", 6, "armeabi-v7a");
        dq1.q(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public a23(Context context, up5 up5Var, qr qrVar, em4 em4Var, hd1 hd1Var) {
        this.a = context;
        this.b = up5Var;
        this.c = qrVar;
        this.d = em4Var;
        this.e = hd1Var;
    }

    public static w90 c(hea heaVar, int i) {
        String str = (String) heaVar.b;
        String str2 = (String) heaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) heaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        hea heaVar2 = (hea) heaVar.d;
        if (i >= 8) {
            hea heaVar3 = heaVar2;
            while (heaVar3 != null) {
                heaVar3 = (hea) heaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            h7d.j("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        w90 c = (heaVar2 == null || i3 != 0) ? null : c(heaVar2, i + 1);
        if (b == 1) {
            return new w90(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        knb.g(zt2.n("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            z90 z90Var = new z90();
            z90Var.e = i;
            z90Var.f = (byte) (z90Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            z90Var.a = max;
            byte b = (byte) (z90Var.f | 1);
            z90Var.b = str;
            z90Var.c = fileName;
            z90Var.d = j;
            z90Var.f = (byte) (b | 2);
            arrayList.add(z90Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static x90 e() {
        return new x90(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        qr qrVar = this.c;
        String str = qrVar.e;
        if (str == null) {
            h7d.j("Null name");
            return null;
        }
        String str2 = qrVar.b;
        if (b == 3) {
            return Collections.singletonList(new v90(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        knb.g(zt2.n("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final da0 b(int i) {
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
                if (!zo2.h()) {
                }
                long a = zo2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ca0 ca0Var = new ca0();
                ca0Var.a = r5;
                ca0Var.b = r0;
                byte b = (byte) (ca0Var.g | 1);
                ca0Var.c = z2;
                ca0Var.d = i;
                ca0Var.e = j;
                ca0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                ca0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return ca0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!zo2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = zo2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ca0 ca0Var2 = new ca0();
                ca0Var2.a = valueOf;
                ca0Var2.b = i2;
                byte b2 = (byte) (ca0Var2.g | 1);
                ca0Var2.c = z2;
                ca0Var2.d = i;
                ca0Var2.e = j;
                ca0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                ca0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return ca0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!zo2.h()) {
            z2 = true;
        }
        long a22 = zo2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        ca0 ca0Var22 = new ca0();
        ca0Var22.a = valueOf;
        ca0Var22.b = i2;
        byte b22 = (byte) (ca0Var22.g | 1);
        ca0Var22.c = z2;
        ca0Var22.d = i;
        ca0Var22.e = j;
        ca0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        ca0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return ca0Var22.a();
    }
}
