// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g02 extends xk8 {
    public boolean a;
    public final /* synthetic */ hu6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ h02 d;

    public g02(h02 h02Var, hu6 hu6Var, File file) {
        this.d = h02Var;
        this.b = hu6Var;
        this.c = file;
    }

    @Override // xk8, dl8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        pa7 threadMessage;
        String str;
        kw1 kw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        zv1 zv1Var = chatActivityEnterView.K3;
        if (zv1Var != null && (kw1Var = chatActivityEnterView.E3) != null && zv1Var.f) {
            kw1Var.vc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        pfa pfaVar = new pfa();
        hu6 hu6Var = this.b;
        if (hu6Var.b || (str = hu6Var.h) == null) {
            String str2 = hu6Var.I;
            if (str2 != null) {
                pfaVar.c = str2;
            }
        } else {
            pfaVar.c = str;
        }
        pfaVar.e = hu6Var.c;
        pfaVar.p = hu6Var.d();
        pfaVar.o = hu6Var.b;
        pfaVar.q = hu6Var.i();
        pfaVar.z = hu6Var.m;
        pfaVar.A = hu6Var.P;
        CharSequence charSequence = hu6Var.a;
        pfaVar.d = charSequence != null ? charSequence.toString() : null;
        pfaVar.i = hu6Var.n;
        pfaVar.j = hu6Var.r;
        pfaVar.h = hu6Var.x;
        pfaVar.k = gncVar;
        pfaVar.r = true;
        arrayList.add(pfaVar);
        hu6Var.e();
        this.a = true;
        boolean h = qfa.h(pfaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        bd7 bd7Var = null;
        long j = chatActivityEnterView.F3;
        pa7 pa7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        zv1 zv1Var2 = chatActivityEnterView.K3;
        pa7 pa7Var2 = chatActivityEnterView.O2;
        kw1 kw1Var2 = chatActivityEnterView.E3;
        ada X6 = kw1Var2 != null ? kw1Var2.X6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        kw1 kw1Var3 = chatActivityEnterView.E3;
        if (kw1Var3 != null) {
            bd7Var = kw1Var3.y5;
        }
        qfa.W(k5Var, arrayList, j, pa7Var, threadMessage, null, zv1Var2, false, false, pa7Var2, null, z, i2, i3, h, null, X6, 0L, false, 0L, sendMonoForumPeerId, bd7Var, null, false);
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.v(null, true, i2, i3, 0L);
        }
    }

    @Override // xk8, dl8
    public final boolean h() {
        return false;
    }
}
