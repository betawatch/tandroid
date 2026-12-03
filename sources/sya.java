// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sya extends yja {
    public final /* synthetic */ p0b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sya(p0b p0bVar, Context context, String str, String str2, rtb rtbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, rtbVar);
        this.Q2 = p0bVar;
        this.R1 = true;
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            b41 j = j();
            if (zl6Var.m() == 1) {
                long j2 = zl6Var.j(0);
                if (j2 == xgc.h(this.a).n) {
                    t31 G = j.G(R.raw.saved_messages, 5000, ol.T2(of6.a0(null, null, 2131748629, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        t31 G2 = j.G(R.raw.forward, 5000, ol.T2(of6.a0(null, null, 2131748633, tL_forumTopic != null ? tL_forumTopic.title : yg7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        t31 G3 = j.G(R.raw.forward, 5000, ol.T2(of6.a0(null, null, 2131748633, yg7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                t31 Q = j.Q(R.raw.forward, 36, ol.T2(of6.G(zl6Var.m(), "LinkSharedToManyChats", Integer.valueOf(zl6Var.m()))));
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

    @Override // yja
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            ghb b = view instanceof bka ? ihb.b((bka) view) : null;
            ArrayList arrayList = new ArrayList();
            p0b p0bVar = this.Q2;
            s87 s87Var = p0bVar.y2;
            byte b2 = 1;
            if (s87Var != null) {
                arrayList.add(s87Var);
            } else {
                if (!(p0bVar.m1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = xgc.h(p0bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) p0bVar.m1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = yg7.s1(p0bVar.a).y1(e);
                tL_messageService.from_id = yg7.s1(p0bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(p0bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                s87 s87Var2 = new s87(p0bVar.a, tL_messageService, false, false);
                s87Var2.L5();
                arrayList.add(s87Var2);
            }
            nhb D = nhb.D(launchActivity, p0bVar.a);
            D.S = new av1(p0bVar, D, view, b2);
            D.U(b, vdb.x(arrayList));
        }
    }
}
