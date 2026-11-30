// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nva extends xga {
    public final /* synthetic */ kxa U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nva(kxa kxaVar, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, kqbVar);
        this.U2 = kxaVar;
        this.V1 = true;
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            e31 j = j();
            if (ej6Var.m() == 1) {
                long j2 = ej6Var.j(0);
                if (j2 == pdc.h(this.a).n) {
                    w21 G = j.G(R.raw.saved_messages, 5000, gl.T2(sc6.a0(null, null, 2131748632, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        w21 G2 = j.G(R.raw.forward, 5000, gl.T2(sc6.a0(null, null, 2131748636, tL_forumTopic != null ? tL_forumTopic.title : ce7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        w21 G3 = j.G(R.raw.forward, 5000, gl.T2(sc6.a0(null, null, 2131748636, ce7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                w21 Q = j.Q(R.raw.forward, 36, gl.T2(sc6.G(ej6Var.m(), "LinkSharedToManyChats", Integer.valueOf(ej6Var.m()))));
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

    @Override // xga
    public final void N0(View view) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            ceb b = view instanceof aha ? eeb.b((aha) view) : null;
            ArrayList arrayList = new ArrayList();
            kxa kxaVar = this.U2;
            y57 y57Var = kxaVar.C2;
            byte b2 = 1;
            if (y57Var != null) {
                arrayList.add(y57Var);
            } else {
                if (!(kxaVar.s1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = pdc.h(kxaVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) kxaVar.s1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ce7.s1(kxaVar.a).y1(e);
                tL_messageService.from_id = ce7.s1(kxaVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(kxaVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                y57 y57Var2 = new y57(kxaVar.a, tL_messageService, false, false);
                y57Var2.K5();
                arrayList.add(y57Var2);
            }
            jeb D = jeb.D(launchActivity, kxaVar.a);
            D.S = new bu1(kxaVar, D, view, b2);
            D.U(b, rab.x(arrayList));
        }
    }
}
