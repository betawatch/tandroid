// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hy1 extends kf8 {
    public boolean a;
    public final /* synthetic */ vp6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ hx1 d;

    public hy1(hx1 hx1Var, vp6 vp6Var, File file) {
        this.d = hx1Var;
        this.b = vp6Var;
        this.c = file;
    }

    @Override // kf8, qf8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        n57 threadMessage;
        String str;
        ku1 ku1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        bu1 bu1Var = chatActivityEnterView.N3;
        if (bu1Var != null && (ku1Var = chatActivityEnterView.H3) != null && bu1Var.f) {
            ku1Var.Lc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        t6a t6aVar = new t6a();
        vp6 vp6Var = this.b;
        if (vp6Var.b || (str = vp6Var.h) == null) {
            String str2 = vp6Var.I;
            if (str2 != null) {
                t6aVar.c = str2;
            }
        } else {
            t6aVar.c = str;
        }
        t6aVar.e = vp6Var.c;
        t6aVar.p = vp6Var.d();
        t6aVar.o = vp6Var.b;
        t6aVar.q = vp6Var.i();
        t6aVar.z = vp6Var.m;
        t6aVar.A = vp6Var.P;
        CharSequence charSequence = vp6Var.a;
        t6aVar.d = charSequence != null ? charSequence.toString() : null;
        t6aVar.i = vp6Var.n;
        t6aVar.j = vp6Var.r;
        t6aVar.h = vp6Var.x;
        t6aVar.k = bmfVar;
        t6aVar.r = true;
        arrayList.add(t6aVar);
        vp6Var.e();
        this.a = true;
        boolean h = u6a.h(t6aVar.d);
        l5 l5Var = chatActivityEnterView.V;
        s77 s77Var = null;
        long j = chatActivityEnterView.I3;
        n57 n57Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        bu1 bu1Var2 = chatActivityEnterView.N3;
        n57 n57Var2 = chatActivityEnterView.R2;
        ku1 ku1Var2 = chatActivityEnterView.H3;
        j4a h7 = ku1Var2 != null ? ku1Var2.h7() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        ku1 ku1Var3 = chatActivityEnterView.H3;
        if (ku1Var3 != null) {
            s77Var = ku1Var3.D5;
        }
        u6a.W(l5Var, arrayList, j, n57Var, threadMessage, null, bu1Var2, false, false, n57Var2, null, z, i2, i3, h, null, h7, 0L, false, 0L, sendMonoForumPeerId, s77Var, null, false);
        iy1 iy1Var = chatActivityEnterView.R3;
        if (iy1Var != null) {
            iy1Var.P(null, true, i2, i3, 0L);
        }
    }

    @Override // kf8, qf8
    public final boolean h() {
        return false;
    }
}
