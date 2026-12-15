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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class BubbleActivity extends di0 implements cr5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public u78 S;
    public ActionBarLayout T;
    public du3 U;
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
        hoa.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().A(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        hoa.B = true;
        this.S.setDelegate(new mh0(this, (byte) 17));
    }

    @Override // cr5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // cr5
    public final boolean j() {
        return false;
    }

    @Override // cr5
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

    @Override // cr5
    public final boolean l(ActionBarLayout actionBarLayout, dr5 dr5Var) {
        org.telegram.ui.ActionBar.e eVar = dr5Var.a;
        return true;
    }

    @Override // ht4, at2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        mo2 mo2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (mo2Var = themeEditorView.m) != null) {
            mo2Var.w(i, i2, intent);
        }
        if (this.T.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // at2, android.app.Activity
    public final void onBackPressed() {
        if (this.R.size() == 1) {
            super.onBackPressed();
            return;
        }
        if (this.S.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.r0().V0()) {
            PhotoViewer.r0().A(true, false);
        } else {
            this.T.E();
        }
    }

    @Override // at2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        bm.v(this, configuration);
        bm.u3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // ht4, at2, zs2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!hoa.r.isEmpty() && !hoa.z) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                bm.i2();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!hoa.r.isEmpty() && hoa.w) {
            hoa.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = bm.a;
        eyb.P(this);
        eyb.G(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        du3 du3Var = new du3(this);
        this.U = du3Var;
        setContentView(du3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, j3f.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), j3f.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        u78 u78Var = new u78(this);
        this.S = u78Var;
        this.U.addView(u78Var, j3f.c(-1.0f, -1));
        sv7.e().k(sv7.p4, this);
        this.T.Y();
        z(getIntent(), false, bundle != null, false, glc.t0);
        b0 = this;
    }

    @Override // ht4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            qx7.l0.b(new or2((ov7) qx7.n(k5.a(i).a), z, this.a0, (byte) 1));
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
        this.T.J();
    }

    @Override // at2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, glc.t0);
    }

    @Override // ht4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T.L();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            bm.r(p1Var);
            this.Z = null;
        }
        if (hoa.r.isEmpty()) {
            hoa.A = 0;
        } else {
            hoa.A = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 11);
            this.Z = p1Var2;
            if (hoa.w) {
                bm.g3(p1Var2, 1000L);
            } else {
                int i = hoa.x;
                if (i != 0) {
                    bm.g3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        hoa.x();
        u78 u78Var = this.S;
        if (u78Var != null) {
            u78Var.k();
        }
        b0 = null;
    }

    @Override // ht4, at2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            yuc.h(iArr, i);
        }
    }

    @Override // ht4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.T.M();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            bm.r(p1Var);
            this.Z = null;
        }
        if (bm.q2(true)) {
            A();
        }
        if (hoa.A != 0) {
            hoa.A = 0;
            hoa.x();
        }
        int visibility = this.S.getVisibility();
        ActionBarLayout actionBarLayout = this.T;
        if (visibility != 0) {
            actionBarLayout.M();
        } else {
            actionBarLayout.l();
            this.S.l();
        }
        b0 = this;
    }

    public final void z(Intent intent, boolean z, boolean z2, boolean z3, int i) {
        gw1 gw1Var;
        boolean z4 = true;
        if (!z3 && (bm.q2(true) || hoa.B)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            glc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", glc.t0);
        this.P = intExtra;
        if (!glc.q(intExtra)) {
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
        sv7.f(this.P).k(sv7.s, Long.valueOf(this.a0));
        this.T.Y();
        this.T.b(-1, gw1Var);
        qx7.l0.b(new or2((ov7) qx7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.d0();
    }

    @Override // cr5
    public final void a(float f) {
    }

    @Override // cr5
    public final void e(int[] iArr) {
    }

    @Override // cr5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
