// default package

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lp8 implements lha, k91 {
    public final String a;
    public final yy4 b;
    public final byte c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Map h;
    public final u86 i;
    public final u86 j;
    public final u86 k;

    /* JADX WARN: Multi-variable type inference failed */
    public lp8(String str, yy4 yy4Var, int i) {
        this.a = str;
        this.b = yy4Var;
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
        this.h = w54.a;
        this.i = y2f.a(new ov4(this) { // from class: jp8
            public final /* synthetic */ lp8 b;

            {
                this.b = this;
            }

            @Override // ov4
            public final Object invoke() {
                byte b2 = b;
                lp8 lp8Var = this.b;
                switch (b2) {
                    case 0:
                        return lp8Var.b.a();
                    default:
                        lha[] lhaVarArr = (lha[]) lp8Var.j.getValue();
                        lhaVarArr.getClass();
                        int hashCode = (lp8Var.a().hashCode() * 31) + Arrays.hashCode(lhaVarArr);
                        int f = lp8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = lp8Var.i(lp8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = lp8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    n9f e = lp8Var.i(lp8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
        this.j = y2f.a(new kp8(this));
        final byte b2 = 1;
        this.k = y2f.a(new ov4(this) { // from class: jp8
            public final /* synthetic */ lp8 b;

            {
                this.b = this;
            }

            @Override // ov4
            public final Object invoke() {
                byte b22 = b2;
                lp8 lp8Var = this.b;
                switch (b22) {
                    case 0:
                        return lp8Var.b.a();
                    default:
                        lha[] lhaVarArr = (lha[]) lp8Var.j.getValue();
                        lhaVarArr.getClass();
                        int hashCode = (lp8Var.a().hashCode() * 31) + Arrays.hashCode(lhaVarArr);
                        int f = lp8Var.f();
                        int i4 = 1;
                        while (true) {
                            int i5 = 0;
                            if (f > 0) {
                                int i6 = f - 1;
                                int i7 = i4 * 31;
                                String a = lp8Var.i(lp8Var.f() - f).a();
                                if (a != null) {
                                    i5 = a.hashCode();
                                }
                                i4 = i7 + i5;
                                f = i6;
                            } else {
                                int f2 = lp8Var.f();
                                int i8 = 1;
                                while (true) {
                                    if (!(f2 > 0)) {
                                        return Integer.valueOf((((hashCode * 31) + i4) * 31) + i8);
                                    }
                                    int i9 = f2 - 1;
                                    int i10 = i8 * 31;
                                    n9f e = lp8Var.i(lp8Var.f() - f2).e();
                                    i8 = i10 + (e != null ? e.hashCode() : 0);
                                    f2 = i9;
                                }
                            }
                        }
                }
            }
        });
    }

    @Override // lha
    public final String a() {
        return this.a;
    }

    @Override // k91
    public final Set b() {
        return this.h.keySet();
    }

    @Override // lha
    public final boolean c() {
        return false;
    }

    @Override // lha
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // lha
    public final n9f e() {
        return onb.b;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof lp8) {
            lha lhaVar = (lha) obj;
            if (this.a.equals(lhaVar.a()) && Arrays.equals((lha[]) this.j.getValue(), (lha[]) ((lp8) obj).j.getValue())) {
                int f = lhaVar.f();
                byte b = this.c;
                if (b == f) {
                    for (0; i < b; i + 1) {
                        i = (by5.a(i(i).a(), lhaVar.i(i).a()) && by5.a(i(i).e(), lhaVar.i(i).e())) ? i + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // lha
    public final int f() {
        return this.c;
    }

    @Override // lha
    public final String g(int i) {
        return this.e[i];
    }

    @Override // lha
    public final List getAnnotations() {
        return v54.a;
    }

    @Override // lha
    public final List h(int i) {
        List list = this.f[i];
        return list == null ? v54.a : list;
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // lha
    public final lha i(int i) {
        return ((r36[]) this.i.getValue())[i].d();
    }

    @Override // lha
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
        return eo2.f(d8f.a(0, this.c), ", ", this.a.concat("("), ")", new a2((Object) this, (byte) 7), 24);
    }
}
