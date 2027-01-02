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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kz2 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final jn5 b;
    public final rs c;
    public final nf3 d;
    public final e09 e;

    static {
        HashMap hashMap = new HashMap();
        f = hashMap;
        op1.p(5, hashMap, "armeabi", 6, "armeabi-v7a");
        op1.p(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/20.1.1";
    }

    public kz2(Context context, jn5 jn5Var, rs rsVar, nf3 nf3Var, e09 e09Var) {
        this.a = context;
        this.b = jn5Var;
        this.c = rsVar;
        this.d = nf3Var;
        this.e = e09Var;
    }

    public static ua0 c(f8a f8aVar, int i) {
        String str = (String) f8aVar.b;
        String str2 = (String) f8aVar.a;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) f8aVar.c;
        int i2 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        f8a f8aVar2 = (f8a) f8aVar.d;
        if (i >= 8) {
            f8a f8aVar3 = f8aVar2;
            while (f8aVar3 != null) {
                f8aVar3 = (f8a) f8aVar3.d;
                i2++;
            }
        }
        int i3 = i2;
        List d = d(stackTraceElementArr, 4);
        if (d == null) {
            tag.j("Null frames");
            return null;
        }
        byte b = (byte) (0 | 1);
        ua0 c = (f8aVar2 == null || i3 != 0) ? null : c(f8aVar2, i + 1);
        if (b == 1) {
            return new ua0(str, str2, d, c, i3);
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" overflowCount");
        }
        fce.b(sr2.o("Missing required properties:", sb));
        return null;
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            xa0 xa0Var = new xa0();
            xa0Var.e = i;
            xa0Var.f = (byte) (xa0Var.f | 4);
            long j = 0;
            long max = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j = stackTraceElement.getLineNumber();
            }
            xa0Var.a = max;
            byte b = (byte) (xa0Var.f | 1);
            xa0Var.b = str;
            xa0Var.c = fileName;
            xa0Var.d = j;
            xa0Var.f = (byte) (b | 2);
            arrayList.add(xa0Var.a());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public static va0 e() {
        return new va0(0L, "0", "0");
    }

    public final List a() {
        byte b = (byte) (((byte) (0 | 1)) | 2);
        rs rsVar = this.c;
        String str = rsVar.e;
        if (str == null) {
            tag.j("Null name");
            return null;
        }
        String str2 = rsVar.b;
        if (b == 3) {
            return Collections.singletonList(new ta0(str, str2, 0L, 0L));
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" baseAddress");
        }
        if ((b & 2) == 0) {
            sb.append(" size");
        }
        fce.b(sr2.o("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bb0 b(int i) {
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
                if (!vm2.h()) {
                }
                long a = vm2.a(context);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                j = a - memoryInfo.availMem;
                if (j <= 0) {
                }
                long blockSize = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ab0 ab0Var = new ab0();
                ab0Var.a = r5;
                ab0Var.b = r0;
                byte b = (byte) (ab0Var.g | 1);
                ab0Var.c = z2;
                ab0Var.d = i;
                ab0Var.e = j;
                ab0Var.f = (r6.getBlockCount() * blockSize) - (blockSize * r6.getAvailableBlocks());
                ab0Var.g = (byte) (((byte) (((byte) (((byte) (b | 2)) | 4)) | 8)) | 16);
                return ab0Var.a();
            }
            if (intExtra != -1 && intExtra2 != -1) {
                f2 = Float.valueOf(intExtra / intExtra2);
                Double valueOf = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
                int i2 = (z || f2 == null) ? 1 : ((double) f2.floatValue()) < 0.99d ? 2 : 3;
                if (!vm2.h() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
                    z2 = true;
                }
                long a2 = vm2.a(context);
                ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo2);
                j = a2 - memoryInfo2.availMem;
                if (j <= 0) {
                    j = 0;
                }
                long blockSize2 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
                ab0 ab0Var2 = new ab0();
                ab0Var2.a = valueOf;
                ab0Var2.b = i2;
                byte b2 = (byte) (ab0Var2.g | 1);
                ab0Var2.c = z2;
                ab0Var2.d = i;
                ab0Var2.e = j;
                ab0Var2.f = (r6.getBlockCount() * blockSize2) - (blockSize2 * r6.getAvailableBlocks());
                ab0Var2.g = (byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16);
                return ab0Var2.a();
            }
        } else {
            z = false;
        }
        f2 = null;
        if (f2 != null) {
        }
        if (z) {
        }
        if (!vm2.h()) {
            z2 = true;
        }
        long a22 = vm2.a(context);
        ActivityManager.MemoryInfo memoryInfo22 = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo22);
        j = a22 - memoryInfo22.availMem;
        if (j <= 0) {
        }
        long blockSize22 = new StatFs(Environment.getDataDirectory().getPath()).getBlockSize();
        ab0 ab0Var22 = new ab0();
        ab0Var22.a = valueOf;
        ab0Var22.b = i2;
        byte b22 = (byte) (ab0Var22.g | 1);
        ab0Var22.c = z2;
        ab0Var22.d = i;
        ab0Var22.e = j;
        ab0Var22.f = (r6.getBlockCount() * blockSize22) - (blockSize22 * r6.getAvailableBlocks());
        ab0Var22.g = (byte) (((byte) (((byte) (((byte) (b22 | 2)) | 4)) | 8)) | 16);
        return ab0Var22.a();
    }
}
