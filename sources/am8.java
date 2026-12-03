// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class am8 implements bea, w81 {
    public final String a;
    public final ux4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final f66 i;
    public final f66 j;
    public final f66 k;

    /* JADX WARN: Multi-variable type inference failed */
    public am8(String str, ux4 ux4Var, int i) {
        this.a = str;
        this.b = ux4Var;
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
        this.h = c54.a;
        this.i = vye.a(new lu4(this) { // from class: yl8
            public final /* synthetic */ am8 b;

            {
                this.b = this;
            }

            @Override // lu4
            public final Object invoke() {
                byte b2 = b;
                am8 am8Var = this.b;
                switch (b2) {
                    case 0:
                        return am8Var.b.a();
                    default:
                        bea[] beaVarArr = (bea[]) am8Var.j.getValue();
                        beaVarArr.getClass();
                        int hashCode = (am8Var.a().hashCode() * 31) + Arrays.hashCode(beaVarArr);
                        int f = am8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = am8Var.i(am8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = am8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    h5f e = am8Var.i(am8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = vye.a(new zl8(this));
        final byte b2 = 1;
        this.k = vye.a(new lu4(this) { // from class: yl8
            public final /* synthetic */ am8 b;

            {
                this.b = this;
            }

            @Override // lu4
            public final Object invoke() {
                byte b22 = b2;
                am8 am8Var = this.b;
                switch (b22) {
                    case 0:
                        return am8Var.b.a();
                    default:
                        bea[] beaVarArr = (bea[]) am8Var.j.getValue();
                        beaVarArr.getClass();
                        int hashCode = (am8Var.a().hashCode() * 31) + Arrays.hashCode(beaVarArr);
                        int f = am8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = am8Var.i(am8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = am8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    h5f e = am8Var.i(am8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // bea
    public final String a() {
        return this.a;
    }

    @Override // w81
    public final Set b() {
        return this.h.keySet();
    }

    @Override // bea
    public final boolean c() {
        return false;
    }

    @Override // bea
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // bea
    public final h5f e() {
        return qjb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof am8) {
            bea beaVar = (bea) obj;
            if (this.a.equals(beaVar.a()) && Arrays.equals((bea[]) this.j.getValue(), (bea[]) ((am8) obj).j.getValue())) {
                int f = beaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (qv5.a(i(i).a(), beaVar.i(i).a()) && qv5.a(i(i).e(), beaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // bea
    public final int f() {
        return this.c;
    }

    @Override // bea
    public final String g(int i) {
        return this.e[i];
    }

    @Override // bea
    public final List getAnnotations() {
        return b54.a;
    }

    @Override // bea
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? b54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // bea
    public final bea i(int i) {
        return ((e16[]) this.i.getValue())[i].d();
    }

    @Override // bea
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
        return kn2.f(v3f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
