// default package

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qcb implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        b78 b78Var;
        byte b = this.a;
        byte b2 = 3;
        String str = "";
        String str2 = null;
        final byte b3 = 1;
        Object[] objArr = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                tcb tcbVar = (tcb) obj;
                rcb rcbVar = tcbVar.c;
                if (rcbVar != null && rcbVar.getVisibility() == 0) {
                    tcbVar.e();
                    break;
                }
                break;
            case 1:
                xqe xqeVar = (xqe) obj;
                if (!xqeVar.x) {
                    String trim = editable.toString().trim();
                    int length = trim.length();
                    xo xoVar = xqeVar.h;
                    if (length > 16) {
                        xoVar.setText("-" + (trim.length() - 16));
                        trim = trim.substring(0, 16);
                    } else {
                        xoVar.setText("");
                    }
                    xjf xjfVar = xqeVar.w;
                    if (xjfVar != null) {
                        xjfVar.a(trim);
                    }
                    n57 n57Var = xqeVar.n;
                    if (n57Var != null) {
                        n57Var.M1 = true;
                        xqeVar.c.O3(n57Var, null, false, false, false);
                        break;
                    }
                }
                break;
            case 2:
                yxe yxeVar = (yxe) obj;
                if (!yxeVar.L) {
                    if (yxeVar.a.length() <= 0) {
                        yxeVar.d.setText(yxeVar.K);
                        break;
                    } else {
                        String str3 = "https://" + yxeVar.getMessagesController().S2 + "/addtheme/" + ((Object) yxeVar.a.getText());
                        String a0 = md6.a0("ThemeHelpLink", null, 2131743532, str3);
                        int indexOf = a0.indexOf(str3);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new q1((byte) 8, str3, (e) yxeVar), indexOf, str3.length() + indexOf, 33);
                        }
                        yxeVar.d.setText(TextUtils.concat(yxeVar.K, "\n\n", spannableStringBuilder));
                        break;
                    }
                }
                break;
            case 3:
                String trim2 = editable.toString().trim();
                a5f a5fVar = (a5f) obj;
                String str4 = a5fVar.n;
                if (trim2.length() > 0) {
                    str = trim2.substring(0, 1).toUpperCase();
                    a5fVar.n = str;
                } else {
                    a5fVar.n = "";
                }
                if (!str4.equals(str)) {
                    b46 b46Var = new b46(1, null);
                    b46Var.a(a5fVar.n);
                    tb9 tb9Var = a5fVar.w;
                    if (tb9Var != null) {
                        tb9Var.b(b46Var, true);
                        break;
                    }
                }
                break;
            case 4:
                d7f d7fVar = (d7f) obj;
                String lowerCase = editable.toString().trim().toLowerCase();
                d7fVar.P = lowerCase;
                if (lowerCase.startsWith("@")) {
                    d7fVar.P = d7fVar.P.substring(1);
                }
                d7fVar.l(true);
                d7fVar.n();
                break;
            case 5:
                ((TwoStepVerificationActivity) obj).c.a(editable.length() > 0, true);
                break;
            case 6:
                djf djfVar = (djf) obj;
                String obj2 = djfVar.O.getText().toString();
                ejf ejfVar = djfVar.P;
                int b4 = ejfVar.m1.getAdapter() == null ? 0 : ejfVar.m1.getAdapter().b();
                ejfVar.C0(obj2);
                if (TextUtils.isEmpty(obj2) && (b78Var = ejfVar.m1) != null) {
                    d89 adapter = b78Var.getAdapter();
                    z79 z79Var = ejfVar.o1;
                    if (adapter != z79Var) {
                        b78 b78Var2 = ejfVar.m1;
                        b78Var2.a2 = false;
                        b78Var2.b2 = false;
                        b78Var2.setAdapter(z79Var);
                        b78 b78Var3 = ejfVar.m1;
                        b78Var3.a2 = true;
                        b78Var3.b2 = false;
                        if (b4 == 0) {
                            ejfVar.F0(0);
                        }
                    }
                }
                ejfVar.t1.setVisibility(0);
                break;
            case 7:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (usersSelectActivity.c.length() == 0) {
                    usersSelectActivity.R = false;
                    usersSelectActivity.Q = false;
                    ijf ijfVar = usersSelectActivity.h;
                    if (ijfVar.n) {
                        ijfVar.n = false;
                        ijfVar.f();
                    }
                    usersSelectActivity.h.L(null);
                    usersSelectActivity.d.setFastScrollVisible(true);
                    usersSelectActivity.d.setVerticalScrollBarEnabled(false);
                    usersSelectActivity.f.d.setText(md6.M0(2131747759, null));
                    break;
                } else {
                    ijf ijfVar2 = usersSelectActivity.h;
                    boolean z = ijfVar2.n;
                    if (!z) {
                        usersSelectActivity.R = true;
                        usersSelectActivity.Q = true;
                        if (!z) {
                            ijfVar2.n = true;
                            ijfVar2.f();
                        }
                        usersSelectActivity.d.setFastScrollVisible(false);
                        usersSelectActivity.d.setVerticalScrollBarEnabled(true);
                        usersSelectActivity.f.d.setText(md6.M0(2131747703, null));
                    }
                    usersSelectActivity.f.e(true, true);
                    usersSelectActivity.h.L(usersSelectActivity.c.getText().toString());
                    break;
                }
            case 8:
                twf twfVar = (twf) obj;
                twfVar.n = editable.toString();
                jwf jwfVar = twfVar.R;
                if (jwfVar != null) {
                    jwfVar.invalidate();
                    break;
                }
                break;
            case 9:
                break;
            case 10:
                ((b3g) obj).K0();
                break;
            case 11:
                final j3g j3gVar = (j3g) obj;
                ArrayList arrayList = j3gVar.w;
                arrayList.clear();
                final String trim3 = editable.toString().trim();
                Runnable runnable = j3gVar.O;
                if (runnable != null) {
                    pm.r(runnable);
                    j3gVar.O = null;
                }
                if (j3gVar.I != 0) {
                    j3gVar.getConnectionsManager().cancelRequest(j3gVar.I, true);
                    j3gVar.I = 0;
                }
                String str5 = WalletEngine2.isValidRecipientAddress(trim3) ? trim3 : null;
                j3gVar.y = str5;
                if (str5 == null && trim3 != null && trim3.length() <= 126) {
                    String lowerCase2 = trim3.toLowerCase(Locale.ROOT);
                    if (lowerCase2.matches("[a-z0-9_-]+(?:\\.[a-z0-9_-]+)*\\.ton")) {
                        str2 = lowerCase2;
                    }
                }
                j3gVar.H = str2;
                final int i = j3gVar.N + 1;
                j3gVar.N = i;
                j3gVar.P = !TextUtils.isEmpty(trim3) && j3gVar.y == null;
                j3gVar.x.g(null, true, false, false, false, 0L, false, 0, i);
                e61 e61Var = j3gVar.d0;
                if (e61Var != null) {
                    e61Var.setEnabled(j3gVar.y != null);
                }
                if (!TextUtils.isEmpty(trim3) && j3gVar.y == null && j3gVar.H == null) {
                    j3gVar.r0(trim3);
                    Runnable runnable2 = new Runnable() { // from class: i3g
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            j3g j3gVar2 = j3gVar;
                            switch (b5) {
                                case 0:
                                    j3gVar2.m0(i, trim3);
                                    break;
                                default:
                                    j3gVar2.O = null;
                                    jv9 jv9Var = j3gVar2.x;
                                    int i2 = i;
                                    jv9Var.h(trim3, true, false, false, false, false, 0L, false, 0, i2, 0L, new aaf(j3gVar2, i2, (byte) 10));
                                    break;
                            }
                        }
                    };
                    j3gVar.O = runnable2;
                    pm.i3(runnable2, 300L);
                } else {
                    arrayList.clear();
                    j3gVar.a.j3.O(true);
                    final String str6 = j3gVar.H;
                    if (str6 != null) {
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        Runnable runnable3 = new Runnable() { // from class: i3g
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = objArr2;
                                j3g j3gVar2 = j3gVar;
                                switch (b5) {
                                    case 0:
                                        j3gVar2.m0(i, str6);
                                        break;
                                    default:
                                        j3gVar2.O = null;
                                        jv9 jv9Var = j3gVar2.x;
                                        int i2 = i;
                                        jv9Var.h(str6, true, false, false, false, false, 0L, false, 0, i2, 0L, new aaf(j3gVar2, i2, (byte) 10));
                                        break;
                                }
                            }
                        };
                        j3gVar.O = runnable3;
                        pm.i3(runnable3, 300L);
                    }
                }
                j3gVar.x0(true);
                break;
            case 12:
                q3g q3gVar = (q3g) obj;
                if (q3gVar.N && !TextUtils.equals(editable, q3gVar.O)) {
                    q3gVar.N = false;
                }
                q3gVar.z0();
                break;
            case 13:
                a4g a4gVar = (a4g) obj;
                if (a4gVar.w && !editable.toString().trim().toLowerCase().matches(".*\\s+.*") && a4gVar.b()) {
                    a4gVar.setError(false);
                }
                a4gVar.e();
                a4gVar.d();
                if (a4gVar.a.hasFocus()) {
                    a4gVar.f(editable.toString().trim().toLowerCase());
                }
                Runnable runnable4 = a4gVar.f;
                if (runnable4 != null) {
                    runnable4.run();
                    break;
                }
                break;
            default:
                gv gvVar = (gv) obj;
                pm.U3(gvVar.N, editable.length() > 0 && gvVar.a0, true);
                String obj3 = editable.toString();
                l lVar = gvVar.F0;
                String lowerCase3 = obj3.toLowerCase();
                ce7 ce7Var = lVar.a1;
                if (ce7Var != null) {
                    pm.r(ce7Var);
                    lVar.a1 = null;
                }
                byte b5 = 7;
                if (!TextUtils.isEmpty(lowerCase3)) {
                    int i2 = lVar.b1 + 1;
                    lVar.b1 = i2;
                    if (!lVar.y0[0].e()) {
                        ce7 ce7Var2 = new ce7(lVar, lowerCase3, i2, b2);
                        lVar.a1 = ce7Var2;
                        pm.i3(ce7Var2, 400L);
                        break;
                    } else {
                        lVar.b0(true);
                        if (lVar.y0[0].getWebView() != null) {
                            ow0 webView = lVar.y0[0].getWebView();
                            webView.M = new ku(lVar, b5);
                            webView.findAllAsync(lowerCase3);
                            lVar.f0();
                            break;
                        }
                    }
                } else {
                    lVar.I.clear();
                    lVar.J = lowerCase3;
                    lVar.y0[0].c.H.clear();
                    lVar.b0(false);
                    boolean e = lVar.y0[0].e();
                    k[] kVarArr = lVar.y0;
                    if (!e) {
                        kVarArr[0].b.n1();
                        lVar.U(0);
                    } else if (kVarArr[0].getWebView() != null) {
                        ow0 webView2 = lVar.y0[0].getWebView();
                        webView2.M = new ku(lVar, b5);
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
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                yxe yxeVar = (yxe) obj;
                if (!yxeVar.J) {
                    yxeVar.e0(yxeVar.a.getText().toString(), false);
                    break;
                }
                break;
            case 9:
                ((iyf) obj).a(charSequence.toString());
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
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

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}
