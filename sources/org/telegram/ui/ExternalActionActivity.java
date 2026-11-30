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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ExternalActionActivity extends Activity implements vm5 {
    public boolean a;
    public k28 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public rqa e;
    public qr3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public l04 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList E = new ArrayList();

    @Override // vm5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (hl.P1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || !(hl.o2(true) || qia.B)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        wec.h(i).u(false);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (c(intent, z, z2, z3, i, i2)) {
            if (!"org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
                if (hl.P1()) {
                    if (this.d.getFragmentStack().isEmpty()) {
                        this.d.b(-1, new a71());
                    }
                } else if (this.c.getFragmentStack().isEmpty()) {
                    this.c.b(-1, new a71());
                }
                if (!hl.P1()) {
                    this.e.setVisibility(8);
                }
                this.c.e0();
                if (hl.P1()) {
                    this.d.e0();
                }
                intent.setAction(null);
                return;
            }
            if (i2 == 0) {
                int c = wec.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    ak6 ak6Var = new ak6();
                    if (hl.P1()) {
                        this.d.b(-1, ak6Var);
                    } else {
                        this.c.b(-1, ak6Var);
                    }
                    if (!hl.P1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (hl.P1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = xd6.M0(R.string.AppName, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131746925, null);
                    b00.u(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
                if (c >= 2) {
                    id i3 = jj.i(this, new fj() { // from class: j84
                        @Override // fj
                        public final void a(int i4) {
                            int i5;
                            ExternalActionActivity externalActionActivity = ExternalActionActivity.this;
                            int i6 = i;
                            Intent intent2 = intent;
                            boolean z4 = z;
                            boolean z5 = z2;
                            boolean z6 = z3;
                            ArrayList arrayList = ExternalActionActivity.y;
                            if (i4 != i6 && i4 != (i5 = wec.t0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                wec.t0 = i4;
                                wec.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(wec.t0).setAppPaused(false, false);
                                }
                            }
                            externalActionActivity.d(intent2, z4, z5, z6, i4, 1);
                        }
                    });
                    i3.show();
                    i3.setCanceledOnTouchOutside(false);
                    i3.setOnDismissListener(new o1(this, (byte) 19));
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
            id idVar2 = new id(3, null, this);
            idVar2.setOnCancelListener(new k84((byte) 0, i, iArr));
            idVar2.show();
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(getauthorizationform, new w81(this, iArr, i, idVar2, getauthorizationform, stringExtra2, stringExtra, (byte) 1), 10);
        }
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (!hl.P1() || (actionBarLayout = this.d) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
        Point point = hl.q;
        layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
        int i = hl.m;
        layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
        this.d.getView().setLayoutParams(layoutParams);
        if (hl.O1() && getResources().getConfiguration().orientation != 2) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.c.getView().setLayoutParams(layoutParams2);
            return;
        }
        int i2 = (point.x / 100) * 35;
        if (i2 < hl.M(320.0f)) {
            i2 = hl.M(320.0f);
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
        layoutParams3.width = i2;
        layoutParams3.height = -1;
        this.c.getView().setLayoutParams(layoutParams3);
        if (hl.O1() && this.c.getFragmentStack().size() == 2) {
            ((org.telegram.ui.ActionBar.e) this.c.getFragmentStack().get(1)).onPause();
            this.c.getFragmentStack().remove(1);
            this.c.e0();
        }
    }

    public final void g() {
        if (this.a) {
            return;
        }
        l04 l04Var = this.x;
        if (l04Var != null) {
            hl.r(l04Var);
            this.x = null;
        }
        this.a = true;
    }

    @Override // vm5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    public final void i() {
        if (this.b == null) {
            return;
        }
        qia.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().z(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        qia.B = true;
        this.b.setDelegate(new yu3(this, (byte) 15));
    }

    @Override // vm5
    public final boolean j() {
        return false;
    }

    @Override // vm5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (hl.P1()) {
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

    @Override // vm5
    public final boolean l(ActionBarLayout actionBarLayout, wm5 wm5Var) {
        org.telegram.ui.ActionBar.e eVar = wm5Var.a;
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
            PhotoViewer.r0().z(true, false);
            return;
        }
        if (!hl.P1() || (actionBarLayout = this.d) == null) {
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
        hl.v(this, configuration);
        hl.s3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!hl.P1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new up(this, (byte) 3));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new y9((byte) 0));
        if (!qia.r.isEmpty() && !qia.z) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                hl.g2();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!qia.r.isEmpty() && qia.w) {
            qia.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = hl.a;
        xrb.S(this);
        xrb.J(this, false);
        this.c = new ActionBarLayout(this, false);
        qr3 qr3Var = new qr3(this);
        this.f = qr3Var;
        setContentView(qr3Var, new ViewGroup.LayoutParams(-1, -1));
        if (hl.P1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            m84 m84Var = new m84(this, null, (byte) 0);
            this.e = m84Var;
            m84Var.setOccupyStatusBar(false);
            this.e.U(xrb.r0());
            relativeLayout.addView(this.e, rwe.w(-1, -1));
            relativeLayout.addView(this.c.getView(), rwe.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, rwe.w(-1, -1));
            frameLayout.setOnTouchListener(new a7(this, (byte) 5));
            frameLayout.setOnClickListener(new x00((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(R.drawable.boxshadow);
            relativeLayout.addView(this.d.getView(), rwe.w(530, hl.O1() ? 528 : 700));
            this.d.setFragmentStack(E);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, rwe.c(-1.0f, -1));
            m84 m84Var2 = new m84(this, null, (byte) 1);
            this.e = m84Var2;
            m84Var2.setOccupyStatusBar(false);
            this.e.U(xrb.r0());
            relativeLayout2.addView(this.e, rwe.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), rwe.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        k28 k28Var = new k28(this);
        this.b = k28Var;
        this.f.addView(k28Var, rwe.c(-1.0f, -1));
        lq7.e().k(lq7.n4, this);
        this.c.Z();
        ActionBarLayout actionBarLayout2 = this.d;
        if (actionBarLayout2 != null) {
            actionBarLayout2.Z();
        }
        d(getIntent(), false, bundle != null, false, wec.t0, 0);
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
        if (!hl.P1() || (actionBarLayout = this.d) == null) {
            return;
        }
        actionBarLayout.K();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, wec.t0, 0);
    }

    @Override // android.app.Activity
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.M();
        if (hl.P1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.M();
        }
        org.telegram.messenger.a.E = true;
        l04 l04Var = this.x;
        if (l04Var != null) {
            hl.r(l04Var);
            this.x = null;
        }
        if (qia.r.isEmpty()) {
            qia.A = 0;
        } else {
            qia.A = (int) (SystemClock.elapsedRealtime() / 1000);
            l04 l04Var2 = new l04(this, (byte) 1);
            this.x = l04Var2;
            if (qia.w) {
                hl.e3(l04Var2, 1000L);
            } else {
                int i = qia.x;
                if (i != 0) {
                    hl.e3(l04Var2, (i * 1000) + 1000);
                }
            }
        }
        qia.x();
        k28 k28Var = this.b;
        if (k28Var != null) {
            k28Var.k();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.N();
        if (hl.P1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.N();
        }
        org.telegram.messenger.a.E = false;
        l04 l04Var = this.x;
        if (l04Var != null) {
            hl.r(l04Var);
            this.x = null;
        }
        if (hl.o2(true)) {
            i();
        }
        if (qia.A != 0) {
            qia.A = 0;
            qia.x();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.N();
            if (!hl.P1() || (actionBarLayout2 = this.d) == null) {
                return;
            }
            actionBarLayout2.N();
            return;
        }
        actionBarLayout4.l();
        if (hl.P1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.l();
        }
        this.b.l();
    }

    @Override // vm5
    public final void a(float f) {
    }

    @Override // vm5
    public final void e(int[] iArr) {
    }
}
