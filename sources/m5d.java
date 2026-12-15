// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class m5d implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m5d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                n5d n5dVar = (n5d) obj;
                if (n5dVar.K && !TextUtils.equals(editable, n5dVar.L)) {
                    n5dVar.K = false;
                }
                n5dVar.r0();
                break;
            case 1:
                a6d a6dVar = (a6d) obj;
                if (a6dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && a6dVar.b()) {
                    a6dVar.setError(false);
                }
                a6dVar.e();
                a6dVar.d();
                if (a6dVar.a.hasFocus()) {
                    a6dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable = a6dVar.f;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                tu tuVar = (tu) obj;
                bm.S3(tuVar.K, editable.length() > 0 && tuVar.U, true);
                String obj2 = editable.toString();
                o oVar = tuVar.C0;
                String lowerCase = obj2.toLowerCase();
                sl7 sl7Var = oVar.X0;
                if (sl7Var != null) {
                    bm.r(sl7Var);
                    oVar.X0 = null;
                }
                byte b2 = 7;
                if (!TextUtils.isEmpty(lowerCase)) {
                    int i = oVar.Y0 + 1;
                    oVar.Y0 = i;
                    if (!oVar.v0[0].e()) {
                        sl7 sl7Var2 = new sl7((Object) oVar, (Object) lowerCase, i, (byte) 3);
                        oVar.X0 = sl7Var2;
                        bm.g3(sl7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.v0[0].getWebView() != null) {
                            uw0 webView = oVar.v0[0].getWebView();
                            webView.J = new xt(oVar, b2);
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
                        uw0 webView2 = oVar.v0[0].getWebView();
                        webView2.J = new xt(oVar, b2);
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
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
