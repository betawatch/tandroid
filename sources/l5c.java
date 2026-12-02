// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class l5c extends lc9 {
    public final /* synthetic */ n5c c;

    public l5c(n5c n5cVar) {
        this.c = n5cVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 3 || i == 2;
    }

    @Override // sc9
    public final int b() {
        n5c n5cVar = this.c;
        if (n5cVar.o0) {
            return 0;
        }
        return n5cVar.n0;
    }

    @Override // sc9
    public final int d(int i) {
        n5c n5cVar = this.c;
        if (i == n5cVar.k0 || i == n5cVar.h0) {
            return 1;
        }
        if (i < n5cVar.i0 || i >= n5cVar.j0) {
            return (i < n5cVar.l0 || i >= n5cVar.m0) ? 0 : 3;
        }
        return 2;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        View view = pd9Var.a;
        n5c n5cVar = this.c;
        r5c r5cVar = n5cVar.w0;
        if (d(i) == 1) {
            h95 h95Var = (h95) view;
            if (i == n5cVar.h0) {
                h95Var.setText(pf6.M0(2131743637, null));
            }
            if (i == n5cVar.k0) {
                h95Var.setText(pf6.M0(2131745471, null));
            }
        }
        if (d(i) == 2) {
            z3c z3cVar = (z3c) view;
            z3cVar.setTopic((TLRPC.TL_forumTopic) n5cVar.f0.get(i - n5cVar.i0));
            z3cVar.d = i != n5cVar.j0 - 1;
        }
        if (d(i) == 3) {
            t87 t87Var = (t87) n5cVar.g0.get(i - n5cVar.l0);
            o5c o5cVar = (o5c) view;
            o5cVar.b5 = i != n5cVar.m0 - 1;
            i2 = ((e) r5cVar).currentAccount;
            long b2 = t87.b2(i2, t87Var.k, true, false);
            if (b2 == 0) {
                b2 = 1;
            }
            TLRPC.TL_forumTopic f = r5cVar.s.f(r5cVar.a, b2);
            if (f != null) {
                o5cVar.h0(f, t87.B0(t87Var.k), t87Var, false, false);
                o5cVar.setTopicIcon(f);
            } else {
                ve4.b("cant find topic " + b2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [mh3, o5c] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        r5c r5cVar = this.c.w0;
        if (i == 1) {
            frameLayout = new h95(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new z3c(viewGroup.getContext());
        } else {
            if (i != 3) {
                el4.i("unsupported view type");
                return null;
            }
            ?? o5cVar = new o5c(r5cVar, viewGroup.getContext(), true);
            z = ((e) r5cVar).inPreviewMode;
            o5cVar.l0 = z;
            frameLayout = o5cVar;
        }
        frameLayout.setLayoutParams(new bd9(-1, -2));
        return new wb9(frameLayout);
    }
}
