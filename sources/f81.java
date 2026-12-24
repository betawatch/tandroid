// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f81 extends i71 {
    public final /* synthetic */ g81 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(g81 g81Var, Context context) {
        super(context, 11, i71.a0, 0, i71.b0);
        this.f0 = g81Var;
    }

    @Override // i71
    public final void c(int i, boolean z) {
        i81 i81Var = (i81) this.f0.f;
        if (!z) {
            i81Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < i81Var.g0.size()) {
                e81 e81Var = (e81) i81Var.g0.get(i3);
                if (e81Var != null && e81Var.a == 11 && e81Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            i81Var.b.l1(new te(i2, (byte) 3), 0, true);
        } else {
            i81Var.b.u1();
        }
    }
}
