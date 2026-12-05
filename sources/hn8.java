// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hn8 implements ifa, w81 {
    public final String a;
    public final cy4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final o66 i;
    public final o66 j;
    public final o66 k;

    /* JADX WARN: Multi-variable type inference failed */
    public hn8(String str, cy4 cy4Var, int i) {
        this.a = str;
        this.b = cy4Var;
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
        this.i = m0f.a(new tu4(this) { // from class: fn8
            public final /* synthetic */ hn8 b;

            {
                this.b = this;
            }

            @Override // tu4
            public final Object invoke() {
                byte b2 = b;
                hn8 hn8Var = this.b;
                switch (b2) {
                    case 0:
                        return hn8Var.b.a();
                    default:
                        ifa[] ifaVarArr = (ifa[]) hn8Var.j.getValue();
                        ifaVarArr.getClass();
                        int hashCode = (hn8Var.a().hashCode() * 31) + Arrays.hashCode(ifaVarArr);
                        int f = hn8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = hn8Var.i(hn8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = hn8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    c7f e = hn8Var.i(hn8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = m0f.a(new gn8(this));
        final byte b2 = 1;
        this.k = m0f.a(new tu4(this) { // from class: fn8
            public final /* synthetic */ hn8 b;

            {
                this.b = this;
            }

            @Override // tu4
            public final Object invoke() {
                byte b22 = b2;
                hn8 hn8Var = this.b;
                switch (b22) {
                    case 0:
                        return hn8Var.b.a();
                    default:
                        ifa[] ifaVarArr = (ifa[]) hn8Var.j.getValue();
                        ifaVarArr.getClass();
                        int hashCode = (hn8Var.a().hashCode() * 31) + Arrays.hashCode(ifaVarArr);
                        int f = hn8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = hn8Var.i(hn8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = hn8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    c7f e = hn8Var.i(hn8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // ifa
    public final String a() {
        return this.a;
    }

    @Override // w81
    public final Set b() {
        return this.h.keySet();
    }

    @Override // ifa
    public final boolean c() {
        return false;
    }

    @Override // ifa
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // ifa
    public final c7f e() {
        return dlb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof hn8) {
            ifa ifaVar = (ifa) obj;
            if (this.a.equals(ifaVar.a()) && Arrays.equals((ifa[]) this.j.getValue(), (ifa[]) ((hn8) obj).j.getValue())) {
                int f = ifaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (yv5.a(i(i).a(), ifaVar.i(i).a()) && yv5.a(i(i).e(), ifaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ifa
    public final int f() {
        return this.c;
    }

    @Override // ifa
    public final String g(int i) {
        return this.e[i];
    }

    @Override // ifa
    public final List getAnnotations() {
        return b54.a;
    }

    @Override // ifa
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? b54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // ifa
    public final ifa i(int i) {
        return ((n16[]) this.i.getValue())[i].d();
    }

    @Override // ifa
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
        return jn2.f(p5f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
