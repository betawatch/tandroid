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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l30 extends qy0 implements ut7, qs3 {
    public static l30 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final r20 A1;
    public long A2;
    public final c30 B1;
    public boolean B2;
    public final t7 C1;
    public float C2;
    public final yi2 D1;
    public final p1 D2;
    public c8 E1;
    public w20 E2;
    public final s20 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final b96 H1;
    public final y20 H2;
    public final d30 I1;
    public ValueAnimator I2;
    public final tta J1;
    public int J2;
    public final t7 K1;
    public boolean K2;
    public final mwa L1;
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
    public final gm8 W1;
    public final o20 X1;
    public final gf0 Y1;
    public final t7 Z1;
    public final t7 a2;
    public boolean b2;
    public final View[] c2;
    public final jxa d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final a30 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public lh7 l2;
    public boolean m1;
    public ArrayList m2;
    public final t20 n1;
    public k97 n2;
    public final l96 o1;
    public boolean o2;
    public final k30 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final o20 t1;
    public int t2;
    public final g61 u1;
    public final int u2;
    public final g61 v1;
    public final LaunchActivity v2;
    public final yy5 w1;
    public int w2;
    public final b30 x1;
    public float x2;
    public final c30 y1;
    public int y2;
    public final q20 z1;
    public long z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l30(Activity activity, final nvb nvbVar) {
        super(1, nvbVar, (Context) activity, true);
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
        this.H2 = new y20(this);
        this.n = true;
        F();
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            i = k97Var.K1;
            this.a = i;
        } else {
            i = uic.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = ss3.q(i).k();
        yt7.f(this.a).b(this, yt7.h2);
        yt7.f(this.a).b(this, yt7.i2);
        yt7.f(this.a).b(this, yt7.j2);
        yt7.f(this.a).b(this, yt7.g2);
        yt7.f(this.a).b(this, yt7.a2);
        yt7.f(this.a).b(this, yt7.Z1);
        yt7.f(this.a).b(this, yt7.M0);
        yt7.f(this.a).b(this, yt7.N0);
        yt7.f(this.a).b(this, yt7.Y3);
        yt7.e().b(this, yt7.O4);
        z20 z20Var = new z20(this, activity);
        this.b = z20Var;
        final byte b2 = 0;
        z20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        a30 a30Var = new a30(this, activity, nvbVar, b2);
        this.i1 = a30Var;
        a30Var.setBackgroundColor(0);
        a30Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = svb.Dj;
        qwb.l(a30Var, 1, i3, nvbVar);
        qwb.l(a30Var, 3, svb.Cj, nvbVar);
        qwb.l(a30Var, 5, i3, nvbVar);
        qwb.l(a30Var, 6, svb.Ej, nvbVar);
        a30Var.setOccupyStatusBar(true);
        s6 x = a30Var.x();
        x.setLayoutParams(n0f.e(-1, -1, yt7.D1));
        View view = new View(activity);
        this.h1 = view;
        qwb.h(svb.h5, nvbVar, view);
        a30Var.addView(view, 0, n0f.e(-1, -1, yt7.D1));
        view.setAlpha(0.0f);
        a30Var.setAlpha(0.0f);
        a30Var.setActionBarMenuOnItemClick(new t8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.k1 = view3;
        qwb.h(svb.V5, nvbVar, view3);
        o20 o20Var = new o20(this, activity, (byte) 2);
        this.t1 = o20Var;
        b30 b30Var = new b30(this, activity);
        this.x1 = b30Var;
        o20Var.addView(b30Var, n0f.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        c30 c30Var = new c30(this, activity, activity, b2);
        this.y1 = c30Var;
        o20Var.addView(c30Var, n0f.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        c30 c30Var2 = new c30(this, activity, activity, b);
        this.B1 = c30Var2;
        o20Var.addView(c30Var2, n0f.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        d30 d30Var = new d30(this, activity, nvbVar);
        this.I1 = d30Var;
        d30Var.setLineWidth(4);
        d30Var.setDelegate(new bu9((Object) this, (byte) 7));
        d30Var.setReportChanges(true);
        o20Var.addView(d30Var, n0f.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        jxa jxaVar = new jxa(new ao4(0.0f));
        kxa kxaVar = new kxa();
        kxaVar.b(750.0f);
        kxaVar.a(1.0f);
        jxaVar.m = kxaVar;
        jxaVar.b(new l20(this, b2));
        this.d2 = jxaVar;
        b96 b96Var = new b96(activity);
        this.H1 = b96Var;
        b96Var.setVisibility(4);
        qwb.h(svb.Ij, nvbVar, b96Var);
        b96Var.setProgressColor(svb.w0(svb.Kj, this.H0));
        o20Var.addView(b96Var, n0f.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        tta ttaVar = new tta(activity);
        this.J1 = ttaVar;
        ttaVar.setTextSize(12);
        ttaVar.l("0:00", false);
        int i4 = svb.Hj;
        qwb.W(ttaVar, i4, nvbVar);
        ttaVar.setImportantForAccessibility(2);
        o20Var.addView(ttaVar, n0f.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        qwb.X(textView, i4, nvbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        o20Var.addView(textView, n0f.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, svb.w0(i4, this.H0), false, nvbVar);
        this.K1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-ul.M(224.0f));
        t7Var.setContentDescription(fg6.M0(2131754800, null));
        t7Var.setDelegate(new y10(this, b2));
        mwa mwaVar = new mwa();
        this.L1 = mwaVar;
        t7Var.setIcon(mwaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), nvbVar);
        this.M1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new z10(this, b2));
        c8VarArr[0] = t7Var.e(0, R.drawable.msg_speed_slow, fg6.M0(2131744865, null));
        c8VarArr[1] = t7Var.e(1, R.drawable.msg_speed_normal, fg6.M0(2131744866, null));
        c8VarArr[2] = t7Var.e(2, R.drawable.msg_speed_medium, fg6.M0(2131744867, null));
        c8VarArr[3] = t7Var.e(3, R.drawable.msg_speed_fast, fg6.M0(2131744869, null));
        c8VarArr[4] = t7Var.e(4, R.drawable.msg_speed_veryfast, fg6.M0(2131744863, null));
        c8VarArr[5] = t7Var.e(5, R.drawable.msg_speed_superfast, fg6.M0(2131744864, null));
        if (ul.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(ul.M(8.0f));
        t7Var.setAdditionalYOffset(-ul.M(400.0f));
        t7Var.setShowedFromBottom(true);
        o20Var.addView(t7Var, n0f.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new v0(this, nvbVar, b));
        Q0(false);
        o20 o20Var2 = new o20(this, activity, b2);
        o20Var.addView(o20Var2, n0f.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, nvbVar);
        this.Q1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-ul.M(166.0f));
        int i5 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i5, this.H0), 1, ul.M(18.0f));
        mwb M = qwb.M(i5);
        t7Var2.setBackground(f0);
        qwb.j(t7Var2, f0, null, M, nvbVar);
        o20Var2.addView(t7Var2, n0f.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: a20
            public final /* synthetic */ l30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b3 = b2;
                l30 l30Var = this.b;
                switch (b3) {
                    case 0:
                        l30Var.T0();
                        l30Var.Q1.U(null, null);
                        break;
                    default:
                        s20 s20Var = l30Var.F1;
                        k97 k97Var2 = MediaController.z().v0;
                        if (k97Var2 != null) {
                            char c = 1;
                            sy5 J = sy5.J(l30Var.c, l30Var.H0, view4, true);
                            sy5 y0 = l30Var.y0(J, k97Var2);
                            byte b4 = 0;
                            if (!l30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, fg6.M0(2131753901, null), new f20(J, y0, b4), !l30Var.o2);
                                if (!l30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, fg6.M0(2131750540, null), new g20(l30Var, J, b4), !l30Var.o2);
                            J.l(R.drawable.msg_shareout, fg6.M0(2131745132, null), new g20(l30Var, J, c == true ? 1 : 0), !l30Var.o2);
                            J.l(R.drawable.msg_message, fg6.M0(2131745015, null), new g20(l30Var, J, (byte) 2), k97Var2.f1() > 0);
                            if (l30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                l30Var.E1 = c8Var;
                                c8Var.k(fg6.M0(2131743186, null), R.drawable.menu_video_chromecast, null);
                                l30Var.E1.setOnClickListener(new t(l30Var, J, (byte) 20));
                                ul.D2(s20Var);
                                l30Var.E1.addView(s20Var, 0, n0f.c(-1.0f, -1));
                                l30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new g20(l30Var, J, (byte) 3), fg6.M0(2131746320, null), l30Var.D0(), true);
                            J.a0(ul.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.R1 = t7Var2.e(3, R.drawable.player_new_repeatone, fg6.M0(2131745946, null));
        this.S1 = t7Var2.e(4, R.drawable.player_new_repeatall, fg6.M0(2131745949, null));
        t7Var2.a(-1).getLayoutParams().height = ul.M(4.0f);
        this.T1 = t7Var2.e(2, R.drawable.player_new_shuffle, fg6.M0(2131744995, null));
        t7Var2.a(-1).getLayoutParams().height = ul.M(4.0f);
        this.U1 = t7Var2.e(1, R.drawable.player_new_order, fg6.M0(2131745699, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new y10(this, b));
        int i6 = svb.Lj;
        int w0 = svb.w0(i6, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        q20 q20Var = new q20(this, activity, scaledTouchSlop);
        this.z1 = q20Var;
        viewArr[1] = q20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        q20Var.setScaleType(scaleType);
        q20Var.f(R.raw.player_prev, 20, 20, null);
        q20Var.h(w0, "Triangle 3");
        q20Var.h(w0, "Triangle 4");
        q20Var.h(w0, "Rectangle 4");
        kg0 f02 = svb.f0(svb.w0(i5, this.H0), 1, ul.M(22.0f));
        mwb M2 = qwb.M(i5);
        q20Var.setBackground(f02);
        qwb.j(q20Var, f02, null, M2, nvbVar);
        o20Var2.addView(q20Var, n0f.e(48, 48, 51));
        q20Var.setContentDescription(fg6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        gm8 gm8Var = new gm8(28);
        this.W1 = gm8Var;
        imageView.setImageDrawable(gm8Var);
        gm8Var.a(!MediaController.z().G(), false);
        qwb.s(imageView, i6, nvbVar, PorterDuff.Mode.MULTIPLY);
        kg0 f03 = svb.f0(svb.w0(i5, this.H0), 1, ul.M(24.0f));
        mwb M3 = qwb.M(i5);
        imageView.setBackground(f03);
        qwb.j(imageView, f03, null, M3, nvbVar);
        o20Var2.addView(imageView, n0f.e(48, 48, 51));
        imageView.setOnClickListener(new b20((byte) 0));
        r20 r20Var = new r20(this, activity, scaledTouchSlop);
        this.A1 = r20Var;
        viewArr[3] = r20Var;
        r20Var.setScaleType(scaleType);
        r20Var.f(R.raw.player_prev, 20, 20, null);
        r20Var.h(w0, "Triangle 3");
        r20Var.h(w0, "Triangle 4");
        r20Var.h(w0, "Rectangle 4");
        r20Var.setRotation(180.0f);
        kg0 f04 = svb.f0(svb.w0(i5, this.H0), 1, ul.M(22.0f));
        mwb M4 = qwb.M(i5);
        r20Var.setBackground(f04);
        qwb.j(r20Var, f04, null, M4, nvbVar);
        o20Var2.addView(r20Var, n0f.e(48, 48, 51));
        r20Var.setContentDescription(fg6.M0(2131747929, null));
        t7 t7Var3 = new t7(activity, null, 0, w0, false, nvbVar);
        this.C1 = t7Var3;
        viewArr[4] = t7Var3;
        yi2 yi2Var = new yi2(activity, R.drawable.ic_ab_other, nvbVar);
        this.D1 = yi2Var;
        t7Var3.setIcon(yi2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-ul.M(197.0f));
        final byte b3 = 1;
        kg0 f05 = svb.f0(svb.w0(i5, this.H0), 1, ul.M(18.0f));
        mwb M5 = qwb.M(i5);
        t7Var3.setBackground(f05);
        qwb.j(t7Var3, f05, null, M5, nvbVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: a20
            public final /* synthetic */ l30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                l30 l30Var = this.b;
                switch (b32) {
                    case 0:
                        l30Var.T0();
                        l30Var.Q1.U(null, null);
                        break;
                    default:
                        s20 s20Var = l30Var.F1;
                        k97 k97Var2 = MediaController.z().v0;
                        if (k97Var2 != null) {
                            char c = 1;
                            sy5 J = sy5.J(l30Var.c, l30Var.H0, view4, true);
                            sy5 y0 = l30Var.y0(J, k97Var2);
                            byte b4 = 0;
                            if (!l30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, fg6.M0(2131753901, null), new f20(J, y0, b4), !l30Var.o2);
                                if (!l30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, fg6.M0(2131750540, null), new g20(l30Var, J, b4), !l30Var.o2);
                            J.l(R.drawable.msg_shareout, fg6.M0(2131745132, null), new g20(l30Var, J, c == true ? 1 : 0), !l30Var.o2);
                            J.l(R.drawable.msg_message, fg6.M0(2131745015, null), new g20(l30Var, J, (byte) 2), k97Var2.f1() > 0);
                            if (l30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                l30Var.E1 = c8Var;
                                c8Var.k(fg6.M0(2131743186, null), R.drawable.menu_video_chromecast, null);
                                l30Var.E1.setOnClickListener(new t(l30Var, J, (byte) 20));
                                ul.D2(s20Var);
                                l30Var.E1.addView(s20Var, 0, n0f.c(-1.0f, -1));
                                l30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new g20(l30Var, J, (byte) 3), fg6.M0(2131746320, null), l30Var.D0(), true);
                            J.a0(ul.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        o20Var2.addView(t7Var3, n0f.e(48, 48, 51));
        s20 s20Var = new s20(this, activity, (byte) 0);
        this.F1 = s20Var;
        this.G1 = true;
        try {
            s20Var.setRouteSelector(oe1.c(activity).a());
        } catch (Exception e) {
            if4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        yi2 yi2Var2 = this.D1;
        if (yi2Var2 != null) {
            yi2Var2.a(yo.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new y10(this, (byte) 2));
        this.C1.setContentDescription(fg6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, n0f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new r8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        qwb.s(imageView2, svb.W5, nvbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, n0f.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i8 = svb.X5;
        qwb.X(textView2, i8, nvbVar);
        textView2.setGravity(17);
        textView2.setText(fg6.M0(2131747922, null));
        textView2.setTypeface(ul.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(ul.M(40.0f), 0, ul.M(40.0f), 0);
        linearLayout.addView(textView2, n0f.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        qwb.X(textView3, i8, nvbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(ul.M(40.0f), 0, ul.M(40.0f), 0);
        linearLayout.addView(textView3, n0f.t(-2, -2, 17, 0, 6, 0, 0));
        t20 t20Var = new t20(this, activity);
        this.n1 = t20Var;
        t20Var.setClipToPadding(false);
        getContext();
        l96 l96Var = new l96(1, false);
        this.o1 = l96Var;
        t20Var.setLayoutManager(l96Var);
        t20Var.setHorizontalScrollBarEnabled(false);
        t20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(t20Var, n0f.e(-1, -1, 51));
        k30 k30Var = new k30(this, activity);
        this.p1 = k30Var;
        t20Var.setAdapter(k30Var);
        qwb.l(t20Var, 21, svb.A5, nvbVar);
        t20Var.setOnItemClickListener(new m5((byte) 1));
        t20Var.setOnItemLongClickListener(new y10(this, (byte) 3));
        t20Var.setOnScrollListener(new y(this, (byte) 5));
        g61 g61Var = new g61(nvbVar, activity, true);
        g61Var.setRoundRadius(24);
        this.u1 = g61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new ro2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) fg6.M0(2131753910, null));
        g61Var.setText(spannableStringBuilder);
        g61Var.setOnClickListener(new View.OnClickListener(this) { // from class: n20
            public final /* synthetic */ l30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                nvb nvbVar2 = nvbVar;
                l30 l30Var = this.b;
                switch (b5) {
                    case 0:
                        k97 k97Var2 = MediaController.z().v0;
                        if (k97Var2 != null && l30Var.v2 != null) {
                            l30Var.G0(k97Var2, true, new uc((byte) 10), false);
                            l30Var.J0(true);
                            gu2.u(null, 2131753897, new h41((FrameLayout) l30Var.b, nvbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        k97 k97Var3 = MediaController.z().v0;
                        if (k97Var3 != null && l30Var.v2 != null) {
                            l30Var.G0(k97Var3, false, new uc((byte) 10), false);
                            l30Var.J0(false);
                            gu2.u(null, 2131753896, new h41((FrameLayout) l30Var.b, nvbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(g61Var, n0f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        g61 g61Var2 = new g61(nvbVar, activity, true);
        g61Var2.setRoundRadius(24);
        g61Var2.e();
        this.v1 = g61Var2;
        g61Var2.setText(fg6.M0(2131753902, null));
        g61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: n20
            public final /* synthetic */ l30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                nvb nvbVar2 = nvbVar;
                l30 l30Var = this.b;
                switch (b52) {
                    case 0:
                        k97 k97Var2 = MediaController.z().v0;
                        if (k97Var2 != null && l30Var.v2 != null) {
                            l30Var.G0(k97Var2, true, new uc((byte) 10), false);
                            l30Var.J0(true);
                            gu2.u(null, 2131753897, new h41((FrameLayout) l30Var.b, nvbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        k97 k97Var3 = MediaController.z().v0;
                        if (k97Var3 != null && l30Var.v2 != null) {
                            l30Var.G0(k97Var3, false, new uc((byte) 10), false);
                            l30Var.J0(false);
                            gu2.u(null, 2131753896, new h41((FrameLayout) l30Var.b, nvbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(g61Var2, n0f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        lh7 lh7Var = MediaController.z().R0;
        this.l2 = lh7Var;
        boolean z = lh7Var != null;
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = D0();
        this.m2 = MediaController.z().S0;
        if (D0()) {
            s6Var = x;
            this.Z1 = s6Var.a(8, R.drawable.msg_add);
        } else {
            s6Var = x;
        }
        t7 a = s6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new u20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(fg6.M0(2131745509, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(fg6.M0(2131745509, null));
        int i9 = svb.Dj;
        qwb.X(searchField, i9, nvbVar);
        qwb.D(searchField, svb.Hj, nvbVar);
        qwb.l(searchField, 30, i9, nvbVar);
        if (z) {
            t20Var.y1();
            o0(svb.w0(svb.a7, nvbVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            y20 y20Var = this.H2;
            a30 a30Var2 = this.i1;
            y20Var.getClass();
            y20Var.b(a30Var2, 0.0f);
        }
        boolean z2 = this.m2.size() > 1;
        k30Var.h = z2;
        if (z2) {
            t20Var.setVisibility(0);
            t20Var.setTranslationY(0.0f);
        } else {
            t20Var.setVisibility(8);
            t20Var.setTranslationY(ul.q.y);
        }
        k30Var.f();
        this.i1.setTitle(fg6.M0(2131753937, null));
        lh7 lh7Var2 = this.l2;
        if (lh7Var2 != null) {
            long j = lh7Var2.b;
            long e2 = uic.h(this.a).e();
            a30 a30Var3 = this.i1;
            if (j == e2) {
                a30Var3.setTitle(fg6.M0(2131746318, null));
            } else {
                a30Var3.setTitle(fg6.a0(null, null, 2131746319, ai3.s(this.l2.b)));
            }
        } else if (k97Var != null && MediaController.z().D0 == null) {
            long B0 = k97.B0(k97Var.k);
            boolean B = ai3.B(B0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = qh7.s1(i10).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = qh7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(nx2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == uic.h(i10).e()) {
                long Q1 = k97Var.Q1();
                a30 a30Var4 = this.i1;
                if (Q1 == 2666000) {
                    a30Var4.setTitle(fg6.M0(2131754237, null));
                } else {
                    a30Var4.setTitle(fg6.M0(2131745574, null));
                }
            } else {
                boolean D = ai3.D(B0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User X12 = qh7.s1(i11).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(nx2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = qh7.s1(i11).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            g61Var.setVisibility(8);
            g61Var2.setVisibility(8);
            yy5 yy5Var = new yy5(new v20(this, (byte) 0));
            this.w1 = yy5Var;
            yy5Var.h(t20Var);
        }
        this.b.addView(this.t1, n0f.e(-1, ((D0() || this.o2) ? 0 : 52) + yt7.I2, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, ul.g1(), 83));
        ((FrameLayout.LayoutParams) this.t1.getLayoutParams()).height = ul.M(((D0() || this.o2) ? 0 : 52) + yt7.I2);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = ul.M(yt7.I2 + ((D0() || this.o2) ? 0 : 52));
        this.b.addView(this.j1, n0f.c(3.0f, -1));
        this.b.addView(this.i1);
        o20 o20Var3 = new o20(this, activity, (byte) 1);
        this.X1 = o20Var3;
        o20Var3.setAlpha(0.0f);
        o20Var3.setVisibility(4);
        this.c.addView(o20Var3);
        gf0 gf0Var = new gf0(activity);
        this.Y1 = gf0Var;
        gf0Var.setAspectFit(true);
        gf0Var.setRoundRadius(ul.M(8.0f));
        gf0Var.setScaleX(0.9f);
        gf0Var.setScaleY(0.9f);
        o20Var3.addView(gf0Var, n0f.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && k30Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        O0();
    }

    public static boolean A0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static sr5 C0(k97 k97Var) {
        TLRPC.Document F0 = k97Var.F0();
        TLRPC.PhotoSize x = F0 != null ? df4.x(F0.thumbs, 360, false, null, false) : null;
        if (!(x instanceof TLRPC.TL_photoSize) && !(x instanceof TLRPC.TL_photoSizeProgressive)) {
            x = null;
        }
        if (x != null) {
            return sr5.c(x, F0);
        }
        String u0 = k97Var.u0(true);
        if (u0 != null) {
            return sr5.g(u0);
        }
        return null;
    }

    @Override // qy0
    public final boolean A() {
        return false;
    }

    public final void B0(k97 k97Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = uic.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = xg4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        xl3 xl3Var = new xl3(j);
        if (k97Var.f1() >= 0) {
            t = xg4.t(k97Var);
            tL_document = null;
        } else {
            if (!(k97Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) k97Var.F0();
            t = null;
        }
        xl3Var.E2 = new gu((Object) this, (Object) t, (Object) tL_document, (Object) k97Var, (byte) 1);
        launchActivity.t0(xl3Var);
        dismiss();
    }

    public final boolean D0() {
        lh7 lh7Var = this.l2;
        return lh7Var != null && lh7Var.b == uic.h(this.a).e();
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        k97 k97Var = MediaController.z().v0;
        if (k97Var == null || (launchActivity = this.v2) == null) {
            return;
        }
        if (i == 1) {
            B0(k97Var);
            return;
        }
        if (i == 2) {
            K0(k97Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                F0(k97Var);
                return;
            }
            if (i == 6) {
                fj2.x().L(MediaController.z().x());
                this.F1.performClick();
                return;
            } else {
                if (i == 7) {
                    G0(k97Var, false, new c20(this, k97Var, b), false);
                    return;
                }
                if (i == 8) {
                    v8a v8aVar = new v8a(getContext(), true, null, new e20(this, b), null);
                    v8aVar.Y1 = true;
                    v8aVar.Q1 = false;
                    v8aVar.f2.O(true);
                    v8aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = uic.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = k97.B0(k97Var.k);
        if (ai3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (ai3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", k97Var.f1());
        yt7.f(this.a).k(yt7.s, new Object[0]);
        launchActivity.u0(new gw1(bundle), false, false);
        dismiss();
    }

    public final void F0(k97 k97Var) {
        if (Build.VERSION.SDK_INT <= 28 || j21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = df4.C(k97Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = k97Var.T0();
        }
        String str = C;
        String str2 = k97Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !iq1.u(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            df4.H(this.a);
            str2 = df4.O(k97Var.k, false, true).toString();
        }
        String str3 = k97Var.F0() != null ? k97Var.F0().mime_type : "";
        MediaController.g0(str2, this.v2, 3, str, str3, new e20(this, b));
    }

    public final void G0(k97 k97Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = k97Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new i20(this, z2, k97Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H0(boolean z) {
        k97 k97Var = MediaController.z().v0;
        boolean z2 = false;
        if (k97Var != null) {
            if (z) {
                t20 t20Var = this.n1;
                int childCount = t20Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = t20Var.getChildAt(i);
                    if (!(childAt instanceof m30) || ((m30) childAt).getMessageObject() != k97Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.m2.indexOf(k97Var);
            if (this.k2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = fma.J0;
                z2 = true;
                l96 l96Var = this.o1;
                if (z3) {
                    l96Var.m0(indexOf);
                    return true;
                }
                l96Var.m0(this.m2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void I0(c8 c8Var, boolean z) {
        if (z) {
            int i = svb.Mj;
            c8Var.setTextColor(svb.w0(i, this.H0));
            c8Var.setIconColor(svb.w0(i, this.H0));
        } else {
            int i2 = svb.E8;
            c8Var.setTextColor(svb.w0(i2, this.H0));
            c8Var.setIconColor(svb.w0(i2, this.H0));
        }
    }

    public final void J0(final boolean z) {
        boolean D0 = D0();
        g61 g61Var = this.v1;
        g61 g61Var2 = this.u1;
        if (D0 || this.o2) {
            g61Var2.setVisibility(8);
            g61Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        g61Var2.setVisibility(0);
        g61Var.setVisibility(0);
        ViewPropertyAnimator duration = g61Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        n63 n63Var = n63.h;
        duration.setInterpolator(n63Var).withEndAction(new Runnable(this) { // from class: d20
            public final /* synthetic */ l30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                l30 l30Var = this.b;
                switch (b2) {
                    case 0:
                        l30Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        l30Var.v1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        g61Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(n63Var).withEndAction(new Runnable(this) { // from class: d20
            public final /* synthetic */ l30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                l30 l30Var = this.b;
                switch (b22) {
                    case 0:
                        l30Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        l30Var.v1.setVisibility(z2 ? 0 : 8);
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
    public final void K0(k97 k97Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(k97Var.k.attachPath)) {
                file = new File(k97Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                df4.H(this.a);
                file = df4.O(k97Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.v2);
                alertDialog$Builder.a.S = fg6.M0(R.string.AppName, null);
                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                alertDialog$Builder.a.U = fg6.M0(2131746893, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(k97Var.u1());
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
            this.v2.startActivityForResult(Intent.createChooser(intent, fg6.M0(2131745132, null)), 500);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // qy0
    public final int L() {
        o20 o20Var = this.t1;
        if (o20Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return o20Var.getMeasuredHeight() + this.r0;
        }
        int M = ul.M(13.0f);
        int translationY = (int) (this.n1.getTranslationY() + ((this.p2 - this.r0) - M));
        if (this.r0 + translationY < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
            float M2 = ul.M(4.0f) + M;
            translationY -= (int) ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + ul.m);
    }

    public final void L0(boolean z, boolean z2) {
        byte b = 1;
        gf0 gf0Var = this.Y1;
        o20 o20Var = this.X1;
        if (z) {
            if (o20Var.getVisibility() == 0 || this.b2) {
                return;
            }
            o20Var.setTag(1);
            b30 b30Var = this.x1;
            gf0Var.setImageBitmap(b30Var.a[b30Var.b ? 1 : 0].getImageReceiver().n());
            this.b2 = true;
            o1a.d(new z10(this, b));
            o20Var.setVisibility(0);
            o20Var.animate().alpha(1.0f).setDuration(180L).setListener(new x20(this, (byte) 0)).start();
            gf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (o20Var.getVisibility() != 0) {
            return;
        }
        o20Var.setTag(null);
        if (z2) {
            this.b2 = true;
            o20Var.animate().alpha(0.0f).setDuration(180L).setListener(new x20(this, b)).start();
            gf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            o20Var.setAlpha(0.0f);
            o20Var.setVisibility(4);
            gf0Var.setImageBitmap(null);
            gf0Var.setScaleX(0.9f);
            gf0Var.setScaleY(0.9f);
        }
    }

    public final void M0(m30 m30Var, k97 k97Var) {
        byte b = 1;
        sy5 J = sy5.J(this.c, this.H0, m30Var, true);
        byte b2 = 3;
        if (D0()) {
            J.l(R.drawable.msg_forward, fg6.M0(2131750540, null), new h20(this, J, k97Var, b2), !this.o2);
            J.l(R.drawable.msg_shareout, fg6.M0(2131745132, null), new h20(this, J, k97Var, (byte) 4), !this.o2);
            J.b(R.drawable.msg_delete, fg6.M0(2131751556, null), new h20(this, k97Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, fg6.M0(2131753901, null), new f20(J, y0(J, k97Var), b), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, fg6.M0(2131750540, null), new h20(this, J, k97Var, (byte) 6), !this.o2);
            J.l(R.drawable.msg_share, fg6.M0(2131745132, null), new h20(this, J, k97Var, (byte) 7), !this.o2);
            J.l(R.drawable.msg_view_file, fg6.M0(2131745015, null), new c20(this, k97Var, b), k97Var.f1() > 0);
        }
        J.Y(fg6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void N0() {
        if (this.w2 == 1) {
            this.z2 = System.currentTimeMillis();
            this.x2 = MediaController.z().v0.b0;
            p1 p1Var = this.D2;
            ul.r(p1Var);
            ul.e3(p1Var);
        }
    }

    public final void O0() {
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.t1.getVisibility() == 0 ? ul.M(150.0f) : -ul.M(30.0f))) / 2);
    }

    @Override // qy0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        x10 x10Var = new x10(this, (byte) 0);
        int i = svb.Dj;
        arrayList.add(new swb(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.Hj;
        arrayList.add(new swb(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (rwb) null, svb.h5));
        arrayList.add(new swb(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Kj));
        int i3 = svb.w7;
        t7 t7Var = this.K1;
        arrayList.add(new swb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.x7));
        int i4 = svb.Lj;
        t7 t7Var2 = this.Q1;
        arrayList.add(new swb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i4));
        arrayList.add(new swb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.Mj));
        int i5 = svb.E8;
        arrayList.add(new swb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i5));
        int i6 = svb.G8;
        arrayList.add(new swb(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i6));
        t7 t7Var3 = this.C1;
        arrayList.add(new swb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i4));
        arrayList.add(new swb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i5));
        arrayList.add(new swb(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, i6));
        q20 q20Var = this.z1;
        arrayList.add(new swb(q20Var, new d99[]{q20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new swb(q20Var, new d99[]{q20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new swb(q20Var, new d99[]{q20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = svb.i6;
        arrayList.add(new swb(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i7));
        arrayList.add(new swb(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i7));
        r20 r20Var = this.A1;
        arrayList.add(new swb(r20Var, new d99[]{r20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new swb(r20Var, new d99[]{r20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new swb(r20Var, new d99[]{r20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new swb(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i7));
        int i8 = svb.X5;
        arrayList.add(new swb(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i8));
        arrayList.add(new swb(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i8));
        arrayList.add(new swb(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        c30 c30Var = this.y1;
        arrayList.add(new swb(c30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(c30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        c30 c30Var2 = this.B1;
        arrayList.add(new swb(c30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(c30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.xj));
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
        int A;
        float min;
        AnimatorSet animatorSet;
        boolean z;
        t20 t20Var = this.n1;
        if (t20Var.getChildCount() <= 0) {
            int paddingTop = t20Var.getPaddingTop();
            this.p2 = paddingTop;
            t20Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = t20Var.getChildAt(0);
        md9 md9Var = (md9) t20Var.H(childAt);
        int top = childAt instanceof m30 ? childAt.getTop() : childAt.getBottom();
        int M = ul.M(7.0f);
        if (top < ul.M(7.0f) || md9Var == null || md9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= ul.M(12.0f);
        a30 a30Var = this.i1;
        Object tag = a30Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                a30Var.setTag(num);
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
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(a30Var, (Property<a30, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a30Var, this.H2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.h1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.r2.setDuration(320L);
                this.r2.setInterpolator(n63.h);
                this.r2.addListener(new x20(this, b));
                this.r2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t20Var.getLayoutParams();
            A = f10.A(11.0f, layoutParams.topMargin - ul.m, top);
            if (this.p2 != A) {
                this.p2 = A;
                t20Var.setTopGlowOffset((A - layoutParams.topMargin) - ul.m);
                this.b.invalidate();
            }
            int M2 = ul.M(13.0f);
            min = this.r0 + ((int) (t20Var.getTranslationY() + ((this.p2 - this.r0) - M2))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - r0) - this.r0) / (ul.M(4.0f) + M2)) : 1.0f;
            this.C2 = min;
            if (min <= 0.5f && qo2.h(svb.w0(svb.h5, this.H0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.B2) {
                this.B2 = z2;
                ul.n3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            a30Var.setTag(num);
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
            this.r2.setInterpolator(n63.h);
            this.r2.addListener(new x20(this, b2));
            this.r2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) t20Var.getLayoutParams();
        A = f10.A(11.0f, layoutParams2.topMargin - ul.m, top);
        if (this.p2 != A) {
        }
        int M22 = ul.M(13.0f);
        if (this.r0 + ((int) (t20Var.getTranslationY() + ((this.p2 - this.r0) - M22))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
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
        float f = MediaController.z().r0;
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
                int i2 = svb.E8;
                c8Var.d(svb.w0(i2, this.H0), svb.w0(i2, this.H0));
            } else {
                c8 c8Var2 = c8VarArr[i];
                int i3 = svb.Fi;
                c8Var2.d(svb.w0(i3, this.H0), svb.w0(i3, this.H0));
            }
            i++;
        }
    }

    @Override // qy0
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
    
        if (org.telegram.messenger.MediaController.z().G() == false) goto L14;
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
    public final void R0(k97 k97Var, boolean z) {
        boolean z2;
        float f;
        int i;
        d30 d30Var = this.I1;
        if (d30Var != null) {
            if (d30Var.x) {
                i = (int) (k97Var.M0() * d30Var.getProgress());
            } else {
                if (this.x2 >= 0.0f) {
                    int i2 = this.w2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        d30Var.e(z, k97Var.b0);
                    } else {
                        d30Var.e(z, this.x2);
                    }
                    f = 1.0f;
                    if (!this.f2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                            if (MediaController.z().m0) {
                                f = df4.H(this.a).u(this.q2, k97Var.b0);
                            }
                            this.e2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        jxa jxaVar = this.d2;
                        jxaVar.m.i = f * 1000.0f;
                        jxaVar.h();
                    }
                    if (z2) {
                        i = k97Var.i0;
                    } else {
                        i = (int) (k97Var.M0() * d30Var.getProgress());
                        k97Var.i0 = i;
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
                this.J1.l(ul.h0(i, false, false), false);
            }
            d30Var.g(k97Var);
        }
    }

    public final void S0() {
        int i = fma.N0;
        t7 t7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = svb.Mj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(svb.w0(i2, this.H0));
                svb.H1(t7Var.getBackground(), svb.w0(i2, this.H0) & 436207615, true);
                t7Var.setContentDescription(fg6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (fma.I0) {
            if (i == 0) {
                t7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                t7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!fma.J0) {
            t7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            t7Var.setIcon(R.drawable.player_new_order);
        } else {
            t7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !fma.I0 && !fma.J0) {
            int i3 = svb.Lj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(svb.w0(i3, this.H0));
            svb.H1(t7Var.getBackground(), svb.w0(svb.i6, this.H0), true);
            t7Var.setContentDescription(fg6.M0(2131754781, null));
            return;
        }
        int i4 = svb.Mj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(svb.w0(i4, this.H0));
        svb.H1(t7Var.getBackground(), svb.w0(i4, this.H0) & 436207615, true);
        if (i != 0) {
            t7Var.setContentDescription(fg6.M0(2131754782, null));
        } else if (fma.I0) {
            t7Var.setContentDescription(fg6.M0(2131744995, null));
        } else {
            t7Var.setContentDescription(fg6.M0(2131745699, null));
        }
    }

    public final void T0() {
        I0(this.T1, fma.I0);
        I0(this.U1, fma.J0);
        I0(this.S1, fma.N0 == 1);
        I0(this.R1, fma.N0 == 2);
    }

    public final void U0() {
        int w0 = svb.w0(this.j2 ? svb.a7 : svb.h5, this.H0);
        if (w0 != this.J2) {
            this.J2 = w0;
            o0(w0);
        }
        int w02 = svb.w0(svb.Lj, this.H0);
        q20 q20Var = this.z1;
        if (q20Var != null) {
            q20Var.h(w02, "Triangle 3");
            q20Var.h(w02, "Triangle 4");
            q20Var.h(w02, "Rectangle 4");
        }
        r20 r20Var = this.A1;
        if (r20Var != null) {
            r20Var.h(w02, "Triangle 3");
            r20Var.h(w02, "Triangle 4");
            r20Var.h(w02, "Rectangle 4");
        }
        d30 d30Var = this.I1;
        if (d30Var != null) {
            d30Var.setOuterColor(svb.w0(svb.Kj, this.H0));
        }
        boolean z = false;
        t7 t7Var = this.K1;
        if (t7Var != null) {
            float f = MediaController.z().r0;
            int w03 = svb.w0(!A0(f, 1.0f) ? svb.Fi : svb.x7, this.H0);
            mwa mwaVar = this.L1;
            if (mwaVar != null) {
                mwaVar.a.u(w03);
                Paint paint = mwaVar.b;
                if (paint != null) {
                    paint.setColor(w03);
                }
            }
            svb.H1(t7Var.getBackground(), w03 & 436207615, true);
            int i = 0;
            while (true) {
                c8[] c8VarArr = this.O1;
                if (i >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i] != null) {
                    int w04 = svb.w0(A0(f, P2[i]) ? svb.Fi : svb.E8, this.H0);
                    c8VarArr[i].d(w04, w04);
                }
                i++;
            }
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            s20 s20Var = this.F1;
            if (s20Var != null && s20Var.b()) {
                z = true;
            }
            int w05 = svb.w0(svb.E8, this.H0);
            int w06 = svb.w0(svb.F8, this.H0);
            int i2 = svb.Di;
            c8Var.f(w05, w06, svb.w0(i2, this.H0), z);
            this.E1.setSelectorColor((s20Var == null || !s20Var.b()) ? svb.w0(svb.i6, this.H0) : svb.r1(0.1f, svb.w0(i2, this.H0)));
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
        gf0 gf0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        b30 b30Var;
        k97 k97Var = MediaController.z().v0;
        if (k97Var == null) {
            if (!z) {
                this.n2 = null;
                return;
            }
        } else if (k97Var.J3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = k97Var == this.n2;
            this.n2 = k97Var;
            long j = k97Var.T;
            t7 t7Var = this.C1;
            if (j != 0 || k97Var.f1() <= -2000000000) {
                t7Var.setVisibility(4);
            } else {
                t7Var.setVisibility(0);
            }
            long B0 = k97.B0(k97Var.k);
            long j2 = k97Var.F0() != null ? k97Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && qh7.s1(this.a).E2(B0)) || qh7.s1(this.a).E2(k97.B0(k97Var.k)) || k97Var.k.noforwards;
            if (z3 != this.o2) {
                this.o2 = z3;
                o20 o20Var = this.t1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o20Var.getLayoutParams();
                layoutParams.height = ul.M(((z3 || D0()) ? 0 : 52) + yt7.I2);
                o20Var.setLayoutParams(layoutParams);
                View view = this.k1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = ul.M(yt7.I2 + ((D0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                t7Var.u(1);
                t7Var.u(2);
                t7Var.u(5);
                t7Var.u(6);
                t7Var.setAdditionalYOffset(-ul.M(16.0f));
            } else {
                t7Var.S(1);
                t7Var.S(2);
                t7Var.S(5);
                t7Var.setAdditionalYOffset(-ul.M(197.0f));
            }
            String str2 = k97Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(k97Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                df4.H(this.a);
                file = df4.O(k97Var.k, false, true);
            }
            Object[] objArr2 = fma.w0 && ((int) k97.B0(k97Var.k)) != 0 && k97Var.J3();
            boolean exists = file.exists();
            ImageView imageView2 = this.V1;
            d30 d30Var = this.I1;
            b96 b96Var = this.H1;
            if (exists || objArr2 == true) {
                ss3.q(this.a).v(this);
                b96Var.setVisibility(4);
                d30Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String T0 = k97Var.T0();
                ss3.q(this.a).a(T0, null, this);
                Float s = rr5.z().s(T0);
                b96Var.a(false, s != null ? s.floatValue() : 0.0f);
                b96Var.setVisibility(0);
                d30Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            R0(k97Var, !z2);
            b30 b30Var2 = this.x1;
            gf0 gf0Var2 = !z2 ? b30Var2.a[!b30Var2.b ? 1 : 0] : b30Var2.a[b30Var2.b ? 1 : 0];
            k10 k10Var = MediaController.z().E0;
            if (!z2) {
                AnimatorSet animatorSet = b30Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                b30Var2.c = new AnimatorSet();
                boolean z4 = b30Var2.b;
                boolean z5 = !z4;
                b30Var2.b = z5;
                gf0[] gf0VarArr = b30Var2.a;
                gf0 gf0Var3 = gf0VarArr[z4 ? 1 : 0];
                gf0 gf0Var4 = gf0VarArr[z5 ? 1 : 0];
                boolean B = gf0Var3.getImageReceiver().B();
                gf0Var4.setAlpha(B ? 1.0f : 0.0f);
                gf0Var4.setScaleX(0.8f);
                gf0Var4.setScaleY(0.8f);
                gf0Var4.setVisibility(0);
                if (B) {
                    gf0Var3.bringToFront();
                } else {
                    gf0Var3.setVisibility(8);
                    gf0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(n63.g);
                ofFloat.addUpdateListener(new g30(objArr == true ? 1 : 0, gf0Var4, B));
                if (B) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(gf0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(n63.i);
                    ofFloat2.addUpdateListener(new zk(gf0Var3, gf0Var4, b));
                    ofFloat2.addListener(new h0(gf0Var3, (byte) 16));
                    b30Var = b30Var2;
                    b30Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    b30Var = b30Var2;
                    b30Var.c.play(ofFloat);
                }
                b30Var.c.start();
            }
            if (k10Var == null || (bitmap = k10Var.o) == null) {
                this.q2 = df4.s(null, k97Var.F0());
                this.f2 = false;
                String u0 = k97Var.u0(false);
                sr5 C0 = C0(k97Var);
                if (TextUtils.isEmpty(u0)) {
                    gf0Var = gf0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (C0 != null) {
                        gf0Var.i(1, 0L, null, C0, k97Var, null, null, null);
                    } else {
                        str = null;
                        gf0Var.setImageDrawable(null);
                        gf0Var.invalidate();
                    }
                } else {
                    sr5 g = sr5.g(u0);
                    gf0Var = gf0Var2;
                    imageView = imageView2;
                    i = 8;
                    gf0Var.i(1, 0L, g, C0, k97Var, null, null, null);
                }
                str = null;
                gf0Var.invalidate();
            } else {
                gf0Var2.setImageBitmap(bitmap);
                this.q2 = null;
                this.f2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.z().G();
            gm8 gm8Var = this.W1;
            if (G) {
                gm8Var.a(false, true);
                imageView.setContentDescription(fg6.M0(2131754925, str));
            } else {
                gm8Var.a(true, true);
                imageView.setContentDescription(fg6.M0(2131754926, str));
            }
            String z1 = k97Var.z1(true);
            String x1 = k97Var.x1(true);
            this.y1.setText(z1);
            this.B1.setText(x1);
            kh7 G1 = qh7.s1(this.a).G1();
            this.u1.setLoading(G1.c);
            J0(G1.b.contains(Long.valueOf(j2)));
            int M0 = (int) k97Var.M0();
            this.t2 = M0;
            TextView textView = this.P1;
            if (textView != null) {
                textView.setText(M0 != 0 ? ul.h0(M0, false, false) : "-:--");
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
            MediaController z6 = MediaController.z();
            ArrayList arrayList = z6.S0;
            if (arrayList.size() > 1) {
                ArrayList arrayList2 = new ArrayList();
                int i2 = z6.V0;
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
                arrayList2.add((k97) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((k97) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    k97 k97Var2 = (k97) arrayList2.get(i5);
                    sr5 C02 = C0(k97Var2);
                    if (C02 != null) {
                        if (C02.g != null) {
                            rr5 z7 = rr5.z();
                            z7.s.b(new vq5(z7, C02.g, (byte) 4));
                        } else {
                            df4.H(this.a).X(C02, k97Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // qy0
    public final boolean d0(View view) {
        o20 o20Var = this.X1;
        if (view != o20Var) {
            return false;
        }
        o20Var.layout(0, 0, o20Var.getMeasuredWidth(), o20Var.getMeasuredHeight());
        return true;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        m30 m30Var;
        k97 messageObject;
        m30 m30Var2;
        k97 messageObject2;
        k97 k97Var;
        int i3 = yt7.j2;
        int i4 = yt7.h2;
        int i5 = yt7.i2;
        t20 t20Var = this.n1;
        if (i == i3 || i == i5 || i == i4) {
            V0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = t20Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = t20Var.getChildAt(i6);
                    if ((childAt instanceof m30) && (messageObject = (m30Var = (m30) childAt).getMessageObject()) != null && (k97.R4(messageObject.k) || messageObject.J3())) {
                        m30Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.z().v0 != null) {
                    if (MediaController.z().G()) {
                        N0();
                    } else if (this.w2 == 1 && this.x2 != -1.0f) {
                        p1 p1Var = this.D2;
                        ul.r(p1Var);
                        this.A2 = 0L;
                        p1Var.run();
                        this.x2 = -1.0f;
                    }
                }
            } else {
                if (((k97) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = t20Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = t20Var.getChildAt(i7);
                    if ((childAt2 instanceof m30) && (messageObject2 = (m30Var2 = (m30) childAt2).getMessageObject()) != null && (k97.R4(messageObject2.k) || messageObject2.J3())) {
                        m30Var2.b(false, true);
                    }
                }
            }
            yi2 yi2Var = this.D1;
            if (yi2Var != null) {
                yi2Var.a(yo.w());
                return;
            }
            return;
        }
        if (i == yt7.g2) {
            k97 k97Var2 = MediaController.z().v0;
            if (k97Var2 == null || !k97Var2.J3()) {
                return;
            }
            R0(k97Var2, false);
            return;
        }
        if (i == yt7.O4) {
            Q0(true);
            return;
        }
        int i8 = yt7.M0;
        k30 k30Var = this.p1;
        if (i == i8) {
            this.l2 = MediaController.z().R0;
            this.m2 = MediaController.z().S0;
            k30Var.f();
            return;
        }
        if (i == yt7.N0) {
            this.l2 = MediaController.z().R0;
            this.m2 = MediaController.z().S0;
            k30Var.f();
            if (fma.J0) {
                t20Var.G0();
                int intValue = ((Integer) objArr[0]).intValue();
                l96 l96Var = this.o1;
                l96Var.K0();
                int M0 = l96Var.M0();
                if (M0 != -1) {
                    View m = l96Var.m(M0);
                    l96Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == yt7.a2) {
            if (((String) objArr[0]).equals(this.q2)) {
                V0(false);
                this.f2 = true;
                return;
            }
            return;
        }
        if (i != yt7.Z1) {
            if (i == yt7.Y3) {
                V0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.q2) || (k97Var = MediaController.z().v0) == null) {
            return;
        }
        if (!this.f2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                r13 = MediaController.z().m0 ? df4.H(this.a).u(this.q2, k97Var.b0) : 1.0f;
                this.e2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            jxa jxaVar = this.d2;
            jxaVar.m.i = r13 * 1000.0f;
            jxaVar.h();
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        yt7.f(this.a).n(this, yt7.h2);
        yt7.f(this.a).n(this, yt7.i2);
        yt7.f(this.a).n(this, yt7.j2);
        yt7.f(this.a).n(this, yt7.g2);
        yt7.f(this.a).n(this, yt7.a2);
        yt7.f(this.a).n(this, yt7.Z1);
        yt7.f(this.a).n(this, yt7.M0);
        yt7.f(this.a).n(this, yt7.N0);
        yt7.f(this.a).n(this, yt7.Y3);
        yt7.e().n(this, yt7.O4);
        ss3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override // qy0
    public final boolean e0(View view) {
        o20 o20Var = this.X1;
        if (view != o20Var) {
            return false;
        }
        hy0 hy0Var = this.c;
        o20Var.measure(View.MeasureSpec.makeMeasureSpec(hy0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hy0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // qs3
    public final int getObserverTag() {
        return this.u2;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        this.H1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // qy0
    public final void l0() {
        super.l0();
        try {
            if (this.a2 != null && this.Q1 != null && this.C1 != null && this.H1 != null) {
                z0();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && qo2.h(svb.w0(svb.h5, this.H0)) > 0.699999988079071d;
                if (z != this.B2) {
                    this.B2 = z;
                    ul.n3(this, z);
                }
            }
        } catch (Exception e3) {
            if4.g(e3, true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void onBackPressed() {
        a30 a30Var = this.i1;
        if (a30Var != null && a30Var.o0) {
            a30Var.s(true);
        } else if (this.X1.getTag() != null) {
            L0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        O2 = this;
    }

    public final void updateColors() {
        t7 t7Var = this.K1;
        if (t7Var != null) {
            int w0 = svb.w0(!A0(MediaController.z().r0, 1.0f) ? svb.Fi : svb.x7, this.H0);
            mwa mwaVar = this.L1;
            if (mwaVar != null) {
                mwaVar.a.u(w0);
                Paint paint = mwaVar.b;
                if (paint != null) {
                    paint.setColor(w0);
                }
            }
            t7Var.setBackground(svb.f0(w0 & 436207615, 1, ul.M(14.0f)));
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            s20 s20Var = this.F1;
            boolean z = s20Var != null && s20Var.b();
            int w02 = svb.w0(svb.E8, this.H0);
            int w03 = svb.w0(svb.F8, this.H0);
            int i = svb.Di;
            c8Var.f(w02, w03, svb.w0(i, this.H0), z);
            this.E1.setSelectorColor((s20Var == null || !s20Var.b()) ? svb.w0(svb.i6, this.H0) : svb.r1(0.1f, svb.w0(i, this.H0)));
        }
    }

    @Override // qy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.Gj));
        hashSet.add(Integer.valueOf(svb.Kj));
        hashSet.add(Integer.valueOf(svb.Jj));
        hashSet.add(Integer.valueOf(svb.Zd));
        hashSet.add(Integer.valueOf(svb.ae));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.md));
        hashSet.add(Integer.valueOf(svb.ld));
        hashSet.add(Integer.valueOf(svb.af));
        hashSet.add(Integer.valueOf(svb.Ec));
        hashSet.add(Integer.valueOf(svb.Ze));
    }

    public final sy5 y0(sy5 sy5Var, k97 k97Var) {
        kh7 G1 = qh7.s1(this.a).G1();
        TLRPC.Document F0 = k97Var.F0();
        long j = F0 != null ? F0.id : 0L;
        sy5 M = sy5Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new uo1(sy5Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, fg6.M0(2131753898, null), new h20(this, k97Var, sy5Var, b), !G1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, fg6.M0(2131753895, null), new h20(this, k97Var, sy5Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, fg6.M0(2131753899, null), new h20(this, k97Var, sy5Var, (byte) 2), false);
        M.k();
        M.p(12, ul.M(200.0f), fg6.M0(2131753900, null));
        return M;
    }

    public final void z0() {
        t7 t7Var = this.Q1;
        int w0 = svb.w0(((Integer) t7Var.getTag()).intValue(), this.H0);
        int w02 = svb.w0(svb.Lj, this.H0);
        int w03 = svb.w0(svb.i6, this.H0);
        if (!this.K2 || w0 != this.L2) {
            this.L2 = w0;
            t7Var.setIconColor(w0);
        }
        boolean z = this.K2;
        t7 t7Var2 = this.C1;
        if (!z || w02 != this.M2) {
            this.M2 = w02;
            t7Var2.setIconColor(w02);
        }
        if (!this.K2 || w03 != this.N2) {
            this.N2 = w03;
            svb.H1(t7Var.getBackground(), w03, true);
            svb.H1(t7Var2.getBackground(), w03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(svb.w0(svb.Kj, this.H0));
        T0();
        int i = svb.G8;
        t7Var.I(svb.w0(i, this.H0));
        int i2 = svb.E8;
        t7Var2.O(svb.w0(i2, this.H0), false);
        t7Var2.O(svb.w0(i2, this.H0), true);
        t7Var2.I(svb.w0(i, this.H0));
    }

    @Override // qs3
    public final void C(boolean z) {
    }

    @Override // qs3
    public final void O(String str) {
    }

    @Override // qs3
    public final void m(long j, long j2) {
    }
}
