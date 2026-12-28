// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gp8 implements uga, q91 {
    public final String a;
    public final c05 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final c96 i;
    public final c96 j;
    public final c96 k;

    /* JADX WARN: Multi-variable type inference failed */
    public gp8(String str, c05 c05Var, int i) {
        this.a = str;
        this.b = c05Var;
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
        this.h = d64.a;
        this.i = oqh.a(new uw4(this) { // from class: ep8
            public final /* synthetic */ gp8 b;

            {
                this.b = this;
            }

            @Override // uw4
            public final Object invoke() {
                byte b2 = b;
                gp8 gp8Var = this.b;
                switch (b2) {
                    case 0:
                        return gp8Var.b.a();
                    default:
                        uga[] ugaVarArr = (uga[]) gp8Var.j.getValue();
                        ugaVarArr.getClass();
                        int hashCode = (gp8Var.a().hashCode() * 31) + Arrays.hashCode(ugaVarArr);
                        int f = gp8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = gp8Var.i(gp8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = gp8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    gxh e = gp8Var.i(gp8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = oqh.a(new fp8(this));
        final byte b2 = 1;
        this.k = oqh.a(new uw4(this) { // from class: ep8
            public final /* synthetic */ gp8 b;

            {
                this.b = this;
            }

            @Override // uw4
            public final Object invoke() {
                byte b22 = b2;
                gp8 gp8Var = this.b;
                switch (b22) {
                    case 0:
                        return gp8Var.b.a();
                    default:
                        uga[] ugaVarArr = (uga[]) gp8Var.j.getValue();
                        ugaVarArr.getClass();
                        int hashCode = (gp8Var.a().hashCode() * 31) + Arrays.hashCode(ugaVarArr);
                        int f = gp8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = gp8Var.i(gp8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = gp8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    gxh e = gp8Var.i(gp8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // uga
    public final String a() {
        return this.a;
    }

    @Override // q91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // uga
    public final boolean c() {
        return false;
    }

    @Override // uga
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // uga
    public final gxh e() {
        return ylb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof gp8) {
            uga ugaVar = (uga) obj;
            if (this.a.equals(ugaVar.a()) && Arrays.equals((uga[]) this.j.getValue(), (uga[]) ((gp8) obj).j.getValue())) {
                int f = ugaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (uy5.a(i(i).a(), ugaVar.i(i).a()) && uy5.a(i(i).e(), ugaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // uga
    public final int f() {
        return this.c;
    }

    @Override // uga
    public final String g(int i) {
        return this.e[i];
    }

    @Override // uga
    public final List getAnnotations() {
        return c64.a;
    }

    @Override // uga
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? c64.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // uga
    public final uga i(int i) {
        return ((d46[]) this.i.getValue())[i].d();
    }

    @Override // uga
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
        return mn2.f(yvh.a(0, this.c), ", ", this.a.concat("("), ")", new z1((Object) this, (byte) 7), 24);
    }
}
