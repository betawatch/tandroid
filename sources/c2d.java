// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class c2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p2d b;

    public /* synthetic */ c2d(p2d p2dVar, byte b) {
        this.a = b;
        this.b = p2dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        p2d p2dVar = this.b;
        switch (b) {
            case 0:
                if (p2dVar.J && (editTextBoldCursor = p2dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && p2dVar.I.hasWindowFocus()) {
                    p2dVar.I.requestFocus();
                    if (am.H3(p2dVar.I)) {
                        p2dVar.J = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = p2dVar.c0;
                if (f < 1.0f && p2dVar.b0 == null) {
                    zxa zxaVar = new zxa(new eo4(f));
                    p2dVar.b0 = zxaVar;
                    aya ayaVar = new aya(1.0f);
                    ayaVar.a(0.55f);
                    ayaVar.b(65.0f);
                    zxaVar.m = ayaVar;
                    p2dVar.b0.f(0.001f);
                    p2dVar.b0.b(new p20(p2dVar, (byte) 20));
                    p2dVar.b0.a(new qx0(p2dVar, (byte) 15));
                    p2dVar.b0.h();
                    break;
                }
                break;
            case 2:
                p2dVar.e0.setLoading(false);
                break;
            case 3:
                p2dVar.e0.setLoading(false);
                break;
            case 4:
                p2dVar.w0();
                break;
            case 5:
                p2dVar.presentFragment(hw1.ha(p2dVar.f.id));
                break;
            default:
                ku2.u(null, 2131742771, m41.b0(p2dVar), R.raw.copy, 36);
                break;
        }
    }
}
