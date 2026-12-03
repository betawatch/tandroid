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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class BubbleActivity extends rh0 implements mo5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public d48 S;
    public ActionBarLayout T;
    public et3 U;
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
        lka.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().z(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        lka.A = true;
        this.S.setDelegate(new ah0(this, (byte) 17));
    }

    @Override // mo5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // mo5
    public final boolean j() {
        return false;
    }

    @Override // mo5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                ol.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        finish();
        return false;
    }

    @Override // mo5
    public final boolean l(ActionBarLayout actionBarLayout, no5 no5Var) {
        org.telegram.ui.ActionBar.e eVar = no5Var.a;
        return true;
    }

    @Override // bs4, fs2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        rn2 rn2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (rn2Var = themeEditorView.m) != null) {
            rn2Var.v(i, i2, intent);
        }
        if (this.T.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // fs2, android.app.Activity
    public final void onBackPressed() {
        if (this.R.size() == 1) {
            super.onBackPressed();
            return;
        }
        if (this.S.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.r0().V0()) {
            PhotoViewer.r0().z(true, false);
        } else {
            this.T.G();
        }
    }

    @Override // fs2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        ol.v(this, configuration);
        ol.s3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // bs4, fs2, es2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new y9((byte) 0));
        if (!lka.q.isEmpty() && !lka.y) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                ol.g2();
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!lka.q.isEmpty() && lka.v) {
            lka.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = ol.a;
        wtb.S(this);
        wtb.J(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        et3 et3Var = new et3(this);
        this.U = et3Var;
        setContentView(et3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, sye.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), sye.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        d48 d48Var = new d48(this);
        this.S = d48Var;
        this.U.addView(d48Var, sye.c(-1.0f, -1));
        ds7.e().k(ds7.n4, this);
        this.T.Z();
        z(getIntent(), false, bundle != null, false, xgc.t0);
        b0 = this;
    }

    @Override // bs4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            eu7.l0.c(new tq2((zr7) eu7.n(k5.a(i).a), z, this.a0, (byte) 1));
            ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                ol.r(p1Var);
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

    @Override // fs2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, xgc.t0);
    }

    @Override // bs4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T.M();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            ol.r(p1Var);
            this.Z = null;
        }
        if (lka.q.isEmpty()) {
            lka.z = 0;
        } else {
            lka.z = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 11);
            this.Z = p1Var2;
            if (lka.v) {
                ol.e3(p1Var2, 1000L);
            } else {
                int i = lka.w;
                if (i != 0) {
                    ol.e3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        lka.x();
        d48 d48Var = this.S;
        if (d48Var != null) {
            d48Var.k();
        }
        b0 = null;
    }

    @Override // bs4, fs2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            pqc.h(iArr, i);
        }
    }

    @Override // bs4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.T.N();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            ol.r(p1Var);
            this.Z = null;
        }
        if (ol.o2(true)) {
            A();
        }
        if (lka.z != 0) {
            lka.z = 0;
            lka.x();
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
        bw1 bw1Var;
        boolean z4 = true;
        if (!z3 && (ol.o2(true) || lka.A)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            xgc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", xgc.t0);
        this.P = intExtra;
        if (!xgc.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            bw1Var = null;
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
            bw1Var = new bw1(bundle);
            bw1Var.setInBubbleMode(true);
            bw1Var.setCurrentAccount(this.P);
        }
        if (bw1Var == null) {
            finish();
            return;
        }
        ds7.f(this.P).k(ds7.s, Long.valueOf(this.a0));
        this.T.Z();
        this.T.b(-1, bw1Var);
        eu7.l0.c(new tq2((zr7) eu7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.e0();
    }

    @Override // mo5
    public final void a(float f) {
    }

    @Override // mo5
    public final void e(int[] iArr) {
    }

    @Override // mo5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
