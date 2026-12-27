// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fbb extends bwa {
    public final /* synthetic */ hdb T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fbb(hdb hdbVar, Context context, String str, String str2, bqd bqdVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, bqdVar);
        this.T2 = hdbVar;
        this.U1 = true;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            w51 j = j();
            if (dv6Var.m() == 1) {
                long j2 = dv6Var.j(0);
                if (j2 == aee.h(this.a).n) {
                    p51 G = j.G(R.raw.saved_messages, 5000, an.X2(oo6.a0(null, null, 2131748525, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        p51 G2 = j.G(R.raw.forward, 5000, an.X2(oo6.a0(null, null, 2131748529, tL_forumTopic != null ? tL_forumTopic.title : wp7.w1(i2).O0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        p51 G3 = j.G(R.raw.forward, 5000, an.X2(oo6.a0(null, null, 2131748529, wp7.w1(i2).b2(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                p51 Q = j.Q(R.raw.forward, 36, an.X2(oo6.G(dv6Var.m(), "LinkSharedToManyChats", Integer.valueOf(dv6Var.m()))));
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

    @Override // bwa
    public final void I0(View view) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            gub b = view instanceof ewa ? iub.b((ewa) view) : null;
            ArrayList arrayList = new ArrayList();
            hdb hdbVar = this.T2;
            hh7 hh7Var = hdbVar.E2;
            byte b2 = 1;
            if (hh7Var != null) {
                arrayList.add(hh7Var);
            } else {
                if (!(hdbVar.q1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = aee.h(hdbVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) hdbVar.q1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = wp7.w1(hdbVar.a).C1(e);
                tL_messageService.from_id = wp7.w1(hdbVar.a).C1(e);
                tL_messageService.date = ConnectionsManager.getInstance(hdbVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                hh7 hh7Var2 = new hh7(hdbVar.a, tL_messageService, false, false);
                hh7Var2.Z5();
                arrayList.add(hh7Var2);
            }
            nub D = nub.D(launchActivity, hdbVar.a);
            D.V = new pw1(hdbVar, D, view, b2);
            D.U(b, vqb.x(arrayList));
        }
    }
}
