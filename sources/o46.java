// default package

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o46 implements Runnable {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ e b;
    public final /* synthetic */ int c;
    public final /* synthetic */ s8d d;
    public final /* synthetic */ ild e;
    public final /* synthetic */ AtomicBoolean f;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ o46(LaunchActivity launchActivity, e eVar, int i, s8d s8dVar, ild ildVar, AtomicBoolean atomicBoolean, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = launchActivity;
        this.b = eVar;
        this.c = i;
        this.d = s8dVar;
        this.e = ildVar;
        this.f = atomicBoolean;
        this.h = str;
        this.n = z;
        this.r = z2;
        this.s = z3;
        this.w = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mkb mkbVar;
        String str = LaunchActivity.I1;
        e eVar = this.b;
        if (eVar == null || !LaunchActivity.K1) {
            return;
        }
        LaunchActivity launchActivity = this.a;
        if (launchActivity.isFinishing() || launchActivity.isDestroyed()) {
            return;
        }
        s8d s8dVar = this.d;
        long j = s8dVar.id;
        ild ildVar = this.e;
        jlb jlbVar = ildVar.app;
        boolean z = this.f.get();
        int i = this.c;
        String str2 = this.h;
        boolean z2 = this.n;
        boolean z3 = this.r;
        m8g b = m8g.b(i, j, j, null, null, 3, 0, 0L, jlbVar, z, str2, s8dVar, 0, z2, z3);
        if (launchActivity.P() == null || launchActivity.P().m(b) == null) {
            i9i.c(launchActivity.S, s8dVar.id);
            cy0 cy0Var = new cy0(launchActivity, eVar.getResourceProvider());
            ux0 ux0Var = cy0Var.H;
            if (ux0Var != null) {
                ux0Var.setWasOpenedByLinkIntent(this.s);
            }
            cy0Var.B(!z2);
            if (z3) {
                cy0Var.C(true, false, cy0Var.j0);
            }
            cy0Var.F0 = false;
            cy0Var.p0 = launchActivity;
            cy0Var.x(eVar, b);
            cy0Var.show();
            if (ildVar.inactive || this.w) {
                s8d b2 = gg7.w1(cy0Var.L).b2(Long.valueOf(cy0Var.M));
                ArrayList<mkb> arrayList = cw6.e0(cy0Var.L).b.bots;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        mkbVar = null;
                        break;
                    }
                    mkb mkbVar2 = arrayList.get(i2);
                    i2++;
                    mkbVar = mkbVar2;
                    if (mkbVar.bot_id == cy0Var.M) {
                        break;
                    }
                }
                if (mkbVar != null) {
                    pm.i3(new e20(cy0Var, mkbVar.show_in_side_menu ? mkbVar.show_in_attach_menu ? rf6.a0(null, null, 2131753093, b2.first_name) : rf6.a0(null, null, 2131753092, b2.first_name) : rf6.a0(null, null, 2131753094, b2.first_name), (byte) 25), 200L);
                }
            }
        }
    }
}
