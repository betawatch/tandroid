// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ uu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                b6 b6Var = oVar.u0;
                float f = -((Integer) obj).intValue();
                oVar.t0 = f;
                b6Var.setTranslationY(((1.0f - oVar.d1) * an.M(51.0f)) + f);
                break;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.l0.f0.setText(str);
                    ad adVar = oVar.l0.f0;
                    adVar.setSelection(adVar.getText().length());
                    an.J3(oVar.l0.f0);
                    break;
                }
                break;
            case 2:
                String str2 = (String) obj;
                if (oVar.P != null && str2 != null) {
                    oVar.l0.k(false);
                    if (!g31.g(Uri.parse(str2), false, null)) {
                        if (!g31.n(oVar.P, str2, false)) {
                            m mVar = oVar.y0[0];
                            if (mVar != null && mVar.getWebView() != null) {
                                oVar.y0[0].getWebView().loadUrl(str2);
                                break;
                            } else {
                                g31.p(str2);
                                break;
                            }
                        }
                    } else {
                        qy qyVar = oVar.O;
                        if (qyVar != null) {
                            qyVar.a(true);
                        }
                        g31.m(oVar.P, str2, false, false, null);
                        break;
                    }
                }
                break;
            default:
                h31 h31Var = (h31) obj;
                if (oVar.P != null && h31Var != null) {
                    oVar.l0.k(false);
                    m mVar2 = oVar.y0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.y0[0].getWebView().d(h31Var.c, h31Var.d);
                        break;
                    } else {
                        g31.p(h31Var.c);
                        break;
                    }
                }
                break;
        }
    }
}
