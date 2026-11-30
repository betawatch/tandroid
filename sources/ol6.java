// default package

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ol6 extends hmc implements hq7, d94 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public iec G;
    public jec H;
    public FrameLayout I;
    public ql6 J;
    public jl0 K;
    public ll6 L;
    public Integer M;
    public gk3 N;
    public m15[] O;
    public int P;
    public int Q;
    public int R;
    public nca S;
    public boolean T;
    public ni5 U;
    public boolean V;
    public final g15 W;
    public final j15 X;
    public final j15 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final fm0 F = new fm0(0, this, v43.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final jl6 b0 = new jl6(this, 0);

    public ol6() {
        if (Build.VERSION.SDK_INT >= 31) {
            j15 j15Var = new j15(null);
            o31 o31Var = new o31(this, false);
            if (j15Var.c == null) {
                j15Var.c = new vd9(j15Var.b, o31Var);
            }
            this.X = j15Var;
            j15 j15Var2 = new j15(null);
            o31 o31Var2 = new o31(this, true);
            if (j15Var2.c == null) {
                j15Var2.c = new vd9(j15Var2.b, o31Var2);
            }
            this.Y = j15Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new g15();
        this.w = getMessagesController().E3();
        this.x = getMessagesController().w();
        s10 s10Var = new s10(this, (byte) 11);
        setBulletinDelegate(s10Var);
        w21.a(this.b, s10Var);
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            k0();
            i0();
        }
    }

    @Override // hmc
    public final e Z(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new ep7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new mfa(ls2.l("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new k91(bundle2);
        }
        if (i == z) {
            gk3 gk3Var = new gk3(ls2.l("hasMainTabs", true));
            this.N = gk3Var;
            gk3Var.K3 = new h44((Object) this, (byte) 16);
            return gk3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", wec.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // hmc, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.h5));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final void c0() {
        j15 j15Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (j15Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        e0();
        d15 f = n05.f();
        if (!f.a) {
            j15Var = null;
        } else if (!f.b || i < 33) {
            j15Var = this.Y;
        }
        if (j15Var != null) {
            j15Var.n(measuredWidth, measuredHeight);
            j15Var.c.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e b0 = b0();
        return b0 != null && b0.canBeginSlide();
    }

    @Override // hmc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        ql6 ql6Var = new ql6(context, this.resourceProvider);
        this.J = ql6Var;
        final byte b = 0;
        ql6Var.setClipChildren(false);
        this.J.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        this.J.setMaxWidth(hl.M(344.0f));
        m15[] m15VarArr = new m15[6];
        this.O = m15VarArr;
        m15VarArr[0] = m15.c(context, this.resourceProvider, l15.r, 2131748453);
        final byte b2 = 1;
        this.O[1] = m15.c(context, this.resourceProvider, l15.h, 2131747974);
        final byte b3 = 2;
        this.O[2] = m15.c(context, this.resourceProvider, l15.f, 2131748452);
        final byte b4 = 3;
        this.O[3] = m15.c(context, this.resourceProvider, l15.s, 2131745215);
        this.O[4] = m15.c(context, this.resourceProvider, l15.n, 2131748454);
        m15[] m15VarArr2 = this.O;
        trb trbVar = this.resourceProvider;
        int i = this.currentAccount;
        m15 m15Var = new m15(context);
        m15Var.a.setText(xd6.M0(2131748451, null));
        m15Var.b.setVisibility(8);
        TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(wec.h(i).e()));
        rb0 rb0Var = new rb0(0, X1);
        de0 de0Var = new de0(context);
        de0Var.g(X1, rb0Var);
        de0Var.setRoundRadius(hl.M(11.0f));
        m15Var.c = de0Var;
        m15Var.addView(de0Var, rwe.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        m15Var.x = xrb.v0(xrb.Tl, trbVar);
        m15Var.s = xrb.v0(xrb.Rl, trbVar);
        m15Var.w = xrb.v0(xrb.Sl, trbVar);
        m15Var.a();
        m15VarArr2[5] = m15Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: kl6
            public final /* synthetic */ ol6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b;
                byte b6 = 3;
                ol6 ol6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (ol6Var.getParentActivity() != null && ol6Var.getParentActivity() != null) {
                            jw5 K = jw5.K(ol6Var, view);
                            K.b(R.drawable.msg_contact_add, xd6.M0(2131748029, null), new jl6(ol6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, xd6.M0(2131743083, null), new jl6(ol6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -hl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = xrb.b0(hl.M(28.0f), ol6Var.getThemedColor(xrb.d6));
                            b0.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (ol6Var.getParentActivity() != null && ol6Var.getParentActivity() != null) {
                            jw5 K2 = jw5.K(ol6Var, view);
                            K2.b(R.drawable.menu_call_create, xd6.M0(2131749236, null), new jl6(ol6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, xd6.M0(2131749068, null), new jl6(ol6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -hl.M(4.0f));
                            ShapeDrawable b02 = xrb.b0(hl.M(28.0f), ol6Var.getThemedColor(xrb.d6));
                            b02.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        ol6Var.q0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: kl6
            public final /* synthetic */ ol6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b2;
                byte b6 = 3;
                ol6 ol6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (ol6Var.getParentActivity() != null && ol6Var.getParentActivity() != null) {
                            jw5 K = jw5.K(ol6Var, view);
                            K.b(R.drawable.msg_contact_add, xd6.M0(2131748029, null), new jl6(ol6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, xd6.M0(2131743083, null), new jl6(ol6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -hl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = xrb.b0(hl.M(28.0f), ol6Var.getThemedColor(xrb.d6));
                            b0.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (ol6Var.getParentActivity() != null && ol6Var.getParentActivity() != null) {
                            jw5 K2 = jw5.K(ol6Var, view);
                            K2.b(R.drawable.menu_call_create, xd6.M0(2131749236, null), new jl6(ol6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, xd6.M0(2131749068, null), new jl6(ol6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -hl.M(4.0f));
                            ShapeDrawable b02 = xrb.b0(hl.M(28.0f), ol6Var.getThemedColor(xrb.d6));
                            b02.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        ol6Var.q0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: kl6
            public final /* synthetic */ ol6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b3;
                byte b6 = 3;
                ol6 ol6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (ol6Var.getParentActivity() != null && ol6Var.getParentActivity() != null) {
                            jw5 K = jw5.K(ol6Var, view);
                            K.b(R.drawable.msg_contact_add, xd6.M0(2131748029, null), new jl6(ol6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, xd6.M0(2131743083, null), new jl6(ol6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -hl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = xrb.b0(hl.M(28.0f), ol6Var.getThemedColor(xrb.d6));
                            b0.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (ol6Var.getParentActivity() != null && ol6Var.getParentActivity() != null) {
                            jw5 K2 = jw5.K(ol6Var, view);
                            K2.b(R.drawable.menu_call_create, xd6.M0(2131749236, null), new jl6(ol6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, xd6.M0(2131749068, null), new jl6(ol6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -hl.M(4.0f));
                            ShapeDrawable b02 = xrb.b0(hl.M(28.0f), ol6Var.getThemedColor(xrb.d6));
                            b02.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        ol6Var.q0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: kl6
            public final /* synthetic */ ol6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b4;
                byte b6 = 3;
                ol6 ol6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (ol6Var.getParentActivity() != null && ol6Var.getParentActivity() != null) {
                            jw5 K = jw5.K(ol6Var, view);
                            K.b(R.drawable.msg_contact_add, xd6.M0(2131748029, null), new jl6(ol6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, xd6.M0(2131743083, null), new jl6(ol6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -hl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = xrb.b0(hl.M(28.0f), ol6Var.getThemedColor(xrb.d6));
                            b0.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (ol6Var.getParentActivity() != null && ol6Var.getParentActivity() != null) {
                            jw5 K2 = jw5.K(ol6Var, view);
                            K2.b(R.drawable.menu_call_create, xd6.M0(2131749236, null), new jl6(ol6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, xd6.M0(2131749068, null), new jl6(ol6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -hl.M(4.0f));
                            ShapeDrawable b02 = xrb.b0(hl.M(28.0f), ol6Var.getThemedColor(xrb.d6));
                            b02.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        ol6Var.q0(view);
                        break;
                }
                return true;
            }
        });
        this.J.Q.add(this.O[0]);
        this.J.Q.add(this.O[1]);
        this.J.Q.add(this.O[2]);
        this.J.Q.add(this.O[4]);
        this.J.Q.add(this.O[5]);
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = c0[i2];
            m15 m15Var2 = this.O[i3];
            m15Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(m15Var2, true, false);
        }
        j0(false);
        t0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(xrb.d6);
        g15 g15Var = this.W;
        g15Var.a(themedColor);
        xmc xmcVar = new xmc(this.b);
        e15 e15Var = this.X;
        if (e15Var == null) {
            e15Var = g15Var;
        }
        e15 e15Var2 = this.Y;
        if (e15Var2 == null) {
            e15Var2 = g15Var;
        }
        ll0 ll0Var = new ll0(e15Var, e15Var2, g15Var);
        i46 i46Var = this.b;
        ll0Var.h = xmcVar;
        ll0Var.i = i46Var;
        ll0Var.k = true;
        jl0 c = ll0Var.c(this.J, cyd.g(this.resourceProvider), false);
        this.K = c;
        c.s(hl.M(28.0f));
        this.K.r(hl.M(7.666f));
        this.J.setBackground(this.K);
        ll0 ll0Var2 = new ll0(g15Var, g15Var, g15Var);
        i46 i46Var2 = this.b;
        ll0Var2.h = xmcVar;
        ll0Var2.i = i46Var2;
        this.L = new ll6(context);
        rl0 rl0Var = new rl0(ll0Var2.c(this.L, null, false));
        rl0Var.b(hl.M(60.0f), true);
        this.L.setBackground(rl0Var);
        this.b.addView(this.L, rwe.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new x00(b2));
        this.I.addView(this.J, rwe.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, rwe.e(-1, -2, 80));
        jec jecVar = new jec(context);
        this.H = jecVar;
        this.b.addView(jecVar, rwe.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        jec jecVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        iec iecVar = new iec(parentActivity, jecVar2);
        this.G = iecVar;
        iecVar.updateAppUpdateViews(this.currentAccount, false);
        l0(false);
        return this.b;
    }

    public final void d0() {
        int themedColor = getThemedColor(xrb.a7);
        int themedColor2 = getThemedColor(xrb.d6);
        gmc gmcVar = this.c;
        this.W.a(fn2.f(gmcVar != null ? gmcVar.p(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        ll6 ll6Var = this.L;
        if (ll6Var != null) {
            ll6Var.invalidate();
        }
        jl0 jl0Var = this.K;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        c0();
        ll6 ll6Var2 = this.L;
        if (ll6Var2 != null) {
            ll6Var2.invalidate();
        }
        ql6 ql6Var = this.J;
        if (ql6Var != null) {
            ql6Var.invalidate();
        }
        m15[] m15VarArr = this.O;
        if (m15VarArr != null) {
            for (m15 m15Var : m15VarArr) {
                m15Var.g();
            }
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        m15 m15Var;
        LaunchActivity launchActivity;
        if (i == lq7.J4 || i == 2) {
            View view = this.fragmentView;
            l0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == lq7.U4) {
            iec iecVar = this.G;
            if (iecVar != null) {
                iecVar.updateFileProgress(null);
                this.G.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == lq7.Y1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = qia.f1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == lq7.Z1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = qia.f1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == lq7.X1) {
            iec iecVar2 = this.G;
            if (iecVar2 != null) {
                iecVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == lq7.T4) {
            iec iecVar3 = this.G;
            if (iecVar3 == null || (launchActivity = LaunchActivity.H1) == null) {
                return;
            }
            iecVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == lq7.w4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                fmc fmcVar = (fmc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && fmcVar != null) {
                    fmcVar.a.clearViews();
                }
            }
            return;
        }
        if (i == lq7.j0) {
            m15[] m15VarArr = this.O;
            if (m15VarArr == null || (m15Var = m15VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = ef7.s1(i4).X1(Long.valueOf(wec.h(i4).e()));
            m15Var.c.g(X1, new rb0(0, X1));
            return;
        }
        if (i == lq7.S5) {
            f0();
        } else if (i == lq7.R3 || i == lq7.i5 || i == lq7.R5) {
            g0();
        }
    }

    public final void e0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        jec jecVar = this.H;
        int height = ((this.b.getHeight() - this.P) - ((jecVar == null || !jecVar.a()) ? 0 : hl.M(44.0f))) - hl.M(8.0f);
        int M = height - hl.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((fmc) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (M >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float M2 = M - hl.M(1.0f);
                    float width = view.getWidth();
                    float M3 = hl.M(1.0f) + height;
                    RectF rectF = this.a0;
                    rectF.set(0.0f, M2, width, M3);
                    eVar.setParentGlass(rectF, this.b0);
                }
            }
        }
    }

    public final void f0() {
        m15 m15Var;
        if (this.J == null || (m15Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            m15Var.e(null, true, false);
            return;
        }
        boolean w = wv2.w();
        if (w) {
            ef7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (wec.h(this.currentAccount).V && !w && ef7.f1().getBoolean("askAboutContacts2", true)) {
            this.O[2].e("!", true, true);
        } else {
            this.O[2].e(null, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0() {
        int currentPosition;
        gmc gmcVar;
        boolean E3 = getMessagesController().E3();
        boolean w = getMessagesController().w();
        Object[] objArr = E3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (gmcVar = this.c) != null && (gmcVar.I || gmcVar.s())) {
                this.y = true;
                return;
            }
            this.w = E3;
            this.x = w;
            boolean[] zArr = this.E;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                fmc fmcVar = (fmc) sparseArray.get(0);
                fmc fmcVar2 = (fmc) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (fmcVar != null) {
                    sparseArray.put(1, fmcVar);
                }
                if (fmcVar2 != null) {
                    sparseArray.put(0, fmcVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                gmc gmcVar2 = this.c;
                if (gmcVar2 != null && this.fragmentView != null && ((currentPosition = gmcVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                    this.c.setPosition(currentPosition == 0 ? 1 : 0);
                }
                boolean z = zArr[0];
                zArr[0] = zArr[1];
                zArr[1] = z;
                zArr[!this.w ? 1 : 0] = true;
            }
            if (objArr2 != false) {
                zArr[2] = true;
            }
            View view = this.fragmentView;
            if (view != null && this.J != null) {
                j0(view.isAttachedToWindow());
                f0();
                if (objArr != false) {
                    t0(this.c.getCurrentPosition(), false);
                }
            }
            h0(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e b0 = b0();
        if (b0 != null) {
            return b0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final xt3 getEdgeToEdgeSupportMode() {
        return xt3.c;
    }

    @Override // hmc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0(boolean z) {
        gmc gmcVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view == null || (gmcVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    a0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (gmcVar.I || gmcVar.s() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    a0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    hl.d3(new jl6(this, (byte) 7));
                } else {
                    this.c.F(this.w ? 1 : 0);
                    t0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void i0() {
        gmc gmcVar = this.c;
        if (gmcVar == null || this.L == null) {
            return;
        }
        float a = 1.0f - xxe.a(Math.abs(3.0f - gmcVar.getPositionAnimated()), 0.0f, 1.0f);
        float S1 = (1.0f - ((1.0f - hl.S1(0.0f, 1.0f, hl.R0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(S1);
        this.L.setTranslationY(a * hl.M(48.0f));
        this.L.setVisibility(S1 > 0.0f ? 0 : 8);
    }

    public final void j0(boolean z) {
        ql6 ql6Var = this.J;
        if (ql6Var != null) {
            ql6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void k0() {
        int M = hl.M(40.0f) + (-(this.H.a() ? hl.M(44.0f) : 0));
        float f = this.F.e;
        this.I.setTranslationY(hl.V1(f, M, r0));
        this.J.setClickable(f > 1.0f);
        this.J.setEnabled(f > 1.0f);
        this.J.setAlpha(f);
        this.J.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void l0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = uh7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.O[0].e(null, false, z);
        } else {
            this.O[0].e(xd6.E(i, ','), false, z);
        }
    }

    public final int m0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void n0(int i, jw5 jw5Var) {
        if (this.currentAccount != i) {
            jw5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    public final void o0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!wec.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!wec.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new ak6(num.intValue()));
        } else {
            if (wec.n()) {
                return;
            }
            showDialog(new s66(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    @Override // hmc, org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        boolean onBackPressed = super.onBackPressed(z);
        if (!onBackPressed || this.c.getCurrentPosition() == (z2 = this.w)) {
            return onBackPressed;
        }
        if (!z) {
            return false;
        }
        this.c.F(z2 ? 1 : 0);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        super.onBeginSlide();
        e b0 = b0();
        if (b0 != null) {
            b0.onBeginSlide();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nca ncaVar = new nca(lq7.f(this.currentAccount), this);
        ncaVar.b(lq7.Y1);
        ncaVar.b(lq7.X1);
        ncaVar.b(lq7.Z1);
        ncaVar.b(lq7.J4);
        ncaVar.b(2);
        ncaVar.b(lq7.j0);
        ncaVar.b(lq7.S5);
        ncaVar.b(lq7.R3);
        ncaVar.b(lq7.i5);
        ncaVar.b(lq7.R5);
        ncaVar.g(lq7.T4);
        ncaVar.g(lq7.U4);
        ncaVar.g(lq7.w4);
        this.S = ncaVar;
        g0();
        return super.onFragmentCreate();
    }

    @Override // hmc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        w21.h(this.b);
        nca ncaVar = this.S;
        if (ncaVar != null) {
            ncaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override // hmc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ni5 ni5Var = this.U;
        if (ni5Var != null) {
            ni5Var.f(true);
        }
    }

    @Override // hmc, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        d0();
        f0();
        l0(true);
        g0();
        h0(false);
        if (this.V) {
            return;
        }
        if (this.U == null && pi5.r.c()) {
            hl.e3(new jl6(this, (byte) 8), 1500L);
        }
        this.V = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        e b0 = b0();
        if (b0 != null) {
            b0.onSlideProgress(z, f);
        }
    }

    @Override // hmc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0() {
        wec userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        lq7.f(this.currentAccount).k(lq7.R5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e b0 = b0();
        if (b0 != null) {
            b0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (wec.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        byte b = 1;
        Collections.sort(arrayList, new lb6(b));
        jw5 K = jw5.K(this, view);
        if (wec.c() < 4) {
            K.b(R.drawable.msg_addbot, xd6.M0(2131754477, null), new jl6(this, b), false);
        }
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int intValue = ((Integer) obj).intValue();
                boolean z = this.currentAccount == intValue;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(0);
                int i3 = xrb.i6;
                Drawable Y = xrb.Y(getThemedColor(i3), 0, 0);
                rsb M = vsb.M(i3);
                trb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                vsb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = wec.h(intValue).f();
                rb0 rb0Var = new rb0((trb) null);
                rb0Var.q(f);
                rj3 rj3Var = new rj3(this, getParentActivity(), z);
                linearLayout.addView(rj3Var, rwe.t(34, 34, 16, 12, 0, 0, 0));
                de0 de0Var = new de0(getParentActivity());
                if (z) {
                    de0Var.setScaleX(0.833f);
                    de0Var.setScaleY(0.833f);
                }
                de0Var.setRoundRadius(hl.M(16.0f));
                de0Var.getImageReceiver().d = intValue;
                de0Var.g(f, rb0Var);
                rj3Var.addView(de0Var, rwe.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                vsb.X(textView, xrb.j5, getResourceProvider());
                textView.setText(jfc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, rwe.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ae((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, rwe.o(lq7.F3, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -hl.M(4.0f));
        ShapeDrawable b0 = xrb.b0(hl.M(28.0f), getThemedColor(xrb.d6));
        b0.getPaint().setShadowLayer(hl.M(6.0f), 0.0f, hl.M(1.0f), xrb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        pi5.r.a();
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final boolean r0(android.view.View r29) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ol6.r0(android.view.View):boolean");
    }

    public final gk3 s0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        gk3 gk3Var = new gk3(bundle);
        this.N = gk3Var;
        gk3Var.K3 = new h44((Object) this, (byte) 16);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new fmc(gk3Var));
        return this.N;
    }

    public final void t0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            m15[] m15VarArr = this.O;
            if (i2 >= m15VarArr.length) {
                return;
            }
            m15VarArr[i2].f(m0(i2) == i, z);
            i2++;
        }
    }

    public final void u0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(m0(i) - f));
            m15 m15Var = this.O[i];
            m15Var.K = max;
            m15Var.J = z;
            m15Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
