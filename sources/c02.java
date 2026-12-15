// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c02 extends rl8 {
    public boolean a;
    public final /* synthetic */ tu6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ d02 d;

    public c02(d02 d02Var, tu6 tu6Var, File file) {
        this.d = d02Var;
        this.b = tu6Var;
        this.c = file;
    }

    @Override // rl8, xl8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // rl8, xl8
    public final void L(int i, xoc xocVar, boolean z, int i2, int i3, boolean z2) {
        ab7 threadMessage;
        String str;
        gw1 gw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && (gw1Var = chatActivityEnterView.E3) != null && vv1Var.f) {
            gw1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        pga pgaVar = new pga();
        tu6 tu6Var = this.b;
        if (tu6Var.b || (str = tu6Var.h) == null) {
            String str2 = tu6Var.I;
            if (str2 != null) {
                pgaVar.c = str2;
            }
        } else {
            pgaVar.c = str;
        }
        pgaVar.e = tu6Var.c;
        pgaVar.p = tu6Var.d();
        pgaVar.o = tu6Var.b;
        pgaVar.q = tu6Var.i();
        pgaVar.z = tu6Var.m;
        pgaVar.A = tu6Var.P;
        CharSequence charSequence = tu6Var.a;
        pgaVar.d = charSequence != null ? charSequence.toString() : null;
        pgaVar.i = tu6Var.n;
        pgaVar.j = tu6Var.r;
        pgaVar.h = tu6Var.x;
        pgaVar.k = xocVar;
        pgaVar.r = true;
        arrayList.add(pgaVar);
        tu6Var.e();
        this.a = true;
        boolean h = qga.h(pgaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        pd7 pd7Var = null;
        long j = chatActivityEnterView.F3;
        ab7 ab7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        ab7 ab7Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        aea W6 = gw1Var2 != null ? gw1Var2.W6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            pd7Var = gw1Var3.y5;
        }
        qga.W(k5Var, arrayList, j, ab7Var, threadMessage, null, vv1Var2, false, false, ab7Var2, null, z, i2, i3, h, null, W6, 0L, false, 0L, sendMonoForumPeerId, pd7Var, null, false);
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.p(null, true, i2, i3, 0L);
        }
    }

    @Override // rl8, xl8
    public final boolean h() {
        return false;
    }
}
