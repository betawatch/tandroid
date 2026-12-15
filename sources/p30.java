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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class p30 extends vy0 implements ov7, jt3 {
    public static p30 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final v20 A1;
    public long A2;
    public final g30 B1;
    public boolean B2;
    public final t7 C1;
    public float C2;
    public final oj2 D1;
    public final p1 D2;
    public c8 E1;
    public a30 E2;
    public final w20 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final eb6 H1;
    public final c30 H2;
    public final h30 I1;
    public ValueAnimator I2;
    public final wva J1;
    public int J2;
    public final t7 K1;
    public boolean K2;
    public final pya L1;
    public int L2;
    public final x7 M1;
    public int M2;
    public boolean N1;
    public int N2;
    public final c8[] O1;
    public final TextView P1;
    public final t7 Q1;
    public final c8 R1;
    public final c8 S1;
    public final c8 T1;
    public final c8 U1;
    public final ImageView V1;
    public final ho8 W1;
    public final s20 X1;
    public final mf0 Y1;
    public final t7 Z1;
    public final t7 a2;
    public boolean b2;
    public final View[] c2;
    public final nza d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final e30 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public hj7 l2;
    public boolean m1;
    public ArrayList m2;
    public final x20 n1;
    public bb7 n2;
    public final ob6 o1;
    public boolean o2;
    public final o30 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final s20 t1;
    public int t2;
    public final o61 u1;
    public final int u2;
    public final o61 v1;
    public final LaunchActivity v2;
    public final z06 w1;
    public int w2;
    public final f30 x1;
    public float x2;
    public final g30 y1;
    public int y2;
    public final u20 z1;
    public long z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p30(Activity activity, final ayb aybVar) {
        super(1, aybVar, (Context) activity, true);
        int i;
        s6 s6Var;
        TLRPC.User X1;
        byte b = 1;
        c8[] c8VarArr = new c8[6];
        this.O1 = c8VarArr;
        View[] viewArr = new View[5];
        this.c2 = viewArr;
        this.g2 = true;
        this.h2 = -1;
        this.p2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.x2 = -1.0f;
        this.C2 = -1.0f;
        this.D2 = new p1(this, (byte) 5);
        this.H2 = new c30(this);
        this.n = true;
        G();
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null) {
            i = bb7Var.K1;
            this.a = i;
        } else {
            i = glc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = lt3.q(i).k();
        sv7.f(this.a).b(this, sv7.h2);
        sv7.f(this.a).b(this, sv7.i2);
        sv7.f(this.a).b(this, sv7.j2);
        sv7.f(this.a).b(this, sv7.g2);
        sv7.f(this.a).b(this, sv7.a2);
        sv7.f(this.a).b(this, sv7.Z1);
        sv7.f(this.a).b(this, sv7.M0);
        sv7.f(this.a).b(this, sv7.N0);
        sv7.f(this.a).b(this, sv7.Y3);
        sv7.e().b(this, sv7.O4);
        d30 d30Var = new d30(this, activity);
        this.b = d30Var;
        final byte b2 = 0;
        d30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        e30 e30Var = new e30(this, activity, aybVar, b2);
        this.i1 = e30Var;
        e30Var.setBackgroundColor(0);
        e30Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = eyb.xj;
        gzb.l(e30Var, 1, i3, aybVar);
        gzb.l(e30Var, 3, eyb.wj, aybVar);
        gzb.l(e30Var, 5, i3, aybVar);
        gzb.l(e30Var, 6, eyb.yj, aybVar);
        e30Var.setOccupyStatusBar(true);
        s6 x = e30Var.x();
        x.setLayoutParams(j3f.e(-1, -1, sv7.D1));
        View view = new View(activity);
        this.h1 = view;
        gzb.h(eyb.b5, aybVar, view);
        e30Var.addView(view, 0, j3f.e(-1, -1, sv7.D1));
        view.setAlpha(0.0f);
        e30Var.setAlpha(0.0f);
        e30Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.k1 = view3;
        gzb.h(eyb.P5, aybVar, view3);
        s20 s20Var = new s20(this, activity, (byte) 2);
        this.t1 = s20Var;
        f30 f30Var = new f30(this, activity);
        this.x1 = f30Var;
        s20Var.addView(f30Var, j3f.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        g30 g30Var = new g30(this, activity, activity, b2);
        this.y1 = g30Var;
        s20Var.addView(g30Var, j3f.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        g30 g30Var2 = new g30(this, activity, activity, b);
        this.B1 = g30Var2;
        s20Var.addView(g30Var2, j3f.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        h30 h30Var = new h30(this, activity, aybVar);
        this.I1 = h30Var;
        h30Var.setLineWidth(4);
        h30Var.setDelegate(new zv9((Object) this, (byte) 7));
        h30Var.setReportChanges(true);
        s20Var.addView(h30Var, j3f.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        nza nzaVar = new nza(new vo4(0.0f));
        oza ozaVar = new oza();
        ozaVar.b(750.0f);
        ozaVar.a(1.0f);
        nzaVar.m = ozaVar;
        nzaVar.b(new p20(this, b2));
        this.d2 = nzaVar;
        eb6 eb6Var = new eb6(activity);
        this.H1 = eb6Var;
        eb6Var.setVisibility(4);
        gzb.h(eyb.Cj, aybVar, eb6Var);
        eb6Var.setProgressColor(eyb.u0(eyb.Ej, this.H0));
        s20Var.addView(eb6Var, j3f.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        wva wvaVar = new wva(activity);
        this.J1 = wvaVar;
        wvaVar.setTextSize(12);
        wvaVar.l("0:00", false);
        int i4 = eyb.Bj;
        gzb.W(wvaVar, i4, aybVar);
        wvaVar.setImportantForAccessibility(2);
        s20Var.addView(wvaVar, j3f.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        gzb.X(textView, i4, aybVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        s20Var.addView(textView, j3f.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, eyb.u0(i4, this.H0), false, aybVar);
        this.K1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-bm.M(224.0f));
        t7Var.setContentDescription(ii6.M0(2131754800, null));
        t7Var.setDelegate(new c20(this, b2));
        pya pyaVar = new pya();
        this.L1 = pyaVar;
        t7Var.setIcon(pyaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), aybVar);
        this.M1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new d20(this, b2));
        c8VarArr[0] = t7Var.e(0, R.drawable.msg_speed_slow, ii6.M0(2131744826, null));
        c8VarArr[1] = t7Var.e(1, R.drawable.msg_speed_normal, ii6.M0(2131744827, null));
        c8VarArr[2] = t7Var.e(2, R.drawable.msg_speed_medium, ii6.M0(2131744828, null));
        c8VarArr[3] = t7Var.e(3, R.drawable.msg_speed_fast, ii6.M0(2131744830, null));
        c8VarArr[4] = t7Var.e(4, R.drawable.msg_speed_veryfast, ii6.M0(2131744824, null));
        c8VarArr[5] = t7Var.e(5, R.drawable.msg_speed_superfast, ii6.M0(2131744825, null));
        if (bm.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(bm.M(8.0f));
        t7Var.setAdditionalYOffset(-bm.M(400.0f));
        t7Var.setShowedFromBottom(true);
        s20Var.addView(t7Var, j3f.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new v0(this, aybVar, b));
        Q0(false);
        s20 s20Var2 = new s20(this, activity, b2);
        s20Var.addView(s20Var2, j3f.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, aybVar);
        this.Q1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-bm.M(166.0f));
        int i5 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i5, this.H0), 1, bm.M(18.0f));
        czb M = gzb.M(i5);
        t7Var2.setBackground(c0);
        gzb.j(t7Var2, c0, null, M, aybVar);
        s20Var2.addView(t7Var2, j3f.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: e20
            public final /* synthetic */ p30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b3 = b2;
                p30 p30Var = this.b;
                switch (b3) {
                    case 0:
                        p30Var.T0();
                        p30Var.Q1.U(null, null);
                        break;
                    default:
                        w20 w20Var = p30Var.F1;
                        bb7 bb7Var2 = MediaController.y().v0;
                        if (bb7Var2 != null) {
                            char c = 1;
                            t06 J = t06.J(p30Var.c, p30Var.H0, view4, true);
                            t06 y0 = p30Var.y0(J, bb7Var2);
                            byte b4 = 0;
                            if (!p30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, ii6.M0(2131753902, null), new j20(J, y0, b4), !p30Var.o2);
                                if (!p30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, ii6.M0(2131750541, null), new k20(p30Var, J, b4), !p30Var.o2);
                            J.l(R.drawable.msg_shareout, ii6.M0(2131745093, null), new k20(p30Var, J, c == true ? 1 : 0), !p30Var.o2);
                            J.l(R.drawable.msg_message, ii6.M0(2131744976, null), new k20(p30Var, J, (byte) 2), bb7Var2.f1() > 0);
                            if (p30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                p30Var.E1 = c8Var;
                                c8Var.k(ii6.M0(2131743147, null), R.drawable.menu_video_chromecast, null);
                                p30Var.E1.setOnClickListener(new t(p30Var, J, (byte) 20));
                                bm.E2(w20Var);
                                p30Var.E1.addView(w20Var, 0, j3f.c(-1.0f, -1));
                                p30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new k20(p30Var, J, (byte) 3), ii6.M0(2131746287, null), p30Var.D0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.R1 = t7Var2.e(3, R.drawable.player_new_repeatone, ii6.M0(2131745913, null));
        this.S1 = t7Var2.e(4, R.drawable.player_new_repeatall, ii6.M0(2131745916, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.T1 = t7Var2.e(2, R.drawable.player_new_shuffle, ii6.M0(2131744956, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.U1 = t7Var2.e(1, R.drawable.player_new_order, ii6.M0(2131745666, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new c20(this, b));
        int i6 = eyb.Fj;
        int u0 = eyb.u0(i6, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        u20 u20Var = new u20(this, activity, scaledTouchSlop);
        this.z1 = u20Var;
        viewArr[1] = u20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        u20Var.setScaleType(scaleType);
        u20Var.f(R.raw.player_prev, 20, 20, null);
        u20Var.h(u0, "Triangle 3");
        u20Var.h(u0, "Triangle 4");
        u20Var.h(u0, "Rectangle 4");
        xv9 c02 = eyb.c0(eyb.u0(i5, this.H0), 1, bm.M(22.0f));
        czb M2 = gzb.M(i5);
        u20Var.setBackground(c02);
        gzb.j(u20Var, c02, null, M2, aybVar);
        s20Var2.addView(u20Var, j3f.e(48, 48, 51));
        u20Var.setContentDescription(ii6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        ho8 ho8Var = new ho8(28);
        this.W1 = ho8Var;
        imageView.setImageDrawable(ho8Var);
        ho8Var.a(!MediaController.y().G(), false);
        gzb.s(imageView, i6, aybVar, PorterDuff.Mode.MULTIPLY);
        xv9 c03 = eyb.c0(eyb.u0(i5, this.H0), 1, bm.M(24.0f));
        czb M3 = gzb.M(i5);
        imageView.setBackground(c03);
        gzb.j(imageView, c03, null, M3, aybVar);
        s20Var2.addView(imageView, j3f.e(48, 48, 51));
        imageView.setOnClickListener(new f20((byte) 0));
        v20 v20Var = new v20(this, activity, scaledTouchSlop);
        this.A1 = v20Var;
        viewArr[3] = v20Var;
        v20Var.setScaleType(scaleType);
        v20Var.f(R.raw.player_prev, 20, 20, null);
        v20Var.h(u0, "Triangle 3");
        v20Var.h(u0, "Triangle 4");
        v20Var.h(u0, "Rectangle 4");
        v20Var.setRotation(180.0f);
        xv9 c04 = eyb.c0(eyb.u0(i5, this.H0), 1, bm.M(22.0f));
        czb M4 = gzb.M(i5);
        v20Var.setBackground(c04);
        gzb.j(v20Var, c04, null, M4, aybVar);
        s20Var2.addView(v20Var, j3f.e(48, 48, 51));
        v20Var.setContentDescription(ii6.M0(2131747896, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, aybVar);
        this.C1 = t7Var3;
        viewArr[4] = t7Var3;
        oj2 oj2Var = new oj2(activity, R.drawable.ic_ab_other, aybVar);
        this.D1 = oj2Var;
        t7Var3.setIcon(oj2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-bm.M(197.0f));
        final byte b3 = 1;
        xv9 c05 = eyb.c0(eyb.u0(i5, this.H0), 1, bm.M(18.0f));
        czb M5 = gzb.M(i5);
        t7Var3.setBackground(c05);
        gzb.j(t7Var3, c05, null, M5, aybVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: e20
            public final /* synthetic */ p30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                p30 p30Var = this.b;
                switch (b32) {
                    case 0:
                        p30Var.T0();
                        p30Var.Q1.U(null, null);
                        break;
                    default:
                        w20 w20Var = p30Var.F1;
                        bb7 bb7Var2 = MediaController.y().v0;
                        if (bb7Var2 != null) {
                            char c = 1;
                            t06 J = t06.J(p30Var.c, p30Var.H0, view4, true);
                            t06 y0 = p30Var.y0(J, bb7Var2);
                            byte b4 = 0;
                            if (!p30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, ii6.M0(2131753902, null), new j20(J, y0, b4), !p30Var.o2);
                                if (!p30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, ii6.M0(2131750541, null), new k20(p30Var, J, b4), !p30Var.o2);
                            J.l(R.drawable.msg_shareout, ii6.M0(2131745093, null), new k20(p30Var, J, c == true ? 1 : 0), !p30Var.o2);
                            J.l(R.drawable.msg_message, ii6.M0(2131744976, null), new k20(p30Var, J, (byte) 2), bb7Var2.f1() > 0);
                            if (p30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                p30Var.E1 = c8Var;
                                c8Var.k(ii6.M0(2131743147, null), R.drawable.menu_video_chromecast, null);
                                p30Var.E1.setOnClickListener(new t(p30Var, J, (byte) 20));
                                bm.E2(w20Var);
                                p30Var.E1.addView(w20Var, 0, j3f.c(-1.0f, -1));
                                p30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new k20(p30Var, J, (byte) 3), ii6.M0(2131746287, null), p30Var.D0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        s20Var2.addView(t7Var3, j3f.e(48, 48, 51));
        w20 w20Var = new w20(this, activity, (byte) 0);
        this.F1 = w20Var;
        this.G1 = true;
        try {
            w20Var.setRouteSelector(we1.c(activity).a());
        } catch (Exception e) {
            cg4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        oj2 oj2Var2 = this.D1;
        if (oj2Var2 != null) {
            oj2Var2.a(gp.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new c20(this, (byte) 2));
        this.C1.setContentDescription(ii6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, j3f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        gzb.s(imageView2, eyb.Q5, aybVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, j3f.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i8 = eyb.R5;
        gzb.X(textView2, i8, aybVar);
        textView2.setGravity(17);
        textView2.setText(ii6.M0(2131747889, null));
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView2, j3f.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        gzb.X(textView3, i8, aybVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView3, j3f.t(-2, -2, 17, 0, 6, 0, 0));
        x20 x20Var = new x20(this, activity);
        this.n1 = x20Var;
        x20Var.setClipToPadding(false);
        getContext();
        ob6 ob6Var = new ob6(1, false);
        this.o1 = ob6Var;
        x20Var.setLayoutManager(ob6Var);
        x20Var.setHorizontalScrollBarEnabled(false);
        x20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(x20Var, j3f.e(-1, -1, 51));
        o30 o30Var = new o30(this, activity);
        this.p1 = o30Var;
        x20Var.setAdapter(o30Var);
        gzb.l(x20Var, 21, eyb.u5, aybVar);
        x20Var.setOnItemClickListener(new m5((byte) 1));
        x20Var.setOnItemLongClickListener(new c20(this, (byte) 3));
        x20Var.setOnScrollListener(new y(this, (byte) 5));
        o61 o61Var = new o61(aybVar, activity, true);
        o61Var.setRoundRadius(24);
        this.u1 = o61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new ip2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ii6.M0(2131753910, null));
        o61Var.setText(spannableStringBuilder);
        o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: r20
            public final /* synthetic */ p30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                ayb aybVar2 = aybVar;
                p30 p30Var = this.b;
                switch (b5) {
                    case 0:
                        bb7 bb7Var2 = MediaController.y().v0;
                        if (bb7Var2 != null && p30Var.v2 != null) {
                            p30Var.G0(bb7Var2, true, new vc((byte) 10), false);
                            p30Var.J0(true);
                            zu2.u(null, 2131753898, new m41((FrameLayout) p30Var.b, aybVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        bb7 bb7Var3 = MediaController.y().v0;
                        if (bb7Var3 != null && p30Var.v2 != null) {
                            p30Var.G0(bb7Var3, false, new vc((byte) 10), false);
                            p30Var.J0(false);
                            zu2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, aybVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(o61Var, j3f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        o61 o61Var2 = new o61(aybVar, activity, true);
        o61Var2.setRoundRadius(24);
        o61Var2.e();
        this.v1 = o61Var2;
        o61Var2.setText(ii6.M0(2131753903, null));
        o61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: r20
            public final /* synthetic */ p30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                ayb aybVar2 = aybVar;
                p30 p30Var = this.b;
                switch (b52) {
                    case 0:
                        bb7 bb7Var2 = MediaController.y().v0;
                        if (bb7Var2 != null && p30Var.v2 != null) {
                            p30Var.G0(bb7Var2, true, new vc((byte) 10), false);
                            p30Var.J0(true);
                            zu2.u(null, 2131753898, new m41((FrameLayout) p30Var.b, aybVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        bb7 bb7Var3 = MediaController.y().v0;
                        if (bb7Var3 != null && p30Var.v2 != null) {
                            p30Var.G0(bb7Var3, false, new vc((byte) 10), false);
                            p30Var.J0(false);
                            zu2.u(null, 2131753897, new m41((FrameLayout) p30Var.b, aybVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(o61Var2, j3f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        hj7 hj7Var = MediaController.y().R0;
        this.l2 = hj7Var;
        boolean z = hj7Var != null;
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = D0();
        this.m2 = MediaController.y().S0;
        if (D0()) {
            s6Var = x;
            this.Z1 = s6Var.a(8, R.drawable.msg_add);
        } else {
            s6Var = x;
        }
        t7 a = s6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(ii6.M0(2131745476, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(ii6.M0(2131745476, null));
        int i9 = eyb.xj;
        gzb.X(searchField, i9, aybVar);
        gzb.D(searchField, eyb.Bj, aybVar);
        gzb.l(searchField, 30, i9, aybVar);
        if (z) {
            x20Var.y1();
            o0(eyb.u0(eyb.U6, aybVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            c30 c30Var = this.H2;
            e30 e30Var2 = this.i1;
            Float valueOf = Float.valueOf(0.0f);
            c30Var.getClass();
            c30Var.a(e30Var2, valueOf);
        }
        boolean z2 = this.m2.size() > 1;
        o30Var.h = z2;
        if (z2) {
            x20Var.setVisibility(0);
            x20Var.setTranslationY(0.0f);
        } else {
            x20Var.setVisibility(8);
            x20Var.setTranslationY(bm.q.y);
        }
        o30Var.f();
        this.i1.setTitle(ii6.M0(2131753937, null));
        hj7 hj7Var2 = this.l2;
        if (hj7Var2 != null) {
            long j = hj7Var2.b;
            long e2 = glc.h(this.a).e();
            e30 e30Var3 = this.i1;
            if (j == e2) {
                e30Var3.setTitle(ii6.M0(2131746285, null));
            } else {
                e30Var3.setTitle(ii6.a0(null, null, 2131746286, si3.s(this.l2.b)));
            }
        } else if (bb7Var != null && MediaController.y().D0 == null) {
            long B0 = bb7.B0(bb7Var.k);
            boolean B = si3.B(B0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = mj7.s1(i10).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = mj7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(by2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == glc.h(i10).e()) {
                long Q1 = bb7Var.Q1();
                e30 e30Var4 = this.i1;
                if (Q1 == 2666000) {
                    e30Var4.setTitle(ii6.M0(2131754237, null));
                } else {
                    e30Var4.setTitle(ii6.M0(2131745541, null));
                }
            } else {
                boolean D = si3.D(B0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User X12 = mj7.s1(i11).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(by2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = mj7.s1(i11).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            o61Var.setVisibility(8);
            o61Var2.setVisibility(8);
            z06 z06Var = new z06(new z20(this, (byte) 0));
            this.w1 = z06Var;
            z06Var.h(x20Var);
        }
        this.b.addView(this.t1, j3f.e(-1, ((D0() || this.o2) ? 0 : 52) + sv7.I2, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, bm.h1(), 83));
        ((FrameLayout.LayoutParams) this.t1.getLayoutParams()).height = bm.M(((D0() || this.o2) ? 0 : 52) + sv7.I2);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = bm.M(sv7.I2 + ((D0() || this.o2) ? 0 : 52));
        this.b.addView(this.j1, j3f.c(3.0f, -1));
        this.b.addView(this.i1);
        s20 s20Var3 = new s20(this, activity, (byte) 1);
        this.X1 = s20Var3;
        s20Var3.setAlpha(0.0f);
        s20Var3.setVisibility(4);
        this.c.addView(s20Var3);
        mf0 mf0Var = new mf0(activity);
        this.Y1 = mf0Var;
        mf0Var.setAspectFit(true);
        mf0Var.setRoundRadius(bm.M(8.0f));
        mf0Var.setScaleX(0.9f);
        mf0Var.setScaleY(0.9f);
        s20Var3.addView(mf0Var, j3f.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && o30Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        O0();
    }

    public static boolean A0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static tt5 C0(bb7 bb7Var) {
        TLRPC.Document F0 = bb7Var.F0();
        TLRPC.PhotoSize x = F0 != null ? xf4.x(F0.thumbs, 360, false, null, false) : null;
        if (!(x instanceof TLRPC.TL_photoSize) && !(x instanceof TLRPC.TL_photoSizeProgressive)) {
            x = null;
        }
        if (x != null) {
            return tt5.c(x, F0);
        }
        String u0 = bb7Var.u0(true);
        if (u0 != null) {
            return tt5.g(u0);
        }
        return null;
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final void B0(bb7 bb7Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = glc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = jo4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        om3 om3Var = new om3(j);
        if (bb7Var.f1() >= 0) {
            t = jo4.t(bb7Var);
            tL_document = null;
        } else {
            if (!(bb7Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) bb7Var.F0();
            t = null;
        }
        om3Var.E2 = new mu((Object) this, (Object) t, (Object) tL_document, (Object) bb7Var, (byte) 1);
        launchActivity.t0(om3Var);
        dismiss();
    }

    public final boolean D0() {
        hj7 hj7Var = this.l2;
        return hj7Var != null && hj7Var.b == glc.h(this.a).e();
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var == null || (launchActivity = this.v2) == null) {
            return;
        }
        if (i == 1) {
            B0(bb7Var);
            return;
        }
        if (i == 2) {
            K0(bb7Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                F0(bb7Var);
                return;
            }
            if (i == 6) {
                vj2.s().M(MediaController.y().w());
                this.F1.performClick();
                return;
            } else {
                if (i == 7) {
                    G0(bb7Var, false, new g20(this, bb7Var, b), false);
                    return;
                }
                if (i == 8) {
                    raa raaVar = new raa(getContext(), true, null, new i20(this, b), null);
                    raaVar.Y1 = true;
                    raaVar.Q1 = false;
                    raaVar.f2.O(true);
                    raaVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = glc.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = bb7.B0(bb7Var.k);
        if (si3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (si3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = mj7.s1(this.a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", bb7Var.f1());
        sv7.f(this.a).k(sv7.s, new Object[0]);
        launchActivity.u0(new gw1(bundle), false, false);
        dismiss();
    }

    public final void F0(bb7 bb7Var) {
        if (Build.VERSION.SDK_INT <= 28 || o21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = xf4.C(bb7Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = bb7Var.T0();
        }
        String str = C;
        String str2 = bb7Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !ds1.u(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            xf4.H(this.a);
            str2 = xf4.O(bb7Var.k, false, true).toString();
        }
        String str3 = bb7Var.F0() != null ? bb7Var.F0().mime_type : "";
        MediaController.b0(str2, this.v2, 3, str, str3, new i20(this, b));
    }

    public final void G0(bb7 bb7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = bb7Var.F0();
        if (F0 == null) {
            return;
        }
        long j = F0.id;
        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
        tL_account_saveMusic.unsave = !z;
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tL_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = j;
        tL_inputDocument.access_hash = F0.access_hash;
        byte[] bArr = F0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new m20(this, z2, bb7Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H0(boolean z) {
        bb7 bb7Var = MediaController.y().v0;
        boolean z2 = false;
        if (bb7Var != null) {
            if (z) {
                x20 x20Var = this.n1;
                int childCount = x20Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = x20Var.getChildAt(i);
                    if (!(childAt instanceof q30) || ((q30) childAt).getMessageObject() != bb7Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.m2.indexOf(bb7Var);
            if (this.k2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = hoa.K0;
                z2 = true;
                ob6 ob6Var = this.o1;
                if (z3) {
                    ob6Var.m0(indexOf);
                    return true;
                }
                ob6Var.m0(this.m2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void I0(c8 c8Var, boolean z) {
        if (z) {
            int i = eyb.Gj;
            c8Var.setTextColor(eyb.u0(i, this.H0));
            c8Var.setIconColor(eyb.u0(i, this.H0));
        } else {
            int i2 = eyb.y8;
            c8Var.setTextColor(eyb.u0(i2, this.H0));
            c8Var.setIconColor(eyb.u0(i2, this.H0));
        }
    }

    public final void J0(final boolean z) {
        boolean D0 = D0();
        o61 o61Var = this.v1;
        o61 o61Var2 = this.u1;
        if (D0 || this.o2) {
            o61Var2.setVisibility(8);
            o61Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        o61Var2.setVisibility(0);
        o61Var.setVisibility(0);
        ViewPropertyAnimator duration = o61Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        f73 f73Var = f73.h;
        duration.setInterpolator(f73Var).withEndAction(new Runnable(this) { // from class: h20
            public final /* synthetic */ p30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                p30 p30Var = this.b;
                switch (b2) {
                    case 0:
                        p30Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        p30Var.v1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        o61Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(f73Var).withEndAction(new Runnable(this) { // from class: h20
            public final /* synthetic */ p30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                p30 p30Var = this.b;
                switch (b22) {
                    case 0:
                        p30Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        p30Var.v1.setVisibility(z2 ? 0 : 8);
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
    public final void K0(bb7 bb7Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(bb7Var.k.attachPath)) {
                file = new File(bb7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                xf4.H(this.a);
                file = xf4.O(bb7Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.v2);
                alertDialog$Builder.a.S = ii6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ii6.M0(2131747473, null), null);
                alertDialog$Builder.a.U = ii6.M0(2131746860, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(bb7Var.u1());
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    Context context = a.b;
                    a.d();
                    intent.putExtra("android.intent.extra.STREAM", FileProvider.c(context, "org.telegram.messenger.beta.provider", file));
                    intent.setFlags(1);
                } catch (Exception unused) {
                    intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                }
            } else {
                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
            }
            this.v2.startActivityForResult(Intent.createChooser(intent, ii6.M0(2131745093, null)), 500);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // vy0
    public final int L() {
        s20 s20Var = this.t1;
        if (s20Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return s20Var.getMeasuredHeight() + this.r0;
        }
        int M = bm.M(13.0f);
        int translationY = (int) (this.n1.getTranslationY() + ((this.p2 - this.r0) - M));
        if (this.r0 + translationY < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
            float M2 = bm.M(4.0f) + M;
            translationY -= (int) ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + bm.m);
    }

    public final void L0(boolean z, boolean z2) {
        byte b = 1;
        mf0 mf0Var = this.Y1;
        s20 s20Var = this.X1;
        if (z) {
            if (s20Var.getVisibility() == 0 || this.b2) {
                return;
            }
            s20Var.setTag(1);
            f30 f30Var = this.x1;
            mf0Var.setImageBitmap(f30Var.a[f30Var.b ? 1 : 0].getImageReceiver().n());
            this.b2 = true;
            k3a.d(new d20(this, b));
            s20Var.setVisibility(0);
            s20Var.animate().alpha(1.0f).setDuration(180L).setListener(new b30(this, (byte) 0)).start();
            mf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (s20Var.getVisibility() != 0) {
            return;
        }
        s20Var.setTag(null);
        if (z2) {
            this.b2 = true;
            s20Var.animate().alpha(0.0f).setDuration(180L).setListener(new b30(this, b)).start();
            mf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            s20Var.setAlpha(0.0f);
            s20Var.setVisibility(4);
            mf0Var.setImageBitmap(null);
            mf0Var.setScaleX(0.9f);
            mf0Var.setScaleY(0.9f);
        }
    }

    public final void M0(q30 q30Var, bb7 bb7Var) {
        byte b = 1;
        t06 J = t06.J(this.c, this.H0, q30Var, true);
        byte b2 = 3;
        if (D0()) {
            J.l(R.drawable.msg_forward, ii6.M0(2131750541, null), new l20(this, J, bb7Var, b2), !this.o2);
            J.l(R.drawable.msg_shareout, ii6.M0(2131745093, null), new l20(this, J, bb7Var, (byte) 4), !this.o2);
            J.b(R.drawable.msg_delete, ii6.M0(2131751557, null), new l20(this, bb7Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, ii6.M0(2131753902, null), new j20(J, y0(J, bb7Var), b), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, ii6.M0(2131750541, null), new l20(this, J, bb7Var, (byte) 6), !this.o2);
            J.l(R.drawable.msg_share, ii6.M0(2131745093, null), new l20(this, J, bb7Var, (byte) 7), !this.o2);
            J.l(R.drawable.msg_view_file, ii6.M0(2131744976, null), new g20(this, bb7Var, b), bb7Var.f1() > 0);
        }
        J.Y(ii6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void N0() {
        if (this.w2 == 1) {
            this.z2 = System.currentTimeMillis();
            this.x2 = MediaController.y().v0.b0;
            p1 p1Var = this.D2;
            bm.r(p1Var);
            bm.f3(p1Var);
        }
    }

    public final void O0() {
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.t1.getVisibility() == 0 ? bm.M(150.0f) : -bm.M(30.0f))) / 2);
    }

    @Override // vy0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 0);
        int i = eyb.xj;
        arrayList.add(new izb(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        int i2 = eyb.Bj;
        arrayList.add(new izb(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (hzb) null, eyb.b5));
        arrayList.add(new izb(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.Ej));
        int i3 = eyb.q7;
        t7 t7Var = this.K1;
        arrayList.add(new izb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i3));
        arrayList.add(new izb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.r7));
        int i4 = eyb.Fj;
        t7 t7Var2 = this.Q1;
        arrayList.add(new izb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new izb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, eyb.Gj));
        int i5 = eyb.y8;
        arrayList.add(new izb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i5));
        int i6 = eyb.A8;
        arrayList.add(new izb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i6));
        t7 t7Var3 = this.C1;
        arrayList.add(new izb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new izb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i5));
        arrayList.add(new izb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i6));
        u20 u20Var = this.z1;
        arrayList.add(new izb(u20Var, new eb9[]{u20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new izb(u20Var, new eb9[]{u20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new izb(u20Var, new eb9[]{u20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = eyb.c6;
        arrayList.add(new izb(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i7));
        arrayList.add(new izb(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i7));
        v20 v20Var = this.A1;
        arrayList.add(new izb(v20Var, new eb9[]{v20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new izb(v20Var, new eb9[]{v20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new izb(v20Var, new eb9[]{v20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new izb(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i7));
        int i8 = eyb.R5;
        arrayList.add(new izb(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i8));
        arrayList.add(new izb(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i8));
        arrayList.add(new izb(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.W6));
        arrayList.add(new izb(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.b6));
        g30 g30Var = this.y1;
        arrayList.add(new izb(g30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(g30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        g30 g30Var2 = this.B1;
        arrayList.add(new izb(g30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(g30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.rj));
        return arrayList;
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
    public final void P0() {
        Integer num;
        int k;
        float min;
        AnimatorSet animatorSet;
        boolean z;
        x20 x20Var = this.n1;
        if (x20Var.getChildCount() <= 0) {
            int paddingTop = x20Var.getPaddingTop();
            this.p2 = paddingTop;
            x20Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = x20Var.getChildAt(0);
        of9 of9Var = (of9) x20Var.I(childAt);
        int top = childAt instanceof q30 ? childAt.getTop() : childAt.getBottom();
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || of9Var == null || of9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= bm.M(12.0f);
        e30 e30Var = this.i1;
        Object tag = e30Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                e30Var.setTag(num);
                animatorSet = this.r2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.r2 = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.r2 = animatorSet2;
                z = this.j2;
                byte b = 2;
                View view = this.j1;
                if (z) {
                    Property property = View.ALPHA;
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(e30Var, (Property<e30, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(e30Var, this.H2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.h1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.r2.setDuration(320L);
                this.r2.setInterpolator(f73.h);
                this.r2.addListener(new b30(this, b));
                this.r2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x20Var.getLayoutParams();
            k = ds1.k(11.0f, layoutParams.topMargin - bm.m, top);
            if (this.p2 != k) {
                this.p2 = k;
                x20Var.setTopGlowOffset((k - layoutParams.topMargin) - bm.m);
                this.b.invalidate();
            }
            int M2 = bm.M(13.0f);
            min = this.r0 + ((int) (x20Var.getTranslationY() + ((this.p2 - this.r0) - M2))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - r0) - this.r0) / (bm.M(4.0f) + M2)) : 1.0f;
            this.C2 = min;
            if (min <= 0.5f && hp2.h(eyb.u0(eyb.b5, this.H0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.B2) {
                this.B2 = z2;
                bm.o3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            e30Var.setTag(num);
            animatorSet = this.r2;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.r2 = animatorSet22;
            z = this.j2;
            byte b2 = 2;
            View view2 = this.j1;
            if (z) {
            }
            this.r2.setDuration(320L);
            this.r2.setInterpolator(f73.h);
            this.r2.addListener(new b30(this, b2));
            this.r2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) x20Var.getLayoutParams();
        k = ds1.k(11.0f, layoutParams2.topMargin - bm.m, top);
        if (this.p2 != k) {
        }
        int M22 = bm.M(13.0f);
        if (this.r0 + ((int) (x20Var.getTranslationY() + ((this.p2 - this.r0) - M22))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
        }
        this.C2 = min;
        if (min <= 0.5f) {
            z2 = true;
        }
        if (z2 == this.B2) {
        }
    }

    public final void Q0(boolean z) {
        if (this.K1 == null) {
            return;
        }
        float f = MediaController.y().r0;
        this.L1.b(z, f);
        this.M1.e(z, f);
        updateColors();
        boolean z2 = this.N1;
        int i = 0;
        this.N1 = false;
        while (true) {
            c8[] c8VarArr = this.O1;
            if (i >= c8VarArr.length) {
                return;
            }
            if (z2 || !A0(f, P2[i])) {
                c8 c8Var = c8VarArr[i];
                int i2 = eyb.y8;
                c8Var.d(eyb.u0(i2, this.H0), eyb.u0(i2, this.H0));
            } else {
                c8 c8Var2 = c8VarArr[i];
                int i3 = eyb.zi;
                c8Var2.d(eyb.u0(i3, this.H0), eyb.u0(i3, this.H0));
            }
            i++;
        }
    }

    @Override // vy0
    public final boolean R(float f, float f2) {
        FrameLayout frameLayout = this.E;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.E.getChildAt(0);
            if (f2 >= childAt.getY() + this.E.getY()) {
                if (f2 <= childAt.getY() + this.E.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.E.getX()) {
                        if (f <= childAt.getX() + this.E.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        int top = this.b.getTop();
        Drawable drawable = this.q0;
        return f2 < ((float) (top + (drawable != null ? drawable.getBounds().top : 0))) || f < ((float) this.b.getLeft()) || f > ((float) this.b.getRight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (org.telegram.messenger.MediaController.y().G() == false) goto L14;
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
    public final void R0(bb7 bb7Var, boolean z) {
        boolean z2;
        float f;
        int i;
        h30 h30Var = this.I1;
        if (h30Var != null) {
            if (h30Var.x) {
                i = (int) (bb7Var.M0() * h30Var.getProgress());
            } else {
                if (this.x2 >= 0.0f) {
                    int i2 = this.w2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        h30Var.e(z, bb7Var.b0);
                    } else {
                        h30Var.e(z, this.x2);
                    }
                    f = 1.0f;
                    if (!this.f2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                            if (MediaController.y().m0) {
                                f = xf4.H(this.a).u(this.q2, bb7Var.b0);
                            }
                            this.e2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        nza nzaVar = this.d2;
                        nzaVar.m.i = f * 1000.0f;
                        nzaVar.h();
                    }
                    if (z2) {
                        i = bb7Var.i0;
                    } else {
                        i = (int) (bb7Var.M0() * h30Var.getProgress());
                        bb7Var.i0 = i;
                    }
                }
                z2 = false;
                if (z2) {
                }
                f = 1.0f;
                if (!this.f2) {
                }
                if (f != -1.0f) {
                }
                if (z2) {
                }
            }
            if (this.s2 != i) {
                this.s2 = i;
                this.J1.l(bm.h0(i, false, false), false);
            }
            h30Var.g(bb7Var);
        }
    }

    public final void S0() {
        int i = hoa.O0;
        t7 t7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = eyb.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(eyb.u0(i2, this.H0));
                eyb.F1(t7Var.getBackground(), eyb.u0(i2, this.H0) & 436207615, true);
                t7Var.setContentDescription(ii6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (hoa.J0) {
            if (i == 0) {
                t7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                t7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!hoa.K0) {
            t7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            t7Var.setIcon(R.drawable.player_new_order);
        } else {
            t7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !hoa.J0 && !hoa.K0) {
            int i3 = eyb.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(eyb.u0(i3, this.H0));
            eyb.F1(t7Var.getBackground(), eyb.u0(eyb.c6, this.H0), true);
            t7Var.setContentDescription(ii6.M0(2131754781, null));
            return;
        }
        int i4 = eyb.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(eyb.u0(i4, this.H0));
        eyb.F1(t7Var.getBackground(), eyb.u0(i4, this.H0) & 436207615, true);
        if (i != 0) {
            t7Var.setContentDescription(ii6.M0(2131754782, null));
        } else if (hoa.J0) {
            t7Var.setContentDescription(ii6.M0(2131744956, null));
        } else {
            t7Var.setContentDescription(ii6.M0(2131745666, null));
        }
    }

    public final void T0() {
        I0(this.T1, hoa.J0);
        I0(this.U1, hoa.K0);
        I0(this.S1, hoa.O0 == 1);
        I0(this.R1, hoa.O0 == 2);
    }

    public final void U0() {
        int u0 = eyb.u0(this.j2 ? eyb.U6 : eyb.b5, this.H0);
        if (u0 != this.J2) {
            this.J2 = u0;
            o0(u0);
        }
        int u02 = eyb.u0(eyb.Fj, this.H0);
        u20 u20Var = this.z1;
        if (u20Var != null) {
            u20Var.h(u02, "Triangle 3");
            u20Var.h(u02, "Triangle 4");
            u20Var.h(u02, "Rectangle 4");
        }
        v20 v20Var = this.A1;
        if (v20Var != null) {
            v20Var.h(u02, "Triangle 3");
            v20Var.h(u02, "Triangle 4");
            v20Var.h(u02, "Rectangle 4");
        }
        h30 h30Var = this.I1;
        if (h30Var != null) {
            h30Var.setOuterColor(eyb.u0(eyb.Ej, this.H0));
        }
        boolean z = false;
        t7 t7Var = this.K1;
        if (t7Var != null) {
            float f = MediaController.y().r0;
            int u03 = eyb.u0(!A0(f, 1.0f) ? eyb.zi : eyb.r7, this.H0);
            pya pyaVar = this.L1;
            if (pyaVar != null) {
                pyaVar.a.u(u03);
                Paint paint = pyaVar.b;
                if (paint != null) {
                    paint.setColor(u03);
                }
            }
            eyb.F1(t7Var.getBackground(), u03 & 436207615, true);
            int i = 0;
            while (true) {
                c8[] c8VarArr = this.O1;
                if (i >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i] != null) {
                    int u04 = eyb.u0(A0(f, P2[i]) ? eyb.zi : eyb.y8, this.H0);
                    c8VarArr[i].d(u04, u04);
                }
                i++;
            }
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            w20 w20Var = this.F1;
            if (w20Var != null && w20Var.b()) {
                z = true;
            }
            int u05 = eyb.u0(eyb.y8, this.H0);
            int u06 = eyb.u0(eyb.z8, this.H0);
            int i2 = eyb.xi;
            c8Var.f(u05, u06, eyb.u0(i2, this.H0), z);
            this.E1.setSelectorColor((w20Var == null || !w20Var.b()) ? eyb.u0(eyb.c6, this.H0) : eyb.p1(0.1f, eyb.u0(i2, this.H0)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
    
        if (r2.exists() == false) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V0(boolean z) {
        File file;
        mf0 mf0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        f30 f30Var;
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var == null) {
            if (!z) {
                this.n2 = null;
                return;
            }
        } else if (bb7Var.K3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = bb7Var == this.n2;
            this.n2 = bb7Var;
            long j = bb7Var.T;
            t7 t7Var = this.C1;
            if (j != 0 || bb7Var.f1() <= -2000000000) {
                t7Var.setVisibility(4);
            } else {
                t7Var.setVisibility(0);
            }
            long B0 = bb7.B0(bb7Var.k);
            long j2 = bb7Var.F0() != null ? bb7Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && mj7.s1(this.a).E2(B0)) || mj7.s1(this.a).E2(bb7.B0(bb7Var.k)) || bb7Var.k.noforwards;
            if (z3 != this.o2) {
                this.o2 = z3;
                s20 s20Var = this.t1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s20Var.getLayoutParams();
                layoutParams.height = bm.M(((z3 || D0()) ? 0 : 52) + sv7.I2);
                s20Var.setLayoutParams(layoutParams);
                View view = this.k1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = bm.M(sv7.I2 + ((D0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                t7Var.u(1);
                t7Var.u(2);
                t7Var.u(5);
                t7Var.u(6);
                t7Var.setAdditionalYOffset(-bm.M(16.0f));
            } else {
                t7Var.S(1);
                t7Var.S(2);
                t7Var.S(5);
                t7Var.setAdditionalYOffset(-bm.M(197.0f));
            }
            String str2 = bb7Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(bb7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                xf4.H(this.a);
                file = xf4.O(bb7Var.k, false, true);
            }
            Object[] objArr2 = hoa.w0 && ((int) bb7.B0(bb7Var.k)) != 0 && bb7Var.K3();
            boolean exists = file.exists();
            ImageView imageView2 = this.V1;
            h30 h30Var = this.I1;
            eb6 eb6Var = this.H1;
            if (exists || objArr2 == true) {
                lt3.q(this.a).v(this);
                eb6Var.setVisibility(4);
                h30Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String T0 = bb7Var.T0();
                lt3.q(this.a).a(T0, null, this);
                Float s = st5.z().s(T0);
                eb6Var.a(false, s != null ? s.floatValue() : 0.0f);
                eb6Var.setVisibility(0);
                h30Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            R0(bb7Var, !z2);
            f30 f30Var2 = this.x1;
            mf0 mf0Var2 = !z2 ? f30Var2.a[!f30Var2.b ? 1 : 0] : f30Var2.a[f30Var2.b ? 1 : 0];
            o10 o10Var = MediaController.y().E0;
            if (!z2) {
                AnimatorSet animatorSet = f30Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                f30Var2.c = new AnimatorSet();
                boolean z4 = f30Var2.b;
                boolean z5 = !z4;
                f30Var2.b = z5;
                mf0[] mf0VarArr = f30Var2.a;
                mf0 mf0Var3 = mf0VarArr[z4 ? 1 : 0];
                mf0 mf0Var4 = mf0VarArr[z5 ? 1 : 0];
                boolean B = mf0Var3.getImageReceiver().B();
                mf0Var4.setAlpha(B ? 1.0f : 0.0f);
                mf0Var4.setScaleX(0.8f);
                mf0Var4.setScaleY(0.8f);
                mf0Var4.setVisibility(0);
                if (B) {
                    mf0Var3.bringToFront();
                } else {
                    mf0Var3.setVisibility(8);
                    mf0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(f73.g);
                ofFloat.addUpdateListener(new k30(objArr == true ? 1 : 0, mf0Var4, B));
                if (B) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(mf0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(f73.i);
                    ofFloat2.addUpdateListener(new fl(mf0Var3, mf0Var4, b));
                    ofFloat2.addListener(new h0(mf0Var3, (byte) 16));
                    f30Var = f30Var2;
                    f30Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    f30Var = f30Var2;
                    f30Var.c.play(ofFloat);
                }
                f30Var.c.start();
            }
            if (o10Var == null || (bitmap = o10Var.o) == null) {
                this.q2 = xf4.s(null, bb7Var.F0());
                this.f2 = false;
                String u0 = bb7Var.u0(false);
                tt5 C0 = C0(bb7Var);
                if (TextUtils.isEmpty(u0)) {
                    mf0Var = mf0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (C0 != null) {
                        mf0Var.h(1, 0L, null, C0, bb7Var, null, null, null);
                    } else {
                        str = null;
                        mf0Var.setImageDrawable(null);
                        mf0Var.invalidate();
                    }
                } else {
                    tt5 g = tt5.g(u0);
                    mf0Var = mf0Var2;
                    imageView = imageView2;
                    i = 8;
                    mf0Var.h(1, 0L, g, C0, bb7Var, null, null, null);
                }
                str = null;
                mf0Var.invalidate();
            } else {
                mf0Var2.setImageBitmap(bitmap);
                this.q2 = null;
                this.f2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.y().G();
            ho8 ho8Var = this.W1;
            if (G) {
                ho8Var.a(false, true);
                imageView.setContentDescription(ii6.M0(2131754925, str));
            } else {
                ho8Var.a(true, true);
                imageView.setContentDescription(ii6.M0(2131754926, str));
            }
            String z1 = bb7Var.z1(true);
            String x1 = bb7Var.x1(true);
            this.y1.setText(z1);
            this.B1.setText(x1);
            fj7 G1 = mj7.s1(this.a).G1();
            this.u1.setLoading(G1.c);
            J0(G1.b.contains(Long.valueOf(j2)));
            int M0 = (int) bb7Var.M0();
            this.t2 = M0;
            TextView textView = this.P1;
            if (textView != null) {
                textView.setText(M0 != 0 ? bm.h0(M0, false, false) : "-:--");
            }
            t7 t7Var2 = this.K1;
            if (M0 > 600) {
                t7Var2.setVisibility(0);
            } else {
                t7Var2.setVisibility(i);
            }
            if (z2) {
                return;
            }
            MediaController y = MediaController.y();
            ArrayList arrayList = y.S0;
            if (arrayList.size() > 1) {
                ArrayList arrayList2 = new ArrayList();
                int i2 = y.V0;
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
                arrayList2.add((bb7) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((bb7) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    bb7 bb7Var2 = (bb7) arrayList2.get(i5);
                    tt5 C02 = C0(bb7Var2);
                    if (C02 != null) {
                        if (C02.g != null) {
                            st5 z6 = st5.z();
                            z6.s.b(new ws5(z6, C02.g, (byte) 4));
                        } else {
                            xf4.H(this.a).X(C02, bb7Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // vy0
    public final boolean d0(View view) {
        s20 s20Var = this.X1;
        if (view != s20Var) {
            return false;
        }
        s20Var.layout(0, 0, s20Var.getMeasuredWidth(), s20Var.getMeasuredHeight());
        return true;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q30 q30Var;
        bb7 messageObject;
        q30 q30Var2;
        bb7 messageObject2;
        bb7 bb7Var;
        int i3 = sv7.j2;
        int i4 = sv7.h2;
        int i5 = sv7.i2;
        x20 x20Var = this.n1;
        if (i == i3 || i == i5 || i == i4) {
            V0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = x20Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = x20Var.getChildAt(i6);
                    if ((childAt instanceof q30) && (messageObject = (q30Var = (q30) childAt).getMessageObject()) != null && (bb7.T4(messageObject.k) || messageObject.K3())) {
                        q30Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.y().v0 != null) {
                    if (MediaController.y().G()) {
                        N0();
                    } else if (this.w2 == 1 && this.x2 != -1.0f) {
                        p1 p1Var = this.D2;
                        bm.r(p1Var);
                        this.A2 = 0L;
                        p1Var.run();
                        this.x2 = -1.0f;
                    }
                }
            } else {
                if (((bb7) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = x20Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = x20Var.getChildAt(i7);
                    if ((childAt2 instanceof q30) && (messageObject2 = (q30Var2 = (q30) childAt2).getMessageObject()) != null && (bb7.T4(messageObject2.k) || messageObject2.K3())) {
                        q30Var2.b(false, true);
                    }
                }
            }
            oj2 oj2Var = this.D1;
            if (oj2Var != null) {
                oj2Var.a(gp.w());
                return;
            }
            return;
        }
        if (i == sv7.g2) {
            bb7 bb7Var2 = MediaController.y().v0;
            if (bb7Var2 == null || !bb7Var2.K3()) {
                return;
            }
            R0(bb7Var2, false);
            return;
        }
        if (i == sv7.O4) {
            Q0(true);
            return;
        }
        int i8 = sv7.M0;
        o30 o30Var = this.p1;
        if (i == i8) {
            this.l2 = MediaController.y().R0;
            this.m2 = MediaController.y().S0;
            o30Var.f();
            return;
        }
        if (i == sv7.N0) {
            this.l2 = MediaController.y().R0;
            this.m2 = MediaController.y().S0;
            o30Var.f();
            if (hoa.K0) {
                x20Var.H0();
                int intValue = ((Integer) objArr[0]).intValue();
                ob6 ob6Var = this.o1;
                ob6Var.K0();
                int M0 = ob6Var.M0();
                if (M0 != -1) {
                    View m = ob6Var.m(M0);
                    ob6Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == sv7.a2) {
            if (((String) objArr[0]).equals(this.q2)) {
                V0(false);
                this.f2 = true;
                return;
            }
            return;
        }
        if (i != sv7.Z1) {
            if (i == sv7.Y3) {
                V0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.q2) || (bb7Var = MediaController.y().v0) == null) {
            return;
        }
        if (!this.f2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                r13 = MediaController.y().m0 ? xf4.H(this.a).u(this.q2, bb7Var.b0) : 1.0f;
                this.e2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            nza nzaVar = this.d2;
            nzaVar.m.i = r13 * 1000.0f;
            nzaVar.h();
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        sv7.f(this.a).n(this, sv7.h2);
        sv7.f(this.a).n(this, sv7.i2);
        sv7.f(this.a).n(this, sv7.j2);
        sv7.f(this.a).n(this, sv7.g2);
        sv7.f(this.a).n(this, sv7.a2);
        sv7.f(this.a).n(this, sv7.Z1);
        sv7.f(this.a).n(this, sv7.M0);
        sv7.f(this.a).n(this, sv7.N0);
        sv7.f(this.a).n(this, sv7.Y3);
        sv7.e().n(this, sv7.O4);
        lt3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override // vy0
    public final boolean e0(View view) {
        s20 s20Var = this.X1;
        if (view != s20Var) {
            return false;
        }
        my0 my0Var = this.c;
        s20Var.measure(View.MeasureSpec.makeMeasureSpec(my0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(my0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // jt3
    public final int getObserverTag() {
        return this.u2;
    }

    @Override // jt3
    public final void i(long j, long j2) {
        this.H1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            if (this.a2 != null && this.Q1 != null && this.C1 != null && this.H1 != null) {
                z0();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && hp2.h(eyb.u0(eyb.b5, this.H0)) > 0.699999988079071d;
                if (z != this.B2) {
                    this.B2 = z;
                    bm.o3(this, z);
                }
            }
        } catch (Exception e3) {
            cg4.g(e3, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        e30 e30Var = this.i1;
        if (e30Var != null && e30Var.o0) {
            e30Var.r(true);
        } else if (this.X1.getTag() != null) {
            L0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        O2 = this;
    }

    public final void updateColors() {
        t7 t7Var = this.K1;
        if (t7Var != null) {
            int u0 = eyb.u0(!A0(MediaController.y().r0, 1.0f) ? eyb.zi : eyb.r7, this.H0);
            pya pyaVar = this.L1;
            if (pyaVar != null) {
                pyaVar.a.u(u0);
                Paint paint = pyaVar.b;
                if (paint != null) {
                    paint.setColor(u0);
                }
            }
            t7Var.setBackground(eyb.c0(u0 & 436207615, 1, bm.M(14.0f)));
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            w20 w20Var = this.F1;
            boolean z = w20Var != null && w20Var.b();
            int u02 = eyb.u0(eyb.y8, this.H0);
            int u03 = eyb.u0(eyb.z8, this.H0);
            int i = eyb.xi;
            c8Var.f(u02, u03, eyb.u0(i, this.H0), z);
            this.E1.setSelectorColor((w20Var == null || !w20Var.b()) ? eyb.u0(eyb.c6, this.H0) : eyb.p1(0.1f, eyb.u0(i, this.H0)));
        }
    }

    @Override // vy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.Aj));
        hashSet.add(Integer.valueOf(eyb.Ej));
        hashSet.add(Integer.valueOf(eyb.Dj));
        hashSet.add(Integer.valueOf(eyb.Td));
        hashSet.add(Integer.valueOf(eyb.Ud));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.gd));
        hashSet.add(Integer.valueOf(eyb.fd));
        hashSet.add(Integer.valueOf(eyb.Ue));
        hashSet.add(Integer.valueOf(eyb.yc));
        hashSet.add(Integer.valueOf(eyb.Te));
    }

    public final t06 y0(t06 t06Var, bb7 bb7Var) {
        fj7 G1 = mj7.s1(this.a).G1();
        TLRPC.Document F0 = bb7Var.F0();
        long j = F0 != null ? F0.id : 0L;
        t06 M = t06Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, ii6.M0(2131753742, null), new uo1(t06Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, ii6.M0(2131753899, null), new l20(this, bb7Var, t06Var, b), !G1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, ii6.M0(2131753896, null), new l20(this, bb7Var, t06Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, ii6.M0(2131753900, null), new l20(this, bb7Var, t06Var, (byte) 2), false);
        M.k();
        M.p(12, bm.M(200.0f), ii6.M0(2131753901, null));
        return M;
    }

    public final void z0() {
        t7 t7Var = this.Q1;
        int u0 = eyb.u0(((Integer) t7Var.getTag()).intValue(), this.H0);
        int u02 = eyb.u0(eyb.Fj, this.H0);
        int u03 = eyb.u0(eyb.c6, this.H0);
        if (!this.K2 || u0 != this.L2) {
            this.L2 = u0;
            t7Var.setIconColor(u0);
        }
        boolean z = this.K2;
        t7 t7Var2 = this.C1;
        if (!z || u02 != this.M2) {
            this.M2 = u02;
            t7Var2.setIconColor(u02);
        }
        if (!this.K2 || u03 != this.N2) {
            this.N2 = u03;
            eyb.F1(t7Var.getBackground(), u03, true);
            eyb.F1(t7Var2.getBackground(), u03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(eyb.u0(eyb.Ej, this.H0));
        T0();
        int i = eyb.A8;
        t7Var.I(eyb.u0(i, this.H0));
        int i2 = eyb.y8;
        t7Var2.O(eyb.u0(i2, this.H0), false);
        t7Var2.O(eyb.u0(i2, this.H0), true);
        t7Var2.I(eyb.u0(i, this.H0));
    }

    @Override // jt3
    public final void C(boolean z) {
    }

    @Override // jt3
    public final void O(String str) {
    }

    @Override // jt3
    public final void m(long j, long j2) {
    }
}
