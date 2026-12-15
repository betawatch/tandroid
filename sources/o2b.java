// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o2b extends qna {
    public final /* synthetic */ p4b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2b(p4b p4bVar, Context context, String str, String str2, rxb rxbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, rxbVar);
        this.Q2 = p4bVar;
        this.R1 = true;
    }

    @Override // qna
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            m41 j = j();
            if (ro6Var.m() == 1) {
                long j2 = ro6Var.j(0);
                if (j2 == wkc.h(this.a).n) {
                    e41 G = j.G(R.raw.saved_messages, 5000, bm.V2(fi6.a0(null, null, 2131748604, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        e41 G2 = j.G(R.raw.forward, 5000, bm.V2(fi6.a0(null, null, 2131748608, tL_forumTopic != null ? tL_forumTopic.title : ij7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        e41 G3 = j.G(R.raw.forward, 5000, bm.V2(fi6.a0(null, null, 2131748608, ij7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                e41 Q = j.Q(R.raw.forward, 36, bm.V2(fi6.G(ro6Var.m(), "LinkSharedToManyChats", Integer.valueOf(ro6Var.m()))));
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

    @Override // qna
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            glb b = view instanceof tna ? ilb.b((tna) view) : null;
            ArrayList arrayList = new ArrayList();
            p4b p4bVar = this.Q2;
            xa7 xa7Var = p4bVar.B2;
            byte b2 = 1;
            if (xa7Var != null) {
                arrayList.add(xa7Var);
            } else {
                if (!(p4bVar.n1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = wkc.h(p4bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) p4bVar.n1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ij7.s1(p4bVar.a).y1(e);
                tL_messageService.from_id = ij7.s1(p4bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(p4bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                xa7 xa7Var2 = new xa7(p4bVar.a, tL_messageService, false, false);
                xa7Var2.P5();
                arrayList.add(xa7Var2);
            }
            nlb D = nlb.D(launchActivity, p4bVar.a);
            D.S = new fv1(p4bVar, D, view, b2);
            D.U(b, whb.x(arrayList));
        }
    }
}
