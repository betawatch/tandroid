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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i20 extends nx0 implements ap7, tq3 {
    public static i20 S2;
    public static final float[] T2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final mv5 A1;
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
    public final mh2 H1;
    public final p1 H2;
    public a8 I1;
    public t10 I2;
    public final o10 J1;
    public long J2;
    public final boolean K1;
    public float K2;
    public final q56 L1;
    public final v10 L2;
    public final a20 M1;
    public ValueAnimator M2;
    public final qoa N1;
    public int N2;
    public final r7 O1;
    public boolean O2;
    public final lra P1;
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
    public final oh8 a2;
    public final k10 b2;
    public final de0 c2;
    public final r7 d2;
    public final r7 e2;
    public boolean f2;
    public final View[] g2;
    public final hsa h2;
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
    public xd7 p2;
    public boolean q1;
    public ArrayList q2;
    public final p10 r1;
    public y57 r2;
    public final a66 s1;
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
    public i20(Activity activity, final kqb kqbVar) {
        super(1, kqbVar, (Context) activity, true);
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
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null) {
            i = y57Var.K1;
            this.a = i;
        } else {
            i = pdc.t0;
            this.a = i;
        }
        this.z2 = (LaunchActivity) activity;
        this.y2 = vq3.q(i).k();
        ep7.f(this.a).b(this, ep7.f2);
        ep7.f(this.a).b(this, ep7.g2);
        ep7.f(this.a).b(this, ep7.h2);
        ep7.f(this.a).b(this, ep7.e2);
        ep7.f(this.a).b(this, ep7.Y1);
        ep7.f(this.a).b(this, ep7.X1);
        ep7.f(this.a).b(this, ep7.K0);
        ep7.f(this.a).b(this, ep7.L0);
        ep7.f(this.a).b(this, ep7.X3);
        ep7.e().b(this, ep7.M4);
        w10 w10Var = new w10(this, activity);
        this.b = w10Var;
        final byte b2 = 0;
        w10Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, 0, i2, 0);
        x10 x10Var = new x10(this, activity, kqbVar, b2);
        this.m1 = x10Var;
        x10Var.setBackgroundColor(0);
        x10Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = pqb.Fj;
        nrb.l(x10Var, 1, i3, kqbVar);
        nrb.l(x10Var, 3, pqb.Ej, kqbVar);
        nrb.l(x10Var, 5, i3, kqbVar);
        nrb.l(x10Var, 6, pqb.Gj, kqbVar);
        x10Var.setOccupyStatusBar(true);
        r6 u = x10Var.u();
        u.setLayoutParams(que.e(-1, -1, ep7.D1));
        View view = new View(activity);
        this.l1 = view;
        nrb.h(pqb.h5, kqbVar, view);
        x10Var.addView(view, 0, que.e(-1, -1, ep7.D1));
        view.setAlpha(0.0f);
        x10Var.setAlpha(0.0f);
        x10Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.n1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.o1 = view3;
        nrb.h(pqb.V5, kqbVar, view3);
        k10 k10Var = new k10(this, activity, (byte) 2);
        this.x1 = k10Var;
        y10 y10Var = new y10(this, activity);
        this.B1 = y10Var;
        k10Var.addView(y10Var, que.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        z10 z10Var = new z10(this, activity, activity, b2);
        this.C1 = z10Var;
        k10Var.addView(z10Var, que.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        z10 z10Var2 = new z10(this, activity, activity, b);
        this.F1 = z10Var2;
        k10Var.addView(z10Var2, que.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        a20 a20Var = new a20(this, activity, kqbVar);
        this.M1 = a20Var;
        a20Var.setLineWidth(4);
        a20Var.setDelegate(new kp9((Object) this, (byte) 7));
        a20Var.setReportChanges(true);
        k10Var.addView(a20Var, que.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        hsa hsaVar = new hsa(new tl4(0.0f));
        isa isaVar = new isa();
        isaVar.b(750.0f);
        isaVar.a(1.0f);
        hsaVar.m = isaVar;
        hsaVar.b(new h10(this, b2));
        this.h2 = hsaVar;
        q56 q56Var = new q56(activity);
        this.L1 = q56Var;
        q56Var.setVisibility(4);
        nrb.h(pqb.Kj, kqbVar, q56Var);
        q56Var.setProgressColor(pqb.v0(pqb.Mj, this.J0));
        k10Var.addView(q56Var, que.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        qoa qoaVar = new qoa(activity);
        this.N1 = qoaVar;
        qoaVar.setTextSize(12);
        qoaVar.l("0:00", false);
        int i4 = pqb.Jj;
        nrb.W(qoaVar, i4, kqbVar);
        qoaVar.setImportantForAccessibility(2);
        k10Var.addView(qoaVar, que.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.T1 = textView;
        textView.setTextSize(1, 12.0f);
        nrb.X(textView, i4, kqbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        k10Var.addView(textView, que.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, pqb.v0(i4, this.J0), false, kqbVar);
        this.O1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-gl.M(224.0f));
        r7Var.setContentDescription(sc6.M0(2131754800, null));
        r7Var.setDelegate(new u00(this, b2));
        lra lraVar = new lra();
        this.P1 = lraVar;
        r7Var.setIcon(lraVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), kqbVar);
        this.Q1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new v00(this, b2));
        a8VarArr[0] = r7Var.e(0, R.drawable.msg_speed_slow, sc6.M0(2131744915, null));
        a8VarArr[1] = r7Var.e(1, R.drawable.msg_speed_normal, sc6.M0(2131744916, null));
        a8VarArr[2] = r7Var.e(2, R.drawable.msg_speed_medium, sc6.M0(2131744917, null));
        a8VarArr[3] = r7Var.e(3, R.drawable.msg_speed_fast, sc6.M0(2131744919, null));
        a8VarArr[4] = r7Var.e(4, R.drawable.msg_speed_veryfast, sc6.M0(2131744913, null));
        a8VarArr[5] = r7Var.e(5, R.drawable.msg_speed_superfast, sc6.M0(2131744914, null));
        if (gl.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(gl.M(8.0f));
        r7Var.setAdditionalYOffset(-gl.M(400.0f));
        r7Var.setShowedFromBottom(true);
        k10Var.addView(r7Var, que.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, kqbVar, b));
        W0(false);
        k10 k10Var2 = new k10(this, activity, b2);
        k10Var.addView(k10Var2, que.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, kqbVar);
        this.U1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-gl.M(166.0f));
        int i5 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i5, this.J0), 1, gl.M(18.0f));
        jrb M = nrb.M(i5);
        r7Var2.setBackground(f0);
        nrb.j(r7Var2, f0, null, M, kqbVar);
        k10Var2.addView(r7Var2, que.e(48, 48, 51));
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
                        y57 y57Var2 = MediaController.z().v0;
                        if (y57Var2 != null) {
                            char c = 1;
                            gv5 J = gv5.J(i20Var.c, i20Var.J0, view4, true);
                            gv5 E0 = i20Var.E0(J, y57Var2);
                            byte b4 = 0;
                            if (!i20Var.J0()) {
                                J.l(R.drawable.msg_stories_save, sc6.M0(2131753901, null), new b10(J, E0, b4), !i20Var.s2);
                                if (!i20Var.s2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, sc6.M0(2131750539, null), new c10(i20Var, J, b4), !i20Var.s2);
                            J.l(R.drawable.msg_shareout, sc6.M0(2131745179, null), new c10(i20Var, J, c == true ? 1 : 0), !i20Var.s2);
                            J.l(R.drawable.msg_message, sc6.M0(2131745062, null), new c10(i20Var, J, (byte) 2), y57Var2.e1() > 0);
                            if (i20Var.K1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                i20Var.I1 = a8Var;
                                a8Var.j(sc6.M0(2131743236, null), R.drawable.menu_video_chromecast, null);
                                i20Var.I1.setOnClickListener(new t(i20Var, J, (byte) 20));
                                gl.C2(o10Var);
                                i20Var.I1.addView(o10Var, 0, que.c(-1.0f, -1));
                                i20Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new c10(i20Var, J, (byte) 3), sc6.M0(2131746364, null), i20Var.J0(), true);
                            J.a0(gl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.V1 = r7Var2.e(3, R.drawable.player_new_repeatone, sc6.M0(2131745992, null));
        this.W1 = r7Var2.e(4, R.drawable.player_new_repeatall, sc6.M0(2131745995, null));
        r7Var2.a(-1).getLayoutParams().height = gl.M(4.0f);
        this.X1 = r7Var2.e(2, R.drawable.player_new_shuffle, sc6.M0(2131745042, null));
        r7Var2.a(-1).getLayoutParams().height = gl.M(4.0f);
        this.Y1 = r7Var2.e(1, R.drawable.player_new_order, sc6.M0(2131745746, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new u00(this, b));
        int i6 = pqb.Nj;
        int v0 = pqb.v0(i6, this.J0);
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
        hf0 f02 = pqb.f0(pqb.v0(i5, this.J0), 1, gl.M(22.0f));
        jrb M2 = nrb.M(i5);
        m10Var.setBackground(f02);
        nrb.j(m10Var, f02, null, M2, kqbVar);
        k10Var2.addView(m10Var, que.e(48, 48, 51));
        m10Var.setContentDescription(sc6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Z1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        oh8 oh8Var = new oh8(28);
        this.a2 = oh8Var;
        imageView.setImageDrawable(oh8Var);
        oh8Var.a(!MediaController.z().G(), false);
        nrb.s(imageView, i6, kqbVar, PorterDuff.Mode.MULTIPLY);
        hf0 f03 = pqb.f0(pqb.v0(i5, this.J0), 1, gl.M(24.0f));
        jrb M3 = nrb.M(i5);
        imageView.setBackground(f03);
        nrb.j(imageView, f03, null, M3, kqbVar);
        k10Var2.addView(imageView, que.e(48, 48, 51));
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
        hf0 f04 = pqb.f0(pqb.v0(i5, this.J0), 1, gl.M(22.0f));
        jrb M4 = nrb.M(i5);
        n10Var.setBackground(f04);
        nrb.j(n10Var, f04, null, M4, kqbVar);
        k10Var2.addView(n10Var, que.e(48, 48, 51));
        n10Var.setContentDescription(sc6.M0(2131747973, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, kqbVar);
        this.G1 = r7Var3;
        viewArr[4] = r7Var3;
        mh2 mh2Var = new mh2(activity, R.drawable.ic_ab_other, kqbVar);
        this.H1 = mh2Var;
        r7Var3.setIcon(mh2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-gl.M(197.0f));
        final byte b3 = 1;
        hf0 f05 = pqb.f0(pqb.v0(i5, this.J0), 1, gl.M(18.0f));
        jrb M5 = nrb.M(i5);
        r7Var3.setBackground(f05);
        nrb.j(r7Var3, f05, null, M5, kqbVar);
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
                        y57 y57Var2 = MediaController.z().v0;
                        if (y57Var2 != null) {
                            char c = 1;
                            gv5 J = gv5.J(i20Var.c, i20Var.J0, view4, true);
                            gv5 E0 = i20Var.E0(J, y57Var2);
                            byte b4 = 0;
                            if (!i20Var.J0()) {
                                J.l(R.drawable.msg_stories_save, sc6.M0(2131753901, null), new b10(J, E0, b4), !i20Var.s2);
                                if (!i20Var.s2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, sc6.M0(2131750539, null), new c10(i20Var, J, b4), !i20Var.s2);
                            J.l(R.drawable.msg_shareout, sc6.M0(2131745179, null), new c10(i20Var, J, c == true ? 1 : 0), !i20Var.s2);
                            J.l(R.drawable.msg_message, sc6.M0(2131745062, null), new c10(i20Var, J, (byte) 2), y57Var2.e1() > 0);
                            if (i20Var.K1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                i20Var.I1 = a8Var;
                                a8Var.j(sc6.M0(2131743236, null), R.drawable.menu_video_chromecast, null);
                                i20Var.I1.setOnClickListener(new t(i20Var, J, (byte) 20));
                                gl.C2(o10Var);
                                i20Var.I1.addView(o10Var, 0, que.c(-1.0f, -1));
                                i20Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new c10(i20Var, J, (byte) 3), sc6.M0(2131746364, null), i20Var.J0(), true);
                            J.a0(gl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        k10Var2.addView(r7Var3, que.e(48, 48, 51));
        o10 o10Var = new o10(this, activity, (byte) 0);
        this.J1 = o10Var;
        this.K1 = true;
        try {
            o10Var.setRouteSelector(kd1.c(activity).a());
        } catch (Exception e) {
            yc4.g(e, true);
            this.K1 = false;
        }
        this.J1.setVisibility(4);
        mh2 mh2Var2 = this.H1;
        if (mh2Var2 != null) {
            mh2Var2.a(fo.w());
        }
        this.G1.setShowedFromBottom(true);
        this.G1.setDelegate(new u00(this, (byte) 2));
        this.G1.setContentDescription(sc6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.u1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, que.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        nrb.s(imageView2, pqb.W5, kqbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, que.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.v1 = textView2;
        int i8 = pqb.X5;
        nrb.X(textView2, i8, kqbVar);
        textView2.setGravity(17);
        textView2.setText(sc6.M0(2131747966, null));
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(textView2, que.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.w1 = textView3;
        nrb.X(textView3, i8, kqbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(textView3, que.t(-2, -2, 17, 0, 6, 0, 0));
        p10 p10Var = new p10(this, activity);
        this.r1 = p10Var;
        p10Var.setClipToPadding(false);
        getContext();
        a66 a66Var = new a66(1, false);
        this.s1 = a66Var;
        p10Var.setLayoutManager(a66Var);
        p10Var.setHorizontalScrollBarEnabled(false);
        p10Var.setVerticalScrollBarEnabled(false);
        this.b.addView(p10Var, que.e(-1, -1, 51));
        h20 h20Var = new h20(this, activity);
        this.t1 = h20Var;
        p10Var.setAdapter(h20Var);
        nrb.l(p10Var, 21, pqb.A5, kqbVar);
        p10Var.setOnItemClickListener(new m5((byte) 1));
        p10Var.setOnItemLongClickListener(new u00(this, (byte) 3));
        p10Var.setOnScrollListener(new y(this, (byte) 5));
        d51 d51Var = new d51(kqbVar, activity, true);
        d51Var.setRoundRadius(24);
        this.y1 = d51Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new fn2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) sc6.M0(2131753910, null));
        d51Var.setText(spannableStringBuilder);
        d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: j10
            public final /* synthetic */ i20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                kqb kqbVar2 = kqbVar;
                i20 i20Var = this.b;
                switch (b5) {
                    case 0:
                        y57 y57Var2 = MediaController.z().v0;
                        if (y57Var2 != null && i20Var.z2 != null) {
                            i20Var.M0(y57Var2, true, new jc((byte) 10), false);
                            i20Var.P0(true);
                            ks2.v(null, 2131753897, new e31((FrameLayout) i20Var.b, kqbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        y57 y57Var3 = MediaController.z().v0;
                        if (y57Var3 != null && i20Var.z2 != null) {
                            i20Var.M0(y57Var3, false, new jc((byte) 10), false);
                            i20Var.P0(false);
                            ks2.v(null, 2131753896, new e31((FrameLayout) i20Var.b, kqbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.x1.addView(d51Var, que.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        d51 d51Var2 = new d51(kqbVar, activity, true);
        d51Var2.setRoundRadius(24);
        d51Var2.e();
        this.z1 = d51Var2;
        d51Var2.setText(sc6.M0(2131753902, null));
        d51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: j10
            public final /* synthetic */ i20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                kqb kqbVar2 = kqbVar;
                i20 i20Var = this.b;
                switch (b52) {
                    case 0:
                        y57 y57Var2 = MediaController.z().v0;
                        if (y57Var2 != null && i20Var.z2 != null) {
                            i20Var.M0(y57Var2, true, new jc((byte) 10), false);
                            i20Var.P0(true);
                            ks2.v(null, 2131753897, new e31((FrameLayout) i20Var.b, kqbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        y57 y57Var3 = MediaController.z().v0;
                        if (y57Var3 != null && i20Var.z2 != null) {
                            i20Var.M0(y57Var3, false, new jc((byte) 10), false);
                            i20Var.P0(false);
                            ks2.v(null, 2131753896, new e31((FrameLayout) i20Var.b, kqbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.x1.addView(d51Var2, que.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        xd7 xd7Var = MediaController.z().R0;
        this.p2 = xd7Var;
        boolean z = xd7Var != null;
        this.n2 = z;
        this.m1.n0 = z;
        this.o2 = J0();
        this.q2 = MediaController.z().S0;
        if (J0()) {
            r6Var = u;
            this.d2 = r6Var.a(8, R.drawable.msg_add);
        } else {
            r6Var = u;
        }
        r7 a = r6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q10(this, (byte) 0);
        this.e2 = a;
        a.setContentDescription(sc6.M0(2131745556, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(sc6.M0(2131745556, null));
        int i9 = pqb.Fj;
        nrb.X(searchField, i9, kqbVar);
        nrb.D(searchField, pqb.Jj, kqbVar);
        nrb.l(searchField, 30, i9, kqbVar);
        if (z) {
            p10Var.u1();
            s0(pqb.v0(pqb.a7, kqbVar));
            this.m1.setAlpha(1.0f);
            this.l1.setAlpha(0.0f);
            v10 v10Var = this.L2;
            x10 x10Var2 = this.m1;
            Float valueOf = Float.valueOf(0.0f);
            v10Var.getClass();
            v10Var.a(x10Var2, valueOf);
        }
        boolean z2 = this.q2.size() > 1;
        h20Var.h = z2;
        if (z2) {
            p10Var.setVisibility(0);
            p10Var.setTranslationY(0.0f);
        } else {
            p10Var.setVisibility(8);
            p10Var.setTranslationY(gl.q.y);
        }
        h20Var.f();
        this.m1.setTitle(sc6.M0(2131753937, null));
        xd7 xd7Var2 = this.p2;
        if (xd7Var2 != null) {
            long j = xd7Var2.b;
            long e2 = pdc.h(this.a).e();
            x10 x10Var3 = this.m1;
            if (j == e2) {
                x10Var3.setTitle(sc6.M0(2131746362, null));
            } else {
                x10Var3.setTitle(sc6.a0(null, null, 2131746363, fg3.s(this.p2.b)));
            }
        } else if (y57Var != null && MediaController.z().D0 == null) {
            long B0 = y57.B0(y57Var.k);
            boolean B = fg3.B(B0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = ce7.s1(i10).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = ce7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.m1.setTitle(uv2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == pdc.h(i10).e()) {
                long P1 = y57Var.P1();
                x10 x10Var4 = this.m1;
                if (P1 == 2666000) {
                    x10Var4.setTitle(sc6.M0(2131754237, null));
                } else {
                    x10Var4.setTitle(sc6.M0(2131745621, null));
                }
            } else {
                boolean D = fg3.D(B0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User X12 = ce7.s1(i11).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.m1.setTitle(uv2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = ce7.s1(i11).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.m1.setTitle(M0.title);
                    }
                }
            }
        }
        if (J0()) {
            d51Var.setVisibility(8);
            d51Var2.setVisibility(8);
            mv5 mv5Var = new mv5(new r10(this, (byte) 0));
            this.A1 = mv5Var;
            mv5Var.h(p10Var);
        }
        this.b.addView(this.x1, que.e(-1, ((J0() || this.s2) ? 0 : 52) + ep7.I2, 83));
        this.b.addView(this.o1, new FrameLayout.LayoutParams(-1, gl.f1(), 83));
        ((FrameLayout.LayoutParams) this.x1.getLayoutParams()).height = gl.M(((J0() || this.s2) ? 0 : 52) + ep7.I2);
        ((FrameLayout.LayoutParams) this.o1.getLayoutParams()).bottomMargin = gl.M(ep7.I2 + ((J0() || this.s2) ? 0 : 52));
        this.b.addView(this.n1, que.c(3.0f, -1));
        this.b.addView(this.m1);
        k10 k10Var3 = new k10(this, activity, (byte) 1);
        this.b2 = k10Var3;
        k10Var3.setAlpha(0.0f);
        k10Var3.setVisibility(4);
        this.c.addView(k10Var3);
        de0 de0Var = new de0(activity);
        this.c2 = de0Var;
        de0Var.setAspectFit(true);
        de0Var.setRoundRadius(gl.M(8.0f));
        de0Var.setScaleX(0.9f);
        de0Var.setScaleY(0.9f);
        k10Var3.addView(de0Var, que.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        b1(false);
        Y0();
        if (this.q1 && h20Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        U0();
    }

    public static boolean G0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static io5 I0(y57 y57Var) {
        TLRPC.Document F0 = y57Var.F0();
        TLRPC.PhotoSize x = F0 != null ? tc4.x(F0.thumbs, 360, false, null, false) : null;
        if (!(x instanceof TLRPC.TL_photoSize) && !(x instanceof TLRPC.TL_photoSizeProgressive)) {
            x = null;
        }
        if (x != null) {
            return io5.c(x, F0);
        }
        String u0 = y57Var.u0(true);
        if (u0 != null) {
            return io5.g(u0);
        }
        return null;
    }

    @Override // nx0
    public final void A(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.Ij));
        hashSet.add(Integer.valueOf(pqb.Mj));
        hashSet.add(Integer.valueOf(pqb.Lj));
        hashSet.add(Integer.valueOf(pqb.Zd));
        hashSet.add(Integer.valueOf(pqb.ae));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.md));
        hashSet.add(Integer.valueOf(pqb.ld));
        hashSet.add(Integer.valueOf(pqb.af));
        hashSet.add(Integer.valueOf(pqb.Ec));
        hashSet.add(Integer.valueOf(pqb.Ze));
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final gv5 E0(gv5 gv5Var, y57 y57Var) {
        wd7 G1 = ce7.s1(this.a).G1();
        TLRPC.Document F0 = y57Var.F0();
        long j = F0 != null ? F0.id : 0L;
        gv5 M = gv5Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, sc6.M0(2131753741, null), new xn1(gv5Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, sc6.M0(2131753898, null), new d10(this, y57Var, gv5Var, b), !G1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, sc6.M0(2131753895, null), new d10(this, y57Var, gv5Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, sc6.M0(2131753899, null), new d10(this, y57Var, gv5Var, (byte) 2), false);
        M.k();
        M.p(12, gl.M(200.0f), sc6.M0(2131753900, null));
        return M;
    }

    public final void F0() {
        r7 r7Var = this.U1;
        int v0 = pqb.v0(((Integer) r7Var.getTag()).intValue(), this.J0);
        int v02 = pqb.v0(pqb.Nj, this.J0);
        int v03 = pqb.v0(pqb.i6, this.J0);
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
            pqb.F1(r7Var.getBackground(), v03, true);
            pqb.F1(r7Var2.getBackground(), v03, true);
        }
        this.O2 = true;
        this.L1.setProgressColor(pqb.v0(pqb.Mj, this.J0));
        Z0();
        int i = pqb.G8;
        r7Var.I(pqb.v0(i, this.J0));
        int i2 = pqb.E8;
        r7Var2.O(pqb.v0(i2, this.J0), false);
        r7Var2.O(pqb.v0(i2, this.J0), true);
        r7Var2.I(pqb.v0(i, this.J0));
    }

    public final void H0(y57 y57Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = pdc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.z2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = me4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        dk3 dk3Var = new dk3(j);
        if (y57Var.e1() >= 0) {
            t = me4.t(y57Var);
            tL_document = null;
        } else {
            if (!(y57Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) y57Var.F0();
            t = null;
        }
        dk3Var.E2 = new ot((Object) this, (Object) t, (Object) tL_document, (Object) y57Var, (byte) 1);
        launchActivity.t0(dk3Var);
        dismiss();
    }

    public final boolean J0() {
        xd7 xd7Var = this.p2;
        return xd7Var != null && xd7Var.b == pdc.h(this.a).e();
    }

    public final void K0(int i) {
        LaunchActivity launchActivity;
        y57 y57Var = MediaController.z().v0;
        if (y57Var == null || (launchActivity = this.z2) == null) {
            return;
        }
        if (i == 1) {
            H0(y57Var);
            return;
        }
        if (i == 2) {
            Q0(y57Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                L0(y57Var);
                return;
            }
            if (i == 6) {
                th2.t().T(MediaController.z().x());
                this.J1.performClick();
                return;
            } else {
                if (i == 7) {
                    M0(y57Var, false, new y00(this, y57Var, b), false);
                    return;
                }
                if (i == 8) {
                    c4a c4aVar = new c4a(getContext(), true, null, new a10(this, b), null);
                    c4aVar.c2 = true;
                    c4aVar.U1 = false;
                    c4aVar.j2.O(true);
                    c4aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = pdc.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = y57.B0(y57Var.k);
        if (fg3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (fg3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", y57Var.e1());
        ep7.f(this.a).k(ep7.s, new Object[0]);
        launchActivity.u0(new cv1(bundle), false, false);
        dismiss();
    }

    public final void L0(y57 y57Var) {
        if (Build.VERSION.SDK_INT <= 28 || g11.b) {
            LaunchActivity launchActivity = this.z2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = tc4.C(y57Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = y57Var.S0();
        }
        String str = C;
        String str2 = y57Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !dp1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            tc4.H(this.a);
            str2 = tc4.N(y57Var.k, false, true).toString();
        }
        String str3 = y57Var.F0() != null ? y57Var.F0().mime_type : "";
        MediaController.h0(str2, this.z2, 3, str, str3, new a10(this, b));
    }

    public final void M0(y57 y57Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = y57Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new e10(this, z2, y57Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N0(boolean z) {
        y57 y57Var = MediaController.z().v0;
        boolean z2 = false;
        if (y57Var != null) {
            if (z) {
                p10 p10Var = this.r1;
                int childCount = p10Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = p10Var.getChildAt(i);
                    if (!(childAt instanceof j20) || ((j20) childAt).getMessageObject() != y57Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.q2.indexOf(y57Var);
            if (this.o2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = kha.K0;
                z2 = true;
                a66 a66Var = this.s1;
                if (z3) {
                    a66Var.m0(indexOf);
                    return true;
                }
                a66Var.m0(this.q2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void O0(a8 a8Var, boolean z) {
        if (z) {
            int i = pqb.Oj;
            a8Var.setTextColor(pqb.v0(i, this.J0));
            a8Var.setIconColor(pqb.v0(i, this.J0));
        } else {
            int i2 = pqb.E8;
            a8Var.setTextColor(pqb.v0(i2, this.J0));
            a8Var.setIconColor(pqb.v0(i2, this.J0));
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
        int M = gl.M(13.0f);
        int translationY = (int) (this.r1.getTranslationY() + ((this.t2 - this.t0) - M));
        if (this.t0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = gl.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.t0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + gl.m);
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
        t43 t43Var = t43.h;
        duration.setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: z00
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
        d51Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) { // from class: z00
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
    public final void Q0(y57 y57Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(y57Var.k.attachPath)) {
                file = new File(y57Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                tc4.H(this.a);
                file = tc4.N(y57Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.z2);
                alertDialog$Builder.a.S = sc6.M0(R.string.AppName, null);
                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                alertDialog$Builder.a.U = sc6.M0(2131746937, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(y57Var.t1());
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
            this.z2.startActivityForResult(Intent.createChooser(intent, sc6.M0(2131745179, null)), 500);
        } catch (Exception e) {
            yc4.g(e, true);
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
            ww9.d(new v00(this, b));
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
        int i = pqb.Fj;
        arrayList.add(new prb(this.m1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.Jj;
        arrayList.add(new prb(this.m1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, (orb) null, pqb.h5));
        arrayList.add(new prb(this.L1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Mj));
        int i3 = pqb.w7;
        r7 r7Var = this.O1;
        arrayList.add(new prb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.x7));
        int i4 = pqb.Nj;
        r7 r7Var2 = this.U1;
        arrayList.add(new prb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new prb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.Oj));
        int i5 = pqb.E8;
        arrayList.add(new prb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i5));
        int i6 = pqb.G8;
        arrayList.add(new prb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i6));
        r7 r7Var3 = this.G1;
        arrayList.add(new prb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new prb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i5));
        arrayList.add(new prb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i6));
        m10 m10Var = this.D1;
        arrayList.add(new prb(m10Var, new j49[]{m10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new prb(m10Var, new j49[]{m10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new prb(m10Var, new j49[]{m10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = pqb.i6;
        arrayList.add(new prb(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i7));
        arrayList.add(new prb(this.Z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i7));
        n10 n10Var = this.E1;
        arrayList.add(new prb(n10Var, new j49[]{n10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new prb(n10Var, new j49[]{n10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new prb(n10Var, new j49[]{n10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new prb(this.E1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i7));
        int i8 = pqb.X5;
        arrayList.add(new prb(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i8));
        arrayList.add(new prb(this.w1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i8));
        arrayList.add(new prb(this.L1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.L1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        z10 z10Var = this.C1;
        arrayList.add(new prb(z10Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(z10Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        z10 z10Var2 = this.F1;
        arrayList.add(new prb(z10Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(z10Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.zj));
        return arrayList;
    }

    public final void S0(j20 j20Var, y57 y57Var) {
        byte b = 1;
        gv5 J = gv5.J(this.c, this.J0, j20Var, true);
        byte b2 = 3;
        if (J0()) {
            J.l(R.drawable.msg_forward, sc6.M0(2131750539, null), new d10(this, J, y57Var, b2), !this.s2);
            J.l(R.drawable.msg_shareout, sc6.M0(2131745179, null), new d10(this, J, y57Var, (byte) 4), !this.s2);
            J.b(R.drawable.msg_delete, sc6.M0(2131751555, null), new d10(this, y57Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, sc6.M0(2131753901, null), new b10(J, E0(J, y57Var), b), !this.s2);
            if (!this.s2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, sc6.M0(2131750539, null), new d10(this, J, y57Var, (byte) 6), !this.s2);
            J.l(R.drawable.msg_share, sc6.M0(2131745179, null), new d10(this, J, y57Var, (byte) 7), !this.s2);
            J.l(R.drawable.msg_view_file, sc6.M0(2131745062, null), new y00(this, y57Var, b), y57Var.e1() > 0);
        }
        J.Y(sc6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void T0() {
        if (this.A2 == 1) {
            this.D2 = System.currentTimeMillis();
            this.B2 = MediaController.z().v0.b0;
            p1 p1Var = this.H2;
            gl.r(p1Var);
            gl.d3(p1Var);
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
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.x1.getVisibility() == 0 ? gl.M(150.0f) : -gl.M(30.0f))) / 2);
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
        v89 v89Var = (v89) p10Var.H(childAt);
        int top = childAt instanceof j20 ? childAt.getTop() : childAt.getBottom();
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || v89Var == null || v89Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= gl.M(12.0f);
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
                this.v2.setInterpolator(t43.h);
                this.v2.addListener(new u10(this, b));
                this.v2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p10Var.getLayoutParams();
            A = b00.A(11.0f, layoutParams.topMargin - gl.m, top);
            if (this.t2 != A) {
                this.t2 = A;
                p10Var.setTopGlowOffset((A - layoutParams.topMargin) - gl.m);
                this.b.invalidate();
            }
            int M2 = gl.M(13.0f);
            min = this.t0 + ((int) (p10Var.getTranslationY() + ((this.t2 - this.t0) - M2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.t0) / (gl.M(4.0f) + M2)) : 1.0f;
            this.G2 = min;
            if (min <= 0.5f && en2.h(pqb.v0(pqb.h5, this.J0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.F2) {
                this.F2 = z2;
                gl.m3(this, z2);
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
            this.v2.setInterpolator(t43.h);
            this.v2.addListener(new u10(this, b2));
            this.v2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) p10Var.getLayoutParams();
        A = b00.A(11.0f, layoutParams2.topMargin - gl.m, top);
        if (this.t2 != A) {
        }
        int M22 = gl.M(13.0f);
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
                int i2 = pqb.E8;
                a8Var.d(pqb.v0(i2, this.J0), pqb.v0(i2, this.J0));
            } else {
                a8 a8Var2 = a8VarArr[i];
                int i3 = pqb.Hi;
                a8Var2.d(pqb.v0(i3, this.J0), pqb.v0(i3, this.J0));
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
    public final void X0(y57 y57Var, boolean z) {
        boolean z2;
        float f;
        int i;
        a20 a20Var = this.M1;
        if (a20Var != null) {
            if (a20Var.x) {
                i = (int) (y57Var.L0() * a20Var.getProgress());
            } else {
                if (this.B2 >= 0.0f) {
                    int i2 = this.A2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        a20Var.e(z, y57Var.b0);
                    } else {
                        a20Var.e(z, this.B2);
                    }
                    f = 1.0f;
                    if (!this.j2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.i2) >= 500) {
                            if (MediaController.z().m0) {
                                f = tc4.H(this.a).u(this.u2, y57Var.b0);
                            }
                            this.i2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        hsa hsaVar = this.h2;
                        hsaVar.m.i = f * 1000.0f;
                        hsaVar.h();
                    }
                    if (z2) {
                        i = y57Var.i0;
                    } else {
                        i = (int) (y57Var.L0() * a20Var.getProgress());
                        y57Var.i0 = i;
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
                this.N1.l(gl.h0(i, false, false), false);
            }
            a20Var.g(y57Var);
        }
    }

    public final void Y0() {
        int i = kha.O0;
        r7 r7Var = this.U1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = pqb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(pqb.v0(i2, this.J0));
                pqb.F1(r7Var.getBackground(), pqb.v0(i2, this.J0) & 436207615, true);
                r7Var.setContentDescription(sc6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (kha.J0) {
            if (i == 0) {
                r7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                r7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!kha.K0) {
            r7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            r7Var.setIcon(R.drawable.player_new_order);
        } else {
            r7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !kha.J0 && !kha.K0) {
            int i3 = pqb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(pqb.v0(i3, this.J0));
            pqb.F1(r7Var.getBackground(), pqb.v0(pqb.i6, this.J0), true);
            r7Var.setContentDescription(sc6.M0(2131754781, null));
            return;
        }
        int i4 = pqb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(pqb.v0(i4, this.J0));
        pqb.F1(r7Var.getBackground(), pqb.v0(i4, this.J0) & 436207615, true);
        if (i != 0) {
            r7Var.setContentDescription(sc6.M0(2131754782, null));
        } else if (kha.J0) {
            r7Var.setContentDescription(sc6.M0(2131745042, null));
        } else {
            r7Var.setContentDescription(sc6.M0(2131745746, null));
        }
    }

    public final void Z0() {
        O0(this.X1, kha.J0);
        O0(this.Y1, kha.K0);
        O0(this.W1, kha.O0 == 1);
        O0(this.V1, kha.O0 == 2);
    }

    public final void a1() {
        int v0 = pqb.v0(this.n2 ? pqb.a7 : pqb.h5, this.J0);
        if (v0 != this.N2) {
            this.N2 = v0;
            s0(v0);
        }
        int v02 = pqb.v0(pqb.Nj, this.J0);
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
            a20Var.setOuterColor(pqb.v0(pqb.Mj, this.J0));
        }
        boolean z = false;
        r7 r7Var = this.O1;
        if (r7Var != null) {
            float f = MediaController.z().r0;
            int v03 = pqb.v0(!G0(f, 1.0f) ? pqb.Hi : pqb.x7, this.J0);
            lra lraVar = this.P1;
            if (lraVar != null) {
                lraVar.a.u(v03);
                Paint paint = lraVar.b;
                if (paint != null) {
                    paint.setColor(v03);
                }
            }
            pqb.F1(r7Var.getBackground(), v03 & 436207615, true);
            int i = 0;
            while (true) {
                a8[] a8VarArr = this.S1;
                if (i >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i] != null) {
                    int v04 = pqb.v0(G0(f, T2[i]) ? pqb.Hi : pqb.E8, this.J0);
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
            int v05 = pqb.v0(pqb.E8, this.J0);
            int v06 = pqb.v0(pqb.F8, this.J0);
            int i2 = pqb.Fi;
            a8Var.e(v05, v06, pqb.v0(i2, this.J0), z);
            this.I1.setSelectorColor((o10Var == null || !o10Var.b()) ? pqb.v0(pqb.i6, this.J0) : pqb.p1(0.1f, pqb.v0(i2, this.J0)));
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
        y57 y57Var = MediaController.z().v0;
        if (y57Var == null) {
            if (!z) {
                this.r2 = null;
                return;
            }
        } else if (y57Var.I3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = y57Var == this.r2;
            this.r2 = y57Var;
            long j = y57Var.T;
            r7 r7Var = this.G1;
            if (j != 0 || y57Var.e1() <= -2000000000) {
                r7Var.setVisibility(4);
            } else {
                r7Var.setVisibility(0);
            }
            long B0 = y57.B0(y57Var.k);
            long j2 = y57Var.F0() != null ? y57Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && ce7.s1(this.a).E2(B0)) || ce7.s1(this.a).E2(y57.B0(y57Var.k)) || y57Var.k.noforwards;
            if (z3 != this.s2) {
                this.s2 = z3;
                k10 k10Var = this.x1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k10Var.getLayoutParams();
                layoutParams.height = gl.M(((z3 || J0()) ? 0 : 52) + ep7.I2);
                k10Var.setLayoutParams(layoutParams);
                View view = this.o1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = gl.M(ep7.I2 + ((J0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                r7Var.u(1);
                r7Var.u(2);
                r7Var.u(5);
                r7Var.u(6);
                r7Var.setAdditionalYOffset(-gl.M(16.0f));
            } else {
                r7Var.S(1);
                r7Var.S(2);
                r7Var.S(5);
                r7Var.setAdditionalYOffset(-gl.M(197.0f));
            }
            String str2 = y57Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(y57Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                tc4.H(this.a);
                file = tc4.N(y57Var.k, false, true);
            }
            Object[] objArr2 = kha.x0 && ((int) y57.B0(y57Var.k)) != 0 && y57Var.I3();
            boolean exists = file.exists();
            ImageView imageView2 = this.Z1;
            a20 a20Var = this.M1;
            q56 q56Var = this.L1;
            if (exists || objArr2 == true) {
                vq3.q(this.a).v(this);
                q56Var.setVisibility(4);
                a20Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String S0 = y57Var.S0();
                vq3.q(this.a).a(S0, null, this);
                Float s = ho5.z().s(S0);
                q56Var.a(false, s != null ? s.floatValue() : 0.0f);
                q56Var.setVisibility(0);
                a20Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            X0(y57Var, !z2);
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
                ofFloat.setInterpolator(t43.g);
                ofFloat.addUpdateListener(new d20(objArr == true ? 1 : 0, de0Var4, B));
                if (B) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(de0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(t43.i);
                    ofFloat2.addUpdateListener(new kk(de0Var3, de0Var4, b));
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
                this.u2 = tc4.s(null, y57Var.F0());
                this.j2 = false;
                String u0 = y57Var.u0(false);
                io5 I0 = I0(y57Var);
                if (TextUtils.isEmpty(u0)) {
                    de0Var = de0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (I0 != null) {
                        de0Var.h(1, 0L, null, I0, y57Var, null, null, null);
                    } else {
                        str = null;
                        de0Var.setImageDrawable(null);
                        de0Var.invalidate();
                    }
                } else {
                    io5 g = io5.g(u0);
                    de0Var = de0Var2;
                    imageView = imageView2;
                    i = 8;
                    de0Var.h(1, 0L, g, I0, y57Var, null, null, null);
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
            oh8 oh8Var = this.a2;
            if (G) {
                oh8Var.a(false, true);
                imageView.setContentDescription(sc6.M0(2131754925, str));
            } else {
                oh8Var.a(true, true);
                imageView.setContentDescription(sc6.M0(2131754926, str));
            }
            String y1 = y57Var.y1(true);
            String w1 = y57Var.w1(true);
            this.C1.setText(y1);
            this.F1.setText(w1);
            wd7 G1 = ce7.s1(this.a).G1();
            this.y1.setLoading(G1.c);
            P0(G1.b.contains(Long.valueOf(j2)));
            int L0 = (int) y57Var.L0();
            this.x2 = L0;
            TextView textView = this.T1;
            if (textView != null) {
                textView.setText(L0 != 0 ? gl.h0(L0, false, false) : "-:--");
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
                arrayList2.add((y57) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((y57) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    y57 y57Var2 = (y57) arrayList2.get(i5);
                    io5 I02 = I0(y57Var2);
                    if (I02 != null) {
                        if (I02.g != null) {
                            ho5 z7 = ho5.z();
                            z7.s.c(new ln5(z7, I02.g, (byte) 4));
                        } else {
                            tc4.H(this.a).W(I02, y57Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j20 j20Var;
        y57 messageObject;
        j20 j20Var2;
        y57 messageObject2;
        y57 y57Var;
        int i3 = ep7.h2;
        int i4 = ep7.f2;
        int i5 = ep7.g2;
        p10 p10Var = this.r1;
        if (i == i3 || i == i5 || i == i4) {
            b1(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = p10Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = p10Var.getChildAt(i6);
                    if ((childAt instanceof j20) && (messageObject = (j20Var = (j20) childAt).getMessageObject()) != null && (y57.Q4(messageObject.k) || messageObject.I3())) {
                        j20Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.z().v0 != null) {
                    if (MediaController.z().G()) {
                        T0();
                    } else if (this.A2 == 1 && this.B2 != -1.0f) {
                        p1 p1Var = this.H2;
                        gl.r(p1Var);
                        this.E2 = 0L;
                        p1Var.run();
                        this.B2 = -1.0f;
                    }
                }
            } else {
                if (((y57) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = p10Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = p10Var.getChildAt(i7);
                    if ((childAt2 instanceof j20) && (messageObject2 = (j20Var2 = (j20) childAt2).getMessageObject()) != null && (y57.Q4(messageObject2.k) || messageObject2.I3())) {
                        j20Var2.b(false, true);
                    }
                }
            }
            mh2 mh2Var = this.H1;
            if (mh2Var != null) {
                mh2Var.a(fo.w());
                return;
            }
            return;
        }
        if (i == ep7.e2) {
            y57 y57Var2 = MediaController.z().v0;
            if (y57Var2 == null || !y57Var2.I3()) {
                return;
            }
            X0(y57Var2, false);
            return;
        }
        if (i == ep7.M4) {
            W0(true);
            return;
        }
        int i8 = ep7.K0;
        h20 h20Var = this.t1;
        if (i == i8) {
            this.p2 = MediaController.z().R0;
            this.q2 = MediaController.z().S0;
            h20Var.f();
            return;
        }
        if (i == ep7.L0) {
            this.p2 = MediaController.z().R0;
            this.q2 = MediaController.z().S0;
            h20Var.f();
            if (kha.K0) {
                p10Var.F0();
                int intValue = ((Integer) objArr[0]).intValue();
                a66 a66Var = this.s1;
                a66Var.K0();
                int M0 = a66Var.M0();
                if (M0 != -1) {
                    View m = a66Var.m(M0);
                    a66Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ep7.Y1) {
            if (((String) objArr[0]).equals(this.u2)) {
                b1(false);
                this.j2 = true;
                return;
            }
            return;
        }
        if (i != ep7.X1) {
            if (i == ep7.X3) {
                b1(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.u2) || (y57Var = MediaController.z().v0) == null) {
            return;
        }
        if (!this.j2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.i2) >= 500) {
                r13 = MediaController.z().m0 ? tc4.H(this.a).u(this.u2, y57Var.b0) : 1.0f;
                this.i2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            hsa hsaVar = this.h2;
            hsaVar.m.i = r13 * 1000.0f;
            hsaVar.h();
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        ep7.f(this.a).n(this, ep7.f2);
        ep7.f(this.a).n(this, ep7.g2);
        ep7.f(this.a).n(this, ep7.h2);
        ep7.f(this.a).n(this, ep7.e2);
        ep7.f(this.a).n(this, ep7.Y1);
        ep7.f(this.a).n(this, ep7.X1);
        ep7.f(this.a).n(this, ep7.K0);
        ep7.f(this.a).n(this, ep7.L0);
        ep7.f(this.a).n(this, ep7.X3);
        ep7.e().n(this, ep7.M4);
        vq3.q(this.a).v(this);
        if (S2 == this) {
            S2 = null;
        }
    }

    @Override // tq3
    public final int getObserverTag() {
        return this.y2;
    }

    @Override // nx0
    public final boolean h0(View view, int i, int i2, int i3, int i4) {
        k10 k10Var = this.b2;
        if (view != k10Var) {
            return false;
        }
        k10Var.layout(0, 0, k10Var.getMeasuredWidth(), k10Var.getMeasuredHeight());
        return true;
    }

    @Override // tq3
    public final void i(long j, long j2) {
        this.L1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // nx0
    public final boolean i0(View view, int i, int i2) {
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
    public final void p0() {
        super.p0();
        try {
            if (this.e2 != null && this.U1 != null && this.G1 != null && this.L1 != null) {
                F0();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            a1();
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
        try {
            float f = this.G2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && en2.h(pqb.v0(pqb.h5, this.J0)) > 0.699999988079071d;
                if (z != this.F2) {
                    this.F2 = z;
                    gl.m3(this, z);
                }
            }
        } catch (Exception e3) {
            yc4.g(e3, true);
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
            int v0 = pqb.v0(!G0(MediaController.z().r0, 1.0f) ? pqb.Hi : pqb.x7, this.J0);
            lra lraVar = this.P1;
            if (lraVar != null) {
                lraVar.a.u(v0);
                Paint paint = lraVar.b;
                if (paint != null) {
                    paint.setColor(v0);
                }
            }
            r7Var.setBackground(pqb.f0(v0 & 436207615, 1, gl.M(14.0f)));
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o10 o10Var = this.J1;
            boolean z = o10Var != null && o10Var.b();
            int v02 = pqb.v0(pqb.E8, this.J0);
            int v03 = pqb.v0(pqb.F8, this.J0);
            int i = pqb.Fi;
            a8Var.e(v02, v03, pqb.v0(i, this.J0), z);
            this.I1.setSelectorColor((o10Var == null || !o10Var.b()) ? pqb.v0(pqb.i6, this.J0) : pqb.p1(0.1f, pqb.v0(i, this.J0)));
        }
    }

    @Override // tq3
    public final void B(boolean z) {
    }

    @Override // tq3
    public final void M(String str) {
    }

    @Override // tq3
    public final void l(long j, long j2) {
    }
}
