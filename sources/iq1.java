// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq1 implements cp4, eo8, t18, re, sb2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ iq1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // sb2
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 4:
                yv1Var.C8(document);
                break;
            default:
                yv1Var.D8(document);
                break;
        }
    }

    @Override // eo8
    public final void b(float[] fArr) {
        yv1 yv1Var = this.b;
        fArr[1] = yv1Var.E0.getBottom() - yv1Var.kb;
        fArr[0] = (yv1Var.E0.getTop() + yv1Var.Y9) - nm.M(4.0f);
    }

    @Override // cp4
    public final boolean run() {
        yv1 yv1Var = this.b;
        if (yv1Var.h != null || yv1Var.i8()) {
            return true;
        }
        long a = yv1Var.a();
        return a == 777000 || a == 489000;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 3:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    yv1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                yv1Var.presentFragment(new i6f(6, null));
                break;
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        yv1 yv1Var = this.b;
        b4g a7 = yv1Var.a7(b4gVar);
        ex5 J0 = nm.J0(a7, false);
        int i = J0.a;
        int i2 = J0.c;
        if (yv1Var.Vb != i || yv1Var.Wb != i2) {
            yv1Var.Vb = i;
            yv1Var.Wb = i2;
            yv1Var.q1.requestLayout();
        }
        yv1Var.w.j(a7);
        ie ieVar = yv1Var.d4;
        if (ieVar != null) {
            ieVar.setPadding(i, 0, i2, 0);
        }
        yv1Var.G5();
        yv1Var.K5();
        yv1Var.X7();
        boolean p = a7.a.p(8);
        if (yv1Var.Ub != p) {
            yv1Var.Ub = p;
            yv1Var.q1.K();
        }
        os1 os1Var = yv1Var.J1;
        if (os1Var != null) {
            cif.b(os1Var, a7);
        }
        return b4g.b;
    }
}
