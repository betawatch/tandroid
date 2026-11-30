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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kk6 extends zkc implements ap7, b94 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public bdc G;
    public cdc H;
    public FrameLayout I;
    public mk6 J;
    public jl0 K;
    public hk6 L;
    public Integer M;
    public dk3 N;
    public r05[] O;
    public int P;
    public int Q;
    public int R;
    public hba S;
    public boolean T;
    public jh5 U;
    public boolean V;
    public final l05 W;
    public final o05 X;
    public final o05 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final fm0 F = new fm0(0, this, t43.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final fk6 b0 = new fk6(this, 0);

    public kk6() {
        if (Build.VERSION.SDK_INT >= 31) {
            o05 o05Var = new o05(null);
            o31 o31Var = new o31(this, false);
            if (o05Var.c == null) {
                o05Var.c = new oc9(o05Var.b, o31Var);
            }
            this.X = o05Var;
            o05 o05Var2 = new o05(null);
            o31 o31Var2 = new o31(this, true);
            if (o05Var2.c == null) {
                o05Var2.c = new oc9(o05Var2.b, o31Var2);
            }
            this.Y = o05Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new l05();
        this.w = getMessagesController().E3();
        this.x = getMessagesController().w();
        s10 s10Var = new s10(this, (byte) 11);
        setBulletinDelegate(s10Var);
        w21.a(this.b, s10Var);
    }

    @Override // zkc
    public final e Y(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new zn7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new gea(ks2.l("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new k91(bundle2);
        }
        if (i == z) {
            dk3 dk3Var = new dk3(ks2.l("hasMainTabs", true));
            this.N = dk3Var;
            dk3Var.K3 = new jj3((Object) this, (byte) 18);
            return dk3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", pdc.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // zkc, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.h5));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0() {
        o05 o05Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (o05Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        d0();
        i05 f = sz4.f();
        if (!f.a) {
            o05Var = null;
        } else if (!f.b || i < 33) {
            o05Var = this.Y;
        }
        if (o05Var != null) {
            o05Var.n(measuredWidth, measuredHeight);
            o05Var.c.a();
        }
    }

    public final void c0() {
        int themedColor = getThemedColor(pqb.a7);
        int themedColor2 = getThemedColor(pqb.d6);
        ykc ykcVar = this.c;
        this.W.a(en2.f(ykcVar != null ? ykcVar.p(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        hk6 hk6Var = this.L;
        if (hk6Var != null) {
            hk6Var.invalidate();
        }
        jl0 jl0Var = this.K;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        b0();
        hk6 hk6Var2 = this.L;
        if (hk6Var2 != null) {
            hk6Var2.invalidate();
        }
        mk6 mk6Var = this.J;
        if (mk6Var != null) {
            mk6Var.invalidate();
        }
        r05[] r05VarArr = this.O;
        if (r05VarArr != null) {
            for (r05 r05Var : r05VarArr) {
                r05Var.g();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e a0 = a0();
        return a0 != null && a0.canBeginSlide();
    }

    @Override // zkc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        mk6 mk6Var = new mk6(context, this.resourceProvider);
        this.J = mk6Var;
        final byte b = 0;
        mk6Var.setClipChildren(false);
        this.J.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        this.J.setMaxWidth(gl.M(344.0f));
        r05[] r05VarArr = new r05[6];
        this.O = r05VarArr;
        r05VarArr[0] = r05.c(context, this.resourceProvider, q05.r, 2131748453);
        final byte b2 = 1;
        this.O[1] = r05.c(context, this.resourceProvider, q05.h, 2131747974);
        final byte b3 = 2;
        this.O[2] = r05.c(context, this.resourceProvider, q05.f, 2131748452);
        final byte b4 = 3;
        this.O[3] = r05.c(context, this.resourceProvider, q05.s, 2131745215);
        this.O[4] = r05.c(context, this.resourceProvider, q05.n, 2131748454);
        r05[] r05VarArr2 = this.O;
        kqb kqbVar = this.resourceProvider;
        int i = this.currentAccount;
        r05 r05Var = new r05(context);
        r05Var.a.setText(sc6.M0(2131748451, null));
        r05Var.b.setVisibility(8);
        TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(pdc.h(i).e()));
        rb0 rb0Var = new rb0(0, X1);
        de0 de0Var = new de0(context);
        de0Var.g(X1, rb0Var);
        de0Var.setRoundRadius(gl.M(11.0f));
        r05Var.c = de0Var;
        r05Var.addView(de0Var, que.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        r05Var.x = pqb.v0(pqb.Tl, kqbVar);
        r05Var.s = pqb.v0(pqb.Rl, kqbVar);
        r05Var.w = pqb.v0(pqb.Sl, kqbVar);
        r05Var.a();
        r05VarArr2[5] = r05Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: gk6
            public final /* synthetic */ kk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b;
                byte b6 = 3;
                kk6 kk6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (kk6Var.getParentActivity() != null && kk6Var.getParentActivity() != null) {
                            gv5 K = gv5.K(kk6Var, view);
                            K.b(R.drawable.msg_contact_add, sc6.M0(2131748029, null), new fk6(kk6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, sc6.M0(2131743083, null), new fk6(kk6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = pqb.b0(gl.M(28.0f), kk6Var.getThemedColor(pqb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (kk6Var.getParentActivity() != null && kk6Var.getParentActivity() != null) {
                            gv5 K2 = gv5.K(kk6Var, view);
                            K2.b(R.drawable.menu_call_create, sc6.M0(2131749236, null), new fk6(kk6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, sc6.M0(2131749068, null), new fk6(kk6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = pqb.b0(gl.M(28.0f), kk6Var.getThemedColor(pqb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        kk6Var.p0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: gk6
            public final /* synthetic */ kk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b2;
                byte b6 = 3;
                kk6 kk6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (kk6Var.getParentActivity() != null && kk6Var.getParentActivity() != null) {
                            gv5 K = gv5.K(kk6Var, view);
                            K.b(R.drawable.msg_contact_add, sc6.M0(2131748029, null), new fk6(kk6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, sc6.M0(2131743083, null), new fk6(kk6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = pqb.b0(gl.M(28.0f), kk6Var.getThemedColor(pqb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (kk6Var.getParentActivity() != null && kk6Var.getParentActivity() != null) {
                            gv5 K2 = gv5.K(kk6Var, view);
                            K2.b(R.drawable.menu_call_create, sc6.M0(2131749236, null), new fk6(kk6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, sc6.M0(2131749068, null), new fk6(kk6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = pqb.b0(gl.M(28.0f), kk6Var.getThemedColor(pqb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        kk6Var.p0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: gk6
            public final /* synthetic */ kk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b3;
                byte b6 = 3;
                kk6 kk6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (kk6Var.getParentActivity() != null && kk6Var.getParentActivity() != null) {
                            gv5 K = gv5.K(kk6Var, view);
                            K.b(R.drawable.msg_contact_add, sc6.M0(2131748029, null), new fk6(kk6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, sc6.M0(2131743083, null), new fk6(kk6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = pqb.b0(gl.M(28.0f), kk6Var.getThemedColor(pqb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (kk6Var.getParentActivity() != null && kk6Var.getParentActivity() != null) {
                            gv5 K2 = gv5.K(kk6Var, view);
                            K2.b(R.drawable.menu_call_create, sc6.M0(2131749236, null), new fk6(kk6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, sc6.M0(2131749068, null), new fk6(kk6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = pqb.b0(gl.M(28.0f), kk6Var.getThemedColor(pqb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        kk6Var.p0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: gk6
            public final /* synthetic */ kk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b4;
                byte b6 = 3;
                kk6 kk6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (kk6Var.getParentActivity() != null && kk6Var.getParentActivity() != null) {
                            gv5 K = gv5.K(kk6Var, view);
                            K.b(R.drawable.msg_contact_add, sc6.M0(2131748029, null), new fk6(kk6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, sc6.M0(2131743083, null), new fk6(kk6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = pqb.b0(gl.M(28.0f), kk6Var.getThemedColor(pqb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (kk6Var.getParentActivity() != null && kk6Var.getParentActivity() != null) {
                            gv5 K2 = gv5.K(kk6Var, view);
                            K2.b(R.drawable.menu_call_create, sc6.M0(2131749236, null), new fk6(kk6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, sc6.M0(2131749068, null), new fk6(kk6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = pqb.b0(gl.M(28.0f), kk6Var.getThemedColor(pqb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        kk6Var.p0(view);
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
            r05 r05Var2 = this.O[i3];
            r05Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(r05Var2, true, false);
        }
        i0(false);
        s0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(pqb.d6);
        l05 l05Var = this.W;
        l05Var.a(themedColor);
        plc plcVar = new plc(this.b);
        j05 j05Var = this.X;
        if (j05Var == null) {
            j05Var = l05Var;
        }
        j05 j05Var2 = this.Y;
        if (j05Var2 == null) {
            j05Var2 = l05Var;
        }
        ll0 ll0Var = new ll0(j05Var, j05Var2, l05Var);
        f36 f36Var = this.b;
        ll0Var.h = plcVar;
        ll0Var.i = f36Var;
        ll0Var.k = true;
        jl0 c = ll0Var.c(this.J, awd.g(this.resourceProvider), false);
        this.K = c;
        c.s(gl.M(28.0f));
        this.K.r(gl.M(7.666f));
        this.J.setBackground(this.K);
        ll0 ll0Var2 = new ll0(l05Var, l05Var, l05Var);
        f36 f36Var2 = this.b;
        ll0Var2.h = plcVar;
        ll0Var2.i = f36Var2;
        this.L = new hk6(context);
        rl0 rl0Var = new rl0(ll0Var2.c(this.L, null, false));
        rl0Var.b(gl.M(60.0f), true);
        this.L.setBackground(rl0Var);
        this.b.addView(this.L, que.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new x00(b2));
        this.I.addView(this.J, que.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, que.e(-1, -2, 80));
        cdc cdcVar = new cdc(context);
        this.H = cdcVar;
        this.b.addView(cdcVar, que.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        cdc cdcVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        bdc bdcVar = new bdc(parentActivity, cdcVar2);
        this.G = bdcVar;
        bdcVar.updateAppUpdateViews(this.currentAccount, false);
        k0(false);
        return this.b;
    }

    public final void d0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        cdc cdcVar = this.H;
        int height = ((this.b.getHeight() - this.P) - ((cdcVar == null || !cdcVar.a()) ? 0 : gl.M(44.0f))) - gl.M(8.0f);
        int M = height - gl.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((xkc) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (M >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float M2 = M - gl.M(1.0f);
                    float width = view.getWidth();
                    float M3 = gl.M(1.0f) + height;
                    RectF rectF = this.a0;
                    rectF.set(0.0f, M2, width, M3);
                    eVar.setParentGlass(rectF, this.b0);
                }
            }
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        r05 r05Var;
        LaunchActivity launchActivity;
        if (i == ep7.J4 || i == 2) {
            View view = this.fragmentView;
            k0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == ep7.U4) {
            bdc bdcVar = this.G;
            if (bdcVar != null) {
                bdcVar.updateFileProgress(null);
                this.G.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == ep7.Y1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = kha.f1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == ep7.Z1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = kha.f1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == ep7.X1) {
            bdc bdcVar2 = this.G;
            if (bdcVar2 != null) {
                bdcVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == ep7.T4) {
            bdc bdcVar3 = this.G;
            if (bdcVar3 == null || (launchActivity = LaunchActivity.H1) == null) {
                return;
            }
            bdcVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == ep7.w4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                xkc xkcVar = (xkc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && xkcVar != null) {
                    xkcVar.a.clearViews();
                }
            }
            return;
        }
        if (i == ep7.j0) {
            r05[] r05VarArr = this.O;
            if (r05VarArr == null || (r05Var = r05VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(pdc.h(i4).e()));
            r05Var.c.g(X1, new rb0(0, X1));
            return;
        }
        if (i == ep7.S5) {
            e0();
        } else if (i == ep7.S3 || i == ep7.i5 || i == ep7.R5) {
            f0();
        }
    }

    public final void e0() {
        r05 r05Var;
        if (this.J == null || (r05Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            r05Var.e(null, true, false);
            return;
        }
        boolean w = uv2.w();
        if (w) {
            ce7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (pdc.h(this.currentAccount).V && !w && ce7.f1().getBoolean("askAboutContacts2", true)) {
            this.O[2].e("!", true, true);
        } else {
            this.O[2].e(null, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0() {
        int currentPosition;
        ykc ykcVar;
        boolean E3 = getMessagesController().E3();
        boolean w = getMessagesController().w();
        Object[] objArr = E3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (ykcVar = this.c) != null && (ykcVar.I || ykcVar.s())) {
                this.y = true;
                return;
            }
            this.w = E3;
            this.x = w;
            boolean[] zArr = this.E;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                xkc xkcVar = (xkc) sparseArray.get(0);
                xkc xkcVar2 = (xkc) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (xkcVar != null) {
                    sparseArray.put(1, xkcVar);
                }
                if (xkcVar2 != null) {
                    sparseArray.put(0, xkcVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                ykc ykcVar2 = this.c;
                if (ykcVar2 != null && this.fragmentView != null && ((currentPosition = ykcVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
                i0(view.isAttachedToWindow());
                e0();
                if (objArr != false) {
                    s0(this.c.getCurrentPosition(), false);
                }
            }
            g0(false);
        }
    }

    public final void g0(boolean z) {
        ykc ykcVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view == null || (ykcVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    Z(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (ykcVar.I || ykcVar.s() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    Z(i2);
                    zArr[i2] = false;
                } else if (z) {
                    gl.d3(new fk6(this, (byte) 7));
                } else {
                    this.c.F(this.w ? 1 : 0);
                    s0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e a0 = a0();
        if (a0 != null) {
            return a0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tt3 getEdgeToEdgeSupportMode() {
        return tt3.c;
    }

    @Override // zkc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        ykc ykcVar = this.c;
        if (ykcVar == null || this.L == null) {
            return;
        }
        float a = 1.0f - bwe.a(Math.abs(3.0f - ykcVar.getPositionAnimated()), 0.0f, 1.0f);
        float S1 = (1.0f - ((1.0f - gl.S1(0.0f, 1.0f, gl.R0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(S1);
        this.L.setTranslationY(a * gl.M(48.0f));
        this.L.setVisibility(S1 > 0.0f ? 0 : 8);
    }

    public final void i0(boolean z) {
        mk6 mk6Var = this.J;
        if (mk6Var != null) {
            mk6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void j0() {
        int M = gl.M(40.0f) + (-(this.H.a() ? gl.M(44.0f) : 0));
        float f = this.F.e;
        this.I.setTranslationY(gl.V1(f, M, r0));
        this.J.setClickable(f > 1.0f);
        this.J.setEnabled(f > 1.0f);
        this.J.setAlpha(f);
        this.J.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void k0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = rg7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.O[0].e(null, false, z);
        } else {
            this.O[0].e(sc6.E(i, ','), false, z);
        }
    }

    public final int l0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void m0(int i, gv5 gv5Var) {
        if (this.currentAccount != i) {
            gv5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    public final void n0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!pdc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!pdc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new vi6(num.intValue()));
        } else {
            if (pdc.n()) {
                return;
            }
            showDialog(new o56(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void o0() {
        pdc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        ep7.f(this.currentAccount).k(ep7.R5, new Object[0]);
    }

    @Override // zkc, org.telegram.ui.ActionBar.e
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
        e a0 = a0();
        if (a0 != null) {
            a0.onBeginSlide();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        hba hbaVar = new hba(ep7.f(this.currentAccount), this);
        hbaVar.b(ep7.Y1);
        hbaVar.b(ep7.X1);
        hbaVar.b(ep7.Z1);
        hbaVar.b(ep7.J4);
        hbaVar.b(2);
        hbaVar.b(ep7.j0);
        hbaVar.b(ep7.S5);
        hbaVar.b(ep7.S3);
        hbaVar.b(ep7.i5);
        hbaVar.b(ep7.R5);
        hbaVar.e(ep7.T4);
        hbaVar.e(ep7.U4);
        hbaVar.e(ep7.w4);
        this.S = hbaVar;
        f0();
        return super.onFragmentCreate();
    }

    @Override // zkc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        w21.h(this.b);
        hba hbaVar = this.S;
        if (hbaVar != null) {
            hbaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override // zkc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        jh5 jh5Var = this.U;
        if (jh5Var != null) {
            jh5Var.f(true);
        }
    }

    @Override // zkc, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        c0();
        e0();
        k0(true);
        f0();
        g0(false);
        if (this.V) {
            return;
        }
        if (this.U == null && lh5.r.c()) {
            gl.e3(new fk6(this, (byte) 8), 1500L);
        }
        this.V = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        e a0 = a0();
        if (a0 != null) {
            a0.onSlideProgress(z, f);
        }
    }

    @Override // zkc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            c0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (pdc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new o03((byte) 29));
        gv5 K = gv5.K(this, view);
        byte b = 1;
        if (pdc.c() < 4) {
            K.b(R.drawable.msg_addbot, sc6.M0(2131754477, null), new fk6(this, b), false);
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
                int i3 = pqb.i6;
                Drawable Y = pqb.Y(getThemedColor(i3), 0, 0);
                jrb M = nrb.M(i3);
                kqb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                nrb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = pdc.h(intValue).f();
                rb0 rb0Var = new rb0((kqb) null);
                rb0Var.q(f);
                pj3 pj3Var = new pj3(this, getParentActivity(), z);
                linearLayout.addView(pj3Var, que.t(34, 34, 16, 12, 0, 0, 0));
                de0 de0Var = new de0(getParentActivity());
                if (z) {
                    de0Var.setScaleX(0.833f);
                    de0Var.setScaleY(0.833f);
                }
                de0Var.setRoundRadius(gl.M(16.0f));
                de0Var.getImageReceiver().d = intValue;
                de0Var.g(f, rb0Var);
                pj3Var.addView(de0Var, que.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                nrb.X(textView, pqb.j5, getResourceProvider());
                textView.setText(cec.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, que.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new zd((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, que.o(230, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -gl.M(4.0f));
        ShapeDrawable b0 = pqb.b0(gl.M(28.0f), getThemedColor(pqb.d6));
        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), pqb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        lh5.r.a();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e a0 = a0();
        if (a0 != null) {
            a0.prepareFragmentToSlide(z, z2);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final boolean q0(android.view.View r29) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kk6.q0(android.view.View):boolean");
    }

    public final dk3 r0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        dk3 dk3Var = new dk3(bundle);
        this.N = dk3Var;
        dk3Var.K3 = new jj3((Object) this, (byte) 18);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new xkc(dk3Var));
        return this.N;
    }

    public final void s0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            r05[] r05VarArr = this.O;
            if (i2 >= r05VarArr.length) {
                return;
            }
            r05VarArr[i2].f(l0(i2) == i, z);
            i2++;
        }
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            j0();
            h0();
        }
    }

    public final void t0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(l0(i) - f));
            r05 r05Var = this.O[i];
            r05Var.K = max;
            r05Var.J = z;
            r05Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
