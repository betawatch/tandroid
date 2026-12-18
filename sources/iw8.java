// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iw8 implements opa, ba1 {
    public final String a;
    public final e35 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final de6 i;
    public final de6 j;
    public final de6 k;

    /* JADX WARN: Multi-variable type inference failed */
    public iw8(String str, e35 e35Var, int i) {
        this.a = str;
        this.b = e35Var;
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
        this.h = s84.a;
        this.i = aef.a(new vz4(this) { // from class: gw8
            public final /* synthetic */ iw8 b;

            {
                this.b = this;
            }

            @Override // vz4
            public final Object invoke() {
                byte b2 = b;
                iw8 iw8Var = this.b;
                switch (b2) {
                    case 0:
                        return iw8Var.b.a();
                    default:
                        opa[] opaVarArr = (opa[]) iw8Var.j.getValue();
                        opaVarArr.getClass();
                        int hashCode = (iw8Var.a().hashCode() * 31) + Arrays.hashCode(opaVarArr);
                        int f = iw8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = iw8Var.i(iw8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = iw8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    skf e = iw8Var.i(iw8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = aef.a(new hw8(this));
        final byte b2 = 1;
        this.k = aef.a(new vz4(this) { // from class: gw8
            public final /* synthetic */ iw8 b;

            {
                this.b = this;
            }

            @Override // vz4
            public final Object invoke() {
                byte b22 = b2;
                iw8 iw8Var = this.b;
                switch (b22) {
                    case 0:
                        return iw8Var.b.a();
                    default:
                        opa[] opaVarArr = (opa[]) iw8Var.j.getValue();
                        opaVarArr.getClass();
                        int hashCode = (iw8Var.a().hashCode() * 31) + Arrays.hashCode(opaVarArr);
                        int f = iw8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = iw8Var.i(iw8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = iw8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    skf e = iw8Var.i(iw8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // opa
    public final String a() {
        return this.a;
    }

    @Override // ba1
    public final Set b() {
        return this.h.keySet();
    }

    @Override // opa
    public final boolean c() {
        return false;
    }

    @Override // opa
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // opa
    public final skf e() {
        return svb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof iw8) {
            opa opaVar = (opa) obj;
            if (this.a.equals(opaVar.a()) && Arrays.equals((opa[]) this.j.getValue(), (opa[]) ((iw8) obj).j.getValue())) {
                int f = opaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (j36.a(i(i).a(), opaVar.i(i).a()) && j36.a(i(i).e(), opaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // opa
    public final int f() {
        return this.c;
    }

    @Override // opa
    public final String g(int i) {
        return this.e[i];
    }

    @Override // opa
    public final List getAnnotations() {
        return r84.a;
    }

    @Override // opa
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? r84.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // opa
    public final opa i(int i) {
        return ((a96[]) this.i.getValue())[i].d();
    }

    @Override // opa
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
        return hp2.f(njf.a(0, this.c), ", ", this.a.concat("("), ")", new z1((Object) this, (byte) 7), 24);
    }
}
