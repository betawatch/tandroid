// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pb3 extends l71 {
    public final /* synthetic */ qb3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb3(qb3 qb3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = qb3Var;
    }

    @Override // l71
    public final int b() {
        return sv7.s3;
    }

    @Override // l71
    public final void c(int i, boolean z) {
        int i2;
        sb3 sb3Var = (sb3) this.f0.e;
        if (!z) {
            sb3Var.t1();
            return;
        }
        if (i < 0 || i >= sb3Var.p3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            rb3[] rb3VarArr = sb3Var.p3;
            i2 = -1;
            if (i3 >= rb3VarArr.length) {
                i3 = -1;
                break;
            } else if (rb3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < sb3Var.l3.size()) {
                nb3 nb3Var = (nb3) sb3Var.l3.get(i4);
                if (nb3Var != null && nb3Var.a == 2 && nb3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            sb3Var.k1(new te(i2, (byte) 2), 0, true);
        } else {
            sb3Var.t1();
        }
    }

    @Override // l71
    public final int d() {
        return 10;
    }
}
