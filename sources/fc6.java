// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fc6 extends noa {
    public final /* synthetic */ jc6 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc6(jc6 jc6Var, Context context, String str, String str2, ule uleVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = jc6Var;
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (sp6Var == null || sp6Var.m() != 1) {
                a0 = fj6.a0(null, null, 2131748829, fj6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((g0c) sp6Var.n(0)).id;
                a0 = (j == 0 || j == t9f.h(this.a).e()) ? fj6.M0(2131748827, null) : fj6.a0(null, null, 2131748826, mk7.w1(this.a).E1(j, true));
            }
            this.T2.f(nm.X2(a0));
        }
    }
}
