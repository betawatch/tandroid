// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class op8 implements oha, k91 {
    public final String a;
    public final az4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final w86 i;
    public final w86 j;
    public final w86 k;

    /* JADX WARN: Multi-variable type inference failed */
    public op8(String str, az4 az4Var, int i) {
        this.a = str;
        this.b = az4Var;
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
        this.h = y54.a;
        this.i = i3f.a(new qv4(this) { // from class: mp8
            public final /* synthetic */ op8 b;

            {
                this.b = this;
            }

            @Override // qv4
            public final Object invoke() {
                byte b2 = b;
                op8 op8Var = this.b;
                switch (b2) {
                    case 0:
                        return op8Var.b.a();
                    default:
                        oha[] ohaVarArr = (oha[]) op8Var.j.getValue();
                        ohaVarArr.getClass();
                        int hashCode = (op8Var.a().hashCode() * 31) + Arrays.hashCode(ohaVarArr);
                        int f = op8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = op8Var.i(op8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = op8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    x9f e = op8Var.i(op8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = i3f.a(new np8(this));
        final byte b2 = 1;
        this.k = i3f.a(new qv4(this) { // from class: mp8
            public final /* synthetic */ op8 b;

            {
                this.b = this;
            }

            @Override // qv4
            public final Object invoke() {
                byte b22 = b2;
                op8 op8Var = this.b;
                switch (b22) {
                    case 0:
                        return op8Var.b.a();
                    default:
                        oha[] ohaVarArr = (oha[]) op8Var.j.getValue();
                        ohaVarArr.getClass();
                        int hashCode = (op8Var.a().hashCode() * 31) + Arrays.hashCode(ohaVarArr);
                        int f = op8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = op8Var.i(op8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = op8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    x9f e = op8Var.i(op8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // oha
    public final String a() {
        return this.a;
    }

    @Override // k91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // oha
    public final boolean c() {
        return false;
    }

    @Override // oha
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // oha
    public final x9f e() {
        return vnb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof op8) {
            oha ohaVar = (oha) obj;
            if (this.a.equals(ohaVar.a()) && Arrays.equals((oha[]) this.j.getValue(), (oha[]) ((op8) obj).j.getValue())) {
                int f = ohaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (dy5.a(i(i).a(), ohaVar.i(i).a()) && dy5.a(i(i).e(), ohaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // oha
    public final int f() {
        return this.c;
    }

    @Override // oha
    public final String g(int i) {
        return this.e[i];
    }

    @Override // oha
    public final List getAnnotations() {
        return x54.a;
    }

    @Override // oha
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? x54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // oha
    public final oha i(int i) {
        return ((t36[]) this.i.getValue())[i].d();
    }

    @Override // oha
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
        return eo2.f(n8f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
