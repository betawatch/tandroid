// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class i6h {
    public static eba a;
    public static eba b;
    public static eba c;

    public static eba a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && a41.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            eba ebaVar = new eba();
            a = ebaVar;
            boolean z = (i & 1) != 0;
            ebaVar.b = z;
            ebaVar.a = z;
            ebaVar.c = 104857600L;
            ebaVar.e("user", sharedPreferences);
            eba ebaVar2 = new eba();
            b = ebaVar2;
            eba ebaVar3 = a;
            boolean z2 = (i & 2) != 0;
            ebaVar3.b = z2;
            ebaVar2.a = z2;
            ebaVar2.c = 104857600L;
            ebaVar2.e("groups", sharedPreferences);
            eba ebaVar4 = new eba();
            c = ebaVar4;
            boolean z3 = (i & 4) != 0;
            ebaVar4.b = z3;
            ebaVar4.a = z3;
            ebaVar4.c = 104857600L;
            ebaVar4.e("channels", sharedPreferences);
        } else {
            a = eba.d("user", sharedPreferences);
            b = eba.d("groups", sharedPreferences);
            c = eba.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            cba cbaVar = new cba();
            cbaVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            cbaVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            cbaVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            cbaVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = cbaVar.d;
            if (j != 0) {
                longSparseArray.put(j, cbaVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (vh7.X4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, tk4 tk4Var, vh7 vh7Var, int i2) {
        eba ebaVar;
        boolean z;
        if (i == 1) {
            ebaVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    ebaVar = b;
                }
            }
            ebaVar = c;
        }
        ebaVar.getClass();
        cba cbaVar = (cba) mfe.h(i2).l(ebaVar.d).get(tk4Var.a);
        if (vh7Var != null) {
            if (!vh7Var.a4() && !vh7Var.w4()) {
            }
        }
        if (tk4Var.c != 3) {
            z = false;
            long Z1 = vh7Var == null ? vh7Var.Z1() : tk4Var.d;
            boolean z2 = ebaVar.b;
            boolean z3 = ebaVar.a;
            long j = ebaVar.c;
            if (cbaVar != null) {
                z2 = cbaVar.b;
                z3 = cbaVar.a;
                j = cbaVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && Z1 >= j));
        }
        z = true;
        if (vh7Var == null) {
        }
        boolean z22 = ebaVar.b;
        boolean z32 = ebaVar.a;
        long j2 = ebaVar.c;
        if (cbaVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            cba cbaVar = (cba) longSparseArray.valueAt(i);
            edit.putLong(xr1.o(i, "_dialog_id"), cbaVar.d);
            edit.putBoolean(i + "_photo", cbaVar.a);
            edit.putBoolean(i + "_video", cbaVar.b);
            edit.putLong(i + "_limitVideo", cbaVar.c);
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
