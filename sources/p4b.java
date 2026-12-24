// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class p4b extends tpa {
    public final /* synthetic */ o6b Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4b(o6b o6bVar, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, null, str, null, false, str2, null, false, false, true, null, k0cVar);
        this.Q2 = o6bVar;
        this.R1 = true;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            j41 j = j();
            if (kp6Var.m() == 1) {
                long j2 = kp6Var.j(0);
                if (j2 == znc.h(this.a).n) {
                    b41 G = j.G(R.raw.saved_messages, 5000, bm.W2(wi6.a0(null, null, 2131748555, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        b41 G2 = j.G(R.raw.forward, 5000, bm.W2(wi6.a0(null, null, 2131748559, tL_forumTopic != null ? tL_forumTopic.title : pk7.u1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        b41 G3 = j.G(R.raw.forward, 5000, bm.W2(wi6.a0(null, null, 2131748559, pk7.u1(i2).Z1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                b41 Q = j.Q(R.raw.forward, 36, bm.W2(wi6.G(kp6Var.m(), "LinkSharedToManyChats", Integer.valueOf(kp6Var.m()))));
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

    @Override // tpa
    public final void I0(View view) {
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            rnb b = view instanceof wpa ? tnb.b((wpa) view) : null;
            ArrayList arrayList = new ArrayList();
            o6b o6bVar = this.Q2;
            fc7 fc7Var = o6bVar.B2;
            byte b2 = 1;
            if (fc7Var != null) {
                arrayList.add(fc7Var);
            } else {
                if (!(o6bVar.q1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = znc.h(o6bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) o6bVar.q1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = pk7.u1(o6bVar.a).A1(e);
                tL_messageService.from_id = pk7.u1(o6bVar.a).A1(e);
                tL_messageService.date = ConnectionsManager.getInstance(o6bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                fc7 fc7Var2 = new fc7(o6bVar.a, tL_messageService, false, false);
                fc7Var2.X5();
                arrayList.add(fc7Var2);
            }
            xnb D = xnb.D(launchActivity, o6bVar.a);
            D.S = new yu1(o6bVar, D, view, b2);
            D.U(b, hkb.x(arrayList));
        }
    }
}
