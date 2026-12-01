// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class q4c extends sb9 {
    public final /* synthetic */ s4c c;

    public q4c(s4c s4cVar) {
        this.c = s4cVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 3 || i == 2;
    }

    @Override // bc9
    public final int b() {
        s4c s4cVar = this.c;
        if (s4cVar.o0) {
            return 0;
        }
        return s4cVar.n0;
    }

    @Override // bc9
    public final int d(int i) {
        s4c s4cVar = this.c;
        if (i == s4cVar.k0 || i == s4cVar.h0) {
            return 1;
        }
        if (i < s4cVar.i0 || i >= s4cVar.j0) {
            return (i < s4cVar.l0 || i >= s4cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2;
        View view = yc9Var.a;
        s4c s4cVar = this.c;
        w4c w4cVar = s4cVar.w0;
        if (d(i) == 1) {
            n85 n85Var = (n85) view;
            if (i == s4cVar.h0) {
                n85Var.setText(ve6.M0(2131743643, null));
            }
            if (i == s4cVar.k0) {
                n85Var.setText(ve6.M0(2131745476, null));
            }
        }
        if (d(i) == 2) {
            e3c e3cVar = (e3c) view;
            e3cVar.setTopic((TLRPC.TL_forumTopic) s4cVar.f0.get(i - s4cVar.i0));
            e3cVar.d = i != s4cVar.j0 - 1;
        }
        if (d(i) == 3) {
            a87 a87Var = (a87) s4cVar.g0.get(i - s4cVar.l0);
            t4c t4cVar = (t4c) view;
            t4cVar.b5 = i != s4cVar.m0 - 1;
            i2 = ((e) w4cVar).currentAccount;
            long b2 = a87.b2(i2, a87Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = w4cVar.s.f(w4cVar.a, b2);
            if (f != null) {
                t4cVar.g0(f, a87.B0(a87Var.k), a87Var, false, false);
                t4cVar.setTopicIcon(f);
            } else {
                ae4.b("cant find topic " + b2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [t4c, tg3] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        w4c w4cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new n85(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new e3c(viewGroup.getContext());
        } else {
            if (i != 3) {
                kk4.j("unsupported view type");
                return null;
            }
            ?? t4cVar = new t4c(w4cVar, viewGroup.getContext(), true);
            z = ((e) w4cVar).inPreviewMode;
            t4cVar.l0 = z;
            frameLayout = t4cVar;
        }
        frameLayout.setLayoutParams(new kc9(-1, -2));
        return new db9(frameLayout);
    }
}
