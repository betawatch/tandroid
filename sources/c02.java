// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c02 extends ul8 {
    public boolean a;
    public final /* synthetic */ wu6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ d02 d;

    public c02(d02 d02Var, wu6 wu6Var, File file) {
        this.d = d02Var;
        this.b = wu6Var;
        this.c = file;
    }

    @Override // ul8, am8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        db7 threadMessage;
        String str;
        gw1 gw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && (gw1Var = chatActivityEnterView.E3) != null && vv1Var.f) {
            gw1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        sga sgaVar = new sga();
        wu6 wu6Var = this.b;
        if (wu6Var.b || (str = wu6Var.h) == null) {
            String str2 = wu6Var.I;
            if (str2 != null) {
                sgaVar.c = str2;
            }
        } else {
            sgaVar.c = str;
        }
        sgaVar.e = wu6Var.c;
        sgaVar.p = wu6Var.d();
        sgaVar.o = wu6Var.b;
        sgaVar.q = wu6Var.i();
        sgaVar.z = wu6Var.m;
        sgaVar.A = wu6Var.P;
        CharSequence charSequence = wu6Var.a;
        sgaVar.d = charSequence != null ? charSequence.toString() : null;
        sgaVar.i = wu6Var.n;
        sgaVar.j = wu6Var.r;
        sgaVar.h = wu6Var.x;
        sgaVar.k = bpcVar;
        sgaVar.r = true;
        arrayList.add(sgaVar);
        wu6Var.e();
        this.a = true;
        boolean h = tga.h(sgaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        sd7 sd7Var = null;
        long j = chatActivityEnterView.F3;
        db7 db7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        vv1 vv1Var2 = chatActivityEnterView.K3;
        db7 db7Var2 = chatActivityEnterView.O2;
        gw1 gw1Var2 = chatActivityEnterView.E3;
        dea W6 = gw1Var2 != null ? gw1Var2.W6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        gw1 gw1Var3 = chatActivityEnterView.E3;
        if (gw1Var3 != null) {
            sd7Var = gw1Var3.y5;
        }
        tga.W(k5Var, arrayList, j, db7Var, threadMessage, null, vv1Var2, false, false, db7Var2, null, z, i2, i3, h, null, W6, 0L, false, 0L, sendMonoForumPeerId, sd7Var, null, false);
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.p(null, true, i2, i3, 0L);
        }
    }

    @Override // ul8, am8
    public final boolean h() {
        return false;
    }
}
