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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class BubbleActivity extends uh0 implements mm5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public o18 S;
    public ActionBarLayout T;
    public ls3 U;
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
        rha.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().z(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        rha.B = true;
        this.S.setDelegate(new zg0(this, (byte) 18));
    }

    @Override // mm5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // mm5
    public final boolean j() {
        return false;
    }

    @Override // mm5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                hm.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        finish();
        return false;
    }

    @Override // mm5
    public final boolean l(ActionBarLayout actionBarLayout, nm5 nm5Var) {
        org.telegram.ui.ActionBar.e eVar = nm5Var.a;
        return true;
    }

    @Override // mq4, vr2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        hn2 hn2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (hn2Var = themeEditorView.m) != null) {
            hn2Var.v(i, i2, intent);
        }
        if (this.T.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // vr2, android.app.Activity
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

    @Override // vr2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        hm.v(this, configuration);
        hm.r3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // mq4, vr2, ur2, android.app.Activity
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
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        ls3 ls3Var = new ls3(this);
        this.U = ls3Var;
        setContentView(ls3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, dve.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), dve.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        o18 o18Var = new o18(this);
        this.S = o18Var;
        this.U.addView(o18Var, dve.c(-1.0f, -1));
        op7.e().k(op7.n4, this);
        this.T.Z();
        z(getIntent(), false, bundle != null, false, aec.t0);
        b0 = this;
    }

    @Override // mq4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            nr7.l0.c(new jq2((kp7) nr7.n(k5.a(i).a), z, this.a0, (byte) 1));
            ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                hm.r(p1Var);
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

    @Override // vr2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, aec.t0);
    }

    @Override // mq4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T.M();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            hm.r(p1Var);
            this.Z = null;
        }
        if (rha.r.isEmpty()) {
            rha.A = 0;
        } else {
            rha.A = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 10);
            this.Z = p1Var2;
            if (rha.w) {
                hm.d3(p1Var2, 1000L);
            } else {
                int i = rha.x;
                if (i != 0) {
                    hm.d3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        rha.x();
        o18 o18Var = this.S;
        if (o18Var != null) {
            o18Var.k();
        }
        b0 = null;
    }

    @Override // mq4, vr2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            pnc.h(iArr, i);
        }
    }

    @Override // mq4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.T.N();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            hm.r(p1Var);
            this.Z = null;
        }
        if (hm.n2(true)) {
            A();
        }
        if (rha.A != 0) {
            rha.A = 0;
            rha.x();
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
        zv1 zv1Var;
        boolean z4 = true;
        if (!z3 && (hm.n2(true) || rha.B)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            aec.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", aec.t0);
        this.P = intExtra;
        if (!aec.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            zv1Var = null;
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
            zv1Var = new zv1(bundle);
            zv1Var.setInBubbleMode(true);
            zv1Var.setCurrentAccount(this.P);
        }
        if (zv1Var == null) {
            finish();
            return;
        }
        op7.f(this.P).k(op7.s, Long.valueOf(this.a0));
        this.T.Z();
        this.T.b(-1, zv1Var);
        nr7.l0.c(new jq2((kp7) nr7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.e0();
    }

    @Override // mm5
    public final void a(float f) {
    }

    @Override // mm5
    public final void e(int[] iArr) {
    }

    @Override // mm5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
