// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class p2g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3g b;

    public /* synthetic */ p2g(b3g b3gVar, byte b) {
        this.a = b;
        this.b = b3gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        b3g b3gVar = this.b;
        switch (b) {
            case 0:
                if (b3gVar.M && (editTextBoldCursor = b3gVar.L) != null && editTextBoldCursor.isAttachedToWindow() && b3gVar.L.hasWindowFocus()) {
                    b3gVar.L.requestFocus();
                    if (pm.J3(b3gVar.L)) {
                        b3gVar.M = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = b3gVar.f0;
                if (f < 1.0f && b3gVar.e0 == null) {
                    eoa eoaVar = new eoa(new jl4(f));
                    b3gVar.e0 = eoaVar;
                    foa foaVar = new foa(1.0f);
                    foaVar.a(0.55f);
                    foaVar.b(65.0f);
                    eoaVar.m = foaVar;
                    b3gVar.e0.f(0.001f);
                    b3gVar.e0.b(new d30(b3gVar, (byte) 20));
                    b3gVar.e0.a(new jx0(b3gVar, (byte) 15));
                    b3gVar.e0.h();
                    break;
                }
                break;
            case 2:
                b3gVar.h0.setLoading(false);
                break;
            case 3:
                b3gVar.h0.setLoading(false);
                break;
            case 4:
                b3gVar.D0();
                break;
            case 5:
                b3gVar.presentFragment(ku1.ra(b3gVar.f.id));
                break;
            default:
                sr2.u(null, 2131742546, d41.b0(b3gVar), R.raw.copy, 36);
                break;
        }
    }
}
