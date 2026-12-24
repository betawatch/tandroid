// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rb2 extends ai9 {
    public final /* synthetic */ sb2 c;

    public rb2(sb2 sb2Var) {
        this.c = sb2Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 1;
    }

    @Override // gi9
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return i <= this.c.i3.O.size() ? 1 : 2;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        sb2 sb2Var = this.c;
        tb2 tb2Var = sb2Var.i3;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            jm5 jm5Var = (jm5) view;
            r1c.h(p0c.X5, sb2Var.o2, jm5Var);
            jm5Var.setText(wi6.M0(tb2Var.r0 ? 2131752403 : 2131743121, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ((wxb) view).setText(wi6.M0(tb2Var.r0 ? 2131752402 : 2131743120, null));
                return;
            }
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) tb2Var.O.get(i - 1);
        bg1 bg1Var = (bg1) view;
        if (bg1Var.J) {
            tb2Var.P = null;
        }
        bg1Var.F = !tb2Var.r0;
        bg1Var.a(tL_username, i < tb2Var.O.size(), false, 0L);
        if (tL_username == null || !tL_username.editable) {
            return;
        }
        tb2Var.P = bg1Var;
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        sb2 sb2Var = this.c;
        k0c k0cVar = sb2Var.o2;
        if (i == 0) {
            return new lh9(new jm5(sb2Var.getContext(), k0cVar));
        }
        if (i == 1) {
            return new lh9(new xf1(this, sb2Var.getContext(), k0cVar));
        }
        if (i != 2) {
            return null;
        }
        return new lh9(new wxb(12, k0cVar, sb2Var.getContext()));
    }
}
