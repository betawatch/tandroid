// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class f3d implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                g3d g3dVar = (g3d) obj;
                if (g3dVar.K && !TextUtils.equals(editable, g3dVar.L)) {
                    g3dVar.K = false;
                }
                g3dVar.r0();
                break;
            case 1:
                t3d t3dVar = (t3d) obj;
                if (t3dVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && t3dVar.b()) {
                    t3dVar.setError(false);
                }
                t3dVar.e();
                t3dVar.d();
                if (t3dVar.a.hasFocus()) {
                    t3dVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable = t3dVar.f;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                su suVar = (su) obj;
                am.S3(suVar.K, editable.length() > 0 && suVar.U, true);
                String obj2 = editable.toString();
                o oVar = suVar.C0;
                String lowerCase = obj2.toLowerCase();
                pk7 pk7Var = oVar.X0;
                if (pk7Var != null) {
                    am.r(pk7Var);
                    oVar.X0 = null;
                }
                byte b2 = 7;
                if (!TextUtils.isEmpty(lowerCase)) {
                    int i = oVar.Y0 + 1;
                    oVar.Y0 = i;
                    if (!oVar.v0[0].e()) {
                        pk7 pk7Var2 = new pk7((Object) oVar, (Object) lowerCase, i, (byte) 3);
                        oVar.X0 = pk7Var2;
                        am.g3(pk7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.v0[0].getWebView() != null) {
                            uw0 webView = oVar.v0[0].getWebView();
                            webView.J = new wt(oVar, b2);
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
                        webView2.J = new wt(oVar, b2);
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
