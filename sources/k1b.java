// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k1b extends nma {
    public final /* synthetic */ h3b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1b(h3b h3bVar, Context context, String str, String str2, iwb iwbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, iwbVar);
        this.Q2 = h3bVar;
        this.R1 = true;
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            m41 j = j();
            if (wn6Var.m() == 1) {
                long j2 = wn6Var.j(0);
                if (j2 == njc.h(this.a).n) {
                    e41 G = j.G(R.raw.saved_messages, 5000, bm.V2(kh6.a0(null, null, 2131748621, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        e41 G2 = j.G(R.raw.forward, 5000, bm.V2(kh6.a0(null, null, 2131748625, tL_forumTopic != null ? tL_forumTopic.title : xi7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        e41 G3 = j.G(R.raw.forward, 5000, bm.V2(kh6.a0(null, null, 2131748625, xi7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                e41 Q = j.Q(R.raw.forward, 36, bm.V2(kh6.G(wn6Var.m(), "LinkSharedToManyChats", Integer.valueOf(wn6Var.m()))));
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

    @Override // nma
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            zjb b = view instanceof qma ? bkb.b((qma) view) : null;
            ArrayList arrayList = new ArrayList();
            h3b h3bVar = this.Q2;
            pa7 pa7Var = h3bVar.y2;
            byte b2 = 1;
            if (pa7Var != null) {
                arrayList.add(pa7Var);
            } else {
                if (!(h3bVar.m1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = njc.h(h3bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) h3bVar.m1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = xi7.s1(h3bVar.a).y1(e);
                tL_messageService.from_id = xi7.s1(h3bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(h3bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                pa7 pa7Var2 = new pa7(h3bVar.a, tL_messageService, false, false);
                pa7Var2.M5();
                arrayList.add(pa7Var2);
            }
            gkb D = gkb.D(launchActivity, h3bVar.a);
            D.S = new jv1(h3bVar, D, view, b2);
            D.U(b, pgb.x(arrayList));
        }
    }
}
