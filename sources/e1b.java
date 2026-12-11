// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class e1b extends gma {
    public final /* synthetic */ d3b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1b(d3b d3bVar, Context context, String str, String str2, ewb ewbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, ewbVar);
        this.Q2 = d3bVar;
        this.R1 = true;
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            m41 j = j();
            if (vn6Var.m() == 1) {
                long j2 = vn6Var.j(0);
                if (j2 == djc.h(this.a).n) {
                    e41 G = j.G(R.raw.saved_messages, 5000, am.V2(jh6.a0(null, null, 2131748613, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        e41 G2 = j.G(R.raw.forward, 5000, am.V2(jh6.a0(null, null, 2131748617, tL_forumTopic != null ? tL_forumTopic.title : li7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        e41 G3 = j.G(R.raw.forward, 5000, am.V2(jh6.a0(null, null, 2131748617, li7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                e41 Q = j.Q(R.raw.forward, 36, am.V2(jh6.G(vn6Var.m(), "LinkSharedToManyChats", Integer.valueOf(vn6Var.m()))));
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

    @Override // gma
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            ujb b = view instanceof jma ? wjb.b((jma) view) : null;
            ArrayList arrayList = new ArrayList();
            d3b d3bVar = this.Q2;
            ca7 ca7Var = d3bVar.B2;
            byte b2 = 1;
            if (ca7Var != null) {
                arrayList.add(ca7Var);
            } else {
                if (!(d3bVar.n1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = djc.h(d3bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) d3bVar.n1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = li7.s1(d3bVar.a).y1(e);
                tL_messageService.from_id = li7.s1(d3bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(d3bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                ca7 ca7Var2 = new ca7(d3bVar.a, tL_messageService, false, false);
                ca7Var2.N5();
                arrayList.add(ca7Var2);
            }
            bkb D = bkb.D(launchActivity, d3bVar.a);
            D.S = new gv1(d3bVar, D, view, b2);
            D.U(b, kgb.x(arrayList));
        }
    }
}
