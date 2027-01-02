// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ hu(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // xjf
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
                    if (!i4h.g(Uri.parse(str2), false, null)) {
                        if (!i4h.n(lVar.P, str2, false)) {
                            k kVar = lVar.y0[0];
                            if (kVar != null && kVar.getWebView() != null) {
                                lVar.y0[0].getWebView().loadUrl(str2);
                                break;
                            } else {
                                i4h.p(str2);
                                break;
                            }
                        }
                    } else {
                        wx wxVar = lVar.O;
                        if (wxVar != null) {
                            wxVar.a(true);
                        }
                        i4h.m(lVar.P, str2, false, false, null);
                        break;
                    }
                }
                break;
            default:
                p11 p11Var = (p11) obj;
                if (lVar.P != null && p11Var != null) {
                    lVar.l0.k(false);
                    k kVar2 = lVar.y0[0];
                    if (kVar2 != null && kVar2.getWebView() != null) {
                        lVar.y0[0].getWebView().d(p11Var.c, p11Var.d);
                        break;
                    } else {
                        i4h.p(p11Var.c);
                        break;
                    }
                }
                break;
        }
    }
}
