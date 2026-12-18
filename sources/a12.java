// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a12 extends js8 {
    public boolean a;
    public final /* synthetic */ p07 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ b12 d;

    public a12(b12 b12Var, p07 p07Var, File file) {
        this.d = b12Var;
        this.b = p07Var;
        this.c = file;
    }

    @Override // js8, ps8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        ug7 threadMessage;
        String str;
        zw1 zw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        ow1 ow1Var = chatActivityEnterView.N3;
        if (ow1Var != null && (zw1Var = chatActivityEnterView.H3) != null && ow1Var.f) {
            zw1Var.Ac();
            return;
        }
        ArrayList arrayList = new ArrayList();
        moa moaVar = new moa();
        p07 p07Var = this.b;
        if (p07Var.b || (str = p07Var.h) == null) {
            String str2 = p07Var.I;
            if (str2 != null) {
                moaVar.c = str2;
            }
        } else {
            moaVar.c = str;
        }
        moaVar.e = p07Var.c;
        moaVar.p = p07Var.d();
        moaVar.o = p07Var.b;
        moaVar.q = p07Var.i();
        moaVar.z = p07Var.m;
        moaVar.A = p07Var.P;
        CharSequence charSequence = p07Var.a;
        moaVar.d = charSequence != null ? charSequence.toString() : null;
        moaVar.i = p07Var.n;
        moaVar.j = p07Var.r;
        moaVar.h = p07Var.x;
        moaVar.k = bycVar;
        moaVar.r = true;
        arrayList.add(moaVar);
        p07Var.e();
        this.a = true;
        boolean h = noa.h(moaVar.d);
        k5 k5Var = chatActivityEnterView.V;
        ij7 ij7Var = null;
        long j = chatActivityEnterView.I3;
        ug7 ug7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ow1 ow1Var2 = chatActivityEnterView.N3;
        ug7 ug7Var2 = chatActivityEnterView.R2;
        zw1 zw1Var2 = chatActivityEnterView.H3;
        yla d7 = zw1Var2 != null ? zw1Var2.d7() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        zw1 zw1Var3 = chatActivityEnterView.H3;
        if (zw1Var3 != null) {
            ij7Var = zw1Var3.B5;
        }
        noa.W(k5Var, arrayList, j, ug7Var, threadMessage, null, ow1Var2, false, false, ug7Var2, null, z, i2, i3, h, null, d7, 0L, false, 0L, sendMonoForumPeerId, ij7Var, null, false);
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.o(null, true, i2, i3, 0L);
        }
    }

    @Override // js8, ps8
    public final boolean h() {
        return false;
    }
}
