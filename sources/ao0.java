// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ao0 extends na {
    public CharSequence c;
    public r2c d;
    public jlb e;
    public Object f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public List k;
    public byte l;
    public TLObject m;

    public static ao0 b(int i, jlb jlbVar, boolean z) {
        ao0 ao0Var = new ao0(9, false);
        ao0Var.e = jlbVar;
        ao0Var.d = null;
        ao0Var.g = z;
        ao0Var.i = i;
        return ao0Var;
    }

    public static ao0 c(CharSequence charSequence, boolean z) {
        ao0 ao0Var = new ao0(7, false);
        ao0Var.c = charSequence;
        ao0Var.g = z;
        return ao0Var;
    }

    public static ao0 d(eyc eycVar, int i, long j, boolean z, boolean z2) {
        ao0 ao0Var = new ao0(17, z);
        ao0Var.i = i;
        ao0Var.h = j;
        ao0Var.m = eycVar;
        ao0Var.g = z2;
        return ao0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ao0 e(int i, int i2, ArrayList arrayList, boolean z) {
        ao0 ao0Var = new ao0(11, i2 == i);
        ao0Var.l = i;
        ao0Var.g = z;
        ao0Var.f = arrayList;
        return ao0Var;
    }

    public static ao0 f(String str) {
        ao0 ao0Var = new ao0(6, false);
        ao0Var.c = str;
        return ao0Var;
    }

    public static boolean g(List list, List list2) {
        if (list != null) {
            if (list2 == null || list.size() != list2.size()) {
                return false;
            }
            for (int i = 0; i < list.size(); i++) {
                if (((Integer) list.get(i)).intValue() != ((Integer) list2.get(i)).intValue()) {
                    return false;
                }
            }
            return true;
        }
        if (list2 == null) {
            return true;
        }
        return false;
    }

    @Override // na
    public final boolean a(na naVar) {
        ao0 ao0Var;
        int i;
        int i2;
        if (this == naVar) {
            return true;
        }
        if (ao0.class == naVar.getClass() && (i = (ao0Var = (ao0) naVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == ao0Var.g : i == 17 ? this.i == ao0Var.i && this.h == ao0Var.h && this.m == ao0Var.m && this.g == ao0Var.g && this.b == ao0Var.b : i2 == 5 ? this.i == ao0Var.i && g(this.k, ao0Var.k) : i2 == 13 && this.i == ao0Var.i && TextUtils.equals(this.c, ao0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ao0.class != obj.getClass()) {
            return false;
        }
        ao0 ao0Var = (ao0) obj;
        int i = this.a;
        if (i != ao0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == ao0Var.i && this.m == ao0Var.m : i == 5 ? g(this.k, ao0Var.k) : i == 13 ? TextUtils.equals(this.c, ao0Var.c) : this.e == ao0Var.e && this.f == ao0Var.f && this.d == ao0Var.d && this.m == ao0Var.m && this.g == ao0Var.g && this.i == ao0Var.i && this.j == ao0Var.j && this.h == ao0Var.h && this.l == ao0Var.l && TextUtils.equals(this.c, ao0Var.c);
        }
        return true;
    }
}
