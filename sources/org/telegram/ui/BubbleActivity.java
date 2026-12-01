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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class BubbleActivity extends eh0 implements tn5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public o38 S;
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
        vja.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().A(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        vja.B = true;
        this.S.setDelegate(new ng0(this, (byte) 17));
    }

    @Override // tn5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // tn5
    public final boolean j() {
        return false;
    }

    @Override // tn5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                gl.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        finish();
        return false;
    }

    @Override // tn5
    public final boolean l(ActionBarLayout actionBarLayout, un5 un5Var) {
        org.telegram.ui.ActionBar.e eVar = un5Var.a;
        return true;
    }

    @Override // jr4, sr2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        dn2 dn2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (dn2Var = themeEditorView.m) != null) {
            dn2Var.s(i, i2, intent);
        }
        if (this.T.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // sr2, android.app.Activity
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
            this.T.G();
        }
    }

    @Override // sr2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        gl.v(this, configuration);
        gl.s3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // jr4, sr2, rr2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new x9((byte) 0));
        if (!vja.r.isEmpty() && !vja.z) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                gl.g2();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!vja.r.isEmpty() && vja.w) {
            vja.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = gl.a;
        ctb.S(this);
        ctb.J(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        ls3 ls3Var = new ls3(this);
        this.U = ls3Var;
        setContentView(ls3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, uxe.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), uxe.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        o38 o38Var = new o38(this);
        this.S = o38Var;
        this.U.addView(o38Var, uxe.c(-1.0f, -1));
        nr7.e().k(nr7.n4, this);
        this.T.Z();
        z(getIntent(), false, bundle != null, false, bgc.t0);
        b0 = this;
    }

    @Override // jr4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            ot7.l0.c(new gq2((jr7) ot7.n(k5.a(i).a), z, this.a0, (byte) 1));
            ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                gl.r(p1Var);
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

    @Override // sr2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, bgc.t0);
    }

    @Override // jr4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T.M();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            gl.r(p1Var);
            this.Z = null;
        }
        if (vja.r.isEmpty()) {
            vja.A = 0;
        } else {
            vja.A = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 11);
            this.Z = p1Var2;
            if (vja.w) {
                gl.e3(p1Var2, 1000L);
            } else {
                int i = vja.x;
                if (i != 0) {
                    gl.e3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        vja.x();
        o38 o38Var = this.S;
        if (o38Var != null) {
            o38Var.k();
        }
        b0 = null;
    }

    @Override // jr4, sr2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            spc.h(iArr, i);
        }
    }

    @Override // jr4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.T.N();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            gl.r(p1Var);
            this.Z = null;
        }
        if (gl.o2(true)) {
            A();
        }
        if (vja.A != 0) {
            vja.A = 0;
            vja.x();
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
        ov1 ov1Var;
        boolean z4 = true;
        if (!z3 && (gl.o2(true) || vja.B)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            bgc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", bgc.t0);
        this.P = intExtra;
        if (!bgc.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            ov1Var = null;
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
            ov1Var = new ov1(bundle);
            ov1Var.setInBubbleMode(true);
            ov1Var.setCurrentAccount(this.P);
        }
        if (ov1Var == null) {
            finish();
            return;
        }
        nr7.f(this.P).k(nr7.s, Long.valueOf(this.a0));
        this.T.Z();
        this.T.b(-1, ov1Var);
        ot7.l0.c(new gq2((jr7) ot7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.e0();
    }

    @Override // tn5
    public final void a(float f) {
    }

    @Override // tn5
    public final void e(int[] iArr) {
    }

    @Override // tn5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
