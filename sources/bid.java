// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class bid implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bid(Object obj, byte b) {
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
                final cid cidVar = (cid) obj;
                ArrayList arrayList = cidVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = cidVar.O;
                if (runnable != null) {
                    cn.r(runnable);
                    cidVar.O = null;
                }
                if (cidVar.I != 0) {
                    cidVar.getConnectionsManager().cancelRequest(cidVar.I, true);
                    cidVar.I = 0;
                }
                String str2 = WalletEngine2.isValidRecipientAddress(trim) ? trim : null;
                cidVar.y = str2;
                if (str2 == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str = lowerCase;
                    }
                }
                cidVar.H = str;
                final int i = cidVar.N + 1;
                cidVar.N = i;
                cidVar.P = !TextUtils.isEmpty(trim) && cidVar.y == null;
                cidVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                f81 f81Var = cidVar.d0;
                if (f81Var != null) {
                    f81Var.setEnabled(cidVar.y != null);
                }
                if (!TextUtils.isEmpty(trim) && cidVar.y == null && cidVar.H == null) {
                    cidVar.q0(trim);
                    Runnable runnable2 = new Runnable() { // from class: aid
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            cid cidVar2 = cidVar;
                            switch (b4) {
                                case 0:
                                    cidVar2.n0(i, trim);
                                    break;
                                default:
                                    cidVar2.O = null;
                                    wda wdaVar = cidVar2.x;
                                    int i2 = i;
                                    wdaVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new byc(cidVar2, i2, (byte) 7));
                                    break;
                            }
                        }
                    };
                    cidVar.O = runnable2;
                    cn.h3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    cidVar.a.j3.O(true);
                    final String str3 = cidVar.H;
                    if (str3 != null) {
                        Runnable runnable3 = new Runnable() { // from class: aid
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                cid cidVar2 = cidVar;
                                switch (b4) {
                                    case 0:
                                        cidVar2.n0(i, str3);
                                        break;
                                    default:
                                        cidVar2.O = null;
                                        wda wdaVar = cidVar2.x;
                                        int i2 = i;
                                        wdaVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new byc(cidVar2, i2, (byte) 7));
                                        break;
                                }
                            }
                        };
                        cidVar.O = runnable3;
                        cn.h3(runnable3, 300L);
                    }
                }
                cidVar.x0(true);
                break;
            case 1:
                jid jidVar = (jid) obj;
                if (jidVar.N && !TextUtils.equals(editable, jidVar.O)) {
                    jidVar.N = false;
                }
                jidVar.z0();
                break;
            case 2:
                wid widVar = (wid) obj;
                if (widVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && widVar.b()) {
                    widVar.setError(false);
                }
                widVar.e();
                widVar.d();
                if (widVar.a.hasFocus()) {
                    widVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = widVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    break;
                }
                break;
            default:
                vv vvVar = (vv) obj;
                cn.T3(vvVar.N, editable.length() > 0 && vvVar.a0, true);
                String obj2 = editable.toString();
                o oVar = vvVar.F0;
                String lowerCase2 = obj2.toLowerCase();
                us7 us7Var = oVar.a1;
                if (us7Var != null) {
                    cn.r(us7Var);
                    oVar.a1 = null;
                }
                byte b4 = 7;
                if (!TextUtils.isEmpty(lowerCase2)) {
                    int i2 = oVar.b1 + 1;
                    oVar.b1 = i2;
                    if (!oVar.y0[0].e()) {
                        us7 us7Var2 = new us7((Object) oVar, (Object) lowerCase2, i2, (byte) 3);
                        oVar.a1 = us7Var2;
                        cn.h3(us7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.y0[0].getWebView() != null) {
                            hy0 webView = oVar.y0[0].getWebView();
                            webView.M = new zu(oVar, b4);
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
                        hy0 webView2 = oVar.y0[0].getWebView();
                        webView2.M = new zu(oVar, b4);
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
}
