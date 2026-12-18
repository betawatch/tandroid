// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ted implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ffd b;

    public /* synthetic */ ted(ffd ffdVar, byte b) {
        this.a = b;
        this.b = ffdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        ffd ffdVar = this.b;
        switch (b) {
            case 0:
                if (ffdVar.M && (editTextBoldCursor = ffdVar.L) != null && editTextBoldCursor.isAttachedToWindow() && ffdVar.L.hasWindowFocus()) {
                    ffdVar.L.requestFocus();
                    if (cm.H3(ffdVar.L)) {
                        ffdVar.M = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = ffdVar.f0;
                if (f < 1.0f && ffdVar.e0 == null) {
                    j7b j7bVar = new j7b(new ns4(f));
                    ffdVar.e0 = j7bVar;
                    k7b k7bVar = new k7b(1.0f);
                    k7bVar.a(0.55f);
                    k7bVar.b(65.0f);
                    j7bVar.m = k7bVar;
                    ffdVar.e0.f(0.001f);
                    ffdVar.e0.b(new z20(ffdVar, (byte) 20));
                    ffdVar.e0.a(new ey0(ffdVar, (byte) 15));
                    ffdVar.e0.h();
                    break;
                }
                break;
            case 2:
                ffdVar.h0.setLoading(false);
                break;
            case 3:
                ffdVar.h0.setLoading(false);
                break;
            case 4:
                ffdVar.D0();
                break;
            case 5:
                ffdVar.presentFragment(zw1.ka(ffdVar.f.id));
                break;
            default:
                xv2.v(null, 2131742718, d51.b0(ffdVar), R.raw.copy, 36);
                break;
        }
    }
}
