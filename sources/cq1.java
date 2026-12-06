// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq1 implements vk8, by7, td, rb2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ cq1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // rb2
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 3:
                gw1Var.r8(document);
                break;
            default:
                gw1Var.s8(document);
                break;
        }
    }

    @Override // vk8
    public final void b(float[] fArr) {
        gw1 gw1Var = this.b;
        fArr[1] = gw1Var.A0.getBottom() - gw1Var.ab;
        fArr[0] = (gw1Var.A0.getTop() + gw1Var.R9) - ul.M(4.0f);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    gw1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            default:
                gw1Var.presentFragment(new lfc(6, null));
                break;
        }
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        gw1 gw1Var = this.b;
        zad Q6 = gw1Var.Q6(zadVar);
        uu5 I0 = ul.I0(Q6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (gw1Var.Lb != i || gw1Var.Mb != i2) {
            gw1Var.Lb = i;
            gw1Var.Mb = i2;
            gw1Var.m1.requestLayout();
        }
        gw1Var.w.j(Q6);
        ld ldVar = gw1Var.Z3;
        if (ldVar != null) {
            ldVar.setPadding(i, 0, i2, 0);
        }
        gw1Var.z5();
        gw1Var.D5();
        gw1Var.O7();
        boolean p = Q6.a.p(8);
        if (gw1Var.Kb != p) {
            gw1Var.Kb = p;
            gw1Var.m1.K();
        }
        os1 os1Var = gw1Var.F1;
        if (os1Var != null) {
            gpc.b(os1Var, Q6);
        }
        return zad.b;
    }
}
