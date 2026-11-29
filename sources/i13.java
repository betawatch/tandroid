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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i13 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final sn5 b;
    public final ds c;
    public final pk4 d;
    public final d19 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        bq1.q(5, hashMap, "armeabi", 6, "armeabi-v7a");
        bq1.q(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public i13(Context context, sn5 sn5Var, ds dsVar, pk4 pk4Var, d19 d19Var) {
        this.a = context;
        this.b = sn5Var;
        this.c = dsVar;
        this.d = pk4Var;
        this.e = d19Var;
    }

    public static y90 c(nba nbaVar, int i) {
        String str = (String) nbaVar.b;
        String str2 = (String) nbaVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) nbaVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        nba nbaVar2 = (nba) nbaVar.d;
        if (i >= 8) {
            nba nbaVar3 = nbaVar2;
            while (nbaVar3 != null) {
                nbaVar3 = (nba) nbaVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            w3d.j("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        y90 c = (nbaVar2 == null || i3 != 0) ? null : c(nbaVar2, i + 1);
        if (b == 1) {
            return new y90(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        okb.g(ht2.o("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            ba0 ba0Var = new ba0();
            ba0Var.e = i;
            ba0Var.f = (byte) (ba0Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            ba0Var.a = max;
            byte b = (byte) (ba0Var.f | 1);
            ba0Var.b = str;
            ba0Var.c = fileName;
            ba0Var.d = j;
            ba0Var.f = (byte) (b | 2);
            arrayList.add(ba0Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static z90 e() {
        return new z90(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        ds dsVar = this.c;
        String str = dsVar.e;
        if (str == null) {
            w3d.j("Null name");
            return null;
        }
        String str2 = dsVar.b;
        if (b == 3) {
            return Collections.singletonList(new x90(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        okb.g(ht2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fa0 b(int i) {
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
                if (!po2.h()) {
                }
                long a = po2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ea0 ea0Var = new ea0();
                ea0Var.a = r5;
                ea0Var.b = r0;
                byte b = (byte) (ea0Var.g | 1);
                ea0Var.c = z2;
                ea0Var.d = i;
                ea0Var.e = j;
                ea0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                ea0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return ea0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!po2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = po2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ea0 ea0Var2 = new ea0();
                ea0Var2.a = valueOf;
                ea0Var2.b = i2;
                byte b2 = (byte) (ea0Var2.g | 1);
                ea0Var2.c = z2;
                ea0Var2.d = i;
                ea0Var2.e = j;
                ea0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                ea0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return ea0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!po2.h()) {
            z2 = true;
        }
        long a22 = po2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        ea0 ea0Var22 = new ea0();
        ea0Var22.a = valueOf;
        ea0Var22.b = i2;
        byte b22 = (byte) (ea0Var22.g | 1);
        ea0Var22.c = z2;
        ea0Var22.d = i;
        ea0Var22.e = j;
        ea0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        ea0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return ea0Var22.a();
    }
}
