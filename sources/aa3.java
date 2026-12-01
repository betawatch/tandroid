// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class aa3 extends l61 {
    public final /* synthetic */ ba3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa3(ba3 ba3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = ba3Var;
    }

    @Override // l61
    public final int b() {
        return or7.s3;
    }

    @Override // l61
    public final void c(int i, boolean z) {
        int i2;
        da3 da3Var = (da3) this.f0.e;
        if (!z) {
            da3Var.s1();
            return;
        }
        if (i < 0 || i >= da3Var.o3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            ca3[] ca3VarArr = da3Var.o3;
            i2 = -1;
            if (i3 >= ca3VarArr.length) {
                i3 = -1;
                break;
            } else if (ca3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < da3Var.k3.size()) {
                y93 y93Var = (y93) da3Var.k3.get(i4);
                if (y93Var != null && y93Var.a == 2 && y93Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            da3Var.j1(new xd(i2, (byte) 2), 0, true);
        } else {
            da3Var.s1();
        }
    }

    @Override // l61
    public final int d() {
        return 10;
    }
}
