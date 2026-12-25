// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class nbb extends jwa {
    public final /* synthetic */ ndb T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nbb(ndb ndbVar, Context context, String str, String str2, z6c z6cVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, z6cVar);
        this.T2 = ndbVar;
        this.U1 = true;
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            b61 j = j();
            if (jv6Var.m() == 1) {
                long j2 = jv6Var.j(0);
                if (j2 == yuc.h(this.a).n) {
                    u51 G = j.G(R.raw.saved_messages, 5000, cn.W2(uo6.a0(null, null, 2131748525, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        u51 G2 = j.G(R.raw.forward, 5000, cn.W2(uo6.a0(null, null, 2131748529, tL_forumTopic != null ? tL_forumTopic.title : cq7.w1(i2).O0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        u51 G3 = j.G(R.raw.forward, 5000, cn.W2(uo6.a0(null, null, 2131748529, cq7.w1(i2).b2(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                u51 Q = j.Q(R.raw.forward, 36, cn.W2(uo6.G(jv6Var.m(), "LinkSharedToManyChats", Integer.valueOf(jv6Var.m()))));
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

    @Override // jwa
    public final void I0(View view) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            nub b = view instanceof mwa ? pub.b((mwa) view) : null;
            ArrayList arrayList = new ArrayList();
            ndb ndbVar = this.T2;
            qh7 qh7Var = ndbVar.E2;
            byte b2 = 1;
            if (qh7Var != null) {
                arrayList.add(qh7Var);
            } else {
                if (!(ndbVar.q1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = yuc.h(ndbVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) ndbVar.q1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = cq7.w1(ndbVar.a).C1(e);
                tL_messageService.from_id = cq7.w1(ndbVar.a).C1(e);
                tL_messageService.date = ConnectionsManager.getInstance(ndbVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                qh7 qh7Var2 = new qh7(ndbVar.a, tL_messageService, false, false);
                qh7Var2.Z5();
                arrayList.add(qh7Var2);
            }
            uub D = uub.D(launchActivity, ndbVar.a);
            D.V = new vw1(ndbVar, D, view, b2);
            D.U(b, crb.x(arrayList));
        }
    }
}
