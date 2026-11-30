// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class c1f {
    public static tv9 a;
    public static tv9 b;
    public static tv9 c;

    public static tv9 a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && g11.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            tv9 tv9Var = new tv9();
            a = tv9Var;
            boolean z = (i & 1) != 0;
            tv9Var.b = z;
            tv9Var.a = z;
            tv9Var.c = 104857600L;
            tv9Var.e("user", sharedPreferences);
            tv9 tv9Var2 = new tv9();
            b = tv9Var2;
            tv9 tv9Var3 = a;
            boolean z2 = (i & 2) != 0;
            tv9Var3.b = z2;
            tv9Var2.a = z2;
            tv9Var2.c = 104857600L;
            tv9Var2.e("groups", sharedPreferences);
            tv9 tv9Var4 = new tv9();
            c = tv9Var4;
            boolean z3 = (i & 4) != 0;
            tv9Var4.b = z3;
            tv9Var4.a = z3;
            tv9Var4.c = 104857600L;
            tv9Var4.e("channels", sharedPreferences);
        } else {
            a = tv9.d("user", sharedPreferences);
            b = tv9.d("groups", sharedPreferences);
            c = tv9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            rv9 rv9Var = new rv9();
            rv9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            rv9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            rv9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            rv9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = rv9Var.d;
            if (j != 0) {
                longSparseArray.put(j, rv9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (y57.K4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, dd4 dd4Var, y57 y57Var, int i2) {
        tv9 tv9Var;
        boolean z;
        if (i == 1) {
            tv9Var = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    tv9Var = b;
                }
            }
            tv9Var = c;
        }
        tv9Var.getClass();
        rv9 rv9Var = (rv9) pdc.h(i2).l(tv9Var.d).get(dd4Var.a);
        if (y57Var != null) {
            if (!y57Var.O3() && !y57Var.k4()) {
            }
        }
        if (dd4Var.c != 3) {
            z = false;
            long S1 = y57Var == null ? y57Var.S1() : dd4Var.d;
            boolean z2 = tv9Var.b;
            boolean z3 = tv9Var.a;
            long j = tv9Var.c;
            if (rv9Var != null) {
                z2 = rv9Var.b;
                z3 = rv9Var.a;
                j = rv9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && S1 >= j));
        }
        z = true;
        if (y57Var == null) {
        }
        boolean z22 = tv9Var.b;
        boolean z32 = tv9Var.a;
        long j2 = tv9Var.c;
        if (rv9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            rv9 rv9Var = (rv9) longSparseArray.valueAt(i);
            edit.putLong(dp1.n(i, "_dialog_id"), rv9Var.d);
            edit.putBoolean(i + "_photo", rv9Var.a);
            edit.putBoolean(i + "_video", rv9Var.b);
            edit.putLong(i + "_limitVideo", rv9Var.c);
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
