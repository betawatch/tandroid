// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class r9f {
    public static i2a a;
    public static i2a b;
    public static i2a c;

    public static i2a a(int i) {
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
            i2a i2aVar = new i2a();
            a = i2aVar;
            boolean z = (i & 1) != 0;
            i2aVar.b = z;
            i2aVar.a = z;
            i2aVar.c = 104857600L;
            i2aVar.e("user", sharedPreferences);
            i2a i2aVar2 = new i2a();
            b = i2aVar2;
            i2a i2aVar3 = a;
            boolean z2 = (i & 2) != 0;
            i2aVar3.b = z2;
            i2aVar2.a = z2;
            i2aVar2.c = 104857600L;
            i2aVar2.e("groups", sharedPreferences);
            i2a i2aVar4 = new i2a();
            c = i2aVar4;
            boolean z3 = (i & 4) != 0;
            i2aVar4.b = z3;
            i2aVar4.a = z3;
            i2aVar4.c = 104857600L;
            i2aVar4.e("channels", sharedPreferences);
        } else {
            a = i2a.d("user", sharedPreferences);
            b = i2a.d("groups", sharedPreferences);
            c = i2a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            g2a g2aVar = new g2a();
            g2aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            g2aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            g2aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            g2aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = g2aVar.d;
            if (j != 0) {
                longSparseArray.put(j, g2aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (bb7.N4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, ig4 ig4Var, bb7 bb7Var, int i2) {
        i2a i2aVar;
        boolean z;
        if (i == 1) {
            i2aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    i2aVar = b;
                }
            }
            i2aVar = c;
        }
        i2aVar.getClass();
        g2a g2aVar = (g2a) glc.h(i2).l(i2aVar.d).get(ig4Var.a);
        if (bb7Var != null) {
            if (!bb7Var.Q3() && !bb7Var.m4()) {
            }
        }
        if (ig4Var.c != 3) {
            z = false;
            long T1 = bb7Var == null ? bb7Var.T1() : ig4Var.d;
            boolean z2 = i2aVar.b;
            boolean z3 = i2aVar.a;
            long j = i2aVar.c;
            if (g2aVar != null) {
                z2 = g2aVar.b;
                z3 = g2aVar.a;
                j = g2aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && T1 >= j));
        }
        z = true;
        if (bb7Var == null) {
        }
        boolean z22 = i2aVar.b;
        boolean z32 = i2aVar.a;
        long j2 = i2aVar.c;
        if (g2aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            g2a g2aVar = (g2a) longSparseArray.valueAt(i);
            edit.putLong(ds1.q(i, "_dialog_id"), g2aVar.d);
            edit.putBoolean(i + "_photo", g2aVar.a);
            edit.putBoolean(i + "_video", g2aVar.b);
            edit.putLong(i + "_limitVideo", g2aVar.c);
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
