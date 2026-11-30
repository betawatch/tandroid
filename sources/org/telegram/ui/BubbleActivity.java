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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class BubbleActivity extends ug0 implements vm5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public k28 S;
    public ActionBarLayout T;
    public qr3 U;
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
        qia.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().z(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        qia.B = true;
        this.S.setDelegate(new tg0(this, (byte) 16));
    }

    @Override // vm5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // vm5
    public final boolean j() {
        return false;
    }

    @Override // vm5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                hl.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        finish();
        return false;
    }

    @Override // vm5
    public final boolean l(ActionBarLayout actionBarLayout, wm5 wm5Var) {
        org.telegram.ui.ActionBar.e eVar = wm5Var.a;
        return true;
    }

    @Override // mq4, zq2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        km2 km2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (km2Var = themeEditorView.m) != null) {
            km2Var.v(i, i2, intent);
        }
        if (this.T.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // zq2, android.app.Activity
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

    @Override // zq2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        hl.v(this, configuration);
        hl.s3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // mq4, zq2, yq2, android.app.Activity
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
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        qr3 qr3Var = new qr3(this);
        this.U = qr3Var;
        setContentView(qr3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, rwe.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), rwe.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        k28 k28Var = new k28(this);
        this.S = k28Var;
        this.U.addView(k28Var, rwe.c(-1.0f, -1));
        lq7.e().k(lq7.n4, this);
        this.T.Z();
        z(getIntent(), false, bundle != null, false, wec.t0);
        b0 = this;
    }

    @Override // mq4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            ls7.l0.c(new np2((hq7) ls7.n(k5.a(i).a), z, this.a0, (byte) 1));
            ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                hl.r(p1Var);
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

    @Override // zq2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, wec.t0);
    }

    @Override // mq4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T.M();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            hl.r(p1Var);
            this.Z = null;
        }
        if (qia.r.isEmpty()) {
            qia.A = 0;
        } else {
            qia.A = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 10);
            this.Z = p1Var2;
            if (qia.w) {
                hl.e3(p1Var2, 1000L);
            } else {
                int i = qia.x;
                if (i != 0) {
                    hl.e3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        qia.x();
        k28 k28Var = this.S;
        if (k28Var != null) {
            k28Var.k();
        }
        b0 = null;
    }

    @Override // mq4, zq2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            noc.h(iArr, i);
        }
    }

    @Override // mq4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.T.N();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            hl.r(p1Var);
            this.Z = null;
        }
        if (hl.o2(true)) {
            A();
        }
        if (qia.A != 0) {
            qia.A = 0;
            qia.x();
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
        cv1 cv1Var;
        boolean z4 = true;
        if (!z3 && (hl.o2(true) || qia.B)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            wec.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", wec.t0);
        this.P = intExtra;
        if (!wec.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            cv1Var = null;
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
            cv1Var = new cv1(bundle);
            cv1Var.setInBubbleMode(true);
            cv1Var.setCurrentAccount(this.P);
        }
        if (cv1Var == null) {
            finish();
            return;
        }
        lq7.f(this.P).k(lq7.s, Long.valueOf(this.a0));
        this.T.Z();
        this.T.b(-1, cv1Var);
        ls7.l0.c(new np2((hq7) ls7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.e0();
    }

    @Override // vm5
    public final void a(float f) {
    }

    @Override // vm5
    public final void e(int[] iArr) {
    }

    @Override // vm5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
