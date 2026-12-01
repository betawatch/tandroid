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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mm6 extends knc implements jr7, z94 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public nfc G;
    public ofc H;
    public FrameLayout I;
    public om6 J;
    public ul0 K;
    public jm6 L;
    public Integer M;
    public yk3 N;
    public k25[] O;
    public int P;
    public int Q;
    public int R;
    public rda S;
    public boolean T;
    public lj5 U;
    public boolean V;
    public final e25 W;
    public final h25 X;
    public final h25 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final qm0 F = new qm0(0, this, q53.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final hm6 b0 = new hm6(this, 0);

    public mm6() {
        if (Build.VERSION.SDK_INT >= 31) {
            h25 h25Var = new h25(null);
            z31 z31Var = new z31(this, false);
            if (h25Var.c == null) {
                h25Var.c = new ze9(h25Var.b, z31Var);
            }
            this.X = h25Var;
            h25 h25Var2 = new h25(null);
            z31 z31Var2 = new z31(this, true);
            if (h25Var2.c == null) {
                h25Var2.c = new ze9(h25Var2.b, z31Var2);
            }
            this.Y = h25Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new e25();
        this.w = getMessagesController().E3();
        this.x = getMessagesController().w();
        fy fyVar = new fy(this, (byte) 11);
        setBulletinDelegate(fyVar);
        h31.a(this.b, fyVar);
    }

    @Override // knc
    public final e Z(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new gq7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new qga(et2.l("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new w91(bundle2);
        }
        if (i == z) {
            yk3 yk3Var = new yk3(et2.l("hasMainTabs", true));
            this.N = yk3Var;
            yk3Var.K3 = new fo3((Object) this, (byte) 17);
            return yk3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", bgc.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // knc, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.h5));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    public final void c0() {
        h25 h25Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (h25Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        e0();
        b25 f = k15.f();
        if (!f.a) {
            h25Var = null;
        } else if (!f.b || i < 33) {
            h25Var = this.Y;
        }
        if (h25Var != null) {
            h25Var.n(measuredWidth, measuredHeight);
            h25Var.c.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e b0 = b0();
        return b0 != null && b0.canBeginSlide();
    }

    @Override // knc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        om6 om6Var = new om6(context, this.resourceProvider);
        this.J = om6Var;
        final byte b = 0;
        om6Var.setClipChildren(false);
        this.J.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        this.J.setMaxWidth(gl.M(344.0f));
        k25[] k25VarArr = new k25[6];
        this.O = k25VarArr;
        k25VarArr[0] = k25.c(context, this.resourceProvider, j25.r, 2131748453);
        final byte b2 = 1;
        this.O[1] = k25.c(context, this.resourceProvider, j25.h, 2131747974);
        final byte b3 = 2;
        this.O[2] = k25.c(context, this.resourceProvider, j25.f, 2131748452);
        final byte b4 = 3;
        this.O[3] = k25.c(context, this.resourceProvider, j25.s, 2131745215);
        this.O[4] = k25.c(context, this.resourceProvider, j25.n, 2131748454);
        k25[] k25VarArr2 = this.O;
        ysb ysbVar = this.resourceProvider;
        int i = this.currentAccount;
        k25 k25Var = new k25(context);
        k25Var.a.setText(ve6.M0(2131748451, null));
        k25Var.b.setVisibility(8);
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(bgc.h(i).e()));
        bc0 bc0Var = new bc0(0, X1);
        ne0 ne0Var = new ne0(context);
        ne0Var.g(X1, bc0Var);
        ne0Var.setRoundRadius(gl.M(11.0f));
        k25Var.c = ne0Var;
        k25Var.addView(ne0Var, uxe.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        k25Var.x = ctb.v0(ctb.Tl, ysbVar);
        k25Var.s = ctb.v0(ctb.Rl, ysbVar);
        k25Var.w = ctb.v0(ctb.Sl, ysbVar);
        k25Var.a();
        k25VarArr2[5] = k25Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: im6
            public final /* synthetic */ mm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b;
                byte b6 = 3;
                mm6 mm6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (mm6Var.getParentActivity() != null && mm6Var.getParentActivity() != null) {
                            ix5 K = ix5.K(mm6Var, view);
                            K.b(R.drawable.msg_contact_add, ve6.M0(2131748029, null), new hm6(mm6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, ve6.M0(2131743083, null), new hm6(mm6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = ctb.b0(gl.M(28.0f), mm6Var.getThemedColor(ctb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), ctb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (mm6Var.getParentActivity() != null && mm6Var.getParentActivity() != null) {
                            ix5 K2 = ix5.K(mm6Var, view);
                            K2.b(R.drawable.menu_call_create, ve6.M0(2131749236, null), new hm6(mm6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, ve6.M0(2131749068, null), new hm6(mm6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = ctb.b0(gl.M(28.0f), mm6Var.getThemedColor(ctb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), ctb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        mm6Var.q0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: im6
            public final /* synthetic */ mm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b2;
                byte b6 = 3;
                mm6 mm6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (mm6Var.getParentActivity() != null && mm6Var.getParentActivity() != null) {
                            ix5 K = ix5.K(mm6Var, view);
                            K.b(R.drawable.msg_contact_add, ve6.M0(2131748029, null), new hm6(mm6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, ve6.M0(2131743083, null), new hm6(mm6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = ctb.b0(gl.M(28.0f), mm6Var.getThemedColor(ctb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), ctb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (mm6Var.getParentActivity() != null && mm6Var.getParentActivity() != null) {
                            ix5 K2 = ix5.K(mm6Var, view);
                            K2.b(R.drawable.menu_call_create, ve6.M0(2131749236, null), new hm6(mm6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, ve6.M0(2131749068, null), new hm6(mm6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = ctb.b0(gl.M(28.0f), mm6Var.getThemedColor(ctb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), ctb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        mm6Var.q0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: im6
            public final /* synthetic */ mm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b3;
                byte b6 = 3;
                mm6 mm6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (mm6Var.getParentActivity() != null && mm6Var.getParentActivity() != null) {
                            ix5 K = ix5.K(mm6Var, view);
                            K.b(R.drawable.msg_contact_add, ve6.M0(2131748029, null), new hm6(mm6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, ve6.M0(2131743083, null), new hm6(mm6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = ctb.b0(gl.M(28.0f), mm6Var.getThemedColor(ctb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), ctb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (mm6Var.getParentActivity() != null && mm6Var.getParentActivity() != null) {
                            ix5 K2 = ix5.K(mm6Var, view);
                            K2.b(R.drawable.menu_call_create, ve6.M0(2131749236, null), new hm6(mm6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, ve6.M0(2131749068, null), new hm6(mm6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = ctb.b0(gl.M(28.0f), mm6Var.getThemedColor(ctb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), ctb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        mm6Var.q0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: im6
            public final /* synthetic */ mm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b5 = b4;
                byte b6 = 3;
                mm6 mm6Var = this.b;
                switch (b5) {
                    case 0:
                        break;
                    case 1:
                        if (mm6Var.getParentActivity() != null && mm6Var.getParentActivity() != null) {
                            ix5 K = ix5.K(mm6Var, view);
                            K.b(R.drawable.msg_contact_add, ve6.M0(2131748029, null), new hm6(mm6Var, (byte) 4), false);
                            K.b(R.drawable.msg_calls, ve6.M0(2131743083, null), new hm6(mm6Var, (byte) 5), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -gl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = ctb.b0(gl.M(28.0f), mm6Var.getThemedColor(ctb.d6));
                            b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), ctb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 2:
                        if (mm6Var.getParentActivity() != null && mm6Var.getParentActivity() != null) {
                            ix5 K2 = ix5.K(mm6Var, view);
                            K2.b(R.drawable.menu_call_create, ve6.M0(2131749236, null), new hm6(mm6Var, (byte) 2), false);
                            K2.b(R.drawable.msg_archive_hide, ve6.M0(2131749068, null), new hm6(mm6Var, b6), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -gl.M(4.0f));
                            ShapeDrawable b02 = ctb.b0(gl.M(28.0f), mm6Var.getThemedColor(ctb.d6));
                            b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), ctb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        mm6Var.q0(view);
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
            k25 k25Var2 = this.O[i3];
            k25Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(k25Var2, true, false);
        }
        j0(false);
        t0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(ctb.d6);
        e25 e25Var = this.W;
        e25Var.a(themedColor);
        aoc aocVar = new aoc(this.b);
        c25 c25Var = this.X;
        if (c25Var == null) {
            c25Var = e25Var;
        }
        c25 c25Var2 = this.Y;
        if (c25Var2 == null) {
            c25Var2 = e25Var;
        }
        wl0 wl0Var = new wl0(c25Var, c25Var2, e25Var);
        g56 g56Var = this.b;
        wl0Var.h = aocVar;
        wl0Var.i = g56Var;
        wl0Var.k = true;
        ul0 c = wl0Var.c(this.J, hzd.g(this.resourceProvider), false);
        this.K = c;
        c.s(gl.M(28.0f));
        this.K.r(gl.M(7.666f));
        this.J.setBackground(this.K);
        wl0 wl0Var2 = new wl0(e25Var, e25Var, e25Var);
        g56 g56Var2 = this.b;
        wl0Var2.h = aocVar;
        wl0Var2.i = g56Var2;
        this.L = new jm6(context);
        cm0 cm0Var = new cm0(wl0Var2.c(this.L, null, false));
        cm0Var.b(gl.M(60.0f), true);
        this.L.setBackground(cm0Var);
        this.b.addView(this.L, uxe.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new i10(b2));
        this.I.addView(this.J, uxe.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, uxe.e(-1, -2, 80));
        ofc ofcVar = new ofc(context);
        this.H = ofcVar;
        this.b.addView(ofcVar, uxe.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        ofc ofcVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        nfc nfcVar = new nfc(parentActivity, ofcVar2);
        this.G = nfcVar;
        nfcVar.updateAppUpdateViews(this.currentAccount, false);
        l0(false);
        return this.b;
    }

    public final void d0() {
        int themedColor = getThemedColor(ctb.a7);
        int themedColor2 = getThemedColor(ctb.d6);
        jnc jncVar = this.c;
        this.W.a(yn2.f(jncVar != null ? jncVar.o(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        jm6 jm6Var = this.L;
        if (jm6Var != null) {
            jm6Var.invalidate();
        }
        ul0 ul0Var = this.K;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        c0();
        jm6 jm6Var2 = this.L;
        if (jm6Var2 != null) {
            jm6Var2.invalidate();
        }
        om6 om6Var = this.J;
        if (om6Var != null) {
            om6Var.invalidate();
        }
        k25[] k25VarArr = this.O;
        if (k25VarArr != null) {
            for (k25 k25Var : k25VarArr) {
                k25Var.g();
            }
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k25 k25Var;
        LaunchActivity launchActivity;
        if (i == nr7.J4 || i == 2) {
            View view = this.fragmentView;
            l0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == nr7.U4) {
            nfc nfcVar = this.G;
            if (nfcVar != null) {
                nfcVar.updateFileProgress(null);
                this.G.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == nr7.Y1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = vja.f1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == nr7.Z1) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = vja.f1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == nr7.X1) {
            nfc nfcVar2 = this.G;
            if (nfcVar2 != null) {
                nfcVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == nr7.T4) {
            nfc nfcVar3 = this.G;
            if (nfcVar3 == null || (launchActivity = LaunchActivity.H1) == null) {
                return;
            }
            nfcVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == nr7.w4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                inc incVar = (inc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && incVar != null) {
                    incVar.a.clearViews();
                }
            }
            return;
        }
        if (i == nr7.j0) {
            k25[] k25VarArr = this.O;
            if (k25VarArr == null || (k25Var = k25VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(bgc.h(i4).e()));
            k25Var.c.g(X1, new bc0(0, X1));
            return;
        }
        if (i == nr7.S5) {
            f0();
        } else if (i == nr7.R3 || i == nr7.i5 || i == nr7.R5) {
            g0();
        }
    }

    public final void e0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        ofc ofcVar = this.H;
        int height = ((this.b.getHeight() - this.P) - ((ofcVar == null || !ofcVar.a()) ? 0 : gl.M(44.0f))) - gl.M(8.0f);
        int M = height - gl.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((inc) sparseArray.valueAt(i)).a;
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

    public final void f0() {
        k25 k25Var;
        if (this.J == null || (k25Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            k25Var.e(null, true, false);
            return;
        }
        boolean w = pw2.w();
        if (w) {
            fg7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (bgc.h(this.currentAccount).V && !w && fg7.f1().getBoolean("askAboutContacts2", true)) {
            this.O[2].e("!", true, true);
        } else {
            this.O[2].e(null, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0() {
        int currentPosition;
        jnc jncVar;
        boolean E3 = getMessagesController().E3();
        boolean w = getMessagesController().w();
        Object[] objArr = E3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (jncVar = this.c) != null && (jncVar.I || jncVar.q())) {
                this.y = true;
                return;
            }
            this.w = E3;
            this.x = w;
            boolean[] zArr = this.E;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                inc incVar = (inc) sparseArray.get(0);
                inc incVar2 = (inc) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (incVar != null) {
                    sparseArray.put(1, incVar);
                }
                if (incVar2 != null) {
                    sparseArray.put(0, incVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                jnc jncVar2 = this.c;
                if (jncVar2 != null && this.fragmentView != null && ((currentPosition = jncVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
    public final su3 getEdgeToEdgeSupportMode() {
        return su3.c;
    }

    @Override // knc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0(boolean z) {
        jnc jncVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view == null || (jncVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    a0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (jncVar.I || jncVar.q() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    a0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    gl.d3(new hm6(this, (byte) 7));
                } else {
                    this.c.E(this.w ? 1 : 0);
                    t0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void i0() {
        jnc jncVar = this.c;
        if (jncVar == null || this.L == null) {
            return;
        }
        float a = 1.0f - aze.a(Math.abs(3.0f - jncVar.getPositionAnimated()), 0.0f, 1.0f);
        float S1 = (1.0f - ((1.0f - gl.S1(0.0f, 1.0f, gl.R0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(S1);
        this.L.setTranslationY(a * gl.M(48.0f));
        this.L.setVisibility(S1 > 0.0f ? 0 : 8);
    }

    public final void j0(boolean z) {
        om6 om6Var = this.J;
        if (om6Var != null) {
            om6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void k0() {
        int M = gl.M(40.0f) + (-(this.H.a() ? gl.M(44.0f) : 0));
        float f = this.F.e;
        this.I.setTranslationY(gl.V1(f, M, r0));
        this.J.setClickable(f > 1.0f);
        this.J.setEnabled(f > 1.0f);
        this.J.setAlpha(f);
        this.J.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void l0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = vi7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.O[0].e(null, false, z);
        } else {
            this.O[0].e(ve6.E(i, ','), false, z);
        }
    }

    public final int m0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void n0(int i, ix5 ix5Var) {
        if (this.currentAccount != i) {
            ix5Var.v();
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
            if (!bgc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!bgc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new yk6(num.intValue()));
        } else {
            if (bgc.n()) {
                return;
            }
            showDialog(new p76(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    @Override // knc, org.telegram.ui.ActionBar.e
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
        e b0 = b0();
        if (b0 != null) {
            b0.onBeginSlide();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rda rdaVar = new rda(nr7.f(this.currentAccount), this);
        rdaVar.b(nr7.Y1);
        rdaVar.b(nr7.X1);
        rdaVar.b(nr7.Z1);
        rdaVar.b(nr7.J4);
        rdaVar.b(2);
        rdaVar.b(nr7.j0);
        rdaVar.b(nr7.S5);
        rdaVar.b(nr7.R3);
        rdaVar.b(nr7.i5);
        rdaVar.b(nr7.R5);
        rdaVar.d(nr7.T4);
        rdaVar.d(nr7.U4);
        rdaVar.d(nr7.w4);
        this.S = rdaVar;
        g0();
        return super.onFragmentCreate();
    }

    @Override // knc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        h31.h(this.b);
        rda rdaVar = this.S;
        if (rdaVar != null) {
            rdaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override // knc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        lj5 lj5Var = this.U;
        if (lj5Var != null) {
            lj5Var.f(true);
        }
    }

    @Override // knc, org.telegram.ui.ActionBar.e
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
        if (this.U == null && nj5.r.c()) {
            gl.e3(new hm6(this, (byte) 8), 1500L);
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

    @Override // knc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void p0() {
        bgc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        nr7.f(this.currentAccount).k(nr7.R5, new Object[0]);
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
            if (bgc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        byte b = 1;
        Collections.sort(arrayList, new jc6(b));
        ix5 K = ix5.K(this, view);
        if (bgc.c() < 4) {
            K.b(R.drawable.msg_addbot, ve6.M0(2131754477, null), new hm6(this, b), false);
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
                int i3 = ctb.i6;
                Drawable Y = ctb.Y(getThemedColor(i3), 0, 0);
                wtb M = aub.M(i3);
                ysb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                aub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = bgc.h(intValue).f();
                bc0 bc0Var = new bc0((ysb) null);
                bc0Var.q(f);
                kk3 kk3Var = new kk3(this, getParentActivity(), z);
                linearLayout.addView(kk3Var, uxe.t(34, 34, 16, 12, 0, 0, 0));
                ne0 ne0Var = new ne0(getParentActivity());
                if (z) {
                    ne0Var.setScaleX(0.833f);
                    ne0Var.setScaleY(0.833f);
                }
                ne0Var.setRoundRadius(gl.M(16.0f));
                ne0Var.getImageReceiver().d = intValue;
                ne0Var.g(f, bc0Var);
                kk3Var.addView(ne0Var, uxe.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                aub.X(textView, ctb.j5, getResourceProvider());
                textView.setText(ogc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, uxe.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new zd((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, uxe.o(nr7.F3, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -gl.M(4.0f));
        ShapeDrawable b0 = ctb.b0(gl.M(28.0f), getThemedColor(ctb.d6));
        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), ctb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        nj5.r.a();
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
        throw new UnsupportedOperationException("Method not decompiled: mm6.r0(android.view.View):boolean");
    }

    public final yk3 s0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        yk3 yk3Var = new yk3(bundle);
        this.N = yk3Var;
        yk3Var.K3 = new fo3((Object) this, (byte) 17);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new inc(yk3Var));
        return this.N;
    }

    public final void t0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            k25[] k25VarArr = this.O;
            if (i2 >= k25VarArr.length) {
                return;
            }
            k25VarArr[i2].f(m0(i2) == i, z);
            i2++;
        }
    }

    public final void u0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(m0(i) - f));
            k25 k25Var = this.O[i];
            k25Var.K = max;
            k25Var.J = z;
            k25Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            k0();
            i0();
        }
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
