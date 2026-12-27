// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class u4h {
    public static faa a;
    public static faa b;
    public static faa c;

    public static faa a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && z31.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            faa faaVar = new faa();
            a = faaVar;
            boolean z = (i & 1) != 0;
            faaVar.b = z;
            faaVar.a = z;
            faaVar.c = 104857600L;
            faaVar.e("user", sharedPreferences);
            faa faaVar2 = new faa();
            b = faaVar2;
            faa faaVar3 = a;
            boolean z2 = (i & 2) != 0;
            faaVar3.b = z2;
            faaVar2.a = z2;
            faaVar2.c = 104857600L;
            faaVar2.e("groups", sharedPreferences);
            faa faaVar4 = new faa();
            c = faaVar4;
            boolean z3 = (i & 4) != 0;
            faaVar4.b = z3;
            faaVar4.a = z3;
            faaVar4.c = 104857600L;
            faaVar4.e("channels", sharedPreferences);
        } else {
            a = faa.d("user", sharedPreferences);
            b = faa.d("groups", sharedPreferences);
            c = faa.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            daa daaVar = new daa();
            daaVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            daaVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            daaVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            daaVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = daaVar.d;
            if (j != 0) {
                longSparseArray.put(j, daaVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (hh7.X4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, sk4 sk4Var, hh7 hh7Var, int i2) {
        faa faaVar;
        boolean z;
        if (i == 1) {
            faaVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    faaVar = b;
                }
            }
            faaVar = c;
        }
        faaVar.getClass();
        daa daaVar = (daa) aee.h(i2).l(faaVar.d).get(sk4Var.a);
        if (hh7Var != null) {
            if (!hh7Var.a4() && !hh7Var.w4()) {
            }
        }
        if (sk4Var.c != 3) {
            z = false;
            long Z1 = hh7Var == null ? hh7Var.Z1() : sk4Var.d;
            boolean z2 = faaVar.b;
            boolean z3 = faaVar.a;
            long j = faaVar.c;
            if (daaVar != null) {
                z2 = daaVar.b;
                z3 = daaVar.a;
                j = daaVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && Z1 >= j));
        }
        z = true;
        if (hh7Var == null) {
        }
        boolean z22 = faaVar.b;
        boolean z32 = faaVar.a;
        long j2 = faaVar.c;
        if (daaVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            daa daaVar = (daa) longSparseArray.valueAt(i);
            edit.putLong(wr1.o(i, "_dialog_id"), daaVar.d);
            edit.putBoolean(i + "_photo", daaVar.a);
            edit.putBoolean(i + "_video", daaVar.b);
            edit.putLong(i + "_limitVideo", daaVar.c);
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
