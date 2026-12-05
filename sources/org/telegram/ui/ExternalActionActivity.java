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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ExternalActionActivity extends Activity implements vo5 {
    public boolean a;
    public n58 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public bua e;
    public gt3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public hw3 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList E = new ArrayList();

    @Override // vo5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (pl.Q1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || !(pl.p2(true) || tla.A)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        nic.h(i).u(false);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (c(intent, z, z2, z3, i, i2)) {
            if (!"org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
                if (pl.Q1()) {
                    if (this.d.getFragmentStack().isEmpty()) {
                        this.d.b(-1, new y71());
                    }
                } else if (this.c.getFragmentStack().isEmpty()) {
                    this.c.b(-1, new y71());
                }
                if (!pl.Q1()) {
                    this.e.setVisibility(8);
                }
                this.c.e0();
                if (pl.Q1()) {
                    this.d.e0();
                }
                intent.setAction(null);
                return;
            }
            if (i2 == 0) {
                int c = nic.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    dm6 dm6Var = new dm6();
                    if (pl.Q1()) {
                        this.d.b(-1, dm6Var);
                    } else {
                        this.c.b(-1, dm6Var);
                    }
                    if (!pl.Q1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (pl.Q1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = ag6.M0(R.string.AppName, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131746880, null);
                    a10.u(null, 2131747505, alertDialog$Builder, null);
                    return;
                }
                if (c >= 2) {
                    qd i3 = rj.i(this, new nj() { // from class: z94
                        @Override // nj
                        public final void a(int i4) {
                            int i5;
                            ExternalActionActivity externalActionActivity = ExternalActionActivity.this;
                            int i6 = i;
                            Intent intent2 = intent;
                            boolean z4 = z;
                            boolean z5 = z2;
                            boolean z6 = z3;
                            ArrayList arrayList = ExternalActionActivity.y;
                            if (i4 != i6 && i4 != (i5 = nic.t0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                nic.t0 = i4;
                                nic.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(nic.t0).setAppPaused(false, false);
                                }
                            }
                            externalActionActivity.d(intent2, z4, z5, z6, i4, 1);
                        }
                    });
                    i3.show();
                    i3.setCanceledOnTouchOutside(false);
                    i3.setOnDismissListener(new o1(this, (byte) 20));
                    return;
                }
            }
            long longExtra = intent.getLongExtra("bot_id", intent.getIntExtra("bot_id", 0));
            String stringExtra = intent.getStringExtra("nonce");
            String stringExtra2 = intent.getStringExtra("payload");
            TL_account.getAuthorizationForm getauthorizationform = new TL_account.getAuthorizationForm();
            getauthorizationform.bot_id = longExtra;
            getauthorizationform.scope = intent.getStringExtra("scope");
            getauthorizationform.public_key = intent.getStringExtra("public_key");
            if (longExtra == 0 || ((TextUtils.isEmpty(stringExtra2) && TextUtils.isEmpty(stringExtra)) || TextUtils.isEmpty(getauthorizationform.scope) || TextUtils.isEmpty(getauthorizationform.public_key))) {
                finish();
                return;
            }
            int[] iArr = {0};
            qd qdVar2 = new qd(3, null, this);
            qdVar2.setOnCancelListener(new aa4((byte) 0, i, iArr));
            qdVar2.show();
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(getauthorizationform, new v91(this, iArr, i, qdVar2, getauthorizationform, stringExtra2, stringExtra, (byte) 1), 10);
        }
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (!pl.Q1() || (actionBarLayout = this.d) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
        Point point = pl.q;
        layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
        int i = pl.m;
        layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
        this.d.getView().setLayoutParams(layoutParams);
        if (pl.P1() && getResources().getConfiguration().orientation != 2) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.c.getView().setLayoutParams(layoutParams2);
            return;
        }
        int i2 = (point.x / 100) * 35;
        if (i2 < pl.M(320.0f)) {
            i2 = pl.M(320.0f);
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
        layoutParams3.width = i2;
        layoutParams3.height = -1;
        this.c.getView().setLayoutParams(layoutParams3);
        if (pl.P1() && this.c.getFragmentStack().size() == 2) {
            ((org.telegram.ui.ActionBar.e) this.c.getFragmentStack().get(1)).onPause();
            this.c.getFragmentStack().remove(1);
            this.c.e0();
        }
    }

    public final void g() {
        if (this.a) {
            return;
        }
        hw3 hw3Var = this.x;
        if (hw3Var != null) {
            pl.r(hw3Var);
            this.x = null;
        }
        this.a = true;
    }

    @Override // vo5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    public final void i() {
        if (this.b == null) {
            return;
        }
        tla.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().B(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        tla.A = true;
        this.b.setDelegate(new kw3(this, (byte) 16));
    }

    @Override // vo5
    public final boolean j() {
        return false;
    }

    @Override // vo5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (pl.Q1()) {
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

    @Override // vo5
    public final boolean l(ActionBarLayout actionBarLayout, wo5 wo5Var) {
        org.telegram.ui.ActionBar.e eVar = wo5Var.a;
        return true;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ActionBarLayout actionBarLayout;
        if (this.b.getVisibility() == 0) {
            finish();
            return;
        }
        if (PhotoViewer.r0().V0()) {
            PhotoViewer.r0().B(true, false);
            return;
        }
        if (!pl.Q1() || (actionBarLayout = this.d) == null) {
            this.c.G();
        } else if (actionBarLayout.getView().getVisibility() == 0) {
            this.d.G();
        } else {
            this.c.G();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ActionBarLayout actionBarLayout;
        pl.v(this, configuration);
        pl.t3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!pl.Q1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new hq(this, (byte) 3));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new y9((byte) 0));
        if (!tla.q.isEmpty() && !tla.y) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                pl.h2();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!tla.q.isEmpty() && tla.v) {
            tla.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = pl.a;
        lvb.S(this);
        lvb.J(this, false);
        this.c = new ActionBarLayout(this, false);
        gt3 gt3Var = new gt3(this);
        this.f = gt3Var;
        setContentView(gt3Var, new ViewGroup.LayoutParams(-1, -1));
        if (pl.Q1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            ba4 ba4Var = new ba4(this, null, (byte) 0);
            this.e = ba4Var;
            ba4Var.setOccupyStatusBar(false);
            this.e.W(lvb.r0());
            relativeLayout.addView(this.e, j0f.w(-1, -1));
            relativeLayout.addView(this.c.getView(), j0f.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, j0f.w(-1, -1));
            frameLayout.setOnTouchListener(new b7(this, (byte) 5));
            frameLayout.setOnClickListener(new w10((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(R.drawable.boxshadow);
            relativeLayout.addView(this.d.getView(), j0f.w(530, pl.P1() ? 528 : 700));
            this.d.setFragmentStack(E);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, j0f.c(-1.0f, -1));
            ba4 ba4Var2 = new ba4(this, null, (byte) 1);
            this.e = ba4Var2;
            ba4Var2.setOccupyStatusBar(false);
            this.e.W(lvb.r0());
            relativeLayout2.addView(this.e, j0f.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), j0f.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        n58 n58Var = new n58(this);
        this.b = n58Var;
        this.f.addView(n58Var, j0f.c(-1.0f, -1));
        rt7.e().k(rt7.p4, this);
        this.c.Z();
        ActionBarLayout actionBarLayout2 = this.d;
        if (actionBarLayout2 != null) {
            actionBarLayout2.Z();
        }
        d(getIntent(), false, bundle != null, false, nic.t0, 0);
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
        if (!pl.Q1() || (actionBarLayout = this.d) == null) {
            return;
        }
        actionBarLayout.K();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, nic.t0, 0);
    }

    @Override // android.app.Activity
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.M();
        if (pl.Q1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.M();
        }
        org.telegram.messenger.a.E = true;
        hw3 hw3Var = this.x;
        if (hw3Var != null) {
            pl.r(hw3Var);
            this.x = null;
        }
        if (tla.q.isEmpty()) {
            tla.z = 0;
        } else {
            tla.z = (int) (SystemClock.elapsedRealtime() / 1000);
            hw3 hw3Var2 = new hw3(this, (byte) 3);
            this.x = hw3Var2;
            if (tla.v) {
                pl.f3(hw3Var2, 1000L);
            } else {
                int i = tla.w;
                if (i != 0) {
                    pl.f3(hw3Var2, (i * 1000) + 1000);
                }
            }
        }
        tla.x();
        n58 n58Var = this.b;
        if (n58Var != null) {
            n58Var.k();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.N();
        if (pl.Q1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.N();
        }
        org.telegram.messenger.a.E = false;
        hw3 hw3Var = this.x;
        if (hw3Var != null) {
            pl.r(hw3Var);
            this.x = null;
        }
        if (pl.p2(true)) {
            i();
        }
        if (tla.z != 0) {
            tla.z = 0;
            tla.x();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.N();
            if (!pl.Q1() || (actionBarLayout2 = this.d) == null) {
                return;
            }
            actionBarLayout2.N();
            return;
        }
        actionBarLayout4.l();
        if (pl.Q1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.l();
        }
        this.b.l();
    }

    @Override // vo5
    public final void a(float f) {
    }

    @Override // vo5
    public final void e(int[] iArr) {
    }
}
