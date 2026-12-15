// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n9c extends zf9 {
    public final /* synthetic */ o9c c;

    public n9c(o9c o9cVar) {
        this.c = o9cVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 3 || i == 2;
    }

    @Override // fg9
    public final int b() {
        o9c o9cVar = this.c;
        if (o9cVar.o0) {
            return 0;
        }
        return o9cVar.n0;
    }

    @Override // fg9
    public final int d(int i) {
        o9c o9cVar = this.c;
        if (i == o9cVar.k0 || i == o9cVar.h0) {
            return 1;
        }
        if (i < o9cVar.i0 || i >= o9cVar.j0) {
            return (i < o9cVar.l0 || i >= o9cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2;
        View view = bh9Var.a;
        o9c o9cVar = this.c;
        s9c s9cVar = o9cVar.w0;
        if (d(i) == 1) {
            sb5 sb5Var = (sb5) view;
            if (i == o9cVar.h0) {
                sb5Var.setText(fi6.M0(2131743554, null));
            }
            if (i == o9cVar.k0) {
                sb5Var.setText(fi6.M0(2131745396, null));
            }
        }
        if (d(i) == 2) {
            b8c b8cVar = (b8c) view;
            b8cVar.setTopic((TLRPC.TL_forumTopic) o9cVar.f0.get(i - o9cVar.i0));
            b8cVar.d = i != o9cVar.j0 - 1;
        }
        if (d(i) == 3) {
            xa7 xa7Var = (xa7) o9cVar.g0.get(i - o9cVar.l0);
            p9c p9cVar = (p9c) view;
            p9cVar.a5 = i != o9cVar.m0 - 1;
            i2 = ((e) s9cVar).currentAccount;
            long c2 = xa7.c2(i2, xa7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = s9cVar.s.f(s9cVar.a, c2);
            if (f != null) {
                p9cVar.f0(f, xa7.B0(xa7Var.k), xa7Var, false, false);
                p9cVar.setTopicIcon(f);
            } else {
                zf4.b("cant find topic " + c2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [ji3, p9c] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        s9c s9cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new sb5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new b8c(viewGroup.getContext());
        } else {
            if (i != 3) {
                im4.j("unsupported view type");
                return null;
            }
            ?? p9cVar = new p9c(s9cVar, viewGroup.getContext(), true);
            z = ((e) s9cVar).inPreviewMode;
            p9cVar.k0 = z;
            frameLayout = p9cVar;
        }
        frameLayout.setLayoutParams(new ng9(-1, -2));
        return new kf9(frameLayout);
    }
}
