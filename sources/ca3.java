// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ca3 extends z61 {
    public final /* synthetic */ da3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca3(da3 da3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = da3Var;
    }

    @Override // z61
    public final int b() {
        return op7.s3;
    }

    @Override // z61
    public final void c(int i, boolean z) {
        int i2;
        fa3 fa3Var = (fa3) this.f0.e;
        if (!z) {
            fa3Var.o1();
            return;
        }
        if (i < 0 || i >= fa3Var.o3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            ea3[] ea3VarArr = fa3Var.o3;
            i2 = -1;
            if (i3 >= ea3VarArr.length) {
                i3 = -1;
                break;
            } else if (ea3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < fa3Var.k3.size()) {
                aa3 aa3Var = (aa3) fa3Var.k3.get(i4);
                if (aa3Var != null && aa3Var.a == 2 && aa3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            fa3Var.h1(new ye(i2, (byte) 2), 0, true);
        } else {
            fa3Var.o1();
        }
    }

    @Override // z61
    public final int d() {
        return 10;
    }
}
