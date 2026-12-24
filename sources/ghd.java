// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ghd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thd b;

    public /* synthetic */ ghd(thd thdVar, byte b) {
        this.a = b;
        this.b = thdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        thd thdVar = this.b;
        switch (b) {
            case 0:
                if (thdVar.M && (editTextBoldCursor = thdVar.L) != null && editTextBoldCursor.isAttachedToWindow() && thdVar.L.hasWindowFocus()) {
                    thdVar.L.requestFocus();
                    if (cn.I3(thdVar.L)) {
                        thdVar.M = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = thdVar.f0;
                if (f < 1.0f && thdVar.e0 == null) {
                    g9b g9bVar = new g9b(new tt4(f));
                    thdVar.e0 = g9bVar;
                    h9b h9bVar = new h9b(1.0f);
                    h9bVar.a(0.55f);
                    h9bVar.b(65.0f);
                    g9bVar.m = h9bVar;
                    thdVar.e0.f(0.001f);
                    thdVar.e0.b(new a40(thdVar, (byte) 20));
                    thdVar.e0.a(new dz0(thdVar, (byte) 15));
                    thdVar.e0.h();
                    break;
                }
                break;
            case 2:
                thdVar.h0.setLoading(false);
                break;
            case 3:
                thdVar.h0.setLoading(false);
                break;
            case 4:
                thdVar.D0();
                break;
            case 5:
                thdVar.presentFragment(yx1.na(thdVar.f.id));
                break;
            default:
                ax2.v(null, 2131742642, d61.b0(thdVar), R.raw.copy, 36);
                break;
        }
    }
}
