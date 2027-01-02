// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class e9i {
    public static bt9 a;
    public static bt9 b;
    public static bt9 c;

    public static bt9 a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && i21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            bt9 bt9Var = new bt9();
            a = bt9Var;
            boolean z = (i & 1) != 0;
            bt9Var.b = z;
            bt9Var.a = z;
            bt9Var.c = 104857600L;
            bt9Var.e("user", sharedPreferences);
            bt9 bt9Var2 = new bt9();
            b = bt9Var2;
            bt9 bt9Var3 = a;
            boolean z2 = (i & 2) != 0;
            bt9Var3.b = z2;
            bt9Var2.a = z2;
            bt9Var2.c = 104857600L;
            bt9Var2.e("groups", sharedPreferences);
            bt9 bt9Var4 = new bt9();
            c = bt9Var4;
            boolean z3 = (i & 4) != 0;
            bt9Var4.b = z3;
            bt9Var4.a = z3;
            bt9Var4.c = 104857600L;
            bt9Var4.e("channels", sharedPreferences);
        } else {
            a = bt9.d("user", sharedPreferences);
            b = bt9.d("groups", sharedPreferences);
            c = bt9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            zs9 zs9Var = new zs9();
            zs9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            zs9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            zs9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            zs9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = zs9Var.d;
            if (j != 0) {
                longSparseArray.put(j, zs9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (n57.Z4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, ed4 ed4Var, n57 n57Var, int i2) {
        bt9 bt9Var;
        boolean z;
        if (i == 1) {
            bt9Var = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    bt9Var = b;
                }
            }
            bt9Var = c;
        }
        bt9Var.getClass();
        zs9 zs9Var = (zs9) yhf.h(i2).l(bt9Var.d).get(ed4Var.a);
        if (n57Var != null) {
            if (!n57Var.c4() && !n57Var.y4()) {
            }
        }
        if (ed4Var.c != 3) {
            z = false;
            long a2 = n57Var == null ? n57Var.a2() : ed4Var.d;
            boolean z2 = bt9Var.b;
            boolean z3 = bt9Var.a;
            long j = bt9Var.c;
            if (zs9Var != null) {
                z2 = zs9Var.b;
                z3 = zs9Var.a;
                j = zs9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && a2 >= j));
        }
        z = true;
        if (n57Var == null) {
        }
        boolean z22 = bt9Var.b;
        boolean z32 = bt9Var.a;
        long j2 = bt9Var.c;
        if (zs9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            zs9 zs9Var = (zs9) longSparseArray.valueAt(i);
            edit.putLong(op1.o(i, "_dialog_id"), zs9Var.d);
            edit.putBoolean(i + "_photo", zs9Var.a);
            edit.putBoolean(i + "_video", zs9Var.b);
            edit.putLong(i + "_limitVideo", zs9Var.c);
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
