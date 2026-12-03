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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gn6 extends joc implements as7, ta4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public kgc G;
    public lgc H;
    public FrameLayout I;
    public in6 J;
    public hm0 K;
    public dn6 L;
    public Integer M;
    public sl3 N;
    public f35[] O;
    public int P;
    public int Q;
    public int R;
    public hea S;
    public boolean T;
    public gk5 U;
    public boolean V;
    public final z25 W;
    public final c35 X;
    public final c35 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final dn0 F = new dn0(0, this, k63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final bn6 b0 = new bn6(this, 0);

    public gn6() {
        if (Build.VERSION.SDK_INT >= 31) {
            c35 c35Var = new c35(null);
            m41 m41Var = new m41(this, false);
            if (c35Var.c == null) {
                c35Var.c = new qf9(c35Var.b, m41Var);
            }
            this.X = c35Var;
            c35 c35Var2 = new c35(null);
            m41 m41Var2 = new m41(this, true);
            if (c35Var2.c == null) {
                c35Var2.c = new qf9(c35Var2.b, m41Var2);
            }
            this.Y = c35Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new z25();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        ty tyVar = new ty(this, (byte) 11);
        setBulletinDelegate(tyVar);
        u31.a(this.b, tyVar);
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
                return new gha(zt2.k("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new ja1(bundle2);
        }
        if (i == z) {
            sl3 sl3Var = new sl3(zt2.k("hasMainTabs", true));
            this.N = sl3Var;
            sl3Var.K3 = new ap3((Object) this, (byte) 15);
            return sl3Var;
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
        hashSet.add(Integer.valueOf(wtb.h5));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e c02 = c0();
        return c02 != null && c02.canBeginSlide();
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        in6 in6Var = new in6(context, this.resourceProvider);
        this.J = in6Var;
        final byte b = 0;
        in6Var.setClipChildren(false);
        this.J.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        this.J.setMaxWidth(pl.M(344.0f));
        f35[] f35VarArr = new f35[6];
        this.O = f35VarArr;
        f35VarArr[0] = f35.c(context, this.resourceProvider, e35.r, 2131748450);
        final byte b2 = 1;
        this.O[1] = f35.c(context, this.resourceProvider, e35.h, 2131747969);
        final byte b3 = 2;
        this.O[2] = f35.c(context, this.resourceProvider, e35.f, 2131748449);
        final byte b4 = 3;
        this.O[3] = f35.c(context, this.resourceProvider, e35.s, 2131745207);
        this.O[4] = f35.c(context, this.resourceProvider, e35.n, 2131748451);
        f35[] f35VarArr2 = this.O;
        stb stbVar = this.resourceProvider;
        int i = this.currentAccount;
        f35 f35Var = new f35(context);
        f35Var.a.setText(qf6.M0(2131748448, null));
        f35Var.b.setVisibility(8);
        TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(ygc.h(i).e()));
        pc0 pc0Var = new pc0(0, X1);
        bf0 bf0Var = new bf0(context);
        bf0Var.g(X1, pc0Var);
        bf0Var.setRoundRadius(pl.M(11.0f));
        f35Var.c = bf0Var;
        f35Var.addView(bf0Var, sye.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        f35Var.x = wtb.v0(wtb.Tl, stbVar);
        f35Var.s = wtb.v0(wtb.Rl, stbVar);
        f35Var.w = wtb.v0(wtb.Sl, stbVar);
        f35Var.a();
        f35VarArr2[5] = f35Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: cn6
            public final /* synthetic */ gn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b;
                byte b6 = 3;
                gn6 gn6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (gn6Var.getParentActivity() != null && gn6Var.getParentActivity() != null) {
                            dy5 K = dy5.K(gn6Var, view);
                            K.b(R.drawable.msg_contact_add, qf6.M0(2131748026, null), new bn6(gn6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, qf6.M0(2131743074, null), new bn6(gn6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                            b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (gn6Var.getParentActivity() != null && gn6Var.getParentActivity() != null) {
                            dy5 K2 = dy5.K(gn6Var, view);
                            K2.b(R.drawable.menu_call_create, qf6.M0(2131749236, null), new bn6(gn6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, qf6.M0(2131749068, null), new bn6(gn6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pl.M(4.0f));
                            ShapeDrawable b02 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                            b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        gn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: cn6
            public final /* synthetic */ gn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b2;
                byte b6 = 3;
                gn6 gn6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (gn6Var.getParentActivity() != null && gn6Var.getParentActivity() != null) {
                            dy5 K = dy5.K(gn6Var, view);
                            K.b(R.drawable.msg_contact_add, qf6.M0(2131748026, null), new bn6(gn6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, qf6.M0(2131743074, null), new bn6(gn6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                            b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (gn6Var.getParentActivity() != null && gn6Var.getParentActivity() != null) {
                            dy5 K2 = dy5.K(gn6Var, view);
                            K2.b(R.drawable.menu_call_create, qf6.M0(2131749236, null), new bn6(gn6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, qf6.M0(2131749068, null), new bn6(gn6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pl.M(4.0f));
                            ShapeDrawable b02 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                            b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        gn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: cn6
            public final /* synthetic */ gn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b3;
                byte b6 = 3;
                gn6 gn6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (gn6Var.getParentActivity() != null && gn6Var.getParentActivity() != null) {
                            dy5 K = dy5.K(gn6Var, view);
                            K.b(R.drawable.msg_contact_add, qf6.M0(2131748026, null), new bn6(gn6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, qf6.M0(2131743074, null), new bn6(gn6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                            b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (gn6Var.getParentActivity() != null && gn6Var.getParentActivity() != null) {
                            dy5 K2 = dy5.K(gn6Var, view);
                            K2.b(R.drawable.menu_call_create, qf6.M0(2131749236, null), new bn6(gn6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, qf6.M0(2131749068, null), new bn6(gn6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pl.M(4.0f));
                            ShapeDrawable b02 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                            b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        gn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: cn6
            public final /* synthetic */ gn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b4;
                byte b6 = 3;
                gn6 gn6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (gn6Var.getParentActivity() != null && gn6Var.getParentActivity() != null) {
                            dy5 K = dy5.K(gn6Var, view);
                            K.b(R.drawable.msg_contact_add, qf6.M0(2131748026, null), new bn6(gn6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, qf6.M0(2131743074, null), new bn6(gn6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                            b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (gn6Var.getParentActivity() != null && gn6Var.getParentActivity() != null) {
                            dy5 K2 = dy5.K(gn6Var, view);
                            K2.b(R.drawable.menu_call_create, qf6.M0(2131749236, null), new bn6(gn6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, qf6.M0(2131749068, null), new bn6(gn6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pl.M(4.0f));
                            ShapeDrawable b02 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                            b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        gn6Var.r0(view);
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
            f35 f35Var2 = this.O[i3];
            f35Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(f35Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(wtb.d6);
        z25 z25Var = this.W;
        z25Var.a(themedColor);
        zoc zocVar = new zoc(this.b);
        x25 x25Var = this.X;
        if (x25Var == null) {
            x25Var = z25Var;
        }
        x25 x25Var2 = this.Y;
        if (x25Var2 == null) {
            x25Var2 = z25Var;
        }
        jm0 jm0Var = new jm0(x25Var, x25Var2, z25Var);
        b66 b66Var = this.b;
        jm0Var.h = zocVar;
        jm0Var.i = b66Var;
        jm0Var.k = true;
        hm0 c = jm0Var.c(this.J, h0e.g(this.resourceProvider), false);
        this.K = c;
        c.s(pl.M(28.0f));
        this.K.r(pl.M(7.666f));
        this.J.setBackground(this.K);
        jm0 jm0Var2 = new jm0(z25Var, z25Var, z25Var);
        b66 b66Var2 = this.b;
        jm0Var2.h = zocVar;
        jm0Var2.i = b66Var2;
        this.L = new dn6(context);
        pm0 pm0Var = new pm0(jm0Var2.c(this.L, null, false));
        pm0Var.b(pl.M(60.0f), true);
        this.L.setBackground(pm0Var);
        this.b.addView(this.L, sye.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new w10(b2));
        this.I.addView(this.J, sye.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, sye.e(-1, -2, 80));
        lgc lgcVar = new lgc(context);
        this.H = lgcVar;
        this.b.addView(lgcVar, sye.e(-1, -2, 80));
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
        c35 c35Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (c35Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        f0();
        w25 f = f25.f();
        if (!f.a) {
            c35Var = null;
        } else if (!f.b || i < 33) {
            c35Var = this.Y;
        }
        if (c35Var != null) {
            c35Var.n(measuredWidth, measuredHeight);
            c35Var.c.a();
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f35 f35Var;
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
            f35[] f35VarArr = this.O;
            if (f35VarArr == null || (f35Var = f35VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(ygc.h(i4).e()));
            f35Var.c.g(X1, new pc0(0, X1));
            return;
        }
        if (i == es7.S5) {
            g0();
        } else if (i == es7.R3 || i == es7.i5 || i == es7.R5) {
            h0();
        }
    }

    public final void e0() {
        int themedColor = getThemedColor(wtb.a7);
        int themedColor2 = getThemedColor(wtb.d6);
        ioc iocVar = this.c;
        this.W.a(mo2.f(iocVar != null ? iocVar.o(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        dn6 dn6Var = this.L;
        if (dn6Var != null) {
            dn6Var.invalidate();
        }
        hm0 hm0Var = this.K;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        d0();
        dn6 dn6Var2 = this.L;
        if (dn6Var2 != null) {
            dn6Var2.invalidate();
        }
        in6 in6Var = this.J;
        if (in6Var != null) {
            in6Var.invalidate();
        }
        f35[] f35VarArr = this.O;
        if (f35VarArr != null) {
            for (f35 f35Var : f35VarArr) {
                f35Var.g();
            }
        }
    }

    public final void f0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        lgc lgcVar = this.H;
        int height = ((this.b.getHeight() - this.P) - ((lgcVar == null || !lgcVar.a()) ? 0 : pl.M(44.0f))) - pl.M(8.0f);
        int M = height - pl.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((hoc) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (M >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float M2 = M - pl.M(1.0f);
                    float width = view.getWidth();
                    float M3 = pl.M(1.0f) + height;
                    RectF rectF = this.a0;
                    rectF.set(0.0f, M2, width, M3);
                    eVar.setParentGlass(rectF, this.b0);
                }
            }
        }
    }

    public final void g0() {
        f35 f35Var;
        if (this.J == null || (f35Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            f35Var.e(null, true, false);
            return;
        }
        boolean w = jx2.w();
        if (w) {
            ah7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (ygc.h(this.currentAccount).V && !w && ah7.f1().getBoolean("askAboutContacts2", true)) {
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
    public final mv3 getEdgeToEdgeSupportMode() {
        return mv3.c;
    }

    @Override // joc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        int currentPosition;
        ioc iocVar;
        boolean F3 = getMessagesController().F3();
        boolean w = getMessagesController().w();
        Object[] objArr = F3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (iocVar = this.c) != null && (iocVar.I || iocVar.q())) {
                this.y = true;
                return;
            }
            this.w = F3;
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
                    pl.e3(new bn6(this, (byte) 7));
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
        float a = 1.0f - yze.a(Math.abs(3.0f - iocVar.getPositionAnimated()), 0.0f, 1.0f);
        float T1 = (1.0f - ((1.0f - pl.T1(0.0f, 1.0f, pl.R0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(T1);
        this.L.setTranslationY(a * pl.M(48.0f));
        this.L.setVisibility(T1 > 0.0f ? 0 : 8);
    }

    public final void k0(boolean z) {
        in6 in6Var = this.J;
        if (in6Var != null) {
            in6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void l0() {
        int M = pl.M(40.0f) + (-(this.H.a() ? pl.M(44.0f) : 0));
        float f = this.F.e;
        this.I.setTranslationY(pl.W1(f, M, r0));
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
            this.O[0].e(qf6.E(i, ','), false, z);
        }
    }

    public final int n0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void o0(int i, dy5 dy5Var) {
        if (this.currentAccount != i) {
            dy5Var.v();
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
        u31.h(this.b);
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
        gk5 gk5Var = this.U;
        if (gk5Var != null) {
            gk5Var.f(true);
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
        if (this.U == null && ik5.r.c()) {
            pl.f3(new bn6(this, (byte) 8), 1500L);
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
            presentFragment(new tl6(num.intValue()));
        } else {
            if (ygc.n()) {
                return;
            }
            showDialog(new k86(7, this.currentAccount, null, getParentActivity(), this));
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
        Collections.sort(arrayList, new ed6(b));
        dy5 K = dy5.K(this, view);
        if (ygc.c() < 4) {
            K.b(R.drawable.msg_addbot, qf6.M0(2131754477, null), new bn6(this, b), false);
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
                int i3 = wtb.i6;
                Drawable Y = wtb.Y(getThemedColor(i3), 0, 0);
                qub M = uub.M(i3);
                stb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                uub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = ygc.h(intValue).f();
                pc0 pc0Var = new pc0((stb) null);
                pc0Var.q(f);
                el3 el3Var = new el3(this, getParentActivity(), z);
                linearLayout.addView(el3Var, sye.t(34, 34, 16, 12, 0, 0, 0));
                bf0 bf0Var = new bf0(getParentActivity());
                if (z) {
                    bf0Var.setScaleX(0.833f);
                    bf0Var.setScaleY(0.833f);
                }
                bf0Var.setRoundRadius(pl.M(16.0f));
                bf0Var.getImageReceiver().d = intValue;
                bf0Var.g(f, pc0Var);
                el3Var.addView(bf0Var, sye.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                uub.X(textView, wtb.j5, getResourceProvider());
                textView.setText(mhc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, sye.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ie((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, sye.o(es7.F3, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -pl.M(4.0f));
        ShapeDrawable b0 = wtb.b0(pl.M(28.0f), getThemedColor(wtb.d6));
        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        ik5.r.a();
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
        throw new UnsupportedOperationException("Method not decompiled: gn6.s0(android.view.View):boolean");
    }

    public final sl3 t0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        sl3 sl3Var = new sl3(bundle);
        this.N = sl3Var;
        sl3Var.K3 = new ap3((Object) this, (byte) 15);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new hoc(sl3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            f35[] f35VarArr = this.O;
            if (i2 >= f35VarArr.length) {
                return;
            }
            f35VarArr[i2].f(n0(i2) == i, z);
            i2++;
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            f35 f35Var = this.O[i];
            f35Var.K = max;
            f35Var.J = z;
            f35Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
