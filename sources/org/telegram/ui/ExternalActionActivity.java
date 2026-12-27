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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ExternalActionActivity extends Activity implements sw5 {
    public boolean a;
    public ve8 b;
    public ActionBarLayout c;
    public ActionBarLayout d;
    public c5b e;
    public ux3 f;
    public Intent h;
    public boolean n;
    public int r;
    public boolean s;
    public boolean w;
    public t04 x;
    public static final ArrayList y = new ArrayList();
    public static final ArrayList H = new ArrayList();

    @Override // sw5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
        if (an.S1() && actionBarLayout == this.d) {
            this.c.W(z, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (z3 || !(an.r2(true) || pwa.A)) {
            return true;
        }
        i();
        this.h = intent;
        this.n = z;
        this.w = z2;
        this.r = i;
        this.s = i2;
        aee.h(i).u(false);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(final Intent intent, final boolean z, final boolean z2, final boolean z3, final int i, int i2) {
        if (c(intent, z, z2, z3, i, i2)) {
            if (!"org.telegram.passport.AUTHORIZE".equals(intent.getAction())) {
                if (an.S1()) {
                    if (this.d.getFragmentStack().isEmpty()) {
                        this.d.b(-1, new w91());
                    }
                } else if (this.c.getFragmentStack().isEmpty()) {
                    this.c.b(-1, new w91());
                }
                if (!an.S1()) {
                    this.e.setVisibility(8);
                }
                this.c.e0();
                if (an.S1()) {
                    this.d.e0();
                }
                intent.setAction(null);
                return;
            }
            if (i2 == 0) {
                int c = aee.c();
                if (c == 0) {
                    this.h = intent;
                    this.n = z;
                    this.w = z2;
                    this.r = i;
                    this.s = i2;
                    vu6 vu6Var = new vu6();
                    if (an.S1()) {
                        this.d.b(-1, vu6Var);
                    } else {
                        this.c.b(-1, vu6Var);
                    }
                    if (!an.S1()) {
                        this.e.setVisibility(8);
                    }
                    this.c.e0();
                    if (an.S1()) {
                        this.d.e0();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
                    String M0 = oo6.M0(R.string.AppName, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = oo6.M0(2131746770, null);
                    w50.v(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
                if (c >= 2) {
                    df i3 = dl.i(this, new zk() { // from class: df4
                        @Override // zk
                        public final void a(int i4) {
                            int i5;
                            ExternalActionActivity externalActionActivity = ExternalActionActivity.this;
                            int i6 = i;
                            Intent intent2 = intent;
                            boolean z4 = z;
                            boolean z5 = z2;
                            boolean z6 = z3;
                            ArrayList arrayList = ExternalActionActivity.y;
                            if (i4 != i6 && i4 != (i5 = aee.w0)) {
                                ConnectionsManager.getInstance(i5).setAppPaused(true, false);
                                aee.w0 = i4;
                                aee.h(0).u(false);
                                if (!a.x) {
                                    ConnectionsManager.getInstance(aee.w0).setAppPaused(false, false);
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
            uqc uqcVar = new uqc();
            uqcVar.bot_id = longExtra;
            uqcVar.scope = intent.getStringExtra("scope");
            uqcVar.public_key = intent.getStringExtra("public_key");
            if (longExtra == 0 || ((TextUtils.isEmpty(stringExtra2) && TextUtils.isEmpty(stringExtra)) || TextUtils.isEmpty(uqcVar.scope) || TextUtils.isEmpty(uqcVar.public_key))) {
                finish();
                return;
            }
            int[] iArr = {0};
            df dfVar2 = new df(3, null, this);
            dfVar2.setOnCancelListener(new ef4((byte) 0, i, iArr));
            dfVar2.show();
            iArr[0] = ConnectionsManager.getInstance(i).sendRequest(uqcVar, new rb1(this, iArr, i, dfVar2, uqcVar, stringExtra2, stringExtra, (byte) 1), 10);
        }
    }

    public final void f() {
        ActionBarLayout actionBarLayout;
        if (!an.S1() || (actionBarLayout = this.d) == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actionBarLayout.getView().getLayoutParams();
        Point point = an.q;
        layoutParams.leftMargin = (point.x - layoutParams.width) / 2;
        int i = an.m;
        layoutParams.topMargin = (((point.y - layoutParams.height) - i) / 2) + i;
        this.d.getView().setLayoutParams(layoutParams);
        if (an.R1() && getResources().getConfiguration().orientation != 2) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            this.c.getView().setLayoutParams(layoutParams2);
            return;
        }
        int i2 = (point.x / 100) * 35;
        if (i2 < an.M(320.0f)) {
            i2 = an.M(320.0f);
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getView().getLayoutParams();
        layoutParams3.width = i2;
        layoutParams3.height = -1;
        this.c.getView().setLayoutParams(layoutParams3);
        if (an.R1() && this.c.getFragmentStack().size() == 2) {
            ((org.telegram.ui.ActionBar.e) this.c.getFragmentStack().get(1)).onPause();
            this.c.getFragmentStack().remove(1);
            this.c.e0();
        }
    }

    public final void g() {
        if (this.a) {
            return;
        }
        t04 t04Var = this.x;
        if (t04Var != null) {
            an.r(t04Var);
            this.x = null;
        }
        this.a = true;
    }

    @Override // sw5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    public final void i() {
        if (this.b == null) {
            return;
        }
        pwa.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        this.b.m(false, -1, -1, null);
        pwa.A = true;
        this.b.setDelegate(new tx3(this, (byte) 18));
    }

    @Override // sw5
    public final boolean j() {
        return false;
    }

    @Override // sw5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (an.S1()) {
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

    @Override // sw5
    public final boolean l(ActionBarLayout actionBarLayout, tw5 tw5Var) {
        org.telegram.ui.ActionBar.e eVar = tw5Var.a;
        return true;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ActionBarLayout actionBarLayout;
        if (this.b.getVisibility() == 0) {
            finish();
            return;
        }
        if (PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(true, false);
            return;
        }
        if (!an.S1() || (actionBarLayout = this.d) == null) {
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
        an.v(this, configuration);
        an.w3(getWindow());
        super.onConfigurationChanged(configuration);
        if (!an.S1() || (actionBarLayout = this.c) == null) {
            return;
        }
        actionBarLayout.getView().getViewTreeObserver().addOnGlobalLayoutListener(new tr(this, (byte) 3));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!pwa.q.isEmpty() && !pwa.y) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                an.j2();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!pwa.q.isEmpty() && pwa.v) {
            pwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = an.a;
        fqd.Q(this);
        fqd.H(this, false);
        this.c = new ActionBarLayout(this, false);
        ux3 ux3Var = new ux3(this);
        this.f = ux3Var;
        setContentView(ux3Var, new ViewGroup.LayoutParams(-1, -1));
        if (an.S1()) {
            getWindow().setSoftInputMode(16);
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f.addView(relativeLayout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            relativeLayout.setLayoutParams(layoutParams);
            ff4 ff4Var = new ff4(this, null, (byte) 0);
            this.e = ff4Var;
            ff4Var.setOccupyStatusBar(false);
            this.e.O(fqd.q0());
            relativeLayout.addView(this.e, hyg.w(-1, -1));
            relativeLayout.addView(this.c.getView(), hyg.w(-1, -1));
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(2130706432);
            relativeLayout.addView(frameLayout, hyg.w(-1, -1));
            frameLayout.setOnTouchListener(new c7(this, (byte) 5));
            frameLayout.setOnClickListener(new o30((byte) 4));
            ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
            this.d = actionBarLayout;
            actionBarLayout.setRemoveActionBarExtraHeight(true);
            this.d.setBackgroundView(frameLayout);
            this.d.setUseAlphaAnimations(true);
            this.d.getView().setBackgroundResource(R.drawable.boxshadow);
            relativeLayout.addView(this.d.getView(), hyg.w(530, an.R1() ? 528 : 700));
            this.d.setFragmentStack(H);
            this.d.setDelegate(this);
            this.d.setDrawerLayoutContainer(this.f);
        } else {
            RelativeLayout relativeLayout2 = new RelativeLayout(this);
            this.f.addView(relativeLayout2, hyg.c(-1.0f, -1));
            ff4 ff4Var2 = new ff4(this, null, (byte) 1);
            this.e = ff4Var2;
            ff4Var2.setOccupyStatusBar(false);
            this.e.O(fqd.q0());
            relativeLayout2.addView(this.e, hyg.w(-1, -1));
            relativeLayout2.addView(this.c.getView(), hyg.w(-1, -1));
        }
        this.f.setParentActionBarLayout(this.c);
        this.c.setDrawerLayoutContainer(this.f);
        this.c.setFragmentStack(y);
        this.c.setDelegate(this);
        ve8 ve8Var = new ve8(this);
        this.b = ve8Var;
        this.f.addView(ve8Var, hyg.c(-1.0f, -1));
        q28.e().k(q28.t4, this);
        this.c.Z();
        ActionBarLayout actionBarLayout2 = this.d;
        if (actionBarLayout2 != null) {
            actionBarLayout2.Z();
        }
        d(getIntent(), false, bundle != null, false, aee.w0, 0);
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
        if (!an.S1() || (actionBarLayout = this.d) == null) {
            return;
        }
        actionBarLayout.K();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        d(intent, true, false, false, aee.w0, 0);
    }

    @Override // android.app.Activity
    public final void onPause() {
        ActionBarLayout actionBarLayout;
        super.onPause();
        this.c.M();
        if (an.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.M();
        }
        org.telegram.messenger.a.H = true;
        t04 t04Var = this.x;
        if (t04Var != null) {
            an.r(t04Var);
            this.x = null;
        }
        if (pwa.q.isEmpty()) {
            pwa.z = 0;
        } else {
            pwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            t04 t04Var2 = new t04(this, (byte) 3);
            this.x = t04Var2;
            if (pwa.v) {
                an.i3(t04Var2, 1000L);
            } else {
                int i = pwa.w;
                if (i != 0) {
                    an.i3(t04Var2, (i * 1000) + 1000);
                }
            }
        }
        pwa.z();
        ve8 ve8Var = this.b;
        if (ve8Var != null) {
            ve8Var.k();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        ActionBarLayout actionBarLayout;
        ActionBarLayout actionBarLayout2;
        ActionBarLayout actionBarLayout3;
        super.onResume();
        this.c.N();
        if (an.S1() && (actionBarLayout3 = this.d) != null) {
            actionBarLayout3.N();
        }
        org.telegram.messenger.a.H = false;
        t04 t04Var = this.x;
        if (t04Var != null) {
            an.r(t04Var);
            this.x = null;
        }
        if (an.r2(true)) {
            i();
        }
        if (pwa.z != 0) {
            pwa.z = 0;
            pwa.z();
        }
        int visibility = this.b.getVisibility();
        ActionBarLayout actionBarLayout4 = this.c;
        if (visibility != 0) {
            actionBarLayout4.N();
            if (!an.S1() || (actionBarLayout2 = this.d) == null) {
                return;
            }
            actionBarLayout2.N();
            return;
        }
        actionBarLayout4.m();
        if (an.S1() && (actionBarLayout = this.d) != null) {
            actionBarLayout.m();
        }
        this.b.l();
    }

    @Override // sw5
    public final void a(float f) {
    }

    @Override // sw5
    public final void e(int[] iArr) {
    }
}
