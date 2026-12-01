// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class kl8 implements mda, j81 {
    public final String a;
    public final yw4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final j56 i;
    public final j56 j;
    public final j56 k;

    /* JADX WARN: Multi-variable type inference failed */
    public kl8(String str, yw4 yw4Var, int i) {
        this.a = str;
        this.b = yw4Var;
        this.c = i;
        String[] strArr = new String[i];
        final byte b = 0;
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = g44.a;
        this.i = yxe.a(new qt4(this) { // from class: il8
            public final /* synthetic */ kl8 b;

            {
                this.b = this;
            }

            @Override // qt4
            public final Object invoke() {
                byte b2 = b;
                kl8 kl8Var = this.b;
                switch (b2) {
                    case 0:
                        return kl8Var.b.a();
                    default:
                        mda[] mdaVarArr = (mda[]) kl8Var.j.getValue();
                        mdaVarArr.getClass();
                        int hashCode = (kl8Var.a().hashCode() * 31) + Arrays.hashCode(mdaVarArr);
                        int f = kl8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = kl8Var.i(kl8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = kl8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    k4f e = kl8Var.i(kl8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = yxe.a(new jl8(this));
        final byte b2 = 1;
        this.k = yxe.a(new qt4(this) { // from class: il8
            public final /* synthetic */ kl8 b;

            {
                this.b = this;
            }

            @Override // qt4
            public final Object invoke() {
                byte b22 = b2;
                kl8 kl8Var = this.b;
                switch (b22) {
                    case 0:
                        return kl8Var.b.a();
                    default:
                        mda[] mdaVarArr = (mda[]) kl8Var.j.getValue();
                        mdaVarArr.getClass();
                        int hashCode = (kl8Var.a().hashCode() * 31) + Arrays.hashCode(mdaVarArr);
                        int f = kl8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = kl8Var.i(kl8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = kl8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    k4f e = kl8Var.i(kl8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // mda
    public final String a() {
        return this.a;
    }

    @Override // j81
    public final Set b() {
        return this.h.keySet();
    }

    @Override // mda
    public final boolean c() {
        return false;
    }

    @Override // mda
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // mda
    public final k4f e() {
        return xib.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof kl8) {
            mda mdaVar = (mda) obj;
            if (this.a.equals(mdaVar.a()) && Arrays.equals((mda[]) this.j.getValue(), (mda[]) ((kl8) obj).j.getValue())) {
                int f = mdaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (uu5.a(i(i).a(), mdaVar.i(i).a()) && uu5.a(i(i).e(), mdaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // mda
    public final int f() {
        return this.c;
    }

    @Override // mda
    public final String g(int i) {
        return this.e[i];
    }

    @Override // mda
    public final List getAnnotations() {
        return f44.a;
    }

    @Override // mda
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? f44.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // mda
    public final mda i(int i) {
        return ((i06[]) this.i.getValue())[i].d();
    }

    @Override // mda
    public final boolean isInline() {
        return false;
    }

    public final void j(String str, boolean z) {
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                hashMap.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = hashMap;
        }
    }

    public final String toString() {
        return vm2.f(y2f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
