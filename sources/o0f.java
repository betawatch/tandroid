// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o0f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1f b;

    public /* synthetic */ o0f(c1f c1fVar, byte b) {
        this.a = b;
        this.b = c1fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        c1f c1fVar = this.b;
        switch (b) {
            case 0:
                if (c1fVar.M && (editTextBoldCursor = c1fVar.L) != null && editTextBoldCursor.isAttachedToWindow() && c1fVar.L.hasWindowFocus()) {
                    c1fVar.L.requestFocus();
                    if (an.J3(c1fVar.L)) {
                        c1fVar.M = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = c1fVar.f0;
                if (f < 1.0f && c1fVar.e0 == null) {
                    z8b z8bVar = new z8b(new mt4(f));
                    c1fVar.e0 = z8bVar;
                    a9b a9bVar = new a9b(1.0f);
                    a9bVar.a(0.55f);
                    a9bVar.b(65.0f);
                    z8bVar.m = a9bVar;
                    c1fVar.e0.f(0.001f);
                    c1fVar.e0.b(new y30(c1fVar, (byte) 20));
                    c1fVar.e0.a(new yy0(c1fVar, (byte) 15));
                    c1fVar.e0.h();
                    break;
                }
                break;
            case 2:
                c1fVar.h0.setLoading(false);
                break;
            case 3:
                c1fVar.h0.setLoading(false);
                break;
            case 4:
                c1fVar.D0();
                break;
            case 5:
                c1fVar.presentFragment(rx1.ra(c1fVar.f.id));
                break;
            default:
                sw2.v(null, 2131742645, x51.b0(c1fVar), R.raw.copy, 36);
                break;
        }
    }
}
