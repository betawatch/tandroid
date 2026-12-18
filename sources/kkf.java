// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class kkf {
    public static y9a a;
    public static y9a b;
    public static y9a c;

    public static y9a a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && g31.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            y9a y9aVar = new y9a();
            a = y9aVar;
            boolean z = (i & 1) != 0;
            y9aVar.b = z;
            y9aVar.a = z;
            y9aVar.c = 104857600L;
            y9aVar.e("user", sharedPreferences);
            y9a y9aVar2 = new y9a();
            b = y9aVar2;
            y9a y9aVar3 = a;
            boolean z2 = (i & 2) != 0;
            y9aVar3.b = z2;
            y9aVar2.a = z2;
            y9aVar2.c = 104857600L;
            y9aVar2.e("groups", sharedPreferences);
            y9a y9aVar4 = new y9a();
            c = y9aVar4;
            boolean z3 = (i & 4) != 0;
            y9aVar4.b = z3;
            y9aVar4.a = z3;
            y9aVar4.c = 104857600L;
            y9aVar4.e("channels", sharedPreferences);
        } else {
            a = y9a.d("user", sharedPreferences);
            b = y9a.d("groups", sharedPreferences);
            c = y9a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            w9a w9aVar = new w9a();
            w9aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            w9aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            w9aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            w9aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = w9aVar.d;
            if (j != 0) {
                longSparseArray.put(j, w9aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (ug7.Q4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, wj4 wj4Var, ug7 ug7Var, int i2) {
        y9a y9aVar;
        boolean z;
        if (i == 1) {
            y9aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    y9aVar = b;
                }
            }
            y9aVar = c;
        }
        y9aVar.getClass();
        w9a w9aVar = (w9a) ztc.h(i2).l(y9aVar.d).get(wj4Var.a);
        if (ug7Var != null) {
            if (!ug7Var.T3() && !ug7Var.p4()) {
            }
        }
        if (wj4Var.c != 3) {
            z = false;
            long V1 = ug7Var == null ? ug7Var.V1() : wj4Var.d;
            boolean z2 = y9aVar.b;
            boolean z3 = y9aVar.a;
            long j = y9aVar.c;
            if (w9aVar != null) {
                z2 = w9aVar.b;
                z3 = w9aVar.a;
                j = w9aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && V1 >= j));
        }
        z = true;
        if (ug7Var == null) {
        }
        boolean z22 = y9aVar.b;
        boolean z32 = y9aVar.a;
        long j2 = y9aVar.c;
        if (w9aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            w9a w9aVar = (w9a) longSparseArray.valueAt(i);
            edit.putLong(fr1.o(i, "_dialog_id"), w9aVar.d);
            edit.putBoolean(i + "_photo", w9aVar.a);
            edit.putBoolean(i + "_video", w9aVar.b);
            edit.putLong(i + "_limitVideo", w9aVar.c);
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
