// default package

import android.util.SparseIntArray;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class b84 extends u75 {
    public final boolean Q;
    public final SparseIntArray R;
    public final SparseIntArray S;
    public int T;
    public int U;
    public int V;
    public int W;

    public b84(int i, boolean z) {
        super(i);
        this.R = new SparseIntArray();
        this.S = new SparseIntArray();
        this.Q = z;
    }

    public static jqa A1(jqa jqaVar) {
        if (jqaVar == null) {
            return null;
        }
        float f = jqaVar.a;
        float f2 = 100.0f;
        if (f == 0.0f) {
            jqaVar.a = 100.0f;
            f = 100.0f;
        }
        float f3 = jqaVar.b;
        if (f3 == 0.0f) {
            jqaVar.b = 100.0f;
        } else {
            f2 = f3;
        }
        float f4 = f / f2;
        if (f4 <= 4.0f && f4 >= 0.2f) {
            return jqaVar;
        }
        float max = Math.max(f, f2);
        jqaVar.a = max;
        jqaVar.b = max;
        return jqaVar;
    }

    public jqa B1(int i) {
        return new jqa(100.0f, 100.0f);
    }

    public final boolean C1(int i) {
        z1();
        return this.S.get(i, ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE;
    }

    @Override // u75, fb9
    public final int H(xh2 xh2Var, rb9 rb9Var) {
        return rb9Var.b();
    }

    @Override // u75, fb9
    public final int u(xh2 xh2Var, rb9 rb9Var) {
        return 1;
    }

    @Override // u75, e76, fb9
    public final boolean x0() {
        return false;
    }

    public final void z1() {
        int i;
        int min;
        boolean z;
        float f;
        SparseIntArray sparseIntArray = this.R;
        if (sparseIntArray.size() == z() && this.W == this.m && this.T == this.J) {
            return;
        }
        int i2 = this.m;
        this.W = i2;
        float f2 = i2;
        if (f2 == 0.0f) {
            f2 = 100.0f;
        }
        sparseIntArray.clear();
        SparseIntArray sparseIntArray2 = this.S;
        sparseIntArray2.clear();
        boolean z2 = false;
        this.V = 0;
        this.U = 0;
        int z3 = z();
        this.T = z3;
        if (z3 == 0) {
            return;
        }
        int M = hl.M(100.0f);
        int i3 = this.J;
        boolean z4 = this.Q;
        int i4 = z3 + (z4 ? 1 : 0);
        int i5 = 0;
        int i6 = 0;
        int i7 = i3;
        while (i5 < i4) {
            jqa A1 = i5 < z3 ? A1(B1(i5)) : null;
            if (A1 == null) {
                z = i6 != 0 ? true : z2;
                i = M;
                min = i3;
            } else {
                i = M;
                min = Math.min(i3, (int) Math.floor((((A1.a / A1.b) * M) / f2) * i3));
                boolean z5 = i7 < min || (min > 33 && i7 < min + (-15));
                if (A1.c) {
                    sparseIntArray.put(i5, i7);
                    this.V++;
                    f = f2;
                    i7 = i3;
                    i6 = 0;
                    i5++;
                    M = i;
                    f2 = f;
                    z2 = false;
                } else {
                    z = z5;
                }
            }
            if (z) {
                if (i7 == 0 || i6 == 0) {
                    f = f2;
                } else {
                    int i8 = i7 / i6;
                    int i9 = i5 - i6;
                    f = f2;
                    int i10 = i9;
                    while (true) {
                        int i11 = i9 + i6;
                        if (i10 >= i11) {
                            break;
                        }
                        if (i10 == i11 - 1) {
                            sparseIntArray.put(i10, sparseIntArray.get(i10) + i7);
                        } else {
                            sparseIntArray.put(i10, sparseIntArray.get(i10) + i8);
                        }
                        i7 -= i8;
                        i10++;
                    }
                    sparseIntArray2.put(i5 - 1, this.V);
                }
                if (i5 == z3) {
                    break;
                }
                this.V++;
                i7 = i3;
                i6 = 0;
            } else {
                f = f2;
                if (i7 < min) {
                    min = i7;
                }
            }
            if (this.V == 0) {
                this.U = Math.max(this.U, i5);
            }
            if (i5 == z3 - 1 && !z4) {
                sparseIntArray2.put(i5, this.V);
            }
            i6++;
            i7 -= min;
            sparseIntArray.put(i5, min);
            i5++;
            M = i;
            f2 = f;
            z2 = false;
        }
        this.V++;
    }
}
