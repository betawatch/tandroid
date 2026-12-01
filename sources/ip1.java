// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip1 implements qi8, vv7, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ ip1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override // qi8
    public final void a(float[] fArr) {
        ov1 ov1Var = this.b;
        fArr[1] = ov1Var.A0.getBottom() - ov1Var.ab;
        fArr[0] = (ov1Var.A0.getTop() + ov1Var.R9) - gl.M(4.0f);
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        ov1 ov1Var = this.b;
        f8d Q6 = ov1Var.Q6(f8dVar);
        kt5 I0 = gl.I0(Q6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (ov1Var.Gb != i || ov1Var.Hb != i2) {
            ov1Var.Gb = i;
            ov1Var.Hb = i2;
            ov1Var.m1.requestLayout();
        }
        ov1Var.w.j(Q6);
        yc ycVar = ov1Var.Z3;
        if (ycVar != null) {
            ycVar.setPadding(i, 0, i2, 0);
        }
        ov1Var.z5();
        ov1Var.D5();
        ov1Var.O7();
        boolean p = Q6.a.p(8);
        if (ov1Var.Fb != p) {
            ov1Var.Fb = p;
            ov1Var.m1.R();
        }
        vr1 vr1Var = ov1Var.F1;
        if (vr1Var != null) {
            pmc.b(vr1Var, Q6);
        }
        return f8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ov1 ov1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ov1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 3:
                fs1 fs1Var = ov1Var.E0;
                if (fs1Var != null) {
                    fs1Var.callOnClick();
                    break;
                }
                break;
            case 4:
                ov1Var.finishFragment();
                break;
            default:
                ov1Var.presentFragment(new ucc(6, null));
                break;
        }
    }
}
