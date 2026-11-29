// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_agent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class kc extends pn7 implements kp7 {
    public final nc W1;
    public final tr8 X1;
    public final boolean Y1;
    public final jc Z1;
    public final scc a2;
    public final scc b2;
    public final FrameLayout c2;
    public final FrameLayout d2;
    public final FrameLayout e2;
    public final TextView f2;
    public final iv3 g2;
    public final TextView h2;
    public final FrameLayout i2;
    public final c61 j2;
    public TL_agent.agentProvider k2;
    public boolean l2;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [fc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kc(Activity activity, int i, tr8 tr8Var, wqb wqbVar) {
        super(activity, r8, wqbVar);
        jc jcVar = new jc(activity);
        View[] viewArr = new View[2];
        jcVar.a = viewArr;
        this.Z1 = jcVar;
        this.a = i;
        nc c = nc.c(i);
        this.W1 = c;
        this.k2 = null;
        final byte b = 0;
        this.Y1 = false;
        this.X1 = tr8Var;
        final byte b2 = 1;
        this.Q0 = true;
        this.R0 = true;
        this.c2 = b1(activity, nd6.M0(2131754291, null), null);
        this.d2 = b1(activity, nd6.M0(2131754297, null), new View.OnClickListener(this) { // from class: fc
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                kc kcVar = this.b;
                switch (b3) {
                    case 0:
                        if (!kcVar.l2) {
                            hm.t1(kcVar.g2.d);
                            kcVar.Z1.b(0, true);
                            break;
                        }
                        break;
                    default:
                        kcVar.a1();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(activity);
        this.e2 = frameLayout;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hm.o());
        textView.setTextColor(brb.v0(brb.L6, this.J0));
        textView.setText(nd6.M0(2131754296, null));
        frameLayout.addView(textView, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.f2 = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(brb.v0(brb.p7, this.J0));
        textView2.setText(nd6.M0(2131754294, null));
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, dve.d(-2, -2.0f, (nd6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 0.0f));
        iv3 iv3Var = new iv3(activity, "", true, false, -1, wqbVar);
        this.g2 = iv3Var;
        hv3 hv3Var = iv3Var.d;
        hv3Var.setInputType(655361);
        hv3Var.setTypeface(Typeface.MONOSPACE);
        TextView textView3 = new TextView(activity);
        this.h2 = textView3;
        textView3.setTextSize(1, 17.0f);
        textView3.setTextColor(brb.v0(brb.H6, this.J0));
        textView3.setText(nd6.M0(2131754293, null));
        textView3.setSingleLine();
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity((nd6.a0 ? 5 : 3) | 48);
        textView3.setPadding(hm.L(21.0f), hm.L(15.0f), hm.L(21.0f), hm.L(15.0f));
        textView3.setClickable(false);
        textView3.setFocusable(false);
        iv3Var.addView(textView3, dve.e(-1, -2, 48));
        iv3Var.d(new gc(this, b));
        hv3Var.addTextChangedListener(new ic(this));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.i2 = frameLayout2;
        c61 c61Var = new c61(wqbVar, activity, true);
        c61Var.setRoundRadius(24);
        this.j2 = c61Var;
        c61Var.setOnClickListener(new View.OnClickListener(this) { // from class: fc
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                kc kcVar = this.b;
                switch (b3) {
                    case 0:
                        if (!kcVar.l2) {
                            hm.t1(kcVar.g2.d);
                            kcVar.Z1.b(0, true);
                            break;
                        }
                        break;
                    default:
                        kcVar.a1();
                        break;
                }
            }
        });
        frameLayout2.addView(c61Var, dve.d(-1, 48.0f, op7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
        scc c1 = c1(activity, new kfc(this) { // from class: hc
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // kfc
            public final void a(Object obj, Object obj2) {
                byte b3 = b;
                kc kcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        nc ncVar = kcVar.W1;
                        if (ncVar != null) {
                            ArrayList arrayList2 = ncVar.b;
                            arrayList.add(ebc.m(kcVar.c2));
                            arrayList.add(ebc.u(nd6.M0(2131754273, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = cd.b;
                                ebc K = ebc.K(cd.class);
                                K.d = 1;
                                K.H = agentprovider;
                                K.A = 1;
                                arrayList.add(K);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(ebc.p(6));
                            }
                            arrayList.add(ebc.C(nd6.M0(2131754272, null)));
                            arrayList.add(ebc.D(hm.L(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (kcVar.W1 != null && kcVar.k2 != null) {
                            arrayList.add(ebc.m(kcVar.d2));
                            TL_agent.agentProvider agentprovider2 = kcVar.k2;
                            int i4 = cd.b;
                            ebc K2 = ebc.K(cd.class);
                            K2.d = 0;
                            K2.H = agentprovider2;
                            K2.A = 0;
                            K2.g = false;
                            arrayList.add(K2);
                            arrayList.add(ebc.C(null));
                            arrayList.add(ebc.k(kcVar.e2));
                            arrayList.add(ebc.k(kcVar.g2));
                            if (TextUtils.isEmpty(kcVar.k2.key_url)) {
                                arrayList.add(ebc.C(nd6.M0(2131754295, null).replace("**", "")));
                            } else {
                                arrayList.add(ebc.C(hm.N2(nd6.M0(2131754295, null), -1, 0, new bg2(kcVar, kcVar.k2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(ebc.m(kcVar.i2));
                            break;
                        }
                        break;
                }
            }
        }, new m0(this, (byte) 8));
        this.a2 = c1;
        scc c12 = c1(activity, new kfc(this) { // from class: hc
            public final /* synthetic */ kc b;

            {
                this.b = this;
            }

            @Override // kfc
            public final void a(Object obj, Object obj2) {
                byte b3 = b2;
                kc kcVar = this.b;
                ArrayList arrayList = (ArrayList) obj;
                switch (b3) {
                    case 0:
                        nc ncVar = kcVar.W1;
                        if (ncVar != null) {
                            ArrayList arrayList2 = ncVar.b;
                            arrayList.add(ebc.m(kcVar.c2));
                            arrayList.add(ebc.u(nd6.M0(2131754273, null)));
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TL_agent.agentProvider agentprovider = (TL_agent.agentProvider) arrayList2.get(i2);
                                int i3 = cd.b;
                                ebc K = ebc.K(cd.class);
                                K.d = 1;
                                K.H = agentprovider;
                                K.A = 1;
                                arrayList.add(K);
                            }
                            if (arrayList2.isEmpty()) {
                                arrayList.add(ebc.p(6));
                            }
                            arrayList.add(ebc.C(nd6.M0(2131754272, null)));
                            arrayList.add(ebc.D(hm.L(8.0f)));
                            break;
                        }
                        break;
                    default:
                        if (kcVar.W1 != null && kcVar.k2 != null) {
                            arrayList.add(ebc.m(kcVar.d2));
                            TL_agent.agentProvider agentprovider2 = kcVar.k2;
                            int i4 = cd.b;
                            ebc K2 = ebc.K(cd.class);
                            K2.d = 0;
                            K2.H = agentprovider2;
                            K2.A = 0;
                            K2.g = false;
                            arrayList.add(K2);
                            arrayList.add(ebc.C(null));
                            arrayList.add(ebc.k(kcVar.e2));
                            arrayList.add(ebc.k(kcVar.g2));
                            if (TextUtils.isEmpty(kcVar.k2.key_url)) {
                                arrayList.add(ebc.C(nd6.M0(2131754295, null).replace("**", "")));
                            } else {
                                arrayList.add(ebc.C(hm.N2(nd6.M0(2131754295, null), -1, 0, new bg2(kcVar, kcVar.k2.key_url, (byte) 23), null)));
                            }
                            arrayList.add(ebc.m(kcVar.i2));
                            break;
                        }
                        break;
                }
            }
        }, null);
        this.b2 = c12;
        viewArr[0] = c1;
        viewArr[1] = c12;
        jcVar.addView(c1, dve.e(-1, -2, 48));
        jcVar.addView(c12, dve.e(-1, -2, 48));
        jcVar.a();
        c.g();
        c1.g3.O(false);
    }

    public final void a1() {
        if (this.k2 == null || this.l2) {
            return;
        }
        String trim = this.g2.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        byte b = 1;
        this.l2 = true;
        String M0 = nd6.M0(2131754289, null);
        c61 c61Var = this.j2;
        c61Var.i(M0, true, true);
        c61Var.setLoading(true);
        e1();
        String str = this.k2.id;
        y0 y0Var = new y0(this, str, b);
        nc ncVar = this.W1;
        ncVar.getClass();
        TL_agent.connect connectVar = new TL_agent.connect();
        connectVar.provider = str;
        connectVar.key = trim;
        ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(connectVar, new lc((byte) 0), new wf2(ncVar, y0Var, b));
    }

    public final FrameLayout b1(Activity activity, String str, fc fcVar) {
        FrameLayout frameLayout = new FrameLayout(activity);
        if (fcVar != null) {
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(R.drawable.ic_ab_back);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setColorFilter(new PorterDuffColorFilter(brb.v0(brb.G6, this.J0), PorterDuff.Mode.SRC_IN));
            imageView.setBackground(brb.f0(brb.v0(brb.i6, this.J0), 1, -1));
            imageView.setOnClickListener(fcVar);
            s1f.a(imageView);
            frameLayout.addView(imageView, dve.d(48, 48.0f, (nd6.a0 ? 5 : 3) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
        }
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setTextColor(brb.v0(brb.G6, this.J0));
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        frameLayout.addView(textView, dve.d(-1, -2.0f, 23, fcVar != null ? 60.0f : 22.0f, 0.0f, 22.0f, 0.0f));
        frameLayout.setMinimumHeight(hm.L(56.0f));
        return frameLayout;
    }

    public final scc c1(Activity activity, kfc kfcVar, m0 m0Var) {
        scc sccVar = new scc(activity, this.a, 0, true, kfcVar, m0Var, null, this.J0);
        sccVar.g3.r = false;
        sccVar.t1();
        sccVar.setNestedScrollingEnabled(false);
        sccVar.setOverScrollMode(2);
        sccVar.setItemAnimator(null);
        return sccVar;
    }

    public final void d1(boolean z) {
        um8.s(this.f2.animate(), z ? 1.0f : 0.0f, 220L);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.b4) {
            this.a2.g3.O(false);
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        op7.f(this.a).n(this, op7.b4);
        hm.t1(this.g2.d);
        super.dismiss();
    }

    public final void e1() {
        this.j2.setEnabled((this.l2 || TextUtils.isEmpty(this.g2.getText().toString().trim())) ? false : true);
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        jc jcVar = this.Z1;
        if (!jcVar.b || this.Y1) {
            super.onBackPressed();
        } else {
            if (this.l2) {
                return;
            }
            hm.t1(this.g2.d);
            jcVar.b(0, true);
        }
    }

    @Override // pn7, my0, android.app.Dialog
    public final void show() {
        super.show();
        op7.f(this.a).b(this, op7.b4);
    }
}
