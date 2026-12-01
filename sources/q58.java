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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class q58 {
    public static void a(final int i, final thc thcVar, final zu0 zu0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final p58 p58Var, final nhc nhcVar, final boolean z, final boolean z2, final l44 l44Var) {
        if (l44Var.a) {
            return;
        }
        final e S = LaunchActivity.S();
        if (S == null || S.getContext() == null) {
            l44Var.f();
            return;
        }
        final Activity parentActivity = S.getParentActivity();
        TLRPC.User f = bgc.h(i).f();
        if (parentActivity == null || f == null) {
            l44Var.f();
            return;
        }
        final hd hdVar = new hd(3, null, S.getContext());
        if (z2) {
            hdVar.q(250L);
        }
        shc shcVar = new shc() { // from class: l58
            @Override // shc
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final l44 l44Var2 = l44Var;
                boolean z3 = l44Var2.a;
                final hd hdVar2 = hdVar;
                if (z3 || tLMethod == null) {
                    hdVar2.dismiss();
                    l44Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                hc hcVar = new hc((byte) 0);
                final zu0 zu0Var2 = zu0Var;
                final p58 p58Var2 = p58Var;
                final nhc nhcVar2 = nhcVar;
                final thc thcVar2 = thcVar;
                final Activity activity = parentActivity;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                final e eVar = S;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, hcVar, new lhc() { // from class: m58
                    @Override // lhc
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                        hdVar2.dismiss();
                        final l44 l44Var3 = l44Var2;
                        if (l44Var3.a) {
                            return;
                        }
                        final p58 p58Var3 = p58Var2;
                        final nhc nhcVar3 = nhcVar2;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                        if (tL_error == null) {
                            l44Var3.b = true;
                            if (p58Var3 != null) {
                                try {
                                    p58Var3.s0();
                                    p58Var3.finishFragment();
                                } finally {
                                }
                            }
                            nhcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                        final int i3 = i2;
                        final thc thcVar3 = thcVar2;
                        final zu0 zu0Var3 = zu0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || tL_error.text.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (p58Var3 != null) {
                                p58Var3.s0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            hc hcVar2 = new hc((byte) 0);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(getpassword, hcVar2, new lhc() { // from class: n58
                                @Override // lhc
                                public final void a(Object obj4, Object obj5) {
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    l44 l44Var4 = l44.this;
                                    if (l44Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 == null) {
                                        p58 p58Var4 = new p58(l44Var4);
                                        int i4 = i3;
                                        p58Var4.setCurrentAccount(i4);
                                        thc thcVar4 = thcVar3;
                                        zu0 zu0Var4 = zu0Var3;
                                        nhc nhcVar4 = nhcVar3;
                                        boolean z8 = z6;
                                        k58 k58Var = new k58(i4, thcVar4, zu0Var4, p58Var4, nhcVar4, z8, z7, l44Var4, (byte) 0);
                                        p58Var4.a0 = (byte) 1;
                                        p58Var4.c0 = k58Var;
                                        p58Var4.J = password;
                                        p58Var4.K = false;
                                        e S2 = LaunchActivity.S();
                                        if (S2 == null || S2.getContext() == null) {
                                            l44Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                S2.presentFragment(p58Var4);
                                                return;
                                            }
                                            lg0 lg0Var = new lg0();
                                            lg0Var.a = true;
                                            S2.showAsSheet(p58Var4, lg0Var);
                                            return;
                                        }
                                    }
                                    l44Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = ve6.M0(2131751254, null);
                                    hd hdVar3 = alertDialog$Builder.a;
                                    hdVar3.S = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = ctb.j5;
                                    aub.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((ve6.a0 ? 5 : 3) | 48);
                                    textView.setText(gl.T2(ve6.M0(2131742414, null)));
                                    linearLayout.addView(textView, uxe.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(ve6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ve6.a0 ? 0 : gl.M(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    aub.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    aub.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((ve6.a0 ? 5 : 3) | 48);
                                    textView2.setText(gl.T2(ve6.M0(2131751257, null)));
                                    if (ve6.a0) {
                                        linearLayout2.addView(textView2, uxe.o(-1, -2));
                                        linearLayout2.addView(imageView, uxe.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, uxe.o(-2, -2));
                                        linearLayout2.addView(textView2, uxe.o(-1, -2));
                                    }
                                    LinearLayout l = of4.l(activity3, 0);
                                    linearLayout.addView(l, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(ve6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ve6.a0 ? 0 : gl.M(11.0f), 0);
                                    aub.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    aub.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((ve6.a0 ? 5 : 3) | 48);
                                    textView3.setText(gl.T2(ve6.M0(2131751256, null)));
                                    if (ve6.a0) {
                                        l.addView(textView3, uxe.o(-1, -2));
                                        l.addView(imageView2, uxe.r(-2, -2, 5));
                                    } else {
                                        l.addView(imageView2, uxe.o(-2, -2));
                                        l.addView(textView3, uxe.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(ve6.M0(2131751248, null), new h6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        aub.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        mm9.p(textView4, (ve6.a0 ? 5 : 3) | 48, null, 2131751255);
                                        linearLayout.addView(textView4, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(ve6.M0(2131747550, null), null);
                                    }
                                    p58 p58Var5 = p58Var3;
                                    if (p58Var5 != null) {
                                        p58Var5.showDialog(hdVar3);
                                    } else {
                                        eVar3.showDialog(hdVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(tL_error.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new hc((byte) 0), new lhc() { // from class: o58
                                @Override // lhc
                                public final void a(Object obj4, Object obj5) {
                                    zu0 zu0Var4;
                                    thc thcVar4;
                                    int i4;
                                    p58 p58Var4;
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    l44 l44Var4 = l44.this;
                                    if (l44Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 != null) {
                                        l44Var4.f();
                                        return;
                                    }
                                    p58 p58Var5 = p58Var3;
                                    int i5 = i3;
                                    thc thcVar5 = thcVar3;
                                    zu0 zu0Var5 = zu0Var3;
                                    nhc nhcVar4 = nhcVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (p58Var5 == null) {
                                        p58Var4 = new p58(l44Var4);
                                        p58Var4.setCurrentAccount(i5);
                                        zu0Var4 = zu0Var5;
                                        thcVar4 = thcVar5;
                                        i4 = i5;
                                        k58 k58Var = new k58(i4, thcVar4, zu0Var4, p58Var4, nhcVar4, z8, z9, l44Var4, (byte) 1);
                                        p58Var4.a0 = (byte) 1;
                                        p58Var4.c0 = k58Var;
                                        p58Var4.w0(new zu6((Object) l44Var4, z8, (Object) p58Var4, (byte) 10));
                                    } else {
                                        zu0Var4 = zu0Var5;
                                        thcVar4 = thcVar5;
                                        i4 = i5;
                                        p58Var4 = p58Var5;
                                    }
                                    p58Var4.J = password;
                                    TwoStepVerificationActivity.e0(password);
                                    q58.a(i4, thcVar4, zu0Var4, p58Var4.d0(), p58Var4, nhcVar4, z8, z9, l44Var4);
                                }
                            }, 8);
                            return;
                        }
                        l44Var3.b = true;
                        if (p58Var3 != null) {
                            try {
                                p58Var3.s0();
                                p58Var3.finishFragment();
                            } finally {
                            }
                        }
                        nhcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                    }
                });
            }
        };
        if (thcVar != null) {
            shcVar.a((TLMethod) thcVar.a(tL_inputCheckPasswordSRP));
        } else if (zu0Var != null) {
            zu0Var.a(tL_inputCheckPasswordSRP, shcVar);
        }
    }
}
