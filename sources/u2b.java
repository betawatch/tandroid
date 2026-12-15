// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class u2b extends wna {
    public final /* synthetic */ v4b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2b(v4b v4bVar, Context context, String str, String str2, cyb cybVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, cybVar);
        this.Q2 = v4bVar;
        this.R1 = true;
    }

    @Override // wna
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            m41 j = j();
            if (wo6Var.m() == 1) {
                long j2 = wo6Var.j(0);
                if (j2 == ilc.h(this.a).n) {
                    e41 G = j.G(R.raw.saved_messages, 5000, bm.V2(ki6.a0(null, null, 2131748604, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        e41 G2 = j.G(R.raw.forward, 5000, bm.V2(ki6.a0(null, null, 2131748608, tL_forumTopic != null ? tL_forumTopic.title : oj7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        e41 G3 = j.G(R.raw.forward, 5000, bm.V2(ki6.a0(null, null, 2131748608, oj7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                e41 Q = j.Q(R.raw.forward, 36, bm.V2(ki6.G(wo6Var.m(), "LinkSharedToManyChats", Integer.valueOf(wo6Var.m()))));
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

    @Override // wna
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            slb b = view instanceof zna ? ulb.b((zna) view) : null;
            ArrayList arrayList = new ArrayList();
            v4b v4bVar = this.Q2;
            db7 db7Var = v4bVar.B2;
            byte b2 = 1;
            if (db7Var != null) {
                arrayList.add(db7Var);
            } else {
                if (!(v4bVar.n1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = ilc.h(v4bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) v4bVar.n1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = oj7.s1(v4bVar.a).y1(e);
                tL_messageService.from_id = oj7.s1(v4bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(v4bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                db7 db7Var2 = new db7(v4bVar.a, tL_messageService, false, false);
                db7Var2.P5();
                arrayList.add(db7Var2);
            }
            zlb D = zlb.D(launchActivity, v4bVar.a);
            D.S = new fv1(v4bVar, D, view, b2);
            D.U(b, iib.x(arrayList));
        }
    }
}
