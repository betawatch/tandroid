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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class q38 {
    public static void a(final int i, final sfc sfcVar, final nv0 nv0Var, final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, final p38 p38Var, final mfc mfcVar, final boolean z, final boolean z2, final h44 h44Var) {
        if (h44Var.a) {
            return;
        }
        final e S = LaunchActivity.S();
        if (S == null || S.getContext() == null) {
            h44Var.f();
            return;
        }
        final Activity parentActivity = S.getParentActivity();
        TLRPC.User f = aec.h(i).f();
        if (parentActivity == null || f == null) {
            h44Var.f();
            return;
        }
        final ie ieVar = new ie(3, null, S.getContext());
        if (z2) {
            ieVar.q(250L);
        }
        rfc rfcVar = new rfc() { // from class: l38
            @Override // rfc
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final h44 h44Var2 = h44Var;
                boolean z3 = h44Var2.a;
                final ie ieVar2 = ieVar;
                if (z3 || tLMethod == null) {
                    ieVar2.dismiss();
                    h44Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                lc lcVar = new lc((byte) 0);
                final nv0 nv0Var2 = nv0Var;
                final p38 p38Var2 = p38Var;
                final mfc mfcVar2 = mfcVar;
                final sfc sfcVar2 = sfcVar;
                final Activity activity = parentActivity;
                final TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                final e eVar = S;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, lcVar, new kfc() { // from class: m38
                    @Override // kfc
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                        ieVar2.dismiss();
                        final h44 h44Var3 = h44Var2;
                        if (h44Var3.a) {
                            return;
                        }
                        final p38 p38Var3 = p38Var2;
                        final mfc mfcVar3 = mfcVar2;
                        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP3 = tL_inputCheckPasswordSRP2;
                        if (tL_error == null) {
                            h44Var3.b = true;
                            if (p38Var3 != null) {
                                try {
                                    p38Var3.t0();
                                    p38Var3.finishFragment();
                                } finally {
                                }
                            }
                            mfcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                        final int i3 = i2;
                        final sfc sfcVar3 = sfcVar2;
                        final nv0 nv0Var3 = nv0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || tL_error.text.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (p38Var3 != null) {
                                p38Var3.t0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            TL_account.getPassword getpassword = new TL_account.getPassword();
                            lc lcVar2 = new lc((byte) 0);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(getpassword, lcVar2, new kfc() { // from class: n38
                                @Override // kfc
                                public final void a(Object obj4, Object obj5) {
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    h44 h44Var4 = h44.this;
                                    if (h44Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 == null) {
                                        p38 p38Var4 = new p38(h44Var4);
                                        int i4 = i3;
                                        p38Var4.setCurrentAccount(i4);
                                        sfc sfcVar4 = sfcVar3;
                                        nv0 nv0Var4 = nv0Var3;
                                        mfc mfcVar4 = mfcVar3;
                                        boolean z8 = z6;
                                        k38 k38Var = new k38(i4, sfcVar4, nv0Var4, p38Var4, mfcVar4, z8, z7, h44Var4, (byte) 0);
                                        p38Var4.a0 = (byte) 1;
                                        p38Var4.c0 = k38Var;
                                        p38Var4.J = password;
                                        p38Var4.K = false;
                                        e S2 = LaunchActivity.S();
                                        if (S2 == null || S2.getContext() == null) {
                                            h44Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                S2.presentFragment(p38Var4);
                                                return;
                                            }
                                            ch0 ch0Var = new ch0();
                                            ch0Var.a = true;
                                            S2.showAsSheet(p38Var4, ch0Var);
                                            return;
                                        }
                                    }
                                    h44Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = nd6.M0(2131751230, null);
                                    ie ieVar3 = alertDialog$Builder.a;
                                    ieVar3.S = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(hm.L(24.0f), hm.L(2.0f), hm.L(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = brb.j5;
                                    asb.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((nd6.a0 ? 5 : 3) | 48);
                                    textView.setText(hm.S2(nd6.M0(2131742463, null)));
                                    linearLayout.addView(textView, dve.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    asb.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    asb.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((nd6.a0 ? 5 : 3) | 48);
                                    textView2.setText(hm.S2(nd6.M0(2131751233, null)));
                                    if (nd6.a0) {
                                        linearLayout2.addView(textView2, dve.o(-1, -2));
                                        linearLayout2.addView(imageView, dve.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, dve.o(-2, -2));
                                        linearLayout2.addView(textView2, dve.o(-1, -2));
                                    }
                                    LinearLayout m = ht2.m(activity3, 0);
                                    linearLayout.addView(m, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
                                    asb.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    asb.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((nd6.a0 ? 5 : 3) | 48);
                                    textView3.setText(hm.S2(nd6.M0(2131751232, null)));
                                    if (nd6.a0) {
                                        m.addView(textView3, dve.o(-1, -2));
                                        m.addView(imageView2, dve.r(-2, -2, 5));
                                    } else {
                                        m.addView(imageView2, dve.o(-2, -2));
                                        m.addView(textView3, dve.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(nd6.M0(2131751224, null), new h6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        asb.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        mk9.q(textView4, (nd6.a0 ? 5 : 3) | 48, null, 2131751231);
                                        linearLayout.addView(textView4, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(nd6.M0(2131747526, null), null);
                                    }
                                    p38 p38Var5 = p38Var3;
                                    if (p38Var5 != null) {
                                        p38Var5.showDialog(ieVar3);
                                    } else {
                                        eVar3.showDialog(ieVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(tL_error.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new TL_account.getPassword(), new lc((byte) 0), new kfc() { // from class: o38
                                @Override // kfc
                                public final void a(Object obj4, Object obj5) {
                                    nv0 nv0Var4;
                                    sfc sfcVar4;
                                    int i4;
                                    p38 p38Var4;
                                    TL_account.Password password = (TL_account.Password) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    h44 h44Var4 = h44.this;
                                    if (h44Var4.a) {
                                        return;
                                    }
                                    if (tL_error2 != null) {
                                        h44Var4.f();
                                        return;
                                    }
                                    p38 p38Var5 = p38Var3;
                                    int i5 = i3;
                                    sfc sfcVar5 = sfcVar3;
                                    nv0 nv0Var5 = nv0Var3;
                                    mfc mfcVar4 = mfcVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (p38Var5 == null) {
                                        p38Var4 = new p38(h44Var4);
                                        p38Var4.setCurrentAccount(i5);
                                        nv0Var4 = nv0Var5;
                                        sfcVar4 = sfcVar5;
                                        i4 = i5;
                                        k38 k38Var = new k38(i4, sfcVar4, nv0Var4, p38Var4, mfcVar4, z8, z9, h44Var4, (byte) 1);
                                        p38Var4.a0 = (byte) 1;
                                        p38Var4.c0 = k38Var;
                                        p38Var4.x0(new tt6((Object) h44Var4, z8, (Object) p38Var4, (byte) 10));
                                    } else {
                                        nv0Var4 = nv0Var5;
                                        sfcVar4 = sfcVar5;
                                        i4 = i5;
                                        p38Var4 = p38Var5;
                                    }
                                    p38Var4.J = password;
                                    TwoStepVerificationActivity.f0(password);
                                    q38.a(i4, sfcVar4, nv0Var4, p38Var4.e0(), p38Var4, mfcVar4, z8, z9, h44Var4);
                                }
                            }, 8);
                            return;
                        }
                        h44Var3.b = true;
                        if (p38Var3 != null) {
                            try {
                                p38Var3.t0();
                                p38Var3.finishFragment();
                            } finally {
                            }
                        }
                        mfcVar3.a(tLObject, tL_error, tL_inputCheckPasswordSRP3);
                    }
                });
            }
        };
        if (sfcVar != null) {
            rfcVar.a((TLMethod) sfcVar.a(tL_inputCheckPasswordSRP));
        } else if (nv0Var != null) {
            nv0Var.a(tL_inputCheckPasswordSRP, rfcVar);
        }
    }
}
