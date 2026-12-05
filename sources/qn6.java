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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qn6 extends ypc implements nt7, sa4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public zhc G;
    public aic H;
    public FrameLayout I;
    public sn6 J;
    public hm0 K;
    public nn6 L;
    public Integer M;
    public rl3 N;
    public n35[] O;
    public int P;
    public int Q;
    public int R;
    public ofa S;
    public boolean T;
    public ok5 U;
    public boolean V;
    public final h35 W;
    public final k35 X;
    public final k35 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final dn0 F = new dn0(0, this, j63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final ln6 b0 = new ln6(this, 0);

    public qn6() {
        if (Build.VERSION.SDK_INT >= 31) {
            k35 k35Var = new k35(null);
            m41 m41Var = new m41(this, false);
            if (k35Var.c == null) {
                k35Var.c = new vg9(k35Var.b, m41Var);
            }
            this.X = k35Var;
            k35 k35Var2 = new k35(null);
            m41 m41Var2 = new m41(this, true);
            if (k35Var2.c == null) {
                k35Var2.c = new vg9(k35Var2.b, m41Var2);
            }
            this.Y = k35Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new h35();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        ty tyVar = new ty(this, (byte) 11);
        setBulletinDelegate(tyVar);
        u31.a(this.b, tyVar);
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            l0();
            j0();
        }
    }

    @Override // ypc
    public final e a0(int i) {
        boolean z = this.w;
        if (i == (!z ? 1 : 0)) {
            if (z) {
                return new lr7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        }
        if (i == 2) {
            if (!this.x) {
                return new nia(zt2.l("hasMainTabs", true));
            }
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("needFinishFragment", false);
            bundle2.putBoolean("hasMainTabs", true);
            return new ja1(bundle2);
        }
        if (i == z) {
            rl3 rl3Var = new rl3(zt2.l("hasMainTabs", true));
            this.N = rl3Var;
            rl3Var.K3 = new ap3(this);
            return rl3Var;
        }
        if (i != 3) {
            return null;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putLong("user_id", nic.h(this.currentAccount).e());
        bundle3.putBoolean("my_profile", true);
        bundle3.putBoolean("hasMainTabs", true);
        return new ProfileActivity(bundle3, null);
    }

    @Override // ypc, org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.h5));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        e c02 = c0();
        return c02 != null && c02.canBeginSlide();
    }

    @Override // ypc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        super.createView(context);
        sn6 sn6Var = new sn6(context, this.resourceProvider);
        this.J = sn6Var;
        final byte b = 0;
        sn6Var.setClipChildren(false);
        this.J.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        this.J.setMaxWidth(pl.M(344.0f));
        n35[] n35VarArr = new n35[6];
        this.O = n35VarArr;
        n35VarArr[0] = n35.c(context, this.resourceProvider, m35.r, 2131748450);
        final byte b2 = 1;
        this.O[1] = n35.c(context, this.resourceProvider, m35.h, 2131747940);
        final byte b3 = 2;
        this.O[2] = n35.c(context, this.resourceProvider, m35.f, 2131748449);
        final byte b4 = 3;
        this.O[3] = n35.c(context, this.resourceProvider, m35.s, 2131745167);
        final byte b5 = 4;
        this.O[4] = n35.c(context, this.resourceProvider, m35.n, 2131748451);
        n35[] n35VarArr2 = this.O;
        hvb hvbVar = this.resourceProvider;
        int i = this.currentAccount;
        n35 n35Var = new n35(context);
        n35Var.a.setText(ag6.M0(2131748448, null));
        n35Var.b.setVisibility(8);
        TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(nic.h(i).e()));
        pc0 pc0Var = new pc0(0, X1);
        bf0 bf0Var = new bf0(context);
        bf0Var.g(X1, pc0Var);
        bf0Var.setRoundRadius(pl.M(11.0f));
        n35Var.c = bf0Var;
        n35Var.addView(bf0Var, j0f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        n35Var.x = lvb.v0(lvb.Tl, hvbVar);
        n35Var.s = lvb.v0(lvb.Rl, hvbVar);
        n35Var.w = lvb.v0(lvb.Sl, hvbVar);
        n35Var.a();
        n35VarArr2[5] = n35Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: mn6
            public final /* synthetic */ qn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b;
                byte b7 = 3;
                int i2 = 0;
                qn6 qn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = qn6Var.a;
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null && qn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((wpc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof lr7) {
                                        lr7 lr7Var = (lr7) eVar;
                                        lr7Var.presentFragment(new ls7(new qj4(lr7Var, (byte) 19)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    qn6Var.presentFragment(new ls7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K = ny5.K(qn6Var, view);
                            K.b(R.drawable.msg_contact_add, ag6.M0(2131748026, null), new ln6(qn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ag6.M0(2131743032, null), new ln6(qn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K2 = ny5.K(qn6Var, view);
                            K2.b(R.drawable.menu_call_create, ag6.M0(2131749236, null), new ln6(qn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ag6.M0(2131749068, null), new ln6(qn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pl.M(4.0f));
                            ShapeDrawable b02 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        qn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: mn6
            public final /* synthetic */ qn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b2;
                byte b7 = 3;
                int i2 = 0;
                qn6 qn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = qn6Var.a;
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null && qn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((wpc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof lr7) {
                                        lr7 lr7Var = (lr7) eVar;
                                        lr7Var.presentFragment(new ls7(new qj4(lr7Var, (byte) 19)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    qn6Var.presentFragment(new ls7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K = ny5.K(qn6Var, view);
                            K.b(R.drawable.msg_contact_add, ag6.M0(2131748026, null), new ln6(qn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ag6.M0(2131743032, null), new ln6(qn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K2 = ny5.K(qn6Var, view);
                            K2.b(R.drawable.menu_call_create, ag6.M0(2131749236, null), new ln6(qn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ag6.M0(2131749068, null), new ln6(qn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pl.M(4.0f));
                            ShapeDrawable b02 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        qn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: mn6
            public final /* synthetic */ qn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b3;
                byte b7 = 3;
                int i2 = 0;
                qn6 qn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = qn6Var.a;
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null && qn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((wpc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof lr7) {
                                        lr7 lr7Var = (lr7) eVar;
                                        lr7Var.presentFragment(new ls7(new qj4(lr7Var, (byte) 19)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    qn6Var.presentFragment(new ls7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K = ny5.K(qn6Var, view);
                            K.b(R.drawable.msg_contact_add, ag6.M0(2131748026, null), new ln6(qn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ag6.M0(2131743032, null), new ln6(qn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K2 = ny5.K(qn6Var, view);
                            K2.b(R.drawable.menu_call_create, ag6.M0(2131749236, null), new ln6(qn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ag6.M0(2131749068, null), new ln6(qn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pl.M(4.0f));
                            ShapeDrawable b02 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        qn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: mn6
            public final /* synthetic */ qn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b4;
                byte b7 = 3;
                int i2 = 0;
                qn6 qn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = qn6Var.a;
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null && qn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((wpc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof lr7) {
                                        lr7 lr7Var = (lr7) eVar;
                                        lr7Var.presentFragment(new ls7(new qj4(lr7Var, (byte) 19)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    qn6Var.presentFragment(new ls7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K = ny5.K(qn6Var, view);
                            K.b(R.drawable.msg_contact_add, ag6.M0(2131748026, null), new ln6(qn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ag6.M0(2131743032, null), new ln6(qn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K2 = ny5.K(qn6Var, view);
                            K2.b(R.drawable.menu_call_create, ag6.M0(2131749236, null), new ln6(qn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ag6.M0(2131749068, null), new ln6(qn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pl.M(4.0f));
                            ShapeDrawable b02 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        qn6Var.r0(view);
                        break;
                }
                return true;
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) { // from class: mn6
            public final /* synthetic */ qn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                byte b6 = b5;
                byte b7 = 3;
                int i2 = 0;
                qn6 qn6Var = this.b;
                switch (b6) {
                    case 0:
                        break;
                    case 1:
                        SparseArray sparseArray = qn6Var.a;
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null && qn6Var.w) {
                            view.performHapticFeedback(0, 2);
                            int size = sparseArray.size();
                            while (true) {
                                if (i2 < size) {
                                    e eVar = ((wpc) sparseArray.valueAt(i2)).a;
                                    if (eVar instanceof lr7) {
                                        lr7 lr7Var = (lr7) eVar;
                                        lr7Var.presentFragment(new ls7(new qj4(lr7Var, (byte) 19)));
                                    } else {
                                        i2++;
                                    }
                                } else {
                                    qn6Var.presentFragment(new ls7(null));
                                }
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K = ny5.K(qn6Var, view);
                            K.b(R.drawable.msg_contact_add, ag6.M0(2131748026, null), new ln6(qn6Var, (byte) 5), false);
                            K.b(R.drawable.msg_calls, ag6.M0(2131743032, null), new ln6(qn6Var, (byte) 6), false);
                            K.u = true;
                            K.v = true;
                            K.d0(0.0f, -pl.M(4.0f));
                            K.i = (byte) 3;
                            ShapeDrawable b0 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K.Z(b0);
                            K.c0();
                            break;
                        }
                        break;
                    case 3:
                        if (qn6Var.getParentActivity() != null && qn6Var.getParentActivity() != null) {
                            ny5 K2 = ny5.K(qn6Var, view);
                            K2.b(R.drawable.menu_call_create, ag6.M0(2131749236, null), new ln6(qn6Var, b7), false);
                            K2.b(R.drawable.msg_archive_hide, ag6.M0(2131749068, null), new ln6(qn6Var, (byte) 4), false);
                            K2.u = true;
                            K2.v = true;
                            K2.d0(0.0f, -pl.M(4.0f));
                            ShapeDrawable b02 = lvb.b0(pl.M(28.0f), qn6Var.getThemedColor(lvb.d6));
                            b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
                            K2.Z(b02);
                            K2.c0();
                            break;
                        }
                        break;
                    default:
                        qn6Var.r0(view);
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
            n35 n35Var2 = this.O[i3];
            n35Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(n35Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(lvb.d6);
        h35 h35Var = this.W;
        h35Var.a(themedColor);
        pqc pqcVar = new pqc(this.b);
        f35 f35Var = this.X;
        if (f35Var == null) {
            f35Var = h35Var;
        }
        f35 f35Var2 = this.Y;
        if (f35Var2 == null) {
            f35Var2 = h35Var;
        }
        jm0 jm0Var = new jm0(f35Var, f35Var2, h35Var);
        k66 k66Var = this.b;
        jm0Var.h = pqcVar;
        jm0Var.i = k66Var;
        jm0Var.k = true;
        hm0 c = jm0Var.c(this.J, x1e.g(this.resourceProvider), false);
        this.K = c;
        c.s(pl.M(28.0f));
        this.K.r(pl.M(7.666f));
        this.J.setBackground(this.K);
        jm0 jm0Var2 = new jm0(h35Var, h35Var, h35Var);
        k66 k66Var2 = this.b;
        jm0Var2.h = pqcVar;
        jm0Var2.i = k66Var2;
        this.L = new nn6(context);
        pm0 pm0Var = new pm0(jm0Var2.c(this.L, null, false));
        pm0Var.b(pl.M(60.0f), true);
        this.L.setBackground(pm0Var);
        this.b.addView(this.L, j0f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new w10(b2));
        this.I.addView(this.J, j0f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, j0f.e(-1, -2, 80));
        aic aicVar = new aic(context);
        this.H = aicVar;
        this.b.addView(aicVar, j0f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        aic aicVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        zhc zhcVar = new zhc(parentActivity, aicVar2);
        this.G = zhcVar;
        zhcVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        k35 k35Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || (k35Var = this.X) == null || (view = this.fragmentView) == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = this.fragmentView.getMeasuredHeight();
        f0();
        e35 f = n25.f();
        if (!f.a) {
            k35Var = null;
        } else if (!f.b || i < 33) {
            k35Var = this.Y;
        }
        if (k35Var != null) {
            k35Var.n(measuredWidth, measuredHeight);
            k35Var.c.a();
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n35 n35Var;
        LaunchActivity launchActivity;
        if (i == rt7.L4 || i == 2) {
            View view = this.fragmentView;
            m0(view != null && view.isAttachedToWindow());
            return;
        }
        if (i == rt7.W4) {
            zhc zhcVar = this.G;
            if (zhcVar != null) {
                zhcVar.updateFileProgress(null);
                this.G.updateAppUpdateViews(this.currentAccount, true);
                return;
            }
            return;
        }
        if (i == rt7.a2) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate = tla.e1;
            if (tL_help_appUpdate == null || tL_help_appUpdate.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == rt7.b2) {
            TLRPC.TL_help_appUpdate tL_help_appUpdate2 = tla.e1;
            if (tL_help_appUpdate2 == null || tL_help_appUpdate2.document == null) {
                return;
            }
            a.t();
            return;
        }
        if (i == rt7.Z1) {
            zhc zhcVar2 = this.G;
            if (zhcVar2 != null) {
                zhcVar2.updateFileProgress(objArr);
                return;
            }
            return;
        }
        if (i == rt7.V4) {
            zhc zhcVar3 = this.G;
            if (zhcVar3 == null || (launchActivity = LaunchActivity.H1) == null) {
                return;
            }
            zhcVar3.updateAppUpdateViews(this.currentAccount, launchActivity.e0.size() == 1);
            return;
        }
        if (i == rt7.y4) {
            int currentPosition = this.c.getCurrentPosition();
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i3 = 0; i3 < size; i3++) {
                wpc wpcVar = (wpc) sparseArray.valueAt(i3);
                if (sparseArray.keyAt(i3) != currentPosition && wpcVar != null) {
                    wpcVar.a.clearViews();
                }
            }
            return;
        }
        if (i == rt7.l0) {
            n35[] n35VarArr = this.O;
            if (n35VarArr == null || (n35Var = n35VarArr[5]) == null) {
                return;
            }
            int i4 = this.currentAccount;
            TLRPC.User X1 = kh7.s1(i4).X1(Long.valueOf(nic.h(i4).e()));
            n35Var.c.g(X1, new pc0(0, X1));
            return;
        }
        if (i == rt7.U5) {
            g0();
        } else if (i == rt7.T3 || i == rt7.k5 || i == rt7.T5) {
            h0();
        }
    }

    public final void e0() {
        int themedColor = getThemedColor(lvb.a7);
        int themedColor2 = getThemedColor(lvb.d6);
        xpc xpcVar = this.c;
        this.W.a(mo2.f(xpcVar != null ? xpcVar.p(this.w ? 1 : 0) : 1.0f, themedColor, themedColor2));
        nn6 nn6Var = this.L;
        if (nn6Var != null) {
            nn6Var.invalidate();
        }
        hm0 hm0Var = this.K;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        d0();
        nn6 nn6Var2 = this.L;
        if (nn6Var2 != null) {
            nn6Var2.invalidate();
        }
        sn6 sn6Var = this.J;
        if (sn6Var != null) {
            sn6Var.invalidate();
        }
        n35[] n35VarArr = this.O;
        if (n35VarArr != null) {
            for (n35 n35Var : n35VarArr) {
                n35Var.g();
            }
        }
    }

    public final void f0() {
        if (Build.VERSION.SDK_INT < 31 || this.X == null || this.b == null) {
            return;
        }
        aic aicVar = this.H;
        int height = ((this.b.getHeight() - this.P) - ((aicVar == null || !aicVar.a()) ? 0 : pl.M(44.0f))) - pl.M(8.0f);
        int M = height - pl.M(56.0f);
        SparseArray sparseArray = this.a;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            e eVar = ((wpc) sparseArray.valueAt(i)).a;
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
        n35 n35Var;
        if (this.J == null || (n35Var = this.O[2]) == null) {
            return;
        }
        if (this.w) {
            n35Var.e(null, true, false);
            return;
        }
        boolean w = ix2.w();
        if (w) {
            kh7.f1().edit().putBoolean("askAboutContacts2", true).apply();
        }
        if (nic.h(this.currentAccount).V && !w && kh7.f1().getBoolean("askAboutContacts2", true)) {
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
    public final nv3 getEdgeToEdgeSupportMode() {
        return nv3.c;
    }

    @Override // ypc, org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        int currentPosition;
        xpc xpcVar;
        boolean F3 = getMessagesController().F3();
        boolean w = getMessagesController().w();
        Object[] objArr = F3 != this.w;
        Object[] objArr2 = w != this.x;
        if ((objArr == true || objArr2 == true) && !this.T) {
            if (objArr == true && this.fragmentView != null && (xpcVar = this.c) != null && (xpcVar.I || xpcVar.r())) {
                this.y = true;
                return;
            }
            this.w = F3;
            this.x = w;
            boolean[] zArr = this.E;
            if (objArr != false) {
                SparseArray sparseArray = this.a;
                wpc wpcVar = (wpc) sparseArray.get(0);
                wpc wpcVar2 = (wpc) sparseArray.get(1);
                sparseArray.remove(0);
                sparseArray.remove(1);
                if (wpcVar != null) {
                    sparseArray.put(1, wpcVar);
                }
                if (wpcVar2 != null) {
                    sparseArray.put(0, wpcVar2);
                }
                int i = this.d;
                if (i == 0) {
                    this.d = 1;
                } else if (i == 1) {
                    this.d = 0;
                }
                xpc xpcVar2 = this.c;
                if (xpcVar2 != null && this.fragmentView != null && ((currentPosition = xpcVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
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
        xpc xpcVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view == null || (xpcVar = this.c) == null) {
            for (int i = 0; i < zArr.length; i++) {
                if (zArr[i]) {
                    b0(i);
                    zArr[i] = false;
                }
            }
            return;
        }
        if (xpcVar.I || xpcVar.r() || this.c.getViewPages()[1] != null) {
            return;
        }
        int currentPosition = this.c.getCurrentPosition();
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                if (currentPosition != i2) {
                    b0(i2);
                    zArr[i2] = false;
                } else if (z) {
                    pl.e3(new ln6(this, (byte) 8));
                } else {
                    this.c.D(this.w ? 1 : 0);
                    u0(this.w ? 1 : 0, true);
                }
            }
        }
    }

    public final void j0() {
        xpc xpcVar = this.c;
        if (xpcVar == null || this.L == null) {
            return;
        }
        float a = 1.0f - p1f.a(Math.abs(3.0f - xpcVar.getPositionAnimated()), 0.0f, 1.0f);
        float T1 = (1.0f - ((1.0f - pl.T1(0.0f, 1.0f, pl.R0(this.P))) * a)) * this.F.e;
        this.L.setAlpha(T1);
        this.L.setTranslationY(a * pl.M(48.0f));
        this.L.setVisibility(T1 > 0.0f ? 0 : 8);
    }

    public final void k0(boolean z) {
        sn6 sn6Var = this.J;
        if (sn6Var != null) {
            sn6Var.j(this.O[1], this.w, z);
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
        int i = ak7.a0(this.currentAccount).L;
        if (i <= 0) {
            this.O[0].e(null, false, z);
        } else {
            this.O[0].e(ag6.E(i, ','), false, z);
        }
    }

    public final int n0(int i) {
        return i != 0 ? (i == 1 || i == 2) ? !this.w ? 1 : 0 : (i == 3 || i == 4) ? 2 : 3 : this.w ? 1 : 0;
    }

    public final /* synthetic */ void o0(int i, ny5 ny5Var) {
        if (this.currentAccount != i) {
            ny5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override // ypc, org.telegram.ui.ActionBar.e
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
        ofa ofaVar = new ofa(rt7.f(this.currentAccount), this);
        ofaVar.b(rt7.a2);
        ofaVar.b(rt7.Z1);
        ofaVar.b(rt7.b2);
        ofaVar.b(rt7.L4);
        ofaVar.b(2);
        ofaVar.b(rt7.l0);
        ofaVar.b(rt7.U5);
        ofaVar.b(rt7.T3);
        ofaVar.b(rt7.k5);
        ofaVar.b(rt7.T5);
        ofaVar.e(rt7.V4);
        ofaVar.e(rt7.W4);
        ofaVar.e(rt7.y4);
        this.S = ofaVar;
        h0();
        return super.onFragmentCreate();
    }

    @Override // ypc, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        u31.h(this.b);
        ofa ofaVar = this.S;
        if (ofaVar != null) {
            ofaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override // ypc, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ok5 ok5Var = this.U;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
    }

    @Override // ypc, org.telegram.ui.ActionBar.e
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
        if (this.U == null && qk5.r.c()) {
            pl.f3(new ln6(this, (byte) 9), 1500L);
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

    @Override // ypc, org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void p0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!nic.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!nic.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new dm6(num.intValue()));
        } else {
            if (nic.n()) {
                return;
            }
            showDialog(new u86(7, this.currentAccount, null, getParentActivity(), this));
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
        nic userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        rt7.f(this.currentAccount).k(rt7.T5, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (nic.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new nd6((byte) 1));
        ny5 K = ny5.K(this, view);
        byte b = 2;
        if (nic.c() < 4) {
            K.b(R.drawable.msg_addbot, ag6.M0(2131754477, null), new ln6(this, b), false);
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
                int i4 = lvb.i6;
                Drawable Y = lvb.Y(getThemedColor(i4), i, i);
                fwb M = jwb.M(i4);
                hvb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                jwb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = nic.h(intValue).f();
                pc0 pc0Var = new pc0((hvb) null);
                pc0Var.q(f);
                dl3 dl3Var = new dl3(this, getParentActivity(), z);
                linearLayout.addView(dl3Var, j0f.t(34, 34, 16, 12, 0, 0, 0));
                bf0 bf0Var = new bf0(getParentActivity());
                if (z != 0) {
                    bf0Var.setScaleX(0.833f);
                    bf0Var.setScaleY(0.833f);
                }
                bf0Var.setRoundRadius(pl.M(16.0f));
                bf0Var.getImageReceiver().d = intValue;
                bf0Var.g(f, pc0Var);
                dl3Var.addView(bf0Var, j0f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                jwb.X(textView, lvb.j5, getResourceProvider());
                textView.setText(bjc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, j0f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ie((Object) this, intValue, (Object) K, (byte) 9));
                K.r(linearLayout, j0f.o(rt7.G3, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -pl.M(4.0f));
        ShapeDrawable b0 = lvb.b0(pl.M(28.0f), getThemedColor(lvb.d6));
        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), lvb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        qk5.r.a();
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
        throw new UnsupportedOperationException("Method not decompiled: qn6.s0(android.view.View):boolean");
    }

    public final rl3 t0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        rl3 rl3Var = new rl3(bundle);
        this.N = rl3Var;
        rl3Var.K3 = new ap3(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new wpc(rl3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            n35[] n35VarArr = this.O;
            if (i2 >= n35VarArr.length) {
                return;
            }
            n35VarArr[i2].f(n0(i2) == i, z);
            i2++;
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            n35 n35Var = this.O[i];
            n35Var.K = max;
            n35Var.J = z;
            n35Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
