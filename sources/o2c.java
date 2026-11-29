// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o2c extends t99 {
    public final /* synthetic */ q2c c;

    public o2c(q2c q2cVar) {
        this.c = q2cVar;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 3 || i == 2;
    }

    @Override // aa9
    public final int b() {
        q2c q2cVar = this.c;
        if (q2cVar.o0) {
            return 0;
        }
        return q2cVar.n0;
    }

    @Override // aa9
    public final int d(int i) {
        q2c q2cVar = this.c;
        if (i == q2cVar.k0 || i == q2cVar.h0) {
            return 1;
        }
        if (i < q2cVar.i0 || i >= q2cVar.j0) {
            return (i < q2cVar.l0 || i >= q2cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        View view = xa9Var.a;
        q2c q2cVar = this.c;
        u2c u2cVar = q2cVar.w0;
        if (d(i) == 1) {
            h75 h75Var = (h75) view;
            if (i == q2cVar.h0) {
                h75Var.setText(nd6.M0(2131743619, null));
            }
            if (i == q2cVar.k0) {
                h75Var.setText(nd6.M0(2131745452, null));
            }
        }
        if (d(i) == 2) {
            b1c b1cVar = (b1c) view;
            b1cVar.setTopic((TLRPC.TL_forumTopic) q2cVar.f0.get(i - q2cVar.i0));
            b1cVar.d = i != q2cVar.j0 - 1;
        }
        if (d(i) == 3) {
            s67 s67Var = (s67) q2cVar.g0.get(i - q2cVar.l0);
            r2c r2cVar = (r2c) view;
            r2cVar.b5 = i != q2cVar.m0 - 1;
            i2 = ((e) u2cVar).currentAccount;
            long b2 = s67.b2(i2, s67Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = u2cVar.s.f(u2cVar.a, b2);
            if (f != null) {
                r2cVar.h0(f, s67.B0(s67Var.k), s67Var, false, false);
                r2cVar.setTopicIcon(f);
            } else {
                fd4.b("cant find topic " + b2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [r2c, xg3] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        u2c u2cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new h75(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new b1c(viewGroup.getContext());
        } else {
            if (i != 3) {
                qj4.k("unsupported view type");
                return null;
            }
            ?? r2cVar = new r2c(u2cVar, viewGroup.getContext(), true);
            z = ((e) u2cVar).inPreviewMode;
            r2cVar.l0 = z;
            frameLayout = r2cVar;
        }
        frameLayout.setLayoutParams(new ja9(-1, -2));
        return new e99(frameLayout);
    }
}
