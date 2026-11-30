// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d93 extends a61 {
    public final /* synthetic */ e93 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d93(e93 e93Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = e93Var;
    }

    @Override // a61
    public final int b() {
        return ep7.s3;
    }

    @Override // a61
    public final void c(int i, boolean z) {
        int i2;
        g93 g93Var = (g93) this.f0.e;
        if (!z) {
            g93Var.p1();
            return;
        }
        if (i < 0 || i >= g93Var.o3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            f93[] f93VarArr = g93Var.o3;
            i2 = -1;
            if (i3 >= f93VarArr.length) {
                i3 = -1;
                break;
            } else if (f93VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < g93Var.k3.size()) {
                b93 b93Var = (b93) g93Var.k3.get(i4);
                if (b93Var != null && b93Var.a == 2 && b93Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            g93Var.i1(new xd(i2, (byte) 2), 0, true);
        } else {
            g93Var.p1();
        }
    }

    @Override // a61
    public final int d() {
        return 10;
    }
}
