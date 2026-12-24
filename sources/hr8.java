// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hr8 implements nja, h91 {
    public final String a;
    public final hz4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final l96 i;
    public final l96 j;
    public final l96 k;

    /* JADX WARN: Multi-variable type inference failed */
    public hr8(String str, hz4 hz4Var, int i) {
        this.a = str;
        this.b = hz4Var;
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
        this.h = x54.a;
        this.i = r6f.a(new yv4(this) { // from class: fr8
            public final /* synthetic */ hr8 b;

            {
                this.b = this;
            }

            @Override // yv4
            public final Object invoke() {
                byte b2 = b;
                hr8 hr8Var = this.b;
                switch (b2) {
                    case 0:
                        return hr8Var.b.a();
                    default:
                        nja[] njaVarArr = (nja[]) hr8Var.j.getValue();
                        njaVarArr.getClass();
                        int hashCode = (hr8Var.a().hashCode() * 31) + Arrays.hashCode(njaVarArr);
                        int f = hr8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = hr8Var.i(hr8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = hr8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    hdf e = hr8Var.i(hr8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = r6f.a(new gr8(this));
        final byte b2 = 1;
        this.k = r6f.a(new yv4(this) { // from class: fr8
            public final /* synthetic */ hr8 b;

            {
                this.b = this;
            }

            @Override // yv4
            public final Object invoke() {
                byte b22 = b2;
                hr8 hr8Var = this.b;
                switch (b22) {
                    case 0:
                        return hr8Var.b.a();
                    default:
                        nja[] njaVarArr = (nja[]) hr8Var.j.getValue();
                        njaVarArr.getClass();
                        int hashCode = (hr8Var.a().hashCode() * 31) + Arrays.hashCode(njaVarArr);
                        int f = hr8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = hr8Var.i(hr8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = hr8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    hdf e = hr8Var.i(hr8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // nja
    public final String a() {
        return this.a;
    }

    @Override // h91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // nja
    public final boolean c() {
        return false;
    }

    @Override // nja
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // nja
    public final hdf e() {
        return zpb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof hr8) {
            nja njaVar = (nja) obj;
            if (this.a.equals(njaVar.a()) && Arrays.equals((nja[]) this.j.getValue(), (nja[]) ((hr8) obj).j.getValue())) {
                int f = njaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (ry5.a(i(i).a(), njaVar.i(i).a()) && ry5.a(i(i).e(), njaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // nja
    public final int f() {
        return this.c;
    }

    @Override // nja
    public final String g(int i) {
        return this.e[i];
    }

    @Override // nja
    public final List getAnnotations() {
        return w54.a;
    }

    @Override // nja
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? w54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // nja
    public final nja i(int i) {
        return ((h46[]) this.i.getValue())[i].d();
    }

    @Override // nja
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
        return co2.f(ubf.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
