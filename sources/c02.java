// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c02 extends nk8 {
    public boolean a;
    public final /* synthetic */ vt6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ d02 d;

    public c02(d02 d02Var, vt6 vt6Var, File file) {
        this.d = d02Var;
        this.b = vt6Var;
        this.c = file;
    }

    @Override // nk8, uk8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        ca7 threadMessage;
        String str;
        hw1 hw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        wv1 wv1Var = chatActivityEnterView.K3;
        if (wv1Var != null && (hw1Var = chatActivityEnterView.E3) != null && wv1Var.f) {
            hw1Var.wc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        hfa hfaVar = new hfa();
        vt6 vt6Var = this.b;
        if (vt6Var.b || (str = vt6Var.h) == null) {
            String str2 = vt6Var.I;
            if (str2 != null) {
                hfaVar.c = str2;
            }
        } else {
            hfaVar.c = str;
        }
        hfaVar.e = vt6Var.c;
        hfaVar.p = vt6Var.d();
        hfaVar.o = vt6Var.b;
        hfaVar.q = vt6Var.i();
        hfaVar.z = vt6Var.m;
        hfaVar.A = vt6Var.P;
        CharSequence charSequence = vt6Var.a;
        hfaVar.d = charSequence != null ? charSequence.toString() : null;
        hfaVar.i = vt6Var.n;
        hfaVar.j = vt6Var.r;
        hfaVar.h = vt6Var.x;
        hfaVar.k = wmcVar;
        hfaVar.r = true;
        arrayList.add(hfaVar);
        vt6Var.e();
        this.a = true;
        boolean h = ifa.h(hfaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        pc7 pc7Var = null;
        long j = chatActivityEnterView.F3;
        ca7 ca7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        wv1 wv1Var2 = chatActivityEnterView.K3;
        ca7 ca7Var2 = chatActivityEnterView.O2;
        hw1 hw1Var2 = chatActivityEnterView.E3;
        tca Y6 = hw1Var2 != null ? hw1Var2.Y6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        hw1 hw1Var3 = chatActivityEnterView.E3;
        if (hw1Var3 != null) {
            pc7Var = hw1Var3.y5;
        }
        ifa.W(k5Var, arrayList, j, ca7Var, threadMessage, null, wv1Var2, false, false, ca7Var2, null, z, i2, i3, h, null, Y6, 0L, false, 0L, sendMonoForumPeerId, pc7Var, null, false);
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.v(null, true, i2, i3, 0L);
        }
    }

    @Override // nk8, uk8
    public final boolean h() {
        return false;
    }
}
