// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            b41 j = j();
            if (am6Var.m() == 1) {
                long j2 = am6Var.j(0);
                if (j2 == ygc.h(this.a).n) {
                    t31 G = j.G(R.raw.saved_messages, 5000, ol.T2(pf6.a0(null, null, 2131748629, new Object[0])));
                    G.s = false;
                    G.u = true;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j2 < 0) {
                        t31 G2 = j.G(R.raw.forward, 5000, ol.T2(pf6.a0(null, null, 2131748633, tL_forumTopic != null ? tL_forumTopic.title : zg7.s1(i2).M0(Long.valueOf(-j2)).title)));
                        G2.s = false;
                        G2.u = true;
                        G2.j();
                    } else {
                        t31 G3 = j.G(R.raw.forward, 5000, ol.T2(pf6.a0(null, null, 2131748633, zg7.s1(i2).X1(Long.valueOf(j2)).first_name)));
                        G3.s = false;
                        G3.u = true;
                        G3.j();
                    }
                }
            } else {
                t31 Q = j.Q(R.raw.forward, 36, ol.T2(pf6.G(am6Var.m(), "LinkSharedToManyChats", Integer.valueOf(am6Var.m()))));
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
            t87 t87Var = q0bVar.y2;
            byte b2 = 1;
            if (t87Var != null) {
                arrayList.add(t87Var);
            } else {
                if (!(q0bVar.m1() instanceof TL_stars.TL_starGiftUnique)) {
                    return;
                }
                long e = ygc.h(q0bVar.a).e();
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) q0bVar.m1();
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tL_messageService.peer_id = zg7.s1(q0bVar.a).y1(e);
                tL_messageService.from_id = zg7.s1(q0bVar.a).y1(e);
                tL_messageService.date = ConnectionsManager.getInstance(q0bVar.a).getCurrentTime();
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = new TLRPC.TL_messageActionStarGiftUnique();
                tL_messageActionStarGiftUnique.gift = tL_starGiftUnique;
                tL_messageActionStarGiftUnique.upgrade = true;
                tL_messageService.action = tL_messageActionStarGiftUnique;
                t87 t87Var2 = new t87(q0bVar.a, tL_messageService, false, false);
                t87Var2.L5();
                arrayList.add(t87Var2);
            }
            ohb D = ohb.D(launchActivity, q0bVar.a);
            D.S = new av1(q0bVar, D, view, b2);
            D.U(b, wdb.x(arrayList));
        }
    }
}
