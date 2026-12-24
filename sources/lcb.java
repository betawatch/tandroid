// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class lcb extends jxa {
    public final /* synthetic */ meb T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcb(meb mebVar, Context context, String str, String str2, h8c h8cVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, h8cVar);
        this.T2 = mebVar;
        this.U1 = true;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            d61 j = j();
            if (mv6Var.m() == 1) {
                long j2 = mv6Var.j(0);
                if (j2 == hwc.h(this.a).n) {
                    w51 G = j.G(R.raw.saved_messages, 5000, cn.W2(xo6.a0(null, null, 2131748522, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        w51 G2 = j.G(R.raw.forward, 5000, cn.W2(xo6.a0(null, null, 2131748526, tL_forumTopic != null ? tL_forumTopic.title : pq7.v1(i2).N0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        w51 G3 = j.G(R.raw.forward, 5000, cn.W2(xo6.a0(null, null, 2131748526, pq7.v1(i2).a2(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                w51 Q = j.Q(R.raw.forward, 36, cn.W2(xo6.G(mv6Var.m(), "LinkSharedToManyChats", Integer.valueOf(mv6Var.m()))));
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

    @Override // jxa
    public final void I0(View view) {
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
            mvb b = view instanceof mxa ? ovb.b((mxa) view) : null;
            ArrayList arrayList = new ArrayList();
            meb mebVar = this.T2;
            fi7 fi7Var = mebVar.E2;
            byte b2 = 1;
            if (fi7Var != null) {
                arrayList.add(fi7Var);
            } else {
                if (!(mebVar.q1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = hwc.h(mebVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) mebVar.q1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = pq7.v1(mebVar.a).B1(e);
                tL_messageService.from_id = pq7.v1(mebVar.a).B1(e);
                tL_messageService.date = ConnectionsManager.getInstance(mebVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                fi7 fi7Var2 = new fi7(mebVar.a, tL_messageService, false, false);
                fi7Var2.Z5();
                arrayList.add(fi7Var2);
            }
            svb D = svb.D(launchActivity, mebVar.a);
            D.V = new xw1(mebVar, D, view, b2);
            D.U(b, bsb.x(arrayList));
        }
    }
}
