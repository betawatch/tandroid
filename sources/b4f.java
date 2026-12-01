// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class b4f {
    public static dy9 a;
    public static dy9 b;
    public static dy9 c;

    public static dy9 a(int i) {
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
            dy9 dy9Var = new dy9();
            a = dy9Var;
            boolean z = (i & 1) != 0;
            dy9Var.b = z;
            dy9Var.a = z;
            dy9Var.c = 104857600L;
            dy9Var.e("user", sharedPreferences);
            dy9 dy9Var2 = new dy9();
            b = dy9Var2;
            dy9 dy9Var3 = a;
            boolean z2 = (i & 2) != 0;
            dy9Var3.b = z2;
            dy9Var2.a = z2;
            dy9Var2.c = 104857600L;
            dy9Var2.e("groups", sharedPreferences);
            dy9 dy9Var4 = new dy9();
            c = dy9Var4;
            boolean z3 = (i & 4) != 0;
            dy9Var4.b = z3;
            dy9Var4.a = z3;
            dy9Var4.c = 104857600L;
            dy9Var4.e("channels", sharedPreferences);
        } else {
            a = dy9.d("user", sharedPreferences);
            b = dy9.d("groups", sharedPreferences);
            c = dy9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            by9 by9Var = new by9();
            by9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            by9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            by9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            by9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = by9Var.d;
            if (j != 0) {
                longSparseArray.put(j, by9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (a87.K4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, fe4 fe4Var, a87 a87Var, int i2) {
        dy9 dy9Var;
        boolean z;
        if (i == 1) {
            dy9Var = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    dy9Var = b;
                }
            }
            dy9Var = c;
        }
        dy9Var.getClass();
        by9 by9Var = (by9) bgc.h(i2).l(dy9Var.d).get(fe4Var.a);
        if (a87Var != null) {
            if (!a87Var.O3() && !a87Var.k4()) {
            }
        }
        if (fe4Var.c != 3) {
            z = false;
            long S1 = a87Var == null ? a87Var.S1() : fe4Var.d;
            boolean z2 = dy9Var.b;
            boolean z3 = dy9Var.a;
            long j = dy9Var.c;
            if (by9Var != null) {
                z2 = by9Var.b;
                z3 = by9Var.a;
                j = by9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && S1 >= j));
        }
        z = true;
        if (a87Var == null) {
        }
        boolean z22 = dy9Var.b;
        boolean z32 = dy9Var.a;
        long j2 = dy9Var.c;
        if (by9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            by9 by9Var = (by9) longSparseArray.valueAt(i);
            edit.putLong(pp1.n(i, "_dialog_id"), by9Var.d);
            edit.putBoolean(i + "_photo", by9Var.a);
            edit.putBoolean(i + "_video", by9Var.b);
            edit.putLong(i + "_limitVideo", by9Var.c);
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
