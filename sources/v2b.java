// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class v2b extends noa {
    public final /* synthetic */ v4b T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2b(v4b v4bVar, Context context, String str, String str2, ule uleVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, uleVar);
        this.T2 = v4bVar;
        this.U1 = true;
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            v41 i2 = i();
            if (sp6Var.m() == 1) {
                long j = sp6Var.j(0);
                if (j == t9f.h(this.a).n) {
                    o41 G = i2.G(R.raw.saved_messages, 5000, nm.X2(fj6.a0(null, null, 2131748522, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i3 = this.a;
                    if (j < 0) {
                        o41 G2 = i2.G(R.raw.forward, 5000, nm.X2(fj6.a0(null, null, 2131748526, tL_forumTopic != null ? tL_forumTopic.title : mk7.w1(i3).O0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        o41 G3 = i2.G(R.raw.forward, 5000, nm.X2(fj6.a0(null, null, 2131748526, mk7.w1(i3).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                o41 Q = i2.Q(R.raw.forward, 36, nm.X2(fj6.G(sp6Var.m(), "LinkSharedToManyChats", Integer.valueOf(sp6Var.m()))));
                Q.s = false;
                Q.u = true;
                Q.j();
            }
            try {
                this.c.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // noa
    public final void I0(View view) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            llb b = view instanceof qoa ? nlb.b((qoa) view) : null;
            ArrayList arrayList = new ArrayList();
            v4b v4bVar = this.T2;
            dc7 dc7Var = v4bVar.E2;
            byte b2 = 1;
            if (dc7Var != null) {
                arrayList.add(dc7Var);
            } else {
                if (!(v4bVar.q1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = t9f.h(v4bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) v4bVar.q1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = mk7.w1(v4bVar.a).C1(e);
                tL_messageService.from_id = mk7.w1(v4bVar.a).C1(e);
                tL_messageService.date = ConnectionsManager.getInstance(v4bVar.a).getCurrentTime();
                ygc ygcVar = new ygc();
                ygcVar.gift = tL_starGiftUnique;
                ygcVar.upgrade = true;
                tL_messageService.action = ygcVar;
                dc7 dc7Var2 = new dc7(v4bVar.a, tL_messageService, false, false);
                dc7Var2.b6();
                arrayList.add(dc7Var2);
            }
            rlb D = rlb.D(launchActivity, v4bVar.a);
            D.V = new bv1(v4bVar, D, view, b2);
            D.U(b, fib.x(arrayList));
        }
    }
}
