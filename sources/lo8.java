// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lo8 implements gga, h91 {
    public final String a;
    public final ky4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final y76 i;
    public final y76 j;
    public final y76 k;

    /* JADX WARN: Multi-variable type inference failed */
    public lo8(String str, ky4 ky4Var, int i) {
        this.a = str;
        this.b = ky4Var;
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
        this.h = i54.a;
        this.i = e1f.a(new bv4(this) { // from class: jo8
            public final /* synthetic */ lo8 b;

            {
                this.b = this;
            }

            @Override // bv4
            public final Object invoke() {
                byte b2 = b;
                lo8 lo8Var = this.b;
                switch (b2) {
                    case 0:
                        return lo8Var.b.a();
                    default:
                        gga[] ggaVarArr = (gga[]) lo8Var.j.getValue();
                        ggaVarArr.getClass();
                        int hashCode = (lo8Var.a().hashCode() * 31) + Arrays.hashCode(ggaVarArr);
                        int f = lo8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = lo8Var.i(lo8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = lo8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    s7f e = lo8Var.i(lo8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = e1f.a(new ko8(this));
        final byte b2 = 1;
        this.k = e1f.a(new bv4(this) { // from class: jo8
            public final /* synthetic */ lo8 b;

            {
                this.b = this;
            }

            @Override // bv4
            public final Object invoke() {
                byte b22 = b2;
                lo8 lo8Var = this.b;
                switch (b22) {
                    case 0:
                        return lo8Var.b.a();
                    default:
                        gga[] ggaVarArr = (gga[]) lo8Var.j.getValue();
                        ggaVarArr.getClass();
                        int hashCode = (lo8Var.a().hashCode() * 31) + Arrays.hashCode(ggaVarArr);
                        int f = lo8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = lo8Var.i(lo8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = lo8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    s7f e = lo8Var.i(lo8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // gga
    public final String a() {
        return this.a;
    }

    @Override // h91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // gga
    public final boolean c() {
        return false;
    }

    @Override // gga
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // gga
    public final s7f e() {
        return cmb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof lo8) {
            gga ggaVar = (gga) obj;
            if (this.a.equals(ggaVar.a()) && Arrays.equals((gga[]) this.j.getValue(), (gga[]) ((lo8) obj).j.getValue())) {
                int f = ggaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (fx5.a(i(i).a(), ggaVar.i(i).a()) && fx5.a(i(i).e(), ggaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // gga
    public final int f() {
        return this.c;
    }

    @Override // gga
    public final String g(int i) {
        return this.e[i];
    }

    @Override // gga
    public final List getAnnotations() {
        return h54.a;
    }

    @Override // gga
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? h54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // gga
    public final gga i(int i) {
        return ((v26[]) this.i.getValue())[i].d();
    }

    @Override // gga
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
        return sn2.f(j6f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
