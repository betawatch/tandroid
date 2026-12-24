// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq1 implements fo4, oo8, l18, vd, xb2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ aq1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        zv1 zv1Var = this.b;
        bhd P6 = zv1Var.P6(bhdVar);
        hx5 J0 = bm.J0(P6, false);
        int i = J0.a;
        int i2 = J0.c;
        if (zv1Var.Qb != i || zv1Var.Rb != i2) {
            zv1Var.Qb = i;
            zv1Var.Rb = i2;
            zv1Var.n1.requestLayout();
        }
        zv1Var.w.j(P6);
        kd kdVar = zv1Var.a4;
        if (kdVar != null) {
            kdVar.setPadding(i, 0, i2, 0);
        }
        zv1Var.y5();
        zv1Var.C5();
        zv1Var.M7();
        boolean p = P6.a.p(8);
        if (zv1Var.Pb != p) {
            zv1Var.Pb = p;
            zv1Var.n1.K();
        }
        ks1 ks1Var = zv1Var.G1;
        if (ks1Var != null) {
            cvc.b(ks1Var, P6);
        }
        return bhd.b;
    }

    @Override // xb2
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 4:
                zv1Var.q8(document);
                break;
            default:
                zv1Var.r8(document);
                break;
        }
    }

    @Override // oo8
    public final void b(float[] fArr) {
        zv1 zv1Var = this.b;
        fArr[1] = zv1Var.B0.getBottom() - zv1Var.fb;
        fArr[0] = (zv1Var.B0.getTop() + zv1Var.T9) - bm.M(4.0f);
    }

    @Override // fo4
    public final boolean run() {
        zv1 zv1Var = this.b;
        if (zv1Var.h != null || zv1Var.X7()) {
            return true;
        }
        long a = zv1Var.a();
        return a == 777000 || a == 489000;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 3:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    zv1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                zv1Var.presentFragment(new lkc(6, null));
                break;
        }
    }
}
