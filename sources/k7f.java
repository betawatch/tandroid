// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class k7f {
    public static y0a a;
    public static y0a b;
    public static y0a c;

    public static y0a a(int i) {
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
            y0a y0aVar = new y0a();
            a = y0aVar;
            boolean z = (i & 1) != 0;
            y0aVar.b = z;
            y0aVar.a = z;
            y0aVar.c = 104857600L;
            y0aVar.e("user", sharedPreferences);
            y0a y0aVar2 = new y0a();
            b = y0aVar2;
            y0a y0aVar3 = a;
            boolean z2 = (i & 2) != 0;
            y0aVar3.b = z2;
            y0aVar2.a = z2;
            y0aVar2.c = 104857600L;
            y0aVar2.e("groups", sharedPreferences);
            y0a y0aVar4 = new y0a();
            c = y0aVar4;
            boolean z3 = (i & 4) != 0;
            y0aVar4.b = z3;
            y0aVar4.a = z3;
            y0aVar4.c = 104857600L;
            y0aVar4.e("channels", sharedPreferences);
        } else {
            a = y0a.d("user", sharedPreferences);
            b = y0a.d("groups", sharedPreferences);
            c = y0a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            w0a w0aVar = new w0a();
            w0aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            w0aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            w0aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            w0aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = w0aVar.d;
            if (j != 0) {
                longSparseArray.put(j, w0aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (ca7.L4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, rf4 rf4Var, ca7 ca7Var, int i2) {
        y0a y0aVar;
        boolean z;
        if (i == 1) {
            y0aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    y0aVar = b;
                }
            }
            y0aVar = c;
        }
        y0aVar.getClass();
        w0a w0aVar = (w0a) djc.h(i2).l(y0aVar.d).get(rf4Var.a);
        if (ca7Var != null) {
            if (!ca7Var.P3() && !ca7Var.l4()) {
            }
        }
        if (rf4Var.c != 3) {
            z = false;
            long T1 = ca7Var == null ? ca7Var.T1() : rf4Var.d;
            boolean z2 = y0aVar.b;
            boolean z3 = y0aVar.a;
            long j = y0aVar.c;
            if (w0aVar != null) {
                z2 = w0aVar.b;
                z3 = w0aVar.a;
                j = w0aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && T1 >= j));
        }
        z = true;
        if (ca7Var == null) {
        }
        boolean z22 = y0aVar.b;
        boolean z32 = y0aVar.a;
        long j2 = y0aVar.c;
        if (w0aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            w0a w0aVar = (w0a) longSparseArray.valueAt(i);
            edit.putLong(kq1.p(i, "_dialog_id"), w0aVar.d);
            edit.putBoolean(i + "_photo", w0aVar.a);
            edit.putBoolean(i + "_video", w0aVar.b);
            edit.putLong(i + "_limitVideo", w0aVar.c);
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
