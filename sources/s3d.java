// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class s3d implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ s3d(ViewGroup viewGroup, byte b) {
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
                fj7 fj7Var = oVar.X0;
                if (fj7Var != null) {
                    pl.r(fj7Var);
                    oVar.X0 = null;
                }
                byte b = 7;
                if (!TextUtils.isEmpty(lowerCase)) {
                    int i = oVar.Y0 + 1;
                    oVar.Y0 = i;
                    if (!oVar.v0[0].e()) {
                        fj7 fj7Var2 = new fj7((Object) oVar, (Object) lowerCase, i, (byte) 3);
                        oVar.X0 = fj7Var2;
                        pl.f3(fj7Var2, 400L);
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
                        mVarArr[0].b.m1();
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
                wk6 wk6Var = (wk6) this.b;
                jk6 jk6Var = wk6Var.u0;
                if (wk6Var.t0) {
                    wk6Var.removeCallbacks(jk6Var);
                    jk6Var.run();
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
