// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class tya extends zja {
    public final /* synthetic */ q0b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tya(q0b q0bVar, Context context, String str, String str2, stb stbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, stbVar);
        this.Q2 = q0bVar;
        this.R1 = true;
    }

    @Override // zja
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            c41 j = j();
            if (bm6Var.m() == 1) {
                long j2 = bm6Var.j(0);
                if (j2 == ygc.h(this.a).n) {
                    u31 G = j.G(R.raw.saved_messages, 5000, pl.U2(qf6.a0(null, null, 2131748629, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        u31 G2 = j.G(R.raw.forward, 5000, pl.U2(qf6.a0(null, null, 2131748633, tL_forumTopic != null ? tL_forumTopic.title : ah7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        u31 G3 = j.G(R.raw.forward, 5000, pl.U2(qf6.a0(null, null, 2131748633, ah7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                u31 Q = j.Q(R.raw.forward, 36, pl.U2(qf6.G(bm6Var.m(), "LinkSharedToManyChats", Integer.valueOf(bm6Var.m()))));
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

    @Override // zja
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            hhb b = view instanceof cka ? jhb.b((cka) view) : null;
            ArrayList arrayList = new ArrayList();
            q0b q0bVar = this.Q2;
            u87 u87Var = q0bVar.y2;
            byte b2 = 1;
            if (u87Var != null) {
                arrayList.add(u87Var);
            } else {
                if (!(q0bVar.m1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = ygc.h(q0bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) q0bVar.m1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ah7.s1(q0bVar.a).y1(e);
                tL_messageService.from_id = ah7.s1(q0bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(q0bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                u87 u87Var2 = new u87(q0bVar.a, tL_messageService, false, false);
                u87Var2.M5();
                arrayList.add(u87Var2);
            }
            ohb D = ohb.D(launchActivity, q0bVar.a);
            D.S = new bv1(q0bVar, D, view, b2);
            D.U(b, wdb.x(arrayList));
        }
    }
}
