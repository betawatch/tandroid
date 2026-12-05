// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g0b extends fla {
    public final /* synthetic */ d2b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0b(d2b d2bVar, Context context, String str, String str2, hvb hvbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, hvbVar);
        this.Q2 = d2bVar;
        this.R1 = true;
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            c41 j = j();
            if (lm6Var.m() == 1) {
                long j2 = lm6Var.j(0);
                if (j2 == nic.h(this.a).n) {
                    u31 G = j.G(R.raw.saved_messages, 5000, pl.U2(ag6.a0(null, null, 2131748629, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        u31 G2 = j.G(R.raw.forward, 5000, pl.U2(ag6.a0(null, null, 2131748633, tL_forumTopic != null ? tL_forumTopic.title : kh7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        u31 G3 = j.G(R.raw.forward, 5000, pl.U2(ag6.a0(null, null, 2131748633, kh7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                u31 Q = j.Q(R.raw.forward, 36, pl.U2(ag6.G(lm6Var.m(), "LinkSharedToManyChats", Integer.valueOf(lm6Var.m()))));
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

    @Override // fla
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            uib b = view instanceof ila ? wib.b((ila) view) : null;
            ArrayList arrayList = new ArrayList();
            d2b d2bVar = this.Q2;
            e97 e97Var = d2bVar.y2;
            byte b2 = 1;
            if (e97Var != null) {
                arrayList.add(e97Var);
            } else {
                if (!(d2bVar.m1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = nic.h(d2bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) d2bVar.m1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = kh7.s1(d2bVar.a).y1(e);
                tL_messageService.from_id = kh7.s1(d2bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(d2bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                e97 e97Var2 = new e97(d2bVar.a, tL_messageService, false, false);
                e97Var2.M5();
                arrayList.add(e97Var2);
            }
            bjb D = bjb.D(launchActivity, d2bVar.a);
            D.S = new av1(d2bVar, D, view, b2);
            D.U(b, lfb.x(arrayList));
        }
    }
}
