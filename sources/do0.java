// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class do0 extends na {
    public CharSequence c;
    public h4c d;
    public iqb e;
    public Object f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public List k;
    public byte l;
    public TLObject m;

    public static do0 b(int i, iqb iqbVar, boolean z) {
        do0 do0Var = new do0(9, false);
        do0Var.e = iqbVar;
        do0Var.d = null;
        do0Var.g = z;
        do0Var.i = i;
        return do0Var;
    }

    public static do0 c(CharSequence charSequence, boolean z) {
        do0 do0Var = new do0(7, false);
        do0Var.c = charSequence;
        do0Var.g = z;
        return do0Var;
    }

    public static do0 d(byc bycVar, int i, long j, boolean z, boolean z2) {
        do0 do0Var = new do0(17, z);
        do0Var.i = i;
        do0Var.h = j;
        do0Var.m = bycVar;
        do0Var.g = z2;
        return do0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static do0 e(int i, int i2, ArrayList arrayList, boolean z) {
        do0 do0Var = new do0(11, i2 == i);
        do0Var.l = i;
        do0Var.g = z;
        do0Var.f = arrayList;
        return do0Var;
    }

    public static do0 f(String str) {
        do0 do0Var = new do0(6, false);
        do0Var.c = str;
        return do0Var;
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
        do0 do0Var;
        int i;
        int i2;
        if (this == naVar) {
            return true;
        }
        if (do0.class == naVar.getClass() && (i = (do0Var = (do0) naVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == do0Var.g : i == 17 ? this.i == do0Var.i && this.h == do0Var.h && this.m == do0Var.m && this.g == do0Var.g && this.b == do0Var.b : i2 == 5 ? this.i == do0Var.i && g(this.k, do0Var.k) : i2 == 13 && this.i == do0Var.i && TextUtils.equals(this.c, do0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || do0.class != obj.getClass()) {
            return false;
        }
        do0 do0Var = (do0) obj;
        int i = this.a;
        if (i != do0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == do0Var.i && this.m == do0Var.m : i == 5 ? g(this.k, do0Var.k) : i == 13 ? TextUtils.equals(this.c, do0Var.c) : this.e == do0Var.e && this.f == do0Var.f && this.d == do0Var.d && this.m == do0Var.m && this.g == do0Var.g && this.i == do0Var.i && this.j == do0Var.j && this.h == do0Var.h && this.l == do0Var.l && TextUtils.equals(this.c, do0Var.c);
        }
        return true;
    }
}
