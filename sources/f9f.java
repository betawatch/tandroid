// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class f9f {
    public static e2a a;
    public static e2a b;
    public static e2a c;

    public static e2a a(int i) {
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
            e2a e2aVar = new e2a();
            a = e2aVar;
            boolean z = (i & 1) != 0;
            e2aVar.b = z;
            e2aVar.a = z;
            e2aVar.c = 104857600L;
            e2aVar.e("user", sharedPreferences);
            e2a e2aVar2 = new e2a();
            b = e2aVar2;
            e2a e2aVar3 = a;
            boolean z2 = (i & 2) != 0;
            e2aVar3.b = z2;
            e2aVar2.a = z2;
            e2aVar2.c = 104857600L;
            e2aVar2.e("groups", sharedPreferences);
            e2a e2aVar4 = new e2a();
            c = e2aVar4;
            boolean z3 = (i & 4) != 0;
            e2aVar4.b = z3;
            e2aVar4.a = z3;
            e2aVar4.c = 104857600L;
            e2aVar4.e("channels", sharedPreferences);
        } else {
            a = e2a.d("user", sharedPreferences);
            b = e2a.d("groups", sharedPreferences);
            c = e2a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            c2a c2aVar = new c2a();
            c2aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            c2aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            c2aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            c2aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = c2aVar.d;
            if (j != 0) {
                longSparseArray.put(j, c2aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (xa7.N4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, fg4 fg4Var, xa7 xa7Var, int i2) {
        e2a e2aVar;
        boolean z;
        if (i == 1) {
            e2aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    e2aVar = b;
                }
            }
            e2aVar = c;
        }
        e2aVar.getClass();
        c2a c2aVar = (c2a) wkc.h(i2).l(e2aVar.d).get(fg4Var.a);
        if (xa7Var != null) {
            if (!xa7Var.Q3() && !xa7Var.m4()) {
            }
        }
        if (fg4Var.c != 3) {
            z = false;
            long T1 = xa7Var == null ? xa7Var.T1() : fg4Var.d;
            boolean z2 = e2aVar.b;
            boolean z3 = e2aVar.a;
            long j = e2aVar.c;
            if (c2aVar != null) {
                z2 = c2aVar.b;
                z3 = c2aVar.a;
                j = c2aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && T1 >= j));
        }
        z = true;
        if (xa7Var == null) {
        }
        boolean z22 = e2aVar.b;
        boolean z32 = e2aVar.a;
        long j2 = e2aVar.c;
        if (c2aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            c2a c2aVar = (c2a) longSparseArray.valueAt(i);
            edit.putLong(ds1.q(i, "_dialog_id"), c2aVar.d);
            edit.putBoolean(i + "_photo", c2aVar.a);
            edit.putBoolean(i + "_video", c2aVar.b);
            edit.putLong(i + "_limitVideo", c2aVar.c);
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
