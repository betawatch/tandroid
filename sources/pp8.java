// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pp8 implements pha, k91 {
    public final String a;
    public final bz4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final x86 i;
    public final x86 j;
    public final x86 k;

    /* JADX WARN: Multi-variable type inference failed */
    public pp8(String str, bz4 bz4Var, int i) {
        this.a = str;
        this.b = bz4Var;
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
        this.h = z54.a;
        this.i = k3f.a(new rv4(this) { // from class: np8
            public final /* synthetic */ pp8 b;

            {
                this.b = this;
            }

            @Override // rv4
            public final Object invoke() {
                byte b2 = b;
                pp8 pp8Var = this.b;
                switch (b2) {
                    case 0:
                        return pp8Var.b.a();
                    default:
                        pha[] phaVarArr = (pha[]) pp8Var.j.getValue();
                        phaVarArr.getClass();
                        int hashCode = (pp8Var.a().hashCode() * 31) + Arrays.hashCode(phaVarArr);
                        int f = pp8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = pp8Var.i(pp8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = pp8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    z9f e = pp8Var.i(pp8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = k3f.a(new op8(this));
        final byte b2 = 1;
        this.k = k3f.a(new rv4(this) { // from class: np8
            public final /* synthetic */ pp8 b;

            {
                this.b = this;
            }

            @Override // rv4
            public final Object invoke() {
                byte b22 = b2;
                pp8 pp8Var = this.b;
                switch (b22) {
                    case 0:
                        return pp8Var.b.a();
                    default:
                        pha[] phaVarArr = (pha[]) pp8Var.j.getValue();
                        phaVarArr.getClass();
                        int hashCode = (pp8Var.a().hashCode() * 31) + Arrays.hashCode(phaVarArr);
                        int f = pp8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = pp8Var.i(pp8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = pp8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    z9f e = pp8Var.i(pp8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // pha
    public final String a() {
        return this.a;
    }

    @Override // k91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // pha
    public final boolean c() {
        return false;
    }

    @Override // pha
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // pha
    public final z9f e() {
        return ynb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof pp8) {
            pha phaVar = (pha) obj;
            if (this.a.equals(phaVar.a()) && Arrays.equals((pha[]) this.j.getValue(), (pha[]) ((pp8) obj).j.getValue())) {
                int f = phaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (ey5.a(i(i).a(), phaVar.i(i).a()) && ey5.a(i(i).e(), phaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // pha
    public final int f() {
        return this.c;
    }

    @Override // pha
    public final String g(int i) {
        return this.e[i];
    }

    @Override // pha
    public final List getAnnotations() {
        return y54.a;
    }

    @Override // pha
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? y54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // pha
    public final pha i(int i) {
        return ((u36[]) this.i.getValue())[i].d();
    }

    @Override // pha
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
        return eo2.f(p8f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
