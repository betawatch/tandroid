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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class BubbleActivity extends pj0 implements zw5 {
    public static BubbleActivity e0;
    public boolean T;
    public final ArrayList U = new ArrayList();
    public af8 V;
    public ActionBarLayout W;
    public zx3 X;
    public Intent Y;
    public boolean Z;
    public int a0;
    public boolean b0;
    public o1 c0;
    public long d0;

    public final void A() {
        if (this.V == null) {
            return;
        }
        xwa.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        this.V.m(false, -1, -1, null);
        xwa.A = true;
        this.V.setDelegate(new wg0(this, (byte) 19));
    }

    @Override // zw5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // zw5
    public final boolean j() {
        return false;
    }

    @Override // zw5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                cn.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        finish();
        return false;
    }

    @Override // zw5
    public final boolean l(ActionBarLayout actionBarLayout, ax5 ax5Var) {
        org.telegram.ui.ActionBar.e eVar = ax5Var.a;
        return true;
    }

    @Override // fy4, gv2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        pq2 pq2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (pq2Var = themeEditorView.m) != null) {
            pq2Var.v(i, i2, intent);
        }
        if (this.W.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // gv2, android.app.Activity
    public final void onBackPressed() {
        if (this.U.size() == 1) {
            super.onBackPressed();
            return;
        }
        if (this.V.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.r0().W0()) {
            PhotoViewer.r0().C(true, false);
        } else {
            this.W.F();
        }
    }

    @Override // gv2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        cn.v(this, configuration);
        cn.v3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // fy4, gv2, fv2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!xwa.q.isEmpty() && !xwa.y) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                cn.j2();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!xwa.q.isEmpty() && xwa.v) {
            xwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = cn.a;
        d7c.Q(this);
        d7c.H(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.W = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.W.setRemoveActionBarExtraHeight(true);
        zx3 zx3Var = new zx3(this);
        this.X = zx3Var;
        setContentView(zx3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.X.addView(relativeLayout, eff.c(-1.0f, -1));
        relativeLayout.addView(this.W.getView(), eff.w(-1, -1));
        this.X.setParentActionBarLayout(this.W);
        this.W.setDrawerLayoutContainer(this.X);
        this.W.setFragmentStack(this.U);
        this.W.setDelegate(this);
        af8 af8Var = new af8(this);
        this.V = af8Var;
        this.X.addView(af8Var, eff.c(-1.0f, -1));
        v28.e().k(v28.t4, this);
        this.W.Z();
        z(getIntent(), false, bundle != null, false, yuc.w0);
        e0 = this;
    }

    @Override // fy4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.S;
        if (i != -1) {
            boolean z = false;
            t48.o0.b(new ut2((r28) t48.n(k5.a(i).a), z, this.d0, (byte) 2));
            ConnectionsManager.getInstance(k5.a(this.S).a).setAppPaused(false, false);
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                cn.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        e0 = null;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        this.W.K();
    }

    @Override // gv2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, yuc.w0);
    }

    @Override // fy4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.W.M();
        org.telegram.messenger.a.H = true;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            cn.r(o1Var);
            this.c0 = null;
        }
        if (xwa.q.isEmpty()) {
            xwa.z = 0;
        } else {
            xwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            o1 o1Var2 = new o1(this, (byte) 11);
            this.c0 = o1Var2;
            if (xwa.v) {
                cn.h3(o1Var2, 1000L);
            } else {
                int i = xwa.w;
                if (i != 0) {
                    cn.h3(o1Var2, (i * 1000) + 1000);
                }
            }
        }
        xwa.z();
        af8 af8Var = this.V;
        if (af8Var != null) {
            af8Var.k();
        }
        e0 = null;
    }

    @Override // fy4, gv2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.W.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            h6d.h(iArr, i);
        }
    }

    @Override // fy4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.W.N();
        org.telegram.messenger.a.H = false;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            cn.r(o1Var);
            this.c0 = null;
        }
        if (cn.r2(true)) {
            A();
        }
        if (xwa.z != 0) {
            xwa.z = 0;
            xwa.z();
        }
        int visibility = this.V.getVisibility();
        ActionBarLayout actionBarLayout = this.W;
        if (visibility != 0) {
            actionBarLayout.N();
        } else {
            actionBarLayout.m();
            this.V.l();
        }
        e0 = this;
    }

    public final void z(Intent intent, boolean z, boolean z2, boolean z3, int i) {
        wx1 wx1Var;
        boolean z4 = true;
        if (!z3 && (cn.r2(true) || xwa.A)) {
            A();
            this.Y = intent;
            this.Z = z;
            this.b0 = z2;
            this.a0 = i;
            yuc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", yuc.w0);
        this.S = intExtra;
        if (!yuc.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            wx1Var = null;
        } else {
            long longExtra = intent.getLongExtra("chatId", 0L);
            long longExtra2 = intent.getLongExtra("userId", 0L);
            Bundle bundle = new Bundle();
            if (longExtra2 != 0) {
                this.d0 = longExtra2;
                bundle.putLong("user_id", longExtra2);
            } else {
                this.d0 = -longExtra;
                bundle.putLong("chat_id", longExtra);
            }
            wx1Var = new wx1(bundle);
            wx1Var.setInBubbleMode(true);
            wx1Var.setCurrentAccount(this.S);
        }
        if (wx1Var == null) {
            finish();
            return;
        }
        v28.f(this.S).k(v28.s, Long.valueOf(this.d0));
        this.W.Z();
        this.W.b(-1, wx1Var);
        t48.o0.b(new ut2((r28) t48.n(k5.a(this.S).a), z4, this.d0, (byte) 2));
        ConnectionsManager.getInstance(k5.a(this.S).a).setAppPaused(false, false);
        this.W.e0();
    }

    @Override // zw5
    public final void a(float f) {
    }

    @Override // zw5
    public final void e(int[] iArr) {
    }

    @Override // zw5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
