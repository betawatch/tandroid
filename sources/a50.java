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
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a50 extends h01 implements r28, ex3 {
    public static a50 R2;
    public static final float[] S2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final q40 A1;
    public float A2;
    public final r40 B1;
    public int B2;
    public final f40 C1;
    public long C2;
    public final g40 D1;
    public long D2;
    public final r40 E1;
    public boolean E2;
    public final t7 F1;
    public float F2;
    public final sl2 G1;
    public final o1 G2;
    public c8 H1;
    public l40 H2;
    public final h40 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final rh6 K1;
    public final n40 K2;
    public final s40 L1;
    public ValueAnimator L2;
    public final q4b M1;
    public int M2;
    public final t7 N1;
    public boolean N2;
    public final k7b O1;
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
    public final mv8 Z1;
    public final d40 a2;
    public final yg0 b2;
    public final t7 c2;
    public final t7 d2;
    public boolean e2;
    public final View[] f2;
    public final h8b g2;
    public long h2;
    public boolean i2;
    public boolean j2;
    public final View k1;
    public int k2;
    public final p40 l1;
    public int l2;
    public final View m1;
    public final boolean m2;
    public final View n1;
    public final boolean n2;
    public boolean o1;
    public xp7 o2;
    public boolean p1;
    public ArrayList p2;
    public final i40 q1;
    public qh7 q2;
    public final bi6 r1;
    public boolean r2;
    public final z40 s1;
    public int s2;
    public final LinearLayout t1;
    public String t2;
    public final TextView u1;
    public AnimatorSet u2;
    public final TextView v1;
    public int v2;
    public final d40 w1;
    public int w2;
    public final d81 x1;
    public final int x2;
    public final d81 y1;
    public final LaunchActivity y2;
    public final j76 z1;
    public int z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a50(Activity activity, final z6c z6cVar) {
        super(1, z6cVar, (Context) activity, true);
        int i;
        s6 s6Var;
        TLRPC.User b2;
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
        this.K2 = new n40(this);
        this.n = true;
        E();
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            i = qh7Var.K1;
            this.a = i;
        } else {
            i = yuc.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = gx3.q(i).k();
        v28.f(this.a).b(this, v28.h2);
        v28.f(this.a).b(this, v28.i2);
        v28.f(this.a).b(this, v28.j2);
        v28.f(this.a).b(this, v28.g2);
        v28.f(this.a).b(this, v28.a2);
        v28.f(this.a).b(this, v28.Z1);
        v28.f(this.a).b(this, v28.M0);
        v28.f(this.a).b(this, v28.N0);
        v28.f(this.a).b(this, v28.b4);
        v28.e().b(this, v28.S4);
        o40 o40Var = new o40(this, activity);
        this.b = o40Var;
        final byte b3 = 0;
        o40Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        p40 p40Var = new p40(this, activity, z6cVar, b3);
        this.l1 = p40Var;
        p40Var.setBackgroundColor(0);
        p40Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = d7c.xj;
        f8c.l(p40Var, 1, i3, z6cVar);
        f8c.l(p40Var, 3, d7c.wj, z6cVar);
        f8c.l(p40Var, 5, i3, z6cVar);
        f8c.l(p40Var, 6, d7c.yj, z6cVar);
        p40Var.setOccupyStatusBar(true);
        s6 z = p40Var.z();
        z.setLayoutParams(eff.e(-1, -1, v28.D1));
        View view = new View(activity);
        this.k1 = view;
        f8c.h(d7c.b5, z6cVar, view);
        p40Var.addView(view, 0, eff.e(-1, -1, v28.D1));
        view.setAlpha(0.0f);
        p40Var.setAlpha(0.0f);
        p40Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.n1 = view3;
        f8c.h(d7c.P5, z6cVar, view3);
        d40 d40Var = new d40(this, activity, (byte) 2);
        this.w1 = d40Var;
        q40 q40Var = new q40(this, activity);
        this.A1 = q40Var;
        d40Var.addView(q40Var, eff.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        r40 r40Var = new r40(this, activity, activity, b3);
        this.B1 = r40Var;
        d40Var.addView(r40Var, eff.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        r40 r40Var2 = new r40(this, activity, activity, b);
        this.E1 = r40Var2;
        d40Var.addView(r40Var2, eff.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        s40 s40Var = new s40(this, activity, z6cVar);
        this.L1 = s40Var;
        s40Var.setLineWidth(4);
        s40Var.setDelegate(new m3a((Object) this, (byte) 7));
        s40Var.setReportChanges(true);
        d40Var.addView(s40Var, eff.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        h8b h8bVar = new h8b(new rt4(0.0f));
        i8b i8bVar = new i8b();
        i8bVar.b(750.0f);
        i8bVar.a(1.0f);
        h8bVar.m = i8bVar;
        h8bVar.b(new a40(this, b3));
        this.g2 = h8bVar;
        rh6 rh6Var = new rh6(activity);
        this.K1 = rh6Var;
        rh6Var.setVisibility(4);
        f8c.h(d7c.Cj, z6cVar, rh6Var);
        rh6Var.setProgressColor(d7c.u0(d7c.Ej, this.K0));
        d40Var.addView(rh6Var, eff.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        q4b q4bVar = new q4b(activity);
        this.M1 = q4bVar;
        q4bVar.setTextSize(12);
        q4bVar.l("0:00", false);
        int i4 = d7c.Bj;
        f8c.W(q4bVar, i4, z6cVar);
        q4bVar.setImportantForAccessibility(2);
        d40Var.addView(q4bVar, eff.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        f8c.X(textView, i4, z6cVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        d40Var.addView(textView, eff.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, d7c.u0(i4, this.K0), false, z6cVar);
        this.N1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-cn.M(224.0f));
        t7Var.setContentDescription(uo6.M0(2131754800, null));
        t7Var.setDelegate(new n30(this, b3));
        k7b k7bVar = new k7b();
        this.O1 = k7bVar;
        t7Var.setIcon(k7bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), z6cVar);
        this.P1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new o30(this, b3));
        c8VarArr[0] = t7Var.e(0, R.drawable.msg_speed_slow, uo6.M0(2131744719, null));
        c8VarArr[1] = t7Var.e(1, R.drawable.msg_speed_normal, uo6.M0(2131744720, null));
        c8VarArr[2] = t7Var.e(2, R.drawable.msg_speed_medium, uo6.M0(2131744721, null));
        c8VarArr[3] = t7Var.e(3, R.drawable.msg_speed_fast, uo6.M0(2131744723, null));
        c8VarArr[4] = t7Var.e(4, R.drawable.msg_speed_veryfast, uo6.M0(2131744717, null));
        c8VarArr[5] = t7Var.e(5, R.drawable.msg_speed_superfast, uo6.M0(2131744718, null));
        if (cn.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(cn.M(8.0f));
        t7Var.setAdditionalYOffset(-cn.M(400.0f));
        t7Var.setShowedFromBottom(true);
        d40Var.addView(t7Var, eff.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new u0(this, z6cVar, b));
        R0(false);
        d40 d40Var2 = new d40(this, activity, b3);
        d40Var.addView(d40Var2, eff.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, z6cVar);
        this.T1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-cn.M(166.0f));
        int i5 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i5, this.K0), 1, cn.M(18.0f));
        b8c M = f8c.M(i5);
        t7Var2.setBackground(d0);
        f8c.j(t7Var2, d0, null, M, z6cVar);
        d40Var2.addView(t7Var2, eff.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: p30
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b4 = b3;
                a50 a50Var = this.b;
                switch (b4) {
                    case 0:
                        a50Var.U0();
                        a50Var.T1.U(null, null);
                        break;
                    default:
                        h40 h40Var = a50Var.I1;
                        qh7 qh7Var2 = MediaController.x().y0;
                        if (qh7Var2 != null) {
                            char c = 1;
                            d76 J = d76.J(a50Var.c, a50Var.K0, view4, true);
                            d76 z0 = a50Var.z0(J, qh7Var2);
                            byte b5 = 0;
                            if (!a50Var.E0()) {
                                J.l(R.drawable.msg_stories_save, uo6.M0(2131753870, null), new u30(J, z0, b5), !a50Var.r2);
                                if (!a50Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, uo6.M0(2131750505, null), new v30(a50Var, J, b5), !a50Var.r2);
                            J.l(R.drawable.msg_shareout, uo6.M0(2131745015, null), new v30(a50Var, J, c == true ? 1 : 0), !a50Var.r2);
                            J.l(R.drawable.msg_message, uo6.M0(2131744898, null), new v30(a50Var, J, (byte) 2), qh7Var2.i1() > 0);
                            if (a50Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                a50Var.H1 = c8Var;
                                c8Var.k(uo6.M0(2131743038, null), R.drawable.menu_video_chromecast, null);
                                a50Var.H1.setOnClickListener(new s(a50Var, J, (byte) 20));
                                cn.F2(h40Var);
                                a50Var.H1.addView(h40Var, 0, eff.c(-1.0f, -1));
                                a50Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new v30(a50Var, J, (byte) 3), uo6.M0(2131746209, null), a50Var.E0(), true);
                            J.a0(cn.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.U1 = t7Var2.e(3, R.drawable.player_new_repeatone, uo6.M0(2131745835, null));
        this.V1 = t7Var2.e(4, R.drawable.player_new_repeatall, uo6.M0(2131745838, null));
        t7Var2.a(-1).getLayoutParams().height = cn.M(4.0f);
        this.W1 = t7Var2.e(2, R.drawable.player_new_shuffle, uo6.M0(2131744878, null));
        t7Var2.a(-1).getLayoutParams().height = cn.M(4.0f);
        this.X1 = t7Var2.e(1, R.drawable.player_new_order, uo6.M0(2131745588, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new n30(this, b));
        int i6 = d7c.Fj;
        int u0 = d7c.u0(i6, this.K0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        f40 f40Var = new f40(this, activity, scaledTouchSlop);
        this.C1 = f40Var;
        viewArr[1] = f40Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        f40Var.setScaleType(scaleType);
        f40Var.f(R.raw.player_prev, 20, 20, null);
        f40Var.h(u0, "Triangle 3");
        f40Var.h(u0, "Triangle 4");
        f40Var.h(u0, "Rectangle 4");
        k3a d02 = d7c.d0(d7c.u0(i5, this.K0), 1, cn.M(22.0f));
        b8c M2 = f8c.M(i5);
        f40Var.setBackground(d02);
        f8c.j(f40Var, d02, null, M2, z6cVar);
        d40Var2.addView(f40Var, eff.e(48, 48, 51));
        f40Var.setContentDescription(uo6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        mv8 mv8Var = new mv8(28);
        this.Z1 = mv8Var;
        imageView.setImageDrawable(mv8Var);
        mv8Var.a(!MediaController.x().G(), false);
        f8c.s(imageView, i6, z6cVar, PorterDuff.Mode.MULTIPLY);
        k3a d03 = d7c.d0(d7c.u0(i5, this.K0), 1, cn.M(24.0f));
        b8c M3 = f8c.M(i5);
        imageView.setBackground(d03);
        f8c.j(imageView, d03, null, M3, z6cVar);
        d40Var2.addView(imageView, eff.e(48, 48, 51));
        imageView.setOnClickListener(new q30((byte) 0));
        g40 g40Var = new g40(this, activity, scaledTouchSlop);
        this.D1 = g40Var;
        viewArr[3] = g40Var;
        g40Var.setScaleType(scaleType);
        g40Var.f(R.raw.player_prev, 20, 20, null);
        g40Var.h(u0, "Triangle 3");
        g40Var.h(u0, "Triangle 4");
        g40Var.h(u0, "Rectangle 4");
        g40Var.setRotation(180.0f);
        k3a d04 = d7c.d0(d7c.u0(i5, this.K0), 1, cn.M(22.0f));
        b8c M4 = f8c.M(i5);
        g40Var.setBackground(d04);
        f8c.j(g40Var, d04, null, M4, z6cVar);
        d40Var2.addView(g40Var, eff.e(48, 48, 51));
        g40Var.setContentDescription(uo6.M0(2131747819, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, z6cVar);
        this.F1 = t7Var3;
        viewArr[4] = t7Var3;
        sl2 sl2Var = new sl2(activity, R.drawable.ic_ab_other, z6cVar);
        this.G1 = sl2Var;
        t7Var3.setIcon(sl2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-cn.M(197.0f));
        final byte b4 = 1;
        k3a d05 = d7c.d0(d7c.u0(i5, this.K0), 1, cn.M(18.0f));
        b8c M5 = f8c.M(i5);
        t7Var3.setBackground(d05);
        f8c.j(t7Var3, d05, null, M5, z6cVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: p30
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b42 = b4;
                a50 a50Var = this.b;
                switch (b42) {
                    case 0:
                        a50Var.U0();
                        a50Var.T1.U(null, null);
                        break;
                    default:
                        h40 h40Var = a50Var.I1;
                        qh7 qh7Var2 = MediaController.x().y0;
                        if (qh7Var2 != null) {
                            char c = 1;
                            d76 J = d76.J(a50Var.c, a50Var.K0, view4, true);
                            d76 z0 = a50Var.z0(J, qh7Var2);
                            byte b5 = 0;
                            if (!a50Var.E0()) {
                                J.l(R.drawable.msg_stories_save, uo6.M0(2131753870, null), new u30(J, z0, b5), !a50Var.r2);
                                if (!a50Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, uo6.M0(2131750505, null), new v30(a50Var, J, b5), !a50Var.r2);
                            J.l(R.drawable.msg_shareout, uo6.M0(2131745015, null), new v30(a50Var, J, c == true ? 1 : 0), !a50Var.r2);
                            J.l(R.drawable.msg_message, uo6.M0(2131744898, null), new v30(a50Var, J, (byte) 2), qh7Var2.i1() > 0);
                            if (a50Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                a50Var.H1 = c8Var;
                                c8Var.k(uo6.M0(2131743038, null), R.drawable.menu_video_chromecast, null);
                                a50Var.H1.setOnClickListener(new s(a50Var, J, (byte) 20));
                                cn.F2(h40Var);
                                a50Var.H1.addView(h40Var, 0, eff.c(-1.0f, -1));
                                a50Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new v30(a50Var, J, (byte) 3), uo6.M0(2131746209, null), a50Var.E0(), true);
                            J.a0(cn.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        d40Var2.addView(t7Var3, eff.e(48, 48, 51));
        h40 h40Var = new h40(this, activity, (byte) 0);
        this.I1 = h40Var;
        this.J1 = true;
        try {
            h40Var.setRouteSelector(lg1.c(activity).a());
        } catch (Exception e) {
            rk4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        sl2 sl2Var2 = this.G1;
        if (sl2Var2 != null) {
            sl2Var2.a(hq.w());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new n30(this, (byte) 2));
        this.F1.setContentDescription(uo6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, eff.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        f8c.s(imageView2, d7c.Q5, z6cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, eff.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i8 = d7c.R5;
        f8c.X(textView2, i8, z6cVar);
        textView2.setGravity(17);
        textView2.setText(uo6.M0(2131747812, null));
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        linearLayout.addView(textView2, eff.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        f8c.X(textView3, i8, z6cVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        linearLayout.addView(textView3, eff.t(-2, -2, 17, 0, 6, 0, 0));
        i40 i40Var = new i40(this, activity);
        this.q1 = i40Var;
        i40Var.setClipToPadding(false);
        getContext();
        bi6 bi6Var = new bi6(1, false);
        this.r1 = bi6Var;
        i40Var.setLayoutManager(bi6Var);
        i40Var.setHorizontalScrollBarEnabled(false);
        i40Var.setVerticalScrollBarEnabled(false);
        this.b.addView(i40Var, eff.e(-1, -1, 51));
        z40 z40Var = new z40(this, activity);
        this.s1 = z40Var;
        i40Var.setAdapter(z40Var);
        f8c.l(i40Var, 21, d7c.u5, z6cVar);
        i40Var.setOnItemClickListener(new m5((byte) 1));
        i40Var.setOnItemLongClickListener(new n30(this, (byte) 3));
        i40Var.setOnScrollListener(new x(this, (byte) 6));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        this.x1 = d81Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b5 = 0;
        spannableStringBuilder.setSpan(new nr2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) uo6.M0(2131753878, null));
        d81Var.setText(spannableStringBuilder);
        d81Var.setOnClickListener(new View.OnClickListener(this) { // from class: c40
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b6 = b5;
                z6c z6cVar2 = z6cVar;
                a50 a50Var = this.b;
                switch (b6) {
                    case 0:
                        qh7 qh7Var2 = MediaController.x().y0;
                        if (qh7Var2 != null && a50Var.y2 != null) {
                            a50Var.H0(qh7Var2, true, new wd((byte) 10), false);
                            a50Var.K0(true);
                            yw2.v(null, 2131753866, new b61((FrameLayout) a50Var.b, z6cVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        qh7 qh7Var3 = MediaController.x().y0;
                        if (qh7Var3 != null && a50Var.y2 != null) {
                            a50Var.H0(qh7Var3, false, new wd((byte) 10), false);
                            a50Var.K0(false);
                            yw2.v(null, 2131753865, new b61((FrameLayout) a50Var.b, z6cVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(d81Var, eff.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b6 = 1;
        d81 d81Var2 = new d81(z6cVar, activity, true);
        d81Var2.setRoundRadius(24);
        d81Var2.e();
        this.y1 = d81Var2;
        d81Var2.setText(uo6.M0(2131753871, null));
        d81Var2.setOnClickListener(new View.OnClickListener(this) { // from class: c40
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b62 = b6;
                z6c z6cVar2 = z6cVar;
                a50 a50Var = this.b;
                switch (b62) {
                    case 0:
                        qh7 qh7Var2 = MediaController.x().y0;
                        if (qh7Var2 != null && a50Var.y2 != null) {
                            a50Var.H0(qh7Var2, true, new wd((byte) 10), false);
                            a50Var.K0(true);
                            yw2.v(null, 2131753866, new b61((FrameLayout) a50Var.b, z6cVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        qh7 qh7Var3 = MediaController.x().y0;
                        if (qh7Var3 != null && a50Var.y2 != null) {
                            a50Var.H0(qh7Var3, false, new wd((byte) 10), false);
                            a50Var.K0(false);
                            yw2.v(null, 2131753865, new b61((FrameLayout) a50Var.b, z6cVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(d81Var2, eff.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        xp7 xp7Var = MediaController.x().U0;
        this.o2 = xp7Var;
        boolean z2 = xp7Var != null;
        this.m2 = z2;
        this.l1.q0 = z2;
        this.n2 = E0();
        this.p2 = MediaController.x().V0;
        if (E0()) {
            s6Var = z;
            this.c2 = s6Var.a(8, R.drawable.msg_add);
        } else {
            s6Var = z;
        }
        t7 a = s6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new j40(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(uo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(uo6.M0(2131745398, null));
        int i9 = d7c.xj;
        f8c.X(searchField, i9, z6cVar);
        f8c.D(searchField, d7c.Bj, z6cVar);
        f8c.l(searchField, 30, i9, z6cVar);
        if (z2) {
            i40Var.z1();
            o0(d7c.u0(d7c.U6, z6cVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            n40 n40Var = this.K2;
            p40 p40Var2 = this.l1;
            Float valueOf = Float.valueOf(0.0f);
            n40Var.getClass();
            n40Var.a(p40Var2, valueOf);
        }
        boolean z3 = this.p2.size() > 1;
        z40Var.h = z3;
        if (z3) {
            i40Var.setVisibility(0);
            i40Var.setTranslationY(0.0f);
        } else {
            i40Var.setVisibility(8);
            i40Var.setTranslationY(cn.q.y);
        }
        z40Var.f();
        this.l1.setTitle(uo6.M0(2131753905, null));
        xp7 xp7Var2 = this.o2;
        if (xp7Var2 != null) {
            long j = xp7Var2.b;
            long e2 = yuc.h(this.a).e();
            p40 p40Var3 = this.l1;
            if (j == e2) {
                p40Var3.setTitle(uo6.M0(2131746207, null));
            } else {
                p40Var3.setTitle(uo6.a0(null, null, 2131746208, im3.s(this.o2.b)));
            }
        } else if (qh7Var != null && MediaController.x().G0 == null) {
            long E0 = qh7.E0(qh7Var.k);
            boolean B = im3.B(E0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat c1 = cq7.w1(i10).c1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (c1 != null && (b2 = cq7.w1(this.a).b2(Long.valueOf(c1.user_id))) != null) {
                    this.l1.setTitle(h03.m(0, b2.first_name, b2.last_name));
                }
            } else if (E0 == yuc.h(i10).e()) {
                long W1 = qh7Var.W1();
                p40 p40Var4 = this.l1;
                if (W1 == 2666000) {
                    p40Var4.setTitle(uo6.M0(2131754205, null));
                } else {
                    p40Var4.setTitle(uo6.M0(2131745463, null));
                }
            } else {
                boolean D = im3.D(E0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User b22 = cq7.w1(i11).b2(Long.valueOf(E0));
                    if (b22 != null) {
                        this.l1.setTitle(h03.m(0, b22.first_name, b22.last_name));
                    }
                } else {
                    TLRPC.Chat O0 = cq7.w1(i11).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        this.l1.setTitle(O0.title);
                    }
                }
            }
        }
        if (E0()) {
            d81Var.setVisibility(8);
            d81Var2.setVisibility(8);
            j76 j76Var = new j76(new k40(this, (byte) 0));
            this.z1 = j76Var;
            j76Var.h(i40Var);
        }
        this.b.addView(this.w1, eff.e(-1, ((E0() || this.r2) ? 0 : 52) + v28.I2, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, cn.i1(), 83));
        ((FrameLayout.LayoutParams) this.w1.getLayoutParams()).height = cn.M(((E0() || this.r2) ? 0 : 52) + v28.I2);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = cn.M(v28.I2 + ((E0() || this.r2) ? 0 : 52));
        this.b.addView(this.m1, eff.c(3.0f, -1));
        this.b.addView(this.l1);
        d40 d40Var3 = new d40(this, activity, (byte) 1);
        this.a2 = d40Var3;
        d40Var3.setAlpha(0.0f);
        d40Var3.setVisibility(4);
        this.c.addView(d40Var3);
        yg0 yg0Var = new yg0(activity);
        this.b2 = yg0Var;
        yg0Var.setAspectFit(true);
        yg0Var.setRoundRadius(cn.M(8.0f));
        yg0Var.setScaleX(0.9f);
        yg0Var.setScaleY(0.9f);
        d40Var3.addView(yg0Var, eff.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        W0(false);
        T0();
        if (this.p1 && z40Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        P0();
    }

    public static boolean B0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static tz5 D0(qh7 qh7Var) {
        TLRPC.Document I0 = qh7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? mk4.y(I0.thumbs, 360, false, null, false) : null;
        if (!(y instanceof TLRPC.TL_photoSize) && !(y instanceof TLRPC.TL_photoSizeProgressive)) {
            y = null;
        }
        if (y != null) {
            return tz5.c(y, I0);
        }
        String v0 = qh7Var.v0(true);
        if (v0 != null) {
            return tz5.g(v0);
        }
        return null;
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    public final void A0() {
        t7 t7Var = this.T1;
        int u0 = d7c.u0(((Integer) t7Var.getTag()).intValue(), this.K0);
        int u02 = d7c.u0(d7c.Fj, this.K0);
        int u03 = d7c.u0(d7c.c6, this.K0);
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
            d7c.G1(t7Var.getBackground(), u03, true);
            d7c.G1(t7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(d7c.u0(d7c.Ej, this.K0));
        U0();
        int i = d7c.A8;
        t7Var.I(d7c.u0(i, this.K0));
        int i2 = d7c.y8;
        t7Var2.O(d7c.u0(i2, this.K0), false);
        t7Var2.O(d7c.u0(i2, this.K0), true);
        t7Var2.I(d7c.u0(i, this.K0));
    }

    public final void C0(qh7 qh7Var) {
        ArrayList s;
        TLRPC.TL_document tL_document;
        int i = yuc.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle k = pl4.k(3, "onlySelect", "dialogsType", true);
        k.putBoolean("canSelectTopics", true);
        eq3 eq3Var = new eq3(k);
        if (qh7Var.i1() >= 0) {
            s = jz6.s(qh7Var);
            tL_document = null;
        } else {
            if (!(qh7Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) qh7Var.I0();
            s = null;
        }
        eq3Var.H2 = new ov((Object) this, (Object) s, (Object) tL_document, (Object) qh7Var, (byte) 1);
        launchActivity.u0(eq3Var);
        dismiss();
    }

    public final boolean E0() {
        xp7 xp7Var = this.o2;
        return xp7Var != null && xp7Var.b == yuc.h(this.a).e();
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var == null || (launchActivity = this.y2) == null) {
            return;
        }
        if (i == 1) {
            C0(qh7Var);
            return;
        }
        if (i == 2) {
            L0(qh7Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                G0(qh7Var);
                return;
            }
            if (i == 6) {
                zl2.Q().a0(MediaController.x().v());
                this.I1.performClick();
                return;
            } else {
                if (i == 7) {
                    H0(qh7Var, false, new r30(this, qh7Var, b), false);
                    return;
                }
                if (i == 8) {
                    cja cjaVar = new cja(getContext(), true, null, new t30(this, b), null);
                    cjaVar.b2 = true;
                    cjaVar.T1 = false;
                    cjaVar.i2.O(true);
                    cjaVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = yuc.w0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.P0(i3);
        }
        Bundle bundle = new Bundle();
        long E0 = qh7.E0(qh7Var.k);
        if (im3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (im3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-E0));
            if (O0 != null && O0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -O0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", qh7Var.i1());
        v28.f(this.a).k(v28.s, new Object[0]);
        launchActivity.v0(new wx1(bundle), false, false);
        dismiss();
    }

    public final void G0(qh7 qh7Var) {
        if (Build.VERSION.SDK_INT <= 28 || e41.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = mk4.D(qh7Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = qh7Var.W0();
        }
        String str = D;
        String str2 = qh7Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !bs1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            mk4.I(this.a);
            str2 = mk4.P(qh7Var.k, false, true).toString();
        }
        String str3 = qh7Var.I0() != null ? qh7Var.I0().mime_type : "";
        MediaController.b0(str2, this.y2, 3, str, str3, new t30(this, b));
    }

    public final void H0(qh7 qh7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = qh7Var.I0();
        if (I0 == null) {
            return;
        }
        long j = I0.id;
        TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
        tLMethod_account_saveMusic.unsave = !z;
        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
        tLMethod_account_saveMusic.id = tL_inputDocument;
        tL_inputDocument.id = j;
        tL_inputDocument.access_hash = I0.access_hash;
        byte[] bArr = I0.file_reference;
        tL_inputDocument.file_reference = bArr;
        if (bArr == null) {
            tL_inputDocument.file_reference = new byte[0];
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_saveMusic, new x30(this, z2, qh7Var, z, runnable, j, I0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I0(boolean z) {
        qh7 qh7Var = MediaController.x().y0;
        boolean z2 = false;
        if (qh7Var != null) {
            if (z) {
                i40 i40Var = this.q1;
                int childCount = i40Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = i40Var.getChildAt(i);
                    if (!(childAt instanceof b50) || ((b50) childAt).getMessageObject() != qh7Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.p2.indexOf(qh7Var);
            if (this.n2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = xwa.K0;
                z2 = true;
                bi6 bi6Var = this.r1;
                if (z3) {
                    bi6Var.m0(indexOf);
                    return true;
                }
                bi6Var.m0(this.p2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void J0(c8 c8Var, boolean z) {
        if (z) {
            int i = d7c.Gj;
            c8Var.setTextColor(d7c.u0(i, this.K0));
            c8Var.setIconColor(d7c.u0(i, this.K0));
        } else {
            int i2 = d7c.y8;
            c8Var.setTextColor(d7c.u0(i2, this.K0));
            c8Var.setIconColor(d7c.u0(i2, this.K0));
        }
    }

    public final void K0(final boolean z) {
        boolean E0 = E0();
        d81 d81Var = this.y1;
        d81 d81Var2 = this.x1;
        if (E0 || this.r2) {
            d81Var2.setVisibility(8);
            d81Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        d81Var2.setVisibility(0);
        d81Var.setVisibility(0);
        ViewPropertyAnimator duration = d81Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        k93 k93Var = k93.h;
        duration.setInterpolator(k93Var).withEndAction(new Runnable(this) { // from class: s30
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                a50 a50Var = this.b;
                switch (b2) {
                    case 0:
                        a50Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        a50Var.y1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        d81Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(k93Var).withEndAction(new Runnable(this) { // from class: s30
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                a50 a50Var = this.b;
                switch (b22) {
                    case 0:
                        a50Var.x1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        a50Var.y1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
    }

    @Override // h01
    public final int L() {
        d40 d40Var = this.w1;
        if (d40Var == null) {
            return 0;
        }
        if (this.p2.size() <= 1) {
            return d40Var.getMeasuredHeight() + this.u0;
        }
        int M = cn.M(13.0f);
        int translationY = (int) (this.q1.getTranslationY() + ((this.s2 - this.u0) - M));
        if (this.u0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = cn.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.u0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + cn.m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r1.exists() == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(qh7 qh7Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(qh7Var.k.attachPath)) {
                file = new File(qh7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                mk4.I(this.a);
                file = mk4.P(qh7Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.y2);
                alertDialog$Builder.a.V = uo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                alertDialog$Builder.a.X = uo6.M0(2131746782, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(qh7Var.x1());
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
            this.y2.startActivityForResult(Intent.createChooser(intent, uo6.M0(2131745015, null)), 500);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void M0(boolean z, boolean z2) {
        byte b = 1;
        yg0 yg0Var = this.b2;
        d40 d40Var = this.a2;
        if (z) {
            if (d40Var.getVisibility() == 0 || this.e2) {
                return;
            }
            d40Var.setTag(1);
            q40 q40Var = this.A1;
            yg0Var.setImageBitmap(q40Var.a[q40Var.b ? 1 : 0].getImageReceiver().m());
            this.e2 = true;
            qba.d(new o30(this, b));
            d40Var.setVisibility(0);
            d40Var.animate().alpha(1.0f).setDuration(180L).setListener(new m40(this, (byte) 0)).start();
            yg0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (d40Var.getVisibility() != 0) {
            return;
        }
        d40Var.setTag(null);
        if (z2) {
            this.e2 = true;
            d40Var.animate().alpha(0.0f).setDuration(180L).setListener(new m40(this, b)).start();
            yg0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            d40Var.setAlpha(0.0f);
            d40Var.setVisibility(4);
            yg0Var.setImageBitmap(null);
            yg0Var.setScaleX(0.9f);
            yg0Var.setScaleY(0.9f);
        }
    }

    public final void N0(b50 b50Var, qh7 qh7Var) {
        byte b = 1;
        d76 J = d76.J(this.c, this.K0, b50Var, true);
        byte b2 = 3;
        if (E0()) {
            J.l(R.drawable.msg_forward, uo6.M0(2131750505, null), new w30(this, J, qh7Var, b2), !this.r2);
            J.l(R.drawable.msg_shareout, uo6.M0(2131745015, null), new w30(this, J, qh7Var, (byte) 4), !this.r2);
            J.b(R.drawable.msg_delete, uo6.M0(2131751521, null), new w30(this, qh7Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, uo6.M0(2131753870, null), new u30(J, z0(J, qh7Var), b), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, uo6.M0(2131750505, null), new w30(this, J, qh7Var, (byte) 6), !this.r2);
            J.l(R.drawable.msg_share, uo6.M0(2131745015, null), new w30(this, J, qh7Var, (byte) 7), !this.r2);
            J.l(R.drawable.msg_view_file, uo6.M0(2131744898, null), new r30(this, qh7Var, b), qh7Var.i1() > 0);
        }
        J.Y(uo6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    @Override // h01
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 0);
        int i = d7c.xj;
        arrayList.add(new h8c(this.l1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.Bj;
        arrayList.add(new h8c(this.l1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (g8c) null, d7c.b5));
        arrayList.add(new h8c(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.Ej));
        int i3 = d7c.q7;
        t7 t7Var = this.N1;
        arrayList.add(new h8c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.r7));
        int i4 = d7c.Fj;
        t7 t7Var2 = this.T1;
        arrayList.add(new h8c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i4));
        arrayList.add(new h8c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.Gj));
        int i5 = d7c.y8;
        arrayList.add(new h8c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i5));
        int i6 = d7c.A8;
        arrayList.add(new h8c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i6));
        t7 t7Var3 = this.F1;
        arrayList.add(new h8c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i4));
        arrayList.add(new h8c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i5));
        arrayList.add(new h8c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i6));
        f40 f40Var = this.C1;
        arrayList.add(new h8c(f40Var, new vi9[]{f40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new h8c(f40Var, new vi9[]{f40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new h8c(f40Var, new vi9[]{f40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = d7c.c6;
        arrayList.add(new h8c(this.C1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i7));
        arrayList.add(new h8c(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i7));
        g40 g40Var = this.D1;
        arrayList.add(new h8c(g40Var, new vi9[]{g40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new h8c(g40Var, new vi9[]{g40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new h8c(g40Var, new vi9[]{g40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new h8c(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i7));
        int i8 = d7c.R5;
        arrayList.add(new h8c(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i8));
        arrayList.add(new h8c(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i8));
        arrayList.add(new h8c(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.b6));
        r40 r40Var = this.B1;
        arrayList.add(new h8c(r40Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(r40Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        r40 r40Var2 = this.E1;
        arrayList.add(new h8c(r40Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(r40Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.rj));
        return arrayList;
    }

    public final void O0() {
        if (this.z2 == 1) {
            this.C2 = System.currentTimeMillis();
            this.A2 = MediaController.x().y0.b0;
            o1 o1Var = this.G2;
            cn.r(o1Var);
            cn.g3(o1Var);
        }
    }

    public final void P0() {
        LinearLayout linearLayout = this.t1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.w1.getVisibility() == 0 ? cn.M(150.0f) : -cn.M(30.0f))) / 2);
    }

    @Override // h01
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
        i40 i40Var = this.q1;
        if (i40Var.getChildCount() <= 0) {
            int paddingTop = i40Var.getPaddingTop();
            this.s2 = paddingTop;
            i40Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = i40Var.getChildAt(0);
        en9 en9Var = (en9) i40Var.J(childAt);
        int top = childAt instanceof b50 ? childAt.getTop() : childAt.getBottom();
        int M = cn.M(7.0f);
        if (top < cn.M(7.0f) || en9Var == null || en9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= cn.M(12.0f);
        p40 p40Var = this.l1;
        Object tag = p40Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                p40Var.setTag(num);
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
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(p40Var, (Property<p40, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(p40Var, this.K2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.k1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.u2.setDuration(320L);
                this.u2.setInterpolator(k93.h);
                this.u2.addListener(new m40(this, b));
                this.u2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i40Var.getLayoutParams();
            h = bs1.h(11.0f, layoutParams.topMargin - cn.m, top);
            if (this.s2 != h) {
                this.s2 = h;
                i40Var.setTopGlowOffset((h - layoutParams.topMargin) - cn.m);
                this.b.invalidate();
            }
            int M2 = cn.M(13.0f);
            min = this.u0 + ((int) (i40Var.getTranslationY() + ((this.s2 - this.u0) - M2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.u0) / (cn.M(4.0f) + M2)) : 1.0f;
            this.F2 = min;
            if (min <= 0.5f && mr2.h(d7c.u0(d7c.b5, this.K0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.E2) {
                this.E2 = z2;
                cn.p3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            p40Var.setTag(num);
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
            this.u2.setInterpolator(k93.h);
            this.u2.addListener(new m40(this, b2));
            this.u2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) i40Var.getLayoutParams();
        h = bs1.h(11.0f, layoutParams2.topMargin - cn.m, top);
        if (this.s2 != h) {
        }
        int M22 = cn.M(13.0f);
        if (this.u0 + ((int) (i40Var.getTranslationY() + ((this.s2 - this.u0) - M22))) < a.getCurrentActionBarHeight()) {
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
                int i2 = d7c.y8;
                c8Var.d(d7c.u0(i2, this.K0), d7c.u0(i2, this.K0));
            } else {
                c8 c8Var2 = c8VarArr[i];
                int i3 = d7c.zi;
                c8Var2.d(d7c.u0(i3, this.K0), d7c.u0(i3, this.K0));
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
    public final void S0(qh7 qh7Var, boolean z) {
        boolean z2;
        float f;
        int i;
        s40 s40Var = this.L1;
        if (s40Var != null) {
            if (s40Var.x) {
                i = (int) (qh7Var.P0() * s40Var.getProgress());
            } else {
                if (this.A2 >= 0.0f) {
                    int i2 = this.z2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        s40Var.e(z, qh7Var.b0);
                    } else {
                        s40Var.e(z, this.A2);
                    }
                    f = 1.0f;
                    if (!this.i2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                            if (MediaController.x().p0) {
                                f = mk4.I(this.a).v(this.t2, qh7Var.b0);
                            }
                            this.h2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        h8b h8bVar = this.g2;
                        h8bVar.m.i = f * 1000.0f;
                        h8bVar.h();
                    }
                    if (z2) {
                        i = qh7Var.i0;
                    } else {
                        i = (int) (qh7Var.P0() * s40Var.getProgress());
                        qh7Var.i0 = i;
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
                this.M1.l(cn.h0(i, false, false), false);
            }
            s40Var.g(qh7Var);
        }
    }

    public final void T0() {
        int i = xwa.O0;
        t7 t7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = d7c.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(d7c.u0(i2, this.K0));
                d7c.G1(t7Var.getBackground(), d7c.u0(i2, this.K0) & 436207615, true);
                t7Var.setContentDescription(uo6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (xwa.J0) {
            if (i == 0) {
                t7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                t7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!xwa.K0) {
            t7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            t7Var.setIcon(R.drawable.player_new_order);
        } else {
            t7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !xwa.J0 && !xwa.K0) {
            int i3 = d7c.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(d7c.u0(i3, this.K0));
            d7c.G1(t7Var.getBackground(), d7c.u0(d7c.c6, this.K0), true);
            t7Var.setContentDescription(uo6.M0(2131754781, null));
            return;
        }
        int i4 = d7c.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(d7c.u0(i4, this.K0));
        d7c.G1(t7Var.getBackground(), d7c.u0(i4, this.K0) & 436207615, true);
        if (i != 0) {
            t7Var.setContentDescription(uo6.M0(2131754782, null));
        } else if (xwa.J0) {
            t7Var.setContentDescription(uo6.M0(2131744878, null));
        } else {
            t7Var.setContentDescription(uo6.M0(2131745588, null));
        }
    }

    public final void U0() {
        J0(this.W1, xwa.J0);
        J0(this.X1, xwa.K0);
        J0(this.V1, xwa.O0 == 1);
        J0(this.U1, xwa.O0 == 2);
    }

    public final void V0() {
        int u0 = d7c.u0(this.m2 ? d7c.U6 : d7c.b5, this.K0);
        if (u0 != this.M2) {
            this.M2 = u0;
            o0(u0);
        }
        int u02 = d7c.u0(d7c.Fj, this.K0);
        f40 f40Var = this.C1;
        if (f40Var != null) {
            f40Var.h(u02, "Triangle 3");
            f40Var.h(u02, "Triangle 4");
            f40Var.h(u02, "Rectangle 4");
        }
        g40 g40Var = this.D1;
        if (g40Var != null) {
            g40Var.h(u02, "Triangle 3");
            g40Var.h(u02, "Triangle 4");
            g40Var.h(u02, "Rectangle 4");
        }
        s40 s40Var = this.L1;
        if (s40Var != null) {
            s40Var.setOuterColor(d7c.u0(d7c.Ej, this.K0));
        }
        boolean z = false;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            float f = MediaController.x().u0;
            int u03 = d7c.u0(!B0(f, 1.0f) ? d7c.zi : d7c.r7, this.K0);
            k7b k7bVar = this.O1;
            if (k7bVar != null) {
                k7bVar.a.u(u03);
                Paint paint = k7bVar.b;
                if (paint != null) {
                    paint.setColor(u03);
                }
            }
            d7c.G1(t7Var.getBackground(), u03 & 436207615, true);
            int i = 0;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i] != null) {
                    int u04 = d7c.u0(B0(f, S2[i]) ? d7c.zi : d7c.y8, this.K0);
                    c8VarArr[i].d(u04, u04);
                }
                i++;
            }
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            h40 h40Var = this.I1;
            if (h40Var != null && h40Var.b()) {
                z = true;
            }
            int u05 = d7c.u0(d7c.y8, this.K0);
            int u06 = d7c.u0(d7c.z8, this.K0);
            int i2 = d7c.xi;
            c8Var.f(u05, u06, d7c.u0(i2, this.K0), z);
            this.H1.setSelectorColor((h40Var == null || !h40Var.b()) ? d7c.u0(d7c.c6, this.K0) : d7c.q1(0.1f, d7c.u0(i2, this.K0)));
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
        yg0 yg0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        q40 q40Var;
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var == null) {
            if (!z) {
                this.q2 = null;
                return;
            }
        } else if (qh7Var.U3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = qh7Var == this.q2;
            this.q2 = qh7Var;
            long j = qh7Var.T;
            t7 t7Var = this.F1;
            if (j != 0 || qh7Var.i1() <= -2000000000) {
                t7Var.setVisibility(4);
            } else {
                t7Var.setVisibility(0);
            }
            long E0 = qh7.E0(qh7Var.k);
            long j2 = qh7Var.I0() != null ? qh7Var.I0().id : 0L;
            boolean z3 = (E0 < 0 && cq7.w1(this.a).I2(E0)) || cq7.w1(this.a).I2(qh7.E0(qh7Var.k)) || qh7Var.k.noforwards;
            if (z3 != this.r2) {
                this.r2 = z3;
                d40 d40Var = this.w1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d40Var.getLayoutParams();
                layoutParams.height = cn.M(((z3 || E0()) ? 0 : 52) + v28.I2);
                d40Var.setLayoutParams(layoutParams);
                View view = this.n1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = cn.M(v28.I2 + ((E0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                t7Var.u(1);
                t7Var.u(2);
                t7Var.u(5);
                t7Var.u(6);
                t7Var.setAdditionalYOffset(-cn.M(16.0f));
            } else {
                t7Var.S(1);
                t7Var.S(2);
                t7Var.S(5);
                t7Var.setAdditionalYOffset(-cn.M(197.0f));
            }
            String str2 = qh7Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(qh7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                mk4.I(this.a);
                file = mk4.P(qh7Var.k, false, true);
            }
            Object[] objArr2 = xwa.v0 && ((int) qh7.E0(qh7Var.k)) != 0 && qh7Var.U3();
            boolean exists = file.exists();
            ImageView imageView2 = this.Y1;
            s40 s40Var = this.L1;
            rh6 rh6Var = this.K1;
            if (exists || objArr2 == true) {
                gx3.q(this.a).v(this);
                rh6Var.setVisibility(4);
                s40Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String W0 = qh7Var.W0();
                gx3.q(this.a).a(W0, null, this);
                Float s = sz5.z().s(W0);
                rh6Var.a(false, s != null ? s.floatValue() : 0.0f);
                rh6Var.setVisibility(0);
                s40Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            S0(qh7Var, !z2);
            q40 q40Var2 = this.A1;
            yg0 yg0Var2 = !z2 ? q40Var2.a[!q40Var2.b ? 1 : 0] : q40Var2.a[q40Var2.b ? 1 : 0];
            y20 y20Var = MediaController.x().H0;
            if (!z2) {
                AnimatorSet animatorSet = q40Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                q40Var2.c = new AnimatorSet();
                boolean z4 = q40Var2.b;
                boolean z5 = !z4;
                q40Var2.b = z5;
                yg0[] yg0VarArr = q40Var2.a;
                yg0 yg0Var3 = yg0VarArr[z4 ? 1 : 0];
                yg0 yg0Var4 = yg0VarArr[z5 ? 1 : 0];
                boolean A = yg0Var3.getImageReceiver().A();
                yg0Var4.setAlpha(A ? 1.0f : 0.0f);
                yg0Var4.setScaleX(0.8f);
                yg0Var4.setScaleY(0.8f);
                yg0Var4.setVisibility(0);
                if (A) {
                    yg0Var3.bringToFront();
                } else {
                    yg0Var3.setVisibility(8);
                    yg0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(k93.g);
                ofFloat.addUpdateListener(new v40(objArr == true ? 1 : 0, yg0Var4, A));
                if (A) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yg0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(k93.i);
                    ofFloat2.addUpdateListener(new gm(yg0Var3, yg0Var4, b));
                    ofFloat2.addListener(new g0(yg0Var3, (byte) 18));
                    q40Var = q40Var2;
                    q40Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    q40Var = q40Var2;
                    q40Var.c.play(ofFloat);
                }
                q40Var.c.start();
            }
            if (y20Var == null || (bitmap = y20Var.o) == null) {
                this.t2 = mk4.t(null, qh7Var.I0());
                this.i2 = false;
                String v0 = qh7Var.v0(false);
                tz5 D0 = D0(qh7Var);
                if (TextUtils.isEmpty(v0)) {
                    yg0Var = yg0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (D0 != null) {
                        yg0Var.h(1, 0L, null, D0, qh7Var, null, null, null);
                    } else {
                        str = null;
                        yg0Var.setImageDrawable(null);
                        yg0Var.invalidate();
                    }
                } else {
                    tz5 g = tz5.g(v0);
                    yg0Var = yg0Var2;
                    imageView = imageView2;
                    i = 8;
                    yg0Var.h(1, 0L, g, D0, qh7Var, null, null, null);
                }
                str = null;
                yg0Var.invalidate();
            } else {
                yg0Var2.setImageBitmap(bitmap);
                this.t2 = null;
                this.i2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.x().G();
            mv8 mv8Var = this.Z1;
            if (G) {
                mv8Var.a(false, true);
                imageView.setContentDescription(uo6.M0(2131754925, str));
            } else {
                mv8Var.a(true, true);
                imageView.setContentDescription(uo6.M0(2131754926, str));
            }
            String C1 = qh7Var.C1(true);
            String A1 = qh7Var.A1(true);
            this.B1.setText(C1);
            this.E1.setText(A1);
            wp7 K1 = cq7.w1(this.a).K1();
            this.x1.setLoading(K1.c);
            K0(K1.b.contains(Long.valueOf(j2)));
            int P0 = (int) qh7Var.P0();
            this.w2 = P0;
            TextView textView = this.S1;
            if (textView != null) {
                textView.setText(P0 != 0 ? cn.h0(P0, false, false) : "-:--");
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
                arrayList2.add((qh7) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((qh7) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    qh7 qh7Var2 = (qh7) arrayList2.get(i5);
                    tz5 D02 = D0(qh7Var2);
                    if (D02 != null) {
                        if (D02.g != null) {
                            sz5 z6 = sz5.z();
                            z6.s.b(new wy5(z6, D02.g, (byte) 4));
                        } else {
                            mk4.I(this.a).Y(D02, qh7Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // h01
    public final boolean d0(View view) {
        d40 d40Var = this.a2;
        if (view != d40Var) {
            return false;
        }
        d40Var.layout(0, 0, d40Var.getMeasuredWidth(), d40Var.getMeasuredHeight());
        return true;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b50 b50Var;
        qh7 messageObject;
        b50 b50Var2;
        qh7 messageObject2;
        qh7 qh7Var;
        int i3 = v28.j2;
        int i4 = v28.h2;
        int i5 = v28.i2;
        i40 i40Var = this.q1;
        if (i == i3 || i == i5 || i == i4) {
            W0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = i40Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = i40Var.getChildAt(i6);
                    if ((childAt instanceof b50) && (messageObject = (b50Var = (b50) childAt).getMessageObject()) != null && (qh7.d5(messageObject.k) || messageObject.U3())) {
                        b50Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.x().y0 != null) {
                    if (MediaController.x().G()) {
                        O0();
                    } else if (this.z2 == 1 && this.A2 != -1.0f) {
                        o1 o1Var = this.G2;
                        cn.r(o1Var);
                        this.D2 = 0L;
                        o1Var.run();
                        this.A2 = -1.0f;
                    }
                }
            } else {
                if (((qh7) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = i40Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = i40Var.getChildAt(i7);
                    if ((childAt2 instanceof b50) && (messageObject2 = (b50Var2 = (b50) childAt2).getMessageObject()) != null && (qh7.d5(messageObject2.k) || messageObject2.U3())) {
                        b50Var2.b(false, true);
                    }
                }
            }
            sl2 sl2Var = this.G1;
            if (sl2Var != null) {
                sl2Var.a(hq.w());
                return;
            }
            return;
        }
        if (i == v28.g2) {
            qh7 qh7Var2 = MediaController.x().y0;
            if (qh7Var2 == null || !qh7Var2.U3()) {
                return;
            }
            S0(qh7Var2, false);
            return;
        }
        if (i == v28.S4) {
            R0(true);
            return;
        }
        int i8 = v28.M0;
        z40 z40Var = this.s1;
        if (i == i8) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            z40Var.f();
            return;
        }
        if (i == v28.N0) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            z40Var.f();
            if (xwa.K0) {
                i40Var.I0();
                int intValue = ((Integer) objArr[0]).intValue();
                bi6 bi6Var = this.r1;
                bi6Var.K0();
                int M0 = bi6Var.M0();
                if (M0 != -1) {
                    View m = bi6Var.m(M0);
                    bi6Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == v28.a2) {
            if (((String) objArr[0]).equals(this.t2)) {
                W0(false);
                this.i2 = true;
                return;
            }
            return;
        }
        if (i != v28.Z1) {
            if (i == v28.b4) {
                W0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.t2) || (qh7Var = MediaController.x().y0) == null) {
            return;
        }
        if (!this.i2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                r13 = MediaController.x().p0 ? mk4.I(this.a).v(this.t2, qh7Var.b0) : 1.0f;
                this.h2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            h8b h8bVar = this.g2;
            h8bVar.m.i = r13 * 1000.0f;
            h8bVar.h();
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        v28.f(this.a).n(this, v28.h2);
        v28.f(this.a).n(this, v28.i2);
        v28.f(this.a).n(this, v28.j2);
        v28.f(this.a).n(this, v28.g2);
        v28.f(this.a).n(this, v28.a2);
        v28.f(this.a).n(this, v28.Z1);
        v28.f(this.a).n(this, v28.M0);
        v28.f(this.a).n(this, v28.N0);
        v28.f(this.a).n(this, v28.b4);
        v28.e().n(this, v28.S4);
        gx3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
    }

    @Override // h01
    public final boolean e0(View view) {
        d40 d40Var = this.a2;
        if (view != d40Var) {
            return false;
        }
        yz0 yz0Var = this.c;
        d40Var.measure(View.MeasureSpec.makeMeasureSpec(yz0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(yz0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // ex3
    public final int getObserverTag() {
        return this.x2;
    }

    @Override // ex3
    public final void i(long j, long j2) {
        this.K1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // h01
    public final void l0() {
        super.l0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                A0();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && mr2.h(d7c.u0(d7c.b5, this.K0)) > 0.699999988079071d;
                if (z != this.E2) {
                    this.E2 = z;
                    cn.p3(this, z);
                }
            }
        } catch (Exception e3) {
            rk4.g(e3, true);
        }
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        p40 p40Var = this.l1;
        if (p40Var != null && p40Var.r0) {
            p40Var.t(true);
        } else if (this.a2.getTag() != null) {
            M0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // h01, android.app.Dialog
    public final void show() {
        super.show();
        R2 = this;
    }

    public final void updateColors() {
        t7 t7Var = this.N1;
        if (t7Var != null) {
            int u0 = d7c.u0(!B0(MediaController.x().u0, 1.0f) ? d7c.zi : d7c.r7, this.K0);
            k7b k7bVar = this.O1;
            if (k7bVar != null) {
                k7bVar.a.u(u0);
                Paint paint = k7bVar.b;
                if (paint != null) {
                    paint.setColor(u0);
                }
            }
            t7Var.setBackground(d7c.d0(u0 & 436207615, 1, cn.M(14.0f)));
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            h40 h40Var = this.I1;
            boolean z = h40Var != null && h40Var.b();
            int u02 = d7c.u0(d7c.y8, this.K0);
            int u03 = d7c.u0(d7c.z8, this.K0);
            int i = d7c.xi;
            c8Var.f(u02, u03, d7c.u0(i, this.K0), z);
            this.H1.setSelectorColor((h40Var == null || !h40Var.b()) ? d7c.u0(d7c.c6, this.K0) : d7c.q1(0.1f, d7c.u0(i, this.K0)));
        }
    }

    @Override // h01
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.Aj));
        hashSet.add(Integer.valueOf(d7c.Ej));
        hashSet.add(Integer.valueOf(d7c.Dj));
        hashSet.add(Integer.valueOf(d7c.Td));
        hashSet.add(Integer.valueOf(d7c.Ud));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.gd));
        hashSet.add(Integer.valueOf(d7c.fd));
        hashSet.add(Integer.valueOf(d7c.Ue));
        hashSet.add(Integer.valueOf(d7c.yc));
        hashSet.add(Integer.valueOf(d7c.Te));
    }

    public final d76 z0(d76 d76Var, qh7 qh7Var) {
        wp7 K1 = cq7.w1(this.a).K1();
        TLRPC.Document I0 = qh7Var.I0();
        long j = I0 != null ? I0.id : 0L;
        d76 M = d76Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, uo6.M0(2131753710, null), new wq1(d76Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, uo6.M0(2131753867, null), new w30(this, qh7Var, d76Var, b), !K1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, uo6.M0(2131753864, null), new w30(this, qh7Var, d76Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, uo6.M0(2131753868, null), new w30(this, qh7Var, d76Var, (byte) 2), false);
        M.k();
        M.p(12, cn.M(200.0f), uo6.M0(2131753869, null));
        return M;
    }

    @Override // ex3
    public final void G(boolean z) {
    }

    @Override // ex3
    public final void S(String str) {
    }

    @Override // ex3
    public final void n(long j, long j2) {
    }
}
