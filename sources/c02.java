// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c02 extends ol8 {
    public boolean a;
    public final /* synthetic */ qu6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ d02 d;

    public c02(d02 d02Var, qu6 qu6Var, File file) {
        this.d = d02Var;
        this.b = qu6Var;
        this.c = file;
    }

    @Override // ol8, ul8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // ol8, ul8
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        xa7 threadMessage;
        String str;
        gw1 gw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && (gw1Var = chatActivityEnterView.E3) != null && vv1Var.f) {
            gw1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        mga mgaVar = new mga();
        qu6 qu6Var = this.b;
        if (qu6Var.b || (str = qu6Var.h) == null) {
            String str2 = qu6Var.I;
            if (str2 != null) {
                mgaVar.c = str2;
            }
        } else {
            mgaVar.c = str;
        }
        mgaVar.e = qu6Var.c;
        mgaVar.p = qu6Var.d();
        mgaVar.o = qu6Var.b;
        mgaVar.q = qu6Var.i();
        mgaVar.z = qu6Var.m;
        mgaVar.A = qu6Var.P;
        CharSequence charSequence = qu6Var.a;
        mgaVar.d = charSequence != null ? charSequence.toString() : null;
        mgaVar.i = qu6Var.n;
        mgaVar.j = qu6Var.r;
        mgaVar.h = qu6Var.x;
        mgaVar.k = qocVar;
        mgaVar.r = true;
        arrayList.add(mgaVar);
        qu6Var.e();
        this.a = true;
        boolean h = nga.h(mgaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        md7 md7Var = null;
        long j = chatActivityEnterView.F3;
        xa7 xa7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        xa7 xa7Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        xda W6 = gw1Var2 != null ? gw1Var2.W6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            md7Var = gw1Var3.y5;
        }
        nga.W(k5Var, arrayList, j, xa7Var, threadMessage, null, vv1Var2, false, false, xa7Var2, null, z, i2, i3, h, null, W6, 0L, false, 0L, sendMonoForumPeerId, md7Var, null, false);
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.p(null, true, i2, i3, 0L);
        }
    }

    @Override // ol8, ul8
    public final boolean h() {
        return false;
    }
}
