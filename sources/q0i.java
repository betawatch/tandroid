// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class q0i {
    public static h3a a;
    public static h3a b;
    public static h3a c;

    public static h3a a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && z21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            h3a h3aVar = new h3a();
            a = h3aVar;
            boolean z = (i & 1) != 0;
            h3aVar.b = z;
            h3aVar.a = z;
            h3aVar.c = 104857600L;
            h3aVar.e("user", sharedPreferences);
            h3a h3aVar2 = new h3a();
            b = h3aVar2;
            h3a h3aVar3 = a;
            boolean z2 = (i & 2) != 0;
            h3aVar3.b = z2;
            h3aVar2.a = z2;
            h3aVar2.c = 104857600L;
            h3aVar2.e("groups", sharedPreferences);
            h3a h3aVar4 = new h3a();
            c = h3aVar4;
            boolean z3 = (i & 4) != 0;
            h3aVar4.b = z3;
            h3aVar4.a = z3;
            h3aVar4.c = 104857600L;
            h3aVar4.e("channels", sharedPreferences);
        } else {
            a = h3a.d("user", sharedPreferences);
            b = h3a.d("groups", sharedPreferences);
            c = h3a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            f3a f3aVar = new f3a();
            f3aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            f3aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            f3aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            f3aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = f3aVar.d;
            if (j != 0) {
                longSparseArray.put(j, f3aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (dc7.Z4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, bh4 bh4Var, dc7 dc7Var, int i2) {
        h3a h3aVar;
        boolean z;
        if (i == 1) {
            h3aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    h3aVar = b;
                }
            }
            h3aVar = c;
        }
        h3aVar.getClass();
        f3a f3aVar = (f3a) t9f.h(i2).l(h3aVar.d).get(bh4Var.a);
        if (dc7Var != null) {
            if (!dc7Var.c4() && !dc7Var.y4()) {
            }
        }
        if (bh4Var.c != 3) {
            z = false;
            long a2 = dc7Var == null ? dc7Var.a2() : bh4Var.d;
            boolean z2 = h3aVar.b;
            boolean z3 = h3aVar.a;
            long j = h3aVar.c;
            if (f3aVar != null) {
                z2 = f3aVar.b;
                z3 = f3aVar.a;
                j = f3aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && a2 >= j));
        }
        z = true;
        if (dc7Var == null) {
        }
        boolean z22 = h3aVar.b;
        boolean z32 = h3aVar.a;
        long j2 = h3aVar.c;
        if (f3aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            f3a f3aVar = (f3a) longSparseArray.valueAt(i);
            edit.putLong(oq1.o(i, "_dialog_id"), f3aVar.d);
            edit.putBoolean(i + "_photo", f3aVar.a);
            edit.putBoolean(i + "_video", f3aVar.b);
            edit.putLong(i + "_limitVideo", f3aVar.c);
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
