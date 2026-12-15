// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4d b;

    public /* synthetic */ l4d(x4d x4dVar, byte b) {
        this.a = b;
        this.b = x4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        x4d x4dVar = this.b;
        switch (b) {
            case 0:
                if (x4dVar.J && (editTextBoldCursor = x4dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && x4dVar.I.hasWindowFocus()) {
                    x4dVar.I.requestFocus();
                    if (bm.H3(x4dVar.I)) {
                        x4dVar.J = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = x4dVar.c0;
                if (f < 1.0f && x4dVar.b0 == null) {
                    pza pzaVar = new pza(new vo4(f));
                    x4dVar.b0 = pzaVar;
                    qza qzaVar = new qza(1.0f);
                    qzaVar.a(0.55f);
                    qzaVar.b(65.0f);
                    pzaVar.m = qzaVar;
                    x4dVar.b0.f(0.001f);
                    x4dVar.b0.b(new p20(x4dVar, (byte) 20));
                    x4dVar.b0.a(new qx0(x4dVar, (byte) 15));
                    x4dVar.b0.h();
                    break;
                }
                break;
            case 2:
                x4dVar.e0.setLoading(false);
                break;
            case 3:
                x4dVar.e0.setLoading(false);
                break;
            case 4:
                x4dVar.w0();
                break;
            case 5:
                x4dVar.presentFragment(gw1.da(x4dVar.f.id));
                break;
            default:
                zu2.u(null, 2131742754, m41.b0(x4dVar), R.raw.copy, 36);
                break;
        }
    }
}
