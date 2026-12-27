// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qx8 implements xqa, va1 {
    public final String a;
    public final d45 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final ef6 i;
    public final ef6 j;
    public final ef6 k;

    /* JADX WARN: Multi-variable type inference failed */
    public qx8(String str, d45 d45Var, int i) {
        this.a = str;
        this.b = d45Var;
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
        this.h = t94.a;
        this.i = wzg.a(new u05(this) { // from class: ox8
            public final /* synthetic */ qx8 b;

            {
                this.b = this;
            }

            @Override // u05
            public final Object invoke() {
                byte b2 = b;
                qx8 qx8Var = this.b;
                switch (b2) {
                    case 0:
                        return qx8Var.b.a();
                    default:
                        xqa[] xqaVarArr = (xqa[]) qx8Var.j.getValue();
                        xqaVarArr.getClass();
                        int hashCode = (qx8Var.a().hashCode() * 31) + Arrays.hashCode(xqaVarArr);
                        int f = qx8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = qx8Var.i(qx8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = qx8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    q6h e = qx8Var.i(qx8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = wzg.a(new px8(this));
        final byte b2 = 1;
        this.k = wzg.a(new u05(this) { // from class: ox8
            public final /* synthetic */ qx8 b;

            {
                this.b = this;
            }

            @Override // u05
            public final Object invoke() {
                byte b22 = b2;
                qx8 qx8Var = this.b;
                switch (b22) {
                    case 0:
                        return qx8Var.b.a();
                    default:
                        xqa[] xqaVarArr = (xqa[]) qx8Var.j.getValue();
                        xqaVarArr.getClass();
                        int hashCode = (qx8Var.a().hashCode() * 31) + Arrays.hashCode(xqaVarArr);
                        int f = qx8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = qx8Var.i(qx8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = qx8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    q6h e = qx8Var.i(qx8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // xqa
    public final String a() {
        return this.a;
    }

    @Override // va1
    public final Set b() {
        return this.h.keySet();
    }

    @Override // xqa
    public final boolean c() {
        return false;
    }

    @Override // xqa
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // xqa
    public final q6h e() {
        return mxb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof qx8) {
            xqa xqaVar = (xqa) obj;
            if (this.a.equals(xqaVar.a()) && Arrays.equals((xqa[]) this.j.getValue(), (xqa[]) ((qx8) obj).j.getValue())) {
                int f = xqaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (i46.a(i(i).a(), xqaVar.i(i).a()) && i46.a(i(i).e(), xqaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // xqa
    public final int f() {
        return this.c;
    }

    @Override // xqa
    public final String g(int i) {
        return this.e[i];
    }

    @Override // xqa
    public final List getAnnotations() {
        return s94.a;
    }

    @Override // xqa
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? s94.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // xqa
    public final xqa i(int i) {
        return ((aa6[]) this.i.getValue())[i].d();
    }

    @Override // xqa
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
        return bq2.f(h5h.a(0, this.c), ", ", this.a.concat("("), ")", new z1((Object) this, (byte) 7), 24);
    }
}
