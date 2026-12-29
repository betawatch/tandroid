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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class tb8 {
    public static void a(final int i, final vbf vbfVar, final ew0 ew0Var, final p5c p5cVar, final sb8 sb8Var, final pbf pbfVar, final boolean z, final boolean z2, final i64 i64Var) {
        if (i64Var.b) {
            return;
        }
        final e T = LaunchActivity.T();
        if (T == null || T.getContext() == null) {
            i64Var.f();
            return;
        }
        final Activity parentActivity = T.getParentActivity();
        k2d f = t9f.h(i).f();
        if (parentActivity == null || f == null) {
            i64Var.f();
            return;
        }
        final ze zeVar = new ze(3, null, T.getContext());
        if (z2) {
            zeVar.r(250L);
        }
        ubf ubfVar = new ubf() { // from class: ob8
            @Override // ubf
            public final void a(Object obj) {
                TLMethod tLMethod = (TLMethod) obj;
                final i64 i64Var2 = i64Var;
                boolean z3 = i64Var2.b;
                final ze zeVar2 = zeVar;
                if (z3 || tLMethod == null) {
                    zeVar2.dismiss();
                    i64Var2.f();
                    return;
                }
                final int i2 = i;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                lc lcVar = new lc((byte) 0);
                final ew0 ew0Var2 = ew0Var;
                final sb8 sb8Var2 = sb8Var;
                final p5c p5cVar2 = p5cVar;
                final pbf pbfVar2 = pbfVar;
                final vbf vbfVar2 = vbfVar;
                final Activity activity = parentActivity;
                final e eVar = T;
                final boolean z4 = z;
                final boolean z5 = z2;
                connectionsManager.sendRequestTyped(tLMethod, lcVar, new nbf() { // from class: pb8
                    @Override // nbf
                    public final void a(Object obj2, Object obj3) {
                        TLObject tLObject = (TLObject) obj2;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                        zeVar2.dismiss();
                        final i64 i64Var3 = i64Var2;
                        if (i64Var3.b) {
                            return;
                        }
                        final sb8 sb8Var3 = sb8Var2;
                        final pbf pbfVar3 = pbfVar2;
                        p5c p5cVar3 = p5cVar2;
                        if (tL_error == null) {
                            i64Var3.c = true;
                            if (sb8Var3 != null) {
                                try {
                                    sb8Var3.B0();
                                    sb8Var3.finishFragment();
                                } finally {
                                }
                            }
                            pbfVar3.a(tLObject, tL_error, p5cVar3);
                            return;
                        }
                        boolean equals = "PASSWORD_MISSING".equals(tL_error.text);
                        final int i3 = i2;
                        final vbf vbfVar3 = vbfVar2;
                        final ew0 ew0Var3 = ew0Var2;
                        final boolean z6 = z4;
                        final boolean z7 = z5;
                        if (equals || tL_error.text.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if (sb8Var3 != null) {
                                sb8Var3.B0();
                            }
                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(i3);
                            rnd rndVar = new rnd();
                            lc lcVar2 = new lc((byte) 0);
                            final Activity activity2 = activity;
                            final e eVar2 = eVar;
                            connectionsManager2.sendRequestTyped(rndVar, lcVar2, new nbf() { // from class: qb8
                                @Override // nbf
                                public final void a(Object obj4, Object obj5) {
                                    j6d j6dVar = (j6d) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    i64 i64Var4 = i64.this;
                                    if (i64Var4.b) {
                                        return;
                                    }
                                    if (tL_error2 == null) {
                                        sb8 sb8Var4 = new sb8(i64Var4);
                                        int i4 = i3;
                                        sb8Var4.setCurrentAccount(i4);
                                        vbf vbfVar4 = vbfVar3;
                                        ew0 ew0Var4 = ew0Var3;
                                        pbf pbfVar4 = pbfVar3;
                                        boolean z8 = z6;
                                        nb8 nb8Var = new nb8(i4, vbfVar4, ew0Var4, sb8Var4, pbfVar4, z8, z7, i64Var4, (byte) 1);
                                        sb8Var4.c0 = (byte) 1;
                                        sb8Var4.e0 = nb8Var;
                                        sb8Var4.H = j6dVar;
                                        sb8Var4.I = false;
                                        e T2 = LaunchActivity.T();
                                        if (T2 == null || T2.getContext() == null) {
                                            i64Var4.f();
                                            return;
                                        } else {
                                            if (!z8) {
                                                T2.presentFragment(sb8Var4);
                                                return;
                                            }
                                            ai0 ai0Var = new ai0();
                                            ai0Var.a = true;
                                            T2.showAsSheet(sb8Var4, ai0Var);
                                            return;
                                        }
                                    }
                                    i64Var4.f();
                                    Activity activity3 = activity2;
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity3);
                                    String M0 = fj6.M0(2131751220, null);
                                    ze zeVar3 = alertDialog$Builder.a;
                                    zeVar3.V = M0;
                                    LinearLayout linearLayout = new LinearLayout(activity3);
                                    linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                                    linearLayout.setOrientation(1);
                                    alertDialog$Builder.n(linearLayout);
                                    TextView textView = new TextView(activity3);
                                    int i5 = yle.d5;
                                    ane.X(textView, i5, null);
                                    textView.setTextSize(1, 16.0f);
                                    textView.setGravity((fj6.a0 ? 5 : 3) | 48);
                                    textView.setText(nm.X2(fj6.M0(2131742175, null)));
                                    linearLayout.addView(textView, euh.o(-1, -2));
                                    LinearLayout linearLayout2 = new LinearLayout(activity3);
                                    linearLayout2.setOrientation(0);
                                    linearLayout.addView(linearLayout2, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView = new ImageView(activity3);
                                    imageView.setImageResource(R.drawable.list_circle);
                                    imageView.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    ane.s(imageView, i5, null, mode);
                                    TextView textView2 = new TextView(activity3);
                                    ane.X(textView2, i5, null);
                                    textView2.setTextSize(1, 16.0f);
                                    textView2.setGravity((fj6.a0 ? 5 : 3) | 48);
                                    textView2.setText(nm.X2(fj6.M0(2131751223, null)));
                                    if (fj6.a0) {
                                        linearLayout2.addView(textView2, euh.o(-1, -2));
                                        linearLayout2.addView(imageView, euh.r(-2, -2, 5));
                                    } else {
                                        linearLayout2.addView(imageView, euh.o(-2, -2));
                                        linearLayout2.addView(textView2, euh.o(-1, -2));
                                    }
                                    LinearLayout m = sh4.m(activity3, 0);
                                    linearLayout.addView(m, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                    ImageView imageView2 = new ImageView(activity3);
                                    imageView2.setImageResource(R.drawable.list_circle);
                                    imageView2.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
                                    ane.s(imageView2, i5, null, mode);
                                    TextView textView3 = new TextView(activity3);
                                    ane.X(textView3, i5, null);
                                    textView3.setTextSize(1, 16.0f);
                                    textView3.setGravity((fj6.a0 ? 5 : 3) | 48);
                                    textView3.setText(nm.X2(fj6.M0(2131751222, null)));
                                    if (fj6.a0) {
                                        m.addView(textView3, euh.o(-1, -2));
                                        m.addView(imageView2, euh.r(-2, -2, 5));
                                    } else {
                                        m.addView(imageView2, euh.o(-2, -2));
                                        m.addView(textView3, euh.o(-1, -2));
                                    }
                                    boolean equals2 = "PASSWORD_MISSING".equals(tL_error.text);
                                    e eVar3 = eVar2;
                                    if (equals2) {
                                        alertDialog$Builder.j(fj6.M0(2131751214, null), new h6(eVar3, (byte) 5));
                                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                    } else {
                                        TextView textView4 = new TextView(activity3);
                                        ane.X(textView4, i5, null);
                                        textView4.setTextSize(1, 16.0f);
                                        y69.p(textView4, (fj6.a0 ? 5 : 3) | 48, null, 2131751221);
                                        linearLayout.addView(textView4, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                        alertDialog$Builder.g(fj6.M0(2131747363, null), null);
                                    }
                                    sb8 sb8Var5 = sb8Var3;
                                    if (sb8Var5 != null) {
                                        sb8Var5.showDialog(zeVar3);
                                    } else {
                                        eVar3.showDialog(zeVar3);
                                    }
                                }
                            }, 8);
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(tL_error.text)) {
                            ConnectionsManager.getInstance(i3).sendRequestTyped(new rnd(), new lc((byte) 0), new nbf() { // from class: rb8
                                @Override // nbf
                                public final void a(Object obj4, Object obj5) {
                                    ew0 ew0Var4;
                                    vbf vbfVar4;
                                    int i4;
                                    sb8 sb8Var4;
                                    j6d j6dVar = (j6d) obj4;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                                    i64 i64Var4 = i64.this;
                                    if (i64Var4.b) {
                                        return;
                                    }
                                    if (tL_error2 != null) {
                                        i64Var4.f();
                                        return;
                                    }
                                    sb8 sb8Var5 = sb8Var3;
                                    int i5 = i3;
                                    vbf vbfVar5 = vbfVar3;
                                    ew0 ew0Var5 = ew0Var3;
                                    pbf pbfVar4 = pbfVar3;
                                    boolean z8 = z6;
                                    boolean z9 = z7;
                                    if (sb8Var5 == null) {
                                        sb8Var4 = new sb8(i64Var4);
                                        sb8Var4.setCurrentAccount(i5);
                                        ew0Var4 = ew0Var5;
                                        vbfVar4 = vbfVar5;
                                        i4 = i5;
                                        nb8 nb8Var = new nb8(i4, vbfVar4, ew0Var4, sb8Var4, pbfVar4, z8, z9, i64Var4, (byte) 0);
                                        sb8Var4.c0 = (byte) 1;
                                        sb8Var4.e0 = nb8Var;
                                        sb8Var4.F0(new kz6((Object) i64Var4, z8, (Object) sb8Var4, (byte) 11));
                                    } else {
                                        ew0Var4 = ew0Var5;
                                        vbfVar4 = vbfVar5;
                                        i4 = i5;
                                        sb8Var4 = sb8Var5;
                                    }
                                    sb8Var4.H = j6dVar;
                                    TwoStepVerificationActivity.n0(j6dVar);
                                    tb8.a(i4, vbfVar4, ew0Var4, sb8Var4.m0(), sb8Var4, pbfVar4, z8, z9, i64Var4);
                                }
                            }, 8);
                            return;
                        }
                        i64Var3.c = true;
                        if (sb8Var3 != null) {
                            try {
                                sb8Var3.B0();
                                sb8Var3.finishFragment();
                            } finally {
                            }
                        }
                        pbfVar3.a(tLObject, tL_error, p5cVar3);
                    }
                });
            }
        };
        if (vbfVar != null) {
            ubfVar.a((TLMethod) vbfVar.a(p5cVar));
        } else if (ew0Var != null) {
            ew0Var.a(p5cVar, ubfVar);
        }
    }
}
