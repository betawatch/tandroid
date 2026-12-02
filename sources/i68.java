// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class i68 {
    public static void a(final int i, final ric ricVar, final lv0 lv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final h68 h68Var, final lic licVar, final boolean z, final boolean z2, final f54 f54Var) {
        if (f54Var.a) {
            return;
        }
        final e S = LaunchActivity.S();
        if (S == null || S.getContext() == null) {
            f54Var.f();
            return;
        }
        final Activity parentActivity = S.getParentActivity();
        TLRPC.User f = ygc.h(i).f();
        if (parentActivity == null || f == null) {
            f54Var.f();
            return;
        }
        final pd pdVar = new pd(3, null, S.getContext());
        if (z2) {
            pdVar.q(250L);
        }
        qic qicVar = new qic() { // from class: d68
            @Override // qic
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final f54 f54Var2 = f54Var;
                boolean z3 = f54Var2.a;
                final pd pdVar2 = pdVar;
                if (z3 || tLMethod == null) {
                    pdVar2.dismiss();
                    f54Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                pc pcVar = new pc((byte) 0);
                final lv0 lv0Var2 = lv0Var;
                final h68 h68Var2 = h68Var;
                final lic licVar2 = licVar;
                final ric ricVar2 = ricVar;
                final Activity activity = parentActivity;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                final e eVar = S;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, pcVar, new jic() { // from class: e68
                    @Override // jic
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                        pdVar2.dismiss();
                        final f54 f54Var3 = f54Var2;
                        if (f54Var3.a) {
                            return;
                        }
                        final h68 h68Var3 = h68Var2;
                        final lic licVar3 = licVar2;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                        if (tL_error == null) {
                            f54Var3.b = true;
                            if (h68Var3 != null) {
                                try {
                                    h68Var3.t0();
                                    h68Var3.finishFragment();
                                } finally {
                                }
                            }
                            licVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                        final int i3 = i2;
                        final ric ricVar3 = ricVar2;
                        final lv0 lv0Var3 = lv0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || tL_error.text.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (h68Var3 != null) {
                                h68Var3.t0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            pc pcVar2 = new pc((byte) 0);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(getpassword, pcVar2, new jic() { // from class: f68
                                @Override // jic
                                public final void a(Object obj4, Object obj5) {
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    f54 f54Var4 = f54.this;
                                    if (f54Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 == null) {
                                        h68 h68Var4 = new h68(f54Var4);
                                        int i4 = i3;
                                        h68Var4.setCurrentAccount(i4);
                                        ric ricVar4 = ricVar3;
                                        lv0 lv0Var4 = lv0Var3;
                                        lic licVar4 = licVar3;
                                        boolean z8 = z6;
                                        c68 c68Var = new c68(i4, ricVar4, lv0Var4, h68Var4, licVar4, z8, z7, f54Var4, (byte) 0);
                                        h68Var4.a0 = (byte) 1;
                                        h68Var4.c0 = c68Var;
                                        h68Var4.J = password;
                                        h68Var4.K = false;
                                        e S2 = LaunchActivity.S();
                                        if (S2 == null || S2.getContext() == null) {
                                            f54Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                S2.presentFragment(h68Var4);
                                                return;
                                            }
                                            yg0 yg0Var = new yg0();
                                            yg0Var.a = true;
                                            S2.showAsSheet(h68Var4, yg0Var);
                                            return;
                                        }
                                    }
                                    f54Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = pf6.M0(2131751254, null);
                                    pd pdVar3 = alertDialog$Builder.a;
                                    pdVar3.S = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(ol.M(24.0f), ol.M(2.0f), ol.M(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = xtb.j5;
                                    vub.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((pf6.a0 ? 5 : 3) | 48);
                                    textView.setText(ol.T2(pf6.M0(2131742408, null)));
                                    linearLayout.addView(textView, tye.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, tye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(pf6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), pf6.a0 ? 0 : ol.M(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    vub.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    vub.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((pf6.a0 ? 5 : 3) | 48);
                                    textView2.setText(ol.T2(pf6.M0(2131751257, null)));
                                    if (pf6.a0) {
                                        linearLayout2.addView(textView2, tye.o(-1, -2));
                                        linearLayout2.addView(imageView, tye.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, tye.o(-2, -2));
                                        linearLayout2.addView(textView2, tye.o(-1, -2));
                                    }
                                    LinearLayout m = wt2.m(activity3, 0);
                                    linearLayout.addView(m, tye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(pf6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), pf6.a0 ? 0 : ol.M(11.0f), 0);
                                    vub.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    vub.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((pf6.a0 ? 5 : 3) | 48);
                                    textView3.setText(ol.T2(pf6.M0(2131751256, null)));
                                    if (pf6.a0) {
                                        m.addView(textView3, tye.o(-1, -2));
                                        m.addView(imageView2, tye.r(-2, -2, 5));
                                    } else {
                                        m.addView(imageView2, tye.o(-2, -2));
                                        m.addView(textView3, tye.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(pf6.M0(2131751248, null), new h6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        vub.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        dn9.q(textView4, (pf6.a0 ? 5 : 3) | 48, null, 2131751255);
                                        linearLayout.addView(textView4, tye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(pf6.M0(2131747545, null), null);
                                    }
                                    h68 h68Var5 = h68Var3;
                                    if (h68Var5 != null) {
                                        h68Var5.showDialog(pdVar3);
                                    } else {
                                        eVar3.showDialog(pdVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(tL_error.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new pc((byte) 0), new jic() { // from class: g68
                                @Override // jic
                                public final void a(Object obj4, Object obj5) {
                                    lv0 lv0Var4;
                                    ric ricVar4;
                                    int i4;
                                    h68 h68Var4;
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    f54 f54Var4 = f54.this;
                                    if (f54Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 != null) {
                                        f54Var4.f();
                                        return;
                                    }
                                    h68 h68Var5 = h68Var3;
                                    int i5 = i3;
                                    ric ricVar5 = ricVar3;
                                    lv0 lv0Var5 = lv0Var3;
                                    lic licVar4 = licVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (h68Var5 == null) {
                                        h68Var4 = new h68(f54Var4);
                                        h68Var4.setCurrentAccount(i5);
                                        lv0Var4 = lv0Var5;
                                        ricVar4 = ricVar5;
                                        i4 = i5;
                                        c68 c68Var = new c68(i4, ricVar4, lv0Var4, h68Var4, licVar4, z8, z9, f54Var4, (byte) 1);
                                        h68Var4.a0 = (byte) 1;
                                        h68Var4.c0 = c68Var;
                                        h68Var4.x0(new sv6((Object) f54Var4, z8, (Object) h68Var4, (byte) 10));
                                    } else {
                                        lv0Var4 = lv0Var5;
                                        ricVar4 = ricVar5;
                                        i4 = i5;
                                        h68Var4 = h68Var5;
                                    }
                                    h68Var4.J = password;
                                    TwoStepVerificationActivity.f0(password);
                                    i68.a(i4, ricVar4, lv0Var4, h68Var4.e0(), h68Var4, licVar4, z8, z9, f54Var4);
                                }
                            }, 8);
                            return;
                        }
                        f54Var3.b = true;
                        if (h68Var3 != null) {
                            try {
                                h68Var3.t0();
                                h68Var3.finishFragment();
                            } finally {
                            }
                        }
                        licVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                    }
                });
            }
        };
        if (ricVar != null) {
            qicVar.a((TLMethod) ricVar.a(tL_inputCheckPasswordSRP));
        } else if (lv0Var != null) {
            lv0Var.a(tL_inputCheckPasswordSRP, qicVar);
        }
    }
}
