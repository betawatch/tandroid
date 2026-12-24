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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class BubbleActivity extends di0 implements pr5 {
    public static BubbleActivity b0;
    public boolean Q;
    public final ArrayList R = new ArrayList();
    public n98 S;
    public ActionBarLayout T;
    public gu3 U;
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
        hqa.v = true;
        if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
            SecretMediaViewer.d().c(false, false);
        } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
            PhotoViewer.s0().C(false, true);
        } else if (o.F() && o.u().W) {
            o.u().l(false, true);
        }
        this.S.m(false, -1, -1, null);
        hqa.A = true;
        this.S.setDelegate(new mh0(this, (byte) 17));
    }

    @Override // pr5
    public final boolean h(org.telegram.ui.ActionBar.e eVar, ActionBarLayout actionBarLayout) {
        return true;
    }

    @Override // pr5
    public final boolean j() {
        return false;
    }

    @Override // pr5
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

    @Override // pr5
    public final boolean l(ActionBarLayout actionBarLayout, qr5 qr5Var) {
        org.telegram.ui.ActionBar.e eVar = qr5Var.a;
        return true;
    }

    @Override // ht4, ys2, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ko2 ko2Var;
        super.onActivityResult(i, i2, intent);
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null && (ko2Var = themeEditorView.m) != null) {
            ko2Var.v(i, i2, intent);
        }
        if (this.T.getFragmentStack().isEmpty()) {
            return;
        }
        ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onActivityResultFragment(i, i2, intent);
    }

    @Override // ys2, android.app.Activity
    public final void onBackPressed() {
        if (this.R.size() == 1) {
            super.onBackPressed();
            return;
        }
        if (this.S.getVisibility() == 0) {
            finish();
        } else if (PhotoViewer.s0().W0()) {
            PhotoViewer.s0().C(true, false);
        } else {
            this.T.F();
        }
    }

    @Override // ys2, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        bm.v(this, configuration);
        bm.v3(getWindow());
        super.onConfigurationChanged(configuration);
    }

    @Override // ht4, ys2, xs2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        org.telegram.messenger.a.v();
        requestWindowFeature(1);
        setTheme(R.style.Theme_TMessages);
        getWindow().setBackgroundDrawable(new ba((byte) 0));
        if (!hqa.q.isEmpty() && !hqa.y) {
            try {
                getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                bm.j2();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        super.onCreate(bundle);
        if (!hqa.q.isEmpty() && hqa.v) {
            hqa.z = (int) (SystemClock.elapsedRealtime() / 1000);
        }
        Typeface typeface = bm.a;
        p0c.Q(this);
        p0c.H(this, false);
        ActionBarLayout actionBarLayout = new ActionBarLayout(this, false);
        this.T = actionBarLayout;
        actionBarLayout.setInBubbleMode(true);
        this.T.setRemoveActionBarExtraHeight(true);
        gu3 gu3Var = new gu3(this);
        this.U = gu3Var;
        setContentView(gu3Var, new ViewGroup.LayoutParams(-1, -1));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.U.addView(relativeLayout, n6f.c(-1.0f, -1));
        relativeLayout.addView(this.T.getView(), n6f.w(-1, -1));
        this.U.setParentActionBarLayout(this.T);
        this.T.setDrawerLayoutContainer(this.U);
        this.T.setFragmentStack(this.R);
        this.T.setDelegate(this);
        n98 n98Var = new n98(this);
        this.S = n98Var;
        this.U.addView(n98Var, n6f.c(-1.0f, -1));
        xw7.e().k(xw7.s4, this);
        this.T.Y();
        z(getIntent(), false, bundle != null, false, znc.t0);
        b0 = this;
    }

    @Override // ht4, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int i = this.P;
        if (i != -1) {
            boolean z = false;
            vy7.l0.b(new mr2((tw7) vy7.n(k5.a(i).a), z, this.a0, (byte) 1));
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

    @Override // ys2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        z(intent, true, false, false, znc.t0);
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
        if (hqa.q.isEmpty()) {
            hqa.z = 0;
        } else {
            hqa.z = (int) (SystemClock.elapsedRealtime() / 1000);
            p1 p1Var2 = new p1(this, (byte) 11);
            this.Z = p1Var2;
            if (hqa.v) {
                bm.h3(p1Var2, 1000L);
            } else {
                int i = hqa.w;
                if (i != 0) {
                    bm.h3(p1Var2, (i * 1000) + 1000);
                }
            }
        }
        hqa.z();
        n98 n98Var = this.S;
        if (n98Var != null) {
            n98Var.k();
        }
        b0 = null;
    }

    @Override // ht4, ys2, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (w(i, strArr, iArr)) {
            if (!this.T.getFragmentStack().isEmpty()) {
                ((org.telegram.ui.ActionBar.e) this.T.getFragmentStack().get(this.T.getFragmentStack().size() - 1)).onRequestPermissionsResultFragment(i, strArr, iArr);
            }
            hyc.h(iArr, i);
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
        if (bm.r2(true)) {
            A();
        }
        if (hqa.z != 0) {
            hqa.z = 0;
            hqa.z();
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
        zv1 zv1Var;
        boolean z4 = true;
        if (!z3 && (bm.r2(true) || hqa.A)) {
            A();
            this.V = intent;
            this.W = z;
            this.Y = z2;
            this.X = i;
            znc.h(i).u(false);
            return;
        }
        int intExtra = intent.getIntExtra("currentAccount", znc.t0);
        this.P = intExtra;
        if (!znc.q(intExtra)) {
            finish();
            return;
        }
        if (intent.getAction() == null || !intent.getAction().startsWith("com.tmessages.openchat")) {
            zv1Var = null;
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
            zv1Var = new zv1(bundle);
            zv1Var.setInBubbleMode(true);
            zv1Var.setCurrentAccount(this.P);
        }
        if (zv1Var == null) {
            finish();
            return;
        }
        xw7.f(this.P).k(xw7.s, Long.valueOf(this.a0));
        this.T.Y();
        this.T.b(-1, zv1Var);
        vy7.l0.b(new mr2((tw7) vy7.n(k5.a(this.P).a), z4, this.a0, (byte) 1));
        ConnectionsManager.getInstance(k5.a(this.P).a).setAppPaused(false, false);
        this.T.d0();
    }

    @Override // pr5
    public final void a(float f) {
    }

    @Override // pr5
    public final void e(int[] iArr) {
    }

    @Override // pr5
    public final void b(ActionBarLayout actionBarLayout, boolean z) {
    }
}
