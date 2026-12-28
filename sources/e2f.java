// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e2f implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e2f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        sc8 sc8Var;
        byte b = this.a;
        String str = null;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((TwoStepVerificationActivity) obj).c.a(editable.length() > 0, true);
                break;
            case 1:
                j7f j7fVar = (j7f) obj;
                String obj2 = j7fVar.O.getText().toString();
                k7f k7fVar = j7fVar.P;
                int b3 = k7fVar.m1.getAdapter() == null ? 0 : k7fVar.m1.getAdapter().b();
                k7fVar.C0(obj2);
                if (TextUtils.isEmpty(obj2) && (sc8Var = k7fVar.m1) != null) {
                    of9 adapter = sc8Var.getAdapter();
                    jf9 jf9Var = k7fVar.o1;
                    if (adapter != jf9Var) {
                        sc8 sc8Var2 = k7fVar.m1;
                        sc8Var2.a2 = false;
                        sc8Var2.b2 = false;
                        sc8Var2.setAdapter(jf9Var);
                        sc8 sc8Var3 = k7fVar.m1;
                        sc8Var3.a2 = true;
                        sc8Var3.b2 = false;
                        if (b3 == 0) {
                            k7fVar.F0(0);
                        }
                    }
                }
                k7fVar.t1.setVisibility(0);
                break;
            case 2:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.R = false;
                    usersSelectActivity.Q = false;
                    o7f o7fVar = usersSelectActivity.h;
                    if (o7fVar.n) {
                        o7fVar.n = false;
                        o7fVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(ki6.M0(2131747792, null));
                    break;
                } else {
                    o7f o7fVar2 = usersSelectActivity.h;
                    boolean z = o7fVar2.n;
                    if (!z) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z) {
                            o7fVar2.n = true;
                            o7fVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(ki6.M0(2131747736, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 3:
                ykf ykfVar = (ykf) obj;
                ykfVar.n = editable.toString();
                nkf nkfVar = ykfVar.R;
                if (nkfVar != null) {
                    nkfVar.invalidate();
                    break;
                }
                break;
            case 4:
                break;
            case 5:
                ((nrf) obj).K0();
                break;
            case 6:
                final wrf wrfVar = (wrf) obj;
                ArrayList arrayList = wrfVar.w;
                arrayList.clear();
                final String trim = editable.toString().trim();
                Runnable runnable = wrfVar.O;
                if (runnable != null) {
                    nm.r(runnable);
                    wrfVar.O = null;
                }
                if (wrfVar.I != 0) {
                    wrfVar.getConnectionsManager().cancelRequest(wrfVar.I, true);
                    wrfVar.I = 0;
                }
                String str2 = WalletEngine2.isValidRecipientAddress(trim) ? trim : null;
                wrfVar.y = str2;
                if (str2 == null && trim != null && trim.length() <= 126) {
                    String lowerCase = trim.toLowerCase(Locale.ROOT);
                    if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str = lowerCase;
                    }
                }
                wrfVar.H = str;
                final int i = wrfVar.N + 1;
                wrfVar.N = i;
                wrfVar.P = !TextUtils.isEmpty(trim) && wrfVar.y == null;
                wrfVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                v61 v61Var = wrfVar.d0;
                if (v61Var != null) {
                    v61Var.setEnabled(wrfVar.y != null);
                }
                if (!TextUtils.isEmpty(trim) && wrfVar.y == null && wrfVar.H == null) {
                    wrfVar.r0(trim);
                    Runnable runnable2 = new Runnable() { // from class: urf
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            wrf wrfVar2 = wrfVar;
                            switch (b4) {
                                case 0:
                                    wrfVar2.o0(i, trim);
                                    break;
                                default:
                                    wrfVar2.O = null;
                                    v3a v3aVar = wrfVar2.x;
                                    int i2 = i;
                                    v3aVar.h(trim, true, false, false, false, false, 0L, false, 0, i2, 0L, new u7f(wrfVar2, i2, (byte) 7));
                                    break;
                            }
                        }
                    };
                    wrfVar.O = runnable2;
                    nm.i3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    wrfVar.a.j3.O(true);
                    final String str3 = wrfVar.H;
                    if (str3 != null) {
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        Runnable runnable3 = new Runnable() { // from class: urf
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr2;
                                wrf wrfVar2 = wrfVar;
                                switch (b4) {
                                    case 0:
                                        wrfVar2.o0(i, str3);
                                        break;
                                    default:
                                        wrfVar2.O = null;
                                        v3a v3aVar = wrfVar2.x;
                                        int i2 = i;
                                        v3aVar.h(str3, true, false, false, false, false, 0L, false, 0, i2, 0L, new u7f(wrfVar2, i2, (byte) 7));
                                        break;
                                }
                            }
                        };
                        wrfVar.O = runnable3;
                        nm.i3(runnable3, 300L);
                    }
                }
                wrfVar.x0(true);
                break;
            case 7:
                dsf dsfVar = (dsf) obj;
                if (dsfVar.N && !TextUtils.equals(editable, dsfVar.O)) {
                    dsfVar.N = false;
                }
                dsfVar.z0();
                break;
            case 8:
                psf psfVar = (psf) obj;
                if (psfVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && psfVar.b()) {
                    psfVar.setError(false);
                }
                psfVar.e();
                psfVar.d();
                if (psfVar.a.hasFocus()) {
                    psfVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = psfVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    break;
                }
                break;
            default:
                fv fvVar = (fv) obj;
                nm.U3(fvVar.N, editable.length() > 0 && fvVar.a0, true);
                String obj3 = editable.toString();
                l lVar = fvVar.F0;
                String lowerCase2 = obj3.toLowerCase();
                ll7 ll7Var = lVar.a1;
                if (ll7Var != null) {
                    nm.r(ll7Var);
                    lVar.a1 = null;
                }
                byte b4 = 7;
                if (!TextUtils.isEmpty(lowerCase2)) {
                    int i2 = lVar.b1 + 1;
                    lVar.b1 = i2;
                    if (!lVar.y0[0].e()) {
                        ll7 ll7Var2 = new ll7((Object) lVar, (Object) lowerCase2, i2, (byte) 3);
                        lVar.a1 = ll7Var2;
                        nm.i3(ll7Var2, 400L);
                        break;
                    } else {
                        lVar.b0(true);
                        if (lVar.y0[0].getWebView() != null) {
                            cx0 webView = lVar.y0[0].getWebView();
                            webView.M = new ju(lVar, b4);
                            webView.findAllAsync(lowerCase2);
                            lVar.f0();
                            break;
                        }
                    }
                } else {
                    lVar.I.clear();
                    lVar.J = lowerCase2;
                    lVar.y0[0].c.H.clear();
                    lVar.b0(false);
                    boolean e = lVar.y0[0].e();
                    k[] kVarArr = lVar.y0;
                    if (!e) {
                        kVarArr[0].b.n1();
                        lVar.U(0);
                    } else if (kVarArr[0].getWebView() != null) {
                        cx0 webView2 = lVar.y0[0].getWebView();
                        webView2.M = new ju(lVar, b4);
                        webView2.findAllAsync("");
                        lVar.f0();
                    }
                    lVar.b1 = -1;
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
        switch (this.a) {
            case 4:
                ((omf) this.b).a(charSequence.toString());
                break;
        }
    }

    private final void a(Editable editable) {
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

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }
}
