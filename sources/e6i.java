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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class e6i {
    public static void a(final int i, final zjf zjfVar, final tv0 tv0Var, final t0c t0cVar, final d78 d78Var, final tjf tjfVar, final boolean z, final boolean z2, final k44 k44Var) {
        if (k44Var.b) {
            return;
        }
        final e T = LaunchActivity.T();
        if (T == null || T.getContext() == null) {
            k44Var.f();
            return;
        }
        final Activity parentActivity = T.getParentActivity();
        s8d f = zhf.h(i).f();
        if (parentActivity == null || f == null) {
            k44Var.f();
            return;
        }
        final bf bfVar = new bf(3, null, T.getContext());
        if (z2) {
            bfVar.r(250L);
        }
        yjf yjfVar = new yjf() { // from class: z68
            @Override // yjf
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final k44 k44Var2 = k44Var;
                boolean z3 = k44Var2.b;
                final bf bfVar2 = bfVar;
                if (z3 || tLMethod == null) {
                    bfVar2.dismiss();
                    k44Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                mc mcVar = new mc((byte) 0);
                final tv0 tv0Var2 = tv0Var;
                final d78 d78Var2 = d78Var;
                final t0c t0cVar2 = t0cVar;
                final tjf tjfVar2 = tjfVar;
                final zjf zjfVar2 = zjfVar;
                final Activity activity = parentActivity;
                final e eVar = T;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, mcVar, new rjf() { // from class: a78
                    @Override // rjf
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final jxb jxbVar = (jxb) obj3;
                        bfVar2.dismiss();
                        final k44 k44Var3 = k44Var2;
                        if (k44Var3.b) {
                            return;
                        }
                        final d78 d78Var3 = d78Var2;
                        final tjf tjfVar3 = tjfVar2;
                        t0c t0cVar3 = t0cVar2;
                        if (jxbVar == null) {
                            k44Var3.c = true;
                            if (d78Var3 != null) {
                                try {
                                    d78Var3.A0();
                                    d78Var3.finishFragment();
                                } finally {
                                }
                            }
                            tjfVar3.a(tLObject, jxbVar, t0cVar3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(jxbVar.text);
                        final int i3 = i2;
                        final zjf zjfVar3 = zjfVar2;
                        final tv0 tv0Var3 = tv0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || jxbVar.text.startsWith("PASSWORD_TOO_FRESH_") || jxbVar.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (d78Var3 != null) {
                                d78Var3.A0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            twd twdVar = new twd();
                            mc mcVar2 = new mc((byte) 0);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(twdVar, mcVar2, new rjf() { // from class: b78
                                @Override // rjf
                                public final void a(Object obj4, Object obj5) {
                                    led ledVar = (led) obj4;
                                    jxb jxbVar2 = (jxb) obj5;
                                    k44 k44Var4 = k44.this;
                                    if (k44Var4.b) {
                                        return;
                                    }
                                    if (jxbVar2 == null) {
                                        d78 d78Var4 = new d78(k44Var4);
                                        int i4 = i3;
                                        d78Var4.setCurrentAccount(i4);
                                        zjf zjfVar4 = zjfVar3;
                                        tv0 tv0Var4 = tv0Var3;
                                        tjf tjfVar4 = tjfVar3;
                                        boolean z8 = z6;
                                        y68 y68Var = new y68(i4, zjfVar4, tv0Var4, d78Var4, tjfVar4, z8, z7, k44Var4, (byte) 0);
                                        d78Var4.c0 = (byte) 1;
                                        d78Var4.e0 = y68Var;
                                        d78Var4.H = ledVar;
                                        d78Var4.I = false;
                                        e T2 = LaunchActivity.T();
                                        if (T2 == null || T2.getContext() == null) {
                                            k44Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                T2.presentFragment(d78Var4);
                                                return;
                                            }
                                            uh0 uh0Var = new uh0();
                                            uh0Var.a = true;
                                            T2.showAsSheet(d78Var4, uh0Var);
                                            return;
                                        }
                                    }
                                    k44Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = rf6.M0(2131751220, null);
                                    bf bfVar3 = alertDialog$Builder.a;
                                    bfVar3.V = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = ave.d5;
                                    bwe.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((rf6.a0 ? 5 : 3) | 48);
                                    textView.setText(pm.X2(rf6.M0(2131742173, null)));
                                    linearLayout.addView(textView, g2i.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(rf6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), rf6.a0 ? 0 : pm.M(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    bwe.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    bwe.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((rf6.a0 ? 5 : 3) | 48);
                                    textView2.setText(pm.X2(rf6.M0(2131751223, null)));
                                    if (rf6.a0) {
                                        linearLayout2.addView(textView2, g2i.o(-1, -2));
                                        linearLayout2.addView(imageView, g2i.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, g2i.o(-2, -2));
                                        linearLayout2.addView(textView2, g2i.o(-1, -2));
                                    }
                                    LinearLayout n = of4.n(activity3, 0);
                                    linearLayout.addView(n, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(rf6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), rf6.a0 ? 0 : pm.M(11.0f), 0);
                                    bwe.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    bwe.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((rf6.a0 ? 5 : 3) | 48);
                                    textView3.setText(pm.X2(rf6.M0(2131751222, null)));
                                    if (rf6.a0) {
                                        n.addView(textView3, g2i.o(-1, -2));
                                        n.addView(imageView2, g2i.r(-2, -2, 5));
                                    } else {
                                        n.addView(imageView2, g2i.o(-2, -2));
                                        n.addView(textView3, g2i.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(jxbVar.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(rf6.M0(2131751214, null), new j6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        bwe.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        dd8.o(textView4, (rf6.a0 ? 5 : 3) | 48, null, 2131751221);
                                        linearLayout.addView(textView4, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(rf6.M0(2131747363, null), null);
                                    }
                                    d78 d78Var5 = d78Var3;
                                    if (d78Var5 != null) {
                                        d78Var5.showDialog(bfVar3);
                                    } else {
                                        eVar3.showDialog(bfVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(jxbVar.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new twd(), new mc((byte) 0), new rjf() { // from class: c78
                                @Override // rjf
                                public final void a(Object obj4, Object obj5) {
                                    tv0 tv0Var4;
                                    zjf zjfVar4;
                                    int i4;
                                    d78 d78Var4;
                                    led ledVar = (led) obj4;
                                    jxb jxbVar2 = (jxb) obj5;
                                    k44 k44Var4 = k44.this;
                                    if (k44Var4.b) {
                                        return;
                                    }
                                    if (jxbVar2 != null) {
                                        k44Var4.f();
                                        return;
                                    }
                                    d78 d78Var5 = d78Var3;
                                    int i5 = i3;
                                    zjf zjfVar5 = zjfVar3;
                                    tv0 tv0Var5 = tv0Var3;
                                    tjf tjfVar4 = tjfVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (d78Var5 == null) {
                                        d78Var4 = new d78(k44Var4);
                                        d78Var4.setCurrentAccount(i5);
                                        tv0Var4 = tv0Var5;
                                        zjfVar4 = zjfVar5;
                                        i4 = i5;
                                        y68 y68Var = new y68(i4, zjfVar4, tv0Var4, d78Var4, tjfVar4, z8, z9, k44Var4, (byte) 1);
                                        d78Var4.c0 = (byte) 1;
                                        d78Var4.e0 = y68Var;
                                        d78Var4.E0(new pv6((Object) k44Var4, z8, (Object) d78Var4, (byte) 11));
                                    } else {
                                        tv0Var4 = tv0Var5;
                                        zjfVar4 = zjfVar5;
                                        i4 = i5;
                                        d78Var4 = d78Var5;
                                    }
                                    d78Var4.H = ledVar;
                                    TwoStepVerificationActivity.m0(ledVar);
                                    e6i.a(i4, zjfVar4, tv0Var4, d78Var4.l0(), d78Var4, tjfVar4, z8, z9, k44Var4);
                                }
                            }, 8);
                            return;
                        }
                        k44Var3.c = true;
                        if (d78Var3 != null) {
                            try {
                                d78Var3.A0();
                                d78Var3.finishFragment();
                            } finally {
                            }
                        }
                        tjfVar3.a(tLObject, jxbVar, t0cVar3);
                    }
                });
            }
        };
        if (zjfVar != null) {
            yjfVar.a((TLMethod) zjfVar.a(t0cVar));
        } else if (tv0Var != null) {
            tv0Var.a(t0cVar, yjfVar);
        }
    }
}
