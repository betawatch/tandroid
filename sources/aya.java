// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class aya extends jja {
    public final /* synthetic */ xza Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aya(xza xzaVar, Context context, String str, String str2, atb atbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, atbVar);
        this.Q2 = xzaVar;
        this.R1 = true;
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            p31 j = j();
            if (fl6Var.m() == 1) {
                long j2 = fl6Var.j(0);
                if (j2 == dgc.h(this.a).n) {
                    h31 G = j.G(R.raw.saved_messages, 5000, gl.T2(ue6.a0(null, null, 2131748632, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        h31 G2 = j.G(R.raw.forward, 5000, gl.T2(ue6.a0(null, null, 2131748636, tL_forumTopic != null ? tL_forumTopic.title : fg7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        h31 G3 = j.G(R.raw.forward, 5000, gl.T2(ue6.a0(null, null, 2131748636, fg7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                h31 Q = j.Q(R.raw.forward, 36, gl.T2(ue6.G(fl6Var.m(), "LinkSharedToManyChats", Integer.valueOf(fl6Var.m()))));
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

    @Override // jja
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            ogb b = view instanceof mja ? qgb.b((mja) view) : null;
            ArrayList arrayList = new ArrayList();
            xza xzaVar = this.Q2;
            z77 z77Var = xzaVar.y2;
            byte b2 = 1;
            if (z77Var != null) {
                arrayList.add(z77Var);
            } else {
                if (!(xzaVar.m1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = dgc.h(xzaVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) xzaVar.m1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = fg7.s1(xzaVar.a).y1(e);
                tL_messageService.from_id = fg7.s1(xzaVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(xzaVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                z77 z77Var2 = new z77(xzaVar.a, tL_messageService, false, false);
                z77Var2.K5();
                arrayList.add(z77Var2);
            }
            vgb D = vgb.D(launchActivity, xzaVar.a);
            D.S = new nu1(xzaVar, D, view, b2);
            D.U(b, ddb.x(arrayList));
        }
    }
}
