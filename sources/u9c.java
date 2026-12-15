// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u9c extends cg9 {
    public final /* synthetic */ v9c c;

    public u9c(v9c v9cVar) {
        this.c = v9cVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 3 || i == 2;
    }

    @Override // ig9
    public final int b() {
        v9c v9cVar = this.c;
        if (v9cVar.o0) {
            return 0;
        }
        return v9cVar.n0;
    }

    @Override // ig9
    public final int d(int i) {
        v9c v9cVar = this.c;
        if (i == v9cVar.k0 || i == v9cVar.h0) {
            return 1;
        }
        if (i < v9cVar.i0 || i >= v9cVar.j0) {
            return (i < v9cVar.l0 || i >= v9cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2;
        View view = eh9Var.a;
        v9c v9cVar = this.c;
        z9c z9cVar = v9cVar.w0;
        if (d(i) == 1) {
            ub5 ub5Var = (ub5) view;
            if (i == v9cVar.h0) {
                ub5Var.setText(hi6.M0(2131743554, null));
            }
            if (i == v9cVar.k0) {
                ub5Var.setText(hi6.M0(2131745396, null));
            }
        }
        if (d(i) == 2) {
            i8c i8cVar = (i8c) view;
            i8cVar.setTopic((TLRPC.TL_forumTopic) v9cVar.f0.get(i - v9cVar.i0));
            i8cVar.d = i != v9cVar.j0 - 1;
        }
        if (d(i) == 3) {
            ab7 ab7Var = (ab7) v9cVar.g0.get(i - v9cVar.l0);
            w9c w9cVar = (w9c) view;
            w9cVar.a5 = i != v9cVar.m0 - 1;
            i2 = ((e) z9cVar).currentAccount;
            long c2 = ab7.c2(i2, ab7Var.k, true, false);
            if (c2 == 0) {
                c2 = 1;
            }
            TLRPC.TL_forumTopic f = z9cVar.s.f(z9cVar.a, c2);
            if (f != null) {
                w9cVar.f0(f, ab7.B0(ab7Var.k), ab7Var, false, false);
                w9cVar.setTopicIcon(f);
            } else {
                bg4.b("cant find topic " + c2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [ki3, w9c] */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        z9c z9cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new ub5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new i8c(viewGroup.getContext());
        } else {
            if (i != 3) {
                km4.j("unsupported view type");
                return null;
            }
            ?? w9cVar = new w9c(z9cVar, viewGroup.getContext(), true);
            z = ((e) z9cVar).inPreviewMode;
            w9cVar.k0 = z;
            frameLayout = w9cVar;
        }
        frameLayout.setLayoutParams(new qg9(-1, -2));
        return new nf9(frameLayout);
    }
}
