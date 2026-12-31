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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k03 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final hp5 b;
    public final rs c;
    public final nw3 d;
    public final n39 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        vp1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        vp1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public k03(Context context, hp5 hp5Var, rs rsVar, nw3 nw3Var, n39 n39Var) {
        this.a = context;
        this.b = hp5Var;
        this.c = rsVar;
        this.d = nw3Var;
        this.e = n39Var;
    }

    public static va0 c(r7g r7gVar, int i) {
        String str = (String) r7gVar.b;
        String str2 = (String) r7gVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) r7gVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        r7g r7gVar2 = (r7g) r7gVar.d;
        if (i >= 8) {
            r7g r7gVar3 = r7gVar2;
            while (r7gVar3 != null) {
                r7gVar3 = (r7g) r7gVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            scg.i("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        va0 c = (r7gVar2 == null || i3 != 0) ? null : c(r7gVar2, i + 1);
        if (b == 1) {
            return new va0(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        une.b(os2.o("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            ya0 ya0Var = new ya0();
            ya0Var.e = i;
            ya0Var.f = (byte) (ya0Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            ya0Var.a = max;
            byte b = (byte) (ya0Var.f | 1);
            ya0Var.b = str;
            ya0Var.c = fileName;
            ya0Var.d = j;
            ya0Var.f = (byte) (b | 2);
            arrayList.add(ya0Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static wa0 e() {
        return new wa0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        rs rsVar = this.c;
        String str = rsVar.e;
        if (str == null) {
            scg.i("Null name");
            return null;
        }
        String str2 = rsVar.b;
        if (b == 3) {
            return Collections.singletonList(new ua0(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        une.b(os2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cb0 b(int i) {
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
                if (!rn2.h()) {
                }
                long a = rn2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                bb0 bb0Var = new bb0();
                bb0Var.a = r5;
                bb0Var.b = r0;
                byte b = (byte) (bb0Var.g | 1);
                bb0Var.c = z2;
                bb0Var.d = i;
                bb0Var.e = j;
                bb0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                bb0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return bb0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!rn2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = rn2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                bb0 bb0Var2 = new bb0();
                bb0Var2.a = valueOf;
                bb0Var2.b = i2;
                byte b2 = (byte) (bb0Var2.g | 1);
                bb0Var2.c = z2;
                bb0Var2.d = i;
                bb0Var2.e = j;
                bb0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                bb0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return bb0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!rn2.h()) {
            z2 = true;
        }
        long a22 = rn2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        bb0 bb0Var22 = new bb0();
        bb0Var22.a = valueOf;
        bb0Var22.b = i2;
        byte b22 = (byte) (bb0Var22.g | 1);
        bb0Var22.c = z2;
        bb0Var22.d = i;
        bb0Var22.e = j;
        bb0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        bb0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return bb0Var22.a();
    }
}
