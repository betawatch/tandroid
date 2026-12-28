// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class brf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nrf b;

    public /* synthetic */ brf(nrf nrfVar, byte b) {
        this.a = b;
        this.b = nrfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        nrf nrfVar = this.b;
        switch (b) {
            case 0:
                if (nrfVar.M && (editTextBoldCursor = nrfVar.L) != null && editTextBoldCursor.isAttachedToWindow() && nrfVar.L.hasWindowFocus()) {
                    nrfVar.L.requestFocus();
                    if (nm.J3(nrfVar.L)) {
                        nrfVar.M = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = nrfVar.f0;
                if (f < 1.0f && nrfVar.e0 == null) {
                    xxa xxaVar = new xxa(new op4(f));
                    nrfVar.e0 = xxaVar;
                    yxa yxaVar = new yxa(1.0f);
                    yxaVar.a(0.55f);
                    yxaVar.b(65.0f);
                    xxaVar.m = yxaVar;
                    nrfVar.e0.f(0.001f);
                    nrfVar.e0.b(new j30(nrfVar, (byte) 20));
                    nrfVar.e0.a(new yx0(nrfVar, (byte) 15));
                    nrfVar.e0.h();
                    break;
                }
                break;
            case 2:
                nrfVar.h0.setLoading(false);
                break;
            case 3:
                nrfVar.h0.setLoading(false);
                break;
            case 4:
                nrfVar.D0();
                break;
            case 5:
                nrfVar.presentFragment(yv1.ra(nrfVar.f.id));
                break;
            default:
                du2.v(null, 2131742645, u41.b0(nrfVar), R.raw.copy, 36);
                break;
        }
    }
}
