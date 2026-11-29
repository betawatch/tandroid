// default package

import android.view.KeyEvent;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e12 implements zt3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ KeyEvent.Callback e;

    public /* synthetic */ e12(o22 o22Var, float f, float f2, boolean z) {
        this.e = o22Var;
        this.c = f;
        this.d = f2;
        this.b = z;
    }

    @Override // zt3
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        float f3 = this.d;
        float f4 = this.c;
        boolean z = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                o22 o22Var = (o22) callback;
                LinearLayout linearLayout = o22Var.i3;
                LinearLayout linearLayout2 = o22Var.k3;
                float f5 = f / 500.0f;
                z12 z12Var = o22Var.Y1;
                g22 g22Var = o22Var.v2;
                Float valueOf = Float.valueOf(f5);
                z12Var.getClass();
                z12Var.a(g22Var, valueOf);
                o22Var.U2.setAlpha(hm.R1(f4, f3, f5));
                o22Var.I1(o22Var.v2, 0);
                o22Var.I1(o22Var.w2, 0);
                if (!(o22Var.w2 instanceof f72) || z) {
                    f5 = 1.0f - f5;
                }
                float i = Utilities.i(f5, 1.0f, 0.0f);
                linearLayout2.setAlpha(i);
                float f6 = 1.0f - i;
                linearLayout.setAlpha(f6);
                linearLayout.setTranslationX(i * (-hm.L(16.0f)));
                linearLayout2.setTranslationX(f6 * hm.L(16.0f));
                break;
            default:
                vaa vaaVar = (vaa) callback;
                if (z) {
                    if (f > f4 / 2.0f || !vaaVar.s) {
                    }
                } else if (f < f3 / 2.0f || !vaaVar.r) {
                }
                vaaVar.s = !z;
                vaaVar.r = z;
                break;
        }
    }

    public /* synthetic */ e12(vaa vaaVar, boolean z, float f, float f2) {
        this.e = vaaVar;
        this.b = z;
        this.c = f;
        this.d = f2;
    }
}
