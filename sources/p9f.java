// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class p9f {
    public static h2a a;
    public static h2a b;
    public static h2a c;

    public static h2a a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && o21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            h2a h2aVar = new h2a();
            a = h2aVar;
            boolean z = (i & 1) != 0;
            h2aVar.b = z;
            h2aVar.a = z;
            h2aVar.c = 104857600L;
            h2aVar.e("user", sharedPreferences);
            h2a h2aVar2 = new h2a();
            b = h2aVar2;
            h2a h2aVar3 = a;
            boolean z2 = (i & 2) != 0;
            h2aVar3.b = z2;
            h2aVar2.a = z2;
            h2aVar2.c = 104857600L;
            h2aVar2.e("groups", sharedPreferences);
            h2a h2aVar4 = new h2a();
            c = h2aVar4;
            boolean z3 = (i & 4) != 0;
            h2aVar4.b = z3;
            h2aVar4.a = z3;
            h2aVar4.c = 104857600L;
            h2aVar4.e("channels", sharedPreferences);
        } else {
            a = h2a.d("user", sharedPreferences);
            b = h2a.d("groups", sharedPreferences);
            c = h2a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            f2a f2aVar = new f2a();
            f2aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            f2aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            f2aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            f2aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = f2aVar.d;
            if (j != 0) {
                longSparseArray.put(j, f2aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (ab7.N4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, hg4 hg4Var, ab7 ab7Var, int i2) {
        h2a h2aVar;
        boolean z;
        if (i == 1) {
            h2aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    h2aVar = b;
                }
            }
            h2aVar = c;
        }
        h2aVar.getClass();
        f2a f2aVar = (f2a) dlc.h(i2).l(h2aVar.d).get(hg4Var.a);
        if (ab7Var != null) {
            if (!ab7Var.Q3() && !ab7Var.m4()) {
            }
        }
        if (hg4Var.c != 3) {
            z = false;
            long T1 = ab7Var == null ? ab7Var.T1() : hg4Var.d;
            boolean z2 = h2aVar.b;
            boolean z3 = h2aVar.a;
            long j = h2aVar.c;
            if (f2aVar != null) {
                z2 = f2aVar.b;
                z3 = f2aVar.a;
                j = f2aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && T1 >= j));
        }
        z = true;
        if (ab7Var == null) {
        }
        boolean z22 = h2aVar.b;
        boolean z32 = h2aVar.a;
        long j2 = h2aVar.c;
        if (f2aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            f2a f2aVar = (f2a) longSparseArray.valueAt(i);
            edit.putLong(ds1.q(i, "_dialog_id"), f2aVar.d);
            edit.putBoolean(i + "_photo", f2aVar.a);
            edit.putBoolean(i + "_video", f2aVar.b);
            edit.putLong(i + "_limitVideo", f2aVar.c);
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
