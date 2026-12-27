// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td6 implements Runnable {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ e b;
    public final /* synthetic */ int c;
    public final /* synthetic */ TLRPC.User d;
    public final /* synthetic */ TLRPC.TL_messages_botApp e;
    public final /* synthetic */ AtomicBoolean f;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ td6(LaunchActivity launchActivity, e eVar, int i, TLRPC.User user, TLRPC.TL_messages_botApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = user;
        this.e = tL_messages_botApp;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        String str = LaunchActivity.I1;
        e eVar = this.b;
        if (eVar == null || !LaunchActivity.K1) {
            return;
        }
        LaunchActivity launchActivity = this.a;
        if (launchActivity.isFinishing() || launchActivity.isDestroyed()) {
            return;
        }
        TLRPC.User user = this.d;
        long j = user.id;
        TLRPC.TL_messages_botApp tL_messages_botApp = this.e;
        TLRPC.BotApp botApp = tL_messages_botApp.app;
        boolean z = this.f.get();
        int i = this.c;
        String str2 = this.h;
        boolean z2 = this.n;
        boolean z3 = this.r;
        o6f b = o6f.b(i, j, j, null, null, 3, 0, 0L, botApp, z, str2, user, 0, z2, z3);
        if (launchActivity.P() == null || launchActivity.P().l(b) == null) {
            y6h.c(launchActivity.S, user.id);
            nz0 nz0Var = new nz0(launchActivity, eVar.getResourceProvider());
            fz0 fz0Var = nz0Var.H;
            if (fz0Var != null) {
                fz0Var.setWasOpenedByLinkIntent(this.s);
            }
            nz0Var.B(!z2);
            if (z3) {
                nz0Var.C(true, false, nz0Var.j0);
            }
            nz0Var.F0 = false;
            nz0Var.p0 = launchActivity;
            nz0Var.x(eVar, b);
            nz0Var.show();
            if (tL_messages_botApp.inactive || this.w) {
                TLRPC.User b2 = kq7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M));
                ArrayList<TLRPC.TL_attachMenuBot> arrayList = q57.e0(nz0Var.L).b.bots;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        tL_attachMenuBot = null;
                        break;
                    }
                    TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
                    i2++;
                    tL_attachMenuBot = tL_attachMenuBot2;
                    if (tL_attachMenuBot.bot_id == nz0Var.M) {
                        break;
                    }
                }
                if (tL_attachMenuBot != null) {
                    an.i3(new y20(nz0Var, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? qo6.a0(null, null, 2131753093, b2.first_name) : qo6.a0(null, null, 2131753092, b2.first_name) : qo6.a0(null, null, 2131753094, b2.first_name), (byte) 25), 200L);
                }
            }
        }
    }
}
