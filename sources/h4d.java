// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4d b;

    public /* synthetic */ h4d(t4d t4dVar, byte b) {
        this.a = b;
        this.b = t4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        t4d t4dVar = this.b;
        switch (b) {
            case 0:
                if (t4dVar.J && (editTextBoldCursor = t4dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && t4dVar.I.hasWindowFocus()) {
                    t4dVar.I.requestFocus();
                    if (bm.H3(t4dVar.I)) {
                        t4dVar.J = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = t4dVar.c0;
                if (f < 1.0f && t4dVar.b0 == null) {
                    mza mzaVar = new mza(new uo4(f));
                    t4dVar.b0 = mzaVar;
                    nza nzaVar = new nza(1.0f);
                    nzaVar.a(0.55f);
                    nzaVar.b(65.0f);
                    mzaVar.m = nzaVar;
                    t4dVar.b0.f(0.001f);
                    t4dVar.b0.b(new p20(t4dVar, (byte) 20));
                    t4dVar.b0.a(new qx0(t4dVar, (byte) 15));
                    t4dVar.b0.h();
                    break;
                }
                break;
            case 2:
                t4dVar.e0.setLoading(false);
                break;
            case 3:
                t4dVar.e0.setLoading(false);
                break;
            case 4:
                t4dVar.w0();
                break;
            case 5:
                t4dVar.presentFragment(gw1.da(t4dVar.f.id));
                break;
            default:
                zu2.u(null, 2131742754, m41.b0(t4dVar), R.raw.copy, 36);
                break;
        }
    }
}
