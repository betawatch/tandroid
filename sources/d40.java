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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d40 extends ny0 implements fq7, ar3 {
    public static d40 R2;
    public static final float[] S2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final t30 A1;
    public float A2;
    public final u30 B1;
    public int B2;
    public final i30 C1;
    public long C2;
    public final j30 D1;
    public long D2;
    public final u30 E1;
    public boolean E2;
    public final t7 F1;
    public float F2;
    public final rg2 G1;
    public final o1 G2;
    public c8 H1;
    public o30 H2;
    public final k30 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final w56 K1;
    public final q30 K2;
    public final v30 L1;
    public ValueAnimator L2;
    public final nka M1;
    public int M2;
    public final t7 N1;
    public boolean N2;
    public final hna O1;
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
    public final bi8 Z1;
    public final g30 a2;
    public final vf0 b2;
    public final t7 c2;
    public final t7 d2;
    public boolean e2;
    public final View[] f2;
    public final eoa g2;
    public long h2;
    public boolean i2;
    public boolean j2;
    public final View k1;
    public int k2;
    public final s30 l1;
    public int l2;
    public final View m1;
    public final boolean m2;
    public final View n1;
    public final boolean n2;
    public boolean o1;
    public md7 o2;
    public boolean p1;
    public ArrayList p2;
    public final l30 q1;
    public n57 q2;
    public final h66 r1;
    public boolean r2;
    public final c40 s1;
    public int s2;
    public final LinearLayout t1;
    public String t2;
    public final TextView u1;
    public AnimatorSet u2;
    public final TextView v1;
    public int v2;
    public final g30 w1;
    public int w2;
    public final e61 x1;
    public final int x2;
    public final e61 y1;
    public final LaunchActivity y2;
    public final zv5 z1;
    public int z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d40(Activity activity, final ave aveVar) {
        super(1, aveVar, (Context) activity, true);
        int i;
        t6 t6Var;
        w8d b2;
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
        this.K2 = new q30(this);
        this.n = true;
        D();
        n57 n57Var = MediaController.x().y0;
        if (n57Var != null) {
            i = n57Var.K1;
            this.a = i;
        } else {
            i = yhf.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = cr3.q(i).k();
        jq7.f(this.a).b(this, jq7.h2);
        jq7.f(this.a).b(this, jq7.i2);
        jq7.f(this.a).b(this, jq7.j2);
        jq7.f(this.a).b(this, jq7.g2);
        jq7.f(this.a).b(this, jq7.a2);
        jq7.f(this.a).b(this, jq7.Z1);
        jq7.f(this.a).b(this, jq7.M0);
        jq7.f(this.a).b(this, jq7.N0);
        jq7.f(this.a).b(this, jq7.b4);
        jq7.e().b(this, jq7.S4);
        r30 r30Var = new r30(this, activity);
        this.b = r30Var;
        final byte b3 = 0;
        r30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        s30 s30Var = new s30(this, activity, aveVar, b3);
        this.l1 = s30Var;
        s30Var.setBackgroundColor(0);
        s30Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = eve.xj;
        fwe.l(s30Var, 1, i3, aveVar);
        fwe.l(s30Var, 3, eve.wj, aveVar);
        fwe.l(s30Var, 5, i3, aveVar);
        fwe.l(s30Var, 6, eve.yj, aveVar);
        s30Var.setOccupyStatusBar(true);
        t6 y = s30Var.y();
        y.setLayoutParams(f2i.e(-1, -1, jq7.D1));
        View view = new View(activity);
        this.k1 = view;
        fwe.h(eve.b5, aveVar, view);
        s30Var.addView(view, 0, f2i.e(-1, -1, jq7.D1));
        view.setAlpha(0.0f);
        s30Var.setAlpha(0.0f);
        s30Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.n1 = view3;
        fwe.h(eve.P5, aveVar, view3);
        g30 g30Var = new g30(this, activity, (byte) 2);
        this.w1 = g30Var;
        t30 t30Var = new t30(this, activity);
        this.A1 = t30Var;
        g30Var.addView(t30Var, f2i.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        u30 u30Var = new u30(this, activity, activity, b3);
        this.B1 = u30Var;
        g30Var.addView(u30Var, f2i.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        u30 u30Var2 = new u30(this, activity, activity, b);
        this.E1 = u30Var2;
        g30Var.addView(u30Var2, f2i.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        v30 v30Var = new v30(this, activity, aveVar);
        this.L1 = v30Var;
        v30Var.setLineWidth(4);
        v30Var.setDelegate(new t25(this));
        v30Var.setReportChanges(true);
        g30Var.addView(v30Var, f2i.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        eoa eoaVar = new eoa(new jl4(0.0f));
        foa foaVar = new foa();
        foaVar.b(750.0f);
        foaVar.a(1.0f);
        eoaVar.m = foaVar;
        eoaVar.b(new d30(this, b3));
        this.g2 = eoaVar;
        w56 w56Var = new w56(activity);
        this.K1 = w56Var;
        w56Var.setVisibility(4);
        fwe.h(eve.Cj, aveVar, w56Var);
        w56Var.setProgressColor(eve.u0(eve.Ej, this.K0));
        g30Var.addView(w56Var, f2i.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        nka nkaVar = new nka(activity);
        this.M1 = nkaVar;
        nkaVar.setTextSize(12);
        nkaVar.l("0:00", false);
        int i4 = eve.Bj;
        fwe.W(nkaVar, i4, aveVar);
        nkaVar.setImportantForAccessibility(2);
        g30Var.addView(nkaVar, f2i.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        fwe.X(textView, i4, aveVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        g30Var.addView(textView, f2i.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, eve.u0(i4, this.K0), false, aveVar);
        this.N1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-pm.M(224.0f));
        t7Var.setContentDescription(md6.M0(2131754800, null));
        t7Var.setDelegate(new q20(this, b3));
        hna hnaVar = new hna();
        this.O1 = hnaVar;
        t7Var.setIcon(hnaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), aveVar);
        this.P1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new r20(this, b3));
        c8VarArr[0] = t7Var.e(0, R.drawable.msg_speed_slow, md6.M0(2131744683, null));
        c8VarArr[1] = t7Var.e(1, R.drawable.msg_speed_normal, md6.M0(2131744684, null));
        c8VarArr[2] = t7Var.e(2, R.drawable.msg_speed_medium, md6.M0(2131744685, null));
        c8VarArr[3] = t7Var.e(3, R.drawable.msg_speed_fast, md6.M0(2131744687, null));
        c8VarArr[4] = t7Var.e(4, R.drawable.msg_speed_veryfast, md6.M0(2131744681, null));
        c8VarArr[5] = t7Var.e(5, R.drawable.msg_speed_superfast, md6.M0(2131744682, null));
        if (pm.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(pm.M(8.0f));
        t7Var.setAdditionalYOffset(-pm.M(400.0f));
        t7Var.setShowedFromBottom(true);
        g30Var.addView(t7Var, f2i.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new u0(this, aveVar, b));
        R0(false);
        g30 g30Var2 = new g30(this, activity, b3);
        g30Var.addView(g30Var2, f2i.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, aveVar);
        this.T1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-pm.M(166.0f));
        int i5 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i5, this.K0), 1, pm.M(18.0f));
        bwe M = fwe.M(i5);
        t7Var2.setBackground(d0);
        fwe.j(t7Var2, d0, null, M, aveVar);
        g30Var2.addView(t7Var2, f2i.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: s20
            public final /* synthetic */ d40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b4 = b3;
                d40 d40Var = this.b;
                switch (b4) {
                    case 0:
                        d40Var.U0();
                        d40Var.T1.V(null, null);
                        break;
                    default:
                        k30 k30Var = d40Var.I1;
                        n57 n57Var2 = MediaController.x().y0;
                        if (n57Var2 != null) {
                            char c = 1;
                            uv5 J = uv5.J(d40Var.c, d40Var.K0, view4, true);
                            uv5 z0 = d40Var.z0(J, n57Var2);
                            byte b5 = 0;
                            if (!d40Var.E0()) {
                                J.l(R.drawable.msg_stories_save, md6.M0(2131753870, null), new x20(J, z0, b5), !d40Var.r2);
                                if (!d40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, md6.M0(2131750505, null), new y20(d40Var, J, b5), !d40Var.r2);
                            J.l(R.drawable.msg_shareout, md6.M0(2131744982, null), new y20(d40Var, J, c == true ? 1 : 0), !d40Var.r2);
                            J.l(R.drawable.msg_message, md6.M0(2131744865, null), new y20(d40Var, J, (byte) 2), n57Var2.j1() > 0);
                            if (d40Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                d40Var.H1 = c8Var;
                                c8Var.k(md6.M0(2131742939, null), R.drawable.menu_video_chromecast, null);
                                d40Var.H1.setOnClickListener(new s(d40Var, J, (byte) 20));
                                pm.F2(k30Var);
                                d40Var.H1.addView(k30Var, 0, f2i.c(-1.0f, -1));
                                d40Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new y20(d40Var, J, (byte) 3), md6.M0(2131746176, null), d40Var.E0(), true);
                            J.a0(pm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.U1 = t7Var2.e(3, R.drawable.player_new_repeatone, md6.M0(2131745802, null));
        this.V1 = t7Var2.e(4, R.drawable.player_new_repeatall, md6.M0(2131745805, null));
        t7Var2.a(-1).getLayoutParams().height = pm.M(4.0f);
        this.W1 = t7Var2.e(2, R.drawable.player_new_shuffle, md6.M0(2131744845, null));
        t7Var2.a(-1).getLayoutParams().height = pm.M(4.0f);
        this.X1 = t7Var2.e(1, R.drawable.player_new_order, md6.M0(2131745555, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new q20(this, b));
        int i6 = eve.Fj;
        int u0 = eve.u0(i6, this.K0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        i30 i30Var = new i30(this, activity, scaledTouchSlop);
        this.C1 = i30Var;
        viewArr[1] = i30Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        i30Var.setScaleType(scaleType);
        i30Var.f(R.raw.player_prev, 20, 20, null);
        i30Var.h(u0, "Triangle 3");
        i30Var.h(u0, "Triangle 4");
        i30Var.h(u0, "Rectangle 4");
        km9 d02 = eve.d0(eve.u0(i5, this.K0), 1, pm.M(22.0f));
        bwe M2 = fwe.M(i5);
        i30Var.setBackground(d02);
        fwe.j(i30Var, d02, null, M2, aveVar);
        g30Var2.addView(i30Var, f2i.e(48, 48, 51));
        i30Var.setContentDescription(md6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        bi8 bi8Var = new bi8(28);
        this.Z1 = bi8Var;
        imageView.setImageDrawable(bi8Var);
        bi8Var.a(!MediaController.x().G(), false);
        fwe.s(imageView, i6, aveVar, PorterDuff.Mode.MULTIPLY);
        km9 d03 = eve.d0(eve.u0(i5, this.K0), 1, pm.M(24.0f));
        bwe M3 = fwe.M(i5);
        imageView.setBackground(d03);
        fwe.j(imageView, d03, null, M3, aveVar);
        g30Var2.addView(imageView, f2i.e(48, 48, 51));
        imageView.setOnClickListener(new t20((byte) 0));
        j30 j30Var = new j30(this, activity, scaledTouchSlop);
        this.D1 = j30Var;
        viewArr[3] = j30Var;
        j30Var.setScaleType(scaleType);
        j30Var.f(R.raw.player_prev, 20, 20, null);
        j30Var.h(u0, "Triangle 3");
        j30Var.h(u0, "Triangle 4");
        j30Var.h(u0, "Rectangle 4");
        j30Var.setRotation(180.0f);
        km9 d04 = eve.d0(eve.u0(i5, this.K0), 1, pm.M(22.0f));
        bwe M4 = fwe.M(i5);
        j30Var.setBackground(d04);
        fwe.j(j30Var, d04, null, M4, aveVar);
        g30Var2.addView(j30Var, f2i.e(48, 48, 51));
        j30Var.setContentDescription(md6.M0(2131747786, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, aveVar);
        this.F1 = t7Var3;
        viewArr[4] = t7Var3;
        rg2 rg2Var = new rg2(activity, R.drawable.ic_ab_other, aveVar);
        this.G1 = rg2Var;
        t7Var3.setIcon(rg2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-pm.M(197.0f));
        final byte b4 = 1;
        km9 d05 = eve.d0(eve.u0(i5, this.K0), 1, pm.M(18.0f));
        bwe M5 = fwe.M(i5);
        t7Var3.setBackground(d05);
        fwe.j(t7Var3, d05, null, M5, aveVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: s20
            public final /* synthetic */ d40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b42 = b4;
                d40 d40Var = this.b;
                switch (b42) {
                    case 0:
                        d40Var.U0();
                        d40Var.T1.V(null, null);
                        break;
                    default:
                        k30 k30Var = d40Var.I1;
                        n57 n57Var2 = MediaController.x().y0;
                        if (n57Var2 != null) {
                            char c = 1;
                            uv5 J = uv5.J(d40Var.c, d40Var.K0, view4, true);
                            uv5 z0 = d40Var.z0(J, n57Var2);
                            byte b5 = 0;
                            if (!d40Var.E0()) {
                                J.l(R.drawable.msg_stories_save, md6.M0(2131753870, null), new x20(J, z0, b5), !d40Var.r2);
                                if (!d40Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, md6.M0(2131750505, null), new y20(d40Var, J, b5), !d40Var.r2);
                            J.l(R.drawable.msg_shareout, md6.M0(2131744982, null), new y20(d40Var, J, c == true ? 1 : 0), !d40Var.r2);
                            J.l(R.drawable.msg_message, md6.M0(2131744865, null), new y20(d40Var, J, (byte) 2), n57Var2.j1() > 0);
                            if (d40Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                d40Var.H1 = c8Var;
                                c8Var.k(md6.M0(2131742939, null), R.drawable.menu_video_chromecast, null);
                                d40Var.H1.setOnClickListener(new s(d40Var, J, (byte) 20));
                                pm.F2(k30Var);
                                d40Var.H1.addView(k30Var, 0, f2i.c(-1.0f, -1));
                                d40Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new y20(d40Var, J, (byte) 3), md6.M0(2131746176, null), d40Var.E0(), true);
                            J.a0(pm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        g30Var2.addView(t7Var3, f2i.e(48, 48, 51));
        k30 k30Var = new k30(this, activity, (byte) 0);
        this.I1 = k30Var;
        this.J1 = true;
        try {
            k30Var.setRouteSelector(ee1.c(activity).a());
        } catch (Exception e) {
            xc4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        rg2 rg2Var2 = this.G1;
        if (rg2Var2 != null) {
            rg2Var2.a(up.x());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new q20(this, (byte) 2));
        this.F1.setContentDescription(md6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, f2i.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        fwe.s(imageView2, eve.Q5, aveVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, f2i.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i8 = eve.R5;
        fwe.X(textView2, i8, aveVar);
        textView2.setGravity(17);
        textView2.setText(md6.M0(2131747779, null));
        textView2.setTypeface(pm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
        linearLayout.addView(textView2, f2i.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        fwe.X(textView3, i8, aveVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
        linearLayout.addView(textView3, f2i.t(-2, -2, 17, 0, 6, 0, 0));
        l30 l30Var = new l30(this, activity);
        this.q1 = l30Var;
        l30Var.setClipToPadding(false);
        getContext();
        h66 h66Var = new h66(1, false);
        this.r1 = h66Var;
        l30Var.setLayoutManager(h66Var);
        l30Var.setHorizontalScrollBarEnabled(false);
        l30Var.setVerticalScrollBarEnabled(false);
        this.b.addView(l30Var, f2i.e(-1, -1, 51));
        c40 c40Var = new c40(this, activity);
        this.s1 = c40Var;
        l30Var.setAdapter(c40Var);
        fwe.l(l30Var, 21, eve.u5, aveVar);
        l30Var.setOnItemClickListener(new n5((byte) 1));
        l30Var.setOnItemLongClickListener(new q20(this, (byte) 3));
        l30Var.setOnScrollListener(new x(this, (byte) 6));
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        this.x1 = e61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b5 = 0;
        spannableStringBuilder.setSpan(new jm2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) md6.M0(2131753878, null));
        e61Var.setText(spannableStringBuilder);
        e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: f30
            public final /* synthetic */ d40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b6 = b5;
                ave aveVar2 = aveVar;
                d40 d40Var = this.b;
                switch (b6) {
                    case 0:
                        n57 n57Var2 = MediaController.x().y0;
                        if (n57Var2 != null && d40Var.y2 != null) {
                            d40Var.H0(n57Var2, true, new ud((byte) 10), false);
                            d40Var.K0(true);
                            sr2.u(null, 2131753866, new d41((FrameLayout) d40Var.b, aveVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        n57 n57Var3 = MediaController.x().y0;
                        if (n57Var3 != null && d40Var.y2 != null) {
                            d40Var.H0(n57Var3, false, new ud((byte) 10), false);
                            d40Var.K0(false);
                            sr2.u(null, 2131753865, new d41((FrameLayout) d40Var.b, aveVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(e61Var, f2i.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b6 = 1;
        e61 e61Var2 = new e61(aveVar, activity, true);
        e61Var2.setRoundRadius(24);
        e61Var2.e();
        this.y1 = e61Var2;
        e61Var2.setText(md6.M0(2131753871, null));
        e61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: f30
            public final /* synthetic */ d40 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b62 = b6;
                ave aveVar2 = aveVar;
                d40 d40Var = this.b;
                switch (b62) {
                    case 0:
                        n57 n57Var2 = MediaController.x().y0;
                        if (n57Var2 != null && d40Var.y2 != null) {
                            d40Var.H0(n57Var2, true, new ud((byte) 10), false);
                            d40Var.K0(true);
                            sr2.u(null, 2131753866, new d41((FrameLayout) d40Var.b, aveVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        n57 n57Var3 = MediaController.x().y0;
                        if (n57Var3 != null && d40Var.y2 != null) {
                            d40Var.H0(n57Var3, false, new ud((byte) 10), false);
                            d40Var.K0(false);
                            sr2.u(null, 2131753865, new d41((FrameLayout) d40Var.b, aveVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(e61Var2, f2i.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        md7 md7Var = MediaController.x().U0;
        this.o2 = md7Var;
        boolean z = md7Var != null;
        this.m2 = z;
        this.l1.q0 = z;
        this.n2 = E0();
        this.p2 = MediaController.x().V0;
        if (E0()) {
            t6Var = y;
            this.c2 = t6Var.a(8, R.drawable.msg_add);
        } else {
            t6Var = y;
        }
        t7 a = t6Var.a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new m30(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(md6.M0(2131745365, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(md6.M0(2131745365, null));
        int i9 = eve.xj;
        fwe.X(searchField, i9, aveVar);
        fwe.D(searchField, eve.Bj, aveVar);
        fwe.l(searchField, 30, i9, aveVar);
        if (z) {
            l30Var.z1();
            p0(eve.u0(eve.U6, aveVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            q30 q30Var = this.K2;
            s30 s30Var2 = this.l1;
            Float valueOf = Float.valueOf(0.0f);
            q30Var.getClass();
            q30Var.a(s30Var2, valueOf);
        }
        boolean z2 = this.p2.size() > 1;
        c40Var.e = z2;
        if (z2) {
            l30Var.setVisibility(0);
            l30Var.setTranslationY(0.0f);
        } else {
            l30Var.setVisibility(8);
            l30Var.setTranslationY(pm.q.y);
        }
        c40Var.f();
        this.l1.setTitle(md6.M0(2131753905, null));
        md7 md7Var2 = this.o2;
        if (md7Var2 != null) {
            long j = md7Var2.b;
            long e2 = yhf.h(this.a).e();
            s30 s30Var3 = this.l1;
            if (j == e2) {
                s30Var3.setTitle(md6.M0(2131746174, null));
            } else {
                s30Var3.setTitle(md6.a0(null, null, 2131746175, pth.s(this.o2.b)));
            }
        } else if (n57Var != null && MediaController.x().G0 == null) {
            long E0 = n57.E0(n57Var.k);
            boolean B = pth.B(E0);
            int i10 = this.a;
            if (B) {
                eub c1 = rd7.w1(i10).c1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (c1 != null && (b2 = rd7.w1(this.a).b2(Long.valueOf(c1.user_id))) != null) {
                    this.l1.setTitle(wu2.m(0, b2.first_name, b2.last_name));
                }
            } else if (E0 == yhf.h(i10).e()) {
                long X1 = n57Var.X1();
                s30 s30Var4 = this.l1;
                if (X1 == 2666000) {
                    s30Var4.setTitle(md6.M0(2131754205, null));
                } else {
                    s30Var4.setTitle(md6.M0(2131745430, null));
                }
            } else {
                boolean D = pth.D(E0);
                int i11 = this.a;
                if (D) {
                    w8d b22 = rd7.w1(i11).b2(Long.valueOf(E0));
                    if (b22 != null) {
                        this.l1.setTitle(wu2.m(0, b22.first_name, b22.last_name));
                    }
                } else {
                    jlb O0 = rd7.w1(i11).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        this.l1.setTitle(O0.title);
                    }
                }
            }
        }
        if (E0()) {
            e61Var.setVisibility(8);
            e61Var2.setVisibility(8);
            zv5 zv5Var = new zv5(new n30(this, (byte) 0));
            this.z1 = zv5Var;
            zv5Var.h(l30Var);
        }
        this.b.addView(this.w1, f2i.e(-1, ((E0() || this.r2) ? 0 : 52) + jq7.I2, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, pm.i1(), 83));
        ((FrameLayout.LayoutParams) this.w1.getLayoutParams()).height = pm.M(((E0() || this.r2) ? 0 : 52) + jq7.I2);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = pm.M(jq7.I2 + ((E0() || this.r2) ? 0 : 52));
        this.b.addView(this.m1, f2i.c(3.0f, -1));
        this.b.addView(this.l1);
        g30 g30Var3 = new g30(this, activity, (byte) 1);
        this.a2 = g30Var3;
        g30Var3.setAlpha(0.0f);
        g30Var3.setVisibility(4);
        this.c.addView(g30Var3);
        vf0 vf0Var = new vf0(activity);
        this.b2 = vf0Var;
        vf0Var.setAspectFit(true);
        vf0Var.setRoundRadius(pm.M(8.0f));
        vf0Var.setScaleX(0.9f);
        vf0Var.setScaleY(0.9f);
        g30Var3.addView(vf0Var, f2i.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        W0(false);
        T0();
        if (this.p1 && c40Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        P0();
    }

    public static boolean B0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static vo5 D0(n57 n57Var) {
        dsb I0 = n57Var.I0();
        qnc y = I0 != null ? sc4.y(I0.thumbs, 360, false, null, false) : null;
        if (!(y instanceof unc) && !(y instanceof wnc)) {
            y = null;
        }
        if (y != null) {
            return vo5.c(y, I0);
        }
        String v0 = n57Var.v0(true);
        if (v0 != null) {
            return vo5.g(v0);
        }
        return null;
    }

    public final void A0() {
        t7 t7Var = this.T1;
        int u0 = eve.u0(((Integer) t7Var.getTag()).intValue(), this.K0);
        int u02 = eve.u0(eve.Fj, this.K0);
        int u03 = eve.u0(eve.c6, this.K0);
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
            eve.G1(t7Var.getBackground(), u03, true);
            eve.G1(t7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(eve.u0(eve.Ej, this.K0));
        U0();
        int i = eve.A8;
        t7Var.J(eve.u0(i, this.K0));
        int i2 = eve.y8;
        t7Var2.P(eve.u0(i2, this.K0), false);
        t7Var2.P(eve.u0(i2, this.K0), true);
        t7Var2.J(eve.u0(i, this.K0));
    }

    public final void C0(n57 n57Var) {
        ArrayList u;
        rsb rsbVar;
        int i = yhf.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle l = vd4.l(3, "onlySelect", "dialogsType", true);
        l.putBoolean("canSelectTopics", true);
        dk3 dk3Var = new dk3(l);
        if (n57Var.j1() >= 0) {
            u = tm6.u(n57Var);
            rsbVar = null;
        } else {
            if (!(n57Var.I0() instanceof rsb)) {
                return;
            }
            rsbVar = (rsb) n57Var.I0();
            u = null;
        }
        dk3Var.H2 = new zu((Object) this, (Object) u, (Object) rsbVar, (Object) n57Var, (byte) 1);
        launchActivity.u0(dk3Var);
        dismiss();
    }

    public final boolean E0() {
        md7 md7Var = this.o2;
        return md7Var != null && md7Var.b == yhf.h(this.a).e();
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        n57 n57Var = MediaController.x().y0;
        if (n57Var == null || (launchActivity = this.y2) == null) {
            return;
        }
        if (i == 1) {
            C0(n57Var);
            return;
        }
        if (i == 2) {
            L0(n57Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                G0(n57Var);
                return;
            }
            if (i == 6) {
                yg2.r().d0(MediaController.x().v());
                this.I1.performClick();
                return;
            } else {
                if (i == 7) {
                    H0(n57Var, false, new u20(this, n57Var, b), false);
                    return;
                }
                if (i == 8) {
                    h1a h1aVar = new h1a(getContext(), true, null, new w20(this, b), null);
                    h1aVar.b2 = true;
                    h1aVar.T1 = false;
                    h1aVar.i2.O(true);
                    h1aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = yhf.w0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.P0(i3);
        }
        Bundle bundle = new Bundle();
        long E0 = n57.E0(n57Var.k);
        if (pth.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (pth.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            jlb O0 = rd7.w1(this.a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", n57Var.j1());
        jq7.f(this.a).k(jq7.s, new Object[0]);
        launchActivity.v0(new ku1(bundle), false, false);
        dismiss();
    }

    public final void G0(n57 n57Var) {
        if (Build.VERSION.SDK_INT <= 28 || i21.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = sc4.D(n57Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = n57Var.W0();
        }
        String str = D;
        String str2 = n57Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !op1.u(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            sc4.I(this.a);
            str2 = sc4.P(n57Var.k, false, true).toString();
        }
        String str3 = n57Var.I0() != null ? n57Var.I0().mime_type : "";
        MediaController.b0(str2, this.y2, 3, str, str3, new w20(this, b));
    }

    public final void H0(n57 n57Var, boolean z, Runnable runnable, boolean z2) {
        dsb I0 = n57Var.I0();
        if (I0 == null) {
            return;
        }
        long j = I0.id;
        dyd dydVar = new dyd();
        dydVar.unsave = !z;
        izb izbVar = new izb((byte) 0);
        dydVar.id = izbVar;
        izbVar.id = j;
        izbVar.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        izbVar.file_reference = bArr;
        if (bArr == null) {
            izbVar.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(dydVar, new a30(this, z2, n57Var, z, runnable, j, I0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I0(boolean z) {
        n57 n57Var = MediaController.x().y0;
        boolean z2 = false;
        if (n57Var != null) {
            if (z) {
                l30 l30Var = this.q1;
                int childCount = l30Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = l30Var.getChildAt(i);
                    if (!(childAt instanceof e40) || ((e40) childAt).getMessageObject() != n57Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.p2.indexOf(n57Var);
            if (this.n2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = yda.K0;
                z2 = true;
                h66 h66Var = this.r1;
                if (z3) {
                    h66Var.m0(indexOf);
                    return true;
                }
                h66Var.m0(this.p2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void J0(c8 c8Var, boolean z) {
        if (z) {
            int i = eve.Gj;
            c8Var.setTextColor(eve.u0(i, this.K0));
            c8Var.setIconColor(eve.u0(i, this.K0));
        } else {
            int i2 = eve.y8;
            c8Var.setTextColor(eve.u0(i2, this.K0));
            c8Var.setIconColor(eve.u0(i2, this.K0));
        }
    }

    public final void K0(final boolean z) {
        boolean E0 = E0();
        e61 e61Var = this.y1;
        e61 e61Var2 = this.x1;
        if (E0 || this.r2) {
            e61Var2.setVisibility(8);
            e61Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        e61Var2.setVisibility(0);
        e61Var.setVisibility(0);
        ViewPropertyAnimator duration = e61Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        q33 q33Var = q33.h;
        duration.setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: v20
            public final /* synthetic */ d40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                d40 d40Var = this.b;
                switch (b2) {
                    case 0:
                        d40Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        d40Var.y1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        e61Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(q33Var).withEndAction(new Runnable(this) { // from class: v20
            public final /* synthetic */ d40 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                d40 d40Var = this.b;
                switch (b22) {
                    case 0:
                        d40Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        d40Var.y1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
    }

    @Override // ny0
    public final int L() {
        g30 g30Var = this.w1;
        if (g30Var == null) {
            return 0;
        }
        if (this.p2.size() <= 1) {
            return g30Var.getMeasuredHeight() + this.u0;
        }
        int M = pm.M(13.0f);
        int translationY = (int) (this.q1.getTranslationY() + ((this.s2 - this.u0) - M));
        if (this.u0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = pm.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.u0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + pm.m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r1.exists() == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(n57 n57Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(n57Var.k.attachPath)) {
                file = new File(n57Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                sc4.I(this.a);
                file = sc4.P(n57Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.y2);
                alertDialog$Builder.a.V = md6.M0(R.string.AppName, null);
                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                alertDialog$Builder.a.X = md6.M0(2131746749, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(n57Var.y1());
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
            this.y2.startActivityForResult(Intent.createChooser(intent, md6.M0(2131744982, null)), 500);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void M0(boolean z, boolean z2) {
        byte b = 1;
        vf0 vf0Var = this.b2;
        g30 g30Var = this.a2;
        if (z) {
            if (g30Var.getVisibility() == 0 || this.e2) {
                return;
            }
            g30Var.setTag(1);
            t30 t30Var = this.A1;
            vf0Var.setImageBitmap(t30Var.a[t30Var.b ? 1 : 0].getImageReceiver().m());
            this.e2 = true;
            fu9.d(new r20(this, b));
            g30Var.setVisibility(0);
            g30Var.animate().alpha(1.0f).setDuration(180L).setListener(new p30(this, (byte) 0)).start();
            vf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (g30Var.getVisibility() != 0) {
            return;
        }
        g30Var.setTag(null);
        if (z2) {
            this.e2 = true;
            g30Var.animate().alpha(0.0f).setDuration(180L).setListener(new p30(this, b)).start();
            vf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            g30Var.setAlpha(0.0f);
            g30Var.setVisibility(4);
            vf0Var.setImageBitmap(null);
            vf0Var.setScaleX(0.9f);
            vf0Var.setScaleY(0.9f);
        }
    }

    public final void N0(e40 e40Var, n57 n57Var) {
        byte b = 1;
        uv5 J = uv5.J(this.c, this.K0, e40Var, true);
        byte b2 = 3;
        if (E0()) {
            J.l(R.drawable.msg_forward, md6.M0(2131750505, null), new z20(this, J, n57Var, b2), !this.r2);
            J.l(R.drawable.msg_shareout, md6.M0(2131744982, null), new z20(this, J, n57Var, (byte) 4), !this.r2);
            J.b(R.drawable.msg_delete, md6.M0(2131751521, null), new z20(this, n57Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, md6.M0(2131753870, null), new x20(J, z0(J, n57Var), b), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, md6.M0(2131750505, null), new z20(this, J, n57Var, (byte) 6), !this.r2);
            J.l(R.drawable.msg_share, md6.M0(2131744982, null), new z20(this, J, n57Var, (byte) 7), !this.r2);
            J.l(R.drawable.msg_view_file, md6.M0(2131744865, null), new u20(this, n57Var, b), n57Var.j1() > 0);
        }
        J.Y(md6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    @Override // ny0
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        p20 p20Var = new p20(this, (byte) 0);
        int i = eve.xj;
        s30 s30Var = this.l1;
        arrayList.add(new hwe(s30Var, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        int i2 = eve.Bj;
        arrayList.add(new hwe(s30Var, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (gwe) null, eve.b5));
        arrayList.add(new hwe(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ej));
        int i3 = eve.q7;
        t7 t7Var = this.N1;
        arrayList.add(new hwe(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.r7));
        int i4 = eve.Fj;
        t7 t7Var2 = this.T1;
        arrayList.add(new hwe(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, i4));
        arrayList.add(new hwe(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, eve.Gj));
        int i5 = eve.y8;
        arrayList.add(new hwe(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, i5));
        int i6 = eve.A8;
        arrayList.add(new hwe(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, i6));
        t7 t7Var3 = this.F1;
        arrayList.add(new hwe(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, i4));
        arrayList.add(new hwe(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, i5));
        arrayList.add(new hwe(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, p20Var, i6));
        i30 i30Var = this.C1;
        arrayList.add(new hwe(i30Var, new n39[]{i30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new hwe(i30Var, new n39[]{i30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new hwe(i30Var, new n39[]{i30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = eve.c6;
        arrayList.add(new hwe(i30Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i7));
        arrayList.add(new hwe(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i7));
        j30 j30Var = this.D1;
        arrayList.add(new hwe(j30Var, new n39[]{j30Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new hwe(j30Var, new n39[]{j30Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new hwe(j30Var, new n39[]{j30Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new hwe(j30Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i7));
        int i8 = eve.R5;
        arrayList.add(new hwe(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i8));
        arrayList.add(new hwe(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i8));
        arrayList.add(new hwe(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        arrayList.add(new hwe(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        u30 u30Var = this.B1;
        arrayList.add(new hwe(u30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(u30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        u30 u30Var2 = this.E1;
        arrayList.add(new hwe(u30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(u30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.rj));
        return arrayList;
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

    public final void P0() {
        LinearLayout linearLayout = this.t1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.w1.getVisibility() == 0 ? pm.M(150.0f) : -pm.M(30.0f))) / 2);
    }

    @Override // ny0
    public final boolean Q(float f, float f2) {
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
        l30 l30Var = this.q1;
        if (l30Var.getChildCount() <= 0) {
            int paddingTop = l30Var.getPaddingTop();
            this.s2 = paddingTop;
            l30Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = l30Var.getChildAt(0);
        k79 k79Var = (k79) l30Var.J(childAt);
        int top = childAt instanceof e40 ? childAt.getTop() : childAt.getBottom();
        int M = pm.M(7.0f);
        if (top < pm.M(7.0f) || k79Var == null || k79Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= pm.M(12.0f);
        s30 s30Var = this.l1;
        Object tag = s30Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                s30Var.setTag(num);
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
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(s30Var, (Property<s30, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(s30Var, this.K2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.u2.setDuration(320L);
                this.u2.setInterpolator(q33.h);
                this.u2.addListener(new p30(this, b));
                this.u2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) l30Var.getLayoutParams();
            h = op1.h(11.0f, layoutParams.topMargin - pm.m, top);
            if (this.s2 != h) {
                this.s2 = h;
                l30Var.setTopGlowOffset((h - layoutParams.topMargin) - pm.m);
                this.b.invalidate();
            }
            int M2 = pm.M(13.0f);
            min = this.u0 + ((int) (l30Var.getTranslationY() + ((this.s2 - this.u0) - M2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.u0) / (pm.M(4.0f) + M2)) : 1.0f;
            this.F2 = min;
            if (min <= 0.5f && im2.h(eve.u0(eve.b5, this.K0)) > 0.699999988079071d) {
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
            s30Var.setTag(num);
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
            this.u2.setInterpolator(q33.h);
            this.u2.addListener(new p30(this, b2));
            this.u2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) l30Var.getLayoutParams();
        h = op1.h(11.0f, layoutParams2.topMargin - pm.m, top);
        if (this.s2 != h) {
        }
        int M22 = pm.M(13.0f);
        if (this.u0 + ((int) (l30Var.getTranslationY() + ((this.s2 - this.u0) - M22))) < a.getCurrentActionBarHeight()) {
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
            if (z2 || !B0(f, S2[i])) {
                c8 c8Var = c8VarArr[i];
                int i2 = eve.y8;
                c8Var.d(eve.u0(i2, this.K0), eve.u0(i2, this.K0));
            } else {
                c8 c8Var2 = c8VarArr[i];
                int i3 = eve.zi;
                c8Var2.d(eve.u0(i3, this.K0), eve.u0(i3, this.K0));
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
    public final void S0(n57 n57Var, boolean z) {
        boolean z2;
        float f;
        int i;
        v30 v30Var = this.L1;
        if (v30Var != null) {
            if (v30Var.x) {
                i = (int) (n57Var.P0() * v30Var.getProgress());
            } else {
                if (this.A2 >= 0.0f) {
                    int i2 = this.z2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        v30Var.e(z, n57Var.b0);
                    } else {
                        v30Var.e(z, this.A2);
                    }
                    f = 1.0f;
                    if (!this.i2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                            if (MediaController.x().p0) {
                                f = sc4.I(this.a).v(this.t2, n57Var.b0);
                            }
                            this.h2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        eoa eoaVar = this.g2;
                        eoaVar.m.i = f * 1000.0f;
                        eoaVar.h();
                    }
                    if (z2) {
                        i = n57Var.i0;
                    } else {
                        i = (int) (n57Var.P0() * v30Var.getProgress());
                        n57Var.i0 = i;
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
            v30Var.g(n57Var);
        }
    }

    public final void T0() {
        int i = yda.O0;
        t7 t7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = eve.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(eve.u0(i2, this.K0));
                eve.G1(t7Var.getBackground(), eve.u0(i2, this.K0) & 436207615, true);
                t7Var.setContentDescription(md6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (yda.J0) {
            if (i == 0) {
                t7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                t7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!yda.K0) {
            t7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            t7Var.setIcon(R.drawable.player_new_order);
        } else {
            t7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !yda.J0 && !yda.K0) {
            int i3 = eve.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(eve.u0(i3, this.K0));
            eve.G1(t7Var.getBackground(), eve.u0(eve.c6, this.K0), true);
            t7Var.setContentDescription(md6.M0(2131754781, null));
            return;
        }
        int i4 = eve.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(eve.u0(i4, this.K0));
        eve.G1(t7Var.getBackground(), eve.u0(i4, this.K0) & 436207615, true);
        if (i != 0) {
            t7Var.setContentDescription(md6.M0(2131754782, null));
        } else if (yda.J0) {
            t7Var.setContentDescription(md6.M0(2131744845, null));
        } else {
            t7Var.setContentDescription(md6.M0(2131745555, null));
        }
    }

    public final void U0() {
        J0(this.W1, yda.J0);
        J0(this.X1, yda.K0);
        J0(this.V1, yda.O0 == 1);
        J0(this.U1, yda.O0 == 2);
    }

    public final void V0() {
        int u0 = eve.u0(this.m2 ? eve.U6 : eve.b5, this.K0);
        if (u0 != this.M2) {
            this.M2 = u0;
            p0(u0);
        }
        int u02 = eve.u0(eve.Fj, this.K0);
        i30 i30Var = this.C1;
        if (i30Var != null) {
            i30Var.h(u02, "Triangle 3");
            i30Var.h(u02, "Triangle 4");
            i30Var.h(u02, "Rectangle 4");
        }
        j30 j30Var = this.D1;
        if (j30Var != null) {
            j30Var.h(u02, "Triangle 3");
            j30Var.h(u02, "Triangle 4");
            j30Var.h(u02, "Rectangle 4");
        }
        v30 v30Var = this.L1;
        if (v30Var != null) {
            v30Var.setOuterColor(eve.u0(eve.Ej, this.K0));
        }
        boolean z = false;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            float f = MediaController.x().u0;
            int u03 = eve.u0(!B0(f, 1.0f) ? eve.zi : eve.r7, this.K0);
            hna hnaVar = this.O1;
            if (hnaVar != null) {
                hnaVar.a.u(u03);
                Paint paint = hnaVar.b;
                if (paint != null) {
                    paint.setColor(u03);
                }
            }
            eve.G1(t7Var.getBackground(), u03 & 436207615, true);
            int i = 0;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i] != null) {
                    int u04 = eve.u0(B0(f, S2[i]) ? eve.zi : eve.y8, this.K0);
                    c8VarArr[i].d(u04, u04);
                }
                i++;
            }
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            k30 k30Var = this.I1;
            if (k30Var != null && k30Var.b()) {
                z = true;
            }
            int u05 = eve.u0(eve.y8, this.K0);
            int u06 = eve.u0(eve.z8, this.K0);
            int i2 = eve.xi;
            c8Var.f(u05, u06, eve.u0(i2, this.K0), z);
            this.H1.setSelectorColor((k30Var == null || !k30Var.b()) ? eve.u0(eve.c6, this.K0) : eve.q1(0.1f, eve.u0(i2, this.K0)));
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
        vf0 vf0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        t30 t30Var;
        n57 n57Var = MediaController.x().y0;
        if (n57Var == null) {
            if (!z) {
                this.q2 = null;
                return;
            }
        } else if (n57Var.W3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = n57Var == this.q2;
            this.q2 = n57Var;
            long j = n57Var.T;
            t7 t7Var = this.F1;
            if (j != 0 || n57Var.j1() <= -2000000000) {
                t7Var.setVisibility(4);
            } else {
                t7Var.setVisibility(0);
            }
            long E0 = n57.E0(n57Var.k);
            long j2 = n57Var.I0() != null ? n57Var.I0().id : 0L;
            boolean z3 = (E0 < 0 && rd7.w1(this.a).I2(E0)) || rd7.w1(this.a).I2(n57.E0(n57Var.k)) || n57Var.k.noforwards;
            if (z3 != this.r2) {
                this.r2 = z3;
                g30 g30Var = this.w1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g30Var.getLayoutParams();
                layoutParams.height = pm.M(((z3 || E0()) ? 0 : 52) + jq7.I2);
                g30Var.setLayoutParams(layoutParams);
                View view = this.n1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = pm.M(jq7.I2 + ((E0() || z3) ? 0 : 52));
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
            String str2 = n57Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(n57Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                sc4.I(this.a);
                file = sc4.P(n57Var.k, false, true);
            }
            Object[] objArr2 = yda.v0 && ((int) n57.E0(n57Var.k)) != 0 && n57Var.W3();
            boolean exists = file.exists();
            ImageView imageView2 = this.Y1;
            v30 v30Var = this.L1;
            w56 w56Var = this.K1;
            if (exists || objArr2 == true) {
                cr3.q(this.a).v(this);
                w56Var.setVisibility(4);
                v30Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String W0 = n57Var.W0();
                cr3.q(this.a).a(W0, null, this);
                Float s = uo5.z().s(W0);
                w56Var.a(false, s != null ? s.floatValue() : 0.0f);
                w56Var.setVisibility(0);
                v30Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            S0(n57Var, !z2);
            t30 t30Var2 = this.A1;
            vf0 vf0Var2 = !z2 ? t30Var2.a[!t30Var2.b ? 1 : 0] : t30Var2.a[t30Var2.b ? 1 : 0];
            b20 b20Var = MediaController.x().H0;
            if (!z2) {
                AnimatorSet animatorSet = t30Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                t30Var2.c = new AnimatorSet();
                boolean z4 = t30Var2.b;
                boolean z5 = !z4;
                t30Var2.b = z5;
                vf0[] vf0VarArr = t30Var2.a;
                vf0 vf0Var3 = vf0VarArr[z4 ? 1 : 0];
                vf0 vf0Var4 = vf0VarArr[z5 ? 1 : 0];
                boolean A = vf0Var3.getImageReceiver().A();
                vf0Var4.setAlpha(A ? 1.0f : 0.0f);
                vf0Var4.setScaleX(0.8f);
                vf0Var4.setScaleY(0.8f);
                vf0Var4.setVisibility(0);
                if (A) {
                    vf0Var3.bringToFront();
                } else {
                    vf0Var3.setVisibility(8);
                    vf0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(q33.g);
                ofFloat.addUpdateListener(new y30(vf0Var4, A, objArr == true ? 1 : 0));
                if (A) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(vf0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(q33.i);
                    ofFloat2.addUpdateListener(new tl(vf0Var3, vf0Var4, b));
                    ofFloat2.addListener(new g0(vf0Var3, (byte) 17));
                    t30Var = t30Var2;
                    t30Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    t30Var = t30Var2;
                    t30Var.c.play(ofFloat);
                }
                t30Var.c.start();
            }
            if (b20Var == null || (bitmap = b20Var.o) == null) {
                this.t2 = sc4.t(null, n57Var.I0());
                this.i2 = false;
                String v0 = n57Var.v0(false);
                vo5 D0 = D0(n57Var);
                if (TextUtils.isEmpty(v0)) {
                    vf0Var = vf0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (D0 != null) {
                        vf0Var.i(1, 0L, null, D0, n57Var, null, null, null);
                    } else {
                        str = null;
                        vf0Var.setImageDrawable(null);
                        vf0Var.invalidate();
                    }
                } else {
                    vo5 g = vo5.g(v0);
                    vf0Var = vf0Var2;
                    imageView = imageView2;
                    i = 8;
                    vf0Var.i(1, 0L, g, D0, n57Var, null, null, null);
                }
                str = null;
                vf0Var.invalidate();
            } else {
                vf0Var2.setImageBitmap(bitmap);
                this.t2 = null;
                this.i2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.x().G();
            bi8 bi8Var = this.Z1;
            if (G) {
                bi8Var.a(false, true);
                imageView.setContentDescription(md6.M0(2131754925, str));
            } else {
                bi8Var.a(true, true);
                imageView.setContentDescription(md6.M0(2131754926, str));
            }
            String D1 = n57Var.D1(true);
            String B1 = n57Var.B1(true);
            this.B1.setText(D1);
            this.E1.setText(B1);
            ld7 K1 = rd7.w1(this.a).K1();
            this.x1.setLoading(K1.c);
            K0(K1.b.contains(Long.valueOf(j2)));
            int P0 = (int) n57Var.P0();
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
                arrayList2.add((n57) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((n57) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    n57 n57Var2 = (n57) arrayList2.get(i5);
                    vo5 D02 = D0(n57Var2);
                    if (D02 != null) {
                        if (D02.g != null) {
                            uo5 z6 = uo5.z();
                            z6.s.b(new zn5(z6, D02.g, (byte) 4));
                        } else {
                            sc4.I(this.a).Y(D02, n57Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // ny0
    public final boolean d0(View view) {
        g30 g30Var = this.a2;
        if (view != g30Var) {
            return false;
        }
        g30Var.layout(0, 0, g30Var.getMeasuredWidth(), g30Var.getMeasuredHeight());
        return true;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e40 e40Var;
        n57 messageObject;
        e40 e40Var2;
        n57 messageObject2;
        n57 n57Var;
        int i3 = jq7.j2;
        int i4 = jq7.h2;
        int i5 = jq7.i2;
        l30 l30Var = this.q1;
        if (i == i3 || i == i5 || i == i4) {
            W0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = l30Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = l30Var.getChildAt(i6);
                    if ((childAt instanceof e40) && (messageObject = (e40Var = (e40) childAt).getMessageObject()) != null && (n57.f5(messageObject.k) || messageObject.W3())) {
                        e40Var.b(false, true);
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
                if (((n57) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = l30Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = l30Var.getChildAt(i7);
                    if ((childAt2 instanceof e40) && (messageObject2 = (e40Var2 = (e40) childAt2).getMessageObject()) != null && (n57.f5(messageObject2.k) || messageObject2.W3())) {
                        e40Var2.b(false, true);
                    }
                }
            }
            rg2 rg2Var = this.G1;
            if (rg2Var != null) {
                rg2Var.a(up.x());
                return;
            }
            return;
        }
        if (i == jq7.g2) {
            n57 n57Var2 = MediaController.x().y0;
            if (n57Var2 == null || !n57Var2.W3()) {
                return;
            }
            S0(n57Var2, false);
            return;
        }
        if (i == jq7.S4) {
            R0(true);
            return;
        }
        int i8 = jq7.M0;
        c40 c40Var = this.s1;
        if (i == i8) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            c40Var.f();
            return;
        }
        if (i == jq7.N0) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            c40Var.f();
            if (yda.K0) {
                l30Var.I0();
                int intValue = ((Integer) objArr[0]).intValue();
                h66 h66Var = this.r1;
                h66Var.K0();
                int M0 = h66Var.M0();
                if (M0 != -1) {
                    View m = h66Var.m(M0);
                    h66Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == jq7.a2) {
            if (((String) objArr[0]).equals(this.t2)) {
                W0(false);
                this.i2 = true;
                return;
            }
            return;
        }
        if (i != jq7.Z1) {
            if (i == jq7.b4) {
                W0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.t2) || (n57Var = MediaController.x().y0) == null) {
            return;
        }
        if (!this.i2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                r13 = MediaController.x().p0 ? sc4.I(this.a).v(this.t2, n57Var.b0) : 1.0f;
                this.h2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            eoa eoaVar = this.g2;
            eoaVar.m.i = r13 * 1000.0f;
            eoaVar.h();
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        jq7.f(this.a).n(this, jq7.h2);
        jq7.f(this.a).n(this, jq7.i2);
        jq7.f(this.a).n(this, jq7.j2);
        jq7.f(this.a).n(this, jq7.g2);
        jq7.f(this.a).n(this, jq7.a2);
        jq7.f(this.a).n(this, jq7.Z1);
        jq7.f(this.a).n(this, jq7.M0);
        jq7.f(this.a).n(this, jq7.N0);
        jq7.f(this.a).n(this, jq7.b4);
        jq7.e().n(this, jq7.S4);
        cr3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
    }

    @Override // ny0
    public final boolean e0(View view) {
        g30 g30Var = this.a2;
        if (view != g30Var) {
            return false;
        }
        ey0 ey0Var = this.c;
        g30Var.measure(View.MeasureSpec.makeMeasureSpec(ey0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ey0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // ar3
    public final void f(long j, long j2) {
        this.K1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // ar3
    public final int getObserverTag() {
        return this.x2;
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                A0();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && im2.h(eve.u0(eve.b5, this.K0)) > 0.699999988079071d;
                if (z != this.E2) {
                    this.E2 = z;
                    pm.q3(this, z);
                }
            }
        } catch (Exception e3) {
            xc4.g(e3, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        s30 s30Var = this.l1;
        if (s30Var != null && s30Var.r0) {
            s30Var.t(true);
        } else if (this.a2.getTag() != null) {
            M0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        R2 = this;
    }

    public final void updateColors() {
        t7 t7Var = this.N1;
        if (t7Var != null) {
            int u0 = eve.u0(!B0(MediaController.x().u0, 1.0f) ? eve.zi : eve.r7, this.K0);
            hna hnaVar = this.O1;
            if (hnaVar != null) {
                hnaVar.a.u(u0);
                Paint paint = hnaVar.b;
                if (paint != null) {
                    paint.setColor(u0);
                }
            }
            t7Var.setBackground(eve.d0(u0 & 436207615, 1, pm.M(14.0f)));
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            k30 k30Var = this.I1;
            boolean z = k30Var != null && k30Var.b();
            int u02 = eve.u0(eve.y8, this.K0);
            int u03 = eve.u0(eve.z8, this.K0);
            int i = eve.xi;
            c8Var.f(u02, u03, eve.u0(i, this.K0), z);
            this.H1.setSelectorColor((k30Var == null || !k30Var.b()) ? eve.u0(eve.c6, this.K0) : eve.q1(0.1f, eve.u0(i, this.K0)));
        }
    }

    @Override // ny0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.Aj));
        hashSet.add(Integer.valueOf(eve.Ej));
        hashSet.add(Integer.valueOf(eve.Dj));
        hashSet.add(Integer.valueOf(eve.Td));
        hashSet.add(Integer.valueOf(eve.Ud));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.gd));
        hashSet.add(Integer.valueOf(eve.fd));
        hashSet.add(Integer.valueOf(eve.Ue));
        hashSet.add(Integer.valueOf(eve.yc));
        hashSet.add(Integer.valueOf(eve.Te));
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final uv5 z0(uv5 uv5Var, n57 n57Var) {
        ld7 K1 = rd7.w1(this.a).K1();
        dsb I0 = n57Var.I0();
        long j = I0 != null ? I0.id : 0L;
        uv5 M = uv5Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, md6.M0(2131753710, null), new io1(uv5Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, md6.M0(2131753867, null), new z20(this, n57Var, uv5Var, b), !K1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, md6.M0(2131753864, null), new z20(this, n57Var, uv5Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, md6.M0(2131753868, null), new z20(this, n57Var, uv5Var, (byte) 2), false);
        M.k();
        M.p(12, pm.M(200.0f), md6.M0(2131753869, null));
        return M;
    }

    @Override // ar3
    public final void F(boolean z) {
    }

    @Override // ar3
    public final void T(String str) {
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }
}
