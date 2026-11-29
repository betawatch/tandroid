// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class j0d implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ j0d(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                wu wuVar = (wu) this.b;
                hm.P3(wuVar.K, editable.length() > 0 && wuVar.U, true);
                String obj = editable.toString();
                o oVar = wuVar.C0;
                String lowerCase = obj.toLowerCase();
                eh7 eh7Var = oVar.X0;
                if (eh7Var != null) {
                    hm.r(eh7Var);
                    oVar.X0 = null;
                }
                byte b = 7;
                if (!TextUtils.isEmpty(lowerCase)) {
                    int i = oVar.Y0 + 1;
                    oVar.Y0 = i;
                    if (!oVar.v0[0].e()) {
                        eh7 eh7Var2 = new eh7((Object) oVar, (Object) lowerCase, i, (byte) 3);
                        oVar.X0 = eh7Var2;
                        hm.d3(eh7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.v0[0].getWebView() != null) {
                            mw0 webView = oVar.v0[0].getWebView();
                            webView.J = new yt(oVar, b);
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
                        mVarArr[0].b.j1();
                        oVar.U(0);
                    } else if (mVarArr[0].getWebView() != null) {
                        mw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new yt(oVar, b);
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
                wh6 wh6Var = (wh6) this.b;
                uh6 uh6Var = wh6Var.y;
                if (wh6Var.x) {
                    wh6Var.removeCallbacks(uh6Var);
                    uh6Var.run();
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
