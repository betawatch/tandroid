// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c02 extends qj8 {
    public boolean a;
    public final /* synthetic */ ct6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ d02 d;

    public c02(d02 d02Var, ct6 ct6Var, File file) {
        this.d = d02Var;
        this.b = ct6Var;
        this.c = file;
    }

    @Override // qj8, wj8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        k97 threadMessage;
        String str;
        gw1 gw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && (gw1Var = chatActivityEnterView.E3) != null && vv1Var.f) {
            gw1Var.vc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        uea ueaVar = new uea();
        ct6 ct6Var = this.b;
        if (ct6Var.b || (str = ct6Var.h) == null) {
            String str2 = ct6Var.I;
            if (str2 != null) {
                ueaVar.c = str2;
            }
        } else {
            ueaVar.c = str;
        }
        ueaVar.e = ct6Var.c;
        ueaVar.p = ct6Var.d();
        ueaVar.o = ct6Var.b;
        ueaVar.q = ct6Var.i();
        ueaVar.z = ct6Var.m;
        ueaVar.A = ct6Var.P;
        CharSequence charSequence = ct6Var.a;
        ueaVar.d = charSequence != null ? charSequence.toString() : null;
        ueaVar.i = ct6Var.n;
        ueaVar.j = ct6Var.r;
        ueaVar.h = ct6Var.x;
        ueaVar.k = lmcVar;
        ueaVar.r = true;
        arrayList.add(ueaVar);
        ct6Var.e();
        this.a = true;
        boolean h = vea.h(ueaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        wb7 wb7Var = null;
        long j = chatActivityEnterView.F3;
        k97 k97Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        k97 k97Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        gca X6 = gw1Var2 != null ? gw1Var2.X6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            wb7Var = gw1Var3.y5;
        }
        vea.W(k5Var, arrayList, j, k97Var, threadMessage, null, vv1Var2, false, false, k97Var2, null, z, i2, i3, h, null, X6, 0L, false, 0L, sendMonoForumPeerId, wb7Var, null, false);
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.v(null, true, i2, i3, 0L);
        }
    }

    @Override // qj8, wj8
    public final boolean h() {
        return false;
    }
}
