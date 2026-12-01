// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kz1 extends kh8 {
    public boolean a;
    public final /* synthetic */ sr6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ lz1 d;

    public kz1(lz1 lz1Var, sr6 sr6Var, File file) {
        this.d = lz1Var;
        this.b = sr6Var;
        this.c = file;
    }

    @Override // kh8, qh8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // kh8, qh8
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        a87 threadMessage;
        String str;
        ov1 ov1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        dv1 dv1Var = chatActivityEnterView.K3;
        if (dv1Var != null && (ov1Var = chatActivityEnterView.E3) != null && dv1Var.f) {
            ov1Var.sc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        mca mcaVar = new mca();
        sr6 sr6Var = this.b;
        if (sr6Var.b || (str = sr6Var.h) == null) {
            String str2 = sr6Var.I;
            if (str2 != null) {
                mcaVar.c = str2;
            }
        } else {
            mcaVar.c = str;
        }
        mcaVar.e = sr6Var.c;
        mcaVar.p = sr6Var.d();
        mcaVar.o = sr6Var.b;
        mcaVar.q = sr6Var.i();
        mcaVar.z = sr6Var.m;
        mcaVar.A = sr6Var.P;
        CharSequence charSequence = sr6Var.a;
        mcaVar.d = charSequence != null ? charSequence.toString() : null;
        mcaVar.i = sr6Var.n;
        mcaVar.j = sr6Var.r;
        mcaVar.h = sr6Var.x;
        mcaVar.k = sjcVar;
        mcaVar.r = true;
        arrayList.add(mcaVar);
        sr6Var.e();
        this.a = true;
        boolean h = nca.h(mcaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        la7 la7Var = null;
        long j = chatActivityEnterView.F3;
        a87 a87Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        dv1 dv1Var2 = chatActivityEnterView.K3;
        a87 a87Var2 = chatActivityEnterView.O2;
        ov1 ov1Var2 = chatActivityEnterView.E3;
        x9a W6 = ov1Var2 != null ? ov1Var2.W6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        ov1 ov1Var3 = chatActivityEnterView.E3;
        if (ov1Var3 != null) {
            la7Var = ov1Var3.y5;
        }
        nca.W(k5Var, arrayList, j, a87Var, threadMessage, null, dv1Var2, false, false, a87Var2, null, z, i2, i3, h, null, W6, 0L, false, 0L, sendMonoForumPeerId, la7Var, null, false);
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override // kh8, qh8
    public final boolean h() {
        return false;
    }
}
