// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class sgd implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sgd(Object obj, byte b) {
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
                final tgd tgdVar = (tgd) obj;
                ArrayList arrayList = tgdVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = tgdVar.O;
                if (runnable != null) {
                    cn.r(runnable);
                    tgdVar.O = null;
                }
                if (tgdVar.I != 0) {
                    tgdVar.getConnectionsManager().cancelRequest(tgdVar.I, true);
                    tgdVar.I = 0;
                }
                String str2 = WalletEngine2.isValidRecipientAddress(trim) ? trim : null;
                tgdVar.y = str2;
                if (str2 == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str = lowerCase;
                    }
                }
                tgdVar.H = str;
                final int i = tgdVar.N + 1;
                tgdVar.N = i;
                tgdVar.P = !TextUtils.isEmpty(trim) && tgdVar.y == null;
                tgdVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                d81 d81Var = tgdVar.d0;
                if (d81Var != null) {
                    d81Var.setEnabled(tgdVar.y != null);
                }
                if (!TextUtils.isEmpty(trim) && tgdVar.y == null && tgdVar.H == null) {
                    tgdVar.q0(trim);
                    Runnable runnable2 = new Runnable() { // from class: rgd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            tgd tgdVar2 = tgdVar;
                            switch (b4) {
                                case 0:
                                    tgdVar2.n0(i, trim);
                                    break;
                                default:
                                    tgdVar2.O = null;
                                    wca wcaVar = tgdVar2.x;
                                    int i2 = i;
                                    wcaVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new twc(tgdVar2, i2, (byte) 7));
                                    break;
                            }
                        }
                    };
                    tgdVar.O = runnable2;
                    cn.h3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    tgdVar.a.j3.O(true);
                    final String str3 = tgdVar.H;
                    if (str3 != null) {
                        Runnable runnable3 = new Runnable() { // from class: rgd
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                tgd tgdVar2 = tgdVar;
                                switch (b4) {
                                    case 0:
                                        tgdVar2.n0(i, str3);
                                        break;
                                    default:
                                        tgdVar2.O = null;
                                        wca wcaVar = tgdVar2.x;
                                        int i2 = i;
                                        wcaVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new twc(tgdVar2, i2, (byte) 7));
                                        break;
                                }
                            }
                        };
                        tgdVar.O = runnable3;
                        cn.h3(runnable3, 300L);
                    }
                }
                tgdVar.x0(true);
                break;
            case 1:
                ahd ahdVar = (ahd) obj;
                if (ahdVar.N && !TextUtils.equals(editable, ahdVar.O)) {
                    ahdVar.N = false;
                }
                ahdVar.z0();
                break;
            case 2:
                nhd nhdVar = (nhd) obj;
                if (nhdVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && nhdVar.b()) {
                    nhdVar.setError(false);
                }
                nhdVar.e();
                nhdVar.d();
                if (nhdVar.a.hasFocus()) {
                    nhdVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = nhdVar.f;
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
                gs7 gs7Var = oVar.a1;
                if (gs7Var != null) {
                    cn.r(gs7Var);
                    oVar.a1 = null;
                }
                byte b4 = 7;
                if (!TextUtils.isEmpty(lowerCase2)) {
                    int i2 = oVar.b1 + 1;
                    oVar.b1 = i2;
                    if (!oVar.y0[0].e()) {
                        gs7 gs7Var2 = new gs7((Object) oVar, (Object) lowerCase2, i2, (byte) 3);
                        oVar.a1 = gs7Var2;
                        cn.h3(gs7Var2, 400L);
                        break;
                    } else {
                        oVar.b0(true);
                        if (oVar.y0[0].getWebView() != null) {
                            gy0 webView = oVar.y0[0].getWebView();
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
                        gy0 webView2 = oVar.y0[0].getWebView();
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
