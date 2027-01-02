// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k26 implements Runnable {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ e b;
    public final /* synthetic */ int c;
    public final /* synthetic */ w8d d;
    public final /* synthetic */ mld e;
    public final /* synthetic */ AtomicBoolean f;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ k26(LaunchActivity launchActivity, e eVar, int i, w8d w8dVar, mld mldVar, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = w8dVar;
        this.e = mldVar;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        efb efbVar;
        String str = LaunchActivity.I1;
        e eVar = this.b;
        if (eVar == null || !LaunchActivity.K1) {
            return;
        }
        LaunchActivity launchActivity = this.a;
        if (launchActivity.isFinishing() || launchActivity.isDestroyed()) {
            return;
        }
        w8d w8dVar = this.d;
        long j = w8dVar.id;
        mld mldVar = this.e;
        bgb bgbVar = mldVar.app;
        boolean z = this.f.get();
        int i = this.c;
        String str2 = this.h;
        boolean z2 = this.n;
        boolean z3 = this.r;
        g8g b = g8g.b(i, j, j, null, null, 3, 0, 0L, bgbVar, z, str2, w8dVar, 0, z2, z3);
        if (launchActivity.P() == null || launchActivity.P().m(b) == null) {
            xai.c(launchActivity.S, w8dVar.id);
            xx0 xx0Var = new xx0(launchActivity, eVar.getResourceProvider());
            qx0 qx0Var = xx0Var.H;
            if (qx0Var != null) {
                qx0Var.setWasOpenedByLinkIntent(this.s);
            }
            xx0Var.B(!z2);
            if (z3) {
                xx0Var.C(true, false, xx0Var.j0);
            }
            xx0Var.F0 = false;
            xx0Var.p0 = launchActivity;
            xx0Var.x(eVar, b);
            xx0Var.show();
            if (mldVar.inactive || this.w) {
                w8d b2 = rd7.w1(xx0Var.L).b2(Long.valueOf(xx0Var.M));
                ArrayList<efb> arrayList = ut6.e0(xx0Var.L).b.bots;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        efbVar = null;
                        break;
                    }
                    efb efbVar2 = arrayList.get(i2);
                    i2++;
                    efbVar = efbVar2;
                    if (efbVar.bot_id == xx0Var.M) {
                        break;
                    }
                }
                if (efbVar != null) {
                    pm.i3(new d20(xx0Var, efbVar.show_in_side_menu ? efbVar.show_in_attach_menu ? md6.a0(null, null, 2131753093, b2.first_name) : md6.a0(null, null, 2131753092, b2.first_name) : md6.a0(null, null, 2131753094, b2.first_name), (byte) 25), 200L);
                }
            }
        }
    }
}
