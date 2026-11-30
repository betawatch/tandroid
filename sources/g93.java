// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g93 extends a61 {
    public final /* synthetic */ h93 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g93(h93 h93Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = h93Var;
    }

    @Override // a61
    public final int b() {
        return lq7.s3;
    }

    @Override // a61
    public final void c(int i, boolean z) {
        int i2;
        j93 j93Var = (j93) this.f0.e;
        if (!z) {
            j93Var.p1();
            return;
        }
        if (i < 0 || i >= j93Var.o3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            i93[] i93VarArr = j93Var.o3;
            i2 = -1;
            if (i3 >= i93VarArr.length) {
                i3 = -1;
                break;
            } else if (i93VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < j93Var.k3.size()) {
                e93 e93Var = (e93) j93Var.k3.get(i4);
                if (e93Var != null && e93Var.a == 2 && e93Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            j93Var.i1(new yd(i2, (byte) 2), 0, true);
        } else {
            j93Var.p1();
        }
    }

    @Override // a61
    public final int d() {
        return 10;
    }
}
