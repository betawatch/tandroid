// default package

import android.view.KeyEvent;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i02 implements at3 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ KeyEvent.Callback e;

    public /* synthetic */ i02(s12 s12Var, float f, float f2, boolean z) {
        this.e = s12Var;
        this.c = f;
        this.d = f2;
        this.b = z;
    }

    @Override // at3
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        float f3 = this.d;
        float f4 = this.c;
        boolean z = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                s12 s12Var = (s12) callback;
                LinearLayout linearLayout = s12Var.i3;
                LinearLayout linearLayout2 = s12Var.k3;
                float f5 = f / 500.0f;
                d12 d12Var = s12Var.Y1;
                k12 k12Var = s12Var.v2;
                Float valueOf = Float.valueOf(f5);
                d12Var.getClass();
                d12Var.a(k12Var, valueOf);
                s12Var.U2.setAlpha(gl.S1(f4, f3, f5));
                s12Var.I1(s12Var.v2, 0);
                s12Var.I1(s12Var.w2, 0);
                if (!(s12Var.w2 instanceof i62) || z) {
                    f5 = 1.0f - f5;
                }
                float i = Utilities.i(f5, 1.0f, 0.0f);
                linearLayout2.setAlpha(i);
                float f6 = 1.0f - i;
                linearLayout.setAlpha(f6);
                linearLayout.setTranslationX(i * (-gl.M(16.0f)));
                linearLayout2.setTranslationX(f6 * gl.M(16.0f));
                break;
            default:
                paa paaVar = (paa) callback;
                if (z) {
                    if (f > f4 / 2.0f || !paaVar.s) {
                    }
                } else if (f < f3 / 2.0f || !paaVar.r) {
                }
                paaVar.s = !z;
                paaVar.r = z;
                break;
        }
    }

    public /* synthetic */ i02(paa paaVar, boolean z, float f, float f2) {
        this.e = paaVar;
        this.b = z;
        this.c = f;
        this.d = f2;
    }
}
