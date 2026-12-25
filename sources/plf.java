// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class plf {
    public static maa a;
    public static maa b;
    public static maa c;

    public static maa a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && e41.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            maa maaVar = new maa();
            a = maaVar;
            boolean z = (i & 1) != 0;
            maaVar.b = z;
            maaVar.a = z;
            maaVar.c = 104857600L;
            maaVar.e("user", sharedPreferences);
            maa maaVar2 = new maa();
            b = maaVar2;
            maa maaVar3 = a;
            boolean z2 = (i & 2) != 0;
            maaVar3.b = z2;
            maaVar2.a = z2;
            maaVar2.c = 104857600L;
            maaVar2.e("groups", sharedPreferences);
            maa maaVar4 = new maa();
            c = maaVar4;
            boolean z3 = (i & 4) != 0;
            maaVar4.b = z3;
            maaVar4.a = z3;
            maaVar4.c = 104857600L;
            maaVar4.e("channels", sharedPreferences);
        } else {
            a = maa.d("user", sharedPreferences);
            b = maa.d("groups", sharedPreferences);
            c = maa.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            kaa kaaVar = new kaa();
            kaaVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            kaaVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            kaaVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            kaaVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = kaaVar.d;
            if (j != 0) {
                longSparseArray.put(j, kaaVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (qh7.X4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, yk4 yk4Var, qh7 qh7Var, int i2) {
        maa maaVar;
        boolean z;
        if (i == 1) {
            maaVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    maaVar = b;
                }
            }
            maaVar = c;
        }
        maaVar.getClass();
        kaa kaaVar = (kaa) yuc.h(i2).l(maaVar.d).get(yk4Var.a);
        if (qh7Var != null) {
            if (!qh7Var.a4() && !qh7Var.w4()) {
            }
        }
        if (yk4Var.c != 3) {
            z = false;
            long Z1 = qh7Var == null ? qh7Var.Z1() : yk4Var.d;
            boolean z2 = maaVar.b;
            boolean z3 = maaVar.a;
            long j = maaVar.c;
            if (kaaVar != null) {
                z2 = kaaVar.b;
                z3 = kaaVar.a;
                j = kaaVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && Z1 >= j));
        }
        z = true;
        if (qh7Var == null) {
        }
        boolean z22 = maaVar.b;
        boolean z32 = maaVar.a;
        long j2 = maaVar.c;
        if (kaaVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            kaa kaaVar = (kaa) longSparseArray.valueAt(i);
            edit.putLong(bs1.o(i, "_dialog_id"), kaaVar.d);
            edit.putBoolean(i + "_photo", kaaVar.a);
            edit.putBoolean(i + "_video", kaaVar.b);
            edit.putLong(i + "_limitVideo", kaaVar.c);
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
