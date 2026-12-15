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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class ExternalActionActivity extends Activity implements cr5 {
    public boolean a;
    public u78 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public nwa e;
    public du3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public ex3 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList E = new ArrayList();

    @Override // cr5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (bm.R1() && actionBarLayout == this.d) {
            this.c.V(z, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || !(bm.q2(true) || hoa.B)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        glc.h(i).u(false);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (c(intent, z, z2, z3, i, i2)) {
            if (!"org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
                if (bm.R1()) {
                    if (this.d.getFragmentStack().isEmpty()) {
                        this.d.b(-1, new l81());
                    }
                } else if (this.c.getFragmentStack().isEmpty()) {
                    this.c.b(-1, new l81());
                }
                if (!bm.R1()) {
                    this.e.setVisibility(8);
                }
                this.c.d0();
                if (bm.R1()) {
                    this.d.d0();
                }
                intent.setAction(null);
                return;
            }
            if (i2 == 0) {
                int c = glc.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    lo6 lo6Var = new lo6();
                    if (bm.R1()) {
                        this.d.b(-1, lo6Var);
                    } else {
                        this.c.b(-1, lo6Var);
                    }
                    if (!bm.R1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.d0();
                    if (bm.R1()) {
                        this.d.d0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = ii6.M0(R.string.AppName, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ii6.M0(2131746848, null);
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                if (c >= 2) {
                    de i3 = dk.i(this, new zj() { // from class: xa4
                        @Override // zj
                        public final void a(int i4) {
                            int i5;
                            ExternalActionActivity externalActionActivity = ExternalActionActivity.this;
                            int i6 = i;
                            Intent intent2 = intent;
                            boolean z4 = z;
                            boolean z5 = z2;
                            boolean z6 = z3;
                            ArrayList arrayList = ExternalActionActivity.y;
                            if (i4 != i6 && i4 != (i5 = glc.t0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                glc.t0 = i4;
                                glc.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(glc.t0).setAppPaused(false, false);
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
            de deVar2 = new de(3, null, this);
            deVar2.setOnCancelListener(new ya4((byte) 0, i, iArr));
            deVar2.show();
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(getauthorizationform, new ia1(this, iArr, i, deVar2, getauthorizationform, stringExtra2, stringExtra, (byte) 1), 10);
        }
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (!bm.R1() || (actionBarLayout = this.d) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
        Point point = bm.q;
        layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
        int i = bm.m;
        layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
        this.d.getView().setLayoutParams(layoutParams);
        if (bm.Q1() && getResources().getConfiguration().orientation != 2) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.c.getView().setLayoutParams(layoutParams2);
            return;
        }
        int i2 = (point.x / 100) * 35;
        if (i2 < bm.M(320.0f)) {
            i2 = bm.M(320.0f);
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
        layoutParams3.width = i2;
        layoutParams3.height = -1;
        this.c.getView().setLayoutParams(layoutParams3);
        if (bm.Q1() && this.c.getFragmentStack().size() == 2) {
            ((org.telegram.ui.ActionBar.e) this.c.getFragmentStack().get(1)).onPause();
            this.c.getFragmentStack().remove(1);
            this.c.d0();
        }
    }

    public final void g() {
        if (this.a) {
            return;
        }
        ex3 ex3Var = this.x;
        if (ex3Var != null) {
            bm.r(ex3Var);
            this.x = null;
        }
        this.a = true;
    }

    @Override // cr5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    public final void i() {
        if (this.b == null) {
            return;
        }
        hoa.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().A(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        hoa.B = true;
        this.b.setDelegate(new hx3(this, (byte) 16));
    }

    @Override // cr5
    public final boolean j() {
        return false;
    }

    @Override // cr5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (bm.R1()) {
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

    @Override // cr5
    public final boolean l(ActionBarLayout actionBarLayout, dr5 dr5Var) {
        org.telegram.ui.ActionBar.e eVar = dr5Var.a;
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
            PhotoViewer.r0().A(true, false);
            return;
        }
        if (!bm.R1() || (actionBarLayout = this.d) == null) {
            this.c.E();
        } else if (actionBarLayout.getView().getVisibility() == 0) {
            this.d.E();
        } else {
            this.c.E();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ActionBarLayout actionBarLayout;
        bm.v(this, configuration);
        bm.u3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!bm.R1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new uq(this, (byte) 3));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!hoa.r.isEmpty() && !hoa.z) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                bm.i2();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!hoa.r.isEmpty() && hoa.w) {
            hoa.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = bm.a;
        eyb.P(this);
        eyb.G(this, false);
        this.c = new ActionBarLayout(this, false);
        du3 du3Var = new du3(this);
        this.f = du3Var;
        setContentView(du3Var, new ViewGroup.LayoutParams(-1, -1));
        if (bm.R1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            za4 za4Var = new za4(this, null, (byte) 0);
            this.e = za4Var;
            za4Var.setOccupyStatusBar(false);
            this.e.P(eyb.p0());
            relativeLayout.addView(this.e, j3f.w(-1, -1));
            relativeLayout.addView(this.c.getView(), j3f.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, j3f.w(-1, -1));
            frameLayout.setOnTouchListener(new c7(this, (byte) 5));
            frameLayout.setOnClickListener(new f20((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(R.drawable.boxshadow);
            relativeLayout.addView(this.d.getView(), j3f.w(530, bm.Q1() ? 528 : 700));
            this.d.setFragmentStack(E);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, j3f.c(-1.0f, -1));
            za4 za4Var2 = new za4(this, null, (byte) 1);
            this.e = za4Var2;
            za4Var2.setOccupyStatusBar(false);
            this.e.P(eyb.p0());
            relativeLayout2.addView(this.e, j3f.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), j3f.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        u78 u78Var = new u78(this);
        this.b = u78Var;
        this.f.addView(u78Var, j3f.c(-1.0f, -1));
        sv7.e().k(sv7.p4, this);
        this.c.Y();
        ActionBarLayout actionBarLayout2 = this.d;
        if (actionBarLayout2 != null) {
            actionBarLayout2.Y();
        }
        d(getIntent(), false, bundle != null, false, glc.t0, 0);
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
        this.c.J();
        if (!bm.R1() || (actionBarLayout = this.d) == null) {
            return;
        }
        actionBarLayout.J();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, glc.t0, 0);
    }

    @Override // android.app.Activity
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.L();
        if (bm.R1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.L();
        }
        org.telegram.messenger.a.E = true;
        ex3 ex3Var = this.x;
        if (ex3Var != null) {
            bm.r(ex3Var);
            this.x = null;
        }
        if (hoa.r.isEmpty()) {
            hoa.A = 0;
        } else {
            hoa.A = (int) (SystemClock.elapsedRealtime() / 1000);
            ex3 ex3Var2 = new ex3(this, (byte) 3);
            this.x = ex3Var2;
            if (hoa.w) {
                bm.g3(ex3Var2, 1000L);
            } else {
                int i = hoa.x;
                if (i != 0) {
                    bm.g3(ex3Var2, (i * 1000) + 1000);
                }
            }
        }
        hoa.x();
        u78 u78Var = this.b;
        if (u78Var != null) {
            u78Var.k();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.M();
        if (bm.R1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.M();
        }
        org.telegram.messenger.a.E = false;
        ex3 ex3Var = this.x;
        if (ex3Var != null) {
            bm.r(ex3Var);
            this.x = null;
        }
        if (bm.q2(true)) {
            i();
        }
        if (hoa.A != 0) {
            hoa.A = 0;
            hoa.x();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.M();
            if (!bm.R1() || (actionBarLayout2 = this.d) == null) {
                return;
            }
            actionBarLayout2.M();
            return;
        }
        actionBarLayout4.l();
        if (bm.R1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.l();
        }
        this.b.l();
    }

    @Override // cr5
    public final void a(float f) {
    }

    @Override // cr5
    public final void e(int[] iArr) {
    }
}
