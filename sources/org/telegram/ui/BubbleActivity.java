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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class BubbleActivity extends ti0 implements hr5 {
    public static BubbleActivity e0;
    public boolean T;
    public final ArrayList U = new ArrayList();
    public r98 V;
    public ActionBarLayout W;
    public vu3 X;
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
        apa.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().A(false, true);
        } else if (l.F() && l.u().Z) {
            l.u().l(false, true);
        }
        this.V.m(false, -1, -1, null);
        apa.A = true;
        this.V.setDelegate(new ag0(this, (byte) 19));
    }

    @Override // hr5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // hr5
    public final boolean j() {
        return false;
    }

    @Override // hr5
    public final boolean k(ActionBarLayout actionBarLayout) {
        if (actionBarLayout.getFragmentStack().size() > 1) {
            return true;
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                nm.r(o1Var);
                this.c0 = null;
            }
            this.T = true;
            e0 = null;
        }
        finish();
        return false;
    }

    @Override // hr5
    public final boolean l(ActionBarLayout actionBarLayout, ir5 ir5Var) {
        org.telegram.ui.ActionBar.e eVar = ir5Var.a;
        return true;
    }

    @Override // du4, ms2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        vn2 vn2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (vn2Var = themeEditorView.m) != null) {
            vn2Var.x(i, i2, intent);
        }
        if (this.W.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // ms2, android.app.Activity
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

    @Override // ms2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        nm.v(this, configuration);
        nm.w3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // du4, ms2, ls2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new z9((byte) 0));
        if (!apa.q.isEmpty() && !apa.y) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                nm.j2();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!apa.q.isEmpty() && apa.v) {
            apa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = nm.a;
        yle.Q(this);
        yle.H(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.W = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.W.setRemoveActionBarExtraHeight(true);
        vu3 vu3Var = new vu3(this);
        this.X = vu3Var;
        setContentView(vu3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.X.addView(relativeLayout, euh.c(-1.0f, -1));
        relativeLayout.addView(this.W.getView(), euh.w(-1, -1));
        this.X.setParentActionBarLayout(this.W);
        this.W.setDrawerLayoutContainer(this.X);
        this.W.setFragmentStack(this.U);
        this.W.setDelegate(this);
        r98 r98Var = new r98(this);
        this.V = r98Var;
        this.X.addView(r98Var, euh.c(-1.0f, -1));
        ex7.e().k(ex7.t4, this);
        this.W.Z();
        z(getIntent(), false, bundle != null, false, t9f.w0);
        e0 = this;
    }

    @Override // du4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.S;
        if (i != -1) {
            boolean z = false;
            dz7.o0.b(new ar2((ax7) dz7.n(j5.a(i).a), z, this.d0, (byte) 2));
            ConnectionsManager.getInstance(j5.a(this.S).a).setAppPaused(false, false);
        }
        if (!this.T) {
            o1 o1Var = this.c0;
            if (o1Var != null) {
                nm.r(o1Var);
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

    @Override // ms2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, t9f.w0);
    }

    @Override // du4, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.W.M();
        org.telegram.messenger.a.H = true;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            nm.r(o1Var);
            this.c0 = null;
        }
        if (apa.q.isEmpty()) {
            apa.z = 0;
        } else {
            apa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            o1 o1Var2 = new o1(this, (byte) 12);
            this.c0 = o1Var2;
            if (apa.v) {
                nm.i3(o1Var2, 1000L);
            } else {
                int i = apa.w;
                if (i != 0) {
                    nm.i3(o1Var2, (i * 1000) + 1000);
                }
            }
        }
        apa.z();
        r98 r98Var = this.V;
        if (r98Var != null) {
            r98Var.k();
        }
        e0 = null;
    }

    @Override // du4, ms2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (v(i, strArr, iArr)) {
            if (!this.W.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.W.getFragmentStack().get(this.W.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            jlf.h(iArr, i);
        }
    }

    @Override // du4, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.W.N();
        org.telegram.messenger.a.H = false;
        o1 o1Var = this.c0;
        if (o1Var != null) {
            nm.r(o1Var);
            this.c0 = null;
        }
        if (nm.r2(true)) {
            A();
        }
        if (apa.z != 0) {
            apa.z = 0;
            apa.z();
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
        yv1 yv1Var;
        boolean z4 = true;
        if (!z3 && (nm.r2(true) || apa.A)) {
            A();
            this.Y = intent;
            this.Z = z;
            this.b0 = z2;
            this.a0 = i;
            t9f.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", t9f.w0);
        this.S = intExtra;
        if (!t9f.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            yv1Var = null;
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
            yv1Var = new yv1(bundle);
            yv1Var.setInBubbleMode(true);
            yv1Var.setCurrentAccount(this.S);
        }
        if (yv1Var == null) {
            finish();
            return;
        }
        ex7.f(this.S).k(ex7.s, Long.valueOf(this.d0));
        this.W.Z();
        this.W.b(-1, yv1Var);
        dz7.o0.b(new ar2((ax7) dz7.n(j5.a(this.S).a), z4, this.d0, (byte) 2));
        ConnectionsManager.getInstance(j5.a(this.S).a).setAppPaused(false, false);
        this.W.e0();
    }

    @Override // hr5
    public final void a(float f) {
    }

    @Override // hr5
    public final void e(int[] iArr) {
    }

    @Override // hr5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
