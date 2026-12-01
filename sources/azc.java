// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class azc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nzc b;

    public /* synthetic */ azc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                if (nzcVar.J && (editTextBoldCursor = nzcVar.I) != null && editTextBoldCursor.isAttachedToWindow() && nzcVar.I.hasWindowFocus()) {
                    nzcVar.I.requestFocus();
                    if (gl.F3(nzcVar.I)) {
                        nzcVar.J = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = nzcVar.c0;
                if (f < 1.0f && nzcVar.b0 == null) {
                    tua tuaVar = new tua(new wm4(f));
                    nzcVar.b0 = tuaVar;
                    uua uuaVar = new uua(1.0f);
                    uuaVar.a(0.55f);
                    uuaVar.b(65.0f);
                    tuaVar.m = uuaVar;
                    nzcVar.b0.f(0.001f);
                    nzcVar.b0.b(new s10(nzcVar, (byte) 20));
                    nzcVar.b0.a(new tw0(nzcVar, (byte) 15));
                    nzcVar.b0.h();
                    break;
                }
                break;
            case 2:
                nzcVar.e0.setLoading(false);
                break;
            case 3:
                nzcVar.e0.setLoading(false);
                break;
            case 4:
                nzcVar.u0();
                break;
            case 5:
                nzcVar.presentFragment(ov1.fa(nzcVar.f.id));
                break;
            default:
                et2.u(null, 2131742844, p31.b0(nzcVar), R.raw.copy, 36);
                break;
        }
    }
}
