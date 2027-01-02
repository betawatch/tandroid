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
import java.util.WeakHashMap;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dl6 extends e implements fq7, s84 {
    public static final int[] f0 = {1, 0, 2, 3, 4, 5};
    public final boolean[] H;
    public final wn0 I;
    public khf J;
    public ly4 K;
    public FrameLayout L;
    public el6 M;
    public zm0 N;
    public al6 O;
    public Integer P;
    public dk3 Q;
    public r25[] R;
    public int S;
    public int T;
    public int U;
    public f8a V;
    public boolean W;
    public yh5 X;
    public boolean Y;
    public final k25 Z;
    public final SparseArray a;
    public final o25 a0;
    public ks5 b;
    public final o25 b0;
    public frf c;
    public final RectF c0;
    public int d;
    public final RectF d0;
    public float e;
    public final yk6 e0;
    public boolean f;
    public boolean h;
    public String n;
    public int r;
    public Runnable s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public dl6() {
        super(null);
        this.a = new SparseArray();
        this.d = -1;
        this.e = 0.0f;
        this.H = new boolean[4];
        this.I = new wn0(0, this, q33.h, 380L, true);
        this.c0 = new RectF();
        this.d0 = new RectF();
        Object[] objArr = 0;
        this.e0 = new yk6(this, (byte) 0);
        if (Build.VERSION.SDK_INT >= 31) {
            o25 o25Var = new o25(null);
            byte b = 10;
            n41 n41Var = new n41((Object) this, (boolean) (objArr == true ? 1 : 0), b);
            if (o25Var.c == null) {
                o25Var.c = new ab9(o25Var.b, n41Var);
            }
            this.a0 = o25Var;
            o25 o25Var2 = new o25(null);
            n41 n41Var2 = new n41((Object) this, true, b);
            if (o25Var2.c == null) {
                o25Var2.c = new ab9(o25Var2.b, n41Var2);
            }
            this.b0 = o25Var2;
        } else {
            this.a0 = null;
            this.b0 = null;
        }
        this.Z = new k25();
        this.w = getMessagesController().I3();
        this.x = getMessagesController().w();
        oz ozVar = new oz(this, (byte) 13);
        setBulletinDelegate(ozVar);
        w31.a(this.b, ozVar);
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
        throw new UnsupportedOperationException("Method not decompiled: dl6.A0(android.view.View):boolean");
    }

    public final dk3 B0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        dk3 dk3Var = new dk3(bundle);
        this.Q = dk3Var;
        dk3Var.N3 = new o53((Object) this, (byte) 27);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new erf(dk3Var));
        return this.Q;
    }

    public final void C0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            r25[] r25VarArr = this.R;
            if (i2 >= r25VarArr.length) {
                return;
            }
            r25VarArr[i2].f(v0(i2) == i, z);
            i2++;
        }
    }

    public final void D0(boolean z, float f) {
        for (int i = 0; i < this.R.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(v0(i) - f));
            r25 r25Var = this.R[i];
            r25Var.N = max;
            r25Var.M = z;
            r25Var.invalidate();
        }
        this.M.invalidate();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            p0();
            m0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            erf erfVar = (erf) sparseArray.valueAt(i);
            if (erfVar != null) {
                e eVar = erfVar.a;
                if (eVar.fragmentView != null) {
                    eVar.addThemeColorKeys(hashSet);
                }
            }
        }
        hashSet.add(Integer.valueOf(eve.b5));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e u0 = u0();
        return u0 != null && u0.canBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        frf frfVar = this.c;
        if (frfVar != null) {
            this.d = frfVar.getCurrentPosition();
        }
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            erf erfVar = (erf) sparseArray.valueAt(i);
            if (erfVar != null) {
                e eVar = erfVar.a;
                if (erfVar.d) {
                    eVar.onPause();
                    erfVar.d = false;
                }
                eVar.clearViews();
            }
        }
        super.clearViews();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a createActionBar(Context context) {
        return null;
    }

    /* JADX WARN: Type inference failed for: r5v7, types: [boolean, int] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        this.hasOwnBackground = true;
        this.b = new ks5((byte) 5, context, this);
        frf frfVar = new frf(this, context);
        this.c = frfVar;
        int i = this.d;
        int i2 = i;
        if (i == -1) {
            ?? r5 = this.w;
            this.d = r5;
            i2 = r5;
        }
        frfVar.setPosition(i2);
        byte b2 = 11;
        this.c.setAdapter(new qo0(b2, context, this));
        this.b.addView(this.c, f2i.c(-1.0f, -1));
        ks5 ks5Var = this.b;
        this.fragmentView = ks5Var;
        final byte b3 = 2;
        epf epfVar = new epf(this, b3);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(ks5Var, epfVar);
        el6 el6Var = new el6(context, this.resourceProvider);
        this.M = el6Var;
        final byte b4 = 0;
        el6Var.setClipChildren(false);
        this.M.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        this.M.setMaxWidth(pm.M(344.0f));
        r25[] r25VarArr = new r25[6];
        this.R = r25VarArr;
        r25VarArr[0] = r25.c(context, this.resourceProvider, q25.r, 2131748313);
        this.R[1] = r25.c(context, this.resourceProvider, q25.h, 2131747798);
        this.R[2] = r25.c(context, this.resourceProvider, q25.f, 2131748312);
        final byte b5 = 3;
        this.R[3] = r25.c(context, this.resourceProvider, q25.s, 2131745018);
        final byte b6 = 4;
        this.R[4] = r25.c(context, this.resourceProvider, q25.n, 2131748314);
        r25[] r25VarArr2 = this.R;
        ave aveVar = this.resourceProvider;
        int i3 = this.currentAccount;
        r25 r25Var = new r25(context);
        r25Var.a.setText(md6.M0(2131748311, null));
        r25Var.b.setVisibility(8);
        w8d b22 = rd7.w1(i3).b2(Long.valueOf(yhf.h(i3).e()));
        md0 md0Var = new md0(0, b22);
        vf0 vf0Var = new vf0(context);
        vf0Var.h(b22, md0Var);
        vf0Var.setRoundRadius(pm.M(11.0f));
        r25Var.c = vf0Var;
        r25Var.addView(vf0Var, f2i.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        r25Var.x = eve.u0(eve.Ll, aveVar);
        r25Var.s = eve.u0(eve.Jl, aveVar);
        r25Var.w = eve.u0(eve.Kl, aveVar);
        r25Var.a();
        r25VarArr2[5] = r25Var;
        this.R[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zk6
            public final /* synthetic */ dl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b7 = b4;
                byte b8 = 3;
                int i4 = 0;
                dl6 dl6Var = this.b;
                switch (b7) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dl6Var.a;
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null && dl6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i4 < size) {
                                    e eVar = ((erf) sparseArray.valueAt(i4)).a;
                                    if (eVar instanceof eo7) {
                                        eo7 eo7Var = (eo7) eVar;
                                        eo7Var.presentFragment(new cp7(new se3(eo7Var, (byte) 28)));
                                    } else {
                                        i4++;
                                    }
                                } else {
                                    dl6Var.presentFragment(new cp7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K = uv5.K(dl6Var, view);
                            K.b(R.drawable.msg_contact_add, md6.M0(2131747884, null), new yk6(dl6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, md6.M0(2131742785, null), new yk6(dl6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K2 = uv5.K(dl6Var, view);
                            K2.b(R.drawable.menu_call_create, md6.M0(2131749132, null), new yk6(dl6Var, b8), false);
                            K2.b(R.drawable.msg_archive_hide, md6.M0(2131748964, null), new yk6(dl6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pm.M(4.0f));
                            ShapeDrawable Z2 = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dl6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[1].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zk6
            public final /* synthetic */ dl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b7 = b;
                byte b8 = 3;
                int i4 = 0;
                dl6 dl6Var = this.b;
                switch (b7) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dl6Var.a;
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null && dl6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i4 < size) {
                                    e eVar = ((erf) sparseArray.valueAt(i4)).a;
                                    if (eVar instanceof eo7) {
                                        eo7 eo7Var = (eo7) eVar;
                                        eo7Var.presentFragment(new cp7(new se3(eo7Var, (byte) 28)));
                                    } else {
                                        i4++;
                                    }
                                } else {
                                    dl6Var.presentFragment(new cp7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K = uv5.K(dl6Var, view);
                            K.b(R.drawable.msg_contact_add, md6.M0(2131747884, null), new yk6(dl6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, md6.M0(2131742785, null), new yk6(dl6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K2 = uv5.K(dl6Var, view);
                            K2.b(R.drawable.menu_call_create, md6.M0(2131749132, null), new yk6(dl6Var, b8), false);
                            K2.b(R.drawable.msg_archive_hide, md6.M0(2131748964, null), new yk6(dl6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pm.M(4.0f));
                            ShapeDrawable Z2 = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dl6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zk6
            public final /* synthetic */ dl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b7 = b3;
                byte b8 = 3;
                int i4 = 0;
                dl6 dl6Var = this.b;
                switch (b7) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dl6Var.a;
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null && dl6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i4 < size) {
                                    e eVar = ((erf) sparseArray.valueAt(i4)).a;
                                    if (eVar instanceof eo7) {
                                        eo7 eo7Var = (eo7) eVar;
                                        eo7Var.presentFragment(new cp7(new se3(eo7Var, (byte) 28)));
                                    } else {
                                        i4++;
                                    }
                                } else {
                                    dl6Var.presentFragment(new cp7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K = uv5.K(dl6Var, view);
                            K.b(R.drawable.msg_contact_add, md6.M0(2131747884, null), new yk6(dl6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, md6.M0(2131742785, null), new yk6(dl6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K2 = uv5.K(dl6Var, view);
                            K2.b(R.drawable.menu_call_create, md6.M0(2131749132, null), new yk6(dl6Var, b8), false);
                            K2.b(R.drawable.msg_archive_hide, md6.M0(2131748964, null), new yk6(dl6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pm.M(4.0f));
                            ShapeDrawable Z2 = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dl6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zk6
            public final /* synthetic */ dl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b7 = b5;
                byte b8 = 3;
                int i4 = 0;
                dl6 dl6Var = this.b;
                switch (b7) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dl6Var.a;
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null && dl6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i4 < size) {
                                    e eVar = ((erf) sparseArray.valueAt(i4)).a;
                                    if (eVar instanceof eo7) {
                                        eo7 eo7Var = (eo7) eVar;
                                        eo7Var.presentFragment(new cp7(new se3(eo7Var, (byte) 28)));
                                    } else {
                                        i4++;
                                    }
                                } else {
                                    dl6Var.presentFragment(new cp7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K = uv5.K(dl6Var, view);
                            K.b(R.drawable.msg_contact_add, md6.M0(2131747884, null), new yk6(dl6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, md6.M0(2131742785, null), new yk6(dl6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K2 = uv5.K(dl6Var, view);
                            K2.b(R.drawable.menu_call_create, md6.M0(2131749132, null), new yk6(dl6Var, b8), false);
                            K2.b(R.drawable.msg_archive_hide, md6.M0(2131748964, null), new yk6(dl6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pm.M(4.0f));
                            ShapeDrawable Z2 = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dl6Var.z0(view);
                        break;
                }
                return true;
            }
        });
        this.R[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: zk6
            public final /* synthetic */ dl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b7 = b6;
                byte b8 = 3;
                int i4 = 0;
                dl6 dl6Var = this.b;
                switch (b7) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = dl6Var.a;
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null && dl6Var.w) {
                            int size = sparseArray.size();
                            while (true) {
                                if (i4 < size) {
                                    e eVar = ((erf) sparseArray.valueAt(i4)).a;
                                    if (eVar instanceof eo7) {
                                        eo7 eo7Var = (eo7) eVar;
                                        eo7Var.presentFragment(new cp7(new se3(eo7Var, (byte) 28)));
                                    } else {
                                        i4++;
                                    }
                                } else {
                                    dl6Var.presentFragment(new cp7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K = uv5.K(dl6Var, view);
                            K.b(R.drawable.msg_contact_add, md6.M0(2131747884, null), new yk6(dl6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, md6.M0(2131742785, null), new yk6(dl6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pm.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable Z = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K.Z(Z);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (dl6Var.getParentActivity() != null && dl6Var.getParentActivity() != null) {
                            uv5 K2 = uv5.K(dl6Var, view);
                            K2.b(R.drawable.menu_call_create, md6.M0(2131749132, null), new yk6(dl6Var, b8), false);
                            K2.b(R.drawable.msg_archive_hide, md6.M0(2131748964, null), new yk6(dl6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pm.M(4.0f));
                            ShapeDrawable Z2 = eve.Z(pm.M(28.0f), dl6Var.getThemedColor(eve.X5));
                            Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
                            K2.Z(Z2);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        dl6Var.z0(view);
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
        for (int i4 = 0; i4 < 6; i4++) {
            int i5 = f0[i4];
            r25 r25Var2 = this.R[i5];
            r25Var2.setOnClickListener(new v0(this, i5, b2));
            this.M.addView(this.R[i5]);
            this.M.j(r25Var2, true, false);
        }
        n0(false);
        C0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(eve.X5);
        k25 k25Var = this.Z;
        k25Var.a(themedColor);
        vrf vrfVar = new vrf(this.b);
        f25 f25Var = this.a0;
        if (f25Var == null) {
            f25Var = k25Var;
        }
        f25 f25Var2 = this.b0;
        if (f25Var2 == null) {
            f25Var2 = k25Var;
        }
        bn0 bn0Var = new bn0(f25Var, f25Var2, k25Var);
        ks5 ks5Var2 = this.b;
        bn0Var.h = vrfVar;
        bn0Var.i = ks5Var2;
        bn0Var.k = true;
        zm0 c = bn0Var.c(this.M, n3h.g(this.resourceProvider), false);
        this.N = c;
        c.s(pm.M(28.0f));
        this.N.r(pm.M(7.666f));
        this.M.setBackground(this.N);
        bn0 bn0Var2 = new bn0(k25Var, k25Var, k25Var);
        ks5 ks5Var3 = this.b;
        bn0Var2.h = vrfVar;
        bn0Var2.i = ks5Var3;
        this.O = new al6(context);
        in0 in0Var = new in0(bn0Var2.c(this.O, null, false));
        in0Var.b(pm.M(60.0f), true);
        this.O.setBackground(in0Var);
        this.b.addView(this.O, f2i.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new t20(b));
        this.L.addView(this.M, f2i.e(-1, 72, 81));
        this.L.setClipToPadding(false);
        this.b.addView(this.L, f2i.e(-1, -2, 80));
        ly4 ly4Var = new ly4(context, (byte) 1);
        this.K = ly4Var;
        this.b.addView(ly4Var, f2i.e(-1, -2, 80));
        org.telegram.messenger.a aVar = org.telegram.messenger.a.a;
        Activity parentActivity = getParentActivity();
        ly4 ly4Var2 = this.K;
        ((ApplicationLoaderImpl) aVar).getClass();
        khf khfVar = new khf(parentActivity, ly4Var2);
        this.J = khfVar;
        khfVar.updateAppUpdateViews(this.currentAccount, false);
        r0(false);
        return this.b;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        r25 r25Var;
        LaunchActivity launchActivity;
        if (i == jq7.P4 || i == 2) {
            View view = this.fragmentView;
            r0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == jq7.a5) {
            khf khfVar = this.J;
            if (khfVar != null) {
                khfVar.updateFileProgress(null);
                this.J.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == jq7.a2) {
            pjd pjdVar = yda.f1;
            if (pjdVar == null || pjdVar.document == null) {
                return;
            }
            org.telegram.messenger.a.t();
            return;
        }
        if (i == jq7.b2) {
            pjd pjdVar2 = yda.f1;
            if (pjdVar2 == null || pjdVar2.document == null) {
                return;
            }
            org.telegram.messenger.a.t();
            return;
        }
        if (i == jq7.Z1) {
            khf khfVar2 = this.J;
            if (khfVar2 != null) {
                khfVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == jq7.Z4) {
            khf khfVar3 = this.J;
            if (khfVar3 == null || (launchActivity = LaunchActivity.N1) == null) {
                return;
            }
            khfVar3.updateAppUpdateViews(this.currentAccount, launchActivity.h0.size() == 1);
            return;
        }
        if (i == jq7.C4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                erf erfVar = (erf) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && erfVar != null) {
                    erfVar.a.clearViews();
                }
            }
            return;
        }
        if (i == jq7.l0) {
            r25[] r25VarArr = this.R;
            if (r25VarArr == null || (r25Var = r25VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            w8d b2 = rd7.w1(i4).b2(Long.valueOf(yhf.h(i4).e()));
            r25Var.c.h(b2, new md0(0, b2));
            return;
        }
        if (i == jq7.Y5) {
            i0();
        } else if (i == jq7.W3 || i == jq7.o5 || i == jq7.X5) {
            k0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0() {
        o25 o25Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (o25Var = this.a0) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        h0();
        e25 f = n15.f();
        if (!f.a) {
            o25Var = null;
        } else if (!f.b || i < 33) {
            o25Var = this.b0;
        }
        if (o25Var != null) {
            o25Var.o(measuredWidth, measuredHeight);
            o25Var.c.a();
        }
    }

    public final void g0() {
        int themedColor = getThemedColor(eve.U6);
        int themedColor2 = getThemedColor(eve.X5);
        frf frfVar = this.c;
        this.Z.a(im2.f(frfVar != null ? frfVar.p(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        al6 al6Var = this.O;
        if (al6Var != null) {
            al6Var.invalidate();
        }
        zm0 zm0Var = this.N;
        if (zm0Var != null) {
            zm0Var.updateColors();
        }
        e0();
        al6 al6Var2 = this.O;
        if (al6Var2 != null) {
            al6Var2.invalidate();
        }
        el6 el6Var = this.M;
        if (el6Var != null) {
            el6Var.invalidate();
        }
        r25[] r25VarArr = this.R;
        if (r25VarArr != null) {
            for (r25 r25Var : r25VarArr) {
                r25Var.g();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e u0 = u0();
        if (u0 != null) {
            return u0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final zt3 getEdgeToEdgeSupportMode() {
        return zt3.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            erf erfVar = (erf) sparseArray.valueAt(i);
            if (erfVar != null) {
                e eVar = erfVar.a;
                if (eVar.fragmentView != null) {
                    arrayList.addAll(eVar.getThemeDescriptions());
                }
            }
        }
        return arrayList;
    }

    public final void h0() {
        if (Build.VERSION.SDK_INT < 31 || this.a0 == null || this.b == null) {
            return;
        }
        ly4 ly4Var = this.K;
        int height = ((this.b.getHeight() - this.S) - ((ly4Var == null || !ly4Var.a()) ? 0 : pm.M(44.0f))) - pm.M(8.0f);
        int M = height - pm.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((erf) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (M >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float M2 = M - pm.M(1.0f);
                    float width = view.getWidth();
                    float M3 = pm.M(1.0f) + height;
                    RectF rectF = this.d0;
                    rectF.set(0.0f, M2, width, M3);
                    eVar.setParentGlass(rectF, this.e0);
                }
            }
        }
    }

    public final void i0() {
        r25 r25Var;
        if (this.M == null || (r25Var = this.R[2]) == null) {
            return;
        }
        if (this.w) {
            r25Var.e(null, true, false);
            return;
        }
        boolean w = wu2.w();
        if (w) {
            rd7.h1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (yhf.h(this.currentAccount).Y && !w && rd7.h1().getBoolean("askAboutContacts2", true)) {
            this.R[2].e("!", true, true);
        } else {
            this.R[2].e(null, true, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        e u0 = u0();
        return (u0 == null || u0.fragmentView == null) ? super.isLightStatusBar() : u0.isLightStatusBar();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            erf erfVar = (erf) sparseArray.valueAt(i);
            int keyAt = sparseArray.keyAt(i);
            if (erfVar != null) {
                e eVar = erfVar.a;
                if (eVar.fragmentView != null) {
                    float p = this.c.p(keyAt);
                    boolean z = this.f;
                    float f = z ? this.e : 0.0f;
                    boolean z2 = this.h;
                    if (erfVar.g <= 0.0f && p > 0.0f && z) {
                        ((cl6) eVar).J();
                    }
                    erfVar.g = p;
                    float f2 = erfVar.f;
                    float f3 = f * p;
                    erfVar.f = f3;
                    boolean z3 = true;
                    boolean z4 = f3 > f2;
                    if (!erfVar.d && p > 0.0f && z && eVar.fragmentView != null) {
                        eVar.onResume();
                        erfVar.d = true;
                    }
                    if (!erfVar.e && ((f2 == 0.0f || f2 == 1.0f) && f2 != f3 && Math.abs(f2 - f3) != 1.0f)) {
                        eVar.onTransitionAnimationStart(z4, false);
                        erfVar.e = true;
                    }
                    if (erfVar.e && f2 != f3) {
                        eVar.onTransitionAnimationProgress(z4, z4 ? f3 : 1.0f - f3);
                    }
                    if (erfVar.e && (f3 == 0.0f || f3 == 1.0f)) {
                        eVar.onTransitionAnimationEnd(z4, false);
                        erfVar.e = false;
                    }
                    boolean z5 = erfVar.c;
                    if (z5 || f3 < 1.0f) {
                        z3 = z5;
                    } else {
                        eVar.onBecomeFullyVisible();
                        erfVar.c = true;
                    }
                    if (z3 && ((f3 == 0.0f && !z2) || p == 0.0f)) {
                        eVar.onBecomeFullyHidden();
                        erfVar.c = false;
                    }
                    if (erfVar.d && ((f3 == 0.0f && !z) || p == 0.0f)) {
                        eVar.onPause();
                        erfVar.d = false;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        int currentPosition;
        frf frfVar;
        boolean I3 = getMessagesController().I3();
        boolean w = getMessagesController().w();
        Object[] objArr = I3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.W) {
            if (objArr == true && this.fragmentView != null && (frfVar = this.c) != null && (frfVar.L || frfVar.s())) {
                this.y = true;
                return;
            }
            this.w = I3;
            this.x = w;
            boolean[] zArr = this.H;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                erf erfVar = (erf) sparseArray.get(0);
                erf erfVar2 = (erf) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (erfVar != null) {
                    sparseArray.put(1, erfVar);
                }
                if (erfVar2 != null) {
                    sparseArray.put(0, erfVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                frf frfVar2 = this.c;
                if (frfVar2 != null && this.fragmentView != null && ((currentPosition = frfVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
                n0(view.isAttachedToWindow());
                i0();
                if (objArr != false) {
                    C0(this.c.getCurrentPosition(), false);
                }
            }
            l0(false);
        }
    }

    public final void l0(boolean z) {
        frf frfVar;
        View view = this.fragmentView;
        boolean[] zArr = this.H;
        if (view == null || (frfVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    t0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (frfVar.L || frfVar.s() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    t0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    pm.h3(new yk6(this, (byte) 8));
                } else {
                    this.c.E(this.w ? 1 : 0);
                    C0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void m0() {
        frf frfVar = this.c;
        if (frfVar == null || this.O == null) {
            return;
        }
        float a = 1.0f - s3i.a(Math.abs(3.0f - frfVar.getPositionAnimated()), 0.0f, 1.0f);
        float V1 = (1.0f - ((1.0f - pm.V1(0.0f, 1.0f, pm.T0(this.S))) * a)) * this.I.e;
        this.O.setAlpha(V1);
        this.O.setTranslationY(a * pm.M(48.0f));
        this.O.setVisibility(V1 > 0.0f ? 0 : 8);
    }

    public final void n0(boolean z) {
        el6 el6Var = this.M;
        if (el6Var != null) {
            el6Var.j(this.R[1], this.w, z);
            this.M.j(this.R[2], !this.w, z);
            this.M.j(this.R[3], !this.x, z);
            this.M.j(this.R[4], this.x, z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean onBackPressed;
        boolean z2;
        if (!hasShownSheet()) {
            e u0 = u0();
            sja simpleActionBar = u0 != null ? u0.getSimpleActionBar() : null;
            if (simpleActionBar == null || (simpleActionBar.i0 == null && (simpleActionBar.R || !simpleActionBar.Q))) {
                if (u0 == null || u0.onBackPressed(z)) {
                    onBackPressed = super.onBackPressed(z);
                    if (onBackPressed || this.c.getCurrentPosition() == (z2 = this.w)) {
                        return onBackPressed;
                    }
                    if (z) {
                        this.c.E(z2 ? 1 : 0);
                    }
                    return false;
                }
            } else if (z) {
                simpleActionBar.S();
            }
        } else if (z) {
            closeSheet();
        }
        onBackPressed = false;
        if (onBackPressed) {
        }
        return onBackPressed;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        super.onBecomeFullyHidden();
        this.e = 0.0f;
        this.h = false;
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        this.e = 1.0f;
        this.h = true;
        j0();
        checkSystemBarColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        super.onBeginSlide();
        e u0 = u0();
        if (u0 != null) {
            u0.onBeginSlide();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f8a f8aVar = new f8a(jq7.f(this.currentAccount), this);
        f8aVar.d(jq7.a2);
        f8aVar.d(jq7.Z1);
        f8aVar.d(jq7.b2);
        f8aVar.d(jq7.P4);
        f8aVar.d(2);
        f8aVar.d(jq7.l0);
        f8aVar.d(jq7.Y5);
        f8aVar.d(jq7.W3);
        f8aVar.d(jq7.o5);
        f8aVar.d(jq7.X5);
        f8aVar.g(jq7.Z4);
        f8aVar.g(jq7.a5);
        f8aVar.g(jq7.C4);
        this.V = f8aVar;
        k0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.W = true;
        setBulletinDelegate(null);
        w31.h(this.b);
        f8a f8aVar = this.V;
        if (f8aVar != null) {
            f8aVar.c();
            this.V = null;
        }
        super.onFragmentDestroy();
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            erf erfVar = (erf) sparseArray.valueAt(i);
            boolean z = erfVar.b;
            e eVar = erfVar.a;
            if (z) {
                eVar.onFragmentDestroy();
                eVar.setParentLayout(null);
            }
        }
        sparseArray.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.f = false;
        j0();
        yh5 yh5Var = this.X;
        if (yh5Var != null) {
            yh5Var.f(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        e u0 = u0();
        if (u0 != null) {
            u0.onRequestPermissionsResultFragment(i, strArr, iArr);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.f = true;
        checkSystemBarColors();
        j0();
        g0();
        i0();
        r0(true);
        k0();
        l0(false);
        if (this.Y || yhf.c() < 2) {
            return;
        }
        if (this.X == null && ai5.r.c()) {
            pm.i3(new yk6(this, (byte) 9), 1500L);
        }
        this.Y = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        e u0 = u0();
        if (u0 != null) {
            u0.onSlideProgress(z, f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                erf erfVar = (erf) sparseArray.valueAt(i);
                if (erfVar != null) {
                    e eVar = erfVar.a;
                    if (eVar.fragmentView != null) {
                        try {
                            eVar.onThemeColorsChanged();
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                }
            }
            g0();
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        if (!z) {
            f = 1.0f - f;
        }
        this.e = f;
        j0();
    }

    public final void p0() {
        int M = pm.M(40.0f) + (-(this.K.a() ? pm.M(44.0f) : 0));
        float f = this.I.e;
        this.L.setTranslationY(pm.Y1(f, M, r0));
        this.M.setClickable(f > 1.0f);
        this.M.setEnabled(f > 1.0f);
        this.M.setAlpha(f);
        this.M.setVisibility(f <= 0.0f ? 8 : 0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e u0 = u0();
        if (u0 != null) {
            u0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void r0(boolean z) {
        if (this.M == null) {
            return;
        }
        int i = hg7.c0(this.currentAccount).O;
        if (i <= 0) {
            this.R[0].e(null, false, z);
        } else {
            this.R[0].e(md6.E(i, ','), false, z);
        }
    }

    public final e s0(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new eo7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new xaa(sr2.m("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new fa1(bundle2);
        }
        if (i == z) {
            dk3 dk3Var = new dk3(sr2.m("hasMainTabs", true));
            this.Q = dk3Var;
            dk3Var.N3 = new o53((Object) this, (byte) 27);
            return dk3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", yhf.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayText(String str, int i, Runnable runnable) {
        super.setTitleOverlayText(str, i, runnable);
        this.n = str;
        this.r = i;
        this.s = runnable;
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            erf erfVar = (erf) sparseArray.valueAt(i2);
            if (erfVar != null) {
                erfVar.a.setTitleOverlayText(str, i, runnable);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        setTitleOverlayText(str, i, runnable);
    }

    public final void t0(int i) {
        SparseArray sparseArray = this.a;
        erf erfVar = (erf) sparseArray.get(i);
        if (erfVar != null) {
            e eVar = erfVar.a;
            if (erfVar.c) {
                eVar.onBecomeFullyHidden();
            }
            if (erfVar.d) {
                eVar.onPause();
            }
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
        }
        sparseArray.remove(i);
    }

    public final e u0() {
        frf frfVar = this.c;
        if (frfVar == null) {
            return null;
        }
        erf erfVar = (erf) this.a.get(frfVar.getCurrentPosition());
        if (erfVar != null) {
            return erfVar.a;
        }
        return null;
    }

    public final int v0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void w0(int i, uv5 uv5Var) {
        if (this.currentAccount != i) {
            uv5Var.v();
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
            if (!yhf.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!yhf.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new pj6(num.intValue()));
        } else {
            if (yhf.n()) {
                return;
            }
            showDialog(new u56(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void y0() {
        yhf userConfig = getUserConfig();
        if (userConfig.a0) {
            userConfig.a0 = false;
            userConfig.u(false);
        }
        jq7.f(this.currentAccount).k(jq7.X5, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (yhf.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new ia6((byte) 6));
        uv5 K = uv5.K(this, view);
        byte b = 2;
        if (yhf.c() < 4) {
            K.b(R.drawable.msg_addbot, md6.M0(2131754477, null), new yk6(this, b), false);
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
                int i4 = eve.c6;
                Drawable W = eve.W(getThemedColor(i4), i, i);
                bwe M = fwe.M(i4);
                ave resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                fwe.j(linearLayout, W, null, M, resourceProvider);
                w8d f = yhf.h(intValue).f();
                md0 md0Var = new md0((ave) null);
                md0Var.p(f);
                qj3 qj3Var = new qj3(this, getParentActivity(), z);
                linearLayout.addView(qj3Var, f2i.t(34, 34, 16, 12, 0, 0, 0));
                vf0 vf0Var = new vf0(getParentActivity());
                if (z != 0) {
                    vf0Var.setScaleX(0.833f);
                    vf0Var.setScaleY(0.833f);
                }
                vf0Var.setRoundRadius(pm.M(16.0f));
                vf0Var.getImageReceiver().d = intValue;
                vf0Var.h(f, md0Var);
                qj3Var.addView(vf0Var, f2i.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                fwe.X(textView, eve.d5, getResourceProvider());
                textView.setText(hif.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, f2i.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ag((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, f2i.o(jq7.G3, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -pm.M(4.0f));
        ShapeDrawable Z = eve.Z(pm.M(28.0f), getThemedColor(eve.X5));
        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), eve.q1(0.15f, -16777216));
        K.Z(Z);
        K.c0();
        ai5.r.a();
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
