// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class s2g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3g b;

    public /* synthetic */ s2g(e3g e3gVar, byte b) {
        this.a = b;
        this.b = e3gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        e3g e3gVar = this.b;
        switch (b) {
            case 0:
                if (e3gVar.M && (editTextBoldCursor = e3gVar.L) != null && editTextBoldCursor.isAttachedToWindow() && e3gVar.L.hasWindowFocus()) {
                    e3gVar.L.requestFocus();
                    if (pm.J3(e3gVar.L)) {
                        e3gVar.M = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = e3gVar.f0;
                if (f < 1.0f && e3gVar.e0 == null) {
                    ata ataVar = new ata(new dn4(f));
                    e3gVar.e0 = ataVar;
                    bta btaVar = new bta(1.0f);
                    btaVar.a(0.55f);
                    btaVar.b(65.0f);
                    ataVar.m = btaVar;
                    e3gVar.e0.f(0.001f);
                    e3gVar.e0.b(new e30(e3gVar, (byte) 20));
                    e3gVar.e0.a(new nx0(e3gVar, (byte) 15));
                    e3gVar.e0.h();
                    break;
                }
                break;
            case 2:
                e3gVar.h0.setLoading(false);
                break;
            case 3:
                e3gVar.h0.setLoading(false);
                break;
            case 4:
                e3gVar.C0();
                break;
            case 5:
                e3gVar.presentFragment(wu1.ra(e3gVar.f.id));
                break;
            default:
                os2.v(null, 2131742608, j41.b0(e3gVar), R.raw.copy, 36);
                break;
        }
    }
}
