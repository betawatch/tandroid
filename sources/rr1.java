// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr1 implements zs4, wu8, s78, ve, ud2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ rr1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        rx1 rx1Var = this.b;
        w9f a7 = rx1Var.a7(w9fVar);
        t26 J0 = an.J0(a7, false);
        int i = J0.a;
        int i2 = J0.c;
        if (rx1Var.Vb != i || rx1Var.Wb != i2) {
            rx1Var.Vb = i;
            rx1Var.Wb = i2;
            rx1Var.q1.requestLayout();
        }
        rx1Var.w.j(a7);
        me meVar = rx1Var.d4;
        if (meVar != null) {
            meVar.setPadding(i, 0, i2, 0);
        }
        rx1Var.G5();
        rx1Var.K5();
        rx1Var.X7();
        boolean p = a7.a.p(8);
        if (rx1Var.Ub != p) {
            rx1Var.Ub = p;
            rx1Var.q1.K();
        }
        zt1 zt1Var = rx1Var.J1;
        if (zt1Var != null) {
            sne.b(zt1Var, a7);
        }
        return w9f.b;
    }

    @Override // ud2
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 4:
                rx1Var.C8(document);
                break;
            default:
                rx1Var.D8(document);
                break;
        }
    }

    @Override // wu8
    public final void b(float[] fArr) {
        rx1 rx1Var = this.b;
        fArr[1] = rx1Var.E0.getBottom() - rx1Var.kb;
        fArr[0] = (rx1Var.E0.getTop() + rx1Var.Y9) - an.M(4.0f);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 3:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rx1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            default:
                rx1Var.presentFragment(new ybe(6, null));
                break;
        }
    }

    @Override // zs4
    public final boolean run() {
        rx1 rx1Var = this.b;
        if (rx1Var.h != null || rx1Var.i8()) {
            return true;
        }
        long a = rx1Var.a();
        return a == 777000 || a == 489000;
    }
}
