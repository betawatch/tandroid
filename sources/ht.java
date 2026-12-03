// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ ht(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                b6 b6Var = oVar.r0;
                float f = -((Integer) obj).intValue();
                oVar.q0 = f;
                b6Var.setTranslationY(((1.0f - oVar.a1) * pl.M(51.0f)) + f);
                break;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.i0.c0.setText(str);
                    wt0 wt0Var = oVar.i0.c0;
                    wt0Var.setSelection(wt0Var.getText().length());
                    pl.G3(oVar.i0.c0);
                    break;
                }
                break;
            case 2:
                String str2 = (String) obj;
                if (oVar.M != null && str2 != null) {
                    oVar.i0.k(false);
                    if (!l11.g(Uri.parse(str2), false, null)) {
                        if (!l11.n(oVar.M, str2, false)) {
                            m mVar = oVar.v0[0];
                            if (mVar != null && mVar.getWebView() != null) {
                                oVar.v0[0].getWebView().loadUrl(str2);
                                break;
                            } else {
                                l11.p(str2);
                                break;
                            }
                        }
                    } else {
                        fx fxVar = oVar.L;
                        if (fxVar != null) {
                            fxVar.a(true);
                        }
                        l11.m(oVar.M, str2, false, false, null);
                        break;
                    }
                }
                break;
            default:
                m11 m11Var = (m11) obj;
                if (oVar.M != null && m11Var != null) {
                    oVar.i0.k(false);
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.v0[0].getWebView().d(m11Var.c, m11Var.d);
                        break;
                    } else {
                        l11.p(m11Var.c);
                        break;
                    }
                }
                break;
        }
    }
}
