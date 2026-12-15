// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class s2b extends una {
    public final /* synthetic */ t4b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2b(t4b t4bVar, Context context, String str, String str2, ayb aybVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, aybVar);
        this.Q2 = t4bVar;
        this.R1 = true;
    }

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            m41 j = j();
            if (uo6Var.m() == 1) {
                long j2 = uo6Var.j(0);
                if (j2 == glc.h(this.a).n) {
                    e41 G = j.G(R.raw.saved_messages, 5000, bm.V2(ii6.a0(null, null, 2131748604, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        e41 G2 = j.G(R.raw.forward, 5000, bm.V2(ii6.a0(null, null, 2131748608, tL_forumTopic != null ? tL_forumTopic.title : mj7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        e41 G3 = j.G(R.raw.forward, 5000, bm.V2(ii6.a0(null, null, 2131748608, mj7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                e41 Q = j.Q(R.raw.forward, 36, bm.V2(ii6.G(uo6Var.m(), "LinkSharedToManyChats", Integer.valueOf(uo6Var.m()))));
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

    @Override // una
    public final void H0(View view) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            qlb b = view instanceof xna ? slb.b((xna) view) : null;
            ArrayList arrayList = new ArrayList();
            t4b t4bVar = this.Q2;
            bb7 bb7Var = t4bVar.B2;
            byte b2 = 1;
            if (bb7Var != null) {
                arrayList.add(bb7Var);
            } else {
                if (!(t4bVar.n1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = glc.h(t4bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) t4bVar.n1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = mj7.s1(t4bVar.a).y1(e);
                tL_messageService.from_id = mj7.s1(t4bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(t4bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                bb7 bb7Var2 = new bb7(t4bVar.a, tL_messageService, false, false);
                bb7Var2.P5();
                arrayList.add(bb7Var2);
            }
            xlb D = xlb.D(launchActivity, t4bVar.a);
            D.S = new fv1(t4bVar, D, view, b2);
            D.U(b, gib.x(arrayList));
        }
    }
}
