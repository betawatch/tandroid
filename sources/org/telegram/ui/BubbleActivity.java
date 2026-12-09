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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class BubbleActivity extends ci0 implements fq5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public b78 S;
    public ActionBarLayout T;
    public ot3 U;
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
        bna.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().B(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        bna.B = true;
        this.S.setDelegate(new lh0(this, (byte) 17));
    }

    @Override // fq5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // fq5
    public final boolean j() {
        return false;
    }

    @Override // fq5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                bm.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        finish();
        return false;
    }

    @Override // fq5
    public final boolean l(ActionBarLayout actionBarLayout, gq5 gq5Var) {
        org.telegram.ui.ActionBar.e eVar = gq5Var.a;
        return true;
    }

    @Override // ts4, ps2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ao2 ao2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (ao2Var = themeEditorView.m) != null) {
            ao2Var.x(i, i2, intent);
        }
        if (this.T.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // ps2, android.app.Activity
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

    @Override // ps2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        bm.v(this, configuration);
        bm.u3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // ts4, ps2, os2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new aa((byte) 0));
        if (!bna.r.isEmpty() && !bna.z) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                bm.i2();
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!bna.r.isEmpty() && bna.w) {
            bna.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = bm.a;
        nwb.S(this);
        nwb.J(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        ot3 ot3Var = new ot3(this);
        this.U = ot3Var;
        setContentView(ot3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, k1f.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), k1f.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        b78 b78Var = new b78(this);
        this.S = b78Var;
        this.U.addView(b78Var, k1f.c(-1.0f, -1));
        dv7.e().k(dv7.p4, this);
        this.T.Z();
        z(getIntent(), false, bundle != null, false, njc.t0);
        b0 = this;
    }

    @Override // ts4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            cx7.l0.b(new dr2((zu7) cx7.n(k5.a(i).a), z, this.a0, (byte) 1));
            ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                bm.r(p1Var);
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

    @Override // ps2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, njc.t0);
    }

    @Override // ts4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T.M();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            bm.r(p1Var);
            this.Z = null;
        }
        if (bna.r.isEmpty()) {
            bna.A = 0;
        } else {
            bna.A = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 11);
            this.Z = p1Var2;
            if (bna.w) {
                bm.g3(p1Var2, 1000L);
            } else {
                int i = bna.x;
                if (i != 0) {
                    bm.g3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        bna.x();
        b78 b78Var = this.S;
        if (b78Var != null) {
            b78Var.k();
        }
        b0 = null;
    }

    @Override // ts4, ps2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            etc.h(iArr, i);
        }
    }

    @Override // ts4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.T.N();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            bm.r(p1Var);
            this.Z = null;
        }
        if (bm.q2(true)) {
            A();
        }
        if (bna.A != 0) {
            bna.A = 0;
            bna.x();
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
        kw1 kw1Var;
        boolean z4 = true;
        if (!z3 && (bm.q2(true) || bna.B)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            njc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", njc.t0);
        this.P = intExtra;
        if (!njc.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            kw1Var = null;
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
            kw1Var = new kw1(bundle);
            kw1Var.setInBubbleMode(true);
            kw1Var.setCurrentAccount(this.P);
        }
        if (kw1Var == null) {
            finish();
            return;
        }
        dv7.f(this.P).k(dv7.s, Long.valueOf(this.a0));
        this.T.Z();
        this.T.b(-1, kw1Var);
        cx7.l0.b(new dr2((zu7) cx7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.e0();
    }

    @Override // fq5
    public final void a(float f) {
    }

    @Override // fq5
    public final void e(int[] iArr) {
    }

    @Override // fq5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
