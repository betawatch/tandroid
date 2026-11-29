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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fl6 extends klc implements kp7, v94 {
    public mdc F;
    public ndc G;
    public FrameLayout H;
    public hl6 I;
    public jm0 J;
    public cl6 K;
    public Integer L;
    public bl3 M;
    public n15[] N;
    public int O;
    public int P;
    public int Q;
    public nba R;
    public ei5 S;
    public boolean T;
    public final h15 U;
    public final k15 V;
    public final k15 W;
    public boolean w;
    public boolean x;
    public final boolean[] y = new boolean[4];
    public final fn0 E = new fn0(0, this, r53.h, 380, true);
    public final RectF X = new RectF();
    public final RectF Y = new RectF();
    public final al6 Z = new al6(this, 0);

    public fl6() {
        if (Build.VERSION.SDK_INT >= 31) {
            k15 k15Var = new k15(null);
            n41 n41Var = new n41(this, false);
            if (k15Var.c == null) {
                k15Var.c = new yc9(k15Var.b, n41Var);
            }
            this.V = k15Var;
            k15 k15Var2 = new k15(null);
            n41 n41Var2 = new n41(this, true);
            if (k15Var2.c == null) {
                k15Var2.c = new yc9(k15Var2.b, n41Var2);
            }
            this.W = k15Var2;
        } else {
            this.V = null;
            this.W = null;
        }
        this.U = new h15();
        s20 s20Var = new s20(this, (byte) 11);
        setBulletinDelegate(s20Var);
        v31.a(this.b, s20Var);
    }

    public static int n0(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == 2) {
            return 1;
        }
        return (i == 3 || i == 4) ? 2 : 3;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            l0();
            j0();
        }
    }

    @Override // klc
    public final e a0(int i) {
        if (i == 1) {
            if (this.w) {
                return new qo7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new mea(ht2.l("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new ka1(bundle2);
        }
        if (i == 0) {
            bl3 bl3Var = new bl3(ht2.l("hasMainTabs", true));
            this.M = bl3Var;
            bl3Var.K3 = new a54((Object) this, (byte) 16);
            return bl3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", aec.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // klc, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.h5));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e c0 = c0();
        return c0 != null && c0.canBeginSlide();
    }

    @Override // klc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        hl6 hl6Var = new hl6(context, this.resourceProvider);
        this.I = hl6Var;
        final byte b = 0;
        hl6Var.setClipChildren(false);
        this.I.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
        this.I.setMaxWidth(hm.L(344.0f));
        n15[] n15VarArr = new n15[6];
        this.N = n15VarArr;
        n15VarArr[0] = n15.c(context, this.resourceProvider, m15.r, 2131748429);
        final byte b2 = 1;
        this.N[1] = n15.c(context, this.resourceProvider, m15.h, 2131747950);
        final byte b3 = 2;
        this.N[2] = n15.c(context, this.resourceProvider, m15.f, 2131748428);
        final byte b4 = 3;
        this.N[3] = n15.c(context, this.resourceProvider, m15.s, 2131745191);
        this.N[4] = n15.c(context, this.resourceProvider, m15.n, 2131748430);
        n15[] n15VarArr2 = this.N;
        wqb wqbVar = this.resourceProvider;
        int i = this.currentAccount;
        n15 n15Var = new n15(context);
        n15Var.a.setText(nd6.M0(2131748427, null));
        n15Var.b.setVisibility(8);
        TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(aec.h(i).e()));
        rc0 rc0Var = new rc0(0, Y1);
        df0 df0Var = new df0(context);
        df0Var.g(Y1, rc0Var);
        df0Var.setRoundRadius(hm.L(11.0f));
        n15Var.c = df0Var;
        n15Var.addView(df0Var, dve.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        n15Var.x = brb.v0(brb.Tl, wqbVar);
        n15Var.s = brb.v0(brb.Rl, wqbVar);
        n15Var.w = brb.v0(brb.Sl, wqbVar);
        n15Var.a();
        n15VarArr2[5] = n15Var;
        this.N[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: bl6
            public final /* synthetic */ fl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b;
                byte b6 = 3;
                fl6 fl6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (fl6Var.getParentActivity() != null && fl6Var.getParentActivity() != null) {
                            bw5 I = bw5.I(fl6Var, view);
                            I.b(R.drawable.msg_contact_add, nd6.M0(2131748005, null), new al6(fl6Var, (byte) 4), false);
                            I.b(R.drawable.msg_calls, nd6.M0(2131743059, null), new al6(fl6Var, (byte) 5), false);
                            I.u = true;
                            I.v = true;
                            I.b0(0.0f, -hm.L(4.0f));
                            I.i = (byte) 3;
                            ShapeDrawable b0 = brb.b0(hm.L(28.0f), fl6Var.getThemedColor(brb.d6));
                            b0.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
                            I.X(b0);
                            I.a0();
                            break;
                        }
                        break;
                    case 2:
                        if (fl6Var.getParentActivity() != null && fl6Var.getParentActivity() != null) {
                            bw5 I2 = bw5.I(fl6Var, view);
                            I2.b(R.drawable.menu_call_create, nd6.M0(2131749212, null), new al6(fl6Var, (byte) 2), false);
                            I2.b(R.drawable.msg_archive_hide, nd6.M0(2131749044, null), new al6(fl6Var, b6), false);
                            I2.u = true;
                            I2.v = true;
                            I2.b0(0.0f, -hm.L(4.0f));
                            ShapeDrawable b02 = brb.b0(hm.L(28.0f), fl6Var.getThemedColor(brb.d6));
                            b02.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
                            I2.X(b02);
                            I2.a0();
                            break;
                        }
                        break;
                    default:
                        fl6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.N[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: bl6
            public final /* synthetic */ fl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b2;
                byte b6 = 3;
                fl6 fl6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (fl6Var.getParentActivity() != null && fl6Var.getParentActivity() != null) {
                            bw5 I = bw5.I(fl6Var, view);
                            I.b(R.drawable.msg_contact_add, nd6.M0(2131748005, null), new al6(fl6Var, (byte) 4), false);
                            I.b(R.drawable.msg_calls, nd6.M0(2131743059, null), new al6(fl6Var, (byte) 5), false);
                            I.u = true;
                            I.v = true;
                            I.b0(0.0f, -hm.L(4.0f));
                            I.i = (byte) 3;
                            ShapeDrawable b0 = brb.b0(hm.L(28.0f), fl6Var.getThemedColor(brb.d6));
                            b0.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
                            I.X(b0);
                            I.a0();
                            break;
                        }
                        break;
                    case 2:
                        if (fl6Var.getParentActivity() != null && fl6Var.getParentActivity() != null) {
                            bw5 I2 = bw5.I(fl6Var, view);
                            I2.b(R.drawable.menu_call_create, nd6.M0(2131749212, null), new al6(fl6Var, (byte) 2), false);
                            I2.b(R.drawable.msg_archive_hide, nd6.M0(2131749044, null), new al6(fl6Var, b6), false);
                            I2.u = true;
                            I2.v = true;
                            I2.b0(0.0f, -hm.L(4.0f));
                            ShapeDrawable b02 = brb.b0(hm.L(28.0f), fl6Var.getThemedColor(brb.d6));
                            b02.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
                            I2.X(b02);
                            I2.a0();
                            break;
                        }
                        break;
                    default:
                        fl6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.N[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: bl6
            public final /* synthetic */ fl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b3;
                byte b6 = 3;
                fl6 fl6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (fl6Var.getParentActivity() != null && fl6Var.getParentActivity() != null) {
                            bw5 I = bw5.I(fl6Var, view);
                            I.b(R.drawable.msg_contact_add, nd6.M0(2131748005, null), new al6(fl6Var, (byte) 4), false);
                            I.b(R.drawable.msg_calls, nd6.M0(2131743059, null), new al6(fl6Var, (byte) 5), false);
                            I.u = true;
                            I.v = true;
                            I.b0(0.0f, -hm.L(4.0f));
                            I.i = (byte) 3;
                            ShapeDrawable b0 = brb.b0(hm.L(28.0f), fl6Var.getThemedColor(brb.d6));
                            b0.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
                            I.X(b0);
                            I.a0();
                            break;
                        }
                        break;
                    case 2:
                        if (fl6Var.getParentActivity() != null && fl6Var.getParentActivity() != null) {
                            bw5 I2 = bw5.I(fl6Var, view);
                            I2.b(R.drawable.menu_call_create, nd6.M0(2131749212, null), new al6(fl6Var, (byte) 2), false);
                            I2.b(R.drawable.msg_archive_hide, nd6.M0(2131749044, null), new al6(fl6Var, b6), false);
                            I2.u = true;
                            I2.v = true;
                            I2.b0(0.0f, -hm.L(4.0f));
                            ShapeDrawable b02 = brb.b0(hm.L(28.0f), fl6Var.getThemedColor(brb.d6));
                            b02.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
                            I2.X(b02);
                            I2.a0();
                            break;
                        }
                        break;
                    default:
                        fl6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.N[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: bl6
            public final /* synthetic */ fl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b4;
                byte b6 = 3;
                fl6 fl6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (fl6Var.getParentActivity() != null && fl6Var.getParentActivity() != null) {
                            bw5 I = bw5.I(fl6Var, view);
                            I.b(R.drawable.msg_contact_add, nd6.M0(2131748005, null), new al6(fl6Var, (byte) 4), false);
                            I.b(R.drawable.msg_calls, nd6.M0(2131743059, null), new al6(fl6Var, (byte) 5), false);
                            I.u = true;
                            I.v = true;
                            I.b0(0.0f, -hm.L(4.0f));
                            I.i = (byte) 3;
                            ShapeDrawable b0 = brb.b0(hm.L(28.0f), fl6Var.getThemedColor(brb.d6));
                            b0.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
                            I.X(b0);
                            I.a0();
                            break;
                        }
                        break;
                    case 2:
                        if (fl6Var.getParentActivity() != null && fl6Var.getParentActivity() != null) {
                            bw5 I2 = bw5.I(fl6Var, view);
                            I2.b(R.drawable.menu_call_create, nd6.M0(2131749212, null), new al6(fl6Var, (byte) 2), false);
                            I2.b(R.drawable.msg_archive_hide, nd6.M0(2131749044, null), new al6(fl6Var, b6), false);
                            I2.u = true;
                            I2.v = true;
                            I2.b0(0.0f, -hm.L(4.0f));
                            ShapeDrawable b02 = brb.b0(hm.L(28.0f), fl6Var.getThemedColor(brb.d6));
                            b02.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
                            I2.X(b02);
                            I2.a0();
                            break;
                        }
                        break;
                    default:
                        fl6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.I.Q.add(this.N[0]);
        this.I.Q.add(this.N[1]);
        this.I.Q.add(this.N[2]);
        this.I.Q.add(this.N[4]);
        this.I.Q.add(this.N[5]);
        int i2 = 0;
        while (true) {
            n15[] n15VarArr3 = this.N;
            if (i2 >= n15VarArr3.length) {
                break;
            }
            n15 n15Var2 = n15VarArr3[i2];
            this.N[i2].setOnClickListener(new w0(this, n0(i2), (byte) 10));
            this.I.addView(this.N[i2]);
            this.I.j(n15Var2, true, false);
            i2++;
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(brb.d6);
        h15 h15Var = this.U;
        h15Var.a(themedColor);
        amc amcVar = new amc(this.b);
        f15 f15Var = this.V;
        if (f15Var == null) {
            f15Var = h15Var;
        }
        f15 f15Var2 = this.W;
        if (f15Var2 == null) {
            f15Var2 = h15Var;
        }
        lm0 lm0Var = new lm0(f15Var, f15Var2, h15Var);
        a46 a46Var = this.b;
        lm0Var.h = amcVar;
        lm0Var.i = a46Var;
        lm0Var.k = true;
        jm0 c = lm0Var.c(this.I, swd.g(this.resourceProvider), false);
        this.J = c;
        c.s(hm.L(28.0f));
        this.J.r(hm.L(7.666f));
        this.I.setBackground(this.J);
        lm0 lm0Var2 = new lm0(h15Var, h15Var, h15Var);
        a46 a46Var2 = this.b;
        lm0Var2.h = amcVar;
        lm0Var2.i = a46Var2;
        this.K = new cl6(context);
        rm0 rm0Var = new rm0(lm0Var2.c(this.K, null, false));
        rm0Var.b(hm.L(60.0f), true);
        this.K.setBackground(rm0Var);
        this.b.addView(this.K, dve.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.H = frameLayout;
        frameLayout.setOnClickListener(new x10(b2));
        this.H.addView(this.I, dve.e(-1, 72, 81));
        this.H.setClipToPadding(false);
        this.b.addView(this.H, dve.e(-1, -2, 80));
        ndc ndcVar = new ndc(context);
        this.G = ndcVar;
        this.b.addView(ndcVar, dve.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        ndc ndcVar2 = this.G;
        ((ApplicationLoaderImpl) aVar).getClass();
        mdc mdcVar = new mdc(parentActivity, ndcVar2);
        this.F = mdcVar;
        mdcVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        k15 k15Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (k15Var = this.V) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        f0();
        e15 f = o05.f();
        if (!f.a) {
            k15Var = null;
        } else if (!f.b || i < 33) {
            k15Var = this.W;
        }
        if (k15Var != null) {
            k15Var.n(measuredWidth, measuredHeight);
            k15Var.c.a();
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n15 n15Var;
        LaunchActivity launchActivity;
        if (i == op7.J4 || i == 2) {
            View view = this.fragmentView;
            m0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == op7.U4) {
            mdc mdcVar = this.F;
            if (mdcVar != null) {
                mdcVar.updateFileProgress(null);
                this.F.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == op7.Y1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = rha.f1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == op7.Z1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = rha.f1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == op7.X1) {
            mdc mdcVar2 = this.F;
            if (mdcVar2 != null) {
                mdcVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == op7.T4) {
            mdc mdcVar3 = this.F;
            if (mdcVar3 == null || (launchActivity = LaunchActivity.H1) == null) {
                return;
            }
            mdcVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == op7.w4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                ilc ilcVar = (ilc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && ilcVar != null) {
                    ilcVar.a.clearViews();
                }
            }
            return;
        }
        if (i == op7.j0) {
            n15[] n15VarArr = this.N;
            if (n15VarArr == null || (n15Var = n15VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(aec.h(i4).e()));
            n15Var.c.g(Y1, new rc0(0, Y1));
            return;
        }
        if (i == op7.S5) {
            g0();
        } else if (i == op7.R3 || i == op7.i5 || i == op7.R5) {
            h0();
        }
    }

    public final void e0() {
        int themedColor = getThemedColor(brb.a7);
        int themedColor2 = getThemedColor(brb.d6);
        jlc jlcVar = this.c;
        this.U.a(co2.f(jlcVar != null ? jlcVar.p(0) : 1.0f, themedColor, themedColor2));
        cl6 cl6Var = this.K;
        if (cl6Var != null) {
            cl6Var.invalidate();
        }
        jm0 jm0Var = this.J;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        d0();
        cl6 cl6Var2 = this.K;
        if (cl6Var2 != null) {
            cl6Var2.invalidate();
        }
        hl6 hl6Var = this.I;
        if (hl6Var != null) {
            hl6Var.invalidate();
        }
        n15[] n15VarArr = this.N;
        if (n15VarArr != null) {
            for (n15 n15Var : n15VarArr) {
                n15Var.g();
            }
        }
    }

    public final void f0() {
        if (Build.VERSION.SDK_INT < 31 || this.V == null || this.b == null) {
            return;
        }
        ndc ndcVar = this.G;
        int height = ((this.b.getHeight() - this.O) - ((ndcVar == null || !ndcVar.a()) ? 0 : hm.L(44.0f))) - hm.L(8.0f);
        int L = height - hm.L(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((ilc) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (L >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float L2 = L - hm.L(1.0f);
                    float width = view.getWidth();
                    float L3 = hm.L(1.0f) + height;
                    RectF rectF = this.Y;
                    rectF.set(0.0f, L2, width, L3);
                    eVar.setParentGlass(rectF, this.Z);
                }
            }
        }
    }

    public final void g0() {
        n15 n15Var;
        if (this.I == null || (n15Var = this.N[2]) == null) {
            return;
        }
        if (this.w) {
            n15Var.e(null, true, false);
            return;
        }
        boolean w = rw2.w();
        if (w) {
            ye7.g1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (aec.h(this.currentAccount).V && !w && ye7.g1().getBoolean("askAboutContacts2", true)) {
            this.N[2].e("!", true, true);
        } else {
            this.N[2].e(null, true, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e c0 = c0();
        if (c0 != null) {
            return c0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final su3 getEdgeToEdgeSupportMode() {
        return su3.c;
    }

    @Override // klc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        boolean F3 = getMessagesController().F3();
        boolean w = getMessagesController().w();
        boolean z = F3 != this.w;
        boolean z2 = w != this.x;
        if (z || z2) {
            this.w = F3;
            this.x = w;
            boolean[] zArr = this.y;
            if (z) {
                zArr[1] = true;
            }
            if (z2) {
                zArr[2] = true;
            }
            View view = this.fragmentView;
            if (view != null && this.I != null) {
                k0(view.isAttachedToWindow());
                g0();
            }
            i0(false);
        }
    }

    public final void i0(boolean z) {
        jlc jlcVar;
        View view = this.fragmentView;
        boolean[] zArr = this.y;
        if (view == null || (jlcVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    b0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (jlcVar.I || jlcVar.s() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    b0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    hm.c3(new al6(this, (byte) 6));
                } else {
                    this.c.F(0);
                    u0(0, true);
                }
            }
        }
    }

    public final void j0() {
        jlc jlcVar = this.c;
        if (jlcVar == null || this.K == null) {
            return;
        }
        float a = 1.0f - owe.a(Math.abs(3.0f - jlcVar.getPositionAnimated()), 0.0f, 1.0f);
        float R1 = (1.0f - ((1.0f - hm.R1(0.0f, 1.0f, hm.Q0(this.O))) * a)) * this.E.e;
        this.K.setAlpha(R1);
        this.K.setTranslationY(a * hm.L(48.0f));
        this.K.setVisibility(R1 > 0.0f ? 0 : 8);
    }

    public final void k0(boolean z) {
        hl6 hl6Var = this.I;
        if (hl6Var != null) {
            hl6Var.j(this.N[1], this.w, z);
            this.I.j(this.N[2], !this.w, z);
            this.I.j(this.N[3], !this.x, z);
            this.I.j(this.N[4], this.x, z);
        }
    }

    public final void l0() {
        int L = hm.L(40.0f) + (-(this.G.a() ? hm.L(44.0f) : 0));
        float f = this.E.e;
        this.H.setTranslationY(hm.U1(f, L, r0));
        this.I.setClickable(f > 1.0f);
        this.I.setEnabled(f > 1.0f);
        this.I.setAlpha(f);
        this.I.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void m0(boolean z) {
        if (this.I == null) {
            return;
        }
        int i = nh7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.N[0].e(null, false, z);
        } else {
            this.N[0].e(nd6.E(i, ','), false, z);
        }
    }

    public final /* synthetic */ void o0(int i, bw5 bw5Var) {
        if (this.currentAccount != i) {
            bw5Var.u();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override // klc, org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean onBackPressed = super.onBackPressed(z);
        if (onBackPressed && this.c.getCurrentPosition() != 0) {
            onBackPressed = false;
            if (z) {
                this.c.F(0);
            }
        }
        return onBackPressed;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        super.onBeginSlide();
        e c0 = c0();
        if (c0 != null) {
            c0.onBeginSlide();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nba nbaVar = new nba(op7.f(this.currentAccount), this);
        nbaVar.b(op7.Y1);
        nbaVar.b(op7.X1);
        nbaVar.b(op7.Z1);
        nbaVar.b(op7.J4);
        nbaVar.b(2);
        nbaVar.b(op7.j0);
        nbaVar.b(op7.S5);
        nbaVar.b(op7.R3);
        nbaVar.b(op7.i5);
        nbaVar.b(op7.R5);
        nbaVar.e(op7.T4);
        nbaVar.e(op7.U4);
        nbaVar.e(op7.w4);
        this.R = nbaVar;
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        return super.onFragmentCreate();
    }

    @Override // klc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        setBulletinDelegate(null);
        v31.h(this.b);
        nba nbaVar = this.R;
        if (nbaVar != null) {
            nbaVar.a();
            this.R = null;
        }
        super.onFragmentDestroy();
    }

    @Override // klc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ei5 ei5Var = this.S;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
    }

    @Override // klc, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        e0();
        g0();
        m0(true);
        h0();
        i0(false);
        if (this.T) {
            return;
        }
        if (this.S == null && gi5.r.c()) {
            hm.d3(new al6(this, (byte) 7), 1500L);
        }
        this.T = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        e c0 = c0();
        if (c0 != null) {
            c0.onSlideProgress(z, f);
        }
    }

    @Override // klc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void p0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!aec.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!aec.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new rj6(num.intValue()));
        } else {
            if (aec.n()) {
                return;
            }
            showDialog(new j66(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e c0 = c0();
        if (c0 != null) {
            c0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0() {
        aec userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        op7.f(this.currentAccount).k(op7.R5, new Object[0]);
    }

    public final void r0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (aec.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        byte b = 1;
        Collections.sort(arrayList, new cb6(b));
        bw5 I = bw5.I(this, view);
        if (aec.c() < 4) {
            I.b(R.drawable.msg_addbot, nd6.M0(2131754477, null), new al6(this, b), false);
        }
        if (arrayList.size() > 0) {
            if (I.y() > 0) {
                I.j();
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
                int i3 = brb.i6;
                Drawable Y = brb.Y(getThemedColor(i3), 0, 0);
                wrb M = asb.M(i3);
                wqb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                asb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = aec.h(intValue).f();
                rc0 rc0Var = new rc0((wqb) null);
                rc0Var.q(f);
                mk3 mk3Var = new mk3(this, getParentActivity(), z);
                linearLayout.addView(mk3Var, dve.t(34, 34, 16, 12, 0, 0, 0));
                df0 df0Var = new df0(getParentActivity());
                if (z) {
                    df0Var.setScaleX(0.833f);
                    df0Var.setScaleY(0.833f);
                }
                df0Var.setRoundRadius(hm.L(16.0f));
                df0Var.getImageReceiver().d = intValue;
                df0Var.g(f, rc0Var);
                mk3Var.addView(df0Var, dve.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                asb.X(textView, brb.j5, getResourceProvider());
                textView.setText(nec.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, dve.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new af((Object) this, intValue, (Object) I, (byte) 9));
                I.q(linearLayout, dve.o(op7.F3, 48));
            }
        }
        I.u = true;
        I.v = true;
        I.b0(0.0f, -hm.L(4.0f));
        ShapeDrawable b0 = brb.b0(hm.L(28.0f), getThemedColor(brb.d6));
        b0.getPaint().setShadowLayer(hm.L(6.0f), 0.0f, hm.L(1.0f), brb.p1(0.15f, -16777216));
        I.X(b0);
        I.a0();
        gi5.r.a();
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
        throw new UnsupportedOperationException("Method not decompiled: fl6.s0(android.view.View):boolean");
    }

    public final bl3 t0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        bl3 bl3Var = new bl3(bundle);
        this.M = bl3Var;
        bl3Var.K3 = new a54((Object) this, (byte) 16);
        this.a.put(0, new ilc(bl3Var));
        return this.M;
    }

    public final void u0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            n15[] n15VarArr = this.N;
            if (i2 >= n15VarArr.length) {
                return;
            }
            n15VarArr[i2].f(n0(i2) == i, z);
            i2++;
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.N.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            n15 n15Var = this.N[i];
            n15Var.K = max;
            n15Var.J = z;
            n15Var.invalidate();
        }
        this.I.invalidate();
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
