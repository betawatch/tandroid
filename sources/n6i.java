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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class n6i {
    public static void a(final int i, final yjf yjfVar, final pv0 pv0Var, final yyb yybVar, final o48 o48Var, final sjf sjfVar, final boolean z, final boolean z2, final s24 s24Var) {
        if (s24Var.b) {
            return;
        }
        final e T = LaunchActivity.T();
        if (T == null || T.getContext() == null) {
            s24Var.f();
            return;
        }
        final Activity parentActivity = T.getParentActivity();
        w8d f = yhf.h(i).f();
        if (parentActivity == null || f == null) {
            s24Var.f();
            return;
        }
        final bf bfVar = new bf(3, null, T.getContext());
        if (z2) {
            bfVar.r(250L);
        }
        xjf xjfVar = new xjf() { // from class: k48
            @Override // xjf
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final s24 s24Var2 = s24Var;
                boolean z3 = s24Var2.b;
                final bf bfVar2 = bfVar;
                if (z3 || tLMethod == null) {
                    bfVar2.dismiss();
                    s24Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                mc mcVar = new mc((byte) 0);
                final pv0 pv0Var2 = pv0Var;
                final o48 o48Var2 = o48Var;
                final yyb yybVar2 = yybVar;
                final sjf sjfVar2 = sjfVar;
                final yjf yjfVar2 = yjfVar;
                final Activity activity = parentActivity;
                final e eVar = T;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, mcVar, new qjf() { // from class: l48
                    @Override // qjf
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final bvb bvbVar = (bvb) obj3;
                        bfVar2.dismiss();
                        final s24 s24Var3 = s24Var2;
                        if (s24Var3.b) {
                            return;
                        }
                        final o48 o48Var3 = o48Var2;
                        final sjf sjfVar3 = sjfVar2;
                        yyb yybVar3 = yybVar2;
                        if (bvbVar == null) {
                            s24Var3.c = true;
                            if (o48Var3 != null) {
                                try {
                                    o48Var3.B0();
                                    o48Var3.finishFragment();
                                } finally {
                                }
                            }
                            sjfVar3.a(tLObject, bvbVar, yybVar3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(bvbVar.text);
                        final int i3 = i2;
                        final yjf yjfVar3 = yjfVar2;
                        final pv0 pv0Var3 = pv0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || bvbVar.text.startsWith("PASSWORD_TOO_FRESH_") || bvbVar.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (o48Var3 != null) {
                                o48Var3.B0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            ywd ywdVar = new ywd();
                            mc mcVar2 = new mc((byte) 0);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(ywdVar, mcVar2, new qjf() { // from class: m48
                                @Override // qjf
                                public final void a(Object obj4, Object obj5) {
                                    oed oedVar = (oed) obj4;
                                    bvb bvbVar2 = (bvb) obj5;
                                    s24 s24Var4 = s24.this;
                                    if (s24Var4.b) {
                                        return;
                                    }
                                    if (bvbVar2 == null) {
                                        o48 o48Var4 = new o48(s24Var4);
                                        int i4 = i3;
                                        o48Var4.setCurrentAccount(i4);
                                        yjf yjfVar4 = yjfVar3;
                                        pv0 pv0Var4 = pv0Var3;
                                        sjf sjfVar4 = sjfVar3;
                                        boolean z8 = z6;
                                        j48 j48Var = new j48(i4, yjfVar4, pv0Var4, o48Var4, sjfVar4, z8, z7, s24Var4, (byte) 0);
                                        o48Var4.c0 = (byte) 1;
                                        o48Var4.e0 = j48Var;
                                        o48Var4.H = oedVar;
                                        o48Var4.I = false;
                                        e T2 = LaunchActivity.T();
                                        if (T2 == null || T2.getContext() == null) {
                                            s24Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                T2.presentFragment(o48Var4);
                                                return;
                                            }
                                            th0 th0Var = new th0();
                                            th0Var.a = true;
                                            T2.showAsSheet(o48Var4, th0Var);
                                            return;
                                        }
                                    }
                                    s24Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = md6.M0(2131751220, null);
                                    bf bfVar3 = alertDialog$Builder.a;
                                    bfVar3.V = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = eve.d5;
                                    fwe.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((md6.a0 ? 5 : 3) | 48);
                                    textView.setText(pm.X2(md6.M0(2131742111, null)));
                                    linearLayout.addView(textView, f2i.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    fwe.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    fwe.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((md6.a0 ? 5 : 3) | 48);
                                    textView2.setText(pm.X2(md6.M0(2131751223, null)));
                                    if (md6.a0) {
                                        linearLayout2.addView(textView2, f2i.o(-1, -2));
                                        linearLayout2.addView(imageView, f2i.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, f2i.o(-2, -2));
                                        linearLayout2.addView(textView2, f2i.o(-1, -2));
                                    }
                                    LinearLayout n = vd4.n(activity3, 0);
                                    linearLayout.addView(n, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
                                    fwe.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    fwe.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((md6.a0 ? 5 : 3) | 48);
                                    textView3.setText(pm.X2(md6.M0(2131751222, null)));
                                    if (md6.a0) {
                                        n.addView(textView3, f2i.o(-1, -2));
                                        n.addView(imageView2, f2i.r(-2, -2, 5));
                                    } else {
                                        n.addView(imageView2, f2i.o(-2, -2));
                                        n.addView(textView3, f2i.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(bvbVar.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(md6.M0(2131751214, null), new j6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        fwe.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        s98.o(textView4, (md6.a0 ? 5 : 3) | 48, null, 2131751221);
                                        linearLayout.addView(textView4, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(md6.M0(2131747363, null), null);
                                    }
                                    o48 o48Var5 = o48Var3;
                                    if (o48Var5 != null) {
                                        o48Var5.showDialog(bfVar3);
                                    } else {
                                        eVar3.showDialog(bfVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(bvbVar.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new ywd(), new mc((byte) 0), new qjf() { // from class: n48
                                @Override // qjf
                                public final void a(Object obj4, Object obj5) {
                                    pv0 pv0Var4;
                                    yjf yjfVar4;
                                    int i4;
                                    o48 o48Var4;
                                    oed oedVar = (oed) obj4;
                                    bvb bvbVar2 = (bvb) obj5;
                                    s24 s24Var4 = s24.this;
                                    if (s24Var4.b) {
                                        return;
                                    }
                                    if (bvbVar2 != null) {
                                        s24Var4.f();
                                        return;
                                    }
                                    o48 o48Var5 = o48Var3;
                                    int i5 = i3;
                                    yjf yjfVar5 = yjfVar3;
                                    pv0 pv0Var5 = pv0Var3;
                                    sjf sjfVar4 = sjfVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (o48Var5 == null) {
                                        o48Var4 = new o48(s24Var4);
                                        o48Var4.setCurrentAccount(i5);
                                        pv0Var4 = pv0Var5;
                                        yjfVar4 = yjfVar5;
                                        i4 = i5;
                                        j48 j48Var = new j48(i4, yjfVar4, pv0Var4, o48Var4, sjfVar4, z8, z9, s24Var4, (byte) 1);
                                        o48Var4.c0 = (byte) 1;
                                        o48Var4.e0 = j48Var;
                                        o48Var4.F0(new pq6((Object) s24Var4, z8, (Object) o48Var4, (byte) 11));
                                    } else {
                                        pv0Var4 = pv0Var5;
                                        yjfVar4 = yjfVar5;
                                        i4 = i5;
                                        o48Var4 = o48Var5;
                                    }
                                    o48Var4.H = oedVar;
                                    TwoStepVerificationActivity.l0(oedVar);
                                    n6i.a(i4, yjfVar4, pv0Var4, o48Var4.k0(), o48Var4, sjfVar4, z8, z9, s24Var4);
                                }
                            }, 8);
                            return;
                        }
                        s24Var3.c = true;
                        if (o48Var3 != null) {
                            try {
                                o48Var3.B0();
                                o48Var3.finishFragment();
                            } finally {
                            }
                        }
                        sjfVar3.a(tLObject, bvbVar, yybVar3);
                    }
                });
            }
        };
        if (yjfVar != null) {
            xjfVar.a((TLMethod) yjfVar.a(yybVar));
        } else if (pv0Var != null) {
            pv0Var.a(yybVar, xjfVar);
        }
    }
}
