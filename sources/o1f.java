// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class o1f {
    public static dw9 a;
    public static dw9 b;
    public static dw9 c;

    public static dw9 a(int i) {
        if (i == 1) {
            return a;
        }
        if (i == 2) {
            return b;
        }
        if (i == 4) {
            return c;
        }
        return null;
    }

    public static void b(SharedPreferences sharedPreferences) {
        int i = (sharedPreferences.getBoolean("save_gallery", false) && f21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            dw9 dw9Var = new dw9();
            a = dw9Var;
            boolean z = (i & 1) != 0;
            dw9Var.b = z;
            dw9Var.a = z;
            dw9Var.c = 104857600L;
            dw9Var.e("user", sharedPreferences);
            dw9 dw9Var2 = new dw9();
            b = dw9Var2;
            dw9 dw9Var3 = a;
            boolean z2 = (i & 2) != 0;
            dw9Var3.b = z2;
            dw9Var2.a = z2;
            dw9Var2.c = 104857600L;
            dw9Var2.e("groups", sharedPreferences);
            dw9 dw9Var4 = new dw9();
            c = dw9Var4;
            boolean z3 = (i & 4) != 0;
            dw9Var4.b = z3;
            dw9Var4.a = z3;
            dw9Var4.c = 104857600L;
            dw9Var4.e("channels", sharedPreferences);
        } else {
            a = dw9.d("user", sharedPreferences);
            b = dw9.d("groups", sharedPreferences);
            c = dw9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            bw9 bw9Var = new bw9();
            bw9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            bw9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            bw9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            bw9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = bw9Var.d;
            if (j != 0) {
                longSparseArray.put(j, bw9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (s67.K4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, kd4 kd4Var, s67 s67Var, int i2) {
        dw9 dw9Var;
        boolean z;
        if (i == 1) {
            dw9Var = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    dw9Var = b;
                }
            }
            dw9Var = c;
        }
        dw9Var.getClass();
        bw9 bw9Var = (bw9) aec.h(i2).l(dw9Var.d).get(kd4Var.a);
        if (s67Var != null) {
            if (!s67Var.O3() && !s67Var.k4()) {
            }
        }
        if (kd4Var.c != 3) {
            z = false;
            long S1 = s67Var == null ? s67Var.S1() : kd4Var.d;
            boolean z2 = dw9Var.b;
            boolean z3 = dw9Var.a;
            long j = dw9Var.c;
            if (bw9Var != null) {
                z2 = bw9Var.b;
                z3 = bw9Var.a;
                j = bw9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && S1 >= j));
        }
        z = true;
        if (s67Var == null) {
        }
        boolean z22 = dw9Var.b;
        boolean z32 = dw9Var.a;
        long j2 = dw9Var.c;
        if (bw9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            bw9 bw9Var = (bw9) longSparseArray.valueAt(i);
            edit.putLong(bq1.n(i, "_dialog_id"), bw9Var.d);
            edit.putBoolean(i + "_photo", bw9Var.a);
            edit.putBoolean(i + "_video", bw9Var.b);
            edit.putLong(i + "_limitVideo", bw9Var.c);
        }
        edit.apply();
    }

    public static void f(int i) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (i == 1) {
            a.e("user", sharedPreferences);
        } else if (i == 2) {
            b.e("groups", sharedPreferences);
        } else if (i == 4) {
            c.e("channels", sharedPreferences);
        }
    }
}
