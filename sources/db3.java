// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class db3 extends i71 {
    public final /* synthetic */ eb3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db3(eb3 eb3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = eb3Var;
    }

    @Override // i71
    public final int b() {
        return dv7.s3;
    }

    @Override // i71
    public final void c(int i, boolean z) {
        int i2;
        gb3 gb3Var = (gb3) this.f0.e;
        if (!z) {
            gb3Var.t1();
            return;
        }
        if (i < 0 || i >= gb3Var.p3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            fb3[] fb3VarArr = gb3Var.p3;
            i2 = -1;
            if (i3 >= fb3VarArr.length) {
                i3 = -1;
                break;
            } else if (fb3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < gb3Var.l3.size()) {
                bb3 bb3Var = (bb3) gb3Var.l3.get(i4);
                if (bb3Var != null && bb3Var.a == 2 && bb3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            gb3Var.k1(new te(i2, (byte) 2), 0, true);
        } else {
            gb3Var.t1();
        }
    }

    @Override // i71
    public final int d() {
        return 10;
    }
}
