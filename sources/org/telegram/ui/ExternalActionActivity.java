package org.telegram.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ExternalActionActivity extends Activity implements bo5 {
    public boolean a;
    public g58 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public cqa e;
    public ft3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public bt3 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList H = new ArrayList();

    @Override // bo5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (pm.S1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || !(pm.r2(true) || oia.A)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        zhf.h(i).u(false);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (c(intent, z, z2, z3, i, i2)) {
            if (!"org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
                if (pm.S1()) {
                    if (this.d.getFragmentStack().isEmpty()) {
                        this.d.b(-1, new h81());
                    }
                } else if (this.c.getFragmentStack().isEmpty()) {
                    this.c.b(-1, new h81());
                }
                if (!pm.S1()) {
                    this.e.setVisibility(8);
                }
                this.c.e0();
                if (pm.S1()) {
                    this.d.e0();
                }
                intent.setAction(null);
                return;
            }
            if (i2 == 0) {
                int c = zhf.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    tl6 tl6Var = new tl6();
                    if (pm.S1()) {
                        this.d.b(-1, tl6Var);
                    } else {
                        this.c.b(-1, tl6Var);
                    }
                    if (!pm.S1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (pm.S1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = rf6.M0(R.string.AppName, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131746737, null);
                    c50.v(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
                if (c >= 2) {
                    bf i3 = sk.i(this, new ok() { // from class: p94
                        @Override // ok
                        public final void a(int i4) {
                            int i5;
                            ExternalActionActivity externalActionActivity = ExternalActionActivity.this;
                            int i6 = i;
                            Intent intent2 = intent;
                            boolean z4 = z;
                            boolean z5 = z2;
                            boolean z6 = z3;
                            ArrayList arrayList = ExternalActionActivity.y;
                            if (i4 != i6 && i4 != (i5 = zhf.w0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                zhf.w0 = i4;
                                zhf.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(zhf.w0).setAppPaused(false, false);
                                }
                            }
                            externalActionActivity.d(intent2, z4, z5, z6, i4, 1);
                        }
                    });
                    i3.show();
                    i3.setCanceledOnTouchOutside(false);
                    i3.setOnDismissListener(new n1(this, (byte) 20));
                    return;
                }
            }
            long longExtra = intent.getLongExtra("bot_id", intent.getIntExtra("bot_id", 0));
            String stringExtra = intent.getStringExtra("nonce");
            String stringExtra2 = intent.getStringExtra("payload");
            iwd iwdVar = new iwd();
            iwdVar.bot_id = longExtra;
            iwdVar.scope = intent.getStringExtra("scope");
            iwdVar.public_key = intent.getStringExtra("public_key");
            if (longExtra == 0 || ((TextUtils.isEmpty(stringExtra2) && TextUtils.isEmpty(stringExtra)) || TextUtils.isEmpty(iwdVar.scope) || TextUtils.isEmpty(iwdVar.public_key))) {
                finish();
                return;
            }
            int[] iArr = {0};
            bf bfVar2 = new bf(3, null, this);
            bfVar2.setOnCancelListener(new q94((byte) 0, i, iArr));
            bfVar2.show();
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(iwdVar, new aa1(this, iArr, i, bfVar2, iwdVar, stringExtra2, stringExtra, (byte) 1), 10);
        }
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (!pm.S1() || (actionBarLayout = this.d) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
        Point point = pm.q;
        layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
        int i = pm.m;
        layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
        this.d.getView().setLayoutParams(layoutParams);
        if (pm.R1() && getResources().getConfiguration().orientation != 2) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.c.getView().setLayoutParams(layoutParams2);
            return;
        }
        int i2 = (point.x / 100) * 35;
        if (i2 < pm.M(320.0f)) {
            i2 = pm.M(320.0f);
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
        layoutParams3.width = i2;
        layoutParams3.height = -1;
        this.c.getView().setLayoutParams(layoutParams3);
        if (pm.R1() && this.c.getFragmentStack().size() == 2) {
            ((org.telegram.ui.ActionBar.e) this.c.getFragmentStack().get(1)).onPause();
            this.c.getFragmentStack().remove(1);
            this.c.e0();
        }
    }

    public final void g() {
        if (this.a) {
            return;
        }
        bt3 bt3Var = this.x;
        if (bt3Var != null) {
            pm.r(bt3Var);
            this.x = null;
        }
        this.a = true;
    }

    @Override // bo5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    public final void i() {
        if (this.b == null) {
            return;
        }
        oia.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
            PhotoViewer.q0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        oia.A = true;
        this.b.setDelegate(new et3(this, (byte) 18));
    }

    @Override // bo5
    public final boolean j() {
        return false;
    }

    @Override // bo5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (pm.S1()) {
            if (actionBarLayout == this.c && actionBarLayout.getFragmentStack().size() <= 1) {
                g();
                finish();
                return false;
            }
            if (actionBarLayout == this.d && this.c.getFragmentStack().isEmpty() && this.d.getFragmentStack().size() == 1) {
                g();
                finish();
                return false;
            }
        } else if (actionBarLayout.getFragmentStack().size() <= 1) {
            g();
            finish();
            return false;
        }
        return true;
    }

    @Override // bo5
    public final boolean l(ActionBarLayout actionBarLayout, co5 co5Var) {
        org.telegram.ui.ActionBar.e eVar = co5Var.a;
        return true;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ActionBarLayout actionBarLayout;
        if (this.b.getVisibility() == 0) {
            finish();
            return;
        }
        if (PhotoViewer.q0().W0()) {
            PhotoViewer.q0().A(true, false);
            return;
        }
        if (!pm.S1() || (actionBarLayout = this.d) == null) {
            this.c.F();
        } else if (actionBarLayout.getView().getVisibility() == 0) {
            this.d.F();
        } else {
            this.c.F();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ActionBarLayout actionBarLayout;
        pm.v(this, configuration);
        pm.w3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!pm.S1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new ir(this, (byte) 3));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!oia.q.isEmpty() && !oia.y) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                pm.j2();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!oia.q.isEmpty() && oia.v) {
            oia.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = pm.a;
        ave.Q(this);
        ave.H(this, false);
        this.c = new ActionBarLayout(this, false);
        ft3 ft3Var = new ft3(this);
        this.f = ft3Var;
        setContentView(ft3Var, new ViewGroup.LayoutParams(-1, -1));
        if (pm.S1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            pt0 pt0Var = new pt0(this, null, (byte) 1);
            this.e = pt0Var;
            pt0Var.setOccupyStatusBar(false);
            this.e.O(ave.q0());
            relativeLayout.addView(this.e, g2i.w(-1, -1));
            relativeLayout.addView(this.c.getView(), g2i.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, g2i.w(-1, -1));
            frameLayout.setOnTouchListener(new d7(this, (byte) 5));
            frameLayout.setOnClickListener(new u20((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(R.drawable.boxshadow);
            relativeLayout.addView(this.d.getView(), g2i.w(530, pm.R1() ? 528 : 700));
            this.d.setFragmentStack(H);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, g2i.c(-1.0f, -1));
            pt0 pt0Var2 = new pt0(this, null, (byte) 2);
            this.e = pt0Var2;
            pt0Var2.setOccupyStatusBar(false);
            this.e.O(ave.q0());
            relativeLayout2.addView(this.e, g2i.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), g2i.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        g58 g58Var = new g58(this);
        this.b = g58Var;
        this.f.addView(g58Var, g2i.c(-1.0f, -1));
        ws7.e().k(ws7.t4, this);
        this.c.Z();
        ActionBarLayout actionBarLayout2 = this.d;
        if (actionBarLayout2 != null) {
            actionBarLayout2.Z();
        }
        d(getIntent(), false, bundle != null, false, zhf.w0, 0);
        f();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        g();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        ActionBarLayout actionBarLayout;
        super.onLowMemory();
        this.c.K();
        if (!pm.S1() || (actionBarLayout = this.d) == null) {
            return;
        }
        actionBarLayout.K();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, zhf.w0, 0);
    }

    @Override // android.app.Activity
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.M();
        if (pm.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.M();
        }
        org.telegram.messenger.a.H = true;
        bt3 bt3Var = this.x;
        if (bt3Var != null) {
            pm.r(bt3Var);
            this.x = null;
        }
        if (oia.q.isEmpty()) {
            oia.z = 0;
        } else {
            oia.z = (int) (SystemClock.elapsedRealtime() / 1000);
            bt3 bt3Var2 = new bt3(this, (byte) 5);
            this.x = bt3Var2;
            if (oia.v) {
                pm.i3(bt3Var2, 1000L);
            } else {
                int i = oia.w;
                if (i != 0) {
                    pm.i3(bt3Var2, (i * 1000) + 1000);
                }
            }
        }
        oia.z();
        g58 g58Var = this.b;
        if (g58Var != null) {
            g58Var.k();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.N();
        if (pm.S1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.N();
        }
        org.telegram.messenger.a.H = false;
        bt3 bt3Var = this.x;
        if (bt3Var != null) {
            pm.r(bt3Var);
            this.x = null;
        }
        if (pm.r2(true)) {
            i();
        }
        if (oia.z != 0) {
            oia.z = 0;
            oia.z();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.N();
            if (!pm.S1() || (actionBarLayout2 = this.d) == null) {
                return;
            }
            actionBarLayout2.N();
            return;
        }
        actionBarLayout4.m();
        if (pm.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.m();
        }
        this.b.l();
    }

    @Override // bo5
    public final void a(float f) {
    }

    @Override // bo5
    public final void e(int[] iArr) {
    }
}
