// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class t9f {
    public static k2a a;
    public static k2a b;
    public static k2a c;

    public static k2a a(int i) {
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
            k2a k2aVar = new k2a();
            a = k2aVar;
            boolean z = (i & 1) != 0;
            k2aVar.b = z;
            k2aVar.a = z;
            k2aVar.c = 104857600L;
            k2aVar.e("user", sharedPreferences);
            k2a k2aVar2 = new k2a();
            b = k2aVar2;
            k2a k2aVar3 = a;
            boolean z2 = (i & 2) != 0;
            k2aVar3.b = z2;
            k2aVar2.a = z2;
            k2aVar2.c = 104857600L;
            k2aVar2.e("groups", sharedPreferences);
            k2a k2aVar4 = new k2a();
            c = k2aVar4;
            boolean z3 = (i & 4) != 0;
            k2aVar4.b = z3;
            k2aVar4.a = z3;
            k2aVar4.c = 104857600L;
            k2aVar4.e("channels", sharedPreferences);
        } else {
            a = k2a.d("user", sharedPreferences);
            b = k2a.d("groups", sharedPreferences);
            c = k2a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            i2a i2aVar = new i2a();
            i2aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            i2aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            i2aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            i2aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = i2aVar.d;
            if (j != 0) {
                longSparseArray.put(j, i2aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (db7.N4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, ig4 ig4Var, db7 db7Var, int i2) {
        k2a k2aVar;
        boolean z;
        if (i == 1) {
            k2aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    k2aVar = b;
                }
            }
            k2aVar = c;
        }
        k2aVar.getClass();
        i2a i2aVar = (i2a) ilc.h(i2).l(k2aVar.d).get(ig4Var.a);
        if (db7Var != null) {
            if (!db7Var.Q3() && !db7Var.m4()) {
            }
        }
        if (ig4Var.c != 3) {
            z = false;
            long T1 = db7Var == null ? db7Var.T1() : ig4Var.d;
            boolean z2 = k2aVar.b;
            boolean z3 = k2aVar.a;
            long j = k2aVar.c;
            if (i2aVar != null) {
                z2 = i2aVar.b;
                z3 = i2aVar.a;
                j = i2aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && T1 >= j));
        }
        z = true;
        if (db7Var == null) {
        }
        boolean z22 = k2aVar.b;
        boolean z32 = k2aVar.a;
        long j2 = k2aVar.c;
        if (i2aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            i2a i2aVar = (i2a) longSparseArray.valueAt(i);
            edit.putLong(ds1.q(i, "_dialog_id"), i2aVar.d);
            edit.putBoolean(i + "_photo", i2aVar.a);
            edit.putBoolean(i + "_video", i2aVar.b);
            edit.putLong(i + "_limitVideo", i2aVar.c);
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
