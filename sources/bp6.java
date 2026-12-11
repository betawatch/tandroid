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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bp6 extends pqc implements nu7, za4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public qic G;
    public z05 H;
    public FrameLayout I;
    public ep6 J;
    public rm0 K;
    public yo6 L;
    public Integer M;
    public am3 N;
    public y45[] O;
    public int P;
    public int Q;
    public int R;
    public k7d S;
    public boolean T;
    public xl5 U;
    public boolean V;
    public final s45 W;
    public final v45 X;
    public final v45 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final on0 F = new on0(0, this, r63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final wo6 b0 = new wo6(this, 0);

    public bp6() {
        if (Build.VERSION.SDK_INT >= 31) {
            v45 v45Var = new v45(null);
            w41 w41Var = new w41(this, false);
            if (v45Var.c == null) {
                v45Var.c = new ai9(v45Var.b, w41Var);
            }
            this.X = v45Var;
            v45 v45Var2 = new v45(null);
            w41 w41Var2 = new w41(this, true);
            if (v45Var2.c == null) {
                v45Var2.c = new ai9(v45Var2.b, w41Var2);
            }
            this.Y = v45Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new s45();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        cz czVar = new cz(this, (byte) 12);
        setBulletinDelegate(czVar);
        e41.a(this.b, czVar);
    }

    @Override // pqc, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.h5));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override // pqc
    public final e b0(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new ms7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new mja(ku2.k("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new ta1(bundle2);
        }
        if (i == z) {
            am3 am3Var = new am3(ku2.k("hasMainTabs", true));
            this.N = am3Var;
            am3Var.K3 = new av4(this);
            return am3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", djc.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e d0 = d0();
        return d0 != null && d0.canBeginSlide();
    }

    @Override // pqc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        ep6 ep6Var = new ep6(context, this.resourceProvider);
        this.J = ep6Var;
        final byte b = 0;
        ep6Var.setClipChildren(false);
        this.J.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        this.J.setMaxWidth(am.M(344.0f));
        y45[] y45VarArr = new y45[6];
        this.O = y45VarArr;
        y45VarArr[0] = y45.c(context, this.resourceProvider, x45.r, 2131748434);
        final byte b2 = 1;
        this.O[1] = y45.c(context, this.resourceProvider, x45.h, 2131747924);
        final byte b3 = 2;
        this.O[2] = y45.c(context, this.resourceProvider, x45.f, 2131748433);
        final byte b4 = 3;
        this.O[3] = y45.c(context, this.resourceProvider, x45.s, 2131745145);
        final byte b5 = 4;
        this.O[4] = y45.c(context, this.resourceProvider, x45.n, 2131748435);
        y45[] y45VarArr2 = this.O;
        ewb ewbVar = this.resourceProvider;
        int i = this.currentAccount;
        y45 y45Var = new y45(context);
        y45Var.a.setText(jh6.M0(2131748432, null));
        y45Var.b.setVisibility(8);
        TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(djc.h(i).e()));
        zc0 zc0Var = new zc0(0, X1);
        lf0 lf0Var = new lf0(context);
        lf0Var.g(X1, zc0Var);
        lf0Var.setRoundRadius(am.M(11.0f));
        y45Var.c = lf0Var;
        y45Var.addView(lf0Var, b1f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        y45Var.x = jwb.w0(jwb.Rl, ewbVar);
        y45Var.s = jwb.w0(jwb.Pl, ewbVar);
        y45Var.w = jwb.w0(jwb.Ql, ewbVar);
        y45Var.a();
        y45VarArr2[5] = y45Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: xo6
            public final /* synthetic */ bp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b;
                byte b7 = 3;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null && bp6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof ms7) {
                                        ms7 ms7Var = (ms7) eVar;
                                        ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    bp6Var.presentFragment(new lt7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K = uz5.K(bp6Var, view);
                            K.b(R.drawable.msg_contact_add, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -am.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K2 = uz5.K(bp6Var, view);
                            K2.b(R.drawable.menu_call_create, jh6.M0(2131749220, null), new wo6(bp6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -am.M(4.0f));
                            ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        bp6Var.s0(view);
                        break;
                }
                return true;
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: xo6
            public final /* synthetic */ bp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b2;
                byte b7 = 3;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null && bp6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof ms7) {
                                        ms7 ms7Var = (ms7) eVar;
                                        ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    bp6Var.presentFragment(new lt7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K = uz5.K(bp6Var, view);
                            K.b(R.drawable.msg_contact_add, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -am.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K2 = uz5.K(bp6Var, view);
                            K2.b(R.drawable.menu_call_create, jh6.M0(2131749220, null), new wo6(bp6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -am.M(4.0f));
                            ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        bp6Var.s0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: xo6
            public final /* synthetic */ bp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b3;
                byte b7 = 3;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null && bp6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof ms7) {
                                        ms7 ms7Var = (ms7) eVar;
                                        ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    bp6Var.presentFragment(new lt7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K = uz5.K(bp6Var, view);
                            K.b(R.drawable.msg_contact_add, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -am.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K2 = uz5.K(bp6Var, view);
                            K2.b(R.drawable.menu_call_create, jh6.M0(2131749220, null), new wo6(bp6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -am.M(4.0f));
                            ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        bp6Var.s0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: xo6
            public final /* synthetic */ bp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b4;
                byte b7 = 3;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null && bp6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof ms7) {
                                        ms7 ms7Var = (ms7) eVar;
                                        ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    bp6Var.presentFragment(new lt7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K = uz5.K(bp6Var, view);
                            K.b(R.drawable.msg_contact_add, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -am.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K2 = uz5.K(bp6Var, view);
                            K2.b(R.drawable.menu_call_create, jh6.M0(2131749220, null), new wo6(bp6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -am.M(4.0f));
                            ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        bp6Var.s0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: xo6
            public final /* synthetic */ bp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b5;
                byte b7 = 3;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null && bp6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof ms7) {
                                        ms7 ms7Var = (ms7) eVar;
                                        ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    bp6Var.presentFragment(new lt7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K = uz5.K(bp6Var, view);
                            K.b(R.drawable.msg_contact_add, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -am.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (bp6Var.getParentActivity() != null && bp6Var.getParentActivity() != null) {
                            uz5 K2 = uz5.K(bp6Var, view);
                            K2.b(R.drawable.menu_call_create, jh6.M0(2131749220, null), new wo6(bp6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -am.M(4.0f));
                            ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                            b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        bp6Var.s0(view);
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
            y45 y45Var2 = this.O[i3];
            y45Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(y45Var2, true, false);
        }
        l0(false);
        v0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(jwb.d6);
        s45 s45Var = this.W;
        s45Var.a(themedColor);
        frc frcVar = new frc(this.b);
        q45 q45Var = this.X;
        if (q45Var == null) {
            q45Var = s45Var;
        }
        q45 q45Var2 = this.Y;
        if (q45Var2 == null) {
            q45Var2 = s45Var;
        }
        tm0 tm0Var = new tm0(q45Var, q45Var2, s45Var);
        u76 u76Var = this.b;
        tm0Var.h = frcVar;
        tm0Var.i = u76Var;
        tm0Var.k = true;
        rm0 c = tm0Var.c(this.J, o2e.g(this.resourceProvider), false);
        this.K = c;
        c.s(am.M(28.0f));
        this.K.r(am.M(7.666f));
        this.J.setBackground(this.K);
        tm0 tm0Var2 = new tm0(s45Var, s45Var, s45Var);
        u76 u76Var2 = this.b;
        tm0Var2.h = frcVar;
        tm0Var2.i = u76Var2;
        this.L = new yo6(context);
        an0 an0Var = new an0(tm0Var2.c(this.L, null, false));
        an0Var.b(am.M(60.0f), true);
        this.L.setBackground(an0Var);
        this.b.addView(this.L, b1f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new f20(b2));
        this.I.addView(this.J, b1f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, b1f.e(-1, -2, 80));
        z05 z05Var = new z05(context, (byte) 1);
        this.H = z05Var;
        this.b.addView(z05Var, b1f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        z05 z05Var2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        qic qicVar = new qic(parentActivity, z05Var2);
        this.G = qicVar;
        qicVar.updateAppUpdateViews(this.currentAccount, false);
        n0(false);
        return this.b;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        y45 y45Var;
        LaunchActivity launchActivity;
        if (i == ru7.L4 || i == 2) {
            View view = this.fragmentView;
            n0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == ru7.W4) {
            qic qicVar = this.G;
            if (qicVar != null) {
                qicVar.updateFileProgress(null);
                this.G.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == ru7.a2) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = uma.e1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == ru7.b2) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = uma.e1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == ru7.Z1) {
            qic qicVar2 = this.G;
            if (qicVar2 != null) {
                qicVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == ru7.V4) {
            qic qicVar3 = this.G;
            if (qicVar3 == null || (launchActivity = LaunchActivity.I1) == null) {
                return;
            }
            qicVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == ru7.y4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                nqc nqcVar = (nqc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && nqcVar != null) {
                    nqcVar.a.clearViews();
                }
            }
            return;
        }
        if (i == ru7.l0) {
            y45[] y45VarArr = this.O;
            if (y45VarArr == null || (y45Var = y45VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = li7.s1(i4).X1(Long.valueOf(djc.h(i4).e()));
            y45Var.c.g(X1, new zc0(0, X1));
            return;
        }
        if (i == ru7.U5) {
            h0();
        } else if (i == ru7.T3 || i == ru7.k5 || i == ru7.T5) {
            i0();
        }
    }

    public final void e0() {
        v45 v45Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (v45Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        g0();
        p45 f = y35.f();
        if (!f.a) {
            v45Var = null;
        } else if (!f.b || i < 33) {
            v45Var = this.Y;
        }
        if (v45Var != null) {
            v45Var.m(measuredWidth, measuredHeight);
            v45Var.c.a();
        }
    }

    public final void f0() {
        int themedColor = getThemedColor(jwb.a7);
        int themedColor2 = getThemedColor(jwb.d6);
        oqc oqcVar = this.c;
        this.W.a(vo2.f(oqcVar != null ? oqcVar.n(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        yo6 yo6Var = this.L;
        if (yo6Var != null) {
            yo6Var.invalidate();
        }
        rm0 rm0Var = this.K;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        e0();
        yo6 yo6Var2 = this.L;
        if (yo6Var2 != null) {
            yo6Var2.invalidate();
        }
        ep6 ep6Var = this.J;
        if (ep6Var != null) {
            ep6Var.invalidate();
        }
        y45[] y45VarArr = this.O;
        if (y45VarArr != null) {
            for (y45 y45Var : y45VarArr) {
                y45Var.g();
            }
        }
    }

    public final void g0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        z05 z05Var = this.H;
        int height = ((this.b.getHeight() - this.P) - ((z05Var == null || !z05Var.a()) ? 0 : am.M(44.0f))) - am.M(8.0f);
        int M = height - am.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((nqc) sparseArray.valueAt(i)).a;
            View view = eVar.fragmentView;
            if (view != null && view.getWidth() > 0) {
                if (M >= view.getHeight()) {
                    eVar.setParentGlass(null, null);
                } else {
                    float M2 = M - am.M(1.0f);
                    float width = view.getWidth();
                    float M3 = am.M(1.0f) + height;
                    RectF rectF = this.a0;
                    rectF.set(0.0f, M2, width, M3);
                    eVar.setParentGlass(rectF, this.b0);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e d0 = d0();
        if (d0 != null) {
            return d0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tv3 getEdgeToEdgeSupportMode() {
        return tv3.c;
    }

    @Override // pqc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        y45 y45Var;
        if (this.J == null || (y45Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            y45Var.e(null, true, false);
            return;
        }
        boolean w = px2.w();
        if (w) {
            li7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (djc.h(this.currentAccount).V && !w && li7.f1().getBoolean("askAboutContacts2", true)) {
            this.O[2].e("!", true, true);
        } else {
            this.O[2].e(null, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        int currentPosition;
        oqc oqcVar;
        boolean F3 = getMessagesController().F3();
        boolean w = getMessagesController().w();
        Object[] objArr = F3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (oqcVar = this.c) != null && (oqcVar.I || oqcVar.p())) {
                this.y = true;
                return;
            }
            this.w = F3;
            this.x = w;
            boolean[] zArr = this.E;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                nqc nqcVar = (nqc) sparseArray.get(0);
                nqc nqcVar2 = (nqc) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (nqcVar != null) {
                    sparseArray.put(1, nqcVar);
                }
                if (nqcVar2 != null) {
                    sparseArray.put(0, nqcVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                oqc oqcVar2 = this.c;
                if (oqcVar2 != null && this.fragmentView != null && ((currentPosition = oqcVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
                l0(view.isAttachedToWindow());
                h0();
                if (objArr != false) {
                    v0(this.c.getCurrentPosition(), false);
                }
            }
            j0(false);
        }
    }

    public final void j0(boolean z) {
        oqc oqcVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view == null || (oqcVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    c0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (oqcVar.I || oqcVar.p() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    c0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    am.f3(new wo6(this, (byte) 8));
                } else {
                    this.c.C(this.w ? 1 : 0);
                    v0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void k0() {
        oqc oqcVar = this.c;
        if (oqcVar == null || this.L == null) {
            return;
        }
        float a = 1.0f - i2f.a(Math.abs(3.0f - oqcVar.getPositionAnimated()), 0.0f, 1.0f);
        float U1 = (1.0f - ((1.0f - am.U1(0.0f, 1.0f, am.S0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(U1);
        this.L.setTranslationY(a * am.M(48.0f));
        this.L.setVisibility(U1 > 0.0f ? 0 : 8);
    }

    public final void l0(boolean z) {
        ep6 ep6Var = this.J;
        if (ep6Var != null) {
            ep6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void m0() {
        int M = am.M(40.0f) + (-(this.H.a() ? am.M(44.0f) : 0));
        float f = this.F.e;
        this.I.setTranslationY(am.X1(f, M, r0));
        this.J.setClickable(f > 1.0f);
        this.J.setEnabled(f > 1.0f);
        this.J.setAlpha(f);
        this.J.setVisibility(f <= 0.0f ? 8 : 0);
    }

    public final void n0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = zk7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.O[0].e(null, false, z);
        } else {
            this.O[0].e(jh6.E(i, ','), false, z);
        }
    }

    public final int o0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    @Override // pqc, org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        boolean onBackPressed = super.onBackPressed(z);
        if (!onBackPressed || this.c.getCurrentPosition() == (z2 = this.w)) {
            return onBackPressed;
        }
        if (!z) {
            return false;
        }
        this.c.C(z2 ? 1 : 0);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        super.onBeginSlide();
        e d0 = d0();
        if (d0 != null) {
            d0.onBeginSlide();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        k7d k7dVar = new k7d(ru7.f(this.currentAccount), this);
        k7dVar.b(ru7.a2);
        k7dVar.b(ru7.Z1);
        k7dVar.b(ru7.b2);
        k7dVar.b(ru7.L4);
        k7dVar.b(2);
        k7dVar.b(ru7.l0);
        k7dVar.b(ru7.U5);
        k7dVar.b(ru7.T3);
        k7dVar.b(ru7.k5);
        k7dVar.b(ru7.T5);
        k7dVar.c(ru7.V4);
        k7dVar.c(ru7.W4);
        k7dVar.c(ru7.y4);
        this.S = k7dVar;
        i0();
        return super.onFragmentCreate();
    }

    @Override // pqc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        e41.h(this.b);
        k7d k7dVar = this.S;
        if (k7dVar != null) {
            k7dVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override // pqc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        xl5 xl5Var = this.U;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
    }

    @Override // pqc, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        f0();
        h0();
        n0(true);
        i0();
        j0(false);
        if (this.V) {
            return;
        }
        if (this.U == null && zl5.r.c()) {
            am.g3(new wo6(this, (byte) 9), 1500L);
        }
        this.V = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onSlideProgress(boolean z, float f) {
        e d0 = d0();
        if (d0 != null) {
            d0.onSlideProgress(z, f);
        }
    }

    @Override // pqc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final /* synthetic */ void p0(int i, uz5 uz5Var) {
        if (this.currentAccount != i) {
            uz5Var.v();
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e d0 = d0();
        if (d0 != null) {
            d0.prepareFragmentToSlide(z, z2);
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            m0();
            k0();
        }
    }

    public final void q0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!djc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!djc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new nn6(num.intValue()));
        } else {
            if (djc.n()) {
                return;
            }
            showDialog(new da6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void r0() {
        djc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        ru7.f(this.currentAccount).k(ru7.T5, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (djc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        byte b = 2;
        Collections.sort(arrayList, new ve6(b));
        uz5 K = uz5.K(this, view);
        if (djc.c() < 4) {
            K.b(R.drawable.msg_addbot, jh6.M0(2131754477, null), new wo6(this, b), false);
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
                int i4 = jwb.i6;
                Drawable Y = jwb.Y(getThemedColor(i4), i, i);
                dxb M = hxb.M(i4);
                ewb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                hxb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = djc.h(intValue).f();
                zc0 zc0Var = new zc0((ewb) null);
                zc0Var.q(f);
                ml3 ml3Var = new ml3(this, getParentActivity(), z);
                linearLayout.addView(ml3Var, b1f.t(34, 34, 16, 12, 0, 0, 0));
                lf0 lf0Var = new lf0(getParentActivity());
                if (z != 0) {
                    lf0Var.setScaleX(0.833f);
                    lf0Var.setScaleY(0.833f);
                }
                lf0Var.setRoundRadius(am.M(16.0f));
                lf0Var.getImageReceiver().d = intValue;
                lf0Var.g(f, zc0Var);
                ml3Var.addView(lf0Var, b1f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                hxb.X(textView, jwb.j5, getResourceProvider());
                textView.setText(rjc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, b1f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new te((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, b1f.o(ru7.G3, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -am.M(4.0f));
        ShapeDrawable b0 = jwb.b0(am.M(28.0f), getThemedColor(jwb.d6));
        b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        zl5.r.a();
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final boolean t0(android.view.View r29) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bp6.t0(android.view.View):boolean");
    }

    public final am3 u0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        am3 am3Var = new am3(bundle);
        this.N = am3Var;
        am3Var.K3 = new av4(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new nqc(am3Var));
        return this.N;
    }

    public final void v0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            y45[] y45VarArr = this.O;
            if (i2 >= y45VarArr.length) {
                return;
            }
            y45VarArr[i2].f(o0(i2) == i, z);
            i2++;
        }
    }

    public final void w0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(o0(i) - f));
            y45 y45Var = this.O[i];
            y45Var.K = max;
            y45Var.J = z;
            y45Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
