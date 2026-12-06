// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class on8 implements tfa, b91 {
    public final String a;
    public final iy4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final t66 i;
    public final t66 j;
    public final t66 k;

    /* JADX WARN: Multi-variable type inference failed */
    public on8(String str, iy4 iy4Var, int i) {
        this.a = str;
        this.b = iy4Var;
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
        this.h = g54.a;
        this.i = q0f.a(new yu4(this) { // from class: mn8
            public final /* synthetic */ on8 b;

            {
                this.b = this;
            }

            @Override // yu4
            public final Object invoke() {
                byte b2 = b;
                on8 on8Var = this.b;
                switch (b2) {
                    case 0:
                        return on8Var.b.a();
                    default:
                        tfa[] tfaVarArr = (tfa[]) on8Var.j.getValue();
                        tfaVarArr.getClass();
                        int hashCode = (on8Var.a().hashCode() * 31) + Arrays.hashCode(tfaVarArr);
                        int f = on8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = on8Var.i(on8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = on8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    g7f e = on8Var.i(on8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = q0f.a(new nn8(this));
        final byte b2 = 1;
        this.k = q0f.a(new yu4(this) { // from class: mn8
            public final /* synthetic */ on8 b;

            {
                this.b = this;
            }

            @Override // yu4
            public final Object invoke() {
                byte b22 = b2;
                on8 on8Var = this.b;
                switch (b22) {
                    case 0:
                        return on8Var.b.a();
                    default:
                        tfa[] tfaVarArr = (tfa[]) on8Var.j.getValue();
                        tfaVarArr.getClass();
                        int hashCode = (on8Var.a().hashCode() * 31) + Arrays.hashCode(tfaVarArr);
                        int f = on8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = on8Var.i(on8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = on8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    g7f e = on8Var.i(on8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // tfa
    public final String a() {
        return this.a;
    }

    @Override // b91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // tfa
    public final boolean c() {
        return false;
    }

    @Override // tfa
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // tfa
    public final g7f e() {
        return llb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof on8) {
            tfa tfaVar = (tfa) obj;
            if (this.a.equals(tfaVar.a()) && Arrays.equals((tfa[]) this.j.getValue(), (tfa[]) ((on8) obj).j.getValue())) {
                int f = tfaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (dw5.a(i(i).a(), tfaVar.i(i).a()) && dw5.a(i(i).e(), tfaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // tfa
    public final int f() {
        return this.c;
    }

    @Override // tfa
    public final String g(int i) {
        return this.e[i];
    }

    @Override // tfa
    public final List getAnnotations() {
        return f54.a;
    }

    @Override // tfa
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? f54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // tfa
    public final tfa i(int i) {
        return ((s16[]) this.i.getValue())[i].d();
    }

    @Override // tfa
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
        return nn2.f(t5f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
