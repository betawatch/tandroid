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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class lm6 extends onc implements kr7, y94 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public pfc G;
    public qfc H;
    public FrameLayout I;
    public nm6 J;
    public ul0 K;
    public im6 L;
    public Integer M;
    public yk3 N;
    public j25[] O;
    public int P;
    public int Q;
    public int R;
    public sda S;
    public boolean T;
    public kj5 U;
    public boolean V;
    public final d25 W;
    public final g25 X;
    public final g25 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final qm0 F = new qm0(0, this, q53.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final gm6 b0 = new gm6(this, 0);

    public lm6() {
        if (Build.VERSION.SDK_INT >= 31) {
            g25 g25Var = new g25(null);
            z31 z31Var = new z31(this, false);
            if (g25Var.c == null) {
                g25Var.c = new af9(g25Var.b, z31Var);
            }
            this.X = g25Var;
            g25 g25Var2 = new g25(null);
            z31 z31Var2 = new z31(this, true);
            if (g25Var2.c == null) {
                g25Var2.c = new af9(g25Var2.b, z31Var2);
            }
            this.Y = g25Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new d25();
        this.w = getMessagesController().E3();
        this.x = getMessagesController().w();
        fy fyVar = new fy(this, (byte) 11);
        setBulletinDelegate(fyVar);
        h31.a(this.b, fyVar);
    }

    @Override // onc
    public final e a0(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new hq7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new rga(et2.l("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new w91(bundle2);
        }
        if (i == z) {
            yk3 yk3Var = new yk3(et2.l("hasMainTabs", true));
            this.N = yk3Var;
            yk3Var.K3 = new eo3((Object) this, (byte) 17);
            return yk3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", dgc.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // onc, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.h5));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e c02 = c0();
        return c02 != null && c02.canBeginSlide();
    }

    @Override // onc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        nm6 nm6Var = new nm6(context, this.resourceProvider);
        this.J = nm6Var;
        final byte b = 0;
        nm6Var.setClipChildren(false);
        this.J.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        this.J.setMaxWidth(gl.M(344.0f));
        j25[] j25VarArr = new j25[6];
        this.O = j25VarArr;
        j25VarArr[0] = j25.c(context, this.resourceProvider, i25.r, 2131748450);
        final byte b2 = 1;
        this.O[1] = j25.c(context, this.resourceProvider, i25.h, 2131747969);
        final byte b3 = 2;
        this.O[2] = j25.c(context, this.resourceProvider, i25.f, 2131748449);
        final byte b4 = 3;
        this.O[3] = j25.c(context, this.resourceProvider, i25.s, 2131745210);
        this.O[4] = j25.c(context, this.resourceProvider, i25.n, 2131748451);
        j25[] j25VarArr2 = this.O;
        atb atbVar = this.resourceProvider;
        int i = this.currentAccount;
        j25 j25Var = new j25(context);
        j25Var.a.setText(ue6.M0(2131748448, null));
        j25Var.b.setVisibility(8);
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(dgc.h(i).e()));
        bc0 bc0Var = new bc0(0, X1);
        ne0 ne0Var = new ne0(context);
        ne0Var.g(X1, bc0Var);
        ne0Var.setRoundRadius(gl.M(11.0f));
        j25Var.c = ne0Var;
        j25Var.addView(ne0Var, vxe.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        j25Var.x = etb.v0(etb.Tl, atbVar);
        j25Var.s = etb.v0(etb.Rl, atbVar);
        j25Var.w = etb.v0(etb.Sl, atbVar);
        j25Var.a();
        j25VarArr2[5] = j25Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: hm6
            public final /* synthetic */ lm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b;
                byte b6 = 3;
                lm6 lm6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (lm6Var.getParentActivity() != null && lm6Var.getParentActivity() != null) {
                            hx5 K = hx5.K(lm6Var, view);
                            K.b(R.drawable.msg_contact_add, ue6.M0(2131748026, null), new gm6(lm6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, ue6.M0(2131743078, null), new gm6(lm6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = etb.b0(gl.M(28.0f), lm6Var.getThemedColor(etb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (lm6Var.getParentActivity() != null && lm6Var.getParentActivity() != null) {
                            hx5 K2 = hx5.K(lm6Var, view);
                            K2.b(R.drawable.menu_call_create, ue6.M0(2131749236, null), new gm6(lm6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, ue6.M0(2131749068, null), new gm6(lm6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = etb.b0(gl.M(28.0f), lm6Var.getThemedColor(etb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        lm6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: hm6
            public final /* synthetic */ lm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b2;
                byte b6 = 3;
                lm6 lm6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (lm6Var.getParentActivity() != null && lm6Var.getParentActivity() != null) {
                            hx5 K = hx5.K(lm6Var, view);
                            K.b(R.drawable.msg_contact_add, ue6.M0(2131748026, null), new gm6(lm6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, ue6.M0(2131743078, null), new gm6(lm6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = etb.b0(gl.M(28.0f), lm6Var.getThemedColor(etb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (lm6Var.getParentActivity() != null && lm6Var.getParentActivity() != null) {
                            hx5 K2 = hx5.K(lm6Var, view);
                            K2.b(R.drawable.menu_call_create, ue6.M0(2131749236, null), new gm6(lm6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, ue6.M0(2131749068, null), new gm6(lm6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = etb.b0(gl.M(28.0f), lm6Var.getThemedColor(etb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        lm6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: hm6
            public final /* synthetic */ lm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b3;
                byte b6 = 3;
                lm6 lm6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (lm6Var.getParentActivity() != null && lm6Var.getParentActivity() != null) {
                            hx5 K = hx5.K(lm6Var, view);
                            K.b(R.drawable.msg_contact_add, ue6.M0(2131748026, null), new gm6(lm6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, ue6.M0(2131743078, null), new gm6(lm6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = etb.b0(gl.M(28.0f), lm6Var.getThemedColor(etb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (lm6Var.getParentActivity() != null && lm6Var.getParentActivity() != null) {
                            hx5 K2 = hx5.K(lm6Var, view);
                            K2.b(R.drawable.menu_call_create, ue6.M0(2131749236, null), new gm6(lm6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, ue6.M0(2131749068, null), new gm6(lm6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = etb.b0(gl.M(28.0f), lm6Var.getThemedColor(etb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        lm6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: hm6
            public final /* synthetic */ lm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b4;
                byte b6 = 3;
                lm6 lm6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (lm6Var.getParentActivity() != null && lm6Var.getParentActivity() != null) {
                            hx5 K = hx5.K(lm6Var, view);
                            K.b(R.drawable.msg_contact_add, ue6.M0(2131748026, null), new gm6(lm6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, ue6.M0(2131743078, null), new gm6(lm6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = etb.b0(gl.M(28.0f), lm6Var.getThemedColor(etb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (lm6Var.getParentActivity() != null && lm6Var.getParentActivity() != null) {
                            hx5 K2 = hx5.K(lm6Var, view);
                            K2.b(R.drawable.menu_call_create, ue6.M0(2131749236, null), new gm6(lm6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, ue6.M0(2131749068, null), new gm6(lm6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = etb.b0(gl.M(28.0f), lm6Var.getThemedColor(etb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        lm6Var.r0(view);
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
            j25 j25Var2 = this.O[i3];
            j25Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(j25Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(etb.d6);
        d25 d25Var = this.W;
        d25Var.a(themedColor);
        eoc eocVar = new eoc(this.b);
        b25 b25Var = this.X;
        if (b25Var == null) {
            b25Var = d25Var;
        }
        b25 b25Var2 = this.Y;
        if (b25Var2 == null) {
            b25Var2 = d25Var;
        }
        wl0 wl0Var = new wl0(b25Var, b25Var2, d25Var);
        f56 f56Var = this.b;
        wl0Var.h = eocVar;
        wl0Var.i = f56Var;
        wl0Var.k = true;
        ul0 c = wl0Var.c(this.J, izd.g(this.resourceProvider), false);
        this.K = c;
        c.s(gl.M(28.0f));
        this.K.r(gl.M(7.666f));
        this.J.setBackground(this.K);
        wl0 wl0Var2 = new wl0(d25Var, d25Var, d25Var);
        f56 f56Var2 = this.b;
        wl0Var2.h = eocVar;
        wl0Var2.i = f56Var2;
        this.L = new im6(context);
        cm0 cm0Var = new cm0(wl0Var2.c(this.L, null, false));
        cm0Var.b(gl.M(60.0f), true);
        this.L.setBackground(cm0Var);
        this.b.addView(this.L, vxe.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new i10(b2));
        this.I.addView(this.J, vxe.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, vxe.e(-1, -2, 80));
        qfc qfcVar = new qfc(context);
        this.H = qfcVar;
        this.b.addView(qfcVar, vxe.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        qfc qfcVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        pfc pfcVar = new pfc(parentActivity, qfcVar2);
        this.G = pfcVar;
        pfcVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        g25 g25Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (g25Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        f0();
        a25 f = j15.f();
        if (!f.a) {
            g25Var = null;
        } else if (!f.b || i < 33) {
            g25Var = this.Y;
        }
        if (g25Var != null) {
            g25Var.n(measuredWidth, measuredHeight);
            g25Var.c.a();
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j25 j25Var;
        LaunchActivity launchActivity;
        if (i == or7.J4 || i == 2) {
            View view = this.fragmentView;
            m0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == or7.U4) {
            pfc pfcVar = this.G;
            if (pfcVar != null) {
                pfcVar.updateFileProgress(null);
                this.G.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == or7.Y1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = wja.f1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == or7.Z1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = wja.f1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == or7.X1) {
            pfc pfcVar2 = this.G;
            if (pfcVar2 != null) {
                pfcVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == or7.T4) {
            pfc pfcVar3 = this.G;
            if (pfcVar3 == null || (launchActivity = LaunchActivity.H1) == null) {
                return;
            }
            pfcVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == or7.w4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                mnc mncVar = (mnc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && mncVar != null) {
                    mncVar.a.clearViews();
                }
            }
            return;
        }
        if (i == or7.j0) {
            j25[] j25VarArr = this.O;
            if (j25VarArr == null || (j25Var = j25VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(dgc.h(i4).e()));
            j25Var.c.g(X1, new bc0(0, X1));
            return;
        }
        if (i == or7.S5) {
            g0();
        } else if (i == or7.R3 || i == or7.i5 || i == or7.R5) {
            h0();
        }
    }

    public final void e0() {
        int themedColor = getThemedColor(etb.a7);
        int themedColor2 = getThemedColor(etb.d6);
        nnc nncVar = this.c;
        this.W.a(yn2.f(nncVar != null ? nncVar.o(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        im6 im6Var = this.L;
        if (im6Var != null) {
            im6Var.invalidate();
        }
        ul0 ul0Var = this.K;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        d0();
        im6 im6Var2 = this.L;
        if (im6Var2 != null) {
            im6Var2.invalidate();
        }
        nm6 nm6Var = this.J;
        if (nm6Var != null) {
            nm6Var.invalidate();
        }
        j25[] j25VarArr = this.O;
        if (j25VarArr != null) {
            for (j25 j25Var : j25VarArr) {
                j25Var.g();
            }
        }
    }

    public final void f0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        qfc qfcVar = this.H;
        int height = ((this.b.getHeight() - this.P) - ((qfcVar == null || !qfcVar.a()) ? 0 : gl.M(44.0f))) - gl.M(8.0f);
        int M = height - gl.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((mnc) sparseArray.valueAt(i)).a;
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

    public final void g0() {
        j25 j25Var;
        if (this.J == null || (j25Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            j25Var.e(null, true, false);
            return;
        }
        boolean w = pw2.w();
        if (w) {
            fg7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (dgc.h(this.currentAccount).V && !w && fg7.f1().getBoolean("askAboutContacts2", true)) {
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
    public final ru3 getEdgeToEdgeSupportMode() {
        return ru3.c;
    }

    @Override // onc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        int currentPosition;
        nnc nncVar;
        boolean E3 = getMessagesController().E3();
        boolean w = getMessagesController().w();
        Object[] objArr = E3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (nncVar = this.c) != null && (nncVar.I || nncVar.q())) {
                this.y = true;
                return;
            }
            this.w = E3;
            this.x = w;
            boolean[] zArr = this.E;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                mnc mncVar = (mnc) sparseArray.get(0);
                mnc mncVar2 = (mnc) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (mncVar != null) {
                    sparseArray.put(1, mncVar);
                }
                if (mncVar2 != null) {
                    sparseArray.put(0, mncVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                nnc nncVar2 = this.c;
                if (nncVar2 != null && this.fragmentView != null && ((currentPosition = nncVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
        nnc nncVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view == null || (nncVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    b0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (nncVar.I || nncVar.q() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    b0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    gl.d3(new gm6(this, (byte) 7));
                } else {
                    this.c.E(this.w ? 1 : 0);
                    u0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void j0() {
        nnc nncVar = this.c;
        if (nncVar == null || this.L == null) {
            return;
        }
        float a = 1.0f - bze.a(Math.abs(3.0f - nncVar.getPositionAnimated()), 0.0f, 1.0f);
        float S1 = (1.0f - ((1.0f - gl.S1(0.0f, 1.0f, gl.R0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(S1);
        this.L.setTranslationY(a * gl.M(48.0f));
        this.L.setVisibility(S1 > 0.0f ? 0 : 8);
    }

    public final void k0(boolean z) {
        nm6 nm6Var = this.J;
        if (nm6Var != null) {
            nm6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void l0() {
        int M = gl.M(40.0f) + (-(this.H.a() ? gl.M(44.0f) : 0));
        float f = this.F.e;
        this.I.setTranslationY(gl.V1(f, M, r0));
        this.J.setClickable(f > 1.0f);
        this.J.setEnabled(f > 1.0f);
        this.J.setAlpha(f);
        this.J.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void m0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = vi7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.O[0].e(null, false, z);
        } else {
            this.O[0].e(ue6.E(i, ','), false, z);
        }
    }

    public final int n0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void o0(int i, hx5 hx5Var) {
        if (this.currentAccount != i) {
            hx5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override // onc, org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        boolean onBackPressed = super.onBackPressed(z);
        if (!onBackPressed || this.c.getCurrentPosition() == (z2 = this.w)) {
            return onBackPressed;
        }
        if (!z) {
            return false;
        }
        this.c.E(z2 ? 1 : 0);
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
        sda sdaVar = new sda(or7.f(this.currentAccount), this);
        sdaVar.b(or7.Y1);
        sdaVar.b(or7.X1);
        sdaVar.b(or7.Z1);
        sdaVar.b(or7.J4);
        sdaVar.b(2);
        sdaVar.b(or7.j0);
        sdaVar.b(or7.S5);
        sdaVar.b(or7.R3);
        sdaVar.b(or7.i5);
        sdaVar.b(or7.R5);
        sdaVar.d(or7.T4);
        sdaVar.d(or7.U4);
        sdaVar.d(or7.w4);
        this.S = sdaVar;
        h0();
        return super.onFragmentCreate();
    }

    @Override // onc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        h31.h(this.b);
        sda sdaVar = this.S;
        if (sdaVar != null) {
            sdaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override // onc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        kj5 kj5Var = this.U;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
    }

    @Override // onc, org.telegram.ui.ActionBar.e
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
        if (this.U == null && mj5.r.c()) {
            gl.e3(new gm6(this, (byte) 8), 1500L);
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

    @Override // onc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!dgc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!dgc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new xk6(num.intValue()));
        } else {
            if (dgc.n()) {
                return;
            }
            showDialog(new o76(7, this.currentAccount, null, getParentActivity(), this));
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
        dgc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        or7.f(this.currentAccount).k(or7.R5, new Object[0]);
    }

    public final void r0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (dgc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        byte b = 1;
        Collections.sort(arrayList, new ic6(b));
        hx5 K = hx5.K(this, view);
        if (dgc.c() < 4) {
            K.b(R.drawable.msg_addbot, ue6.M0(2131754477, null), new gm6(this, b), false);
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
                int i3 = etb.i6;
                Drawable Y = etb.Y(getThemedColor(i3), 0, 0);
                ytb M = cub.M(i3);
                atb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                cub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = dgc.h(intValue).f();
                bc0 bc0Var = new bc0((atb) null);
                bc0Var.q(f);
                kk3 kk3Var = new kk3(this, getParentActivity(), z);
                linearLayout.addView(kk3Var, vxe.t(34, 34, 16, 12, 0, 0, 0));
                ne0 ne0Var = new ne0(getParentActivity());
                if (z) {
                    ne0Var.setScaleX(0.833f);
                    ne0Var.setScaleY(0.833f);
                }
                ne0Var.setRoundRadius(gl.M(16.0f));
                ne0Var.getImageReceiver().d = intValue;
                ne0Var.g(f, bc0Var);
                kk3Var.addView(ne0Var, vxe.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                cub.X(textView, etb.j5, getResourceProvider());
                textView.setText(rgc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, vxe.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new zd((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, vxe.o(or7.F3, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -gl.M(4.0f));
        ShapeDrawable b0 = etb.b0(gl.M(28.0f), getThemedColor(etb.d6));
        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), etb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        mj5.r.a();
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
        throw new UnsupportedOperationException("Method not decompiled: lm6.s0(android.view.View):boolean");
    }

    public final yk3 t0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        yk3 yk3Var = new yk3(bundle);
        this.N = yk3Var;
        yk3Var.K3 = new eo3((Object) this, (byte) 17);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new mnc(yk3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            j25[] j25VarArr = this.O;
            if (i2 >= j25VarArr.length) {
                return;
            }
            j25VarArr[i2].f(n0(i2) == i, z);
            i2++;
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            l0();
            j0();
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            j25 j25Var = this.O[i];
            j25Var.K = max;
            j25Var.J = z;
            j25Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
