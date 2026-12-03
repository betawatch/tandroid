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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class en6 extends ioc implements zr7, sa4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public jgc G;
    public kgc H;
    public FrameLayout I;
    public gn6 J;
    public gm0 K;
    public bn6 L;
    public Integer M;
    public rl3 N;
    public d35[] O;
    public int P;
    public int Q;
    public int R;
    public gea S;
    public boolean T;
    public ek5 U;
    public boolean V;
    public final x25 W;
    public final a35 X;
    public final a35 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final cn0 F = new cn0(0, this, j63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final zm6 b0 = new zm6(this, 0);

    public en6() {
        if (Build.VERSION.SDK_INT >= 31) {
            a35 a35Var = new a35(null);
            l41 l41Var = new l41(this, false);
            if (a35Var.c == null) {
                a35Var.c = new pf9(a35Var.b, l41Var);
            }
            this.X = a35Var;
            a35 a35Var2 = new a35(null);
            l41 l41Var2 = new l41(this, true);
            if (a35Var2.c == null) {
                a35Var2.c = new pf9(a35Var2.b, l41Var2);
            }
            this.Y = a35Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new x25();
        this.w = getMessagesController().D3();
        this.x = getMessagesController().w();
        sy syVar = new sy(this, (byte) 11);
        setBulletinDelegate(syVar);
        t31.a(this.b, syVar);
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            l0();
            j0();
        }
    }

    @Override // ioc
    public final e a0(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new wq7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new fha(wt2.l("hasMainTabs", true));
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
        bundle3.putLong("user_id", xgc.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // ioc, org.telegram.ui.ActionBar.e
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

    @Override // ioc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        gn6 gn6Var = new gn6(context, this.resourceProvider);
        this.J = gn6Var;
        final byte b = 0;
        gn6Var.setClipChildren(false);
        this.J.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        this.J.setMaxWidth(ol.M(344.0f));
        d35[] d35VarArr = new d35[6];
        this.O = d35VarArr;
        d35VarArr[0] = d35.c(context, this.resourceProvider, c35.r, 2131748450);
        final byte b2 = 1;
        this.O[1] = d35.c(context, this.resourceProvider, c35.h, 2131747969);
        final byte b3 = 2;
        this.O[2] = d35.c(context, this.resourceProvider, c35.f, 2131748449);
        final byte b4 = 3;
        this.O[3] = d35.c(context, this.resourceProvider, c35.s, 2131745210);
        this.O[4] = d35.c(context, this.resourceProvider, c35.n, 2131748451);
        d35[] d35VarArr2 = this.O;
        rtb rtbVar = this.resourceProvider;
        int i = this.currentAccount;
        d35 d35Var = new d35(context);
        d35Var.a.setText(of6.M0(2131748448, null));
        d35Var.b.setVisibility(8);
        TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(xgc.h(i).e()));
        oc0 oc0Var = new oc0(0, X1);
        af0 af0Var = new af0(context);
        af0Var.g(X1, oc0Var);
        af0Var.setRoundRadius(ol.M(11.0f));
        d35Var.c = af0Var;
        d35Var.addView(af0Var, sye.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        d35Var.x = wtb.v0(wtb.Tl, rtbVar);
        d35Var.s = wtb.v0(wtb.Rl, rtbVar);
        d35Var.w = wtb.v0(wtb.Sl, rtbVar);
        d35Var.a();
        d35VarArr2[5] = d35Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: an6
            public final /* synthetic */ en6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b;
                byte b6 = 3;
                en6 en6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (en6Var.getParentActivity() != null && en6Var.getParentActivity() != null) {
                            by5 K = by5.K(en6Var, view);
                            K.b(R.drawable.msg_contact_add, of6.M0(2131748026, null), new zm6(en6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, of6.M0(2131743077, null), new zm6(en6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ol.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                            b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (en6Var.getParentActivity() != null && en6Var.getParentActivity() != null) {
                            by5 K2 = by5.K(en6Var, view);
                            K2.b(R.drawable.menu_call_create, of6.M0(2131749236, null), new zm6(en6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, of6.M0(2131749068, null), new zm6(en6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ol.M(4.0f));
                            ShapeDrawable b02 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                            b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        en6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: an6
            public final /* synthetic */ en6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b2;
                byte b6 = 3;
                en6 en6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (en6Var.getParentActivity() != null && en6Var.getParentActivity() != null) {
                            by5 K = by5.K(en6Var, view);
                            K.b(R.drawable.msg_contact_add, of6.M0(2131748026, null), new zm6(en6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, of6.M0(2131743077, null), new zm6(en6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ol.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                            b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (en6Var.getParentActivity() != null && en6Var.getParentActivity() != null) {
                            by5 K2 = by5.K(en6Var, view);
                            K2.b(R.drawable.menu_call_create, of6.M0(2131749236, null), new zm6(en6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, of6.M0(2131749068, null), new zm6(en6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ol.M(4.0f));
                            ShapeDrawable b02 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                            b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        en6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: an6
            public final /* synthetic */ en6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b3;
                byte b6 = 3;
                en6 en6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (en6Var.getParentActivity() != null && en6Var.getParentActivity() != null) {
                            by5 K = by5.K(en6Var, view);
                            K.b(R.drawable.msg_contact_add, of6.M0(2131748026, null), new zm6(en6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, of6.M0(2131743077, null), new zm6(en6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ol.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                            b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (en6Var.getParentActivity() != null && en6Var.getParentActivity() != null) {
                            by5 K2 = by5.K(en6Var, view);
                            K2.b(R.drawable.menu_call_create, of6.M0(2131749236, null), new zm6(en6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, of6.M0(2131749068, null), new zm6(en6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ol.M(4.0f));
                            ShapeDrawable b02 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                            b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        en6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: an6
            public final /* synthetic */ en6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b4;
                byte b6 = 3;
                en6 en6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (en6Var.getParentActivity() != null && en6Var.getParentActivity() != null) {
                            by5 K = by5.K(en6Var, view);
                            K.b(R.drawable.msg_contact_add, of6.M0(2131748026, null), new zm6(en6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, of6.M0(2131743077, null), new zm6(en6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -ol.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                            b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (en6Var.getParentActivity() != null && en6Var.getParentActivity() != null) {
                            by5 K2 = by5.K(en6Var, view);
                            K2.b(R.drawable.menu_call_create, of6.M0(2131749236, null), new zm6(en6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, of6.M0(2131749068, null), new zm6(en6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -ol.M(4.0f));
                            ShapeDrawable b02 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                            b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        en6Var.r0(view);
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
            d35 d35Var2 = this.O[i3];
            d35Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(d35Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(wtb.d6);
        x25 x25Var = this.W;
        x25Var.a(themedColor);
        yoc yocVar = new yoc(this.b);
        v25 v25Var = this.X;
        if (v25Var == null) {
            v25Var = x25Var;
        }
        v25 v25Var2 = this.Y;
        if (v25Var2 == null) {
            v25Var2 = x25Var;
        }
        im0 im0Var = new im0(v25Var, v25Var2, x25Var);
        z56 z56Var = this.b;
        im0Var.h = yocVar;
        im0Var.i = z56Var;
        im0Var.k = true;
        gm0 c = im0Var.c(this.J, h0e.g(this.resourceProvider), false);
        this.K = c;
        c.s(ol.M(28.0f));
        this.K.r(ol.M(7.666f));
        this.J.setBackground(this.K);
        im0 im0Var2 = new im0(x25Var, x25Var, x25Var);
        z56 z56Var2 = this.b;
        im0Var2.h = yocVar;
        im0Var2.i = z56Var2;
        this.L = new bn6(context);
        om0 om0Var = new om0(im0Var2.c(this.L, null, false));
        om0Var.b(ol.M(60.0f), true);
        this.L.setBackground(om0Var);
        this.b.addView(this.L, sye.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new v10(b2));
        this.I.addView(this.J, sye.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, sye.e(-1, -2, 80));
        kgc kgcVar = new kgc(context);
        this.H = kgcVar;
        this.b.addView(kgcVar, sye.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        kgc kgcVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        jgc jgcVar = new jgc(parentActivity, kgcVar2);
        this.G = jgcVar;
        jgcVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        a35 a35Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (a35Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        f0();
        u25 f = d25.f();
        if (!f.a) {
            a35Var = null;
        } else if (!f.b || i < 33) {
            a35Var = this.Y;
        }
        if (a35Var != null) {
            a35Var.n(measuredWidth, measuredHeight);
            a35Var.c.a();
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d35 d35Var;
        LaunchActivity launchActivity;
        if (i == ds7.J4 || i == 2) {
            View view = this.fragmentView;
            m0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == ds7.U4) {
            jgc jgcVar = this.G;
            if (jgcVar != null) {
                jgcVar.updateFileProgress(null);
                this.G.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == ds7.Y1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = lka.e1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == ds7.Z1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = lka.e1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == ds7.X1) {
            jgc jgcVar2 = this.G;
            if (jgcVar2 != null) {
                jgcVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == ds7.T4) {
            jgc jgcVar3 = this.G;
            if (jgcVar3 == null || (launchActivity = LaunchActivity.H1) == null) {
                return;
            }
            jgcVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == ds7.w4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                goc gocVar = (goc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && gocVar != null) {
                    gocVar.a.clearViews();
                }
            }
            return;
        }
        if (i == ds7.j0) {
            d35[] d35VarArr = this.O;
            if (d35VarArr == null || (d35Var = d35VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(xgc.h(i4).e()));
            d35Var.c.g(X1, new oc0(0, X1));
            return;
        }
        if (i == ds7.S5) {
            g0();
        } else if (i == ds7.R3 || i == ds7.i5 || i == ds7.R5) {
            h0();
        }
    }

    public final void e0() {
        int themedColor = getThemedColor(wtb.a7);
        int themedColor2 = getThemedColor(wtb.d6);
        hoc hocVar = this.c;
        this.W.a(lo2.f(hocVar != null ? hocVar.o(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        bn6 bn6Var = this.L;
        if (bn6Var != null) {
            bn6Var.invalidate();
        }
        gm0 gm0Var = this.K;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        d0();
        bn6 bn6Var2 = this.L;
        if (bn6Var2 != null) {
            bn6Var2.invalidate();
        }
        gn6 gn6Var = this.J;
        if (gn6Var != null) {
            gn6Var.invalidate();
        }
        d35[] d35VarArr = this.O;
        if (d35VarArr != null) {
            for (d35 d35Var : d35VarArr) {
                d35Var.g();
            }
        }
    }

    public final void f0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        kgc kgcVar = this.H;
        int height = ((this.b.getHeight() - this.P) - ((kgcVar == null || !kgcVar.a()) ? 0 : ol.M(44.0f))) - ol.M(8.0f);
        int M = height - ol.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((goc) sparseArray.valueAt(i)).a;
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
        d35 d35Var;
        if (this.J == null || (d35Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            d35Var.e(null, true, false);
            return;
        }
        boolean w = ix2.w();
        if (w) {
            yg7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (xgc.h(this.currentAccount).V && !w && yg7.f1().getBoolean("askAboutContacts2", true)) {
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

    @Override // ioc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        int currentPosition;
        hoc hocVar;
        boolean D3 = getMessagesController().D3();
        boolean w = getMessagesController().w();
        Object[] objArr = D3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (hocVar = this.c) != null && (hocVar.I || hocVar.q())) {
                this.y = true;
                return;
            }
            this.w = D3;
            this.x = w;
            boolean[] zArr = this.E;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                goc gocVar = (goc) sparseArray.get(0);
                goc gocVar2 = (goc) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (gocVar != null) {
                    sparseArray.put(1, gocVar);
                }
                if (gocVar2 != null) {
                    sparseArray.put(0, gocVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                hoc hocVar2 = this.c;
                if (hocVar2 != null && this.fragmentView != null && ((currentPosition = hocVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
        hoc hocVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view == null || (hocVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    b0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (hocVar.I || hocVar.q() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    b0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    ol.d3(new zm6(this, (byte) 7));
                } else {
                    this.c.D(this.w ? 1 : 0);
                    u0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void j0() {
        hoc hocVar = this.c;
        if (hocVar == null || this.L == null) {
            return;
        }
        float a = 1.0f - yze.a(Math.abs(3.0f - hocVar.getPositionAnimated()), 0.0f, 1.0f);
        float S1 = (1.0f - ((1.0f - ol.S1(0.0f, 1.0f, ol.R0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(S1);
        this.L.setTranslationY(a * ol.M(48.0f));
        this.L.setVisibility(S1 > 0.0f ? 0 : 8);
    }

    public final void k0(boolean z) {
        gn6 gn6Var = this.J;
        if (gn6Var != null) {
            gn6Var.j(this.O[1], this.w, z);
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
        int i = oj7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.O[0].e(null, false, z);
        } else {
            this.O[0].e(of6.E(i, ','), false, z);
        }
    }

    public final int n0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void o0(int i, by5 by5Var) {
        if (this.currentAccount != i) {
            by5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override // ioc, org.telegram.ui.ActionBar.e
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
        gea geaVar = new gea(ds7.f(this.currentAccount), this);
        geaVar.b(ds7.Y1);
        geaVar.b(ds7.X1);
        geaVar.b(ds7.Z1);
        geaVar.b(ds7.J4);
        geaVar.b(2);
        geaVar.b(ds7.j0);
        geaVar.b(ds7.S5);
        geaVar.b(ds7.R3);
        geaVar.b(ds7.i5);
        geaVar.b(ds7.R5);
        geaVar.d(ds7.T4);
        geaVar.d(ds7.U4);
        geaVar.d(ds7.w4);
        this.S = geaVar;
        h0();
        return super.onFragmentCreate();
    }

    @Override // ioc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        t31.h(this.b);
        gea geaVar = this.S;
        if (geaVar != null) {
            geaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override // ioc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ek5 ek5Var = this.U;
        if (ek5Var != null) {
            ek5Var.f(true);
        }
    }

    @Override // ioc, org.telegram.ui.ActionBar.e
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
        if (this.U == null && gk5.r.c()) {
            ol.e3(new zm6(this, (byte) 8), 1500L);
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

    @Override // ioc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void p0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!xgc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!xgc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new rl6(num.intValue()));
        } else {
            if (xgc.n()) {
                return;
            }
            showDialog(new i86(7, this.currentAccount, null, getParentActivity(), this));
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
        xgc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        ds7.f(this.currentAccount).k(ds7.R5, new Object[0]);
    }

    public final void r0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (xgc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        byte b = 1;
        Collections.sort(arrayList, new cd6(b));
        by5 K = by5.K(this, view);
        if (xgc.c() < 4) {
            K.b(R.drawable.msg_addbot, of6.M0(2131754477, null), new zm6(this, b), false);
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
                rtb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                uub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = xgc.h(intValue).f();
                oc0 oc0Var = new oc0((rtb) null);
                oc0Var.q(f);
                dl3 dl3Var = new dl3(this, getParentActivity(), z);
                linearLayout.addView(dl3Var, sye.t(34, 34, 16, 12, 0, 0, 0));
                af0 af0Var = new af0(getParentActivity());
                if (z) {
                    af0Var.setScaleX(0.833f);
                    af0Var.setScaleY(0.833f);
                }
                af0Var.setRoundRadius(ol.M(16.0f));
                af0Var.getImageReceiver().d = intValue;
                af0Var.g(f, oc0Var);
                dl3Var.addView(af0Var, sye.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                uub.X(textView, wtb.j5, getResourceProvider());
                textView.setText(lhc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, sye.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new he((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, sye.o(ds7.F3, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -ol.M(4.0f));
        ShapeDrawable b0 = wtb.b0(ol.M(28.0f), getThemedColor(wtb.d6));
        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        gk5.r.a();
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
        throw new UnsupportedOperationException("Method not decompiled: en6.s0(android.view.View):boolean");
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
        this.a.put(z ? 1 : 0, new goc(rl3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            d35[] d35VarArr = this.O;
            if (i2 >= d35VarArr.length) {
                return;
            }
            d35VarArr[i2].f(n0(i2) == i, z);
            i2++;
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            d35 d35Var = this.O[i];
            d35Var.K = max;
            d35Var.J = z;
            d35Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
