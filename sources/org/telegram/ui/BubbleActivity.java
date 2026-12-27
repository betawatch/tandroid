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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class BubbleActivity extends mj0 implements sw5 {
    public static BubbleActivity e0;
    public boolean T;
    public final ArrayList U = new ArrayList();
    public ve8 V;
    public ActionBarLayout W;
    public ux3 X;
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
        pwa.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        this.V.m(false, -1, -1, null);
        pwa.A = true;
        this.V.setDelegate(new tg0(this, (byte) 19));
    }

    @Override // sw5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // sw5
    public final boolean j() {
        return false;
    }

    @Override // sw5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                an.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        finish();
        return false;
    }

    @Override // sw5
    public final boolean l(ActionBarLayout actionBarLayout, tw5 tw5Var) {
        org.telegram.ui.ActionBar.e eVar = tw5Var.a;
        return true;
    }

    @Override // ay4, zu2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        iq2 iq2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (iq2Var = themeEditorView.m) != null) {
            iq2Var.s(i, i2, intent);
        }
        if (this.W.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // zu2, android.app.Activity
    public final void onBackPressed() {
        if (this.U.size() == 1) {
            super.onBackPressed();
            return;
        }
        if (this.V.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.s0().W0()) {
            PhotoViewer.s0().B(true, false);
        } else {
            this.W.F();
        }
    }

    @Override // zu2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        an.v(this, configuration);
        an.w3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // ay4, zu2, yu2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!pwa.q.isEmpty() && !pwa.y) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                an.j2();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!pwa.q.isEmpty() && pwa.v) {
            pwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = an.a;
        fqd.Q(this);
        fqd.H(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.W = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.W.setRemoveActionBarExtraHeight(true);
        ux3 ux3Var = new ux3(this);
        this.X = ux3Var;
        setContentView(ux3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.X.addView(relativeLayout, hyg.c(-1.0f, -1));
        relativeLayout.addView(this.W.getView(), hyg.w(-1, -1));
        this.X.setParentActionBarLayout(this.W);
        this.W.setDrawerLayoutContainer(this.X);
        this.W.setFragmentStack(this.U);
        this.W.setDelegate(this);
        ve8 ve8Var = new ve8(this);
        this.V = ve8Var;
        this.X.addView(ve8Var, hyg.c(-1.0f, -1));
        q28.e().k(q28.t4, this);
        this.W.Z();
        z(getIntent(), false, bundle != null, false, aee.w0);
        e0 = this;
    }

    @Override // ay4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.S;
        if (i != -1) {
            boolean z = false;
            o48.o0.b(new nt2((m28) o48.n(k5.a(i).a), z, this.d0, (byte) 2));
            ConnectionsManager.getInstance(k5.a(this.S).a).setAppPaused(false, false);
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                an.r(o1Var);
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

    @Override // zu2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, aee.w0);
    }

    @Override // ay4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.W.M();
        org.telegram.messenger.a.H = true;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            an.r(o1Var);
            this.c0 = null;
        }
        if (pwa.q.isEmpty()) {
            pwa.z = 0;
        } else {
            pwa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            o1 o1Var2 = new o1(this, (byte) 11);
            this.c0 = o1Var2;
            if (pwa.v) {
                an.i3(o1Var2, 1000L);
            } else {
                int i = pwa.w;
                if (i != 0) {
                    an.i3(o1Var2, (i * 1000) + 1000);
                }
            }
        }
        pwa.z();
        ve8 ve8Var = this.V;
        if (ve8Var != null) {
            ve8Var.k();
        }
        e0 = null;
    }

    @Override // ay4, zu2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (v(i, strArr, iArr)) {
            if (!this.W.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            jpe.h(iArr, i);
        }
    }

    @Override // ay4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.W.N();
        org.telegram.messenger.a.H = false;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            an.r(o1Var);
            this.c0 = null;
        }
        if (an.r2(true)) {
            A();
        }
        if (pwa.z != 0) {
            pwa.z = 0;
            pwa.z();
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
        qx1 qx1Var;
        boolean z4 = true;
        if (!z3 && (an.r2(true) || pwa.A)) {
            A();
            this.Y = intent;
            this.Z = z;
            this.b0 = z2;
            this.a0 = i;
            aee.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", aee.w0);
        this.S = intExtra;
        if (!aee.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            qx1Var = null;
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
            qx1Var = new qx1(bundle);
            qx1Var.setInBubbleMode(true);
            qx1Var.setCurrentAccount(this.S);
        }
        if (qx1Var == null) {
            finish();
            return;
        }
        q28.f(this.S).k(q28.s, Long.valueOf(this.d0));
        this.W.Z();
        this.W.b(-1, qx1Var);
        o48.o0.b(new nt2((m28) o48.n(k5.a(this.S).a), z4, this.d0, (byte) 2));
        ConnectionsManager.getInstance(k5.a(this.S).a).setAppPaused(false, false);
        this.W.e0();
    }

    @Override // sw5
    public final void a(float f) {
    }

    @Override // sw5
    public final void e(int[] iArr) {
    }

    @Override // sw5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
