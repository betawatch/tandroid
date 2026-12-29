// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ gu(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                a6 a6Var = lVar.u0;
                float f = -((Integer) obj).intValue();
                lVar.t0 = f;
                a6Var.setTranslationY(((1.0f - lVar.d1) * nm.M(51.0f)) + f);
                break;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    lVar.l0.f0.setText(str);
                    wc wcVar = lVar.l0.f0;
                    wcVar.setSelection(wcVar.getText().length());
                    nm.J3(lVar.l0.f0);
                    break;
                }
                break;
            case 2:
                String str2 = (String) obj;
                if (lVar.P != null && str2 != null) {
                    lVar.l0.k(false);
                    if (!f21.g(Uri.parse(str2), false, null)) {
                        if (!f21.n(lVar.P, str2, false)) {
                            k kVar = lVar.y0[0];
                            if (kVar != null && kVar.getWebView() != null) {
                                lVar.y0[0].getWebView().loadUrl(str2);
                                break;
                            } else {
                                f21.p(str2);
                                break;
                            }
                        }
                    } else {
                        ay ayVar = lVar.O;
                        if (ayVar != null) {
                            ayVar.a(true);
                        }
                        f21.m(lVar.P, str2, false, false, null);
                        break;
                    }
                }
                break;
            default:
                g21 g21Var = (g21) obj;
                if (lVar.P != null && g21Var != null) {
                    lVar.l0.k(false);
                    k kVar2 = lVar.y0[0];
                    if (kVar2 != null && kVar2.getWebView() != null) {
                        lVar.y0[0].getWebView().d(g21Var.c, g21Var.d);
                        break;
                    } else {
                        f21.p(g21Var.c);
                        break;
                    }
                }
                break;
        }
    }
}
