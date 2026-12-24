// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kb3 extends i71 {
    public final /* synthetic */ lb3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb3(lb3 lb3Var, Context context, int i, int[] iArr, int[] iArr2) {
        super(context, i, iArr, 1, iArr2);
        this.f0 = lb3Var;
    }

    @Override // i71
    public final int b() {
        return xw7.s3;
    }

    @Override // i71
    public final void c(int i, boolean z) {
        int i2;
        nb3 nb3Var = (nb3) this.f0.e;
        if (!z) {
            nb3Var.u1();
            return;
        }
        if (i < 0 || i >= nb3Var.o3.length) {
            return;
        }
        int i3 = 0;
        while (true) {
            mb3[] mb3VarArr = nb3Var.o3;
            i2 = -1;
            if (i3 >= mb3VarArr.length) {
                i3 = -1;
                break;
            } else if (mb3VarArr[i3].d == i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = 0;
        while (true) {
            if (i4 < nb3Var.k3.size()) {
                ib3 ib3Var = (ib3) nb3Var.k3.get(i4);
                if (ib3Var != null && ib3Var.a == 2 && ib3Var.h == i3) {
                    i2 = i4;
                    break;
                }
                i4++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            nb3Var.l1(new te(i2, (byte) 3), 0, true);
        } else {
            nb3Var.u1();
        }
    }

    @Override // i71
    public final int d() {
        return 10;
    }
}
