// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a8c extends gf9 {
    public final /* synthetic */ b8c c;

    public a8c(b8c b8cVar) {
        this.c = b8cVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 3 || i == 2;
    }

    @Override // mf9
    public final int b() {
        b8c b8cVar = this.c;
        if (b8cVar.o0) {
            return 0;
        }
        return b8cVar.n0;
    }

    @Override // mf9
    public final int d(int i) {
        b8c b8cVar = this.c;
        if (i == b8cVar.k0 || i == b8cVar.h0) {
            return 1;
        }
        if (i < b8cVar.i0 || i >= b8cVar.j0) {
            return (i < b8cVar.l0 || i >= b8cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        int i2;
        View view = ig9Var.a;
        b8c b8cVar = this.c;
        f8c f8cVar = b8cVar.w0;
        if (d(i) == 1) {
            bb5 bb5Var = (bb5) view;
            if (i == b8cVar.h0) {
                bb5Var.setText(kh6.M0(2131743584, null));
            }
            if (i == b8cVar.k0) {
                bb5Var.setText(kh6.M0(2131745420, null));
            }
        }
        if (d(i) == 2) {
            o6c o6cVar = (o6c) view;
            o6cVar.setTopic((TLRPC.TL_forumTopic) b8cVar.f0.get(i - b8cVar.i0));
            o6cVar.d = i != b8cVar.j0 - 1;
        }
        if (d(i) == 3) {
            pa7 pa7Var = (pa7) b8cVar.g0.get(i - b8cVar.l0);
            c8c c8cVar = (c8c) view;
            c8cVar.a5 = i != b8cVar.m0 - 1;
            i2 = ((e) f8cVar).currentAccount;
            long c2 = pa7.c2(i2, pa7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = f8cVar.s.f(f8cVar.a, c2);
            if (f != null) {
                c8cVar.f0(f, pa7.B0(pa7Var.k), pa7Var, false, false);
                c8cVar.setTopicIcon(f);
            } else {
                mf4.b("cant find topic " + c2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [c8c, yh3] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        f8c f8cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new bb5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new o6c(viewGroup.getContext());
        } else {
            if (i != 3) {
                ul4.j("unsupported view type");
                return null;
            }
            ?? c8cVar = new c8c(f8cVar, viewGroup.getContext(), true);
            z = ((e) f8cVar).inPreviewMode;
            c8cVar.k0 = z;
            frameLayout = c8cVar;
        }
        frameLayout.setLayoutParams(new uf9(-1, -2));
        return new re9(frameLayout);
    }
}
