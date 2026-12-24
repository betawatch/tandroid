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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class qb8 {
    public static void a(final int i, final dqc dqcVar, final sv0 sv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final pb8 pb8Var, final xpc xpcVar, final boolean z, final boolean z2, final b64 b64Var) {
        if (b64Var.a) {
            return;
        }
        final e T = LaunchActivity.T();
        if (T == null || T.getContext() == null) {
            b64Var.f();
            return;
        }
        final Activity parentActivity = T.getParentActivity();
        TLRPC.User f = znc.h(i).f();
        if (parentActivity == null || f == null) {
            b64Var.f();
            return;
        }
        final de deVar = new de(3, null, T.getContext());
        if (z2) {
            deVar.r(250L);
        }
        cqc cqcVar = new cqc() { // from class: lb8
            @Override // cqc
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final b64 b64Var2 = b64Var;
                boolean z3 = b64Var2.a;
                final de deVar2 = deVar;
                if (z3 || tLMethod == null) {
                    deVar2.dismiss();
                    b64Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                tc tcVar = new tc((byte) 0);
                final sv0 sv0Var2 = sv0Var;
                final pb8 pb8Var2 = pb8Var;
                final xpc xpcVar2 = xpcVar;
                final dqc dqcVar2 = dqcVar;
                final Activity activity = parentActivity;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                final e eVar = T;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, tcVar, new vpc() { // from class: mb8
                    @Override // vpc
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                        deVar2.dismiss();
                        final b64 b64Var3 = b64Var2;
                        if (b64Var3.a) {
                            return;
                        }
                        final pb8 pb8Var3 = pb8Var2;
                        final xpc xpcVar3 = xpcVar2;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                        if (tL_error == null) {
                            b64Var3.b = true;
                            if (pb8Var3 != null) {
                                try {
                                    pb8Var3.u0();
                                    pb8Var3.finishFragment();
                                } finally {
                                }
                            }
                            xpcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                        final int i3 = i2;
                        final dqc dqcVar3 = dqcVar2;
                        final sv0 sv0Var3 = sv0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || tL_error.text.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (pb8Var3 != null) {
                                pb8Var3.u0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                            tc tcVar2 = new tc((byte) 0);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(tLMethod_account_getPassword, tcVar2, new vpc() { // from class: nb8
                                @Override // vpc
                                public final void a(Object obj4, Object obj5) {
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    b64 b64Var4 = b64.this;
                                    if (b64Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 == null) {
                                        pb8 pb8Var4 = new pb8(b64Var4);
                                        int i4 = i3;
                                        pb8Var4.setCurrentAccount(i4);
                                        dqc dqcVar4 = dqcVar3;
                                        sv0 sv0Var4 = sv0Var3;
                                        xpc xpcVar4 = xpcVar3;
                                        boolean z8 = z6;
                                        kb8 kb8Var = new kb8(i4, dqcVar4, sv0Var4, pb8Var4, xpcVar4, z8, z7, b64Var4, (byte) 0);
                                        pb8Var4.Z = (byte) 1;
                                        pb8Var4.b0 = kb8Var;
                                        pb8Var4.E = password;
                                        pb8Var4.F = false;
                                        e T2 = LaunchActivity.T();
                                        if (T2 == null || T2.getContext() == null) {
                                            b64Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                T2.presentFragment(pb8Var4);
                                                return;
                                            }
                                            kh0 kh0Var = new kh0();
                                            kh0Var.a = true;
                                            T2.showAsSheet(pb8Var4, kh0Var);
                                            return;
                                        }
                                    }
                                    b64Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = wi6.M0(2131751253, null);
                                    de deVar3 = alertDialog$Builder.a;
                                    deVar3.S = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = p0c.d5;
                                    r1c.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((wi6.a0 ? 5 : 3) | 48);
                                    textView.setText(bm.W2(wi6.M0(2131742238, null)));
                                    linearLayout.addView(textView, o6f.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    r1c.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    r1c.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((wi6.a0 ? 5 : 3) | 48);
                                    textView2.setText(bm.W2(wi6.M0(2131751256, null)));
                                    if (wi6.a0) {
                                        linearLayout2.addView(textView2, o6f.o(-1, -2));
                                        linearLayout2.addView(imageView, o6f.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, o6f.o(-2, -2));
                                        linearLayout2.addView(textView2, o6f.o(-1, -2));
                                    }
                                    LinearLayout k = xu2.k(activity3, 0);
                                    linearLayout.addView(k, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
                                    r1c.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    r1c.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((wi6.a0 ? 5 : 3) | 48);
                                    textView3.setText(bm.W2(wi6.M0(2131751255, null)));
                                    if (wi6.a0) {
                                        k.addView(textView3, o6f.o(-1, -2));
                                        k.addView(imageView2, o6f.r(-2, -2, 5));
                                    } else {
                                        k.addView(imageView2, o6f.o(-2, -2));
                                        k.addView(textView3, o6f.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(wi6.M0(2131751247, null), new i6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        r1c.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        nu9.q(textView4, (wi6.a0 ? 5 : 3) | 48, null, 2131751254);
                                        linearLayout.addView(textView4, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(wi6.M0(2131747424, null), null);
                                    }
                                    pb8 pb8Var5 = pb8Var3;
                                    if (pb8Var5 != null) {
                                        pb8Var5.showDialog(deVar3);
                                    } else {
                                        eVar3.showDialog(deVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(tL_error.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new TLMethod_account_getPassword(), new tc((byte) 0), new vpc() { // from class: ob8
                                @Override // vpc
                                public final void a(Object obj4, Object obj5) {
                                    sv0 sv0Var4;
                                    dqc dqcVar4;
                                    int i4;
                                    pb8 pb8Var4;
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    b64 b64Var4 = b64.this;
                                    if (b64Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 != null) {
                                        b64Var4.f();
                                        return;
                                    }
                                    pb8 pb8Var5 = pb8Var3;
                                    int i5 = i3;
                                    dqc dqcVar5 = dqcVar3;
                                    sv0 sv0Var5 = sv0Var3;
                                    xpc xpcVar4 = xpcVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (pb8Var5 == null) {
                                        pb8Var4 = new pb8(b64Var4);
                                        pb8Var4.setCurrentAccount(i5);
                                        sv0Var4 = sv0Var5;
                                        dqcVar4 = dqcVar5;
                                        i4 = i5;
                                        kb8 kb8Var = new kb8(i4, dqcVar4, sv0Var4, pb8Var4, xpcVar4, z8, z9, b64Var4, (byte) 1);
                                        pb8Var4.Z = (byte) 1;
                                        pb8Var4.b0 = kb8Var;
                                        pb8Var4.y0(new kz6((Object) b64Var4, z8, (Object) pb8Var4, (byte) 10));
                                    } else {
                                        sv0Var4 = sv0Var5;
                                        dqcVar4 = dqcVar5;
                                        i4 = i5;
                                        pb8Var4 = pb8Var5;
                                    }
                                    pb8Var4.E = password;
                                    TwoStepVerificationActivity.f0(password);
                                    qb8.a(i4, dqcVar4, sv0Var4, pb8Var4.e0(), pb8Var4, xpcVar4, z8, z9, b64Var4);
                                }
                            }, 8);
                            return;
                        }
                        b64Var3.b = true;
                        if (pb8Var3 != null) {
                            try {
                                pb8Var3.u0();
                                pb8Var3.finishFragment();
                            } finally {
                            }
                        }
                        xpcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                    }
                });
            }
        };
        if (dqcVar != null) {
            cqcVar.a((TLMethod) dqcVar.a(tL_inputCheckPasswordSRP));
        } else if (sv0Var != null) {
            sv0Var.a(tL_inputCheckPasswordSRP, cqcVar);
        }
    }
}
