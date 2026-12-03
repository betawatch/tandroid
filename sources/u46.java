// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u46 implements Runnable {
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

    public /* synthetic */ u46(LaunchActivity launchActivity, e eVar, int i, TLRPC.User user, TLRPC.TL_messages_botApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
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
        String str = LaunchActivity.C1;
        e eVar = this.b;
        if (eVar == null || !LaunchActivity.E1) {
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
        x5d b = x5d.b(i, j, j, null, null, 3, 0, 0L, botApp, z, str2, user, 0, z2, z3);
        if (launchActivity.O() == null || launchActivity.O().l(b) == null) {
            p5f.c(launchActivity.P, user.id);
            vx0 vx0Var = new vx0(launchActivity, eVar.getResourceProvider());
            nx0 nx0Var = vx0Var.E;
            if (nx0Var != null) {
                nx0Var.setWasOpenedByLinkIntent(this.s);
            }
            vx0Var.B(!z2);
            if (z3) {
                vx0Var.C(true, false, vx0Var.g0);
            }
            vx0Var.C0 = false;
            vx0Var.m0 = launchActivity;
            vx0Var.x(eVar, b);
            vx0Var.show();
            if (tL_messages_botApp.inactive || this.w) {
                TLRPC.User X1 = ah7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J));
                ArrayList<TLRPC.TL_attachMenuBot> arrayList = iw6.d0(vx0Var.I).b.bots;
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
                    if (tL_attachMenuBot.bot_id == vx0Var.J) {
                        break;
                    }
                }
                if (tL_attachMenuBot != null) {
                    pl.f3(new x30(vx0Var, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? qf6.a0(null, null, 2131753123, X1.first_name) : qf6.a0(null, null, 2131753122, X1.first_name) : qf6.a0(null, null, 2131753124, X1.first_name), (byte) 22), 200L);
                }
            }
        }
    }
}
