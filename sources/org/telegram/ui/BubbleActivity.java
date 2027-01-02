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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class BubbleActivity extends mi0 implements dm5 {
    public static BubbleActivity e0;
    public boolean T;
    public final ArrayList U = new ArrayList();
    public q28 V;
    public ActionBarLayout W;
    public vr3 X;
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
        yda.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        this.V.m(false, -1, -1, null);
        yda.A = true;
        this.V.setDelegate(new tf0(this, (byte) 19));
    }

    @Override // dm5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // dm5
    public final boolean j() {
        return false;
    }

    @Override // dm5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                pm.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        finish();
        return false;
    }

    @Override // dm5
    public final boolean l(ActionBarLayout actionBarLayout, em5 em5Var) {
        org.telegram.ui.ActionBar.e eVar = em5Var.a;
        return true;
    }

    @Override // vp4, aq2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ll2 ll2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (ll2Var = themeEditorView.m) != null) {
            ll2Var.z(i, i2, intent);
        }
        if (this.W.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // aq2, android.app.Activity
    public final void onBackPressed() {
        if (this.U.size() == 1) {
            super.onBackPressed();
            return;
        }
        if (this.V.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(true, false);
        } else {
            this.W.F();
        }
    }

    @Override // aq2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        pm.v(this, configuration);
        pm.w3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // vp4, aq2, zp2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!yda.q.isEmpty() && !yda.y) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                pm.j2();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!yda.q.isEmpty() && yda.v) {
            yda.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = pm.a;
        eve.Q(this);
        eve.H(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.W = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.W.setRemoveActionBarExtraHeight(true);
        vr3 vr3Var = new vr3(this);
        this.X = vr3Var;
        setContentView(vr3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.X.addView(relativeLayout, f2i.c(-1.0f, -1));
        relativeLayout.addView(this.W.getView(), f2i.w(-1, -1));
        this.X.setParentActionBarLayout(this.W);
        this.W.setDrawerLayoutContainer(this.X);
        this.W.setFragmentStack(this.U);
        this.W.setDelegate(this);
        q28 q28Var = new q28(this);
        this.V = q28Var;
        this.X.addView(q28Var, f2i.c(-1.0f, -1));
        jq7.e().k(jq7.t4, this);
        this.W.Z();
        z(getIntent(), false, bundle != null, false, yhf.w0);
        e0 = this;
    }

    @Override // vp4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.S;
        if (i != -1) {
            boolean z = false;
            is7.o0.b(new po2((fq7) is7.o(l5.a(i).a), z, this.d0, (byte) 2));
            ConnectionsManager.getInstance(l5.a(this.S).a).setAppPaused(false, false);
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                pm.r(o1Var);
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

    @Override // aq2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, yhf.w0);
    }

    @Override // vp4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.W.M();
        org.telegram.messenger.a.H = true;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            pm.r(o1Var);
            this.c0 = null;
        }
        if (yda.q.isEmpty()) {
            yda.z = 0;
        } else {
            yda.z = (int) (SystemClock.elapsedRealtime() / 1000);
            o1 o1Var2 = new o1(this, (byte) 12);
            this.c0 = o1Var2;
            if (yda.v) {
                pm.i3(o1Var2, 1000L);
            } else {
                int i = yda.w;
                if (i != 0) {
                    pm.i3(o1Var2, (i * 1000) + 1000);
                }
            }
        }
        yda.z();
        q28 q28Var = this.V;
        if (q28Var != null) {
            q28Var.k();
        }
        e0 = null;
    }

    @Override // vp4, aq2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (v(i, strArr, iArr)) {
            if (!this.W.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            ktf.h(iArr, i);
        }
    }

    @Override // vp4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.W.N();
        org.telegram.messenger.a.H = false;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            pm.r(o1Var);
            this.c0 = null;
        }
        if (pm.r2(true)) {
            A();
        }
        if (yda.z != 0) {
            yda.z = 0;
            yda.z();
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
        ku1 ku1Var;
        boolean z4 = true;
        if (!z3 && (pm.r2(true) || yda.A)) {
            A();
            this.Y = intent;
            this.Z = z;
            this.b0 = z2;
            this.a0 = i;
            yhf.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", yhf.w0);
        this.S = intExtra;
        if (!yhf.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            ku1Var = null;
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
            ku1Var = new ku1(bundle);
            ku1Var.setInBubbleMode(true);
            ku1Var.setCurrentAccount(this.S);
        }
        if (ku1Var == null) {
            finish();
            return;
        }
        jq7.f(this.S).k(jq7.s, Long.valueOf(this.d0));
        this.W.Z();
        this.W.b(-1, ku1Var);
        is7.o0.b(new po2((fq7) is7.o(l5.a(this.S).a), z4, this.d0, (byte) 2));
        ConnectionsManager.getInstance(l5.a(this.S).a).setAppPaused(false, false);
        this.W.e0();
    }

    @Override // dm5
    public final void a(float f) {
    }

    @Override // dm5
    public final void e(int[] iArr) {
    }

    @Override // dm5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
