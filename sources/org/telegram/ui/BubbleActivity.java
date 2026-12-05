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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class BubbleActivity extends sh0 implements vo5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public n58 S;
    public ActionBarLayout T;
    public gt3 U;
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
        tla.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().B(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        tla.A = true;
        this.S.setDelegate(new bh0(this, (byte) 17));
    }

    @Override // vo5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // vo5
    public final boolean j() {
        return false;
    }

    @Override // vo5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                pl.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        finish();
        return false;
    }

    @Override // vo5
    public final boolean l(ActionBarLayout actionBarLayout, wo5 wo5Var) {
        org.telegram.ui.ActionBar.e eVar = wo5Var.a;
        return true;
    }

    @Override // ls4, gs2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        rn2 rn2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (rn2Var = themeEditorView.m) != null) {
            rn2Var.u(i, i2, intent);
        }
        if (this.T.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // gs2, android.app.Activity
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

    @Override // gs2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        pl.v(this, configuration);
        pl.t3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // ls4, gs2, fs2, android.app.Activity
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
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        gt3 gt3Var = new gt3(this);
        this.U = gt3Var;
        setContentView(gt3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, j0f.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), j0f.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        n58 n58Var = new n58(this);
        this.S = n58Var;
        this.U.addView(n58Var, j0f.c(-1.0f, -1));
        rt7.e().k(rt7.p4, this);
        this.T.Z();
        z(getIntent(), false, bundle != null, false, nic.t0);
        b0 = this;
    }

    @Override // ls4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            qv7.l0.b(new uq2((nt7) qv7.n(k5.a(i).a), z, this.a0, (byte) 1));
            ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                pl.r(p1Var);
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

    @Override // gs2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, nic.t0);
    }

    @Override // ls4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T.M();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            pl.r(p1Var);
            this.Z = null;
        }
        if (tla.q.isEmpty()) {
            tla.z = 0;
        } else {
            tla.z = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 11);
            this.Z = p1Var2;
            if (tla.v) {
                pl.f3(p1Var2, 1000L);
            } else {
                int i = tla.w;
                if (i != 0) {
                    pl.f3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        tla.x();
        n58 n58Var = this.S;
        if (n58Var != null) {
            n58Var.k();
        }
        b0 = null;
    }

    @Override // ls4, gs2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            esc.h(iArr, i);
        }
    }

    @Override // ls4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.T.N();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            pl.r(p1Var);
            this.Z = null;
        }
        if (pl.p2(true)) {
            A();
        }
        if (tla.z != 0) {
            tla.z = 0;
            tla.x();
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
        if (!z3 && (pl.p2(true) || tla.A)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            nic.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", nic.t0);
        this.P = intExtra;
        if (!nic.q(intExtra)) {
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
        rt7.f(this.P).k(rt7.s, Long.valueOf(this.a0));
        this.T.Z();
        this.T.b(-1, bw1Var);
        qv7.l0.b(new uq2((nt7) qv7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.e0();
    }

    @Override // vo5
    public final void a(float f) {
    }

    @Override // vo5
    public final void e(int[] iArr) {
    }

    @Override // vo5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
