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
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class ei8 {
    public static void a(final int i, final lyc lycVar, final jx0 jx0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final di8 di8Var, final fyc fycVar, final boolean z, final boolean z2, final da4 da4Var) {
        if (da4Var.b) {
            return;
        }
        final e T = LaunchActivity.T();
        if (T == null || T.getContext() == null) {
            da4Var.f();
            return;
        }
        final Activity parentActivity = T.getParentActivity();
        TLRPC.User f = hwc.h(i).f();
        if (parentActivity == null || f == null) {
            da4Var.f();
            return;
        }
        final ef efVar = new ef(3, null, T.getContext());
        if (z2) {
            efVar.r(250L);
        }
        kyc kycVar = new kyc() { // from class: zh8
            @Override // kyc
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final da4 da4Var2 = da4Var;
                boolean z3 = da4Var2.b;
                final ef efVar2 = efVar;
                if (z3 || tLMethod == null) {
                    efVar2.dismiss();
                    da4Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                oc ocVar = new oc((byte) 0);
                final jx0 jx0Var2 = jx0Var;
                final di8 di8Var2 = di8Var;
                final fyc fycVar2 = fycVar;
                final lyc lycVar2 = lycVar;
                final Activity activity = parentActivity;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                final e eVar = T;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, ocVar, new dyc() { // from class: ai8
                    @Override // dyc
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                        efVar2.dismiss();
                        final da4 da4Var3 = da4Var2;
                        if (da4Var3.b) {
                            return;
                        }
                        final di8 di8Var3 = di8Var2;
                        final fyc fycVar3 = fycVar2;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                        if (tL_error == null) {
                            da4Var3.c = true;
                            if (di8Var3 != null) {
                                try {
                                    di8Var3.B0();
                                    di8Var3.finishFragment();
                                } finally {
                                }
                            }
                            fycVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                        final int i3 = i2;
                        final lyc lycVar3 = lycVar2;
                        final jx0 jx0Var3 = jx0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || tL_error.text.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (di8Var3 != null) {
                                di8Var3.B0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                            oc ocVar2 = new oc((byte) 0);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(tLMethod_account_getPassword, ocVar2, new dyc() { // from class: bi8
                                @Override // dyc
                                public final void a(Object obj4, Object obj5) {
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    da4 da4Var4 = da4.this;
                                    if (da4Var4.b) {
                                        return;
                                    }
                                    if (tL_error2 == null) {
                                        di8 di8Var4 = new di8(da4Var4);
                                        int i4 = i3;
                                        di8Var4.setCurrentAccount(i4);
                                        lyc lycVar4 = lycVar3;
                                        jx0 jx0Var4 = jx0Var3;
                                        fyc fycVar4 = fycVar3;
                                        boolean z8 = z6;
                                        yh8 yh8Var = new yh8(i4, lycVar4, jx0Var4, di8Var4, fycVar4, z8, z7, da4Var4, (byte) 0);
                                        di8Var4.c0 = (byte) 1;
                                        di8Var4.e0 = yh8Var;
                                        di8Var4.H = password;
                                        di8Var4.I = false;
                                        e T2 = LaunchActivity.T();
                                        if (T2 == null || T2.getContext() == null) {
                                            da4Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                T2.presentFragment(di8Var4);
                                                return;
                                            }
                                            wi0 wi0Var = new wi0();
                                            wi0Var.a = true;
                                            T2.showAsSheet(di8Var4, wi0Var);
                                            return;
                                        }
                                    }
                                    da4Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = xo6.M0(2131751220, null);
                                    ef efVar3 = alertDialog$Builder.a;
                                    efVar3.V = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = l8c.d5;
                                    n9c.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((xo6.a0 ? 5 : 3) | 48);
                                    textView.setText(cn.W2(xo6.M0(2131742207, null)));
                                    linearLayout.addView(textView, mgf.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    n9c.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    n9c.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((xo6.a0 ? 5 : 3) | 48);
                                    textView2.setText(cn.W2(xo6.M0(2131751223, null)));
                                    if (xo6.a0) {
                                        linearLayout2.addView(textView2, mgf.o(-1, -2));
                                        linearLayout2.addView(imageView, mgf.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, mgf.o(-2, -2));
                                        linearLayout2.addView(textView2, mgf.o(-1, -2));
                                    }
                                    LinearLayout m = rl4.m(activity3, 0);
                                    linearLayout.addView(m, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
                                    n9c.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    n9c.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((xo6.a0 ? 5 : 3) | 48);
                                    textView3.setText(cn.W2(xo6.M0(2131751222, null)));
                                    if (xo6.a0) {
                                        m.addView(textView3, mgf.o(-1, -2));
                                        m.addView(imageView2, mgf.r(-2, -2, 5));
                                    } else {
                                        m.addView(imageView2, mgf.o(-2, -2));
                                        m.addView(textView3, mgf.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(xo6.M0(2131751214, null), new i6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        n9c.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        dg9.q(textView4, (xo6.a0 ? 5 : 3) | 48, null, 2131751221);
                                        linearLayout.addView(textView4, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(xo6.M0(2131747393, null), null);
                                    }
                                    di8 di8Var5 = di8Var3;
                                    if (di8Var5 != null) {
                                        di8Var5.showDialog(efVar3);
                                    } else {
                                        eVar3.showDialog(efVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(tL_error.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new TLMethod_account_getPassword(), new oc((byte) 0), new dyc() { // from class: ci8
                                @Override // dyc
                                public final void a(Object obj4, Object obj5) {
                                    jx0 jx0Var4;
                                    lyc lycVar4;
                                    int i4;
                                    di8 di8Var4;
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    da4 da4Var4 = da4.this;
                                    if (da4Var4.b) {
                                        return;
                                    }
                                    if (tL_error2 != null) {
                                        da4Var4.f();
                                        return;
                                    }
                                    di8 di8Var5 = di8Var3;
                                    int i5 = i3;
                                    lyc lycVar5 = lycVar3;
                                    jx0 jx0Var5 = jx0Var3;
                                    fyc fycVar4 = fycVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (di8Var5 == null) {
                                        di8Var4 = new di8(da4Var4);
                                        di8Var4.setCurrentAccount(i5);
                                        jx0Var4 = jx0Var5;
                                        lycVar4 = lycVar5;
                                        i4 = i5;
                                        yh8 yh8Var = new yh8(i4, lycVar4, jx0Var4, di8Var4, fycVar4, z8, z9, da4Var4, (byte) 1);
                                        di8Var4.c0 = (byte) 1;
                                        di8Var4.e0 = yh8Var;
                                        di8Var4.F0(new f57((Object) da4Var4, z8, (Object) di8Var4, (byte) 11));
                                    } else {
                                        jx0Var4 = jx0Var5;
                                        lycVar4 = lycVar5;
                                        i4 = i5;
                                        di8Var4 = di8Var5;
                                    }
                                    di8Var4.H = password;
                                    TwoStepVerificationActivity.m0(password);
                                    ei8.a(i4, lycVar4, jx0Var4, di8Var4.l0(), di8Var4, fycVar4, z8, z9, da4Var4);
                                }
                            }, 8);
                            return;
                        }
                        da4Var3.c = true;
                        if (di8Var3 != null) {
                            try {
                                di8Var3.B0();
                                di8Var3.finishFragment();
                            } finally {
                            }
                        }
                        fycVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                    }
                });
            }
        };
        if (lycVar != null) {
            kycVar.a((TLMethod) lycVar.a(tL_inputCheckPasswordSRP));
        } else if (jx0Var != null) {
            jx0Var.a(tL_inputCheckPasswordSRP, kycVar);
        }
    }
}
