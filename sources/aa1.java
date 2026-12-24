// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class aa1 extends c91 {
    public final /* synthetic */ ba1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa1(ba1 ba1Var, Context context) {
        super(context, 11, c91.d0, 0, c91.e0);
        this.i0 = ba1Var;
    }

    @Override // c91
    public final void c(int i, boolean z) {
        da1 da1Var = (da1) this.i0.f;
        if (!z) {
            da1Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < da1Var.j0.size()) {
                y91 y91Var = (y91) da1Var.j0.get(i3);
                if (y91Var != null && y91Var.a == 11 && y91Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            da1Var.b.l1(new vf(i2, (byte) 3), 0, true);
        } else {
            da1Var.b.u1();
        }
    }
}
