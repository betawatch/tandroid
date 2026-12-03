// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class r3d implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ r3d(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                iu iuVar = (iu) this.b;
                ol.Q3(iuVar.K, editable.length() > 0 && iuVar.U, true);
                String obj = editable.toString();
                o oVar = iuVar.C0;
                String lowerCase = obj.toLowerCase();
                ej7 ej7Var = oVar.X0;
                if (ej7Var != null) {
                    ol.r(ej7Var);
                    oVar.X0 = null;
                }
                byte b = 7;
                if (!TextUtils.isEmpty(lowerCase)) {
                    int i = oVar.Y0 + 1;
                    oVar.Y0 = i;
                    if (!oVar.v0[0].e()) {
                        ej7 ej7Var2 = new ej7((Object) oVar, (Object) lowerCase, i, (byte) 3);
                        oVar.X0 = ej7Var2;
                        ol.e3(ej7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.v0[0].getWebView() != null) {
                            kw0 webView = oVar.v0[0].getWebView();
                            webView.J = new kt(oVar, b);
                            webView.findAllAsync(lowerCase);
                            oVar.f0();
                            break;
                        }
                    }
                } else {
                    oVar.F.clear();
                    oVar.G = lowerCase;
                    oVar.v0[0].c.E.clear();
                    oVar.b0(false);
                    boolean e = oVar.v0[0].e();
                    m[] mVarArr = oVar.v0;
                    if (!e) {
                        mVarArr[0].b.m1();
                        oVar.U(0);
                    } else if (mVarArr[0].getWebView() != null) {
                        kw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new kt(oVar, b);
                        webView2.findAllAsync("");
                        oVar.f0();
                    }
                    oVar.Y0 = -1;
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                break;
            default:
                uk6 uk6Var = (uk6) this.b;
                hk6 hk6Var = uk6Var.u0;
                if (uk6Var.t0) {
                    uk6Var.removeCallbacks(hk6Var);
                    hk6Var.run();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(Editable editable) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
