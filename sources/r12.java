// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r12 extends st8 {
    public boolean a;
    public final /* synthetic */ t17 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ s12 d;

    public r12(s12 s12Var, t17 t17Var, File file) {
        this.d = s12Var;
        this.b = t17Var;
        this.c = file;
    }

    @Override // st8, yt8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        vh7 threadMessage;
        String str;
        rx1 rx1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        gx1 gx1Var = chatActivityEnterView.N3;
        if (gx1Var != null && (rx1Var = chatActivityEnterView.H3) != null && gx1Var.f) {
            rx1Var.Jc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        vpa vpaVar = new vpa();
        t17 t17Var = this.b;
        if (t17Var.b || (str = t17Var.h) == null) {
            String str2 = t17Var.I;
            if (str2 != null) {
                vpaVar.c = str2;
            }
        } else {
            vpaVar.c = str;
        }
        vpaVar.e = t17Var.c;
        vpaVar.p = t17Var.d();
        vpaVar.o = t17Var.b;
        vpaVar.q = t17Var.i();
        vpaVar.z = t17Var.m;
        vpaVar.A = t17Var.P;
        CharSequence charSequence = t17Var.a;
        vpaVar.d = charSequence != null ? charSequence.toString() : null;
        vpaVar.i = t17Var.n;
        vpaVar.j = t17Var.r;
        vpaVar.h = t17Var.x;
        vpaVar.k = sjeVar;
        vpaVar.r = true;
        arrayList.add(vpaVar);
        t17Var.e();
        this.a = true;
        boolean h = wpa.h(vpaVar.d);
        k5 k5Var = chatActivityEnterView.V;
        kk7 kk7Var = null;
        long j = chatActivityEnterView.I3;
        vh7 vh7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        gx1 gx1Var2 = chatActivityEnterView.N3;
        vh7 vh7Var2 = chatActivityEnterView.R2;
        rx1 rx1Var2 = chatActivityEnterView.H3;
        hna h7 = rx1Var2 != null ? rx1Var2.h7() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        rx1 rx1Var3 = chatActivityEnterView.H3;
        if (rx1Var3 != null) {
            kk7Var = rx1Var3.D5;
        }
        wpa.W(k5Var, arrayList, j, vh7Var, threadMessage, null, gx1Var2, false, false, vh7Var2, null, z, i2, i3, h, null, h7, 0L, false, 0L, sendMonoForumPeerId, kk7Var, null, false);
        t12 t12Var = chatActivityEnterView.R3;
        if (t12Var != null) {
            t12Var.o(null, true, i2, i3, 0L);
        }
    }

    @Override // st8, yt8
    public final boolean h() {
        return false;
    }
}
