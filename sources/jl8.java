// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jl8 implements lda, j81 {
    public final String a;
    public final zw4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final k56 i;
    public final k56 j;
    public final k56 k;

    /* JADX WARN: Multi-variable type inference failed */
    public jl8(String str, zw4 zw4Var, int i) {
        this.a = str;
        this.b = zw4Var;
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
        this.h = h44.a;
        this.i = xxe.a(new rt4(this) { // from class: hl8
            public final /* synthetic */ jl8 b;

            {
                this.b = this;
            }

            @Override // rt4
            public final Object invoke() {
                byte b2 = b;
                jl8 jl8Var = this.b;
                switch (b2) {
                    case 0:
                        return jl8Var.b.a();
                    default:
                        lda[] ldaVarArr = (lda[]) jl8Var.j.getValue();
                        ldaVarArr.getClass();
                        int hashCode = (jl8Var.a().hashCode() * 31) + Arrays.hashCode(ldaVarArr);
                        int f = jl8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = jl8Var.i(jl8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = jl8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    j4f e = jl8Var.i(jl8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = xxe.a(new il8(this));
        final byte b2 = 1;
        this.k = xxe.a(new rt4(this) { // from class: hl8
            public final /* synthetic */ jl8 b;

            {
                this.b = this;
            }

            @Override // rt4
            public final Object invoke() {
                byte b22 = b2;
                jl8 jl8Var = this.b;
                switch (b22) {
                    case 0:
                        return jl8Var.b.a();
                    default:
                        lda[] ldaVarArr = (lda[]) jl8Var.j.getValue();
                        ldaVarArr.getClass();
                        int hashCode = (jl8Var.a().hashCode() * 31) + Arrays.hashCode(ldaVarArr);
                        int f = jl8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = jl8Var.i(jl8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = jl8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    j4f e = jl8Var.i(jl8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // lda
    public final String a() {
        return this.a;
    }

    @Override // j81
    public final Set b() {
        return this.h.keySet();
    }

    @Override // lda
    public final boolean c() {
        return false;
    }

    @Override // lda
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // lda
    public final j4f e() {
        return wib.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof jl8) {
            lda ldaVar = (lda) obj;
            if (this.a.equals(ldaVar.a()) && Arrays.equals((lda[]) this.j.getValue(), (lda[]) ((jl8) obj).j.getValue())) {
                int f = ldaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (vu5.a(i(i).a(), ldaVar.i(i).a()) && vu5.a(i(i).e(), ldaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // lda
    public final int f() {
        return this.c;
    }

    @Override // lda
    public final String g(int i) {
        return this.e[i];
    }

    @Override // lda
    public final List getAnnotations() {
        return g44.a;
    }

    @Override // lda
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? g44.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // lda
    public final lda i(int i) {
        return ((j06[]) this.i.getValue())[i].d();
    }

    @Override // lda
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
        return vm2.f(x2f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
