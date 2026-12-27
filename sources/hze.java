// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hze implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hze(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        String str = null;
        final byte b2 = 1;
        Object obj = this.b;
        final byte b3 = 0;
        switch (b) {
            case 0:
                ((nze) obj).K0();
                break;
            case 1:
                final vze vzeVar = (vze) obj;
                ArrayList arrayList = vzeVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = vzeVar.O;
                if (runnable != null) {
                    an.r(runnable);
                    vzeVar.O = null;
                }
                if (vzeVar.I != 0) {
                    vzeVar.getConnectionsManager().cancelRequest(vzeVar.I, true);
                    vzeVar.I = 0;
                }
                String str2 = WalletEngine2.isValidRecipientAddress(trim) ? trim : null;
                vzeVar.y = str2;
                if (str2 == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str = lowerCase;
                    }
                }
                vzeVar.H = str;
                final int i = vzeVar.N + 1;
                vzeVar.N = i;
                vzeVar.P = !TextUtils.isEmpty(trim) && vzeVar.y == null;
                vzeVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                y71 y71Var = vzeVar.d0;
                if (y71Var != null) {
                    y71Var.setEnabled(vzeVar.y != null);
                }
                if (!TextUtils.isEmpty(trim) && vzeVar.y == null && vzeVar.H == null) {
                    vzeVar.r0(trim);
                    Runnable runnable2 = new Runnable() { // from class: uze
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            vze vzeVar2 = vzeVar;
                            switch (b4) {
                                case 0:
                                    vzeVar2.o0(i, trim);
                                    break;
                                default:
                                    vzeVar2.O = null;
                                    pca pcaVar = vzeVar2.x;
                                    int i2 = i;
                                    pcaVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new vfe(vzeVar2, i2, (byte) 7));
                                    break;
                            }
                        }
                    };
                    vzeVar.O = runnable2;
                    an.i3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    vzeVar.a.j3.O(true);
                    final String str3 = vzeVar.H;
                    if (str3 != null) {
                        Runnable runnable3 = new Runnable() { // from class: uze
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                vze vzeVar2 = vzeVar;
                                switch (b4) {
                                    case 0:
                                        vzeVar2.o0(i, str3);
                                        break;
                                    default:
                                        vzeVar2.O = null;
                                        pca pcaVar = vzeVar2.x;
                                        int i2 = i;
                                        pcaVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new vfe(vzeVar2, i2, (byte) 7));
                                        break;
                                }
                            }
                        };
                        vzeVar.O = runnable3;
                        an.i3(runnable3, 300L);
                    }
                }
                vzeVar.x0(true);
                break;
            case 2:
                c0f c0fVar = (c0f) obj;
                if (c0fVar.N && !TextUtils.equals(editable, c0fVar.O)) {
                    c0fVar.N = false;
                }
                c0fVar.z0();
                break;
            case 3:
                p0f p0fVar = (p0f) obj;
                if (p0fVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && p0fVar.b()) {
                    p0fVar.setError(false);
                }
                p0fVar.e();
                p0fVar.d();
                if (p0fVar.a.hasFocus()) {
                    p0fVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = p0fVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    break;
                }
                break;
            default:
                tv tvVar = (tv) obj;
                an.U3(tvVar.N, editable.length() > 0 && tvVar.a0, true);
                String obj2 = editable.toString();
                o oVar = tvVar.F0;
                String lowerCase2 = obj2.toLowerCase();
                bs7 bs7Var = oVar.a1;
                if (bs7Var != null) {
                    an.r(bs7Var);
                    oVar.a1 = null;
                }
                byte b4 = 7;
                if (!TextUtils.isEmpty(lowerCase2)) {
                    int i2 = oVar.b1 + 1;
                    oVar.b1 = i2;
                    if (!oVar.y0[0].e()) {
                        bs7 bs7Var2 = new bs7((Object) oVar, (Object) lowerCase2, i2, (byte) 3);
                        oVar.a1 = bs7Var2;
                        an.i3(bs7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.y0[0].getWebView() != null) {
                            cy0 webView = oVar.y0[0].getWebView();
                            webView.M = new xu(oVar, b4);
                            webView.findAllAsync(lowerCase2);
                            oVar.f0();
                            break;
                        }
                    }
                } else {
                    oVar.I.clear();
                    oVar.J = lowerCase2;
                    oVar.y0[0].c.H.clear();
                    oVar.b0(false);
                    boolean e = oVar.y0[0].e();
                    m[] mVarArr = oVar.y0;
                    if (!e) {
                        mVarArr[0].b.n1();
                        oVar.U(0);
                    } else if (mVarArr[0].getWebView() != null) {
                        cy0 webView2 = oVar.y0[0].getWebView();
                        webView2.M = new xu(oVar, b4);
                        webView2.findAllAsync("");
                        oVar.f0();
                    }
                    oVar.b1 = -1;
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

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }
}
