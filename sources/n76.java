// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n76 implements Runnable {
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

    public /* synthetic */ n76(LaunchActivity launchActivity, e eVar, int i, TLRPC.User user, TLRPC.TL_messages_botApp tL_messages_botApp, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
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
        String str = LaunchActivity.D1;
        e eVar = this.b;
        if (eVar == null || !LaunchActivity.F1) {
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
        mad b = mad.b(i, j, j, null, null, 3, 0, 0L, botApp, z, str2, user, 0, z2, z3);
        if (launchActivity.O() == null || launchActivity.O().l(b) == null) {
            iaf.c(launchActivity.P, user.id);
            fy0 fy0Var = new fy0(launchActivity, eVar.getResourceProvider());
            xx0 xx0Var = fy0Var.E;
            if (xx0Var != null) {
                xx0Var.setWasOpenedByLinkIntent(this.s);
            }
            fy0Var.B(!z2);
            if (z3) {
                fy0Var.C(true, false, fy0Var.g0);
            }
            fy0Var.C0 = false;
            fy0Var.m0 = launchActivity;
            fy0Var.x(eVar, b);
            fy0Var.show();
            if (tL_messages_botApp.inactive || this.w) {
                TLRPC.User X1 = oj7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J));
                ArrayList<TLRPC.TL_attachMenuBot> arrayList = sy6.d0(fy0Var.I).b.bots;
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
                    if (tL_attachMenuBot.bot_id == fy0Var.J) {
                        break;
                    }
                }
                if (tL_attachMenuBot != null) {
                    bm.g3(new d40(fy0Var, tL_attachMenuBot.show_in_side_menu ? tL_attachMenuBot.show_in_attach_menu ? ki6.a0(null, null, 2131753125, X1.first_name) : ki6.a0(null, null, 2131753124, X1.first_name) : ki6.a0(null, null, 2131753126, X1.first_name), (byte) 23), 200L);
                }
            }
        }
    }
}
