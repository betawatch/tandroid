// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x1d b;

    public /* synthetic */ l1d(x1d x1dVar, byte b) {
        this.a = b;
        this.b = x1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        x1d x1dVar = this.b;
        switch (b) {
            case 0:
                if (x1dVar.J && (editTextBoldCursor = x1dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && x1dVar.I.hasWindowFocus()) {
                    x1dVar.I.requestFocus();
                    if (pl.G3(x1dVar.I)) {
                        x1dVar.J = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = x1dVar.c0;
                if (f < 1.0f && x1dVar.b0 == null) {
                    axa axaVar = new axa(new zn4(f));
                    x1dVar.b0 = axaVar;
                    bxa bxaVar = new bxa(1.0f);
                    bxaVar.a(0.55f);
                    bxaVar.b(65.0f);
                    axaVar.m = bxaVar;
                    x1dVar.b0.f(0.001f);
                    x1dVar.b0.b(new g20(x1dVar, (byte) 20));
                    x1dVar.b0.a(new gx0(x1dVar, (byte) 15));
                    x1dVar.b0.h();
                    break;
                }
                break;
            case 2:
                x1dVar.e0.setLoading(false);
                break;
            case 3:
                x1dVar.e0.setLoading(false);
                break;
            case 4:
                x1dVar.v0();
                break;
            case 5:
                x1dVar.presentFragment(bw1.ga(x1dVar.f.id));
                break;
            default:
                zt2.u(null, 2131742793, c41.b0(x1dVar), R.raw.copy, 36);
                break;
        }
    }
}
