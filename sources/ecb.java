// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ecb extends bxa {
    public final /* synthetic */ geb T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ecb(geb gebVar, Context context, String str, String str2, krd krdVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, krdVar);
        this.T2 = gebVar;
        this.U1 = true;
    }

    @Override // bxa
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            x51 j = j();
            if (fv6Var.m() == 1) {
                long j2 = fv6Var.j(0);
                if (j2 == mfe.h(this.a).n) {
                    q51 G = j.G(R.raw.saved_messages, 5000, an.X2(qo6.a0(null, null, 2131748525, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        q51 G2 = j.G(R.raw.forward, 5000, an.X2(qo6.a0(null, null, 2131748529, tL_forumTopic != null ? tL_forumTopic.title : kq7.w1(i2).O0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        q51 G3 = j.G(R.raw.forward, 5000, an.X2(qo6.a0(null, null, 2131748529, kq7.w1(i2).b2(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                q51 Q = j.Q(R.raw.forward, 36, an.X2(qo6.G(fv6Var.m(), "LinkSharedToManyChats", Integer.valueOf(fv6Var.m()))));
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

    @Override // bxa
    public final void I0(View view) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            fvb b = view instanceof exa ? hvb.b((exa) view) : null;
            ArrayList arrayList = new ArrayList();
            geb gebVar = this.T2;
            vh7 vh7Var = gebVar.E2;
            byte b2 = 1;
            if (vh7Var != null) {
                arrayList.add(vh7Var);
            } else {
                if (!(gebVar.q1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = mfe.h(gebVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) gebVar.q1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = kq7.w1(gebVar.a).C1(e);
                tL_messageService.from_id = kq7.w1(gebVar.a).C1(e);
                tL_messageService.date = ConnectionsManager.getInstance(gebVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                vh7 vh7Var2 = new vh7(gebVar.a, tL_messageService, false, false);
                vh7Var2.Z5();
                arrayList.add(vh7Var2);
            }
            lvb D = lvb.D(launchActivity, gebVar.a);
            D.V = new qw1(gebVar, D, view, b2);
            D.U(b, urb.x(arrayList));
        }
    }
}
