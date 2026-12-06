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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class e23 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final iq5 b;
    public final vr c;
    public final xp4 d;
    public final md1 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        iq1.r(5, hashMap, "armeabi", 6, "armeabi-v7a");
        iq1.r(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public e23(Context context, iq5 iq5Var, vr vrVar, xp4 xp4Var, md1 md1Var) {
        this.a = context;
        this.b = iq5Var;
        this.c = vrVar;
        this.d = xp4Var;
        this.e = md1Var;
    }

    public static ba0 c(zfa zfaVar, int i) {
        String str = (String) zfaVar.b;
        String str2 = (String) zfaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) zfaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        zfa zfaVar2 = (zfa) zfaVar.d;
        if (i >= 8) {
            zfa zfaVar3 = zfaVar2;
            while (zfaVar3 != null) {
                zfaVar3 = (zfa) zfaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            i8d.i("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        ba0 c = (zfaVar2 == null || i3 != 0) ? null : c(zfaVar2, i + 1);
        if (b == 1) {
            return new ba0(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        fpb.c(gu2.n("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            ea0 ea0Var = new ea0();
            ea0Var.e = i;
            ea0Var.f = (byte) (ea0Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            ea0Var.a = max;
            byte b = (byte) (ea0Var.f | 1);
            ea0Var.b = str;
            ea0Var.c = fileName;
            ea0Var.d = j;
            ea0Var.f = (byte) (b | 2);
            arrayList.add(ea0Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static ca0 e() {
        return new ca0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        vr vrVar = this.c;
        String str = vrVar.e;
        if (str == null) {
            i8d.i("Null name");
            return null;
        }
        String str2 = vrVar.b;
        if (b == 3) {
            return Collections.singletonList(new aa0(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        fpb.c(gu2.n("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ia0 b(int i) {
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
                if (!dp2.h()) {
                }
                long a = dp2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ha0 ha0Var = new ha0();
                ha0Var.a = r5;
                ha0Var.b = r0;
                byte b = (byte) (ha0Var.g | 1);
                ha0Var.c = z2;
                ha0Var.d = i;
                ha0Var.e = j;
                ha0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                ha0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return ha0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!dp2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = dp2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ha0 ha0Var2 = new ha0();
                ha0Var2.a = valueOf;
                ha0Var2.b = i2;
                byte b2 = (byte) (ha0Var2.g | 1);
                ha0Var2.c = z2;
                ha0Var2.d = i;
                ha0Var2.e = j;
                ha0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                ha0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return ha0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!dp2.h()) {
            z2 = true;
        }
        long a22 = dp2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        ha0 ha0Var22 = new ha0();
        ha0Var22.a = valueOf;
        ha0Var22.b = i2;
        byte b22 = (byte) (ha0Var22.g | 1);
        ha0Var22.c = z2;
        ha0Var22.d = i;
        ha0Var22.e = j;
        ha0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        ha0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return ha0Var22.a();
    }
}
