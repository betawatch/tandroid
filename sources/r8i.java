// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class r8i {
    public static jx9 a;
    public static jx9 b;
    public static jx9 c;

    public static jx9 a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && n21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            jx9 jx9Var = new jx9();
            a = jx9Var;
            boolean z = (i & 1) != 0;
            jx9Var.b = z;
            jx9Var.a = z;
            jx9Var.c = 104857600L;
            jx9Var.e("user", sharedPreferences);
            jx9 jx9Var2 = new jx9();
            b = jx9Var2;
            jx9 jx9Var3 = a;
            boolean z2 = (i & 2) != 0;
            jx9Var3.b = z2;
            jx9Var2.a = z2;
            jx9Var2.c = 104857600L;
            jx9Var2.e("groups", sharedPreferences);
            jx9 jx9Var4 = new jx9();
            c = jx9Var4;
            boolean z3 = (i & 4) != 0;
            jx9Var4.b = z3;
            jx9Var4.a = z3;
            jx9Var4.c = 104857600L;
            jx9Var4.e("channels", sharedPreferences);
        } else {
            a = jx9.d("user", sharedPreferences);
            b = jx9.d("groups", sharedPreferences);
            c = jx9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            hx9 hx9Var = new hx9();
            hx9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            hx9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            hx9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            hx9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = hx9Var.d;
            if (j != 0) {
                longSparseArray.put(j, hx9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (z77.Z4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, xe4 xe4Var, z77 z77Var, int i2) {
        jx9 jx9Var;
        boolean z;
        if (i == 1) {
            jx9Var = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    jx9Var = b;
                }
            }
            jx9Var = c;
        }
        jx9Var.getClass();
        hx9 hx9Var = (hx9) zhf.h(i2).l(jx9Var.d).get(xe4Var.a);
        if (z77Var != null) {
            if (!z77Var.c4() && !z77Var.y4()) {
            }
        }
        if (xe4Var.c != 3) {
            z = false;
            long a2 = z77Var == null ? z77Var.a2() : xe4Var.d;
            boolean z2 = jx9Var.b;
            boolean z3 = jx9Var.a;
            long j = jx9Var.c;
            if (hx9Var != null) {
                z2 = hx9Var.b;
                z3 = hx9Var.a;
                j = hx9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && a2 >= j));
        }
        z = true;
        if (z77Var == null) {
        }
        boolean z22 = jx9Var.b;
        boolean z32 = jx9Var.a;
        long j2 = jx9Var.c;
        if (hx9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            hx9 hx9Var = (hx9) longSparseArray.valueAt(i);
            edit.putLong(vp1.o(i, "_dialog_id"), hx9Var.d);
            edit.putBoolean(i + "_photo", hx9Var.a);
            edit.putBoolean(i + "_video", hx9Var.b);
            edit.putLong(i + "_limitVideo", hx9Var.c);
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
