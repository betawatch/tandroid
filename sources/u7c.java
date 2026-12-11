// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class u7c extends xe9 {
    public final /* synthetic */ v7c c;

    public u7c(v7c v7cVar) {
        this.c = v7cVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 3 || i == 2;
    }

    @Override // df9
    public final int b() {
        v7c v7cVar = this.c;
        if (v7cVar.o0) {
            return 0;
        }
        return v7cVar.n0;
    }

    @Override // df9
    public final int d(int i) {
        v7c v7cVar = this.c;
        if (i == v7cVar.k0 || i == v7cVar.h0) {
            return 1;
        }
        if (i < v7cVar.i0 || i >= v7cVar.j0) {
            return (i < v7cVar.l0 || i >= v7cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        View view = zf9Var.a;
        v7c v7cVar = this.c;
        z7c z7cVar = v7cVar.w0;
        if (d(i) == 1) {
            ab5 ab5Var = (ab5) view;
            if (i == v7cVar.h0) {
                ab5Var.setText(jh6.M0(2131743570, null));
            }
            if (i == v7cVar.k0) {
                ab5Var.setText(jh6.M0(2131745412, null));
            }
        }
        if (d(i) == 2) {
            i6c i6cVar = (i6c) view;
            i6cVar.setTopic((TLRPC.TL_forumTopic) v7cVar.f0.get(i - v7cVar.i0));
            i6cVar.d = i != v7cVar.j0 - 1;
        }
        if (d(i) == 3) {
            ca7 ca7Var = (ca7) v7cVar.g0.get(i - v7cVar.l0);
            w7c w7cVar = (w7c) view;
            w7cVar.a5 = i != v7cVar.m0 - 1;
            i2 = ((e) z7cVar).currentAccount;
            long c2 = ca7.c2(i2, ca7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = z7cVar.s.f(z7cVar.a, c2);
            if (f != null) {
                w7cVar.f0(f, ca7.B0(ca7Var.k), ca7Var, false, false);
                w7cVar.setTopicIcon(f);
            } else {
                lf4.b("cant find topic " + c2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [w7c, xh3] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        z7c z7cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new ab5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new i6c(viewGroup.getContext());
        } else {
            if (i != 3) {
                ul4.i("unsupported view type");
                return null;
            }
            ?? w7cVar = new w7c(z7cVar, viewGroup.getContext(), true);
            z = ((e) z7cVar).inPreviewMode;
            w7cVar.k0 = z;
            frameLayout = w7cVar;
        }
        frameLayout.setLayoutParams(new lf9(-1, -2));
        return new ie9(frameLayout);
    }
}
