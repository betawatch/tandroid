// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qr1 implements ys4, wt8, v68, ve, td2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ qr1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        qx1 qx1Var = this.b;
        h8f a7 = qx1Var.a7(h8fVar);
        r26 J0 = an.J0(a7, false);
        int i = J0.a;
        int i2 = J0.c;
        if (qx1Var.Vb != i || qx1Var.Wb != i2) {
            qx1Var.Vb = i;
            qx1Var.Wb = i2;
            qx1Var.q1.requestLayout();
        }
        qx1Var.w.j(a7);
        me meVar = qx1Var.d4;
        if (meVar != null) {
            meVar.setPadding(i, 0, i2, 0);
        }
        qx1Var.G5();
        qx1Var.K5();
        qx1Var.X7();
        boolean p = a7.a.p(8);
        if (qx1Var.Ub != p) {
            qx1Var.Ub = p;
            qx1Var.q1.K();
        }
        yt1 yt1Var = qx1Var.J1;
        if (yt1Var != null) {
            dme.b(yt1Var, a7);
        }
        return h8f.b;
    }

    @Override // td2
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 4:
                qx1Var.C8(document);
                break;
            default:
                qx1Var.D8(document);
                break;
        }
    }

    @Override // wt8
    public final void b(float[] fArr) {
        qx1 qx1Var = this.b;
        fArr[1] = qx1Var.E0.getBottom() - qx1Var.kb;
        fArr[0] = (qx1Var.E0.getTop() + qx1Var.Y9) - an.M(4.0f);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 3:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    qx1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            default:
                qx1Var.presentFragment(new mae(6, null));
                break;
        }
    }

    @Override // ys4
    public final boolean run() {
        qx1 qx1Var = this.b;
        if (qx1Var.h != null || qx1Var.i8()) {
            return true;
        }
        long a = qx1Var.a();
        return a == 777000 || a == 489000;
    }
}
