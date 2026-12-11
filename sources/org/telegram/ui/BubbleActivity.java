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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class BubbleActivity extends di0 implements eq5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public q68 S;
    public ActionBarLayout T;
    public mt3 U;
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
        uma.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
            PhotoViewer.r0().A(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        uma.B = true;
        this.S.setDelegate(new mh0(this, (byte) 17));
    }

    @Override // eq5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // eq5
    public final boolean j() {
        return false;
    }

    @Override // eq5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                am.r(p1Var);
                this.Z = null;
            }
            this.Q = true;
            b0 = null;
        }
        finish();
        return false;
    }

    @Override // eq5
    public final boolean l(ActionBarLayout actionBarLayout, fq5 fq5Var) {
        org.telegram.ui.ActionBar.e eVar = fq5Var.a;
        return true;
    }

    @Override // rs4, os2, android.app.Activity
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

    @Override // os2, android.app.Activity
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
            this.T.F();
        }
    }

    @Override // os2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        am.v(this, configuration);
        am.u3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // rs4, os2, ns2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new aa((byte) 0));
        if (!uma.r.isEmpty() && !uma.z) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                am.i2();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!uma.r.isEmpty() && uma.w) {
            uma.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = am.a;
        jwb.S(this);
        jwb.J(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        mt3 mt3Var = new mt3(this);
        this.U = mt3Var;
        setContentView(mt3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, b1f.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), b1f.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        q68 q68Var = new q68(this);
        this.S = q68Var;
        this.U.addView(q68Var, b1f.c(-1.0f, -1));
        ru7.e().k(ru7.p4, this);
        this.T.Y();
        z(getIntent(), false, bundle != null, false, djc.t0);
        b0 = this;
    }

    @Override // rs4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            pw7.l0.b(new cr2((nu7) pw7.n(k5.a(i).a), z, this.a0, (byte) 1));
            ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        }
        if (!this.Q) {
            p1 p1Var = this.Z;
            if (p1Var != null) {
                am.r(p1Var);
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

    @Override // os2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, djc.t0);
    }

    @Override // rs4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.T.L();
        org.telegram.messenger.a.E = true;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            am.r(p1Var);
            this.Z = null;
        }
        if (uma.r.isEmpty()) {
            uma.A = 0;
        } else {
            uma.A = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 11);
            this.Z = p1Var2;
            if (uma.w) {
                am.g3(p1Var2, 1000L);
            } else {
                int i = uma.x;
                if (i != 0) {
                    am.g3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        uma.x();
        q68 q68Var = this.S;
        if (q68Var != null) {
            q68Var.k();
        }
        b0 = null;
    }

    @Override // rs4, os2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            vsc.h(iArr, i);
        }
    }

    @Override // rs4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.T.M();
        org.telegram.messenger.a.E = false;
        p1 p1Var = this.Z;
        if (p1Var != null) {
            am.r(p1Var);
            this.Z = null;
        }
        if (am.q2(true)) {
            A();
        }
        if (uma.A != 0) {
            uma.A = 0;
            uma.x();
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
        hw1 hw1Var;
        boolean z4 = true;
        if (!z3 && (am.q2(true) || uma.B)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            djc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", djc.t0);
        this.P = intExtra;
        if (!djc.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            hw1Var = null;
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
            hw1Var = new hw1(bundle);
            hw1Var.setInBubbleMode(true);
            hw1Var.setCurrentAccount(this.P);
        }
        if (hw1Var == null) {
            finish();
            return;
        }
        ru7.f(this.P).k(ru7.s, Long.valueOf(this.a0));
        this.T.Y();
        this.T.b(-1, hw1Var);
        pw7.l0.b(new cr2((nu7) pw7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.d0();
    }

    @Override // eq5
    public final void a(float f) {
    }

    @Override // eq5
    public final void e(int[] iArr) {
    }

    @Override // eq5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
