// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class h93 extends h71 {
    public final /* synthetic */ i93 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h93(i93 i93Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = i93Var;
    }

    @Override // h71
    public final int b() {
        return ws7.s3;
    }

    @Override // h71
    public final void c(int i, boolean z) {
        int i2;
        k93 k93Var = (k93) this.i0.e;
        if (!z) {
            k93Var.u1();
            return;
        }
        if (i < 0 || i >= k93Var.r3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            j93[] j93VarArr = k93Var.r3;
            i2 = -1;
            if (i3 >= j93VarArr.length) {
                i3 = -1;
                break;
            } else if (j93VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < k93Var.n3.size()) {
                f93 f93Var = (f93) k93Var.n3.get(i4);
                if (f93Var != null && f93Var.a == 2 && f93Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            k93Var.l1(new zf(i2, (byte) 3), 0, true);
        } else {
            k93Var.u1();
        }
    }

    @Override // h71
    public final int d() {
        return 10;
    }
}
