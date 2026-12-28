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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dq6 extends gff implements uv7, kc4 {
    public static final int[] f0 = {1, 0, 2, 3, 4, 5};
    public p5f J;
    public v25 K;
    public FrameLayout L;
    public fq6 M;
    public in0 N;
    public aq6 O;
    public Integer P;
    public zm3 Q;
    public g75[] R;
    public int S;
    public int T;
    public int U;
    public fha V;
    public boolean W;
    public ym5 X;
    public boolean Y;
    public final z65 Z;
    public final d75 a0;
    public final d75 b0;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] H = new boolean[4];
    public final fo0 I = new fo0(0, this, h63.h, 380, true);
    public final RectF c0 = new RectF();
    public final RectF d0 = new RectF();
    public final yp6 e0 = new yp6(this, 0);

    /* JADX WARN: Multi-variable type inference failed */
    public dq6() {
        Object[] objArr = 0;
        if (Build.VERSION.SDK_INT >= 31) {
            d75 d75Var = new d75(null);
            byte b = 10;
            e51 e51Var = new e51((Object) this, (boolean) (objArr == true ? 1 : 0), b);
            if (d75Var.c == null) {
                d75Var.c = new li9(d75Var.b, e51Var);
            }
            this.a0 = d75Var;
            d75 d75Var2 = new d75(null);
            e51 e51Var2 = new e51((Object) this, true, b);
            if (d75Var2.c == null) {
                d75Var2.c = new li9(d75Var2.b, e51Var2);
            }
            this.b0 = d75Var2;
        } else {
            this.a0 = null;
            this.b0 = null;
        }
        this.Z = new z65();
        this.w = getMessagesController().K3();
        this.x = getMessagesController().w();
        tz tzVar = new tz(this, (byte) 13);
        setBulletinDelegate(tzVar);
        n41.a(this.b, tzVar);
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
        throw new UnsupportedOperationException("Method not decompiled: dq6.A0(android.view.View):boolean");
    }

    public final zm3 B0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        zm3 zm3Var = new zm3(bundle);
        this.Q = zm3Var;
        zm3Var.N3 = new yd3((Object) this, (byte) 25);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new eff(zm3Var));
        return this.Q;
    }

    public final void C0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            g75[] g75VarArr = this.R;
            if (i2 >= g75VarArr.length) {
                return;
            }
            g75VarArr[i2].f(v0(i2) == i, z);
            i2++;
        }
    }

    public final void D0(boolean z, float f) {
        for (int i = 0; i < this.R.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(v0(i) - f));
            g75 g75Var = this.R[i];
            g75Var.N = max;
            g75Var.M = z;
            g75Var.invalidate();
        }
        this.M.invalidate();
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            t0();
            r0();
        }
    }

    @Override // gff, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.b5));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e k0 = k0();
        return k0 != null && k0.canBeginSlide();
    }

    @Override // gff, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        fq6 fq6Var = new fq6(context, this.resourceProvider);
        this.M = fq6Var;
        final byte b = 0;
        fq6Var.setClipChildren(false);
        this.M.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        this.M.setMaxWidth(nm.M(344.0f));
        g75[] g75VarArr = new g75[6];
        this.R = g75VarArr;
        g75VarArr[0] = g75.c(context, this.resourceProvider, f75.r, 2131748346);
        final byte b2 = 1;
        this.R[1] = g75.c(context, this.resourceProvider, f75.h, 2131747831);
        final byte b3 = 2;
        this.R[2] = g75.c(context, this.resourceProvider, f75.f, 2131748345);
        final byte b4 = 3;
        this.R[3] = g75.c(context, this.resourceProvider, f75.s, 2131745051);
        final byte b5 = 4;
        this.R[4] = g75.c(context, this.resourceProvider, f75.n, 2131748347);
        g75[] g75VarArr2 = this.R;
        wie wieVar = this.resourceProvider;
        int i = this.currentAccount;
        g75 g75Var = new g75(context);
        g75Var.a.setText(ki6.M0(2131748344, null));
        g75Var.b.setVisibility(8);
        qzc b22 = gj7.w1(i).b2(Long.valueOf(b6f.h(i).e()));
        sd0 sd0Var = new sd0(0, b22);
        cg0 cg0Var = new cg0(context);
        cg0Var.g(b22, sd0Var);
        cg0Var.setRoundRadius(nm.M(11.0f));
        g75Var.c = cg0Var;
        g75Var.addView(cg0Var, nqh.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        g75Var.x = aje.u0(aje.Ll, wieVar);
        g75Var.s = aje.u0(aje.Jl, wieVar);
        g75Var.w = aje.u0(aje.Kl, wieVar);
        g75Var.a();
        g75VarArr2[5] = g75Var;
        this.R[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zp6
            public final /* synthetic */ dq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b;
                byte b7 = 3;
                int i2 = 0;
                dq6 dq6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dq6Var.a;
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null && dq6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((eff) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof st7) {
                                        st7 st7Var = (st7) eVar;
                                        st7Var.presentFragment(new qu7(new p77(st7Var, (byte) 2)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    dq6Var.presentFragment(new qu7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K = g16.K(dq6Var, view);
                            K.b(R.drawable.msg_contact_add, ki6.M0(2131747917, null), new yp6(dq6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ki6.M0(2131742884, null), new yp6(dq6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -nm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K2 = g16.K(dq6Var, view);
                            K2.b(R.drawable.menu_call_create, ki6.M0(2131749132, null), new yp6(dq6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ki6.M0(2131748964, null), new yp6(dq6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -nm.M(4.0f));
                            ShapeDrawable Z2 = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dq6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[1].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zp6
            public final /* synthetic */ dq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b2;
                byte b7 = 3;
                int i2 = 0;
                dq6 dq6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dq6Var.a;
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null && dq6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((eff) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof st7) {
                                        st7 st7Var = (st7) eVar;
                                        st7Var.presentFragment(new qu7(new p77(st7Var, (byte) 2)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    dq6Var.presentFragment(new qu7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K = g16.K(dq6Var, view);
                            K.b(R.drawable.msg_contact_add, ki6.M0(2131747917, null), new yp6(dq6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ki6.M0(2131742884, null), new yp6(dq6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -nm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K2 = g16.K(dq6Var, view);
                            K2.b(R.drawable.menu_call_create, ki6.M0(2131749132, null), new yp6(dq6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ki6.M0(2131748964, null), new yp6(dq6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -nm.M(4.0f));
                            ShapeDrawable Z2 = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dq6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zp6
            public final /* synthetic */ dq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b3;
                byte b7 = 3;
                int i2 = 0;
                dq6 dq6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dq6Var.a;
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null && dq6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((eff) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof st7) {
                                        st7 st7Var = (st7) eVar;
                                        st7Var.presentFragment(new qu7(new p77(st7Var, (byte) 2)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    dq6Var.presentFragment(new qu7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K = g16.K(dq6Var, view);
                            K.b(R.drawable.msg_contact_add, ki6.M0(2131747917, null), new yp6(dq6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ki6.M0(2131742884, null), new yp6(dq6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -nm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K2 = g16.K(dq6Var, view);
                            K2.b(R.drawable.menu_call_create, ki6.M0(2131749132, null), new yp6(dq6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ki6.M0(2131748964, null), new yp6(dq6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -nm.M(4.0f));
                            ShapeDrawable Z2 = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dq6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zp6
            public final /* synthetic */ dq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b4;
                byte b7 = 3;
                int i2 = 0;
                dq6 dq6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dq6Var.a;
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null && dq6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((eff) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof st7) {
                                        st7 st7Var = (st7) eVar;
                                        st7Var.presentFragment(new qu7(new p77(st7Var, (byte) 2)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    dq6Var.presentFragment(new qu7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K = g16.K(dq6Var, view);
                            K.b(R.drawable.msg_contact_add, ki6.M0(2131747917, null), new yp6(dq6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ki6.M0(2131742884, null), new yp6(dq6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -nm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K2 = g16.K(dq6Var, view);
                            K2.b(R.drawable.menu_call_create, ki6.M0(2131749132, null), new yp6(dq6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ki6.M0(2131748964, null), new yp6(dq6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -nm.M(4.0f));
                            ShapeDrawable Z2 = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dq6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zp6
            public final /* synthetic */ dq6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b5;
                byte b7 = 3;
                int i2 = 0;
                dq6 dq6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dq6Var.a;
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null && dq6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((eff) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof st7) {
                                        st7 st7Var = (st7) eVar;
                                        st7Var.presentFragment(new qu7(new p77(st7Var, (byte) 2)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    dq6Var.presentFragment(new qu7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K = g16.K(dq6Var, view);
                            K.b(R.drawable.msg_contact_add, ki6.M0(2131747917, null), new yp6(dq6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ki6.M0(2131742884, null), new yp6(dq6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -nm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dq6Var.getParentActivity() != null && dq6Var.getParentActivity() != null) {
                            g16 K2 = g16.K(dq6Var, view);
                            K2.b(R.drawable.menu_call_create, ki6.M0(2131749132, null), new yp6(dq6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ki6.M0(2131748964, null), new yp6(dq6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -nm.M(4.0f));
                            ShapeDrawable Z2 = aje.Z(nm.M(28.0f), dq6Var.getThemedColor(aje.X5));
                            Z2.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dq6Var.z0(view);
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
            g75 g75Var2 = this.R[i3];
            g75Var2.setOnClickListener(new v0(this, i3, (byte) 11));
            this.M.addView(this.R[i3]);
            this.M.j(g75Var2, true, false);
        }
        s0(false);
        C0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(aje.X5);
        z65 z65Var = this.Z;
        z65Var.a(themedColor);
        wff wffVar = new wff(this.b);
        u65 u65Var = this.a0;
        if (u65Var == null) {
            u65Var = z65Var;
        }
        u65 u65Var2 = this.b0;
        if (u65Var2 == null) {
            u65Var2 = z65Var;
        }
        kn0 kn0Var = new kn0(u65Var, u65Var2, z65Var);
        sx5 sx5Var = this.b;
        kn0Var.h = wffVar;
        kn0Var.i = sx5Var;
        kn0Var.k = true;
        in0 c = kn0Var.c(this.M, ksg.g(this.resourceProvider), false);
        this.N = c;
        c.s(nm.M(28.0f));
        this.N.r(nm.M(7.666f));
        this.M.setBackground(this.N);
        kn0 kn0Var2 = new kn0(z65Var, z65Var, z65Var);
        sx5 sx5Var2 = this.b;
        kn0Var2.h = wffVar;
        kn0Var2.i = sx5Var2;
        this.O = new aq6(context);
        rn0 rn0Var = new rn0(kn0Var2.c(this.O, null, false));
        rn0Var.b(nm.M(60.0f), true);
        this.O.setBackground(rn0Var);
        this.b.addView(this.O, nqh.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new z20(b2));
        this.L.addView(this.M, nqh.e(-1, 72, 81));
        this.L.setClipToPadding(false);
        this.b.addView(this.L, nqh.e(-1, -2, 80));
        v25 v25Var = new v25(context, (byte) 1);
        this.K = v25Var;
        this.b.addView(v25Var, nqh.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        v25 v25Var2 = this.K;
        ((ApplicationLoaderImpl) aVar).getClass();
        p5f p5fVar = new p5f(parentActivity, v25Var2);
        this.J = p5fVar;
        p5fVar.updateAppUpdateViews(this.currentAccount, false);
        u0(false);
        return this.b;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        g75 g75Var;
        LaunchActivity launchActivity;
        if (i == yv7.P4 || i == 2) {
            View view = this.fragmentView;
            u0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == yv7.a5) {
            p5f p5fVar = this.J;
            if (p5fVar != null) {
                p5fVar.updateFileProgress(null);
                this.J.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == yv7.a2) {
            o8d o8dVar = fna.f1;
            if (o8dVar == null || o8dVar.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == yv7.b2) {
            o8d o8dVar2 = fna.f1;
            if (o8dVar2 == null || o8dVar2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == yv7.Z1) {
            p5f p5fVar2 = this.J;
            if (p5fVar2 != null) {
                p5fVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == yv7.Z4) {
            p5f p5fVar3 = this.J;
            if (p5fVar3 == null || (launchActivity = LaunchActivity.N1) == null) {
                return;
            }
            p5fVar3.updateAppUpdateViews(this.currentAccount, launchActivity.h0.size() == 1);
            return;
        }
        if (i == yv7.C4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                eff effVar = (eff) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && effVar != null) {
                    effVar.a.clearViews();
                }
            }
            return;
        }
        if (i == yv7.l0) {
            g75[] g75VarArr = this.R;
            if (g75VarArr == null || (g75Var = g75VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            qzc b2 = gj7.w1(i4).b2(Long.valueOf(b6f.h(i4).e()));
            g75Var.c.g(b2, new sd0(0, b2));
            return;
        }
        if (i == yv7.Y5) {
            o0();
        } else if (i == yv7.W3 || i == yv7.o5 || i == yv7.X5) {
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
    public final yw3 getEdgeToEdgeSupportMode() {
        return yw3.c;
    }

    @Override // gff, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    @Override // gff
    public final e i0(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new st7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new zja(du2.m("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new za1(bundle2);
        }
        if (i == z) {
            zm3 zm3Var = new zm3(du2.m("hasMainTabs", true));
            this.Q = zm3Var;
            zm3Var.N3 = new yd3((Object) this, (byte) 25);
            return zm3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", b6f.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    public final void l0() {
        d75 d75Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (d75Var = this.a0) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        n0();
        t65 f = c65.f();
        if (!f.a) {
            d75Var = null;
        } else if (!f.b || i < 33) {
            d75Var = this.b0;
        }
        if (d75Var != null) {
            d75Var.o(measuredWidth, measuredHeight);
            d75Var.c.a();
        }
    }

    public final void m0() {
        int themedColor = getThemedColor(aje.U6);
        int themedColor2 = getThemedColor(aje.X5);
        fff fffVar = this.c;
        this.Z.a(ro2.f(fffVar != null ? fffVar.p(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        aq6 aq6Var = this.O;
        if (aq6Var != null) {
            aq6Var.invalidate();
        }
        in0 in0Var = this.N;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        l0();
        aq6 aq6Var2 = this.O;
        if (aq6Var2 != null) {
            aq6Var2.invalidate();
        }
        fq6 fq6Var = this.M;
        if (fq6Var != null) {
            fq6Var.invalidate();
        }
        g75[] g75VarArr = this.R;
        if (g75VarArr != null) {
            for (g75 g75Var : g75VarArr) {
                g75Var.g();
            }
        }
    }

    public final void n0() {
        if (Build.VERSION.SDK_INT < 31 || this.a0 == null || this.b == null) {
            return;
        }
        v25 v25Var = this.K;
        int height = ((this.b.getHeight() - this.S) - ((v25Var == null || !v25Var.a()) ? 0 : nm.M(44.0f))) - nm.M(8.0f);
        int M = height - nm.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((eff) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (M >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float M2 = M - nm.M(1.0f);
                    float width = view.getWidth();
                    float M3 = nm.M(1.0f) + height;
                    RectF rectF = this.d0;
                    rectF.set(0.0f, M2, width, M3);
                    eVar.setParentGlass(rectF, this.e0);
                }
            }
        }
    }

    public final void o0() {
        g75 g75Var;
        if (this.M == null || (g75Var = this.R[2]) == null) {
            return;
        }
        if (this.w) {
            g75Var.e(null, true, false);
            return;
        }
        boolean w = hx2.w();
        if (w) {
            gj7.h1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (b6f.h(this.currentAccount).Y && !w && gj7.h1().getBoolean("askAboutContacts2", true)) {
            this.R[2].e("!", true, true);
        } else {
            this.R[2].e(null, true, true);
        }
    }

    @Override // gff, org.telegram.ui.ActionBar.e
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
        fha fhaVar = new fha(yv7.f(this.currentAccount), this);
        fhaVar.b(yv7.a2);
        fhaVar.b(yv7.Z1);
        fhaVar.b(yv7.b2);
        fhaVar.b(yv7.P4);
        fhaVar.b(2);
        fhaVar.b(yv7.l0);
        fhaVar.b(yv7.Y5);
        fhaVar.b(yv7.W3);
        fhaVar.b(yv7.o5);
        fhaVar.b(yv7.X5);
        fhaVar.d(yv7.Z4);
        fhaVar.d(yv7.a5);
        fhaVar.d(yv7.C4);
        this.V = fhaVar;
        p0();
        return super.onFragmentCreate();
    }

    @Override // gff, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.W = true;
        setBulletinDelegate(null);
        n41.h(this.b);
        fha fhaVar = this.V;
        if (fhaVar != null) {
            fhaVar.a();
            this.V = null;
        }
        super.onFragmentDestroy();
    }

    @Override // gff, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ym5 ym5Var = this.X;
        if (ym5Var != null) {
            ym5Var.f(true);
        }
    }

    @Override // gff, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m0();
        o0();
        u0(true);
        p0();
        q0(false);
        if (this.Y || b6f.c() < 2) {
            return;
        }
        if (this.X == null && an5.r.c()) {
            nm.i3(new yp6(this, (byte) 9), 1500L);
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

    @Override // gff, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0() {
        int currentPosition;
        fff fffVar;
        boolean K3 = getMessagesController().K3();
        boolean w = getMessagesController().w();
        Object[] objArr = K3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.W) {
            if (objArr == true && this.fragmentView != null && (fffVar = this.c) != null && (fffVar.L || fffVar.s())) {
                this.y = true;
                return;
            }
            this.w = K3;
            this.x = w;
            boolean[] zArr = this.H;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                eff effVar = (eff) sparseArray.get(0);
                eff effVar2 = (eff) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (effVar != null) {
                    sparseArray.put(1, effVar);
                }
                if (effVar2 != null) {
                    sparseArray.put(0, effVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                fff fffVar2 = this.c;
                if (fffVar2 != null && this.fragmentView != null && ((currentPosition = fffVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
        fff fffVar;
        View view = this.fragmentView;
        boolean[] zArr = this.H;
        if (view == null || (fffVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    j0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (fffVar.L || fffVar.s() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    j0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    nm.h3(new yp6(this, (byte) 8));
                } else {
                    this.c.E(this.w ? 1 : 0);
                    C0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void r0() {
        fff fffVar = this.c;
        if (fffVar == null || this.O == null) {
            return;
        }
        float a = 1.0f - trh.a(Math.abs(3.0f - fffVar.getPositionAnimated()), 0.0f, 1.0f);
        float V1 = (1.0f - ((1.0f - nm.V1(0.0f, 1.0f, nm.T0(this.S))) * a)) * this.I.e;
        this.O.setAlpha(V1);
        this.O.setTranslationY(a * nm.M(48.0f));
        this.O.setVisibility(V1 > 0.0f ? 0 : 8);
    }

    public final void s0(boolean z) {
        fq6 fq6Var = this.M;
        if (fq6Var != null) {
            fq6Var.j(this.R[1], this.w, z);
            this.M.j(this.R[2], !this.w, z);
            this.M.j(this.R[3], !this.x, z);
            this.M.j(this.R[4], this.x, z);
        }
    }

    public final void t0() {
        int M = nm.M(40.0f) + (-(this.K.a() ? nm.M(44.0f) : 0));
        float f = this.I.e;
        this.L.setTranslationY(nm.Y1(f, M, r0));
        this.M.setClickable(f > 1.0f);
        this.M.setEnabled(f > 1.0f);
        this.M.setAlpha(f);
        this.M.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void u0(boolean z) {
        if (this.M == null) {
            return;
        }
        int i = xl7.b0(this.currentAccount).O;
        if (i <= 0) {
            this.R[0].e(null, false, z);
        } else {
            this.R[0].e(ki6.E(i, ','), false, z);
        }
    }

    public final int v0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void w0(int i, g16 g16Var) {
        if (this.currentAccount != i) {
            g16Var.v();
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
            if (!b6f.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!b6f.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new po6(num.intValue()));
        } else {
            if (b6f.n()) {
                return;
            }
            showDialog(new gb6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void y0() {
        b6f userConfig = getUserConfig();
        if (userConfig.a0) {
            userConfig.a0 = false;
            userConfig.u(false);
        }
        yv7.f(this.currentAccount).k(yv7.X5, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (b6f.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new uf6((byte) 3));
        g16 K = g16.K(this, view);
        byte b = 2;
        if (b6f.c() < 4) {
            K.b(R.drawable.msg_addbot, ki6.M0(2131754477, null), new yp6(this, b), false);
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
                int i4 = aje.c6;
                Drawable W = aje.W(getThemedColor(i4), i, i);
                yje M = cke.M(i4);
                wie resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                cke.j(linearLayout, W, null, M, resourceProvider);
                qzc f = b6f.h(intValue).f();
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.p(f);
                lm3 lm3Var = new lm3(this, getParentActivity(), z);
                linearLayout.addView(lm3Var, nqh.t(34, 34, 16, 12, 0, 0, 0));
                cg0 cg0Var = new cg0(getParentActivity());
                if (z != 0) {
                    cg0Var.setScaleX(0.833f);
                    cg0Var.setScaleY(0.833f);
                }
                cg0Var.setRoundRadius(nm.M(16.0f));
                cg0Var.getImageReceiver().d = intValue;
                cg0Var.g(f, sd0Var);
                lm3Var.addView(cg0Var, nqh.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                cke.X(textView, aje.d5, getResourceProvider());
                textView.setText(n6f.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, nqh.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new yf((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, nqh.o(yv7.G3, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -nm.M(4.0f));
        ShapeDrawable Z = aje.Z(nm.M(28.0f), getThemedColor(aje.X5));
        Z.getPaint().setShadowLayer(nm.M(6.0f), 0.0f, nm.M(1.0f), aje.q1(0.15f, -16777216));
        K.Z(Z);
        K.c0();
        an5.r.a();
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
