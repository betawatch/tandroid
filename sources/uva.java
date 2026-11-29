// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uva extends dha {
    public final /* synthetic */ sxa U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uva(sxa sxaVar, Context context, String str, String str2, wqb wqbVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, wqbVar);
        this.U2 = sxaVar;
        this.V1 = true;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            d41 j = j();
            if (zj6Var.m() == 1) {
                long j2 = zj6Var.j(0);
                if (j2 == aec.h(this.a).n) {
                    v31 G = j.G(R.raw.saved_messages, 5000, hm.S2(nd6.a0(null, null, 2131748608, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        v31 G2 = j.G(R.raw.forward, 5000, hm.S2(nd6.a0(null, null, 2131748612, tL_forumTopic != null ? tL_forumTopic.title : ye7.t1(i2).N0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        v31 G3 = j.G(R.raw.forward, 5000, hm.S2(nd6.a0(null, null, 2131748612, ye7.t1(i2).Y1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                v31 Q = j.Q(R.raw.forward, 36, hm.S2(nd6.G(zj6Var.m(), "LinkSharedToManyChats", Integer.valueOf(zj6Var.m()))));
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

    @Override // dha
    public final void N0(View view) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            leb b = view instanceof hha ? neb.b((hha) view) : null;
            ArrayList arrayList = new ArrayList();
            sxa sxaVar = this.U2;
            s67 s67Var = sxaVar.C2;
            byte b2 = 1;
            if (s67Var != null) {
                arrayList.add(s67Var);
            } else {
                if (!(sxaVar.s1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = aec.h(sxaVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) sxaVar.s1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = ye7.t1(sxaVar.a).z1(e);
                tL_messageService.from_id = ye7.t1(sxaVar.a).z1(e);
                tL_messageService.date = ConnectionsManager.getInstance(sxaVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                s67 s67Var2 = new s67(sxaVar.a, tL_messageService, false, false);
                s67Var2.K5();
                arrayList.add(s67Var2);
            }
            seb D = seb.D(launchActivity, sxaVar.a);
            D.S = new yu1(sxaVar, D, view, b2);
            D.U(b, zab.x(arrayList));
        }
    }
}
