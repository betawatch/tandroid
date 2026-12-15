// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class r2b extends tna {
    public final /* synthetic */ s4b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2b(s4b s4bVar, Context context, String str, String str2, yxb yxbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, yxbVar);
        this.Q2 = s4bVar;
        this.R1 = true;
    }

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            m41 j = j();
            if (to6Var.m() == 1) {
                long j2 = to6Var.j(0);
                if (j2 == dlc.h(this.a).n) {
                    e41 G = j.G(R.raw.saved_messages, 5000, bm.V2(hi6.a0(null, null, 2131748604, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        e41 G2 = j.G(R.raw.forward, 5000, bm.V2(hi6.a0(null, null, 2131748608, tL_forumTopic != null ? tL_forumTopic.title : lj7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        e41 G3 = j.G(R.raw.forward, 5000, bm.V2(hi6.a0(null, null, 2131748608, lj7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                e41 Q = j.Q(R.raw.forward, 36, bm.V2(hi6.G(to6Var.m(), "LinkSharedToManyChats", Integer.valueOf(to6Var.m()))));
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

    @Override // tna
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            nlb b = view instanceof wna ? plb.b((wna) view) : null;
            ArrayList arrayList = new ArrayList();
            s4b s4bVar = this.Q2;
            ab7 ab7Var = s4bVar.B2;
            byte b2 = 1;
            if (ab7Var != null) {
                arrayList.add(ab7Var);
            } else {
                if (!(s4bVar.n1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = dlc.h(s4bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) s4bVar.n1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = lj7.s1(s4bVar.a).y1(e);
                tL_messageService.from_id = lj7.s1(s4bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(s4bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                ab7 ab7Var2 = new ab7(s4bVar.a, tL_messageService, false, false);
                ab7Var2.P5();
                arrayList.add(ab7Var2);
            }
            ulb D = ulb.D(launchActivity, s4bVar.a);
            D.S = new fv1(s4bVar, D, view, b2);
            D.U(b, dib.x(arrayList));
        }
    }
}
