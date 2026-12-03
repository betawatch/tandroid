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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fn6 extends joc implements as7, ta4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public kgc G;
    public lgc H;
    public FrameLayout I;
    public hn6 J;
    public gm0 K;
    public cn6 L;
    public Integer M;
    public rl3 N;
    public e35[] O;
    public int P;
    public int Q;
    public int R;
    public hea S;
    public boolean T;
    public fk5 U;
    public boolean V;
    public final y25 W;
    public final b35 X;
    public final b35 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final cn0 F = new cn0(0, this, j63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final an6 b0 = new an6(this, 0);

    public fn6() {
        if (Build.VERSION.SDK_INT >= 31) {
            b35 b35Var = new b35(null);
            l41 l41Var = new l41(this, false);
            if (b35Var.c == null) {
                b35Var.c = new qf9(b35Var.b, l41Var);
            }
            this.X = b35Var;
            b35 b35Var2 = new b35(null);
            l41 l41Var2 = new l41(this, true);
            if (b35Var2.c == null) {
                b35Var2.c = new qf9(b35Var2.b, l41Var2);
            }
            this.Y = b35Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new y25();
        this.w = getMessagesController().D3();
        this.x = getMessagesController().w();
        sy syVar = new sy(this, (byte) 11);
        setBulletinDelegate(syVar);
        t31.a(this.b, syVar);
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            l0();
            j0();
        }
    }

    @Override // joc
    public final e a0(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new xq7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new gha(wt2.l("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new ia1(bundle2);
        }
        if (i == z) {
            rl3 rl3Var = new rl3(wt2.l("hasMainTabs", true));
            this.N = rl3Var;
            rl3Var.K3 = new zo3((Object) this, (byte) 15);
            return rl3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", ygc.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.h5));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e c02 = c0();
        return c02 != null && c02.canBeginSlide();
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        hn6 hn6Var = new hn6(context, this.resourceProvider);
        this.J = hn6Var;
        final byte b = 0;
        hn6Var.setClipChildren(false);
        this.J.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        this.J.setMaxWidth(ol.M(344.0f));
        e35[] e35VarArr = new e35[6];
        this.O = e35VarArr;
        e35VarArr[0] = e35.c(context, this.resourceProvider, d35.r, 2131748450);
        final byte b2 = 1;
        this.O[1] = e35.c(context, this.resourceProvider, d35.h, 2131747969);
        final byte b3 = 2;
        this.O[2] = e35.c(context, this.resourceProvider, d35.f, 2131748449);
        final byte b4 = 3;
        this.O[3] = e35.c(context, this.resourceProvider, d35.s, 2131745210);
        this.O[4] = e35.c(context, this.resourceProvider, d35.n, 2131748451);
        e35[] e35VarArr2 = this.O;
        stb stbVar = this.resourceProvider;
        int i = this.currentAccount;
        e35 e35Var = new e35(context);
        e35Var.a.setText(pf6.M0(2131748448, null));
        e35Var.b.setVisibility(8);
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(ygc.h(i).e()));
        oc0 oc0Var = new oc0(0, X1);
        af0 af0Var = new af0(context);
        af0Var.g(X1, oc0Var);
        af0Var.setRoundRadius(ol.M(11.0f));
        e35Var.c = af0Var;
        e35Var.addView(af0Var, tye.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        e35Var.x = xtb.v0(xtb.Tl, stbVar);
        e35Var.s = xtb.v0(xtb.Rl, stbVar);
        e35Var.w = xtb.v0(xtb.Sl, stbVar);
        e35Var.a();
        e35VarArr2[5] = e35Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: bn6
            public final /* synthetic */ fn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b;
                byte b6 = 3;
                fn6 fn6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (fn6Var.getParentActivity() != null && fn6Var.getParentActivity() != null) {
                            cy5 K = cy5.K(fn6Var, view);
                            K.b(R.drawable.msg_contact_add, pf6.M0(2131748026, null), new an6(fn6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, pf6.M0(2131743077, null), new an6(fn6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ol.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                            b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (fn6Var.getParentActivity() != null && fn6Var.getParentActivity() != null) {
                            cy5 K2 = cy5.K(fn6Var, view);
                            K2.b(R.drawable.menu_call_create, pf6.M0(2131749236, null), new an6(fn6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, pf6.M0(2131749068, null), new an6(fn6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ol.M(4.0f));
                            ShapeDrawable b02 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                            b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        fn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: bn6
            public final /* synthetic */ fn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b2;
                byte b6 = 3;
                fn6 fn6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (fn6Var.getParentActivity() != null && fn6Var.getParentActivity() != null) {
                            cy5 K = cy5.K(fn6Var, view);
                            K.b(R.drawable.msg_contact_add, pf6.M0(2131748026, null), new an6(fn6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, pf6.M0(2131743077, null), new an6(fn6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ol.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                            b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (fn6Var.getParentActivity() != null && fn6Var.getParentActivity() != null) {
                            cy5 K2 = cy5.K(fn6Var, view);
                            K2.b(R.drawable.menu_call_create, pf6.M0(2131749236, null), new an6(fn6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, pf6.M0(2131749068, null), new an6(fn6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ol.M(4.0f));
                            ShapeDrawable b02 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                            b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        fn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: bn6
            public final /* synthetic */ fn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b3;
                byte b6 = 3;
                fn6 fn6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (fn6Var.getParentActivity() != null && fn6Var.getParentActivity() != null) {
                            cy5 K = cy5.K(fn6Var, view);
                            K.b(R.drawable.msg_contact_add, pf6.M0(2131748026, null), new an6(fn6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, pf6.M0(2131743077, null), new an6(fn6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ol.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                            b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (fn6Var.getParentActivity() != null && fn6Var.getParentActivity() != null) {
                            cy5 K2 = cy5.K(fn6Var, view);
                            K2.b(R.drawable.menu_call_create, pf6.M0(2131749236, null), new an6(fn6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, pf6.M0(2131749068, null), new an6(fn6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ol.M(4.0f));
                            ShapeDrawable b02 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                            b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        fn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: bn6
            public final /* synthetic */ fn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b4;
                byte b6 = 3;
                fn6 fn6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (fn6Var.getParentActivity() != null && fn6Var.getParentActivity() != null) {
                            cy5 K = cy5.K(fn6Var, view);
                            K.b(R.drawable.msg_contact_add, pf6.M0(2131748026, null), new an6(fn6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, pf6.M0(2131743077, null), new an6(fn6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ol.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                            b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (fn6Var.getParentActivity() != null && fn6Var.getParentActivity() != null) {
                            cy5 K2 = cy5.K(fn6Var, view);
                            K2.b(R.drawable.menu_call_create, pf6.M0(2131749236, null), new an6(fn6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, pf6.M0(2131749068, null), new an6(fn6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ol.M(4.0f));
                            ShapeDrawable b02 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                            b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        fn6Var.r0(view);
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
            e35 e35Var2 = this.O[i3];
            e35Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(e35Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(xtb.d6);
        y25 y25Var = this.W;
        y25Var.a(themedColor);
        zoc zocVar = new zoc(this.b);
        w25 w25Var = this.X;
        if (w25Var == null) {
            w25Var = y25Var;
        }
        w25 w25Var2 = this.Y;
        if (w25Var2 == null) {
            w25Var2 = y25Var;
        }
        im0 im0Var = new im0(w25Var, w25Var2, y25Var);
        a66 a66Var = this.b;
        im0Var.h = zocVar;
        im0Var.i = a66Var;
        im0Var.k = true;
        gm0 c = im0Var.c(this.J, i0e.g(this.resourceProvider), false);
        this.K = c;
        c.s(ol.M(28.0f));
        this.K.r(ol.M(7.666f));
        this.J.setBackground(this.K);
        im0 im0Var2 = new im0(y25Var, y25Var, y25Var);
        a66 a66Var2 = this.b;
        im0Var2.h = zocVar;
        im0Var2.i = a66Var2;
        this.L = new cn6(context);
        om0 om0Var = new om0(im0Var2.c(this.L, null, false));
        om0Var.b(ol.M(60.0f), true);
        this.L.setBackground(om0Var);
        this.b.addView(this.L, tye.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new v10(b2));
        this.I.addView(this.J, tye.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, tye.e(-1, -2, 80));
        lgc lgcVar = new lgc(context);
        this.H = lgcVar;
        this.b.addView(lgcVar, tye.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        lgc lgcVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        kgc kgcVar = new kgc(parentActivity, lgcVar2);
        this.G = kgcVar;
        kgcVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        b35 b35Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (b35Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        f0();
        v25 f = e25.f();
        if (!f.a) {
            b35Var = null;
        } else if (!f.b || i < 33) {
            b35Var = this.Y;
        }
        if (b35Var != null) {
            b35Var.n(measuredWidth, measuredHeight);
            b35Var.c.a();
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e35 e35Var;
        LaunchActivity launchActivity;
        if (i == es7.J4 || i == 2) {
            View view = this.fragmentView;
            m0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == es7.U4) {
            kgc kgcVar = this.G;
            if (kgcVar != null) {
                kgcVar.updateFileProgress(null);
                this.G.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == es7.Y1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = mka.e1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == es7.Z1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = mka.e1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == es7.X1) {
            kgc kgcVar2 = this.G;
            if (kgcVar2 != null) {
                kgcVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == es7.T4) {
            kgc kgcVar3 = this.G;
            if (kgcVar3 == null || (launchActivity = LaunchActivity.H1) == null) {
                return;
            }
            kgcVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == es7.w4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                hoc hocVar = (hoc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && hocVar != null) {
                    hocVar.a.clearViews();
                }
            }
            return;
        }
        if (i == es7.j0) {
            e35[] e35VarArr = this.O;
            if (e35VarArr == null || (e35Var = e35VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = zg7.s1(i4).X1(Long.valueOf(ygc.h(i4).e()));
            e35Var.c.g(X1, new oc0(0, X1));
            return;
        }
        if (i == es7.S5) {
            g0();
        } else if (i == es7.R3 || i == es7.i5 || i == es7.R5) {
            h0();
        }
    }

    public final void e0() {
        int themedColor = getThemedColor(xtb.a7);
        int themedColor2 = getThemedColor(xtb.d6);
        ioc iocVar = this.c;
        this.W.a(lo2.f(iocVar != null ? iocVar.o(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        cn6 cn6Var = this.L;
        if (cn6Var != null) {
            cn6Var.invalidate();
        }
        gm0 gm0Var = this.K;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        d0();
        cn6 cn6Var2 = this.L;
        if (cn6Var2 != null) {
            cn6Var2.invalidate();
        }
        hn6 hn6Var = this.J;
        if (hn6Var != null) {
            hn6Var.invalidate();
        }
        e35[] e35VarArr = this.O;
        if (e35VarArr != null) {
            for (e35 e35Var : e35VarArr) {
                e35Var.g();
            }
        }
    }

    public final void f0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        lgc lgcVar = this.H;
        int height = ((this.b.getHeight() - this.P) - ((lgcVar == null || !lgcVar.a()) ? 0 : ol.M(44.0f))) - ol.M(8.0f);
        int M = height - ol.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((hoc) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (M >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float M2 = M - ol.M(1.0f);
                    float width = view.getWidth();
                    float M3 = ol.M(1.0f) + height;
                    RectF rectF = this.a0;
                    rectF.set(0.0f, M2, width, M3);
                    eVar.setParentGlass(rectF, this.b0);
                }
            }
        }
    }

    public final void g0() {
        e35 e35Var;
        if (this.J == null || (e35Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            e35Var.e(null, true, false);
            return;
        }
        boolean w = ix2.w();
        if (w) {
            zg7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (ygc.h(this.currentAccount).V && !w && zg7.f1().getBoolean("askAboutContacts2", true)) {
            this.O[2].e("!", true, true);
        } else {
            this.O[2].e(null, true, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e c02 = c0();
        if (c02 != null) {
            return c02.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lv3 getEdgeToEdgeSupportMode() {
        return lv3.c;
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        int currentPosition;
        ioc iocVar;
        boolean D3 = getMessagesController().D3();
        boolean w = getMessagesController().w();
        Object[] objArr = D3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (iocVar = this.c) != null && (iocVar.I || iocVar.q())) {
                this.y = true;
                return;
            }
            this.w = D3;
            this.x = w;
            boolean[] zArr = this.E;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                hoc hocVar = (hoc) sparseArray.get(0);
                hoc hocVar2 = (hoc) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (hocVar != null) {
                    sparseArray.put(1, hocVar);
                }
                if (hocVar2 != null) {
                    sparseArray.put(0, hocVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                ioc iocVar2 = this.c;
                if (iocVar2 != null && this.fragmentView != null && ((currentPosition = iocVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
                k0(view.isAttachedToWindow());
                g0();
                if (objArr != false) {
                    u0(this.c.getCurrentPosition(), false);
                }
            }
            i0(false);
        }
    }

    public final void i0(boolean z) {
        ioc iocVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view == null || (iocVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    b0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (iocVar.I || iocVar.q() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    b0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    ol.d3(new an6(this, (byte) 7));
                } else {
                    this.c.D(this.w ? 1 : 0);
                    u0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void j0() {
        ioc iocVar = this.c;
        if (iocVar == null || this.L == null) {
            return;
        }
        float a = 1.0f - zze.a(Math.abs(3.0f - iocVar.getPositionAnimated()), 0.0f, 1.0f);
        float S1 = (1.0f - ((1.0f - ol.S1(0.0f, 1.0f, ol.R0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(S1);
        this.L.setTranslationY(a * ol.M(48.0f));
        this.L.setVisibility(S1 > 0.0f ? 0 : 8);
    }

    public final void k0(boolean z) {
        hn6 hn6Var = this.J;
        if (hn6Var != null) {
            hn6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void l0() {
        int M = ol.M(40.0f) + (-(this.H.a() ? ol.M(44.0f) : 0));
        float f = this.F.e;
        this.I.setTranslationY(ol.V1(f, M, r0));
        this.J.setClickable(f > 1.0f);
        this.J.setEnabled(f > 1.0f);
        this.J.setAlpha(f);
        this.J.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void m0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = pj7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.O[0].e(null, false, z);
        } else {
            this.O[0].e(pf6.E(i, ','), false, z);
        }
    }

    public final int n0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void o0(int i, cy5 cy5Var) {
        if (this.currentAccount != i) {
            cy5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        boolean onBackPressed = super.onBackPressed(z);
        if (!onBackPressed || this.c.getCurrentPosition() == (z2 = this.w)) {
            return onBackPressed;
        }
        if (!z) {
            return false;
        }
        this.c.D(z2 ? 1 : 0);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        super.onBeginSlide();
        e c02 = c0();
        if (c02 != null) {
            c02.onBeginSlide();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        hea heaVar = new hea(es7.f(this.currentAccount), this);
        heaVar.b(es7.Y1);
        heaVar.b(es7.X1);
        heaVar.b(es7.Z1);
        heaVar.b(es7.J4);
        heaVar.b(2);
        heaVar.b(es7.j0);
        heaVar.b(es7.S5);
        heaVar.b(es7.R3);
        heaVar.b(es7.i5);
        heaVar.b(es7.R5);
        heaVar.d(es7.T4);
        heaVar.d(es7.U4);
        heaVar.d(es7.w4);
        this.S = heaVar;
        h0();
        return super.onFragmentCreate();
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        t31.h(this.b);
        hea heaVar = this.S;
        if (heaVar != null) {
            heaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        fk5 fk5Var = this.U;
        if (fk5Var != null) {
            fk5Var.f(true);
        }
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        e0();
        g0();
        m0(true);
        h0();
        i0(false);
        if (this.V) {
            return;
        }
        if (this.U == null && hk5.r.c()) {
            ol.e3(new an6(this, (byte) 8), 1500L);
        }
        this.V = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        e c02 = c0();
        if (c02 != null) {
            c02.onSlideProgress(z, f);
        }
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void p0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!ygc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!ygc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new sl6(num.intValue()));
        } else {
            if (ygc.n()) {
                return;
            }
            showDialog(new j86(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e c02 = c0();
        if (c02 != null) {
            c02.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0() {
        ygc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        es7.f(this.currentAccount).k(es7.R5, new Object[0]);
    }

    public final void r0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (ygc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        byte b = 1;
        Collections.sort(arrayList, new dd6(b));
        cy5 K = cy5.K(this, view);
        if (ygc.c() < 4) {
            K.b(R.drawable.msg_addbot, pf6.M0(2131754477, null), new an6(this, b), false);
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
                int i3 = xtb.i6;
                Drawable Y = xtb.Y(getThemedColor(i3), 0, 0);
                rub M = vub.M(i3);
                stb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                vub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = ygc.h(intValue).f();
                oc0 oc0Var = new oc0((stb) null);
                oc0Var.q(f);
                dl3 dl3Var = new dl3(this, getParentActivity(), z);
                linearLayout.addView(dl3Var, tye.t(34, 34, 16, 12, 0, 0, 0));
                af0 af0Var = new af0(getParentActivity());
                if (z) {
                    af0Var.setScaleX(0.833f);
                    af0Var.setScaleY(0.833f);
                }
                af0Var.setRoundRadius(ol.M(16.0f));
                af0Var.getImageReceiver().d = intValue;
                af0Var.g(f, oc0Var);
                dl3Var.addView(af0Var, tye.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                vub.X(textView, xtb.j5, getResourceProvider());
                textView.setText(mhc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, tye.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new he((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, tye.o(es7.F3, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -ol.M(4.0f));
        ShapeDrawable b0 = xtb.b0(ol.M(28.0f), getThemedColor(xtb.d6));
        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        hk5.r.a();
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final boolean s0(android.view.View r29) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fn6.s0(android.view.View):boolean");
    }

    public final rl3 t0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        rl3 rl3Var = new rl3(bundle);
        this.N = rl3Var;
        rl3Var.K3 = new zo3((Object) this, (byte) 15);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new hoc(rl3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            e35[] e35VarArr = this.O;
            if (i2 >= e35VarArr.length) {
                return;
            }
            e35VarArr[i2].f(n0(i2) == i, z);
            i2++;
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            e35 e35Var = this.O[i];
            e35Var.K = max;
            e35Var.J = z;
            e35Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
