// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class c4f {
    public static ey9 a;
    public static ey9 b;
    public static ey9 c;

    public static ey9 a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && r11.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ey9 ey9Var = new ey9();
            a = ey9Var;
            boolean z = (i & 1) != 0;
            ey9Var.b = z;
            ey9Var.a = z;
            ey9Var.c = 104857600L;
            ey9Var.e("user", sharedPreferences);
            ey9 ey9Var2 = new ey9();
            b = ey9Var2;
            ey9 ey9Var3 = a;
            boolean z2 = (i & 2) != 0;
            ey9Var3.b = z2;
            ey9Var2.a = z2;
            ey9Var2.c = 104857600L;
            ey9Var2.e("groups", sharedPreferences);
            ey9 ey9Var4 = new ey9();
            c = ey9Var4;
            boolean z3 = (i & 4) != 0;
            ey9Var4.b = z3;
            ey9Var4.a = z3;
            ey9Var4.c = 104857600L;
            ey9Var4.e("channels", sharedPreferences);
        } else {
            a = ey9.d("user", sharedPreferences);
            b = ey9.d("groups", sharedPreferences);
            c = ey9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            cy9 cy9Var = new cy9();
            cy9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            cy9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            cy9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            cy9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = cy9Var.d;
            if (j != 0) {
                longSparseArray.put(j, cy9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (z77.K4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, ee4 ee4Var, z77 z77Var, int i2) {
        ey9 ey9Var;
        boolean z;
        if (i == 1) {
            ey9Var = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    ey9Var = b;
                }
            }
            ey9Var = c;
        }
        ey9Var.getClass();
        cy9 cy9Var = (cy9) dgc.h(i2).l(ey9Var.d).get(ee4Var.a);
        if (z77Var != null) {
            if (!z77Var.O3() && !z77Var.k4()) {
            }
        }
        if (ee4Var.c != 3) {
            z = false;
            long S1 = z77Var == null ? z77Var.S1() : ee4Var.d;
            boolean z2 = ey9Var.b;
            boolean z3 = ey9Var.a;
            long j = ey9Var.c;
            if (cy9Var != null) {
                z2 = cy9Var.b;
                z3 = cy9Var.a;
                j = cy9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && S1 >= j));
        }
        z = true;
        if (z77Var == null) {
        }
        boolean z22 = ey9Var.b;
        boolean z32 = ey9Var.a;
        long j2 = ey9Var.c;
        if (cy9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            cy9 cy9Var = (cy9) longSparseArray.valueAt(i);
            edit.putLong(pp1.n(i, "_dialog_id"), cy9Var.d);
            edit.putBoolean(i + "_photo", cy9Var.a);
            edit.putBoolean(i + "_video", cy9Var.b);
            edit.putLong(i + "_limitVideo", cy9Var.c);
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
