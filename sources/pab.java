// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class pab extends tva {
    public final /* synthetic */ pcb T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pab(pcb pcbVar, Context context, String str, String str2, f6c f6cVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, f6cVar);
        this.T2 = pcbVar;
        this.U1 = true;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            d51 j = j();
            if (cu6Var.m() == 1) {
                long j2 = cu6Var.j(0);
                if (j2 == ztc.h(this.a).n) {
                    w41 G = j.G(R.raw.saved_messages, 5000, cm.V2(on6.a0(null, null, 2131748568, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        w41 G2 = j.G(R.raw.forward, 5000, cm.V2(on6.a0(null, null, 2131748572, tL_forumTopic != null ? tL_forumTopic.title : ep7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        w41 G3 = j.G(R.raw.forward, 5000, cm.V2(on6.a0(null, null, 2131748572, ep7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                w41 Q = j.Q(R.raw.forward, 36, cm.V2(on6.G(cu6Var.m(), "LinkSharedToManyChats", Integer.valueOf(cu6Var.m()))));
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

    @Override // tva
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            ktb b = view instanceof xva ? mtb.b((xva) view) : null;
            ArrayList arrayList = new ArrayList();
            pcb pcbVar = this.T2;
            ug7 ug7Var = pcbVar.E2;
            byte b2 = 1;
            if (ug7Var != null) {
                arrayList.add(ug7Var);
            } else {
                if (!(pcbVar.o1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = ztc.h(pcbVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) pcbVar.o1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ep7.s1(pcbVar.a).y1(e);
                tL_messageService.from_id = ep7.s1(pcbVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(pcbVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                ug7 ug7Var2 = new ug7(pcbVar.a, tL_messageService, false, false);
                ug7Var2.S5();
                arrayList.add(ug7Var2);
            }
            qtb D = qtb.D(launchActivity, pcbVar.a);
            D.V = new yv1(pcbVar, D, view, b2);
            D.U(b, aqb.x(arrayList));
        }
    }
}
