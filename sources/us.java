// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class us implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ us(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                b6 b6Var = oVar.r0;
                float f = -((Integer) obj).intValue();
                oVar.q0 = f;
                b6Var.setTranslationY(((1.0f - oVar.a1) * hl.M(51.0f)) + f);
                break;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.i0.c0.setText(str);
                    xs0 xs0Var = oVar.i0.c0;
                    xs0Var.setSelection(xs0Var.getText().length());
                    hl.F3(oVar.i0.c0);
                    break;
                }
                break;
            case 2:
                String str2 = (String) obj;
                if (oVar.M != null && str2 != null) {
                    oVar.i0.k(false);
                    if (!n01.g(Uri.parse(str2), false, null)) {
                        if (!n01.n(oVar.M, str2, false)) {
                            m mVar = oVar.v0[0];
                            if (mVar != null && mVar.getWebView() != null) {
                                oVar.v0[0].getWebView().loadUrl(str2);
                                break;
                            } else {
                                n01.p(str2);
                                break;
                            }
                        }
                    } else {
                        sw swVar = oVar.L;
                        if (swVar != null) {
                            swVar.a(true);
                        }
                        n01.m(oVar.M, str2, false, false, null);
                        break;
                    }
                }
                break;
            default:
                o01 o01Var = (o01) obj;
                if (oVar.M != null && o01Var != null) {
                    oVar.i0.k(false);
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.v0[0].getWebView().d(o01Var.c, o01Var.d);
                        break;
                    } else {
                        n01.p(o01Var.c);
                        break;
                    }
                }
                break;
        }
    }
}
