// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class czc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pzc b;

    public /* synthetic */ czc(pzc pzcVar, byte b) {
        this.a = b;
        this.b = pzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        pzc pzcVar = this.b;
        switch (b) {
            case 0:
                if (pzcVar.J && (editTextBoldCursor = pzcVar.I) != null && editTextBoldCursor.isAttachedToWindow() && pzcVar.I.hasWindowFocus()) {
                    pzcVar.I.requestFocus();
                    if (gl.F3(pzcVar.I)) {
                        pzcVar.J = false;
                        break;
                    }
                }
                break;
            case 1:
                float f = pzcVar.c0;
                if (f < 1.0f && pzcVar.b0 == null) {
                    uua uuaVar = new uua(new vm4(f));
                    pzcVar.b0 = uuaVar;
                    vua vuaVar = new vua(1.0f);
                    vuaVar.a(0.55f);
                    vuaVar.b(65.0f);
                    uuaVar.m = vuaVar;
                    pzcVar.b0.f(0.001f);
                    pzcVar.b0.b(new s10(pzcVar, (byte) 20));
                    pzcVar.b0.a(new tw0(pzcVar, (byte) 15));
                    pzcVar.b0.h();
                    break;
                }
                break;
            case 2:
                pzcVar.e0.setLoading(false);
                break;
            case 3:
                pzcVar.e0.setLoading(false);
                break;
            case 4:
                pzcVar.v0();
                break;
            case 5:
                pzcVar.presentFragment(ov1.ga(pzcVar.f.id));
                break;
            default:
                et2.u(null, 2131742842, p31.b0(pzcVar), R.raw.copy, 36);
                break;
        }
    }
}
