// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class t7f {
    public static h1a a;
    public static h1a b;
    public static h1a c;

    public static h1a a(int i) {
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
            h1a h1aVar = new h1a();
            a = h1aVar;
            boolean z = (i & 1) != 0;
            h1aVar.b = z;
            h1aVar.a = z;
            h1aVar.c = 104857600L;
            h1aVar.e("user", sharedPreferences);
            h1a h1aVar2 = new h1a();
            b = h1aVar2;
            h1a h1aVar3 = a;
            boolean z2 = (i & 2) != 0;
            h1aVar3.b = z2;
            h1aVar2.a = z2;
            h1aVar2.c = 104857600L;
            h1aVar2.e("groups", sharedPreferences);
            h1a h1aVar4 = new h1a();
            c = h1aVar4;
            boolean z3 = (i & 4) != 0;
            h1aVar4.b = z3;
            h1aVar4.a = z3;
            h1aVar4.c = 104857600L;
            h1aVar4.e("channels", sharedPreferences);
        } else {
            a = h1a.d("user", sharedPreferences);
            b = h1a.d("groups", sharedPreferences);
            c = h1a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            f1a f1aVar = new f1a();
            f1aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            f1aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            f1aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            f1aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = f1aVar.d;
            if (j != 0) {
                longSparseArray.put(j, f1aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (pa7.L4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, sf4 sf4Var, pa7 pa7Var, int i2) {
        h1a h1aVar;
        boolean z;
        if (i == 1) {
            h1aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    h1aVar = b;
                }
            }
            h1aVar = c;
        }
        h1aVar.getClass();
        f1a f1aVar = (f1a) njc.h(i2).l(h1aVar.d).get(sf4Var.a);
        if (pa7Var != null) {
            if (!pa7Var.P3() && !pa7Var.l4()) {
            }
        }
        if (sf4Var.c != 3) {
            z = false;
            long T1 = pa7Var == null ? pa7Var.T1() : sf4Var.d;
            boolean z2 = h1aVar.b;
            boolean z3 = h1aVar.a;
            long j = h1aVar.c;
            if (f1aVar != null) {
                z2 = f1aVar.b;
                z3 = f1aVar.a;
                j = f1aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && T1 >= j));
        }
        z = true;
        if (pa7Var == null) {
        }
        boolean z22 = h1aVar.b;
        boolean z32 = h1aVar.a;
        long j2 = h1aVar.c;
        if (f1aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            f1a f1aVar = (f1a) longSparseArray.valueAt(i);
            edit.putLong(nq1.p(i, "_dialog_id"), f1aVar.d);
            edit.putBoolean(i + "_photo", f1aVar.a);
            edit.putBoolean(i + "_video", f1aVar.b);
            edit.putLong(i + "_limitVideo", f1aVar.c);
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
