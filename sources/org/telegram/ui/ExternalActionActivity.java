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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ExternalActionActivity extends Activity implements mm5 {
    public boolean a;
    public o18 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public rpa e;
    public ls3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public e14 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList E = new ArrayList();

    @Override // mm5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (hm.O1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || !(hm.n2(true) || rha.B)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        aec.h(i).u(false);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (c(intent, z, z2, z3, i, i2)) {
            if (!"org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
                if (hm.O1()) {
                    if (this.d.getFragmentStack().isEmpty()) {
                        this.d.b(-1, new z71());
                    }
                } else if (this.c.getFragmentStack().isEmpty()) {
                    this.c.b(-1, new z71());
                }
                if (!hm.O1()) {
                    this.e.setVisibility(8);
                }
                this.c.e0();
                if (hm.O1()) {
                    this.d.e0();
                }
                intent.setAction(null);
                return;
            }
            if (i2 == 0) {
                int c = aec.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    rj6 rj6Var = new rj6();
                    if (hm.O1()) {
                        this.d.b(-1, rj6Var);
                    } else {
                        this.c.b(-1, rj6Var);
                    }
                    if (!hm.O1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (hm.O1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = nd6.M0(R.string.AppName, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131746901, null);
                    b10.u(null, 2131747526, alertDialog$Builder, null);
                    return;
                }
                if (c >= 2) {
                    ie i3 = jk.i(this, new fk() { // from class: b94
                        @Override // fk
                        public final void a(int i4) {
                            int i5;
                            ExternalActionActivity externalActionActivity = ExternalActionActivity.this;
                            int i6 = i;
                            Intent intent2 = intent;
                            boolean z4 = z;
                            boolean z5 = z2;
                            boolean z6 = z3;
                            ArrayList arrayList = ExternalActionActivity.y;
                            if (i4 != i6 && i4 != (i5 = aec.t0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                aec.t0 = i4;
                                aec.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(aec.t0).setAppPaused(false, false);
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
            ie ieVar2 = new ie(3, null, this);
            ieVar2.setOnCancelListener(new c94((byte) 0, i, iArr));
            ieVar2.show();
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(getauthorizationform, new w91(this, iArr, i, ieVar2, getauthorizationform, stringExtra2, stringExtra, (byte) 1), 10);
        }
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (!hm.O1() || (actionBarLayout = this.d) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
        Point point = hm.q;
        layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
        int i = hm.m;
        layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
        this.d.getView().setLayoutParams(layoutParams);
        if (hm.N1() && getResources().getConfiguration().orientation != 2) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.c.getView().setLayoutParams(layoutParams2);
            return;
        }
        int i2 = (point.x / 100) * 35;
        if (i2 < hm.L(320.0f)) {
            i2 = hm.L(320.0f);
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
        layoutParams3.width = i2;
        layoutParams3.height = -1;
        this.c.getView().setLayoutParams(layoutParams3);
        if (hm.N1() && this.c.getFragmentStack().size() == 2) {
            ((org.telegram.ui.ActionBar.e) this.c.getFragmentStack().get(1)).onPause();
            this.c.getFragmentStack().remove(1);
            this.c.e0();
        }
    }

    public final void g() {
        if (this.a) {
            return;
        }
        e14 e14Var = this.x;
        if (e14Var != null) {
            hm.r(e14Var);
            this.x = null;
        }
        this.a = true;
    }

    @Override // mm5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    public final void i() {
        if (this.b == null) {
            return;
        }
        rha.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().z(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        rha.B = true;
        this.b.setDelegate(new ks3(this, (byte) 18));
    }

    @Override // mm5
    public final boolean j() {
        return false;
    }

    @Override // mm5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (hm.O1()) {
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

    @Override // mm5
    public final boolean l(ActionBarLayout actionBarLayout, nm5 nm5Var) {
        org.telegram.ui.ActionBar.e eVar = nm5Var.a;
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
        if (!hm.O1() || (actionBarLayout = this.d) == null) {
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
        hm.v(this, configuration);
        hm.r3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!hm.O1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new uq(this, (byte) 3));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new y9((byte) 0));
        if (!rha.r.isEmpty() && !rha.z) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                hm.f2();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!rha.r.isEmpty() && rha.w) {
            rha.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = hm.a;
        brb.S(this);
        brb.J(this, false);
        this.c = new ActionBarLayout(this, false);
        ls3 ls3Var = new ls3(this);
        this.f = ls3Var;
        setContentView(ls3Var, new ViewGroup.LayoutParams(-1, -1));
        if (hm.O1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            e94 e94Var = new e94(this, null, (byte) 0);
            this.e = e94Var;
            e94Var.setOccupyStatusBar(false);
            this.e.U(brb.r0());
            relativeLayout.addView(this.e, dve.w(-1, -1));
            relativeLayout.addView(this.c.getView(), dve.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, dve.w(-1, -1));
            frameLayout.setOnTouchListener(new a7(this, (byte) 5));
            frameLayout.setOnClickListener(new x10((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(R.drawable.boxshadow);
            relativeLayout.addView(this.d.getView(), dve.w(530, hm.N1() ? 528 : 700));
            this.d.setFragmentStack(E);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, dve.c(-1.0f, -1));
            e94 e94Var2 = new e94(this, null, (byte) 1);
            this.e = e94Var2;
            e94Var2.setOccupyStatusBar(false);
            this.e.U(brb.r0());
            relativeLayout2.addView(this.e, dve.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), dve.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        o18 o18Var = new o18(this);
        this.b = o18Var;
        this.f.addView(o18Var, dve.c(-1.0f, -1));
        op7.e().k(op7.n4, this);
        this.c.Z();
        ActionBarLayout actionBarLayout2 = this.d;
        if (actionBarLayout2 != null) {
            actionBarLayout2.Z();
        }
        d(getIntent(), false, bundle != null, false, aec.t0, 0);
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
        if (!hm.O1() || (actionBarLayout = this.d) == null) {
            return;
        }
        actionBarLayout.K();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, aec.t0, 0);
    }

    @Override // android.app.Activity
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.M();
        if (hm.O1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.M();
        }
        org.telegram.messenger.a.E = true;
        e14 e14Var = this.x;
        if (e14Var != null) {
            hm.r(e14Var);
            this.x = null;
        }
        if (rha.r.isEmpty()) {
            rha.A = 0;
        } else {
            rha.A = (int) (SystemClock.elapsedRealtime() / 1000);
            e14 e14Var2 = new e14(this, (byte) 1);
            this.x = e14Var2;
            if (rha.w) {
                hm.d3(e14Var2, 1000L);
            } else {
                int i = rha.x;
                if (i != 0) {
                    hm.d3(e14Var2, (i * 1000) + 1000);
                }
            }
        }
        rha.x();
        o18 o18Var = this.b;
        if (o18Var != null) {
            o18Var.k();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.N();
        if (hm.O1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.N();
        }
        org.telegram.messenger.a.E = false;
        e14 e14Var = this.x;
        if (e14Var != null) {
            hm.r(e14Var);
            this.x = null;
        }
        if (hm.n2(true)) {
            i();
        }
        if (rha.A != 0) {
            rha.A = 0;
            rha.x();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.N();
            if (!hm.O1() || (actionBarLayout2 = this.d) == null) {
                return;
            }
            actionBarLayout2.N();
            return;
        }
        actionBarLayout4.l();
        if (hm.O1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.l();
        }
        this.b.l();
    }

    @Override // mm5
    public final void a(float f) {
    }

    @Override // mm5
    public final void e(int[] iArr) {
    }
}
