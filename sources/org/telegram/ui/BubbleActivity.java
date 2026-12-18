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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class BubbleActivity extends pi0 implements wv5 {
    public static BubbleActivity e0;
    public boolean T;
    public final ArrayList U = new ArrayList();
    public me8 V;
    public ActionBarLayout W;
    public tw3 X;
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
        hwa.w = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
            PhotoViewer.q0().A(false, true);
        } else if (o.F() && o.u().Z) {
            o.u().l(false, true);
        }
        this.V.m(false, -1, -1, null);
        hwa.B = true;
        this.V.setDelegate(new xh0(this, (byte) 17));
    }

    @Override // wv5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // wv5
    public final boolean j() {
        return false;
    }

    @Override // wv5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                cm.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        finish();
        return false;
    }

    @Override // wv5
    public final boolean l(ActionBarLayout actionBarLayout, xv5 xv5Var) {
        org.telegram.ui.ActionBar.e eVar = xv5Var.a;
        return true;
    }

    @Override // dx4, fu2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        pp2 pp2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (pp2Var = themeEditorView.m) != null) {
            pp2Var.v(i, i2, intent);
        }
        if (this.W.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // fu2, android.app.Activity
    public final void onBackPressed() {
        if (this.U.size() == 1) {
            super.onBackPressed();
            return;
        }
        if (this.V.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.q0().V0()) {
            PhotoViewer.q0().A(true, false);
        } else {
            this.W.E();
        }
    }

    @Override // fu2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        cm.v(this, configuration);
        cm.u3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // dx4, fu2, eu2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!hwa.r.isEmpty() && !hwa.z) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                cm.i2();
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!hwa.r.isEmpty() && hwa.w) {
            hwa.A = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = cm.a;
        j6c.P(this);
        j6c.G(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.W = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.W.setRemoveActionBarExtraHeight(true);
        tw3 tw3Var = new tw3(this);
        this.X = tw3Var;
        setContentView(tw3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.X.addView(relativeLayout, zdf.c(-1.0f, -1));
        relativeLayout.addView(this.W.getView(), zdf.w(-1, -1));
        this.X.setParentActionBarLayout(this.W);
        this.W.setDrawerLayoutContainer(this.X);
        this.W.setFragmentStack(this.U);
        this.W.setDelegate(this);
        me8 me8Var = new me8(this);
        this.V = me8Var;
        this.X.addView(me8Var, zdf.c(-1.0f, -1));
        v18.e().k(v18.p4, this);
        this.W.Y();
        z(getIntent(), false, bundle != null, false, ztc.w0);
        e0 = this;
    }

    @Override // dx4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.S;
        if (i != -1) {
            boolean z = false;
            t38.o0.b(new ts2((r18) t38.n(k5.a(i).a), z, this.d0, (byte) 2));
            ConnectionsManager.getInstance(k5.a(this.S).a).setAppPaused(false, false);
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                cm.r(o1Var);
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
        this.W.J();
    }

    @Override // fu2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, ztc.w0);
    }

    @Override // dx4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.W.L();
        org.telegram.messenger.a.H = true;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            cm.r(o1Var);
            this.c0 = null;
        }
        if (hwa.r.isEmpty()) {
            hwa.A = 0;
        } else {
            hwa.A = (int) (SystemClock.elapsedRealtime() / 1000);
            o1 o1Var2 = new o1(this, (byte) 11);
            this.c0 = o1Var2;
            if (hwa.w) {
                cm.g3(o1Var2, 1000L);
            } else {
                int i = hwa.x;
                if (i != 0) {
                    cm.g3(o1Var2, (i * 1000) + 1000);
                }
            }
        }
        hwa.x();
        me8 me8Var = this.V;
        if (me8Var != null) {
            me8Var.k();
        }
        e0 = null;
    }

    @Override // dx4, fu2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.W.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            i5d.h(iArr, i);
        }
    }

    @Override // dx4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.W.M();
        org.telegram.messenger.a.H = false;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            cm.r(o1Var);
            this.c0 = null;
        }
        if (cm.q2(true)) {
            A();
        }
        if (hwa.A != 0) {
            hwa.A = 0;
            hwa.x();
        }
        int visibility = this.V.getVisibility();
        ActionBarLayout actionBarLayout = this.W;
        if (visibility != 0) {
            actionBarLayout.M();
        } else {
            actionBarLayout.l();
            this.V.l();
        }
        e0 = this;
    }

    public final void z(Intent intent, boolean z, boolean z2, boolean z3, int i) {
        zw1 zw1Var;
        boolean z4 = true;
        if (!z3 && (cm.q2(true) || hwa.B)) {
            A();
            this.Y = intent;
            this.Z = z;
            this.b0 = z2;
            this.a0 = i;
            ztc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", ztc.w0);
        this.S = intExtra;
        if (!ztc.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            zw1Var = null;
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
            zw1Var = new zw1(bundle);
            zw1Var.setInBubbleMode(true);
            zw1Var.setCurrentAccount(this.S);
        }
        if (zw1Var == null) {
            finish();
            return;
        }
        v18.f(this.S).k(v18.s, Long.valueOf(this.d0));
        this.W.Y();
        this.W.b(-1, zw1Var);
        t38.o0.b(new ts2((r18) t38.n(k5.a(this.S).a), z4, this.d0, (byte) 2));
        ConnectionsManager.getInstance(k5.a(this.S).a).setAppPaused(false, false);
        this.W.d0();
    }

    @Override // wv5
    public final void a(float f) {
    }

    @Override // wv5
    public final void e(int[] iArr) {
    }

    @Override // wv5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
