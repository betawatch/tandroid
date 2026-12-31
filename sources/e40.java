// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e40 extends sy0 implements ss7, js3 {
    public static e40 R2;
    public static final float[] S2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final u30 A1;
    public float A2;
    public final v30 B1;
    public int B2;
    public final j30 C1;
    public long C2;
    public final k30 D1;
    public long D2;
    public final v30 E1;
    public boolean E2;
    public final t7 F1;
    public float F2;
    public final mh2 G1;
    public final o1 G2;
    public c8 H1;
    public p30 H2;
    public final l30 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final b86 K1;
    public final r30 K2;
    public final w30 L1;
    public ValueAnimator L2;
    public final kpa M1;
    public int M2;
    public final t7 N1;
    public boolean N2;
    public final dsa O1;
    public int O2;
    public final x7 P1;
    public int P2;
    public boolean Q1;
    public int Q2;
    public final c8[] R1;
    public final TextView S1;
    public final t7 T1;
    public final c8 U1;
    public final c8 V1;
    public final c8 W1;
    public final c8 X1;
    public final ImageView Y1;
    public final vk8 Z1;
    public final h30 a2;
    public final wf0 b2;
    public final t7 c2;
    public final t7 d2;
    public boolean e2;
    public final View[] f2;
    public final ata g2;
    public long h2;
    public boolean i2;
    public boolean j2;
    public final View k1;
    public int k2;
    public final t30 l1;
    public int l2;
    public final View m1;
    public final boolean m2;
    public final View n1;
    public final boolean n2;
    public boolean o1;
    public bg7 o2;
    public boolean p1;
    public ArrayList p2;
    public final m30 q1;
    public z77 q2;
    public final l86 r1;
    public boolean r2;
    public final d40 s1;
    public int s2;
    public final LinearLayout t1;
    public String t2;
    public final TextView u1;
    public AnimatorSet u2;
    public final TextView v1;
    public int v2;
    public final h30 w1;
    public int w2;
    public final k61 x1;
    public final int x2;
    public final k61 y1;
    public final LaunchActivity y2;
    public final cy5 z1;
    public int z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e40(Activity activity, final wue wueVar) {
        super(1, wueVar, (Context) activity, true);
        int i;
        t6 t6Var;
        s8d b2;
        byte b = 1;
        c8[] c8VarArr = new c8[6];
        this.R1 = c8VarArr;
        View[] viewArr = new View[5];
        this.f2 = viewArr;
        this.j2 = true;
        this.k2 = -1;
        this.s2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.A2 = -1.0f;
        this.F2 = -1.0f;
        this.G2 = new o1(this, (byte) 5);
        this.K2 = new r30(this);
        this.n = true;
        D();
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null) {
            i = z77Var.K1;
            this.a = i;
        } else {
            i = zhf.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = ls3.q(i).k();
        ws7.f(this.a).b(this, ws7.h2);
        ws7.f(this.a).b(this, ws7.i2);
        ws7.f(this.a).b(this, ws7.j2);
        ws7.f(this.a).b(this, ws7.g2);
        ws7.f(this.a).b(this, ws7.a2);
        ws7.f(this.a).b(this, ws7.Z1);
        ws7.f(this.a).b(this, ws7.M0);
        ws7.f(this.a).b(this, ws7.N0);
        ws7.f(this.a).b(this, ws7.b4);
        ws7.e().b(this, ws7.S4);
        s30 s30Var = new s30(this, activity);
        this.b = s30Var;
        final byte b3 = 0;
        s30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        t30 t30Var = new t30(this, activity, wueVar, b3);
        this.l1 = t30Var;
        t30Var.setBackgroundColor(0);
        t30Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = ave.xj;
        bwe.l(t30Var, 1, i3, wueVar);
        bwe.l(t30Var, 3, ave.wj, wueVar);
        bwe.l(t30Var, 5, i3, wueVar);
        bwe.l(t30Var, 6, ave.yj, wueVar);
        t30Var.setOccupyStatusBar(true);
        t6 y = t30Var.y();
        y.setLayoutParams(g2i.e(-1, -1, ws7.D1));
        View view = new View(activity);
        this.k1 = view;
        bwe.h(ave.b5, wueVar, view);
        t30Var.addView(view, 0, g2i.e(-1, -1, ws7.D1));
        view.setAlpha(0.0f);
        t30Var.setAlpha(0.0f);
        t30Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.n1 = view3;
        bwe.h(ave.P5, wueVar, view3);
        h30 h30Var = new h30(this, activity, (byte) 2);
        this.w1 = h30Var;
        u30 u30Var = new u30(this, activity);
        this.A1 = u30Var;
        h30Var.addView(u30Var, g2i.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        v30 v30Var = new v30(this, activity, activity, b3);
        this.B1 = v30Var;
        h30Var.addView(v30Var, g2i.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        v30 v30Var2 = new v30(this, activity, activity, b);
        this.E1 = v30Var2;
        h30Var.addView(v30Var2, g2i.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        w30 w30Var = new w30(this, activity, wueVar);
        this.L1 = w30Var;
        w30Var.setLineWidth(4);
        w30Var.setDelegate(new jt2((Object) this, (byte) 7));
        w30Var.setReportChanges(true);
        h30Var.addView(w30Var, g2i.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        ata ataVar = new ata(new dn4(0.0f));
        bta btaVar = new bta();
        btaVar.b(750.0f);
        btaVar.a(1.0f);
        ataVar.m = btaVar;
        ataVar.b(new e30(this, b3));
        this.g2 = ataVar;
        b86 b86Var = new b86(activity);
        this.K1 = b86Var;
        b86Var.setVisibility(4);
        bwe.h(ave.Cj, wueVar, b86Var);
        b86Var.setProgressColor(ave.u0(ave.Ej, this.K0));
        h30Var.addView(b86Var, g2i.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        kpa kpaVar = new kpa(activity);
        this.M1 = kpaVar;
        kpaVar.setTextSize(12);
        kpaVar.l("0:00", false);
        int i4 = ave.Bj;
        bwe.W(kpaVar, i4, wueVar);
        kpaVar.setImportantForAccessibility(2);
        h30Var.addView(kpaVar, g2i.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        bwe.X(textView, i4, wueVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        h30Var.addView(textView, g2i.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, ave.u0(i4, this.K0), false, wueVar);
        this.N1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-pm.M(224.0f));
        t7Var.setContentDescription(rf6.M0(2131754800, null));
        t7Var.setDelegate(new r20(this, b3));
        dsa dsaVar = new dsa();
        this.O1 = dsaVar;
        t7Var.setIcon(dsaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), wueVar);
        this.P1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new s20(this, b3));
        c8VarArr[0] = t7Var.e(0, R.drawable.msg_speed_slow, rf6.M0(2131744684, null));
        c8VarArr[1] = t7Var.e(1, R.drawable.msg_speed_normal, rf6.M0(2131744685, null));
        c8VarArr[2] = t7Var.e(2, R.drawable.msg_speed_medium, rf6.M0(2131744686, null));
        c8VarArr[3] = t7Var.e(3, R.drawable.msg_speed_fast, rf6.M0(2131744688, null));
        c8VarArr[4] = t7Var.e(4, R.drawable.msg_speed_veryfast, rf6.M0(2131744682, null));
        c8VarArr[5] = t7Var.e(5, R.drawable.msg_speed_superfast, rf6.M0(2131744683, null));
        if (pm.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(pm.M(8.0f));
        t7Var.setAdditionalYOffset(-pm.M(400.0f));
        t7Var.setShowedFromBottom(true);
        h30Var.addView(t7Var, g2i.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new u0(this, wueVar, b));
        R0(false);
        h30 h30Var2 = new h30(this, activity, b3);
        h30Var.addView(h30Var2, g2i.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, wueVar);
        this.T1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-pm.M(166.0f));
        int i5 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i5, this.K0), 1, pm.M(18.0f));
        xve M = bwe.M(i5);
        t7Var2.setBackground(d0);
        bwe.j(t7Var2, d0, null, M, wueVar);
        h30Var2.addView(t7Var2, g2i.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: t20
            public final /* synthetic */ e40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b4 = b3;
                e40 e40Var = this.b;
                switch (b4) {
                    case 0:
                        e40Var.U0();
                        e40Var.T1.V(null, null);
                        break;
                    default:
                        l30 l30Var = e40Var.I1;
                        z77 z77Var2 = MediaController.x().y0;
                        if (z77Var2 != null) {
                            char c = 1;
                            wx5 J = wx5.J(e40Var.c, e40Var.K0, view4, true);
                            wx5 y0 = e40Var.y0(J, z77Var2);
                            byte b5 = 0;
                            if (!e40Var.D0()) {
                                J.l(R.drawable.msg_stories_save, rf6.M0(2131753870, null), new y20(J, y0, b5), !e40Var.r2);
                                if (!e40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, rf6.M0(2131750505, null), new z20(e40Var, J, b5), !e40Var.r2);
                            J.l(R.drawable.msg_shareout, rf6.M0(2131744982, null), new z20(e40Var, J, c == true ? 1 : 0), !e40Var.r2);
                            J.l(R.drawable.msg_message, rf6.M0(2131744865, null), new z20(e40Var, J, (byte) 2), z77Var2.j1() > 0);
                            if (e40Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                e40Var.H1 = c8Var;
                                c8Var.k(rf6.M0(2131743001, null), R.drawable.menu_video_chromecast, null);
                                e40Var.H1.setOnClickListener(new s(e40Var, J, (byte) 20));
                                pm.F2(l30Var);
                                e40Var.H1.addView(l30Var, 0, g2i.c(-1.0f, -1));
                                e40Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new z20(e40Var, J, (byte) 3), rf6.M0(2131746176, null), e40Var.D0(), true);
                            J.a0(pm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.U1 = t7Var2.e(3, R.drawable.player_new_repeatone, rf6.M0(2131745802, null));
        this.V1 = t7Var2.e(4, R.drawable.player_new_repeatall, rf6.M0(2131745805, null));
        t7Var2.a(-1).getLayoutParams().height = pm.M(4.0f);
        this.W1 = t7Var2.e(2, R.drawable.player_new_shuffle, rf6.M0(2131744845, null));
        t7Var2.a(-1).getLayoutParams().height = pm.M(4.0f);
        this.X1 = t7Var2.e(1, R.drawable.player_new_order, rf6.M0(2131745555, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new r20(this, b));
        int i6 = ave.Fj;
        int u0 = ave.u0(i6, this.K0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        j30 j30Var = new j30(this, activity, scaledTouchSlop);
        this.C1 = j30Var;
        viewArr[1] = j30Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        j30Var.setScaleType(scaleType);
        j30Var.f(R.raw.player_prev, 20, 20, null);
        j30Var.h(u0, "Triangle 3");
        j30Var.h(u0, "Triangle 4");
        j30Var.h(u0, "Rectangle 4");
        rq9 d02 = ave.d0(ave.u0(i5, this.K0), 1, pm.M(22.0f));
        xve M2 = bwe.M(i5);
        j30Var.setBackground(d02);
        bwe.j(j30Var, d02, null, M2, wueVar);
        h30Var2.addView(j30Var, g2i.e(48, 48, 51));
        j30Var.setContentDescription(rf6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        vk8 vk8Var = new vk8(28);
        this.Z1 = vk8Var;
        imageView.setImageDrawable(vk8Var);
        vk8Var.a(!MediaController.x().G(), false);
        bwe.s(imageView, i6, wueVar, PorterDuff.Mode.MULTIPLY);
        rq9 d03 = ave.d0(ave.u0(i5, this.K0), 1, pm.M(24.0f));
        xve M3 = bwe.M(i5);
        imageView.setBackground(d03);
        bwe.j(imageView, d03, null, M3, wueVar);
        h30Var2.addView(imageView, g2i.e(48, 48, 51));
        imageView.setOnClickListener(new u20((byte) 0));
        k30 k30Var = new k30(this, activity, scaledTouchSlop);
        this.D1 = k30Var;
        viewArr[3] = k30Var;
        k30Var.setScaleType(scaleType);
        k30Var.f(R.raw.player_prev, 20, 20, null);
        k30Var.h(u0, "Triangle 3");
        k30Var.h(u0, "Triangle 4");
        k30Var.h(u0, "Rectangle 4");
        k30Var.setRotation(180.0f);
        rq9 d04 = ave.d0(ave.u0(i5, this.K0), 1, pm.M(22.0f));
        xve M4 = bwe.M(i5);
        k30Var.setBackground(d04);
        bwe.j(k30Var, d04, null, M4, wueVar);
        h30Var2.addView(k30Var, g2i.e(48, 48, 51));
        k30Var.setContentDescription(rf6.M0(2131747786, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, wueVar);
        this.F1 = t7Var3;
        viewArr[4] = t7Var3;
        mh2 mh2Var = new mh2(activity, R.drawable.ic_ab_other, wueVar);
        this.G1 = mh2Var;
        t7Var3.setIcon(mh2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-pm.M(197.0f));
        final byte b4 = 1;
        rq9 d05 = ave.d0(ave.u0(i5, this.K0), 1, pm.M(18.0f));
        xve M5 = bwe.M(i5);
        t7Var3.setBackground(d05);
        bwe.j(t7Var3, d05, null, M5, wueVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: t20
            public final /* synthetic */ e40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b42 = b4;
                e40 e40Var = this.b;
                switch (b42) {
                    case 0:
                        e40Var.U0();
                        e40Var.T1.V(null, null);
                        break;
                    default:
                        l30 l30Var = e40Var.I1;
                        z77 z77Var2 = MediaController.x().y0;
                        if (z77Var2 != null) {
                            char c = 1;
                            wx5 J = wx5.J(e40Var.c, e40Var.K0, view4, true);
                            wx5 y0 = e40Var.y0(J, z77Var2);
                            byte b5 = 0;
                            if (!e40Var.D0()) {
                                J.l(R.drawable.msg_stories_save, rf6.M0(2131753870, null), new y20(J, y0, b5), !e40Var.r2);
                                if (!e40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, rf6.M0(2131750505, null), new z20(e40Var, J, b5), !e40Var.r2);
                            J.l(R.drawable.msg_shareout, rf6.M0(2131744982, null), new z20(e40Var, J, c == true ? 1 : 0), !e40Var.r2);
                            J.l(R.drawable.msg_message, rf6.M0(2131744865, null), new z20(e40Var, J, (byte) 2), z77Var2.j1() > 0);
                            if (e40Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                e40Var.H1 = c8Var;
                                c8Var.k(rf6.M0(2131743001, null), R.drawable.menu_video_chromecast, null);
                                e40Var.H1.setOnClickListener(new s(e40Var, J, (byte) 20));
                                pm.F2(l30Var);
                                e40Var.H1.addView(l30Var, 0, g2i.c(-1.0f, -1));
                                e40Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new z20(e40Var, J, (byte) 3), rf6.M0(2131746176, null), e40Var.D0(), true);
                            J.a0(pm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        h30Var2.addView(t7Var3, g2i.e(48, 48, 51));
        l30 l30Var = new l30(this, activity, (byte) 0);
        this.I1 = l30Var;
        this.J1 = true;
        try {
            l30Var.setRouteSelector(ke1.c(activity).a());
        } catch (Exception e) {
            qe4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        mh2 mh2Var2 = this.G1;
        if (mh2Var2 != null) {
            mh2Var2.a(up.x());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new r20(this, (byte) 2));
        this.F1.setContentDescription(rf6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, g2i.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        bwe.s(imageView2, ave.Q5, wueVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, g2i.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i8 = ave.R5;
        bwe.X(textView2, i8, wueVar);
        textView2.setGravity(17);
        textView2.setText(rf6.M0(2131747779, null));
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
        linearLayout.addView(textView2, g2i.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        bwe.X(textView3, i8, wueVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
        linearLayout.addView(textView3, g2i.t(-2, -2, 17, 0, 6, 0, 0));
        m30 m30Var = new m30(this, activity);
        this.q1 = m30Var;
        m30Var.setClipToPadding(false);
        getContext();
        l86 l86Var = new l86(1, false);
        this.r1 = l86Var;
        m30Var.setLayoutManager(l86Var);
        m30Var.setHorizontalScrollBarEnabled(false);
        m30Var.setVerticalScrollBarEnabled(false);
        this.b.addView(m30Var, g2i.e(-1, -1, 51));
        d40 d40Var = new d40(this, activity);
        this.s1 = d40Var;
        m30Var.setAdapter(d40Var);
        bwe.l(m30Var, 21, ave.u5, wueVar);
        m30Var.setOnItemClickListener(new n5((byte) 1));
        m30Var.setOnItemLongClickListener(new r20(this, (byte) 3));
        m30Var.setOnScrollListener(new x(this, (byte) 6));
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        this.x1 = k61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b5 = 0;
        spannableStringBuilder.setSpan(new fn2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) rf6.M0(2131753878, null));
        k61Var.setText(spannableStringBuilder);
        k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: g30
            public final /* synthetic */ e40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b6 = b5;
                wue wueVar2 = wueVar;
                e40 e40Var = this.b;
                switch (b6) {
                    case 0:
                        z77 z77Var2 = MediaController.x().y0;
                        if (z77Var2 != null && e40Var.y2 != null) {
                            e40Var.H0(z77Var2, true, new ud((byte) 10), false);
                            e40Var.K0(true);
                            os2.v(null, 2131753866, new j41((FrameLayout) e40Var.b, wueVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        z77 z77Var3 = MediaController.x().y0;
                        if (z77Var3 != null && e40Var.y2 != null) {
                            e40Var.H0(z77Var3, false, new ud((byte) 10), false);
                            e40Var.K0(false);
                            os2.v(null, 2131753865, new j41((FrameLayout) e40Var.b, wueVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(k61Var, g2i.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b6 = 1;
        k61 k61Var2 = new k61(wueVar, activity, true);
        k61Var2.setRoundRadius(24);
        k61Var2.e();
        this.y1 = k61Var2;
        k61Var2.setText(rf6.M0(2131753871, null));
        k61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: g30
            public final /* synthetic */ e40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b62 = b6;
                wue wueVar2 = wueVar;
                e40 e40Var = this.b;
                switch (b62) {
                    case 0:
                        z77 z77Var2 = MediaController.x().y0;
                        if (z77Var2 != null && e40Var.y2 != null) {
                            e40Var.H0(z77Var2, true, new ud((byte) 10), false);
                            e40Var.K0(true);
                            os2.v(null, 2131753866, new j41((FrameLayout) e40Var.b, wueVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        z77 z77Var3 = MediaController.x().y0;
                        if (z77Var3 != null && e40Var.y2 != null) {
                            e40Var.H0(z77Var3, false, new ud((byte) 10), false);
                            e40Var.K0(false);
                            os2.v(null, 2131753865, new j41((FrameLayout) e40Var.b, wueVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(k61Var2, g2i.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        bg7 bg7Var = MediaController.x().U0;
        this.o2 = bg7Var;
        boolean z = bg7Var != null;
        this.m2 = z;
        this.l1.q0 = z;
        this.n2 = D0();
        this.p2 = MediaController.x().V0;
        if (D0()) {
            t6Var = y;
            this.c2 = t6Var.a(8, R.drawable.msg_add);
        } else {
            t6Var = y;
        }
        t7 a = t6Var.a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new n30(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(rf6.M0(2131745365, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(rf6.M0(2131745365, null));
        int i9 = ave.xj;
        bwe.X(searchField, i9, wueVar);
        bwe.D(searchField, ave.Bj, wueVar);
        bwe.l(searchField, 30, i9, wueVar);
        if (z) {
            m30Var.z1();
            o0(ave.u0(ave.U6, wueVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            r30 r30Var = this.K2;
            t30 t30Var2 = this.l1;
            Float valueOf = Float.valueOf(0.0f);
            r30Var.getClass();
            r30Var.a(t30Var2, valueOf);
        }
        boolean z2 = this.p2.size() > 1;
        d40Var.h = z2;
        if (z2) {
            m30Var.setVisibility(0);
            m30Var.setTranslationY(0.0f);
        } else {
            m30Var.setVisibility(8);
            m30Var.setTranslationY(pm.q.y);
        }
        d40Var.f();
        this.l1.setTitle(rf6.M0(2131753905, null));
        bg7 bg7Var2 = this.o2;
        if (bg7Var2 != null) {
            long j = bg7Var2.b;
            long e2 = zhf.h(this.a).e();
            t30 t30Var3 = this.l1;
            if (j == e2) {
                t30Var3.setTitle(rf6.M0(2131746174, null));
            } else {
                t30Var3.setTitle(rf6.a0(null, null, 2131746175, nth.s(this.o2.b)));
            }
        } else if (z77Var != null && MediaController.x().G0 == null) {
            long E0 = z77.E0(z77Var.k);
            boolean B = nth.B(E0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat c1 = gg7.w1(i10).c1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (c1 != null && (b2 = gg7.w1(this.a).b2(Long.valueOf(c1.user_id))) != null) {
                    this.l1.setTitle(uv2.m(0, b2.first_name, b2.last_name));
                }
            } else if (E0 == zhf.h(i10).e()) {
                long X1 = z77Var.X1();
                t30 t30Var4 = this.l1;
                if (X1 == 2666000) {
                    t30Var4.setTitle(rf6.M0(2131754205, null));
                } else {
                    t30Var4.setTitle(rf6.M0(2131745430, null));
                }
            } else {
                boolean D = nth.D(E0);
                int i11 = this.a;
                if (D) {
                    s8d b22 = gg7.w1(i11).b2(Long.valueOf(E0));
                    if (b22 != null) {
                        this.l1.setTitle(uv2.m(0, b22.first_name, b22.last_name));
                    }
                } else {
                    iqb O0 = gg7.w1(i11).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        this.l1.setTitle(O0.title);
                    }
                }
            }
        }
        if (D0()) {
            k61Var.setVisibility(8);
            k61Var2.setVisibility(8);
            cy5 cy5Var = new cy5(new o30(this, (byte) 0));
            this.z1 = cy5Var;
            cy5Var.h(m30Var);
        }
        this.b.addView(this.w1, g2i.e(-1, ((D0() || this.r2) ? 0 : 52) + ws7.I2, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, pm.i1(), 83));
        ((FrameLayout.LayoutParams) this.w1.getLayoutParams()).height = pm.M(((D0() || this.r2) ? 0 : 52) + ws7.I2);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = pm.M(ws7.I2 + ((D0() || this.r2) ? 0 : 52));
        this.b.addView(this.m1, g2i.c(3.0f, -1));
        this.b.addView(this.l1);
        h30 h30Var3 = new h30(this, activity, (byte) 1);
        this.a2 = h30Var3;
        h30Var3.setAlpha(0.0f);
        h30Var3.setVisibility(4);
        this.c.addView(h30Var3);
        wf0 wf0Var = new wf0(activity);
        this.b2 = wf0Var;
        wf0Var.setAspectFit(true);
        wf0Var.setRoundRadius(pm.M(8.0f));
        wf0Var.setScaleX(0.9f);
        wf0Var.setScaleY(0.9f);
        h30Var3.addView(wf0Var, g2i.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        W0(false);
        T0();
        if (this.p1 && d40Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        P0();
    }

    public static boolean A0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static tq5 C0(z77 z77Var) {
        TLRPC.Document I0 = z77Var.I0();
        TLRPC.PhotoSize y = I0 != null ? le4.y(I0.thumbs, 360, false, null, false) : null;
        if (!(y instanceof TLRPC.TL_photoSize) && !(y instanceof TLRPC.TL_photoSizeProgressive)) {
            y = null;
        }
        if (y != null) {
            return tq5.d(y, I0);
        }
        String v0 = z77Var.v0(true);
        if (v0 != null) {
            return tq5.g(v0);
        }
        return null;
    }

    public final void B0(z77 z77Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = zhf.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle l = of4.l(3, "onlySelect", "dialogsType", true);
        l.putBoolean("canSelectTopics", true);
        jl3 jl3Var = new jl3(l);
        if (z77Var.j1() >= 0) {
            t = zo6.t(z77Var);
            tL_document = null;
        } else {
            if (!(z77Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) z77Var.I0();
            t = null;
        }
        jl3Var.H2 = new zu((Object) this, (Object) t, (Object) tL_document, (Object) z77Var, (byte) 1);
        launchActivity.u0(jl3Var);
        dismiss();
    }

    public final boolean D0() {
        bg7 bg7Var = this.o2;
        return bg7Var != null && bg7Var.b == zhf.h(this.a).e();
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        z77 z77Var = MediaController.x().y0;
        if (z77Var == null || (launchActivity = this.y2) == null) {
            return;
        }
        if (i == 1) {
            B0(z77Var);
            return;
        }
        if (i == 2) {
            L0(z77Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                F0(z77Var);
                return;
            }
            if (i == 6) {
                uh2.a0().m0(MediaController.x().v());
                this.I1.performClick();
                return;
            } else {
                if (i == 7) {
                    H0(z77Var, false, new v20(this, z77Var, b), false);
                    return;
                }
                if (i == 8) {
                    u5a u5aVar = new u5a(getContext(), true, null, new x20(this, b), null);
                    u5aVar.b2 = true;
                    u5aVar.T1 = false;
                    u5aVar.i2.O(true);
                    u5aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = zhf.w0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.P0(i3);
        }
        Bundle bundle = new Bundle();
        long E0 = z77.E0(z77Var.k);
        if (nth.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (nth.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", z77Var.j1());
        ws7.f(this.a).k(ws7.s, new Object[0]);
        launchActivity.v0(new wu1(bundle), false, false);
        dismiss();
    }

    public final void F0(z77 z77Var) {
        if (Build.VERSION.SDK_INT <= 28 || n21.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = le4.D(z77Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = z77Var.W0();
        }
        String str = D;
        String str2 = z77Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !vp1.u(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            le4.I(this.a);
            str2 = le4.P(z77Var.k, false, true).toString();
        }
        String str3 = z77Var.I0() != null ? z77Var.I0().mime_type : "";
        MediaController.b0(str2, this.y2, 3, str, str3, new x20(this, b));
    }

    public final void H0(z77 z77Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = z77Var.I0();
        if (I0 == null) {
            return;
        }
        long j = I0.id;
        yxd yxdVar = new yxd();
        yxdVar.unsave = !z;
        d1c d1cVar = new d1c((byte) 0);
        yxdVar.id = d1cVar;
        d1cVar.id = j;
        d1cVar.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        d1cVar.file_reference = bArr;
        if (bArr == null) {
            d1cVar.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(yxdVar, new b30(this, z2, z77Var, z, runnable, j, I0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I0(boolean z) {
        z77 z77Var = MediaController.x().y0;
        boolean z2 = false;
        if (z77Var != null) {
            if (z) {
                m30 m30Var = this.q1;
                int childCount = m30Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = m30Var.getChildAt(i);
                    if (!(childAt instanceof f40) || ((f40) childAt).getMessageObject() != z77Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.p2.indexOf(z77Var);
            if (this.n2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = oia.K0;
                z2 = true;
                l86 l86Var = this.r1;
                if (z3) {
                    l86Var.m0(indexOf);
                    return true;
                }
                l86Var.m0(this.p2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void J0(c8 c8Var, boolean z) {
        if (z) {
            int i = ave.Gj;
            c8Var.setTextColor(ave.u0(i, this.K0));
            c8Var.setIconColor(ave.u0(i, this.K0));
        } else {
            int i2 = ave.y8;
            c8Var.setTextColor(ave.u0(i2, this.K0));
            c8Var.setIconColor(ave.u0(i2, this.K0));
        }
    }

    @Override // sy0
    public final int K() {
        h30 h30Var = this.w1;
        if (h30Var == null) {
            return 0;
        }
        if (this.p2.size() <= 1) {
            return h30Var.getMeasuredHeight() + this.u0;
        }
        int M = pm.M(13.0f);
        int translationY = (int) (this.q1.getTranslationY() + ((this.s2 - this.u0) - M));
        if (this.u0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = pm.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.u0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + pm.m);
    }

    public final void K0(final boolean z) {
        boolean D0 = D0();
        k61 k61Var = this.y1;
        k61 k61Var2 = this.x1;
        if (D0 || this.r2) {
            k61Var2.setVisibility(8);
            k61Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        k61Var2.setVisibility(0);
        k61Var.setVisibility(0);
        ViewPropertyAnimator duration = k61Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        t43 t43Var = t43.h;
        duration.setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: w20
            public final /* synthetic */ e40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                e40 e40Var = this.b;
                switch (b2) {
                    case 0:
                        e40Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        e40Var.y1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        k61Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: w20
            public final /* synthetic */ e40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                e40 e40Var = this.b;
                switch (b22) {
                    case 0:
                        e40Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        e40Var.y1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r1.exists() == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(z77 z77Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(z77Var.k.attachPath)) {
                file = new File(z77Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                le4.I(this.a);
                file = le4.P(z77Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.y2);
                alertDialog$Builder.a.V = rf6.M0(R.string.AppName, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                alertDialog$Builder.a.X = rf6.M0(2131746749, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(z77Var.y1());
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    Context context = org.telegram.messenger.a.b;
                    org.telegram.messenger.a.d();
                    intent.putExtra("android.intent.extra.STREAM", FileProvider.c(context, "org.telegram.messenger.beta.provider", file));
                    intent.setFlags(1);
                } catch (Exception unused) {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                }
            } else {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
            }
            this.y2.startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744982, null)), 500);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void M0(boolean z, boolean z2) {
        byte b = 1;
        wf0 wf0Var = this.b2;
        h30 h30Var = this.a2;
        if (z) {
            if (h30Var.getVisibility() == 0 || this.e2) {
                return;
            }
            h30Var.setTag(1);
            u30 u30Var = this.A1;
            wf0Var.setImageBitmap(u30Var.a[u30Var.b ? 1 : 0].getImageReceiver().m());
            this.e2 = true;
            ny9.d(new s20(this, b));
            h30Var.setVisibility(0);
            h30Var.animate().alpha(1.0f).setDuration(180L).setListener(new q30(this, (byte) 0)).start();
            wf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (h30Var.getVisibility() != 0) {
            return;
        }
        h30Var.setTag(null);
        if (z2) {
            this.e2 = true;
            h30Var.animate().alpha(0.0f).setDuration(180L).setListener(new q30(this, b)).start();
            wf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            h30Var.setAlpha(0.0f);
            h30Var.setVisibility(4);
            wf0Var.setImageBitmap(null);
            wf0Var.setScaleX(0.9f);
            wf0Var.setScaleY(0.9f);
        }
    }

    @Override // sy0
    public final ArrayList N() {
        ArrayList arrayList = new ArrayList();
        q20 q20Var = new q20(this, (byte) 0);
        int i = ave.xj;
        t30 t30Var = this.l1;
        arrayList.add(new dwe(t30Var, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.Bj;
        arrayList.add(new dwe(t30Var, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (cwe) null, ave.b5));
        arrayList.add(new dwe(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.Ej));
        int i3 = ave.q7;
        t7 t7Var = this.N1;
        arrayList.add(new dwe(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.r7));
        int i4 = ave.Fj;
        t7 t7Var2 = this.T1;
        arrayList.add(new dwe(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, i4));
        arrayList.add(new dwe(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.Gj));
        int i5 = ave.y8;
        arrayList.add(new dwe(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, i5));
        int i6 = ave.A8;
        arrayList.add(new dwe(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, i6));
        t7 t7Var3 = this.F1;
        arrayList.add(new dwe(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, i4));
        arrayList.add(new dwe(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, i5));
        arrayList.add(new dwe(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, i6));
        j30 j30Var = this.C1;
        arrayList.add(new dwe(j30Var, new a79[]{j30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new dwe(j30Var, new a79[]{j30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new dwe(j30Var, new a79[]{j30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = ave.c6;
        arrayList.add(new dwe(j30Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i7));
        arrayList.add(new dwe(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i7));
        k30 k30Var = this.D1;
        arrayList.add(new dwe(k30Var, new a79[]{k30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new dwe(k30Var, new a79[]{k30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new dwe(k30Var, new a79[]{k30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new dwe(k30Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i7));
        int i8 = ave.R5;
        arrayList.add(new dwe(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i8));
        arrayList.add(new dwe(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i8));
        arrayList.add(new dwe(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b6));
        v30 v30Var = this.B1;
        arrayList.add(new dwe(v30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(v30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        v30 v30Var2 = this.E1;
        arrayList.add(new dwe(v30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(v30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.rj));
        return arrayList;
    }

    public final void N0(f40 f40Var, z77 z77Var) {
        byte b = 1;
        wx5 J = wx5.J(this.c, this.K0, f40Var, true);
        byte b2 = 3;
        if (D0()) {
            J.l(R.drawable.msg_forward, rf6.M0(2131750505, null), new a30(this, J, z77Var, b2), !this.r2);
            J.l(R.drawable.msg_shareout, rf6.M0(2131744982, null), new a30(this, J, z77Var, (byte) 4), !this.r2);
            J.b(R.drawable.msg_delete, rf6.M0(2131751521, null), new a30(this, z77Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, rf6.M0(2131753870, null), new y20(J, y0(J, z77Var), b), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, rf6.M0(2131750505, null), new a30(this, J, z77Var, (byte) 6), !this.r2);
            J.l(R.drawable.msg_share, rf6.M0(2131744982, null), new a30(this, J, z77Var, (byte) 7), !this.r2);
            J.l(R.drawable.msg_view_file, rf6.M0(2131744865, null), new v20(this, z77Var, b), z77Var.j1() > 0);
        }
        J.Y(rf6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void O0() {
        if (this.z2 == 1) {
            this.C2 = System.currentTimeMillis();
            this.A2 = MediaController.x().y0.b0;
            o1 o1Var = this.G2;
            pm.r(o1Var);
            pm.h3(o1Var);
        }
    }

    @Override // sy0
    public final boolean P(float f, float f2) {
        FrameLayout frameLayout = this.H;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.H.getChildAt(0);
            if (f2 >= childAt.getY() + this.H.getY()) {
                if (f2 <= childAt.getY() + this.H.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.H.getX()) {
                        if (f <= childAt.getX() + this.H.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        int top = this.b.getTop();
        Drawable drawable = this.t0;
        return f2 < ((float) (top + (drawable != null ? drawable.getBounds().top : 0))) || f < ((float) this.b.getLeft()) || f > ((float) this.b.getRight());
    }

    public final void P0() {
        LinearLayout linearLayout = this.t1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.w1.getVisibility() == 0 ? pm.M(150.0f) : -pm.M(30.0f))) / 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0() {
        Integer num;
        int h;
        float min;
        AnimatorSet animatorSet;
        boolean z;
        m30 m30Var = this.q1;
        if (m30Var.getChildCount() <= 0) {
            int paddingTop = m30Var.getPaddingTop();
            this.s2 = paddingTop;
            m30Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = m30Var.getChildAt(0);
        bb9 bb9Var = (bb9) m30Var.J(childAt);
        int top = childAt instanceof f40 ? childAt.getTop() : childAt.getBottom();
        int M = pm.M(7.0f);
        if (top < pm.M(7.0f) || bb9Var == null || bb9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= pm.M(12.0f);
        t30 t30Var = this.l1;
        Object tag = t30Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                t30Var.setTag(num);
                animatorSet = this.u2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.u2 = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.u2 = animatorSet2;
                z = this.m2;
                byte b = 2;
                View view = this.m1;
                if (z) {
                    Property property = View.ALPHA;
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(t30Var, (Property<t30, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t30Var, this.K2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.u2.setDuration(320L);
                this.u2.setInterpolator(t43.h);
                this.u2.addListener(new q30(this, b));
                this.u2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) m30Var.getLayoutParams();
            h = vp1.h(11.0f, layoutParams.topMargin - pm.m, top);
            if (this.s2 != h) {
                this.s2 = h;
                m30Var.setTopGlowOffset((h - layoutParams.topMargin) - pm.m);
                this.b.invalidate();
            }
            int M2 = pm.M(13.0f);
            min = this.u0 + ((int) (m30Var.getTranslationY() + ((this.s2 - this.u0) - M2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.u0) / (pm.M(4.0f) + M2)) : 1.0f;
            this.F2 = min;
            if (min <= 0.5f && en2.h(ave.u0(ave.b5, this.K0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.E2) {
                this.E2 = z2;
                pm.q3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            t30Var.setTag(num);
            animatorSet = this.u2;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.u2 = animatorSet22;
            z = this.m2;
            byte b2 = 2;
            View view2 = this.m1;
            if (z) {
            }
            this.u2.setDuration(320L);
            this.u2.setInterpolator(t43.h);
            this.u2.addListener(new q30(this, b2));
            this.u2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) m30Var.getLayoutParams();
        h = vp1.h(11.0f, layoutParams2.topMargin - pm.m, top);
        if (this.s2 != h) {
        }
        int M22 = pm.M(13.0f);
        if (this.u0 + ((int) (m30Var.getTranslationY() + ((this.s2 - this.u0) - M22))) < a.getCurrentActionBarHeight()) {
        }
        this.F2 = min;
        if (min <= 0.5f) {
            z2 = true;
        }
        if (z2 == this.E2) {
        }
    }

    public final void R0(boolean z) {
        if (this.N1 == null) {
            return;
        }
        float f = MediaController.x().u0;
        this.O1.b(z, f);
        this.P1.e(z, f);
        updateColors();
        boolean z2 = this.Q1;
        int i = 0;
        this.Q1 = false;
        while (true) {
            c8[] c8VarArr = this.R1;
            if (i >= c8VarArr.length) {
                return;
            }
            if (z2 || !A0(f, S2[i])) {
                c8 c8Var = c8VarArr[i];
                int i2 = ave.y8;
                c8Var.d(ave.u0(i2, this.K0), ave.u0(i2, this.K0));
            } else {
                c8 c8Var2 = c8VarArr[i];
                int i3 = ave.zi;
                c8Var2.d(ave.u0(i3, this.K0), ave.u0(i3, this.K0));
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (org.telegram.messenger.MediaController.x().G() == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S0(z77 z77Var, boolean z) {
        boolean z2;
        float f;
        int i;
        w30 w30Var = this.L1;
        if (w30Var != null) {
            if (w30Var.x) {
                i = (int) (z77Var.P0() * w30Var.getProgress());
            } else {
                if (this.A2 >= 0.0f) {
                    int i2 = this.z2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        w30Var.e(z, z77Var.b0);
                    } else {
                        w30Var.e(z, this.A2);
                    }
                    f = 1.0f;
                    if (!this.i2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                            if (MediaController.x().p0) {
                                f = le4.I(this.a).v(this.t2, z77Var.b0);
                            }
                            this.h2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        ata ataVar = this.g2;
                        ataVar.m.i = f * 1000.0f;
                        ataVar.h();
                    }
                    if (z2) {
                        i = z77Var.i0;
                    } else {
                        i = (int) (z77Var.P0() * w30Var.getProgress());
                        z77Var.i0 = i;
                    }
                }
                z2 = false;
                if (z2) {
                }
                f = 1.0f;
                if (!this.i2) {
                }
                if (f != -1.0f) {
                }
                if (z2) {
                }
            }
            if (this.v2 != i) {
                this.v2 = i;
                this.M1.l(pm.h0(i, false, false), false);
            }
            w30Var.g(z77Var);
        }
    }

    public final void T0() {
        int i = oia.O0;
        t7 t7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = ave.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(ave.u0(i2, this.K0));
                ave.G1(t7Var.getBackground(), ave.u0(i2, this.K0) & 436207615, true);
                t7Var.setContentDescription(rf6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (oia.J0) {
            if (i == 0) {
                t7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                t7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!oia.K0) {
            t7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            t7Var.setIcon(R.drawable.player_new_order);
        } else {
            t7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !oia.J0 && !oia.K0) {
            int i3 = ave.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(ave.u0(i3, this.K0));
            ave.G1(t7Var.getBackground(), ave.u0(ave.c6, this.K0), true);
            t7Var.setContentDescription(rf6.M0(2131754781, null));
            return;
        }
        int i4 = ave.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(ave.u0(i4, this.K0));
        ave.G1(t7Var.getBackground(), ave.u0(i4, this.K0) & 436207615, true);
        if (i != 0) {
            t7Var.setContentDescription(rf6.M0(2131754782, null));
        } else if (oia.J0) {
            t7Var.setContentDescription(rf6.M0(2131744845, null));
        } else {
            t7Var.setContentDescription(rf6.M0(2131745555, null));
        }
    }

    public final void U0() {
        J0(this.W1, oia.J0);
        J0(this.X1, oia.K0);
        J0(this.V1, oia.O0 == 1);
        J0(this.U1, oia.O0 == 2);
    }

    public final void V0() {
        int u0 = ave.u0(this.m2 ? ave.U6 : ave.b5, this.K0);
        if (u0 != this.M2) {
            this.M2 = u0;
            o0(u0);
        }
        int u02 = ave.u0(ave.Fj, this.K0);
        j30 j30Var = this.C1;
        if (j30Var != null) {
            j30Var.h(u02, "Triangle 3");
            j30Var.h(u02, "Triangle 4");
            j30Var.h(u02, "Rectangle 4");
        }
        k30 k30Var = this.D1;
        if (k30Var != null) {
            k30Var.h(u02, "Triangle 3");
            k30Var.h(u02, "Triangle 4");
            k30Var.h(u02, "Rectangle 4");
        }
        w30 w30Var = this.L1;
        if (w30Var != null) {
            w30Var.setOuterColor(ave.u0(ave.Ej, this.K0));
        }
        boolean z = false;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            float f = MediaController.x().u0;
            int u03 = ave.u0(!A0(f, 1.0f) ? ave.zi : ave.r7, this.K0);
            dsa dsaVar = this.O1;
            if (dsaVar != null) {
                dsaVar.a.u(u03);
                Paint paint = dsaVar.b;
                if (paint != null) {
                    paint.setColor(u03);
                }
            }
            ave.G1(t7Var.getBackground(), u03 & 436207615, true);
            int i = 0;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i] != null) {
                    int u04 = ave.u0(A0(f, S2[i]) ? ave.zi : ave.y8, this.K0);
                    c8VarArr[i].d(u04, u04);
                }
                i++;
            }
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            l30 l30Var = this.I1;
            if (l30Var != null && l30Var.b()) {
                z = true;
            }
            int u05 = ave.u0(ave.y8, this.K0);
            int u06 = ave.u0(ave.z8, this.K0);
            int i2 = ave.xi;
            c8Var.f(u05, u06, ave.u0(i2, this.K0), z);
            this.H1.setSelectorColor((l30Var == null || !l30Var.b()) ? ave.u0(ave.c6, this.K0) : ave.q1(0.1f, ave.u0(i2, this.K0)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
    
        if (r2.exists() == false) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(boolean z) {
        File file;
        wf0 wf0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        u30 u30Var;
        z77 z77Var = MediaController.x().y0;
        if (z77Var == null) {
            if (!z) {
                this.q2 = null;
                return;
            }
        } else if (z77Var.W3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = z77Var == this.q2;
            this.q2 = z77Var;
            long j = z77Var.T;
            t7 t7Var = this.F1;
            if (j != 0 || z77Var.j1() <= -2000000000) {
                t7Var.setVisibility(4);
            } else {
                t7Var.setVisibility(0);
            }
            long E0 = z77.E0(z77Var.k);
            long j2 = z77Var.I0() != null ? z77Var.I0().id : 0L;
            boolean z3 = (E0 < 0 && gg7.w1(this.a).I2(E0)) || gg7.w1(this.a).I2(z77.E0(z77Var.k)) || z77Var.k.noforwards;
            if (z3 != this.r2) {
                this.r2 = z3;
                h30 h30Var = this.w1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) h30Var.getLayoutParams();
                layoutParams.height = pm.M(((z3 || D0()) ? 0 : 52) + ws7.I2);
                h30Var.setLayoutParams(layoutParams);
                View view = this.n1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = pm.M(ws7.I2 + ((D0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                t7Var.u(1);
                t7Var.u(2);
                t7Var.u(5);
                t7Var.u(6);
                t7Var.setAdditionalYOffset(-pm.M(16.0f));
            } else {
                t7Var.T(1);
                t7Var.T(2);
                t7Var.T(5);
                t7Var.setAdditionalYOffset(-pm.M(197.0f));
            }
            String str2 = z77Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(z77Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                le4.I(this.a);
                file = le4.P(z77Var.k, false, true);
            }
            Object[] objArr2 = oia.v0 && ((int) z77.E0(z77Var.k)) != 0 && z77Var.W3();
            boolean exists = file.exists();
            ImageView imageView2 = this.Y1;
            w30 w30Var = this.L1;
            b86 b86Var = this.K1;
            if (exists || objArr2 == true) {
                ls3.q(this.a).v(this);
                b86Var.setVisibility(4);
                w30Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String W0 = z77Var.W0();
                ls3.q(this.a).a(W0, null, this);
                Float s = sq5.z().s(W0);
                b86Var.a(false, s != null ? s.floatValue() : 0.0f);
                b86Var.setVisibility(0);
                w30Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            S0(z77Var, !z2);
            u30 u30Var2 = this.A1;
            wf0 wf0Var2 = !z2 ? u30Var2.a[!u30Var2.b ? 1 : 0] : u30Var2.a[u30Var2.b ? 1 : 0];
            c20 c20Var = MediaController.x().H0;
            if (!z2) {
                AnimatorSet animatorSet = u30Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                u30Var2.c = new AnimatorSet();
                boolean z4 = u30Var2.b;
                boolean z5 = !z4;
                u30Var2.b = z5;
                wf0[] wf0VarArr = u30Var2.a;
                wf0 wf0Var3 = wf0VarArr[z4 ? 1 : 0];
                wf0 wf0Var4 = wf0VarArr[z5 ? 1 : 0];
                boolean A = wf0Var3.getImageReceiver().A();
                wf0Var4.setAlpha(A ? 1.0f : 0.0f);
                wf0Var4.setScaleX(0.8f);
                wf0Var4.setScaleY(0.8f);
                wf0Var4.setVisibility(0);
                if (A) {
                    wf0Var3.bringToFront();
                } else {
                    wf0Var3.setVisibility(8);
                    wf0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(t43.g);
                ofFloat.addUpdateListener(new z30(wf0Var4, A, objArr == true ? 1 : 0));
                if (A) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(wf0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(t43.i);
                    ofFloat2.addUpdateListener(new tl(wf0Var3, wf0Var4, b));
                    ofFloat2.addListener(new g0(wf0Var3, (byte) 17));
                    u30Var = u30Var2;
                    u30Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    u30Var = u30Var2;
                    u30Var.c.play(ofFloat);
                }
                u30Var.c.start();
            }
            if (c20Var == null || (bitmap = c20Var.o) == null) {
                this.t2 = le4.t(null, z77Var.I0());
                this.i2 = false;
                String v0 = z77Var.v0(false);
                tq5 C0 = C0(z77Var);
                if (TextUtils.isEmpty(v0)) {
                    wf0Var = wf0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (C0 != null) {
                        wf0Var.h(1, 0L, null, C0, z77Var, null, null, null);
                    } else {
                        str = null;
                        wf0Var.setImageDrawable(null);
                        wf0Var.invalidate();
                    }
                } else {
                    tq5 g = tq5.g(v0);
                    wf0Var = wf0Var2;
                    imageView = imageView2;
                    i = 8;
                    wf0Var.h(1, 0L, g, C0, z77Var, null, null, null);
                }
                str = null;
                wf0Var.invalidate();
            } else {
                wf0Var2.setImageBitmap(bitmap);
                this.t2 = null;
                this.i2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.x().G();
            vk8 vk8Var = this.Z1;
            if (G) {
                vk8Var.a(false, true);
                imageView.setContentDescription(rf6.M0(2131754925, str));
            } else {
                vk8Var.a(true, true);
                imageView.setContentDescription(rf6.M0(2131754926, str));
            }
            String D1 = z77Var.D1(true);
            String B1 = z77Var.B1(true);
            this.B1.setText(D1);
            this.E1.setText(B1);
            ag7 K1 = gg7.w1(this.a).K1();
            this.x1.setLoading(K1.c);
            K0(K1.b.contains(Long.valueOf(j2)));
            int P0 = (int) z77Var.P0();
            this.w2 = P0;
            TextView textView = this.S1;
            if (textView != null) {
                textView.setText(P0 != 0 ? pm.h0(P0, false, false) : "-:--");
            }
            t7 t7Var2 = this.N1;
            if (P0 > 600) {
                t7Var2.setVisibility(0);
            } else {
                t7Var2.setVisibility(i);
            }
            if (z2) {
                return;
            }
            MediaController x = MediaController.x();
            ArrayList arrayList = x.V0;
            if (arrayList.size() > 1) {
                ArrayList arrayList2 = new ArrayList();
                int i2 = x.Y0;
                int i3 = i2 + 1;
                int i4 = i2 - 1;
                if (i3 >= arrayList.size()) {
                    i3 = 0;
                }
                if (i3 <= -1) {
                    i3 = arrayList.size() - 1;
                }
                if (i4 <= -1) {
                    i4 = arrayList.size() - 1;
                }
                if (i4 >= arrayList.size()) {
                    i4 = 0;
                }
                arrayList2.add((z77) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((z77) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    z77 z77Var2 = (z77) arrayList2.get(i5);
                    tq5 C02 = C0(z77Var2);
                    if (C02 != null) {
                        if (C02.g != null) {
                            sq5 z6 = sq5.z();
                            z6.s.b(new xp5(z6, C02.g, (byte) 4));
                        } else {
                            le4.I(this.a).Y(C02, z77Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // sy0
    public final boolean d0(View view) {
        h30 h30Var = this.a2;
        if (view != h30Var) {
            return false;
        }
        h30Var.layout(0, 0, h30Var.getMeasuredWidth(), h30Var.getMeasuredHeight());
        return true;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f40 f40Var;
        z77 messageObject;
        f40 f40Var2;
        z77 messageObject2;
        z77 z77Var;
        int i3 = ws7.j2;
        int i4 = ws7.h2;
        int i5 = ws7.i2;
        m30 m30Var = this.q1;
        if (i == i3 || i == i5 || i == i4) {
            W0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = m30Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = m30Var.getChildAt(i6);
                    if ((childAt instanceof f40) && (messageObject = (f40Var = (f40) childAt).getMessageObject()) != null && (z77.f5(messageObject.k) || messageObject.W3())) {
                        f40Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.x().y0 != null) {
                    if (MediaController.x().G()) {
                        O0();
                    } else if (this.z2 == 1 && this.A2 != -1.0f) {
                        o1 o1Var = this.G2;
                        pm.r(o1Var);
                        this.D2 = 0L;
                        o1Var.run();
                        this.A2 = -1.0f;
                    }
                }
            } else {
                if (((z77) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = m30Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = m30Var.getChildAt(i7);
                    if ((childAt2 instanceof f40) && (messageObject2 = (f40Var2 = (f40) childAt2).getMessageObject()) != null && (z77.f5(messageObject2.k) || messageObject2.W3())) {
                        f40Var2.b(false, true);
                    }
                }
            }
            mh2 mh2Var = this.G1;
            if (mh2Var != null) {
                mh2Var.a(up.x());
                return;
            }
            return;
        }
        if (i == ws7.g2) {
            z77 z77Var2 = MediaController.x().y0;
            if (z77Var2 == null || !z77Var2.W3()) {
                return;
            }
            S0(z77Var2, false);
            return;
        }
        if (i == ws7.S4) {
            R0(true);
            return;
        }
        int i8 = ws7.M0;
        d40 d40Var = this.s1;
        if (i == i8) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            d40Var.f();
            return;
        }
        if (i == ws7.N0) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            d40Var.f();
            if (oia.K0) {
                m30Var.I0();
                int intValue = ((Integer) objArr[0]).intValue();
                l86 l86Var = this.r1;
                l86Var.K0();
                int M0 = l86Var.M0();
                if (M0 != -1) {
                    View m = l86Var.m(M0);
                    l86Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ws7.a2) {
            if (((String) objArr[0]).equals(this.t2)) {
                W0(false);
                this.i2 = true;
                return;
            }
            return;
        }
        if (i != ws7.Z1) {
            if (i == ws7.b4) {
                W0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.t2) || (z77Var = MediaController.x().y0) == null) {
            return;
        }
        if (!this.i2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                r13 = MediaController.x().p0 ? le4.I(this.a).v(this.t2, z77Var.b0) : 1.0f;
                this.h2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            ata ataVar = this.g2;
            ataVar.m.i = r13 * 1000.0f;
            ataVar.h();
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        super.dismiss();
        ws7.f(this.a).n(this, ws7.h2);
        ws7.f(this.a).n(this, ws7.i2);
        ws7.f(this.a).n(this, ws7.j2);
        ws7.f(this.a).n(this, ws7.g2);
        ws7.f(this.a).n(this, ws7.a2);
        ws7.f(this.a).n(this, ws7.Z1);
        ws7.f(this.a).n(this, ws7.M0);
        ws7.f(this.a).n(this, ws7.N0);
        ws7.f(this.a).n(this, ws7.b4);
        ws7.e().n(this, ws7.S4);
        ls3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
    }

    @Override // sy0
    public final boolean e0(View view) {
        h30 h30Var = this.a2;
        if (view != h30Var) {
            return false;
        }
        jy0 jy0Var = this.c;
        h30Var.measure(View.MeasureSpec.makeMeasureSpec(jy0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(jy0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // js3
    public final int getObserverTag() {
        return this.x2;
    }

    @Override // js3
    public final void i(long j, long j2) {
        this.K1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // sy0
    public final void l0() {
        super.l0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                z0();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && en2.h(ave.u0(ave.b5, this.K0)) > 0.699999988079071d;
                if (z != this.E2) {
                    this.E2 = z;
                    pm.q3(this, z);
                }
            }
        } catch (Exception e3) {
            qe4.g(e3, true);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        t30 t30Var = this.l1;
        if (t30Var != null && t30Var.r0) {
            t30Var.t(true);
        } else if (this.a2.getTag() != null) {
            M0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        super.show();
        R2 = this;
    }

    public final void updateColors() {
        t7 t7Var = this.N1;
        if (t7Var != null) {
            int u0 = ave.u0(!A0(MediaController.x().u0, 1.0f) ? ave.zi : ave.r7, this.K0);
            dsa dsaVar = this.O1;
            if (dsaVar != null) {
                dsaVar.a.u(u0);
                Paint paint = dsaVar.b;
                if (paint != null) {
                    paint.setColor(u0);
                }
            }
            t7Var.setBackground(ave.d0(u0 & 436207615, 1, pm.M(14.0f)));
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            l30 l30Var = this.I1;
            boolean z = l30Var != null && l30Var.b();
            int u02 = ave.u0(ave.y8, this.K0);
            int u03 = ave.u0(ave.z8, this.K0);
            int i = ave.xi;
            c8Var.f(u02, u03, ave.u0(i, this.K0), z);
            this.H1.setSelectorColor((l30Var == null || !l30Var.b()) ? ave.u0(ave.c6, this.K0) : ave.q1(0.1f, ave.u0(i, this.K0)));
        }
    }

    @Override // sy0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.Aj));
        hashSet.add(Integer.valueOf(ave.Ej));
        hashSet.add(Integer.valueOf(ave.Dj));
        hashSet.add(Integer.valueOf(ave.Td));
        hashSet.add(Integer.valueOf(ave.Ud));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.gd));
        hashSet.add(Integer.valueOf(ave.fd));
        hashSet.add(Integer.valueOf(ave.Ue));
        hashSet.add(Integer.valueOf(ave.yc));
        hashSet.add(Integer.valueOf(ave.Te));
    }

    public final wx5 y0(wx5 wx5Var, z77 z77Var) {
        ag7 K1 = gg7.w1(this.a).K1();
        TLRPC.Document I0 = z77Var.I0();
        long j = I0 != null ? I0.id : 0L;
        wx5 M = wx5Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, rf6.M0(2131753710, null), new po1(wx5Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, rf6.M0(2131753867, null), new a30(this, z77Var, wx5Var, b), !K1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, rf6.M0(2131753864, null), new a30(this, z77Var, wx5Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, rf6.M0(2131753868, null), new a30(this, z77Var, wx5Var, (byte) 2), false);
        M.k();
        M.p(12, pm.M(200.0f), rf6.M0(2131753869, null));
        return M;
    }

    @Override // sy0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        t7 t7Var = this.T1;
        int u0 = ave.u0(((Integer) t7Var.getTag()).intValue(), this.K0);
        int u02 = ave.u0(ave.Fj, this.K0);
        int u03 = ave.u0(ave.c6, this.K0);
        if (!this.N2 || u0 != this.O2) {
            this.O2 = u0;
            t7Var.setIconColor(u0);
        }
        boolean z = this.N2;
        t7 t7Var2 = this.F1;
        if (!z || u02 != this.P2) {
            this.P2 = u02;
            t7Var2.setIconColor(u02);
        }
        if (!this.N2 || u03 != this.Q2) {
            this.Q2 = u03;
            ave.G1(t7Var.getBackground(), u03, true);
            ave.G1(t7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(ave.u0(ave.Ej, this.K0));
        U0();
        int i = ave.A8;
        t7Var.J(ave.u0(i, this.K0));
        int i2 = ave.y8;
        t7Var2.P(ave.u0(i2, this.K0), false);
        t7Var2.P(ave.u0(i2, this.K0), true);
        t7Var2.J(ave.u0(i, this.K0));
    }

    @Override // js3
    public final void G(boolean z) {
    }

    @Override // js3
    public final void S(String str) {
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
