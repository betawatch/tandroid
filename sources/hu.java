// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ hu(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                c6 c6Var = lVar.u0;
                float f = -((Integer) obj).intValue();
                lVar.t0 = f;
                c6Var.setTranslationY(((1.0f - lVar.d1) * pm.M(51.0f)) + f);
                break;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    lVar.l0.f0.setText(str);
                    yc ycVar = lVar.l0.f0;
                    ycVar.setSelection(ycVar.getText().length());
                    pm.J3(lVar.l0.f0);
                    break;
                }
                break;
            case 2:
                String str2 = (String) obj;
                if (lVar.P != null && str2 != null) {
                    lVar.l0.k(false);
                    if (!j4h.g(Uri.parse(str2), false, null)) {
                        if (!j4h.n(lVar.P, str2, false)) {
                            k kVar = lVar.y0[0];
                            if (kVar != null && kVar.getWebView() != null) {
                                lVar.y0[0].getWebView().loadUrl(str2);
                                break;
                            } else {
                                j4h.p(str2);
                                break;
                            }
                        }
                    } else {
                        wx wxVar = lVar.O;
                        if (wxVar != null) {
                            wxVar.a(true);
                        }
                        j4h.m(lVar.P, str2, false, false, null);
                        break;
                    }
                }
                break;
            default:
                u11 u11Var = (u11) obj;
                if (lVar.P != null && u11Var != null) {
                    lVar.l0.k(false);
                    k kVar2 = lVar.y0[0];
                    if (kVar2 != null && kVar2.getWebView() != null) {
                        lVar.y0[0].getWebView().d(u11Var.c, u11Var.d);
                        break;
                    } else {
                        j4h.p(u11Var.c);
                        break;
                    }
                }
                break;
        }
    }
}
