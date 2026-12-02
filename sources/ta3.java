// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ta3 extends x61 {
    public final /* synthetic */ ua3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta3(ua3 ua3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = ua3Var;
    }

    @Override // x61
    public final int b() {
        return es7.s3;
    }

    @Override // x61
    public final void c(int i, boolean z) {
        int i2;
        wa3 wa3Var = (wa3) this.f0.e;
        if (!z) {
            wa3Var.t1();
            return;
        }
        if (i < 0 || i >= wa3Var.o3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            va3[] va3VarArr = wa3Var.o3;
            i2 = -1;
            if (i3 >= va3VarArr.length) {
                i3 = -1;
                break;
            } else if (va3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < wa3Var.k3.size()) {
                ra3 ra3Var = (ra3) wa3Var.k3.get(i4);
                if (ra3Var != null && ra3Var.a == 2 && ra3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            wa3Var.k1(new fe(i2, (byte) 2), 0, true);
        } else {
            wa3Var.t1();
        }
    }

    @Override // x61
    public final int d() {
        return 10;
    }
}
