// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c02 extends sl8 {
    public boolean a;
    public final /* synthetic */ uu6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ d02 d;

    public c02(d02 d02Var, uu6 uu6Var, File file) {
        this.d = d02Var;
        this.b = uu6Var;
        this.c = file;
    }

    @Override // sl8, yl8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // sl8, yl8
    public final void L(int i, zoc zocVar, boolean z, int i2, int i3, boolean z2) {
        bb7 threadMessage;
        String str;
        gw1 gw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && (gw1Var = chatActivityEnterView.E3) != null && vv1Var.f) {
            gw1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        qga qgaVar = new qga();
        uu6 uu6Var = this.b;
        if (uu6Var.b || (str = uu6Var.h) == null) {
            String str2 = uu6Var.I;
            if (str2 != null) {
                qgaVar.c = str2;
            }
        } else {
            qgaVar.c = str;
        }
        qgaVar.e = uu6Var.c;
        qgaVar.p = uu6Var.d();
        qgaVar.o = uu6Var.b;
        qgaVar.q = uu6Var.i();
        qgaVar.z = uu6Var.m;
        qgaVar.A = uu6Var.P;
        CharSequence charSequence = uu6Var.a;
        qgaVar.d = charSequence != null ? charSequence.toString() : null;
        qgaVar.i = uu6Var.n;
        qgaVar.j = uu6Var.r;
        qgaVar.h = uu6Var.x;
        qgaVar.k = zocVar;
        qgaVar.r = true;
        arrayList.add(qgaVar);
        uu6Var.e();
        this.a = true;
        boolean h = rga.h(qgaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        qd7 qd7Var = null;
        long j = chatActivityEnterView.F3;
        bb7 bb7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        bb7 bb7Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        bea W6 = gw1Var2 != null ? gw1Var2.W6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            qd7Var = gw1Var3.y5;
        }
        rga.W(k5Var, arrayList, j, bb7Var, threadMessage, null, vv1Var2, false, false, bb7Var2, null, z, i2, i3, h, null, W6, 0L, false, 0L, sendMonoForumPeerId, qd7Var, null, false);
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.p(null, true, i2, i3, 0L);
        }
    }

    @Override // sl8, yl8
    public final boolean h() {
        return false;
    }
}
