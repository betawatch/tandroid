// default package

import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ nt(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                b6 b6Var = oVar.r0;
                float f = -((Integer) obj).intValue();
                oVar.q0 = f;
                b6Var.setTranslationY(((1.0f - oVar.a1) * ul.M(51.0f)) + f);
                break;
            case 1:
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    oVar.i0.c0.setText(str);
                    bu0 bu0Var = oVar.i0.c0;
                    bu0Var.setSelection(bu0Var.getText().length());
                    ul.G3(oVar.i0.c0);
                    break;
                }
                break;
            case 2:
                String str2 = (String) obj;
                if (oVar.M != null && str2 != null) {
                    oVar.i0.k(false);
                    if (!q11.g(Uri.parse(str2), false, null)) {
                        if (!q11.n(oVar.M, str2, false)) {
                            m mVar = oVar.v0[0];
                            if (mVar != null && mVar.getWebView() != null) {
                                oVar.v0[0].getWebView().loadUrl(str2);
                                break;
                            } else {
                                q11.p(str2);
                                break;
                            }
                        }
                    } else {
                        kx kxVar = oVar.L;
                        if (kxVar != null) {
                            kxVar.a(true);
                        }
                        q11.m(oVar.M, str2, false, false, null);
                        break;
                    }
                }
                break;
            default:
                r11 r11Var = (r11) obj;
                if (oVar.M != null && r11Var != null) {
                    oVar.i0.k(false);
                    m mVar2 = oVar.v0[0];
                    if (mVar2 != null && mVar2.getWebView() != null) {
                        oVar.v0[0].getWebView().d(r11Var.c, r11Var.d);
                        break;
                    } else {
                        q11.p(r11Var.c);
                        break;
                    }
                }
                break;
        }
    }
}
