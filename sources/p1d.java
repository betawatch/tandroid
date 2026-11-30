// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class p1d implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ p1d(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                wt wtVar = (wt) this.b;
                hl.Q3(wtVar.K, editable.length() > 0 && wtVar.U, true);
                String obj = editable.toString();
                o oVar = wtVar.C0;
                String lowerCase = obj.toLowerCase();
                lh7 lh7Var = oVar.X0;
                if (lh7Var != null) {
                    hl.r(lh7Var);
                    oVar.X0 = null;
                }
                byte b = 7;
                if (!TextUtils.isEmpty(lowerCase)) {
                    int i = oVar.Y0 + 1;
                    oVar.Y0 = i;
                    if (!oVar.v0[0].e()) {
                        lh7 lh7Var2 = new lh7((Object) oVar, (Object) lowerCase, i, (byte) 3);
                        oVar.X0 = lh7Var2;
                        hl.e3(lh7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.v0[0].getWebView() != null) {
                            nv0 webView = oVar.v0[0].getWebView();
                            webView.J = new xs(oVar, b);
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
                        mVarArr[0].b.k1();
                        oVar.U(0);
                    } else if (mVarArr[0].getWebView() != null) {
                        nv0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new xs(oVar, b);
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
                dj6 dj6Var = (dj6) this.b;
                qi6 qi6Var = dj6Var.u0;
                if (dj6Var.t0) {
                    dj6Var.removeCallbacks(qi6Var);
                    qi6Var.run();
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
