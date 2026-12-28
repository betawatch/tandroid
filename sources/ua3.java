// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ua3 extends s71 {
    public final /* synthetic */ va3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua3(va3 va3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = va3Var;
    }

    @Override // s71
    public final int b() {
        return yv7.s3;
    }

    @Override // s71
    public final void c(int i, boolean z) {
        int i2;
        xa3 xa3Var = (xa3) this.i0.e;
        if (!z) {
            xa3Var.u1();
            return;
        }
        if (i < 0 || i >= xa3Var.r3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            wa3[] wa3VarArr = xa3Var.r3;
            i2 = -1;
            if (i3 >= wa3VarArr.length) {
                i3 = -1;
                break;
            } else if (wa3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < xa3Var.n3.size()) {
                sa3 sa3Var = (sa3) xa3Var.n3.get(i4);
                if (sa3Var != null && sa3Var.a == 2 && sa3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            xa3Var.l1(new xf(i2, (byte) 3), 0, true);
        } else {
            xa3Var.u1();
        }
    }

    @Override // s71
    public final int d() {
        return 10;
    }
}
