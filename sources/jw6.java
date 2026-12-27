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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jw6 extends dne implements m28, zf4 {
    public static final int[] f0 = {1, 0, 2, 3, 4, 5};
    public nde J;
    public v65 K;
    public FrameLayout L;
    public lw6 M;
    public eo0 N;
    public gw6 O;
    public Integer P;
    public yp3 Q;
    public hb5[] R;
    public int S;
    public int T;
    public int U;
    public e4f V;
    public boolean W;
    public ls5 X;
    public boolean Y;
    public final ab5 Z;
    public final eb5 a0;
    public final eb5 b0;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] H = new boolean[4];
    public final bp0 I = new bp0(0, this, c93.h, 380, true);
    public final RectF c0 = new RectF();
    public final RectF d0 = new RectF();
    public final ew6 e0 = new ew6(this, 0);

    public jw6() {
        if (Build.VERSION.SDK_INT >= 31) {
            eb5 eb5Var = new eb5(null);
            g61 g61Var = new g61(this, false);
            if (eb5Var.c == null) {
                eb5Var.c = new rq9(eb5Var.b, g61Var);
            }
            this.a0 = eb5Var;
            eb5 eb5Var2 = new eb5(null);
            g61 g61Var2 = new g61(this, true);
            if (eb5Var2.c == null) {
                eb5Var2.c = new rq9(eb5Var2.b, g61Var2);
            }
            this.b0 = eb5Var2;
        } else {
            this.a0 = null;
            this.b0 = null;
        }
        this.Z = new ab5();
        this.w = getMessagesController().K3();
        this.x = getMessagesController().w();
        i00 i00Var = new i00(this, (byte) 13);
        setBulletinDelegate(i00Var);
        p51.a(this.b, i00Var);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final boolean A0(android.view.View r29) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jw6.A0(android.view.View):boolean");
    }

    public final yp3 B0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        yp3 yp3Var = new yp3(bundle);
        this.Q = yp3Var;
        yp3Var.N3 = new gk3((Object) this, (byte) 21);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new bne(yp3Var));
        return this.Q;
    }

    public final void C0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            hb5[] hb5VarArr = this.R;
            if (i2 >= hb5VarArr.length) {
                return;
            }
            hb5VarArr[i2].f(v0(i2) == i, z);
            i2++;
        }
    }

    public final void D0(boolean z, float f) {
        for (int i = 0; i < this.R.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(v0(i) - f));
            hb5 hb5Var = this.R[i];
            hb5Var.N = max;
            hb5Var.M = z;
            hb5Var.invalidate();
        }
        this.M.invalidate();
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            t0();
            r0();
        }
    }

    @Override // dne, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.b5));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e k0 = k0();
        return k0 != null && k0.canBeginSlide();
    }

    @Override // dne, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        lw6 lw6Var = new lw6(context, this.resourceProvider);
        this.M = lw6Var;
        final byte b = 0;
        lw6Var.setClipChildren(false);
        this.M.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        this.M.setMaxWidth(an.M(344.0f));
        hb5[] hb5VarArr = new hb5[6];
        this.R = hb5VarArr;
        hb5VarArr[0] = hb5.c(context, this.resourceProvider, gb5.r, 2131748346);
        final byte b2 = 1;
        this.R[1] = hb5.c(context, this.resourceProvider, gb5.h, 2131747831);
        final byte b3 = 2;
        this.R[2] = hb5.c(context, this.resourceProvider, gb5.f, 2131748345);
        final byte b4 = 3;
        this.R[3] = hb5.c(context, this.resourceProvider, gb5.s, 2131745051);
        final byte b5 = 4;
        this.R[4] = hb5.c(context, this.resourceProvider, gb5.n, 2131748347);
        hb5[] hb5VarArr2 = this.R;
        bqd bqdVar = this.resourceProvider;
        int i = this.currentAccount;
        hb5 hb5Var = new hb5(context);
        hb5Var.a.setText(oo6.M0(2131748344, null));
        hb5Var.b.setVisibility(8);
        TLRPC.User b22 = wp7.w1(i).b2(Long.valueOf(aee.h(i).e()));
        je0 je0Var = new je0(0, b22);
        vg0 vg0Var = new vg0(context);
        vg0Var.g(b22, je0Var);
        vg0Var.setRoundRadius(an.M(11.0f));
        hb5Var.c = vg0Var;
        hb5Var.addView(vg0Var, hyg.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        hb5Var.x = fqd.u0(fqd.Ll, bqdVar);
        hb5Var.s = fqd.u0(fqd.Jl, bqdVar);
        hb5Var.w = fqd.u0(fqd.Kl, bqdVar);
        hb5Var.a();
        hb5VarArr2[5] = hb5Var;
        this.R[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: fw6
            public final /* synthetic */ jw6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b;
                byte b7 = 3;
                int i2 = 0;
                jw6 jw6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = jw6Var.a;
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null && jw6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((bne) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof k08) {
                                        k08 k08Var = (k08) eVar;
                                        k08Var.presentFragment(new i18(new al3(k08Var, (byte) 23)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    jw6Var.presentFragment(new i18(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K = w66.K(jw6Var, view);
                            K.b(R.drawable.msg_contact_add, oo6.M0(2131747917, null), new ew6(jw6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, oo6.M0(2131742884, null), new ew6(jw6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -an.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K2 = w66.K(jw6Var, view);
                            K2.b(R.drawable.menu_call_create, oo6.M0(2131749132, null), new ew6(jw6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, oo6.M0(2131748964, null), new ew6(jw6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -an.M(4.0f));
                            ShapeDrawable Z2 = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        jw6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[1].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: fw6
            public final /* synthetic */ jw6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b2;
                byte b7 = 3;
                int i2 = 0;
                jw6 jw6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = jw6Var.a;
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null && jw6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((bne) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof k08) {
                                        k08 k08Var = (k08) eVar;
                                        k08Var.presentFragment(new i18(new al3(k08Var, (byte) 23)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    jw6Var.presentFragment(new i18(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K = w66.K(jw6Var, view);
                            K.b(R.drawable.msg_contact_add, oo6.M0(2131747917, null), new ew6(jw6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, oo6.M0(2131742884, null), new ew6(jw6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -an.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K2 = w66.K(jw6Var, view);
                            K2.b(R.drawable.menu_call_create, oo6.M0(2131749132, null), new ew6(jw6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, oo6.M0(2131748964, null), new ew6(jw6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -an.M(4.0f));
                            ShapeDrawable Z2 = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        jw6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: fw6
            public final /* synthetic */ jw6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b3;
                byte b7 = 3;
                int i2 = 0;
                jw6 jw6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = jw6Var.a;
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null && jw6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((bne) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof k08) {
                                        k08 k08Var = (k08) eVar;
                                        k08Var.presentFragment(new i18(new al3(k08Var, (byte) 23)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    jw6Var.presentFragment(new i18(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K = w66.K(jw6Var, view);
                            K.b(R.drawable.msg_contact_add, oo6.M0(2131747917, null), new ew6(jw6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, oo6.M0(2131742884, null), new ew6(jw6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -an.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K2 = w66.K(jw6Var, view);
                            K2.b(R.drawable.menu_call_create, oo6.M0(2131749132, null), new ew6(jw6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, oo6.M0(2131748964, null), new ew6(jw6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -an.M(4.0f));
                            ShapeDrawable Z2 = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        jw6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: fw6
            public final /* synthetic */ jw6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b4;
                byte b7 = 3;
                int i2 = 0;
                jw6 jw6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = jw6Var.a;
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null && jw6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((bne) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof k08) {
                                        k08 k08Var = (k08) eVar;
                                        k08Var.presentFragment(new i18(new al3(k08Var, (byte) 23)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    jw6Var.presentFragment(new i18(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K = w66.K(jw6Var, view);
                            K.b(R.drawable.msg_contact_add, oo6.M0(2131747917, null), new ew6(jw6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, oo6.M0(2131742884, null), new ew6(jw6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -an.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K2 = w66.K(jw6Var, view);
                            K2.b(R.drawable.menu_call_create, oo6.M0(2131749132, null), new ew6(jw6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, oo6.M0(2131748964, null), new ew6(jw6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -an.M(4.0f));
                            ShapeDrawable Z2 = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        jw6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: fw6
            public final /* synthetic */ jw6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b5;
                byte b7 = 3;
                int i2 = 0;
                jw6 jw6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = jw6Var.a;
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null && jw6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((bne) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof k08) {
                                        k08 k08Var = (k08) eVar;
                                        k08Var.presentFragment(new i18(new al3(k08Var, (byte) 23)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    jw6Var.presentFragment(new i18(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K = w66.K(jw6Var, view);
                            K.b(R.drawable.msg_contact_add, oo6.M0(2131747917, null), new ew6(jw6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, oo6.M0(2131742884, null), new ew6(jw6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -an.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (jw6Var.getParentActivity() != null && jw6Var.getParentActivity() != null) {
                            w66 K2 = w66.K(jw6Var, view);
                            K2.b(R.drawable.menu_call_create, oo6.M0(2131749132, null), new ew6(jw6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, oo6.M0(2131748964, null), new ew6(jw6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -an.M(4.0f));
                            ShapeDrawable Z2 = fqd.Z(an.M(28.0f), jw6Var.getThemedColor(fqd.X5));
                            Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        jw6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.M.T.add(this.R[0]);
        this.M.T.add(this.R[1]);
        this.M.T.add(this.R[2]);
        this.M.T.add(this.R[4]);
        this.M.T.add(this.R[5]);
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = f0[i2];
            hb5 hb5Var2 = this.R[i3];
            hb5Var2.setOnClickListener(new v0(this, i3, (byte) 11));
            this.M.addView(this.R[i3]);
            this.M.j(hb5Var2, true, false);
        }
        s0(false);
        C0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(fqd.X5);
        ab5 ab5Var = this.Z;
        ab5Var.a(themedColor);
        tne tneVar = new tne(this.b);
        va5 va5Var = this.a0;
        if (va5Var == null) {
            va5Var = ab5Var;
        }
        va5 va5Var2 = this.b0;
        if (va5Var2 == null) {
            va5Var2 = ab5Var;
        }
        go0 go0Var = new go0(va5Var, va5Var2, ab5Var);
        ye6 ye6Var = this.b;
        go0Var.h = tneVar;
        go0Var.i = ye6Var;
        go0Var.k = true;
        eo0 c = go0Var.c(this.M, d0g.g(this.resourceProvider), false);
        this.N = c;
        c.s(an.M(28.0f));
        this.N.r(an.M(7.666f));
        this.M.setBackground(this.N);
        go0 go0Var2 = new go0(ab5Var, ab5Var, ab5Var);
        ye6 ye6Var2 = this.b;
        go0Var2.h = tneVar;
        go0Var2.i = ye6Var2;
        this.O = new gw6(context);
        no0 no0Var = new no0(go0Var2.c(this.O, null, false));
        no0Var.b(an.M(60.0f), true);
        this.O.setBackground(no0Var);
        this.b.addView(this.O, hyg.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new o30(b2));
        this.L.addView(this.M, hyg.e(-1, 72, 81));
        this.L.setClipToPadding(false);
        this.b.addView(this.L, hyg.e(-1, -2, 80));
        v65 v65Var = new v65(context, (byte) 1);
        this.K = v65Var;
        this.b.addView(v65Var, hyg.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        v65 v65Var2 = this.K;
        ((ApplicationLoaderImpl) aVar).getClass();
        nde ndeVar = new nde(parentActivity, v65Var2);
        this.J = ndeVar;
        ndeVar.updateAppUpdateViews(this.currentAccount, false);
        u0(false);
        return this.b;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hb5 hb5Var;
        LaunchActivity launchActivity;
        if (i == q28.P4 || i == 2) {
            View view = this.fragmentView;
            u0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == q28.a5) {
            nde ndeVar = this.J;
            if (ndeVar != null) {
                ndeVar.updateFileProgress(null);
                this.J.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == q28.a2) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = pwa.f1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == q28.b2) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = pwa.f1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == q28.Z1) {
            nde ndeVar2 = this.J;
            if (ndeVar2 != null) {
                ndeVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == q28.Z4) {
            nde ndeVar3 = this.J;
            if (ndeVar3 == null || (launchActivity = LaunchActivity.N1) == null) {
                return;
            }
            ndeVar3.updateAppUpdateViews(this.currentAccount, launchActivity.h0.size() == 1);
            return;
        }
        if (i == q28.C4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                bne bneVar = (bne) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && bneVar != null) {
                    bneVar.a.clearViews();
                }
            }
            return;
        }
        if (i == q28.l0) {
            hb5[] hb5VarArr = this.R;
            if (hb5VarArr == null || (hb5Var = hb5VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User b2 = wp7.w1(i4).b2(Long.valueOf(aee.h(i4).e()));
            hb5Var.c.g(b2, new je0(0, b2));
            return;
        }
        if (i == q28.Y5) {
            o0();
        } else if (i == q28.W3 || i == q28.o5 || i == q28.X5) {
            p0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e k0 = k0();
        if (k0 != null) {
            return k0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final yz3 getEdgeToEdgeSupportMode() {
        return yz3.c;
    }

    @Override // dne, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    @Override // dne
    public final e i0(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new k08();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new jta(rw2.m("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new fc1(bundle2);
        }
        if (i == z) {
            yp3 yp3Var = new yp3(rw2.m("hasMainTabs", true));
            this.Q = yp3Var;
            yp3Var.N3 = new gk3((Object) this, (byte) 21);
            return yp3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", aee.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    public final void l0() {
        eb5 eb5Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (eb5Var = this.a0) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        n0();
        ua5 f = da5.f();
        if (!f.a) {
            eb5Var = null;
        } else if (!f.b || i < 33) {
            eb5Var = this.b0;
        }
        if (eb5Var != null) {
            eb5Var.o(measuredWidth, measuredHeight);
            eb5Var.c.a();
        }
    }

    public final void m0() {
        int themedColor = getThemedColor(fqd.U6);
        int themedColor2 = getThemedColor(fqd.X5);
        cne cneVar = this.c;
        this.Z.a(fr2.f(cneVar != null ? cneVar.o(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        gw6 gw6Var = this.O;
        if (gw6Var != null) {
            gw6Var.invalidate();
        }
        eo0 eo0Var = this.N;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        l0();
        gw6 gw6Var2 = this.O;
        if (gw6Var2 != null) {
            gw6Var2.invalidate();
        }
        lw6 lw6Var = this.M;
        if (lw6Var != null) {
            lw6Var.invalidate();
        }
        hb5[] hb5VarArr = this.R;
        if (hb5VarArr != null) {
            for (hb5 hb5Var : hb5VarArr) {
                hb5Var.g();
            }
        }
    }

    public final void n0() {
        if (Build.VERSION.SDK_INT < 31 || this.a0 == null || this.b == null) {
            return;
        }
        v65 v65Var = this.K;
        int height = ((this.b.getHeight() - this.S) - ((v65Var == null || !v65Var.a()) ? 0 : an.M(44.0f))) - an.M(8.0f);
        int M = height - an.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((bne) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (M >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float M2 = M - an.M(1.0f);
                    float width = view.getWidth();
                    float M3 = an.M(1.0f) + height;
                    RectF rectF = this.d0;
                    rectF.set(0.0f, M2, width, M3);
                    eVar.setParentGlass(rectF, this.e0);
                }
            }
        }
    }

    public final void o0() {
        hb5 hb5Var;
        if (this.M == null || (hb5Var = this.R[2]) == null) {
            return;
        }
        if (this.w) {
            hb5Var.e(null, true, false);
            return;
        }
        boolean w = a03.w();
        if (w) {
            wp7.h1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (aee.h(this.currentAccount).Y && !w && wp7.h1().getBoolean("askAboutContacts2", true)) {
            this.R[2].e("!", true, true);
        } else {
            this.R[2].e(null, true, true);
        }
    }

    @Override // dne, org.telegram.ui.ActionBar.e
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
        e k0 = k0();
        if (k0 != null) {
            k0.onBeginSlide();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e4f e4fVar = new e4f(q28.f(this.currentAccount), this);
        e4fVar.b(q28.a2);
        e4fVar.b(q28.Z1);
        e4fVar.b(q28.b2);
        e4fVar.b(q28.P4);
        e4fVar.b(2);
        e4fVar.b(q28.l0);
        e4fVar.b(q28.Y5);
        e4fVar.b(q28.W3);
        e4fVar.b(q28.o5);
        e4fVar.b(q28.X5);
        e4fVar.c(q28.Z4);
        e4fVar.c(q28.a5);
        e4fVar.c(q28.C4);
        this.V = e4fVar;
        p0();
        return super.onFragmentCreate();
    }

    @Override // dne, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.W = true;
        setBulletinDelegate(null);
        p51.h(this.b);
        e4f e4fVar = this.V;
        if (e4fVar != null) {
            e4fVar.a();
            this.V = null;
        }
        super.onFragmentDestroy();
    }

    @Override // dne, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ls5 ls5Var = this.X;
        if (ls5Var != null) {
            ls5Var.f(true);
        }
    }

    @Override // dne, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m0();
        o0();
        u0(true);
        p0();
        q0(false);
        if (this.Y || aee.c() < 2) {
            return;
        }
        if (this.X == null && ns5.r.c()) {
            an.i3(new ew6(this, (byte) 9), 1500L);
        }
        this.Y = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        e k0 = k0();
        if (k0 != null) {
            k0.onSlideProgress(z, f);
        }
    }

    @Override // dne, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0() {
        int currentPosition;
        cne cneVar;
        boolean K3 = getMessagesController().K3();
        boolean w = getMessagesController().w();
        Object[] objArr = K3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.W) {
            if (objArr == true && this.fragmentView != null && (cneVar = this.c) != null && (cneVar.L || cneVar.r())) {
                this.y = true;
                return;
            }
            this.w = K3;
            this.x = w;
            boolean[] zArr = this.H;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                bne bneVar = (bne) sparseArray.get(0);
                bne bneVar2 = (bne) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (bneVar != null) {
                    sparseArray.put(1, bneVar);
                }
                if (bneVar2 != null) {
                    sparseArray.put(0, bneVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                cne cneVar2 = this.c;
                if (cneVar2 != null && this.fragmentView != null && ((currentPosition = cneVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
            if (view != null && this.M != null) {
                s0(view.isAttachedToWindow());
                o0();
                if (objArr != false) {
                    C0(this.c.getCurrentPosition(), false);
                }
            }
            q0(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e k0 = k0();
        if (k0 != null) {
            k0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0(boolean z) {
        cne cneVar;
        View view = this.fragmentView;
        boolean[] zArr = this.H;
        if (view == null || (cneVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    j0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (cneVar.L || cneVar.r() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    j0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    an.h3(new ew6(this, (byte) 8));
                } else {
                    this.c.E(this.w ? 1 : 0);
                    C0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void r0() {
        cne cneVar = this.c;
        if (cneVar == null || this.O == null) {
            return;
        }
        float a = 1.0f - lzg.a(Math.abs(3.0f - cneVar.getPositionAnimated()), 0.0f, 1.0f);
        float V1 = (1.0f - ((1.0f - an.V1(0.0f, 1.0f, an.T0(this.S))) * a)) * this.I.e;
        this.O.setAlpha(V1);
        this.O.setTranslationY(a * an.M(48.0f));
        this.O.setVisibility(V1 > 0.0f ? 0 : 8);
    }

    public final void s0(boolean z) {
        lw6 lw6Var = this.M;
        if (lw6Var != null) {
            lw6Var.j(this.R[1], this.w, z);
            this.M.j(this.R[2], !this.w, z);
            this.M.j(this.R[3], !this.x, z);
            this.M.j(this.R[4], this.x, z);
        }
    }

    public final void t0() {
        int M = an.M(40.0f) + (-(this.K.a() ? an.M(44.0f) : 0));
        float f = this.I.e;
        this.L.setTranslationY(an.Y1(f, M, r0));
        this.M.setClickable(f > 1.0f);
        this.M.setEnabled(f > 1.0f);
        this.M.setAlpha(f);
        this.M.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void u0(boolean z) {
        if (this.M == null) {
            return;
        }
        int i = ms7.b0(this.currentAccount).O;
        if (i <= 0) {
            this.R[0].e(null, false, z);
        } else {
            this.R[0].e(oo6.E(i, ','), false, z);
        }
    }

    public final int v0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void w0(int i, w66 w66Var) {
        if (this.currentAccount != i) {
            w66Var.v();
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        }
    }

    public final void x0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!aee.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!aee.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new vu6(num.intValue()));
        } else {
            if (aee.n()) {
                return;
            }
            showDialog(new ih6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void y0() {
        aee userConfig = getUserConfig();
        if (userConfig.a0) {
            userConfig.a0 = false;
            userConfig.u(false);
        }
        q28.f(this.currentAccount).k(q28.X5, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (aee.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        byte b = 2;
        Collections.sort(arrayList, new am6(b));
        w66 K = w66.K(this, view);
        if (aee.c() < 4) {
            K.b(R.drawable.msg_addbot, oo6.M0(2131754477, null), new ew6(this, b), false);
        }
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                int intValue = ((Integer) obj).intValue();
                boolean z = this.currentAccount == intValue ? 1 : i;
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(i);
                int i4 = fqd.c6;
                Drawable W = fqd.W(getThemedColor(i4), i, i);
                drd M = hrd.M(i4);
                bqd resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                hrd.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = aee.h(intValue).f();
                je0 je0Var = new je0((bqd) null);
                je0Var.q(f);
                kp3 kp3Var = new kp3(this, getParentActivity(), z);
                linearLayout.addView(kp3Var, hyg.t(34, 34, 16, 12, 0, 0, 0));
                vg0 vg0Var = new vg0(getParentActivity());
                if (z != 0) {
                    vg0Var.setScaleX(0.833f);
                    vg0Var.setScaleY(0.833f);
                }
                vg0Var.setRoundRadius(an.M(16.0f));
                vg0Var.getImageReceiver().d = intValue;
                vg0Var.g(f, je0Var);
                kp3Var.addView(vg0Var, hyg.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                hrd.X(textView, fqd.d5, getResourceProvider());
                textView.setText(nee.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, hyg.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new vf((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, hyg.o(q28.G3, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -an.M(4.0f));
        ShapeDrawable Z = fqd.Z(an.M(28.0f), getThemedColor(fqd.X5));
        Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), fqd.q1(0.15f, -16777216));
        K.Z(Z);
        K.c0();
        ns5.r.a();
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
