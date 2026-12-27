// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q12 extends ss8 {
    public boolean a;
    public final /* synthetic */ f17 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ r12 d;

    public q12(r12 r12Var, f17 f17Var, File file) {
        this.d = r12Var;
        this.b = f17Var;
        this.c = file;
    }

    @Override // ss8, ys8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        hh7 threadMessage;
        String str;
        qx1 qx1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        fx1 fx1Var = chatActivityEnterView.N3;
        if (fx1Var != null && (qx1Var = chatActivityEnterView.H3) != null && fx1Var.f) {
            qx1Var.Jc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        woa woaVar = new woa();
        f17 f17Var = this.b;
        if (f17Var.b || (str = f17Var.h) == null) {
            String str2 = f17Var.I;
            if (str2 != null) {
                woaVar.c = str2;
            }
        } else {
            woaVar.c = str;
        }
        woaVar.e = f17Var.c;
        woaVar.p = f17Var.d();
        woaVar.o = f17Var.b;
        woaVar.q = f17Var.i();
        woaVar.z = f17Var.m;
        woaVar.A = f17Var.P;
        CharSequence charSequence = f17Var.a;
        woaVar.d = charSequence != null ? charSequence.toString() : null;
        woaVar.i = f17Var.n;
        woaVar.j = f17Var.r;
        woaVar.h = f17Var.x;
        woaVar.k = dieVar;
        woaVar.r = true;
        arrayList.add(woaVar);
        f17Var.e();
        this.a = true;
        boolean h = xoa.h(woaVar.d);
        k5 k5Var = chatActivityEnterView.V;
        wj7 wj7Var = null;
        long j = chatActivityEnterView.I3;
        hh7 hh7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        fx1 fx1Var2 = chatActivityEnterView.N3;
        hh7 hh7Var2 = chatActivityEnterView.R2;
        qx1 qx1Var2 = chatActivityEnterView.H3;
        hma h7 = qx1Var2 != null ? qx1Var2.h7() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        qx1 qx1Var3 = chatActivityEnterView.H3;
        if (qx1Var3 != null) {
            wj7Var = qx1Var3.D5;
        }
        xoa.W(k5Var, arrayList, j, hh7Var, threadMessage, null, fx1Var2, false, false, hh7Var2, null, z, i2, i3, h, null, h7, 0L, false, 0L, sendMonoForumPeerId, wj7Var, null, false);
        s12 s12Var = chatActivityEnterView.R3;
        if (s12Var != null) {
            s12Var.o(null, true, i2, i3, 0L);
        }
    }

    @Override // ss8, ys8
    public final boolean h() {
        return false;
    }
}
