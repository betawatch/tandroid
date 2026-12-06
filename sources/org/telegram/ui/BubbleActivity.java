package org.telegram.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class BubbleActivity extends xh0 implements bp5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public v58 S;
    public ActionBarLayout T;
    public kt3 U;
    public Intent V;
    public boolean W;
    public int X;
    public boolean Y;
    public p1 Z;
    public long a0;

    public final void A() {
        if (this.S == null) {
            return;
        }
        fma.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().B(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        fma.B = true;
        this.S.setDelegate(new wh0(this, (byte) 16));
    }

    @Override // bp5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // bp5
    public final boolean j() {
        return false;
    }

    @Override // bp5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                ul.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        finish();
        return false;
    }

    @Override // bp5
    public final boolean l(ActionBarLayout actionBarLayout, cp5 cp5Var) {
        org.telegram.ui.ActionBar.e eVar = cp5Var.a;
        return true;
    }

    @Override // ns4, ks2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        vn2 vn2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (vn2Var = themeEditorView.m) != null) {
            vn2Var.w(i, i2, intent);
        }
        if (this.T.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // ks2, android.app.Activity
    public final void onBackPressed() {
        if (this.R.size() == 1) {
            super.onBackPressed();
            return;
        }
        if (this.S.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.r0().V0()) {
            PhotoViewer.r0().B(true, false);
        } else {
            this.T.G();
        }
    }

    @Override // ks2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ul.v(this, configuration);
        ul.t3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // ns4, ks2, js2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new aa((byte) 0));
        if (!fma.r.isEmpty() && !fma.z) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                ul.h2();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!fma.r.isEmpty() && fma.w) {
            fma.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = ul.a;
        svb.S(this);
        svb.J(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        kt3 kt3Var = new kt3(this);
        this.U = kt3Var;
        setContentView(kt3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, n0f.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), n0f.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        v58 v58Var = new v58(this);
        this.S = v58Var;
        this.U.addView(v58Var, n0f.c(-1.0f, -1));
        yt7.e().k(yt7.p4, this);
        this.T.Z();
        z(getIntent(), false, bundle != null, false, uic.t0);
        b0 = this;
    }

    @Override // ns4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            xv7.l0.b(new yq2((ut7) xv7.n(k5.a(i).a), z, this.a0, (byte) 1));
            ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                ul.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        b0 = null;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        this.T.K();
    }

    @Override // ks2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, uic.t0);
    }

    @Override // ns4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T.M();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            ul.r(p1Var);
            this.Z = null;
        }
        if (fma.r.isEmpty()) {
            fma.A = 0;
        } else {
            fma.A = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 11);
            this.Z = p1Var2;
            if (fma.w) {
                ul.f3(p1Var2, 1000L);
            } else {
                int i = fma.x;
                if (i != 0) {
                    ul.f3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        fma.x();
        v58 v58Var = this.S;
        if (v58Var != null) {
            v58Var.k();
        }
        b0 = null;
    }

    @Override // ns4, ks2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            msc.h(iArr, i);
        }
    }

    @Override // ns4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.T.N();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            ul.r(p1Var);
            this.Z = null;
        }
        if (ul.p2(true)) {
            A();
        }
        if (fma.A != 0) {
            fma.A = 0;
            fma.x();
        }
        int visibility = this.S.getVisibility();
        ActionBarLayout actionBarLayout = this.T;
        if (visibility != 0) {
            actionBarLayout.N();
        } else {
            actionBarLayout.l();
            this.S.l();
        }
        b0 = this;
    }

    public final void z(Intent intent, boolean z, boolean z2, boolean z3, int i) {
        gw1 gw1Var;
        boolean z4 = true;
        if (!z3 && (ul.p2(true) || fma.B)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            uic.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", uic.t0);
        this.P = intExtra;
        if (!uic.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            gw1Var = null;
        } else {
            long longExtra = intent.getLongExtra("chatId", 0L);
            long longExtra2 = intent.getLongExtra("userId", 0L);
            Bundle bundle = new Bundle();
            if (longExtra2 != 0) {
                this.a0 = longExtra2;
                bundle.putLong("user_id", longExtra2);
            } else {
                this.a0 = -longExtra;
                bundle.putLong("chat_id", longExtra);
            }
            gw1Var = new gw1(bundle);
            gw1Var.setInBubbleMode(true);
            gw1Var.setCurrentAccount(this.P);
        }
        if (gw1Var == null) {
            finish();
            return;
        }
        yt7.f(this.P).k(yt7.s, Long.valueOf(this.a0));
        this.T.Z();
        this.T.b(-1, gw1Var);
        xv7.l0.b(new yq2((ut7) xv7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.e0();
    }

    @Override // bp5
    public final void a(float f) {
    }

    @Override // bp5
    public final void e(int[] iArr) {
    }

    @Override // bp5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
