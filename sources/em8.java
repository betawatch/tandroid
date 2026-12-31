// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class em8 implements hca, f91 {
    public final String a;
    public final nx4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final v56 i;
    public final v56 j;
    public final v56 k;

    /* JADX WARN: Multi-variable type inference failed */
    public em8(String str, nx4 nx4Var, int i) {
        this.a = str;
        this.b = nx4Var;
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
        this.i = h2i.a(new fu4(this) { // from class: cm8
            public final /* synthetic */ em8 b;

            {
                this.b = this;
            }

            @Override // fu4
            public final Object invoke() {
                byte b2 = b;
                em8 em8Var = this.b;
                switch (b2) {
                    case 0:
                        return em8Var.b.a();
                    default:
                        hca[] hcaVarArr = (hca[]) em8Var.j.getValue();
                        hcaVarArr.getClass();
                        int hashCode = (em8Var.a().hashCode() * 31) + Arrays.hashCode(hcaVarArr);
                        int f = em8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = em8Var.i(em8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = em8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    z8i e = em8Var.i(em8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = h2i.a(new dm8(this));
        final byte b2 = 1;
        this.k = h2i.a(new fu4(this) { // from class: cm8
            public final /* synthetic */ em8 b;

            {
                this.b = this;
            }

            @Override // fu4
            public final Object invoke() {
                byte b22 = b2;
                em8 em8Var = this.b;
                switch (b22) {
                    case 0:
                        return em8Var.b.a();
                    default:
                        hca[] hcaVarArr = (hca[]) em8Var.j.getValue();
                        hcaVarArr.getClass();
                        int hashCode = (em8Var.a().hashCode() * 31) + Arrays.hashCode(hcaVarArr);
                        int f = em8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = em8Var.i(em8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = em8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    z8i e = em8Var.i(em8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // hca
    public final String a() {
        return this.a;
    }

    @Override // f91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // hca
    public final boolean c() {
        return false;
    }

    @Override // hca
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // hca
    public final z8i e() {
        return pgb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof em8) {
            hca hcaVar = (hca) obj;
            if (this.a.equals(hcaVar.a()) && Arrays.equals((hca[]) this.j.getValue(), (hca[]) ((em8) obj).j.getValue())) {
                int f = hcaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (lv5.a(i(i).a(), hcaVar.i(i).a()) && lv5.a(i(i).e(), hcaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hca
    public final int f() {
        return this.c;
    }

    @Override // hca
    public final String g(int i) {
        return this.e[i];
    }

    @Override // hca
    public final List getAnnotations() {
        return f44.a;
    }

    @Override // hca
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? f44.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // hca
    public final hca i(int i) {
        return ((t06[]) this.i.getValue())[i].d();
    }

    @Override // hca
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
        return zl2.f(r7i.a(0, this.c), ", ", this.a.concat("("), ")", new z1((Object) this, (byte) 7), 24);
    }
}
