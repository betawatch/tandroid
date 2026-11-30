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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class n48 {
    public static void a(final int i, final ogc ogcVar, final nu0 nu0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final m48 m48Var, final igc igcVar, final boolean z, final boolean z2, final o34 o34Var) {
        if (o34Var.a) {
            return;
        }
        final e S = LaunchActivity.S();
        if (S == null || S.getContext() == null) {
            o34Var.f();
            return;
        }
        final Activity parentActivity = S.getParentActivity();
        TLRPC.User f = wec.h(i).f();
        if (parentActivity == null || f == null) {
            o34Var.f();
            return;
        }
        final id idVar = new id(3, null, S.getContext());
        if (z2) {
            idVar.q(250L);
        }
        ngc ngcVar = new ngc() { // from class: i48
            @Override // ngc
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final o34 o34Var2 = o34Var;
                boolean z3 = o34Var2.a;
                final id idVar2 = idVar;
                if (z3 || tLMethod == null) {
                    idVar2.dismiss();
                    o34Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                ic icVar = new ic((byte) 0);
                final nu0 nu0Var2 = nu0Var;
                final m48 m48Var2 = m48Var;
                final igc igcVar2 = igcVar;
                final ogc ogcVar2 = ogcVar;
                final Activity activity = parentActivity;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                final e eVar = S;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, icVar, new ggc() { // from class: j48
                    @Override // ggc
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                        idVar2.dismiss();
                        final o34 o34Var3 = o34Var2;
                        if (o34Var3.a) {
                            return;
                        }
                        final m48 m48Var3 = m48Var2;
                        final igc igcVar3 = igcVar2;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                        if (tL_error == null) {
                            o34Var3.b = true;
                            if (m48Var3 != null) {
                                try {
                                    m48Var3.s0();
                                    m48Var3.finishFragment();
                                } finally {
                                }
                            }
                            igcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                        final int i3 = i2;
                        final ogc ogcVar3 = ogcVar2;
                        final nu0 nu0Var3 = nu0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || tL_error.text.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (m48Var3 != null) {
                                m48Var3.s0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            ic icVar2 = new ic((byte) 0);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(getpassword, icVar2, new ggc() { // from class: k48
                                @Override // ggc
                                public final void a(Object obj4, Object obj5) {
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    o34 o34Var4 = o34.this;
                                    if (o34Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 == null) {
                                        m48 m48Var4 = new m48(o34Var4);
                                        int i4 = i3;
                                        m48Var4.setCurrentAccount(i4);
                                        ogc ogcVar4 = ogcVar3;
                                        nu0 nu0Var4 = nu0Var3;
                                        igc igcVar4 = igcVar3;
                                        boolean z8 = z6;
                                        h48 h48Var = new h48(i4, ogcVar4, nu0Var4, m48Var4, igcVar4, z8, z7, o34Var4, (byte) 0);
                                        m48Var4.a0 = (byte) 1;
                                        m48Var4.c0 = h48Var;
                                        m48Var4.J = password;
                                        m48Var4.K = false;
                                        e S2 = LaunchActivity.S();
                                        if (S2 == null || S2.getContext() == null) {
                                            o34Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                S2.presentFragment(m48Var4);
                                                return;
                                            }
                                            bg0 bg0Var = new bg0();
                                            bg0Var.a = true;
                                            S2.showAsSheet(m48Var4, bg0Var);
                                            return;
                                        }
                                    }
                                    o34Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = xd6.M0(2131751254, null);
                                    id idVar3 = alertDialog$Builder.a;
                                    idVar3.S = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(hl.M(24.0f), hl.M(2.0f), hl.M(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = xrb.j5;
                                    vsb.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((xd6.a0 ? 5 : 3) | 48);
                                    textView.setText(hl.T2(xd6.M0(2131742414, null)));
                                    linearLayout.addView(textView, rwe.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(xd6.a0 ? hl.M(11.0f) : 0, hl.M(9.0f), xd6.a0 ? 0 : hl.M(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    vsb.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    vsb.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((xd6.a0 ? 5 : 3) | 48);
                                    textView2.setText(hl.T2(xd6.M0(2131751257, null)));
                                    if (xd6.a0) {
                                        linearLayout2.addView(textView2, rwe.o(-1, -2));
                                        linearLayout2.addView(imageView, rwe.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, rwe.o(-2, -2));
                                        linearLayout2.addView(textView2, rwe.o(-1, -2));
                                    }
                                    LinearLayout l = se4.l(activity3, 0);
                                    linearLayout.addView(l, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(xd6.a0 ? hl.M(11.0f) : 0, hl.M(9.0f), xd6.a0 ? 0 : hl.M(11.0f), 0);
                                    vsb.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    vsb.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((xd6.a0 ? 5 : 3) | 48);
                                    textView3.setText(hl.T2(xd6.M0(2131751256, null)));
                                    if (xd6.a0) {
                                        l.addView(textView3, rwe.o(-1, -2));
                                        l.addView(imageView2, rwe.r(-2, -2, 5));
                                    } else {
                                        l.addView(imageView2, rwe.o(-2, -2));
                                        l.addView(textView3, rwe.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(xd6.M0(2131751248, null), new h6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        vsb.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        jl9.p(textView4, (xd6.a0 ? 5 : 3) | 48, null, 2131751255);
                                        linearLayout.addView(textView4, rwe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(xd6.M0(2131747550, null), null);
                                    }
                                    m48 m48Var5 = m48Var3;
                                    if (m48Var5 != null) {
                                        m48Var5.showDialog(idVar3);
                                    } else {
                                        eVar3.showDialog(idVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(tL_error.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new ic((byte) 0), new ggc() { // from class: l48
                                @Override // ggc
                                public final void a(Object obj4, Object obj5) {
                                    nu0 nu0Var4;
                                    ogc ogcVar4;
                                    int i4;
                                    m48 m48Var4;
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    o34 o34Var4 = o34.this;
                                    if (o34Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 != null) {
                                        o34Var4.f();
                                        return;
                                    }
                                    m48 m48Var5 = m48Var3;
                                    int i5 = i3;
                                    ogc ogcVar5 = ogcVar3;
                                    nu0 nu0Var5 = nu0Var3;
                                    igc igcVar4 = igcVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (m48Var5 == null) {
                                        m48Var4 = new m48(o34Var4);
                                        m48Var4.setCurrentAccount(i5);
                                        nu0Var4 = nu0Var5;
                                        ogcVar4 = ogcVar5;
                                        i4 = i5;
                                        h48 h48Var = new h48(i4, ogcVar4, nu0Var4, m48Var4, igcVar4, z8, z9, o34Var4, (byte) 1);
                                        m48Var4.a0 = (byte) 1;
                                        m48Var4.c0 = h48Var;
                                        m48Var4.w0(new bu6((Object) o34Var4, z8, (Object) m48Var4, (byte) 10));
                                    } else {
                                        nu0Var4 = nu0Var5;
                                        ogcVar4 = ogcVar5;
                                        i4 = i5;
                                        m48Var4 = m48Var5;
                                    }
                                    m48Var4.J = password;
                                    TwoStepVerificationActivity.e0(password);
                                    n48.a(i4, ogcVar4, nu0Var4, m48Var4.d0(), m48Var4, igcVar4, z8, z9, o34Var4);
                                }
                            }, 8);
                            return;
                        }
                        o34Var3.b = true;
                        if (m48Var3 != null) {
                            try {
                                m48Var3.s0();
                                m48Var3.finishFragment();
                            } finally {
                            }
                        }
                        igcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                    }
                });
            }
        };
        if (ogcVar != null) {
            ngcVar.a((TLMethod) ogcVar.a(tL_inputCheckPasswordSRP));
        } else if (nu0Var != null) {
            nu0Var.a(tL_inputCheckPasswordSRP, ngcVar);
        }
    }
}
