// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class h5d implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ h5d(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                ju juVar = (ju) this.b;
                pl.R3(juVar.K, editable.length() > 0 && juVar.U, true);
                String obj = editable.toString();
                o oVar = juVar.C0;
                String lowerCase = obj.toLowerCase();
                qj7 qj7Var = oVar.X0;
                if (qj7Var != null) {
                    pl.r(qj7Var);
                    oVar.X0 = null;
                }
                byte b = 7;
                if (!TextUtils.isEmpty(lowerCase)) {
                    int i = oVar.Y0 + 1;
                    oVar.Y0 = i;
                    if (!oVar.v0[0].e()) {
                        qj7 qj7Var2 = new qj7((Object) oVar, (Object) lowerCase, i, (byte) 3);
                        oVar.X0 = qj7Var2;
                        pl.f3(qj7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.v0[0].getWebView() != null) {
                            lw0 webView = oVar.v0[0].getWebView();
                            webView.J = new lt(oVar, b);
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
                        mVarArr[0].b.l1();
                        oVar.U(0);
                    } else if (mVarArr[0].getWebView() != null) {
                        lw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new lt(oVar, b);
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
                gl6 gl6Var = (gl6) this.b;
                tk6 tk6Var = gl6Var.u0;
                if (gl6Var.t0) {
                    gl6Var.removeCallbacks(tk6Var);
                    tk6Var.run();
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
