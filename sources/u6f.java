// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class u6f {
    public static b0a a;
    public static b0a b;
    public static b0a c;

    public static b0a a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && e21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            b0a b0aVar = new b0a();
            a = b0aVar;
            boolean z = (i & 1) != 0;
            b0aVar.b = z;
            b0aVar.a = z;
            b0aVar.c = 104857600L;
            b0aVar.e("user", sharedPreferences);
            b0a b0aVar2 = new b0a();
            b = b0aVar2;
            b0a b0aVar3 = a;
            boolean z2 = (i & 2) != 0;
            b0aVar3.b = z2;
            b0aVar2.a = z2;
            b0aVar2.c = 104857600L;
            b0aVar2.e("groups", sharedPreferences);
            b0a b0aVar4 = new b0a();
            c = b0aVar4;
            boolean z3 = (i & 4) != 0;
            b0aVar4.b = z3;
            b0aVar4.a = z3;
            b0aVar4.c = 104857600L;
            b0aVar4.e("channels", sharedPreferences);
        } else {
            a = b0a.d("user", sharedPreferences);
            b = b0a.d("groups", sharedPreferences);
            c = b0a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            zz9 zz9Var = new zz9();
            zz9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            zz9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            zz9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            zz9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = zz9Var.d;
            if (j != 0) {
                longSparseArray.put(j, zz9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (e97.L4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, kf4 kf4Var, e97 e97Var, int i2) {
        b0a b0aVar;
        boolean z;
        if (i == 1) {
            b0aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    b0aVar = b;
                }
            }
            b0aVar = c;
        }
        b0aVar.getClass();
        zz9 zz9Var = (zz9) nic.h(i2).l(b0aVar.d).get(kf4Var.a);
        if (e97Var != null) {
            if (!e97Var.P3() && !e97Var.l4()) {
            }
        }
        if (kf4Var.c != 3) {
            z = false;
            long T1 = e97Var == null ? e97Var.T1() : kf4Var.d;
            boolean z2 = b0aVar.b;
            boolean z3 = b0aVar.a;
            long j = b0aVar.c;
            if (zz9Var != null) {
                z2 = zz9Var.b;
                z3 = zz9Var.a;
                j = zz9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && T1 >= j));
        }
        z = true;
        if (e97Var == null) {
        }
        boolean z22 = b0aVar.b;
        boolean z32 = b0aVar.a;
        long j2 = b0aVar.c;
        if (zz9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            zz9 zz9Var = (zz9) longSparseArray.valueAt(i);
            edit.putLong(cq1.o(i, "_dialog_id"), zz9Var.d);
            edit.putBoolean(i + "_photo", zz9Var.a);
            edit.putBoolean(i + "_video", zz9Var.b);
            edit.putLong(i + "_limitVideo", zz9Var.c);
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
