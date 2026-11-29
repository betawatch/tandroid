// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gj8 implements hba, y81 {
    public final String a;
    public final cw4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final e46 i;
    public final e46 j;
    public final e46 k;

    /* JADX WARN: Multi-variable type inference failed */
    public gj8(String str, cw4 cw4Var, int i) {
        this.a = str;
        this.b = cw4Var;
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
        this.h = d44.a;
        this.i = kve.a(new us4(this) { // from class: ej8
            public final /* synthetic */ gj8 b;

            {
                this.b = this;
            }

            @Override // us4
            public final Object invoke() {
                byte b2 = b;
                gj8 gj8Var = this.b;
                switch (b2) {
                    case 0:
                        return gj8Var.b.a();
                    default:
                        hba[] hbaVarArr = (hba[]) gj8Var.j.getValue();
                        hbaVarArr.getClass();
                        int hashCode = (gj8Var.a().hashCode() * 31) + Arrays.hashCode(hbaVarArr);
                        int f = gj8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = gj8Var.i(gj8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = gj8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    y1f e = gj8Var.i(gj8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = kve.a(new fj8(this));
        final byte b2 = 1;
        this.k = kve.a(new us4(this) { // from class: ej8
            public final /* synthetic */ gj8 b;

            {
                this.b = this;
            }

            @Override // us4
            public final Object invoke() {
                byte b22 = b2;
                gj8 gj8Var = this.b;
                switch (b22) {
                    case 0:
                        return gj8Var.b.a();
                    default:
                        hba[] hbaVarArr = (hba[]) gj8Var.j.getValue();
                        hbaVarArr.getClass();
                        int hashCode = (gj8Var.a().hashCode() * 31) + Arrays.hashCode(hbaVarArr);
                        int f = gj8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = gj8Var.i(gj8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = gj8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    y1f e = gj8Var.i(gj8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // hba
    public final String a() {
        return this.a;
    }

    @Override // y81
    public final Set b() {
        return this.h.keySet();
    }

    @Override // hba
    public final boolean c() {
        return false;
    }

    @Override // hba
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // hba
    public final y1f e() {
        return ugb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof gj8) {
            hba hbaVar = (hba) obj;
            if (this.a.equals(hbaVar.a()) && Arrays.equals((hba[]) this.j.getValue(), (hba[]) ((gj8) obj).j.getValue())) {
                int f = hbaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (pt5.a(i(i).a(), hbaVar.i(i).a()) && pt5.a(i(i).e(), hbaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hba
    public final int f() {
        return this.c;
    }

    @Override // hba
    public final String g(int i) {
        return this.e[i];
    }

    @Override // hba
    public final List getAnnotations() {
        return c44.a;
    }

    @Override // hba
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? c44.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // hba
    public final hba i(int i) {
        return ((dz5[]) this.i.getValue())[i].d();
    }

    @Override // hba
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
        return zm2.f(l0f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
