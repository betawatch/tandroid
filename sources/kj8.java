// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kj8 implements u7a, z81 {
    public final String a;
    public final tv4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final q36 i;
    public final q36 j;
    public final q36 k;

    /* JADX WARN: Multi-variable type inference failed */
    public kj8(String str, tv4 tv4Var, int i) {
        this.a = str;
        this.b = tv4Var;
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
        this.h = n24.a;
        this.i = g2i.a(new ls4(this) { // from class: ij8
            public final /* synthetic */ kj8 b;

            {
                this.b = this;
            }

            @Override // ls4
            public final Object invoke() {
                byte b2 = b;
                kj8 kj8Var = this.b;
                switch (b2) {
                    case 0:
                        return kj8Var.b.a();
                    default:
                        u7a[] u7aVarArr = (u7a[]) kj8Var.j.getValue();
                        u7aVarArr.getClass();
                        int hashCode = (kj8Var.a().hashCode() * 31) + Arrays.hashCode(u7aVarArr);
                        int f = kj8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = kj8Var.i(kj8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = kj8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    lai e = kj8Var.i(kj8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = g2i.a(new jj8(this));
        final byte b2 = 1;
        this.k = g2i.a(new ls4(this) { // from class: ij8
            public final /* synthetic */ kj8 b;

            {
                this.b = this;
            }

            @Override // ls4
            public final Object invoke() {
                byte b22 = b2;
                kj8 kj8Var = this.b;
                switch (b22) {
                    case 0:
                        return kj8Var.b.a();
                    default:
                        u7a[] u7aVarArr = (u7a[]) kj8Var.j.getValue();
                        u7aVarArr.getClass();
                        int hashCode = (kj8Var.a().hashCode() * 31) + Arrays.hashCode(u7aVarArr);
                        int f = kj8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = kj8Var.i(kj8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = kj8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    lai e = kj8Var.i(kj8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // u7a
    public final String a() {
        return this.a;
    }

    @Override // z81
    public final Set b() {
        return this.h.keySet();
    }

    @Override // u7a
    public final boolean c() {
        return false;
    }

    @Override // u7a
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // u7a
    public final lai e() {
        return hbb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof kj8) {
            u7a u7aVar = (u7a) obj;
            if (this.a.equals(u7aVar.a()) && Arrays.equals((u7a[]) this.j.getValue(), (u7a[]) ((kj8) obj).j.getValue())) {
                int f = u7aVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (mt5.a(i(i).a(), u7aVar.i(i).a()) && mt5.a(i(i).e(), u7aVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // u7a
    public final int f() {
        return this.c;
    }

    @Override // u7a
    public final String g(int i) {
        return this.e[i];
    }

    @Override // u7a
    public final List getAnnotations() {
        return m24.a;
    }

    @Override // u7a
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? m24.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // u7a
    public final u7a i(int i) {
        return ((ry5[]) this.i.getValue())[i].d();
    }

    @Override // u7a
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
        return dl2.f(u7i.a(0, this.c), ", ", this.a.concat("("), ")", new z1((Object) this, (byte) 7), 24);
    }
}
