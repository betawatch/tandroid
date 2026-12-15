// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rp8 implements rha, k91 {
    public final String a;
    public final dz4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final z86 i;
    public final z86 j;
    public final z86 k;

    /* JADX WARN: Multi-variable type inference failed */
    public rp8(String str, dz4 dz4Var, int i) {
        this.a = str;
        this.b = dz4Var;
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
        this.i = m3f.a(new tv4(this) { // from class: pp8
            public final /* synthetic */ rp8 b;

            {
                this.b = this;
            }

            @Override // tv4
            public final Object invoke() {
                byte b2 = b;
                rp8 rp8Var = this.b;
                switch (b2) {
                    case 0:
                        return rp8Var.b.a();
                    default:
                        rha[] rhaVarArr = (rha[]) rp8Var.j.getValue();
                        rhaVarArr.getClass();
                        int hashCode = (rp8Var.a().hashCode() * 31) + Arrays.hashCode(rhaVarArr);
                        int f = rp8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = rp8Var.i(rp8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = rp8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    baf e = rp8Var.i(rp8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = m3f.a(new qp8(this));
        final byte b2 = 1;
        this.k = m3f.a(new tv4(this) { // from class: pp8
            public final /* synthetic */ rp8 b;

            {
                this.b = this;
            }

            @Override // tv4
            public final Object invoke() {
                byte b22 = b2;
                rp8 rp8Var = this.b;
                switch (b22) {
                    case 0:
                        return rp8Var.b.a();
                    default:
                        rha[] rhaVarArr = (rha[]) rp8Var.j.getValue();
                        rhaVarArr.getClass();
                        int hashCode = (rp8Var.a().hashCode() * 31) + Arrays.hashCode(rhaVarArr);
                        int f = rp8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = rp8Var.i(rp8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = rp8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    baf e = rp8Var.i(rp8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // rha
    public final String a() {
        return this.a;
    }

    @Override // k91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // rha
    public final boolean c() {
        return false;
    }

    @Override // rha
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // rha
    public final baf e() {
        return aob.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof rp8) {
            rha rhaVar = (rha) obj;
            if (this.a.equals(rhaVar.a()) && Arrays.equals((rha[]) this.j.getValue(), (rha[]) ((rp8) obj).j.getValue())) {
                int f = rhaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (gy5.a(i(i).a(), rhaVar.i(i).a()) && gy5.a(i(i).e(), rhaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // rha
    public final int f() {
        return this.c;
    }

    @Override // rha
    public final String g(int i) {
        return this.e[i];
    }

    @Override // rha
    public final List getAnnotations() {
        return y54.a;
    }

    @Override // rha
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? y54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // rha
    public final rha i(int i) {
        return ((w36[]) this.i.getValue())[i].d();
    }

    @Override // rha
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
        return eo2.f(r8f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
