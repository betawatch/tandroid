// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qw8 implements ypa, ua1 {
    public final String a;
    public final c45 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final cf6 i;
    public final cf6 j;
    public final cf6 k;

    /* JADX WARN: Multi-variable type inference failed */
    public qw8(String str, c45 c45Var, int i) {
        this.a = str;
        this.b = c45Var;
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
        this.h = s94.a;
        this.i = iyg.a(new t05(this) { // from class: ow8
            public final /* synthetic */ qw8 b;

            {
                this.b = this;
            }

            @Override // t05
            public final Object invoke() {
                byte b2 = b;
                qw8 qw8Var = this.b;
                switch (b2) {
                    case 0:
                        return qw8Var.b.a();
                    default:
                        ypa[] ypaVarArr = (ypa[]) qw8Var.j.getValue();
                        ypaVarArr.getClass();
                        int hashCode = (qw8Var.a().hashCode() * 31) + Arrays.hashCode(ypaVarArr);
                        int f = qw8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = qw8Var.i(qw8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = qw8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    e5h e = qw8Var.i(qw8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = iyg.a(new pw8(this));
        final byte b2 = 1;
        this.k = iyg.a(new t05(this) { // from class: ow8
            public final /* synthetic */ qw8 b;

            {
                this.b = this;
            }

            @Override // t05
            public final Object invoke() {
                byte b22 = b2;
                qw8 qw8Var = this.b;
                switch (b22) {
                    case 0:
                        return qw8Var.b.a();
                    default:
                        ypa[] ypaVarArr = (ypa[]) qw8Var.j.getValue();
                        ypaVarArr.getClass();
                        int hashCode = (qw8Var.a().hashCode() * 31) + Arrays.hashCode(ypaVarArr);
                        int f = qw8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = qw8Var.i(qw8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = qw8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    e5h e = qw8Var.i(qw8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // ypa
    public final String a() {
        return this.a;
    }

    @Override // ua1
    public final Set b() {
        return this.h.keySet();
    }

    @Override // ypa
    public final boolean c() {
        return false;
    }

    @Override // ypa
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // ypa
    public final e5h e() {
        return owb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof qw8) {
            ypa ypaVar = (ypa) obj;
            if (this.a.equals(ypaVar.a()) && Arrays.equals((ypa[]) this.j.getValue(), (ypa[]) ((qw8) obj).j.getValue())) {
                int f = ypaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (g46.a(i(i).a(), ypaVar.i(i).a()) && g46.a(i(i).e(), ypaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ypa
    public final int f() {
        return this.c;
    }

    @Override // ypa
    public final String g(int i) {
        return this.e[i];
    }

    @Override // ypa
    public final List getAnnotations() {
        return r94.a;
    }

    @Override // ypa
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? r94.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // ypa
    public final ypa i(int i) {
        return ((y96[]) this.i.getValue())[i].d();
    }

    @Override // ypa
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
        return aq2.g(t3h.a(0, this.c), ", ", this.a.concat("("), ")", new z1((Object) this, (byte) 7), 24);
    }
}
