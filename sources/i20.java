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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i20 extends nx0 implements hq7, wq3 {
    public static i20 S2;
    public static final float[] T2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final pw5 A1;
    public int A2;
    public final y10 B1;
    public float B2;
    public final z10 C1;
    public int C2;
    public final m10 D1;
    public long D2;
    public final n10 E1;
    public long E2;
    public final z10 F1;
    public boolean F2;
    public final r7 G1;
    public float G2;
    public final nh2 H1;
    public final p1 H2;
    public a8 I1;
    public t10 I2;
    public final o10 J1;
    public long J2;
    public final boolean K1;
    public float K2;
    public final u66 L1;
    public final v10 L2;
    public final a20 M1;
    public ValueAnimator M2;
    public final xpa N1;
    public int N2;
    public final r7 O1;
    public boolean O2;
    public final tsa P1;
    public int P2;
    public final v7 Q1;
    public int Q2;
    public boolean R1;
    public int R2;
    public final a8[] S1;
    public final TextView T1;
    public final r7 U1;
    public final a8 V1;
    public final a8 W1;
    public final a8 X1;
    public final a8 Y1;
    public final ImageView Z1;
    public final wi8 a2;
    public final k10 b2;
    public final de0 c2;
    public final r7 d2;
    public final r7 e2;
    public boolean f2;
    public final View[] g2;
    public final pta h2;
    public long i2;
    public boolean j2;
    public boolean k2;
    public final View l1;
    public int l2;
    public final x10 m1;
    public int m2;
    public final View n1;
    public final boolean n2;
    public final View o1;
    public final boolean o2;
    public boolean p1;
    public ze7 p2;
    public boolean q1;
    public ArrayList q2;
    public final p10 r1;
    public a77 r2;
    public final e76 s1;
    public boolean s2;
    public final h20 t1;
    public int t2;
    public final LinearLayout u1;
    public String u2;
    public final TextView v1;
    public AnimatorSet v2;
    public final TextView w1;
    public int w2;
    public final k10 x1;
    public int x2;
    public final d51 y1;
    public final int y2;
    public final d51 z1;
    public final LaunchActivity z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i20(Activity activity, final trb trbVar) {
        super(1, trbVar, (Context) activity, true);
        int i;
        r6 r6Var;
        TLRPC.User X1;
        byte b = 1;
        a8[] a8VarArr = new a8[6];
        this.S1 = a8VarArr;
        View[] viewArr = new View[5];
        this.g2 = viewArr;
        this.k2 = true;
        this.l2 = -1;
        this.t2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.B2 = -1.0f;
        this.G2 = -1.0f;
        this.H2 = new p1(this, (byte) 4);
        this.L2 = new v10(this);
        this.r = true;
        J();
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            i = a77Var.K1;
            this.a = i;
        } else {
            i = wec.t0;
            this.a = i;
        }
        this.z2 = (LaunchActivity) activity;
        this.y2 = yq3.q(i).k();
        lq7.f(this.a).b(this, lq7.f2);
        lq7.f(this.a).b(this, lq7.g2);
        lq7.f(this.a).b(this, lq7.h2);
        lq7.f(this.a).b(this, lq7.e2);
        lq7.f(this.a).b(this, lq7.Y1);
        lq7.f(this.a).b(this, lq7.X1);
        lq7.f(this.a).b(this, lq7.K0);
        lq7.f(this.a).b(this, lq7.L0);
        lq7.f(this.a).b(this, lq7.W3);
        lq7.e().b(this, lq7.M4);
        w10 w10Var = new w10(this, activity);
        this.b = w10Var;
        final byte b2 = 0;
        w10Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, 0, i2, 0);
        x10 x10Var = new x10(this, activity, trbVar, b2);
        this.m1 = x10Var;
        x10Var.setBackgroundColor(0);
        x10Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = xrb.Fj;
        vsb.l(x10Var, 1, i3, trbVar);
        vsb.l(x10Var, 3, xrb.Ej, trbVar);
        vsb.l(x10Var, 5, i3, trbVar);
        vsb.l(x10Var, 6, xrb.Gj, trbVar);
        x10Var.setOccupyStatusBar(true);
        r6 t = x10Var.t();
        t.setLayoutParams(rwe.e(-1, -1, lq7.D1));
        View view = new View(activity);
        this.l1 = view;
        vsb.h(xrb.h5, trbVar, view);
        x10Var.addView(view, 0, rwe.e(-1, -1, lq7.D1));
        view.setAlpha(0.0f);
        x10Var.setAlpha(0.0f);
        x10Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.n1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.o1 = view3;
        vsb.h(xrb.V5, trbVar, view3);
        k10 k10Var = new k10(this, activity, (byte) 2);
        this.x1 = k10Var;
        y10 y10Var = new y10(this, activity);
        this.B1 = y10Var;
        k10Var.addView(y10Var, rwe.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        z10 z10Var = new z10(this, activity, activity, b2);
        this.C1 = z10Var;
        k10Var.addView(z10Var, rwe.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        z10 z10Var2 = new z10(this, activity, activity, b);
        this.F1 = z10Var2;
        k10Var.addView(z10Var2, rwe.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        a20 a20Var = new a20(this, activity, trbVar);
        this.M1 = a20Var;
        a20Var.setLineWidth(4);
        a20Var.setDelegate(new rq9((Object) this, (byte) 8));
        a20Var.setReportChanges(true);
        k10Var.addView(a20Var, rwe.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        pta ptaVar = new pta(new yl4(0.0f));
        qta qtaVar = new qta();
        qtaVar.b(750.0f);
        qtaVar.a(1.0f);
        ptaVar.m = qtaVar;
        ptaVar.b(new h10(this, b2));
        this.h2 = ptaVar;
        u66 u66Var = new u66(activity);
        this.L1 = u66Var;
        u66Var.setVisibility(4);
        vsb.h(xrb.Kj, trbVar, u66Var);
        u66Var.setProgressColor(xrb.v0(xrb.Mj, this.J0));
        k10Var.addView(u66Var, rwe.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        xpa xpaVar = new xpa(activity);
        this.N1 = xpaVar;
        xpaVar.setTextSize(12);
        xpaVar.l("0:00", false);
        int i4 = xrb.Jj;
        vsb.W(xpaVar, i4, trbVar);
        xpaVar.setImportantForAccessibility(2);
        k10Var.addView(xpaVar, rwe.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.T1 = textView;
        textView.setTextSize(1, 12.0f);
        vsb.X(textView, i4, trbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        k10Var.addView(textView, rwe.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, xrb.v0(i4, this.J0), false, trbVar);
        this.O1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-hl.M(224.0f));
        r7Var.setContentDescription(xd6.M0(2131754800, null));
        r7Var.setDelegate(new u00(this, b2));
        tsa tsaVar = new tsa();
        this.P1 = tsaVar;
        r7Var.setIcon(tsaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), trbVar);
        this.Q1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new v00(this, b2));
        a8VarArr[0] = r7Var.e(0, R.drawable.msg_speed_slow, xd6.M0(2131744915, null));
        a8VarArr[1] = r7Var.e(1, R.drawable.msg_speed_normal, xd6.M0(2131744916, null));
        a8VarArr[2] = r7Var.e(2, R.drawable.msg_speed_medium, xd6.M0(2131744917, null));
        a8VarArr[3] = r7Var.e(3, R.drawable.msg_speed_fast, xd6.M0(2131744919, null));
        a8VarArr[4] = r7Var.e(4, R.drawable.msg_speed_veryfast, xd6.M0(2131744913, null));
        a8VarArr[5] = r7Var.e(5, R.drawable.msg_speed_superfast, xd6.M0(2131744914, null));
        if (hl.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(hl.M(8.0f));
        r7Var.setAdditionalYOffset(-hl.M(400.0f));
        r7Var.setShowedFromBottom(true);
        k10Var.addView(r7Var, rwe.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, trbVar, b));
        W0(false);
        k10 k10Var2 = new k10(this, activity, b2);
        k10Var.addView(k10Var2, rwe.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, trbVar);
        this.U1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-hl.M(166.0f));
        int i5 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i5, this.J0), 1, hl.M(18.0f));
        rsb M = vsb.M(i5);
        r7Var2.setBackground(f0);
        vsb.j(r7Var2, f0, null, M, trbVar);
        k10Var2.addView(r7Var2, rwe.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: w00
            public final /* synthetic */ i20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b3 = b2;
                i20 i20Var = this.b;
                switch (b3) {
                    case 0:
                        i20Var.Z0();
                        i20Var.U1.U(null, null);
                        break;
                    default:
                        o10 o10Var = i20Var.J1;
                        a77 a77Var2 = MediaController.z().v0;
                        if (a77Var2 != null) {
                            char c = 1;
                            jw5 J = jw5.J(i20Var.c, i20Var.J0, view4, true);
                            jw5 E0 = i20Var.E0(J, a77Var2);
                            byte b4 = 0;
                            if (!i20Var.J0()) {
                                J.l(R.drawable.msg_stories_save, xd6.M0(2131753901, null), new b10(J, E0, b4), !i20Var.s2);
                                if (!i20Var.s2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, xd6.M0(2131750539, null), new c10(i20Var, J, b4), !i20Var.s2);
                            J.l(R.drawable.msg_shareout, xd6.M0(2131745179, null), new c10(i20Var, J, c == true ? 1 : 0), !i20Var.s2);
                            J.l(R.drawable.msg_message, xd6.M0(2131745062, null), new c10(i20Var, J, (byte) 2), a77Var2.e1() > 0);
                            if (i20Var.K1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                i20Var.I1 = a8Var;
                                a8Var.j(xd6.M0(2131743236, null), R.drawable.menu_video_chromecast, null);
                                i20Var.I1.setOnClickListener(new t(i20Var, J, (byte) 20));
                                hl.C2(o10Var);
                                i20Var.I1.addView(o10Var, 0, rwe.c(-1.0f, -1));
                                i20Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new c10(i20Var, J, (byte) 3), xd6.M0(2131746364, null), i20Var.J0(), true);
                            J.a0(hl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.V1 = r7Var2.e(3, R.drawable.player_new_repeatone, xd6.M0(2131745992, null));
        this.W1 = r7Var2.e(4, R.drawable.player_new_repeatall, xd6.M0(2131745995, null));
        r7Var2.a(-1).getLayoutParams().height = hl.M(4.0f);
        this.X1 = r7Var2.e(2, R.drawable.player_new_shuffle, xd6.M0(2131745042, null));
        r7Var2.a(-1).getLayoutParams().height = hl.M(4.0f);
        this.Y1 = r7Var2.e(1, R.drawable.player_new_order, xd6.M0(2131745746, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new u00(this, b));
        int i6 = xrb.Nj;
        int v0 = xrb.v0(i6, this.J0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        m10 m10Var = new m10(this, activity, scaledTouchSlop);
        this.D1 = m10Var;
        viewArr[1] = m10Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        m10Var.setScaleType(scaleType);
        m10Var.f(R.raw.player_prev, 20, 20, null);
        m10Var.h(v0, "Triangle 3");
        m10Var.h(v0, "Triangle 4");
        m10Var.h(v0, "Rectangle 4");
        hf0 f02 = xrb.f0(xrb.v0(i5, this.J0), 1, hl.M(22.0f));
        rsb M2 = vsb.M(i5);
        m10Var.setBackground(f02);
        vsb.j(m10Var, f02, null, M2, trbVar);
        k10Var2.addView(m10Var, rwe.e(48, 48, 51));
        m10Var.setContentDescription(xd6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Z1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        wi8 wi8Var = new wi8(28);
        this.a2 = wi8Var;
        imageView.setImageDrawable(wi8Var);
        wi8Var.a(!MediaController.z().G(), false);
        vsb.s(imageView, i6, trbVar, PorterDuff.Mode.MULTIPLY);
        hf0 f03 = xrb.f0(xrb.v0(i5, this.J0), 1, hl.M(24.0f));
        rsb M3 = vsb.M(i5);
        imageView.setBackground(f03);
        vsb.j(imageView, f03, null, M3, trbVar);
        k10Var2.addView(imageView, rwe.e(48, 48, 51));
        imageView.setOnClickListener(new x00((byte) 0));
        n10 n10Var = new n10(this, activity, scaledTouchSlop);
        this.E1 = n10Var;
        viewArr[3] = n10Var;
        n10Var.setScaleType(scaleType);
        n10Var.f(R.raw.player_prev, 20, 20, null);
        n10Var.h(v0, "Triangle 3");
        n10Var.h(v0, "Triangle 4");
        n10Var.h(v0, "Rectangle 4");
        n10Var.setRotation(180.0f);
        hf0 f04 = xrb.f0(xrb.v0(i5, this.J0), 1, hl.M(22.0f));
        rsb M4 = vsb.M(i5);
        n10Var.setBackground(f04);
        vsb.j(n10Var, f04, null, M4, trbVar);
        k10Var2.addView(n10Var, rwe.e(48, 48, 51));
        n10Var.setContentDescription(xd6.M0(2131747973, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, trbVar);
        this.G1 = r7Var3;
        viewArr[4] = r7Var3;
        nh2 nh2Var = new nh2(activity, R.drawable.ic_ab_other, trbVar);
        this.H1 = nh2Var;
        r7Var3.setIcon(nh2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-hl.M(197.0f));
        final byte b3 = 1;
        hf0 f05 = xrb.f0(xrb.v0(i5, this.J0), 1, hl.M(18.0f));
        rsb M5 = vsb.M(i5);
        r7Var3.setBackground(f05);
        vsb.j(r7Var3, f05, null, M5, trbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: w00
            public final /* synthetic */ i20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                i20 i20Var = this.b;
                switch (b32) {
                    case 0:
                        i20Var.Z0();
                        i20Var.U1.U(null, null);
                        break;
                    default:
                        o10 o10Var = i20Var.J1;
                        a77 a77Var2 = MediaController.z().v0;
                        if (a77Var2 != null) {
                            char c = 1;
                            jw5 J = jw5.J(i20Var.c, i20Var.J0, view4, true);
                            jw5 E0 = i20Var.E0(J, a77Var2);
                            byte b4 = 0;
                            if (!i20Var.J0()) {
                                J.l(R.drawable.msg_stories_save, xd6.M0(2131753901, null), new b10(J, E0, b4), !i20Var.s2);
                                if (!i20Var.s2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, xd6.M0(2131750539, null), new c10(i20Var, J, b4), !i20Var.s2);
                            J.l(R.drawable.msg_shareout, xd6.M0(2131745179, null), new c10(i20Var, J, c == true ? 1 : 0), !i20Var.s2);
                            J.l(R.drawable.msg_message, xd6.M0(2131745062, null), new c10(i20Var, J, (byte) 2), a77Var2.e1() > 0);
                            if (i20Var.K1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                i20Var.I1 = a8Var;
                                a8Var.j(xd6.M0(2131743236, null), R.drawable.menu_video_chromecast, null);
                                i20Var.I1.setOnClickListener(new t(i20Var, J, (byte) 20));
                                hl.C2(o10Var);
                                i20Var.I1.addView(o10Var, 0, rwe.c(-1.0f, -1));
                                i20Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new c10(i20Var, J, (byte) 3), xd6.M0(2131746364, null), i20Var.J0(), true);
                            J.a0(hl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        k10Var2.addView(r7Var3, rwe.e(48, 48, 51));
        o10 o10Var = new o10(this, activity, (byte) 0);
        this.J1 = o10Var;
        this.K1 = true;
        try {
            o10Var.setRouteSelector(kd1.c(activity).a());
        } catch (Exception e) {
            ed4.g(e, true);
            this.K1 = false;
        }
        this.J1.setVisibility(4);
        nh2 nh2Var2 = this.H1;
        if (nh2Var2 != null) {
            nh2Var2.a(go.w());
        }
        this.G1.setShowedFromBottom(true);
        this.G1.setDelegate(new u00(this, (byte) 2));
        this.G1.setContentDescription(xd6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.u1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, rwe.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        vsb.s(imageView2, xrb.W5, trbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, rwe.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.v1 = textView2;
        int i7 = xrb.X5;
        vsb.X(textView2, i7, trbVar);
        textView2.setGravity(17);
        textView2.setText(xd6.M0(2131747966, null));
        textView2.setTypeface(hl.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(hl.M(40.0f), 0, hl.M(40.0f), 0);
        linearLayout.addView(textView2, rwe.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.w1 = textView3;
        vsb.X(textView3, i7, trbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(hl.M(40.0f), 0, hl.M(40.0f), 0);
        linearLayout.addView(textView3, rwe.t(-2, -2, 17, 0, 6, 0, 0));
        p10 p10Var = new p10(this, activity);
        this.r1 = p10Var;
        p10Var.setClipToPadding(false);
        getContext();
        e76 e76Var = new e76(1, false);
        this.s1 = e76Var;
        p10Var.setLayoutManager(e76Var);
        p10Var.setHorizontalScrollBarEnabled(false);
        p10Var.setVerticalScrollBarEnabled(false);
        this.b.addView(p10Var, rwe.e(-1, -1, 51));
        h20 h20Var = new h20(this, activity);
        this.t1 = h20Var;
        p10Var.setAdapter(h20Var);
        vsb.l(p10Var, 21, xrb.A5, trbVar);
        p10Var.setOnItemClickListener(new m5((byte) 1));
        p10Var.setOnItemLongClickListener(new u00(this, (byte) 3));
        p10Var.setOnScrollListener(new y(this, (byte) 5));
        d51 d51Var = new d51(trbVar, activity, true);
        d51Var.setRoundRadius(24);
        this.y1 = d51Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new gn2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xd6.M0(2131753910, null));
        d51Var.setText(spannableStringBuilder);
        d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: j10
            public final /* synthetic */ i20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                trb trbVar2 = trbVar;
                i20 i20Var = this.b;
                switch (b5) {
                    case 0:
                        a77 a77Var2 = MediaController.z().v0;
                        if (a77Var2 != null && i20Var.z2 != null) {
                            i20Var.M0(a77Var2, true, new kc((byte) 10), false);
                            i20Var.P0(true);
                            ls2.u(null, 2131753897, new e31((FrameLayout) i20Var.b, trbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        a77 a77Var3 = MediaController.z().v0;
                        if (a77Var3 != null && i20Var.z2 != null) {
                            i20Var.M0(a77Var3, false, new kc((byte) 10), false);
                            i20Var.P0(false);
                            ls2.u(null, 2131753896, new e31((FrameLayout) i20Var.b, trbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.x1.addView(d51Var, rwe.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        d51 d51Var2 = new d51(trbVar, activity, true);
        d51Var2.setRoundRadius(24);
        d51Var2.e();
        this.z1 = d51Var2;
        d51Var2.setText(xd6.M0(2131753902, null));
        d51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: j10
            public final /* synthetic */ i20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                trb trbVar2 = trbVar;
                i20 i20Var = this.b;
                switch (b52) {
                    case 0:
                        a77 a77Var2 = MediaController.z().v0;
                        if (a77Var2 != null && i20Var.z2 != null) {
                            i20Var.M0(a77Var2, true, new kc((byte) 10), false);
                            i20Var.P0(true);
                            ls2.u(null, 2131753897, new e31((FrameLayout) i20Var.b, trbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        a77 a77Var3 = MediaController.z().v0;
                        if (a77Var3 != null && i20Var.z2 != null) {
                            i20Var.M0(a77Var3, false, new kc((byte) 10), false);
                            i20Var.P0(false);
                            ls2.u(null, 2131753896, new e31((FrameLayout) i20Var.b, trbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.x1.addView(d51Var2, rwe.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ze7 ze7Var = MediaController.z().R0;
        this.p2 = ze7Var;
        boolean z = ze7Var != null;
        this.n2 = z;
        this.m1.n0 = z;
        this.o2 = J0();
        this.q2 = MediaController.z().S0;
        if (J0()) {
            r6Var = t;
            this.d2 = r6Var.a(8, R.drawable.msg_add);
        } else {
            r6Var = t;
        }
        r7 a = r6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q10(this, (byte) 0);
        this.e2 = a;
        a.setContentDescription(xd6.M0(2131745556, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(xd6.M0(2131745556, null));
        int i8 = xrb.Fj;
        vsb.X(searchField, i8, trbVar);
        vsb.D(searchField, xrb.Jj, trbVar);
        vsb.l(searchField, 30, i8, trbVar);
        if (z) {
            p10Var.u1();
            t0(xrb.v0(xrb.a7, trbVar));
            this.m1.setAlpha(1.0f);
            this.l1.setAlpha(0.0f);
            v10 v10Var = this.L2;
            x10 x10Var2 = this.m1;
            v10Var.getClass();
            v10Var.b(x10Var2, 0.0f);
        }
        boolean z2 = this.q2.size() > 1;
        h20Var.h = z2;
        if (z2) {
            p10Var.setVisibility(0);
            p10Var.setTranslationY(0.0f);
        } else {
            p10Var.setVisibility(8);
            p10Var.setTranslationY(hl.q.y);
        }
        h20Var.f();
        this.m1.setTitle(xd6.M0(2131753937, null));
        ze7 ze7Var2 = this.p2;
        if (ze7Var2 != null) {
            long j = ze7Var2.b;
            long e2 = wec.h(this.a).e();
            x10 x10Var3 = this.m1;
            if (j == e2) {
                x10Var3.setTitle(xd6.M0(2131746362, null));
            } else {
                x10Var3.setTitle(xd6.a0(null, null, 2131746363, ig3.s(this.p2.b)));
            }
        } else if (a77Var != null && MediaController.z().D0 == null) {
            long B0 = a77.B0(a77Var.k);
            boolean B = ig3.B(B0);
            int i9 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = ef7.s1(i9).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = ef7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.m1.setTitle(wv2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == wec.h(i9).e()) {
                long P1 = a77Var.P1();
                x10 x10Var4 = this.m1;
                if (P1 == 2666000) {
                    x10Var4.setTitle(xd6.M0(2131754237, null));
                } else {
                    x10Var4.setTitle(xd6.M0(2131745621, null));
                }
            } else {
                boolean D = ig3.D(B0);
                int i10 = this.a;
                if (D) {
                    TLRPC.User X12 = ef7.s1(i10).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.m1.setTitle(wv2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = ef7.s1(i10).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.m1.setTitle(M0.title);
                    }
                }
            }
        }
        if (J0()) {
            d51Var.setVisibility(8);
            d51Var2.setVisibility(8);
            pw5 pw5Var = new pw5(new r10(this, (byte) 0));
            this.A1 = pw5Var;
            pw5Var.h(p10Var);
        }
        this.b.addView(this.x1, rwe.e(-1, ((J0() || this.s2) ? 0 : 52) + lq7.I2, 83));
        this.b.addView(this.o1, new FrameLayout.LayoutParams(-1, hl.f1(), 83));
        ((FrameLayout.LayoutParams) this.x1.getLayoutParams()).height = hl.M(((J0() || this.s2) ? 0 : 52) + lq7.I2);
        ((FrameLayout.LayoutParams) this.o1.getLayoutParams()).bottomMargin = hl.M(lq7.I2 + ((J0() || this.s2) ? 0 : 52));
        this.b.addView(this.n1, rwe.c(3.0f, -1));
        this.b.addView(this.m1);
        k10 k10Var3 = new k10(this, activity, (byte) 1);
        this.b2 = k10Var3;
        k10Var3.setAlpha(0.0f);
        k10Var3.setVisibility(4);
        this.c.addView(k10Var3);
        de0 de0Var = new de0(activity);
        this.c2 = de0Var;
        de0Var.setAspectFit(true);
        de0Var.setRoundRadius(hl.M(8.0f));
        de0Var.setScaleX(0.9f);
        de0Var.setScaleY(0.9f);
        k10Var3.addView(de0Var, rwe.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        b1(false);
        Y0();
        linearLayout.setVisibility((this.q1 && h20Var.b() == 0) ? 0 : 8);
        U0();
    }

    public static boolean G0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static mp5 I0(a77 a77Var) {
        TLRPC.Document F0 = a77Var.F0();
        TLRPC.PhotoSize x = F0 != null ? zc4.x(F0.thumbs, 360, false, null, false) : null;
        if (!(x instanceof TLRPC.TL_photoSize) && !(x instanceof TLRPC.TL_photoSizeProgressive)) {
            x = null;
        }
        if (x != null) {
            return mp5.c(x, F0);
        }
        String u0 = a77Var.u0(true);
        if (u0 != null) {
            return mp5.g(u0);
        }
        return null;
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final jw5 E0(jw5 jw5Var, a77 a77Var) {
        ye7 G1 = ef7.s1(this.a).G1();
        TLRPC.Document F0 = a77Var.F0();
        long j = F0 != null ? F0.id : 0L;
        jw5 M = jw5Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, xd6.M0(2131753741, null), new xn1(jw5Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, xd6.M0(2131753898, null), new d10(this, a77Var, jw5Var, b), !G1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, xd6.M0(2131753895, null), new d10(this, a77Var, jw5Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, xd6.M0(2131753899, null), new d10(this, a77Var, jw5Var, (byte) 2), false);
        M.k();
        M.p(12, hl.M(200.0f), xd6.M0(2131753900, null));
        return M;
    }

    public final void F0() {
        r7 r7Var = this.U1;
        int v0 = xrb.v0(((Integer) r7Var.getTag()).intValue(), this.J0);
        int v02 = xrb.v0(xrb.Nj, this.J0);
        int v03 = xrb.v0(xrb.i6, this.J0);
        if (!this.O2 || v0 != this.P2) {
            this.P2 = v0;
            r7Var.setIconColor(v0);
        }
        boolean z = this.O2;
        r7 r7Var2 = this.G1;
        if (!z || v02 != this.Q2) {
            this.Q2 = v02;
            r7Var2.setIconColor(v02);
        }
        if (!this.O2 || v03 != this.R2) {
            this.R2 = v03;
            xrb.F1(r7Var.getBackground(), v03, true);
            xrb.F1(r7Var2.getBackground(), v03, true);
        }
        this.O2 = true;
        this.L1.setProgressColor(xrb.v0(xrb.Mj, this.J0));
        Z0();
        int i = xrb.G8;
        r7Var.I(xrb.v0(i, this.J0));
        int i2 = xrb.E8;
        r7Var2.O(xrb.v0(i2, this.J0), false);
        r7Var2.O(xrb.v0(i2, this.J0), true);
        r7Var2.I(xrb.v0(i, this.J0));
    }

    public final void H0(a77 a77Var) {
        ArrayList u;
        TLRPC.TL_document tL_document;
        int i = wec.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.z2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = se4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        gk3 gk3Var = new gk3(j);
        if (a77Var.e1() >= 0) {
            u = se4.u(a77Var);
            tL_document = null;
        } else {
            if (!(a77Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) a77Var.F0();
            u = null;
        }
        gk3Var.E2 = new ot((Object) this, (Object) u, (Object) tL_document, (Object) a77Var, (byte) 1);
        launchActivity.t0(gk3Var);
        dismiss();
    }

    public final boolean J0() {
        ze7 ze7Var = this.p2;
        return ze7Var != null && ze7Var.b == wec.h(this.a).e();
    }

    public final void K0(int i) {
        LaunchActivity launchActivity;
        a77 a77Var = MediaController.z().v0;
        if (a77Var == null || (launchActivity = this.z2) == null) {
            return;
        }
        if (i == 1) {
            H0(a77Var);
            return;
        }
        if (i == 2) {
            Q0(a77Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                L0(a77Var);
                return;
            }
            if (i == 6) {
                uh2.G().V(MediaController.z().x());
                this.J1.performClick();
                return;
            } else {
                if (i == 7) {
                    M0(a77Var, false, new y00(this, a77Var, b), false);
                    return;
                }
                if (i == 8) {
                    j5a j5aVar = new j5a(getContext(), true, null, new a10(this, b), null);
                    j5aVar.c2 = true;
                    j5aVar.U1 = false;
                    j5aVar.j2.O(true);
                    j5aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = wec.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = a77.B0(a77Var.k);
        if (ig3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (ig3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", a77Var.e1());
        lq7.f(this.a).k(lq7.s, new Object[0]);
        launchActivity.u0(new cv1(bundle), false, false);
        dismiss();
    }

    public final void L0(a77 a77Var) {
        if (Build.VERSION.SDK_INT <= 28 || g11.b) {
            LaunchActivity launchActivity = this.z2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = zc4.C(a77Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = a77Var.S0();
        }
        String str = C;
        String str2 = a77Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !dp1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            zc4.H(this.a);
            str2 = zc4.N(a77Var.k, false, true).toString();
        }
        String str3 = a77Var.F0() != null ? a77Var.F0().mime_type : "";
        MediaController.g0(str2, this.z2, 3, str, str3, new a10(this, b));
    }

    public final void M0(a77 a77Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = a77Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new e10(this, z2, a77Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N0(boolean z) {
        a77 a77Var = MediaController.z().v0;
        boolean z2 = false;
        if (a77Var != null) {
            if (z) {
                p10 p10Var = this.r1;
                int childCount = p10Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = p10Var.getChildAt(i);
                    if (!(childAt instanceof j20) || ((j20) childAt).getMessageObject() != a77Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.q2.indexOf(a77Var);
            if (this.o2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = qia.K0;
                z2 = true;
                e76 e76Var = this.s1;
                if (z3) {
                    e76Var.m0(indexOf);
                    return true;
                }
                e76Var.m0(this.q2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void O0(a8 a8Var, boolean z) {
        if (z) {
            int i = xrb.Oj;
            a8Var.setTextColor(xrb.v0(i, this.J0));
            a8Var.setIconColor(xrb.v0(i, this.J0));
        } else {
            int i2 = xrb.E8;
            a8Var.setTextColor(xrb.v0(i2, this.J0));
            a8Var.setIconColor(xrb.v0(i2, this.J0));
        }
    }

    @Override // nx0
    public final int P() {
        k10 k10Var = this.x1;
        if (k10Var == null) {
            return 0;
        }
        if (this.q2.size() <= 1) {
            return k10Var.getMeasuredHeight() + this.t0;
        }
        int M = hl.M(13.0f);
        int translationY = (int) (this.r1.getTranslationY() + ((this.t2 - this.t0) - M));
        if (this.t0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = hl.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.t0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + hl.m);
    }

    public final void P0(final boolean z) {
        boolean J0 = J0();
        d51 d51Var = this.z1;
        d51 d51Var2 = this.y1;
        if (J0 || this.s2) {
            d51Var2.setVisibility(8);
            d51Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        d51Var2.setVisibility(0);
        d51Var.setVisibility(0);
        ViewPropertyAnimator duration = d51Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        v43 v43Var = v43.h;
        duration.setInterpolator(v43Var).withEndAction(new Runnable(this) { // from class: z00
            public final /* synthetic */ i20 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                i20 i20Var = this.b;
                switch (b2) {
                    case 0:
                        i20Var.y1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        i20Var.z1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        d51Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(v43Var).withEndAction(new Runnable(this) { // from class: z00
            public final /* synthetic */ i20 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                i20 i20Var = this.b;
                switch (b22) {
                    case 0:
                        i20Var.y1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        i20Var.z1.setVisibility(z2 ? 0 : 8);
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
    public final void Q0(a77 a77Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(a77Var.k.attachPath)) {
                file = new File(a77Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                zc4.H(this.a);
                file = zc4.N(a77Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.z2);
                alertDialog$Builder.a.S = xd6.M0(R.string.AppName, null);
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                alertDialog$Builder.a.U = xd6.M0(2131746937, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(a77Var.t1());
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
            this.z2.startActivityForResult(Intent.createChooser(intent, xd6.M0(2131745179, null)), 500);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void R0(boolean z, boolean z2) {
        byte b = 1;
        de0 de0Var = this.c2;
        k10 k10Var = this.b2;
        if (z) {
            if (k10Var.getVisibility() == 0 || this.f2) {
                return;
            }
            k10Var.setTag(1);
            y10 y10Var = this.B1;
            de0Var.setImageBitmap(y10Var.a[y10Var.b ? 1 : 0].getImageReceiver().n());
            this.f2 = true;
            dy9.d(new v00(this, b));
            k10Var.setVisibility(0);
            k10Var.animate().alpha(1.0f).setDuration(180L).setListener(new u10(this, (byte) 0)).start();
            de0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (k10Var.getVisibility() != 0) {
            return;
        }
        k10Var.setTag(null);
        if (z2) {
            this.f2 = true;
            k10Var.animate().alpha(0.0f).setDuration(180L).setListener(new u10(this, b)).start();
            de0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            k10Var.setAlpha(0.0f);
            k10Var.setVisibility(4);
            de0Var.setImageBitmap(null);
            de0Var.setScaleX(0.9f);
            de0Var.setScaleY(0.9f);
        }
    }

    @Override // nx0
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        t00 t00Var = new t00(this, (byte) 0);
        int i = xrb.Fj;
        arrayList.add(new xsb(this.m1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.Jj;
        arrayList.add(new xsb(this.m1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, (wsb) null, xrb.h5));
        arrayList.add(new xsb(this.L1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Mj));
        int i3 = xrb.w7;
        r7 r7Var = this.O1;
        arrayList.add(new xsb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.x7));
        int i4 = xrb.Nj;
        r7 r7Var2 = this.U1;
        arrayList.add(new xsb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new xsb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.Oj));
        int i5 = xrb.E8;
        arrayList.add(new xsb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i5));
        int i6 = xrb.G8;
        arrayList.add(new xsb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i6));
        r7 r7Var3 = this.G1;
        arrayList.add(new xsb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new xsb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i5));
        arrayList.add(new xsb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i6));
        m10 m10Var = this.D1;
        arrayList.add(new xsb(m10Var, new p59[]{m10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new xsb(m10Var, new p59[]{m10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new xsb(m10Var, new p59[]{m10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = xrb.i6;
        arrayList.add(new xsb(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i7));
        arrayList.add(new xsb(this.Z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i7));
        n10 n10Var = this.E1;
        arrayList.add(new xsb(n10Var, new p59[]{n10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new xsb(n10Var, new p59[]{n10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new xsb(n10Var, new p59[]{n10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new xsb(this.E1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i7));
        int i8 = xrb.X5;
        arrayList.add(new xsb(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i8));
        arrayList.add(new xsb(this.w1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i8));
        arrayList.add(new xsb(this.L1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.L1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        z10 z10Var = this.C1;
        arrayList.add(new xsb(z10Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(z10Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        z10 z10Var2 = this.F1;
        arrayList.add(new xsb(z10Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(z10Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.zj));
        return arrayList;
    }

    public final void S0(j20 j20Var, a77 a77Var) {
        byte b = 1;
        jw5 J = jw5.J(this.c, this.J0, j20Var, true);
        byte b2 = 3;
        if (J0()) {
            J.l(R.drawable.msg_forward, xd6.M0(2131750539, null), new d10(this, J, a77Var, b2), !this.s2);
            J.l(R.drawable.msg_shareout, xd6.M0(2131745179, null), new d10(this, J, a77Var, (byte) 4), !this.s2);
            J.b(R.drawable.msg_delete, xd6.M0(2131751555, null), new d10(this, a77Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, xd6.M0(2131753901, null), new b10(J, E0(J, a77Var), b), !this.s2);
            if (!this.s2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, xd6.M0(2131750539, null), new d10(this, J, a77Var, (byte) 6), !this.s2);
            J.l(R.drawable.msg_share, xd6.M0(2131745179, null), new d10(this, J, a77Var, (byte) 7), !this.s2);
            J.l(R.drawable.msg_view_file, xd6.M0(2131745062, null), new y00(this, a77Var, b), a77Var.e1() > 0);
        }
        J.Y(xd6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void T0() {
        if (this.A2 == 1) {
            this.D2 = System.currentTimeMillis();
            this.B2 = MediaController.z().v0.b0;
            p1 p1Var = this.H2;
            hl.r(p1Var);
            hl.d3(p1Var);
        }
    }

    @Override // nx0
    public final boolean U(float f, float f2) {
        FrameLayout frameLayout = this.F;
        if (frameLayout != null && frameLayout.getChildCount() > 0) {
            View childAt = this.F.getChildAt(0);
            if (f2 >= childAt.getY() + this.F.getY()) {
                if (f2 <= childAt.getY() + this.F.getY() + childAt.getHeight()) {
                    if (f >= childAt.getX() + this.F.getX()) {
                        if (f <= childAt.getX() + this.F.getX() + childAt.getWidth()) {
                            return false;
                        }
                    }
                }
            }
        }
        int top = this.b.getTop();
        Drawable drawable = this.s0;
        return f2 < ((float) (top + (drawable != null ? drawable.getBounds().top : 0))) || f < ((float) this.b.getLeft()) || f > ((float) this.b.getRight());
    }

    public final void U0() {
        LinearLayout linearLayout = this.u1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.x1.getVisibility() == 0 ? hl.M(150.0f) : -hl.M(30.0f))) / 2);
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
    public final void V0() {
        Integer num;
        int A;
        float min;
        AnimatorSet animatorSet;
        boolean z;
        p10 p10Var = this.r1;
        if (p10Var.getChildCount() <= 0) {
            int paddingTop = p10Var.getPaddingTop();
            this.t2 = paddingTop;
            p10Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = p10Var.getChildAt(0);
        ba9 ba9Var = (ba9) p10Var.H(childAt);
        int top = childAt instanceof j20 ? childAt.getTop() : childAt.getBottom();
        int M = hl.M(7.0f);
        if (top < hl.M(7.0f) || ba9Var == null || ba9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= hl.M(12.0f);
        x10 x10Var = this.m1;
        Object tag = x10Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                x10Var.setTag(num);
                animatorSet = this.v2;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.v2 = null;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.v2 = animatorSet2;
                z = this.n2;
                byte b = 2;
                View view = this.n1;
                if (z) {
                    Property property = View.ALPHA;
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(x10Var, (Property<x10, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x10Var, this.L2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.l1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.v2.setDuration(320L);
                this.v2.setInterpolator(v43.h);
                this.v2.addListener(new u10(this, b));
                this.v2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p10Var.getLayoutParams();
            A = b00.A(11.0f, layoutParams.topMargin - hl.m, top);
            if (this.t2 != A) {
                this.t2 = A;
                p10Var.setTopGlowOffset((A - layoutParams.topMargin) - hl.m);
                this.b.invalidate();
            }
            int M2 = hl.M(13.0f);
            min = this.t0 + ((int) (p10Var.getTranslationY() + ((this.t2 - this.t0) - M2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.t0) / (hl.M(4.0f) + M2)) : 1.0f;
            this.G2 = min;
            if (min <= 0.5f && fn2.h(xrb.v0(xrb.h5, this.J0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.F2) {
                this.F2 = z2;
                hl.m3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            x10Var.setTag(num);
            animatorSet = this.v2;
            if (animatorSet != null) {
            }
            AnimatorSet animatorSet22 = new AnimatorSet();
            this.v2 = animatorSet22;
            z = this.n2;
            byte b2 = 2;
            View view2 = this.n1;
            if (z) {
            }
            this.v2.setDuration(320L);
            this.v2.setInterpolator(v43.h);
            this.v2.addListener(new u10(this, b2));
            this.v2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) p10Var.getLayoutParams();
        A = b00.A(11.0f, layoutParams2.topMargin - hl.m, top);
        if (this.t2 != A) {
        }
        int M22 = hl.M(13.0f);
        if (this.t0 + ((int) (p10Var.getTranslationY() + ((this.t2 - this.t0) - M22))) < a.getCurrentActionBarHeight()) {
        }
        this.G2 = min;
        if (min <= 0.5f) {
            z2 = true;
        }
        if (z2 == this.F2) {
        }
    }

    public final void W0(boolean z) {
        if (this.O1 == null) {
            return;
        }
        float f = MediaController.z().r0;
        this.P1.b(z, f);
        this.Q1.e(z, f);
        updateColors();
        boolean z2 = this.R1;
        int i = 0;
        this.R1 = false;
        while (true) {
            a8[] a8VarArr = this.S1;
            if (i >= a8VarArr.length) {
                return;
            }
            if (z2 || !G0(f, T2[i])) {
                a8 a8Var = a8VarArr[i];
                int i2 = xrb.E8;
                a8Var.d(xrb.v0(i2, this.J0), xrb.v0(i2, this.J0));
            } else {
                a8 a8Var2 = a8VarArr[i];
                int i3 = xrb.Hi;
                a8Var2.d(xrb.v0(i3, this.J0), xrb.v0(i3, this.J0));
            }
            i++;
        }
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
    public final void X0(a77 a77Var, boolean z) {
        boolean z2;
        float f;
        int i;
        a20 a20Var = this.M1;
        if (a20Var != null) {
            if (a20Var.x) {
                i = (int) (a77Var.L0() * a20Var.getProgress());
            } else {
                if (this.B2 >= 0.0f) {
                    int i2 = this.A2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        a20Var.e(z, a77Var.b0);
                    } else {
                        a20Var.e(z, this.B2);
                    }
                    f = 1.0f;
                    if (!this.j2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.i2) >= 500) {
                            if (MediaController.z().m0) {
                                f = zc4.H(this.a).u(this.u2, a77Var.b0);
                            }
                            this.i2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        pta ptaVar = this.h2;
                        ptaVar.m.i = f * 1000.0f;
                        ptaVar.h();
                    }
                    if (z2) {
                        i = a77Var.i0;
                    } else {
                        i = (int) (a77Var.L0() * a20Var.getProgress());
                        a77Var.i0 = i;
                    }
                }
                z2 = false;
                if (z2) {
                }
                f = 1.0f;
                if (!this.j2) {
                }
                if (f != -1.0f) {
                }
                if (z2) {
                }
            }
            if (this.w2 != i) {
                this.w2 = i;
                this.N1.l(hl.h0(i, false, false), false);
            }
            a20Var.g(a77Var);
        }
    }

    public final void Y0() {
        int i = qia.O0;
        r7 r7Var = this.U1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = xrb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(xrb.v0(i2, this.J0));
                xrb.F1(r7Var.getBackground(), xrb.v0(i2, this.J0) & 436207615, true);
                r7Var.setContentDescription(xd6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (qia.J0) {
            if (i == 0) {
                r7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                r7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!qia.K0) {
            r7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            r7Var.setIcon(R.drawable.player_new_order);
        } else {
            r7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !qia.J0 && !qia.K0) {
            int i3 = xrb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(xrb.v0(i3, this.J0));
            xrb.F1(r7Var.getBackground(), xrb.v0(xrb.i6, this.J0), true);
            r7Var.setContentDescription(xd6.M0(2131754781, null));
            return;
        }
        int i4 = xrb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(xrb.v0(i4, this.J0));
        xrb.F1(r7Var.getBackground(), xrb.v0(i4, this.J0) & 436207615, true);
        if (i != 0) {
            r7Var.setContentDescription(xd6.M0(2131754782, null));
        } else if (qia.J0) {
            r7Var.setContentDescription(xd6.M0(2131745042, null));
        } else {
            r7Var.setContentDescription(xd6.M0(2131745746, null));
        }
    }

    public final void Z0() {
        O0(this.X1, qia.J0);
        O0(this.Y1, qia.K0);
        O0(this.W1, qia.O0 == 1);
        O0(this.V1, qia.O0 == 2);
    }

    public final void a1() {
        int v0 = xrb.v0(this.n2 ? xrb.a7 : xrb.h5, this.J0);
        if (v0 != this.N2) {
            this.N2 = v0;
            t0(v0);
        }
        int v02 = xrb.v0(xrb.Nj, this.J0);
        m10 m10Var = this.D1;
        if (m10Var != null) {
            m10Var.h(v02, "Triangle 3");
            m10Var.h(v02, "Triangle 4");
            m10Var.h(v02, "Rectangle 4");
        }
        n10 n10Var = this.E1;
        if (n10Var != null) {
            n10Var.h(v02, "Triangle 3");
            n10Var.h(v02, "Triangle 4");
            n10Var.h(v02, "Rectangle 4");
        }
        a20 a20Var = this.M1;
        if (a20Var != null) {
            a20Var.setOuterColor(xrb.v0(xrb.Mj, this.J0));
        }
        boolean z = false;
        r7 r7Var = this.O1;
        if (r7Var != null) {
            float f = MediaController.z().r0;
            int v03 = xrb.v0(!G0(f, 1.0f) ? xrb.Hi : xrb.x7, this.J0);
            tsa tsaVar = this.P1;
            if (tsaVar != null) {
                tsaVar.a.u(v03);
                Paint paint = tsaVar.b;
                if (paint != null) {
                    paint.setColor(v03);
                }
            }
            xrb.F1(r7Var.getBackground(), v03 & 436207615, true);
            int i = 0;
            while (true) {
                a8[] a8VarArr = this.S1;
                if (i >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i] != null) {
                    int v04 = xrb.v0(G0(f, T2[i]) ? xrb.Hi : xrb.E8, this.J0);
                    a8VarArr[i].d(v04, v04);
                }
                i++;
            }
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o10 o10Var = this.J1;
            if (o10Var != null && o10Var.b()) {
                z = true;
            }
            int v05 = xrb.v0(xrb.E8, this.J0);
            int v06 = xrb.v0(xrb.F8, this.J0);
            int i2 = xrb.Fi;
            a8Var.e(v05, v06, xrb.v0(i2, this.J0), z);
            this.I1.setSelectorColor((o10Var == null || !o10Var.b()) ? xrb.v0(xrb.i6, this.J0) : xrb.p1(0.1f, xrb.v0(i2, this.J0)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
    
        if (r2.exists() == false) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(boolean z) {
        File file;
        de0 de0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        y10 y10Var;
        a77 a77Var = MediaController.z().v0;
        if (a77Var == null) {
            if (!z) {
                this.r2 = null;
                return;
            }
        } else if (a77Var.I3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = a77Var == this.r2;
            this.r2 = a77Var;
            long j = a77Var.T;
            r7 r7Var = this.G1;
            if (j != 0 || a77Var.e1() <= -2000000000) {
                r7Var.setVisibility(4);
            } else {
                r7Var.setVisibility(0);
            }
            long B0 = a77.B0(a77Var.k);
            long j2 = a77Var.F0() != null ? a77Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && ef7.s1(this.a).E2(B0)) || ef7.s1(this.a).E2(a77.B0(a77Var.k)) || a77Var.k.noforwards;
            if (z3 != this.s2) {
                this.s2 = z3;
                k10 k10Var = this.x1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k10Var.getLayoutParams();
                layoutParams.height = hl.M(((z3 || J0()) ? 0 : 52) + lq7.I2);
                k10Var.setLayoutParams(layoutParams);
                View view = this.o1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = hl.M(lq7.I2 + ((J0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                r7Var.u(1);
                r7Var.u(2);
                r7Var.u(5);
                r7Var.u(6);
                r7Var.setAdditionalYOffset(-hl.M(16.0f));
            } else {
                r7Var.S(1);
                r7Var.S(2);
                r7Var.S(5);
                r7Var.setAdditionalYOffset(-hl.M(197.0f));
            }
            String str2 = a77Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(a77Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                zc4.H(this.a);
                file = zc4.N(a77Var.k, false, true);
            }
            Object[] objArr2 = qia.x0 && ((int) a77.B0(a77Var.k)) != 0 && a77Var.I3();
            boolean exists = file.exists();
            ImageView imageView2 = this.Z1;
            a20 a20Var = this.M1;
            u66 u66Var = this.L1;
            if (exists || objArr2 == true) {
                yq3.q(this.a).v(this);
                u66Var.setVisibility(4);
                a20Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String S0 = a77Var.S0();
                yq3.q(this.a).a(S0, null, this);
                Float s = lp5.z().s(S0);
                u66Var.a(false, s != null ? s.floatValue() : 0.0f);
                u66Var.setVisibility(0);
                a20Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            X0(a77Var, !z2);
            y10 y10Var2 = this.B1;
            de0 de0Var2 = !z2 ? y10Var2.a[!y10Var2.b ? 1 : 0] : y10Var2.a[y10Var2.b ? 1 : 0];
            g00 g00Var = MediaController.z().E0;
            if (!z2) {
                AnimatorSet animatorSet = y10Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                y10Var2.c = new AnimatorSet();
                boolean z4 = y10Var2.b;
                boolean z5 = !z4;
                y10Var2.b = z5;
                de0[] de0VarArr = y10Var2.a;
                de0 de0Var3 = de0VarArr[z4 ? 1 : 0];
                de0 de0Var4 = de0VarArr[z5 ? 1 : 0];
                boolean B = de0Var3.getImageReceiver().B();
                de0Var4.setAlpha(B ? 1.0f : 0.0f);
                de0Var4.setScaleX(0.8f);
                de0Var4.setScaleY(0.8f);
                de0Var4.setVisibility(0);
                if (B) {
                    de0Var3.bringToFront();
                } else {
                    de0Var3.setVisibility(8);
                    de0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(v43.g);
                ofFloat.addUpdateListener(new d20(objArr == true ? 1 : 0, de0Var4, B));
                if (B) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(de0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(v43.i);
                    ofFloat2.addUpdateListener(new lk(de0Var3, de0Var4, b));
                    ofFloat2.addListener(new h0(de0Var3, (byte) 14));
                    y10Var = y10Var2;
                    y10Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    y10Var = y10Var2;
                    y10Var.c.play(ofFloat);
                }
                y10Var.c.start();
            }
            if (g00Var == null || (bitmap = g00Var.o) == null) {
                this.u2 = zc4.s(null, a77Var.F0());
                this.j2 = false;
                String u0 = a77Var.u0(false);
                mp5 I0 = I0(a77Var);
                if (TextUtils.isEmpty(u0)) {
                    de0Var = de0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (I0 != null) {
                        de0Var.i(1, 0L, null, I0, a77Var, null, null, null);
                    } else {
                        str = null;
                        de0Var.setImageDrawable(null);
                        de0Var.invalidate();
                    }
                } else {
                    mp5 g = mp5.g(u0);
                    de0Var = de0Var2;
                    imageView = imageView2;
                    i = 8;
                    de0Var.i(1, 0L, g, I0, a77Var, null, null, null);
                }
                str = null;
                de0Var.invalidate();
            } else {
                de0Var2.setImageBitmap(bitmap);
                this.u2 = null;
                this.j2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.z().G();
            wi8 wi8Var = this.a2;
            if (G) {
                wi8Var.a(false, true);
                imageView.setContentDescription(xd6.M0(2131754925, str));
            } else {
                wi8Var.a(true, true);
                imageView.setContentDescription(xd6.M0(2131754926, str));
            }
            String y1 = a77Var.y1(true);
            String w1 = a77Var.w1(true);
            this.C1.setText(y1);
            this.F1.setText(w1);
            ye7 G1 = ef7.s1(this.a).G1();
            this.y1.setLoading(G1.c);
            P0(G1.b.contains(Long.valueOf(j2)));
            int L0 = (int) a77Var.L0();
            this.x2 = L0;
            TextView textView = this.T1;
            if (textView != null) {
                textView.setText(L0 != 0 ? hl.h0(L0, false, false) : "-:--");
            }
            r7 r7Var2 = this.O1;
            if (L0 > 600) {
                r7Var2.setVisibility(0);
            } else {
                r7Var2.setVisibility(i);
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
                arrayList2.add((a77) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((a77) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    a77 a77Var2 = (a77) arrayList2.get(i5);
                    mp5 I02 = I0(a77Var2);
                    if (I02 != null) {
                        if (I02.g != null) {
                            lp5 z7 = lp5.z();
                            z7.s.c(new po5(z7, I02.g, (byte) 4));
                        } else {
                            zc4.H(this.a).W(I02, a77Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j20 j20Var;
        a77 messageObject;
        j20 j20Var2;
        a77 messageObject2;
        a77 a77Var;
        int i3 = lq7.h2;
        int i4 = lq7.f2;
        int i5 = lq7.g2;
        p10 p10Var = this.r1;
        if (i == i3 || i == i5 || i == i4) {
            b1(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = p10Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = p10Var.getChildAt(i6);
                    if ((childAt instanceof j20) && (messageObject = (j20Var = (j20) childAt).getMessageObject()) != null && (a77.Q4(messageObject.k) || messageObject.I3())) {
                        j20Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.z().v0 != null) {
                    if (MediaController.z().G()) {
                        T0();
                    } else if (this.A2 == 1 && this.B2 != -1.0f) {
                        p1 p1Var = this.H2;
                        hl.r(p1Var);
                        this.E2 = 0L;
                        p1Var.run();
                        this.B2 = -1.0f;
                    }
                }
            } else {
                if (((a77) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = p10Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = p10Var.getChildAt(i7);
                    if ((childAt2 instanceof j20) && (messageObject2 = (j20Var2 = (j20) childAt2).getMessageObject()) != null && (a77.Q4(messageObject2.k) || messageObject2.I3())) {
                        j20Var2.b(false, true);
                    }
                }
            }
            nh2 nh2Var = this.H1;
            if (nh2Var != null) {
                nh2Var.a(go.w());
                return;
            }
            return;
        }
        if (i == lq7.e2) {
            a77 a77Var2 = MediaController.z().v0;
            if (a77Var2 == null || !a77Var2.I3()) {
                return;
            }
            X0(a77Var2, false);
            return;
        }
        if (i == lq7.M4) {
            W0(true);
            return;
        }
        int i8 = lq7.K0;
        h20 h20Var = this.t1;
        if (i == i8) {
            this.p2 = MediaController.z().R0;
            this.q2 = MediaController.z().S0;
            h20Var.f();
            return;
        }
        if (i == lq7.L0) {
            this.p2 = MediaController.z().R0;
            this.q2 = MediaController.z().S0;
            h20Var.f();
            if (qia.K0) {
                p10Var.F0();
                int intValue = ((Integer) objArr[0]).intValue();
                e76 e76Var = this.s1;
                e76Var.K0();
                int M0 = e76Var.M0();
                if (M0 != -1) {
                    View m = e76Var.m(M0);
                    e76Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == lq7.Y1) {
            if (((String) objArr[0]).equals(this.u2)) {
                b1(false);
                this.j2 = true;
                return;
            }
            return;
        }
        if (i != lq7.X1) {
            if (i == lq7.W3) {
                b1(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.u2) || (a77Var = MediaController.z().v0) == null) {
            return;
        }
        if (!this.j2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.i2) >= 500) {
                r13 = MediaController.z().m0 ? zc4.H(this.a).u(this.u2, a77Var.b0) : 1.0f;
                this.i2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            pta ptaVar = this.h2;
            ptaVar.m.i = r13 * 1000.0f;
            ptaVar.h();
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        lq7.f(this.a).n(this, lq7.f2);
        lq7.f(this.a).n(this, lq7.g2);
        lq7.f(this.a).n(this, lq7.h2);
        lq7.f(this.a).n(this, lq7.e2);
        lq7.f(this.a).n(this, lq7.Y1);
        lq7.f(this.a).n(this, lq7.X1);
        lq7.f(this.a).n(this, lq7.K0);
        lq7.f(this.a).n(this, lq7.L0);
        lq7.f(this.a).n(this, lq7.W3);
        lq7.e().n(this, lq7.M4);
        yq3.q(this.a).v(this);
        if (S2 == this) {
            S2 = null;
        }
    }

    @Override // wq3
    public final int getObserverTag() {
        return this.y2;
    }

    @Override // wq3
    public final void h(long j, long j2) {
        this.L1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // nx0
    public final boolean i0(View view, int i, int i2, int i3, int i4) {
        k10 k10Var = this.b2;
        if (view != k10Var) {
            return false;
        }
        k10Var.layout(0, 0, k10Var.getMeasuredWidth(), k10Var.getMeasuredHeight());
        return true;
    }

    @Override // nx0
    public final boolean j0(View view, int i, int i2) {
        k10 k10Var = this.b2;
        if (view != k10Var) {
            return false;
        }
        ex0 ex0Var = this.c;
        k10Var.measure(View.MeasureSpec.makeMeasureSpec(ex0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ex0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        x10 x10Var = this.m1;
        if (x10Var != null && x10Var.o0) {
            x10Var.o(true);
        } else if (this.b2.getTag() != null) {
            R0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // nx0
    public final void q0() {
        super.q0();
        try {
            if (this.e2 != null && this.U1 != null && this.G1 != null && this.L1 != null) {
                F0();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        try {
            a1();
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
        try {
            float f = this.G2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && fn2.h(xrb.v0(xrb.h5, this.J0)) > 0.699999988079071d;
                if (z != this.F2) {
                    this.F2 = z;
                    hl.m3(this, z);
                }
            }
        } catch (Exception e3) {
            ed4.g(e3, true);
        }
    }

    @Override // nx0, android.app.Dialog
    public final void show() {
        super.show();
        S2 = this;
    }

    public final void updateColors() {
        r7 r7Var = this.O1;
        if (r7Var != null) {
            int v0 = xrb.v0(!G0(MediaController.z().r0, 1.0f) ? xrb.Hi : xrb.x7, this.J0);
            tsa tsaVar = this.P1;
            if (tsaVar != null) {
                tsaVar.a.u(v0);
                Paint paint = tsaVar.b;
                if (paint != null) {
                    paint.setColor(v0);
                }
            }
            r7Var.setBackground(xrb.f0(v0 & 436207615, 1, hl.M(14.0f)));
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o10 o10Var = this.J1;
            boolean z = o10Var != null && o10Var.b();
            int v02 = xrb.v0(xrb.E8, this.J0);
            int v03 = xrb.v0(xrb.F8, this.J0);
            int i = xrb.Fi;
            a8Var.e(v02, v03, xrb.v0(i, this.J0), z);
            this.I1.setSelectorColor((o10Var == null || !o10Var.b()) ? xrb.v0(xrb.i6, this.J0) : xrb.p1(0.1f, xrb.v0(i, this.J0)));
        }
    }

    @Override // nx0
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.Ij));
        hashSet.add(Integer.valueOf(xrb.Mj));
        hashSet.add(Integer.valueOf(xrb.Lj));
        hashSet.add(Integer.valueOf(xrb.Zd));
        hashSet.add(Integer.valueOf(xrb.ae));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.md));
        hashSet.add(Integer.valueOf(xrb.ld));
        hashSet.add(Integer.valueOf(xrb.af));
        hashSet.add(Integer.valueOf(xrb.Ec));
        hashSet.add(Integer.valueOf(xrb.Ze));
    }

    @Override // wq3
    public final void A(boolean z) {
    }

    @Override // wq3
    public final void M(String str) {
    }

    @Override // wq3
    public final void l(long j, long j2) {
    }
}
