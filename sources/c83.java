// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c83 extends b71 {
    public final /* synthetic */ d83 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c83(d83 d83Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = d83Var;
    }

    @Override // b71
    public final int b() {
        return jq7.s3;
    }

    @Override // b71
    public final void c(int i, boolean z) {
        int i2;
        f83 f83Var = (f83) this.i0.e;
        if (!z) {
            f83Var.u1();
            return;
        }
        if (i < 0 || i >= f83Var.r3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            e83[] e83VarArr = f83Var.r3;
            i2 = -1;
            if (i3 >= e83VarArr.length) {
                i3 = -1;
                break;
            } else if (e83VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < f83Var.n3.size()) {
                a83 a83Var = (a83) f83Var.n3.get(i4);
                if (a83Var != null && a83Var.a == 2 && a83Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            f83Var.l1(new zf(i2, (byte) 3), 0, true);
        } else {
            f83Var.u1();
        }
    }

    @Override // b71
    public final int d() {
        return 10;
    }
}
