// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qd3 extends v81 {
    public final /* synthetic */ rd3 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd3(rd3 rd3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.i0 = rd3Var;
    }

    @Override // v81
    public final int b() {
        return q28.s3;
    }

    @Override // v81
    public final void c(int i, boolean z) {
        int i2;
        td3 td3Var = (td3) this.i0.e;
        if (!z) {
            td3Var.u1();
            return;
        }
        if (i < 0 || i >= td3Var.r3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            sd3[] sd3VarArr = td3Var.r3;
            i2 = -1;
            if (i3 >= sd3VarArr.length) {
                i3 = -1;
                break;
            } else if (sd3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < td3Var.n3.size()) {
                od3 od3Var = (od3) td3Var.n3.get(i4);
                if (od3Var != null && od3Var.a == 2 && od3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            td3Var.l1(new uf(i2, (byte) 3), 0, true);
        } else {
            td3Var.u1();
        }
    }

    @Override // v81
    public final int d() {
        return 10;
    }
}
