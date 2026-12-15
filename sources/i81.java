// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i81 extends l71 {
    public final /* synthetic */ j81 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i81(j81 j81Var, Context context) {
        super(context, 11, l71.a0, 0, l71.b0);
        this.f0 = j81Var;
    }

    @Override // l71
    public final void c(int i, boolean z) {
        l81 l81Var = (l81) this.f0.f;
        if (!z) {
            l81Var.b.t1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < l81Var.g0.size()) {
                h81 h81Var = (h81) l81Var.g0.get(i3);
                if (h81Var != null && h81Var.a == 11 && h81Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            l81Var.b.k1(new te(i2, (byte) 2), 0, true);
        } else {
            l81Var.b.t1();
        }
    }
}
