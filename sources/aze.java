// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nze b;

    public /* synthetic */ aze(nze nzeVar, byte b) {
        this.a = b;
        this.b = nzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        nze nzeVar = this.b;
        switch (b) {
            case 0:
                if (nzeVar.M && (editTextBoldCursor = nzeVar.L) != null && editTextBoldCursor.isAttachedToWindow() && nzeVar.L.hasWindowFocus()) {
                    nzeVar.L.requestFocus();
                    if (an.J3(nzeVar.L)) {
                        nzeVar.M = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = nzeVar.f0;
                if (f < 1.0f && nzeVar.e0 == null) {
                    a8b a8bVar = new a8b(new lt4(f));
                    nzeVar.e0 = a8bVar;
                    b8b b8bVar = new b8b(1.0f);
                    b8bVar.a(0.55f);
                    b8bVar.b(65.0f);
                    a8bVar.m = b8bVar;
                    nzeVar.e0.f(0.001f);
                    nzeVar.e0.b(new y30(nzeVar, (byte) 20));
                    nzeVar.e0.a(new yy0(nzeVar, (byte) 15));
                    nzeVar.e0.h();
                    break;
                }
                break;
            case 2:
                nzeVar.h0.setLoading(false);
                break;
            case 3:
                nzeVar.h0.setLoading(false);
                break;
            case 4:
                nzeVar.D0();
                break;
            case 5:
                nzeVar.presentFragment(qx1.ra(nzeVar.f.id));
                break;
            default:
                rw2.v(null, 2131742645, w51.b0(nzeVar), R.raw.copy, 36);
                break;
        }
    }
}
