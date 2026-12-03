// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class a5f {
    public static uy9 a;
    public static uy9 b;
    public static uy9 c;

    public static uy9 a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && d21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            uy9 uy9Var = new uy9();
            a = uy9Var;
            boolean z = (i & 1) != 0;
            uy9Var.b = z;
            uy9Var.a = z;
            uy9Var.c = 104857600L;
            uy9Var.e("user", sharedPreferences);
            uy9 uy9Var2 = new uy9();
            b = uy9Var2;
            uy9 uy9Var3 = a;
            boolean z2 = (i & 2) != 0;
            uy9Var3.b = z2;
            uy9Var2.a = z2;
            uy9Var2.c = 104857600L;
            uy9Var2.e("groups", sharedPreferences);
            uy9 uy9Var4 = new uy9();
            c = uy9Var4;
            boolean z3 = (i & 4) != 0;
            uy9Var4.b = z3;
            uy9Var4.a = z3;
            uy9Var4.c = 104857600L;
            uy9Var4.e("channels", sharedPreferences);
        } else {
            a = uy9.d("user", sharedPreferences);
            b = uy9.d("groups", sharedPreferences);
            c = uy9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            sy9 sy9Var = new sy9();
            sy9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            sy9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            sy9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            sy9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = sy9Var.d;
            if (j != 0) {
                longSparseArray.put(j, sy9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (t87.K4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, af4 af4Var, t87 t87Var, int i2) {
        uy9 uy9Var;
        boolean z;
        if (i == 1) {
            uy9Var = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    uy9Var = b;
                }
            }
            uy9Var = c;
        }
        uy9Var.getClass();
        sy9 sy9Var = (sy9) ygc.h(i2).l(uy9Var.d).get(af4Var.a);
        if (t87Var != null) {
            if (!t87Var.O3() && !t87Var.k4()) {
            }
        }
        if (af4Var.c != 3) {
            z = false;
            long S1 = t87Var == null ? t87Var.S1() : af4Var.d;
            boolean z2 = uy9Var.b;
            boolean z3 = uy9Var.a;
            long j = uy9Var.c;
            if (sy9Var != null) {
                z2 = sy9Var.b;
                z3 = sy9Var.a;
                j = sy9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && S1 >= j));
        }
        z = true;
        if (t87Var == null) {
        }
        boolean z22 = uy9Var.b;
        boolean z32 = uy9Var.a;
        long j2 = uy9Var.c;
        if (sy9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            sy9 sy9Var = (sy9) longSparseArray.valueAt(i);
            edit.putLong(cq1.n(i, "_dialog_id"), sy9Var.d);
            edit.putBoolean(i + "_photo", sy9Var.a);
            edit.putBoolean(i + "_video", sy9Var.b);
            edit.putLong(i + "_limitVideo", sy9Var.c);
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
