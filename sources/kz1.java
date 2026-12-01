// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class kz1 extends lh8 {
    public boolean a;
    public final /* synthetic */ rr6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ lz1 d;

    public kz1(lz1 lz1Var, rr6 rr6Var, File file) {
        this.d = lz1Var;
        this.b = rr6Var;
        this.c = file;
    }

    @Override // lh8, rh8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        z77 threadMessage;
        String str;
        ov1 ov1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        dv1 dv1Var = chatActivityEnterView.K3;
        if (dv1Var != null && (ov1Var = chatActivityEnterView.E3) != null && dv1Var.f) {
            ov1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        nca ncaVar = new nca();
        rr6 rr6Var = this.b;
        if (rr6Var.b || (str = rr6Var.h) == null) {
            String str2 = rr6Var.I;
            if (str2 != null) {
                ncaVar.c = str2;
            }
        } else {
            ncaVar.c = str;
        }
        ncaVar.e = rr6Var.c;
        ncaVar.p = rr6Var.d();
        ncaVar.o = rr6Var.b;
        ncaVar.q = rr6Var.i();
        ncaVar.z = rr6Var.m;
        ncaVar.A = rr6Var.P;
        CharSequence charSequence = rr6Var.a;
        ncaVar.d = charSequence != null ? charSequence.toString() : null;
        ncaVar.i = rr6Var.n;
        ncaVar.j = rr6Var.r;
        ncaVar.h = rr6Var.x;
        ncaVar.k = vjcVar;
        ncaVar.r = true;
        arrayList.add(ncaVar);
        rr6Var.e();
        this.a = true;
        boolean h = oca.h(ncaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        la7 la7Var = null;
        long j = chatActivityEnterView.F3;
        z77 z77Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        dv1 dv1Var2 = chatActivityEnterView.K3;
        z77 z77Var2 = chatActivityEnterView.O2;
        ov1 ov1Var2 = chatActivityEnterView.E3;
        y9a X6 = ov1Var2 != null ? ov1Var2.X6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        ov1 ov1Var3 = chatActivityEnterView.E3;
        if (ov1Var3 != null) {
            la7Var = ov1Var3.y5;
        }
        oca.W(k5Var, arrayList, j, z77Var, threadMessage, null, dv1Var2, false, false, z77Var2, null, z, i2, i3, h, null, X6, 0L, false, 0L, sendMonoForumPeerId, la7Var, null, false);
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override // lh8, rh8
    public final boolean h() {
        return false;
    }
}
