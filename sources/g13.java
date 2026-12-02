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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class g13 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final yo5 b;
    public final cr c;
    public final jl4 d;
    public final uc1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        pp1.q(5, hashMap, "armeabi", 6, "armeabi-v7a");
        pp1.q(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public g13(Context context, yo5 yo5Var, cr crVar, jl4 jl4Var, uc1 uc1Var) {
        this.a = context;
        this.b = yo5Var;
        this.c = crVar;
        this.d = jl4Var;
        this.e = uc1Var;
    }

    public static i90 c(sda sdaVar, int i) {
        String str = (String) sdaVar.b;
        String str2 = (String) sdaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) sdaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        sda sdaVar2 = (sda) sdaVar.d;
        if (i >= 8) {
            sda sdaVar3 = sdaVar2;
            while (sdaVar3 != null) {
                sdaVar3 = (sda) sdaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            u5d.j("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        i90 c = (sdaVar2 == null || i3 != 0) ? null : c(sdaVar2, i + 1);
        if (b == 1) {
            return new i90(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        rmb.g(et2.n("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            l90 l90Var = new l90();
            l90Var.e = i;
            l90Var.f = (byte) (l90Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            l90Var.a = max;
            byte b = (byte) (l90Var.f | 1);
            l90Var.b = str;
            l90Var.c = fileName;
            l90Var.d = j;
            l90Var.f = (byte) (b | 2);
            arrayList.add(l90Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static j90 e() {
        return new j90(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        cr crVar = this.c;
        String str = crVar.e;
        if (str == null) {
            u5d.j("Null name");
            return null;
        }
        String str2 = crVar.b;
        if (b == 3) {
            return Collections.singletonList(new h90(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        rmb.g(et2.n("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p90 b(int i) {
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
                if (!lo2.h()) {
                }
                long a = lo2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                o90 o90Var = new o90();
                o90Var.a = r5;
                o90Var.b = r0;
                byte b = (byte) (o90Var.g | 1);
                o90Var.c = z2;
                o90Var.d = i;
                o90Var.e = j;
                o90Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                o90Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return o90Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!lo2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = lo2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                o90 o90Var2 = new o90();
                o90Var2.a = valueOf;
                o90Var2.b = i2;
                byte b2 = (byte) (o90Var2.g | 1);
                o90Var2.c = z2;
                o90Var2.d = i;
                o90Var2.e = j;
                o90Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                o90Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return o90Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!lo2.h()) {
            z2 = true;
        }
        long a22 = lo2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        o90 o90Var22 = new o90();
        o90Var22.a = valueOf;
        o90Var22.b = i2;
        byte b22 = (byte) (o90Var22.g | 1);
        o90Var22.c = z2;
        o90Var22.d = i;
        o90Var22.e = j;
        o90Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        o90Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return o90Var22.a();
    }
}
