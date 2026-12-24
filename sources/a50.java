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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a50 extends i01 implements f38, gx3 {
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
    public final ul2 G1;
    public final o1 G2;
    public c8 H1;
    public l40 H2;
    public final h40 I1;
    public long I2;
    public final boolean J1;
    public float J2;
    public final th6 K1;
    public final n40 K2;
    public final s40 L1;
    public ValueAnimator L2;
    public final p5b M1;
    public int M2;
    public final t7 N1;
    public boolean N2;
    public final j8b O1;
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
    public final mw8 Z1;
    public final d40 a2;
    public final yg0 b2;
    public final t7 c2;
    public final t7 d2;
    public boolean e2;
    public final View[] f2;
    public final g9b g2;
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
    public kq7 o2;
    public boolean p1;
    public ArrayList p2;
    public final i40 q1;
    public fi7 q2;
    public final di6 r1;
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
    public final f81 x1;
    public final int x2;
    public final f81 y1;
    public final LaunchActivity y2;
    public final m76 z1;
    public int z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a50(Activity activity, final h8c h8cVar) {
        super(1, h8cVar, (Context) activity, true);
        int i;
        s6 s6Var;
        TLRPC.User a2;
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
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            i = fi7Var.K1;
            this.a = i;
        } else {
            i = hwc.w0;
            this.a = i;
        }
        this.y2 = (LaunchActivity) activity;
        this.x2 = ix3.q(i).k();
        j38.f(this.a).b(this, j38.h2);
        j38.f(this.a).b(this, j38.i2);
        j38.f(this.a).b(this, j38.j2);
        j38.f(this.a).b(this, j38.g2);
        j38.f(this.a).b(this, j38.a2);
        j38.f(this.a).b(this, j38.Z1);
        j38.f(this.a).b(this, j38.M0);
        j38.f(this.a).b(this, j38.N0);
        j38.f(this.a).b(this, j38.b4);
        j38.e().b(this, j38.S4);
        o40 o40Var = new o40(this, activity);
        this.b = o40Var;
        final byte b2 = 0;
        o40Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        p40 p40Var = new p40(this, activity, h8cVar, b2);
        this.l1 = p40Var;
        p40Var.setBackgroundColor(0);
        p40Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = l8c.xj;
        n9c.l(p40Var, 1, i3, h8cVar);
        n9c.l(p40Var, 3, l8c.wj, h8cVar);
        n9c.l(p40Var, 5, i3, h8cVar);
        n9c.l(p40Var, 6, l8c.yj, h8cVar);
        p40Var.setOccupyStatusBar(true);
        s6 y = p40Var.y();
        y.setLayoutParams(mgf.e(-1, -1, j38.D1));
        View view = new View(activity);
        this.k1 = view;
        n9c.h(l8c.b5, h8cVar, view);
        p40Var.addView(view, 0, mgf.e(-1, -1, j38.D1));
        view.setAlpha(0.0f);
        p40Var.setAlpha(0.0f);
        p40Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.m1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.n1 = view3;
        n9c.h(l8c.P5, h8cVar, view3);
        d40 d40Var = new d40(this, activity, (byte) 2);
        this.w1 = d40Var;
        q40 q40Var = new q40(this, activity);
        this.A1 = q40Var;
        d40Var.addView(q40Var, mgf.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        r40 r40Var = new r40(this, activity, activity, b2);
        this.B1 = r40Var;
        d40Var.addView(r40Var, mgf.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        r40 r40Var2 = new r40(this, activity, activity, b);
        this.E1 = r40Var2;
        d40Var.addView(r40Var2, mgf.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        s40 s40Var = new s40(this, activity, h8cVar);
        this.L1 = s40Var;
        s40Var.setLineWidth(4);
        s40Var.setDelegate(new n4a((Object) this, (byte) 7));
        s40Var.setReportChanges(true);
        d40Var.addView(s40Var, mgf.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        g9b g9bVar = new g9b(new tt4(0.0f));
        h9b h9bVar = new h9b();
        h9bVar.b(750.0f);
        h9bVar.a(1.0f);
        g9bVar.m = h9bVar;
        g9bVar.b(new a40(this, b2));
        this.g2 = g9bVar;
        th6 th6Var = new th6(activity);
        this.K1 = th6Var;
        th6Var.setVisibility(4);
        n9c.h(l8c.Cj, h8cVar, th6Var);
        th6Var.setProgressColor(l8c.u0(l8c.Ej, this.K0));
        d40Var.addView(th6Var, mgf.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        p5b p5bVar = new p5b(activity);
        this.M1 = p5bVar;
        p5bVar.setTextSize(12);
        p5bVar.l("0:00", false);
        int i4 = l8c.Bj;
        n9c.W(p5bVar, i4, h8cVar);
        p5bVar.setImportantForAccessibility(2);
        d40Var.addView(p5bVar, mgf.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.S1 = textView;
        textView.setTextSize(1, 12.0f);
        n9c.X(textView, i4, h8cVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        d40Var.addView(textView, mgf.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, l8c.u0(i4, this.K0), false, h8cVar);
        this.N1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-cn.M(224.0f));
        t7Var.setContentDescription(xo6.M0(2131754800, null));
        t7Var.setDelegate(new n30(this, b2));
        j8b j8bVar = new j8b();
        this.O1 = j8bVar;
        t7Var.setIcon(j8bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), h8cVar);
        this.P1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new o30(this, b2));
        c8VarArr[0] = t7Var.e(0, R.drawable.msg_speed_slow, xo6.M0(2131744716, null));
        c8VarArr[1] = t7Var.e(1, R.drawable.msg_speed_normal, xo6.M0(2131744717, null));
        c8VarArr[2] = t7Var.e(2, R.drawable.msg_speed_medium, xo6.M0(2131744718, null));
        c8VarArr[3] = t7Var.e(3, R.drawable.msg_speed_fast, xo6.M0(2131744720, null));
        c8VarArr[4] = t7Var.e(4, R.drawable.msg_speed_veryfast, xo6.M0(2131744714, null));
        c8VarArr[5] = t7Var.e(5, R.drawable.msg_speed_superfast, xo6.M0(2131744715, null));
        if (cn.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(cn.M(8.0f));
        t7Var.setAdditionalYOffset(-cn.M(400.0f));
        t7Var.setShowedFromBottom(true);
        d40Var.addView(t7Var, mgf.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new s(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new u0(this, h8cVar, b));
        R0(false);
        d40 d40Var2 = new d40(this, activity, b2);
        d40Var.addView(d40Var2, mgf.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, h8cVar);
        this.T1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-cn.M(166.0f));
        int i5 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i5, this.K0), 1, cn.M(18.0f));
        j9c M = n9c.M(i5);
        t7Var2.setBackground(d0);
        n9c.j(t7Var2, d0, null, M, h8cVar);
        d40Var2.addView(t7Var2, mgf.e(48, 48, 51));
        t7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: p30
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b3 = b2;
                a50 a50Var = this.b;
                switch (b3) {
                    case 0:
                        a50Var.U0();
                        a50Var.T1.U(null, null);
                        break;
                    default:
                        h40 h40Var = a50Var.I1;
                        fi7 fi7Var2 = MediaController.x().y0;
                        if (fi7Var2 != null) {
                            char c = 1;
                            g76 J = g76.J(a50Var.c, a50Var.K0, view4, true);
                            g76 z0 = a50Var.z0(J, fi7Var2);
                            byte b4 = 0;
                            if (!a50Var.E0()) {
                                J.l(R.drawable.msg_stories_save, xo6.M0(2131753870, null), new u30(J, z0, b4), !a50Var.r2);
                                if (!a50Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, xo6.M0(2131750505, null), new v30(a50Var, J, b4), !a50Var.r2);
                            J.l(R.drawable.msg_shareout, xo6.M0(2131745012, null), new v30(a50Var, J, c == true ? 1 : 0), !a50Var.r2);
                            J.l(R.drawable.msg_message, xo6.M0(2131744895, null), new v30(a50Var, J, (byte) 2), fi7Var2.i1() > 0);
                            if (a50Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                a50Var.H1 = c8Var;
                                c8Var.k(xo6.M0(2131743035, null), R.drawable.menu_video_chromecast, null);
                                a50Var.H1.setOnClickListener(new s(a50Var, J, (byte) 20));
                                cn.F2(h40Var);
                                a50Var.H1.addView(h40Var, 0, mgf.c(-1.0f, -1));
                                a50Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new v30(a50Var, J, (byte) 3), xo6.M0(2131746206, null), a50Var.E0(), true);
                            J.a0(cn.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.U1 = t7Var2.e(3, R.drawable.player_new_repeatone, xo6.M0(2131745832, null));
        this.V1 = t7Var2.e(4, R.drawable.player_new_repeatall, xo6.M0(2131745835, null));
        t7Var2.a(-1).getLayoutParams().height = cn.M(4.0f);
        this.W1 = t7Var2.e(2, R.drawable.player_new_shuffle, xo6.M0(2131744875, null));
        t7Var2.a(-1).getLayoutParams().height = cn.M(4.0f);
        this.X1 = t7Var2.e(1, R.drawable.player_new_order, xo6.M0(2131745585, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new n30(this, b));
        int i6 = l8c.Fj;
        int u0 = l8c.u0(i6, this.K0);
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
        l4a d02 = l8c.d0(l8c.u0(i5, this.K0), 1, cn.M(22.0f));
        j9c M2 = n9c.M(i5);
        f40Var.setBackground(d02);
        n9c.j(f40Var, d02, null, M2, h8cVar);
        d40Var2.addView(f40Var, mgf.e(48, 48, 51));
        f40Var.setContentDescription(xo6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Y1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        mw8 mw8Var = new mw8(28);
        this.Z1 = mw8Var;
        imageView.setImageDrawable(mw8Var);
        mw8Var.a(!MediaController.x().G(), false);
        n9c.s(imageView, i6, h8cVar, PorterDuff.Mode.MULTIPLY);
        l4a d03 = l8c.d0(l8c.u0(i5, this.K0), 1, cn.M(24.0f));
        j9c M3 = n9c.M(i5);
        imageView.setBackground(d03);
        n9c.j(imageView, d03, null, M3, h8cVar);
        d40Var2.addView(imageView, mgf.e(48, 48, 51));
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
        l4a d04 = l8c.d0(l8c.u0(i5, this.K0), 1, cn.M(22.0f));
        j9c M4 = n9c.M(i5);
        g40Var.setBackground(d04);
        n9c.j(g40Var, d04, null, M4, h8cVar);
        d40Var2.addView(g40Var, mgf.e(48, 48, 51));
        g40Var.setContentDescription(xo6.M0(2131747816, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, h8cVar);
        this.F1 = t7Var3;
        viewArr[4] = t7Var3;
        ul2 ul2Var = new ul2(activity, R.drawable.ic_ab_other, h8cVar);
        this.G1 = ul2Var;
        t7Var3.setIcon(ul2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-cn.M(197.0f));
        final byte b3 = 1;
        l4a d05 = l8c.d0(l8c.u0(i5, this.K0), 1, cn.M(18.0f));
        j9c M5 = n9c.M(i5);
        t7Var3.setBackground(d05);
        n9c.j(t7Var3, d05, null, M5, h8cVar);
        t7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: p30
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                a50 a50Var = this.b;
                switch (b32) {
                    case 0:
                        a50Var.U0();
                        a50Var.T1.U(null, null);
                        break;
                    default:
                        h40 h40Var = a50Var.I1;
                        fi7 fi7Var2 = MediaController.x().y0;
                        if (fi7Var2 != null) {
                            char c = 1;
                            g76 J = g76.J(a50Var.c, a50Var.K0, view4, true);
                            g76 z0 = a50Var.z0(J, fi7Var2);
                            byte b4 = 0;
                            if (!a50Var.E0()) {
                                J.l(R.drawable.msg_stories_save, xo6.M0(2131753870, null), new u30(J, z0, b4), !a50Var.r2);
                                if (!a50Var.r2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, xo6.M0(2131750505, null), new v30(a50Var, J, b4), !a50Var.r2);
                            J.l(R.drawable.msg_shareout, xo6.M0(2131745012, null), new v30(a50Var, J, c == true ? 1 : 0), !a50Var.r2);
                            J.l(R.drawable.msg_message, xo6.M0(2131744895, null), new v30(a50Var, J, (byte) 2), fi7Var2.i1() > 0);
                            if (a50Var.J1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                a50Var.H1 = c8Var;
                                c8Var.k(xo6.M0(2131743035, null), R.drawable.menu_video_chromecast, null);
                                a50Var.H1.setOnClickListener(new s(a50Var, J, (byte) 20));
                                cn.F2(h40Var);
                                a50Var.H1.addView(h40Var, 0, mgf.c(-1.0f, -1));
                                a50Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new v30(a50Var, J, (byte) 3), xo6.M0(2131746206, null), a50Var.E0(), true);
                            J.a0(cn.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        d40Var2.addView(t7Var3, mgf.e(48, 48, 51));
        h40 h40Var = new h40(this, activity, (byte) 0);
        this.I1 = h40Var;
        this.J1 = true;
        try {
            h40Var.setRouteSelector(ng1.c(activity).a());
        } catch (Exception e) {
            tk4.g(e, true);
            this.J1 = false;
        }
        this.I1.setVisibility(4);
        ul2 ul2Var2 = this.G1;
        if (ul2Var2 != null) {
            ul2Var2.a(hq.w());
        }
        this.F1.setShowedFromBottom(true);
        this.F1.setDelegate(new n30(this, (byte) 2));
        this.F1.setContentDescription(xo6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.t1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, mgf.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        n9c.s(imageView2, l8c.Q5, h8cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, mgf.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.u1 = textView2;
        int i8 = l8c.R5;
        n9c.X(textView2, i8, h8cVar);
        textView2.setGravity(17);
        textView2.setText(xo6.M0(2131747809, null));
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        linearLayout.addView(textView2, mgf.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.v1 = textView3;
        n9c.X(textView3, i8, h8cVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(cn.M(40.0f), 0, cn.M(40.0f), 0);
        linearLayout.addView(textView3, mgf.t(-2, -2, 17, 0, 6, 0, 0));
        i40 i40Var = new i40(this, activity);
        this.q1 = i40Var;
        i40Var.setClipToPadding(false);
        getContext();
        di6 di6Var = new di6(1, false);
        this.r1 = di6Var;
        i40Var.setLayoutManager(di6Var);
        i40Var.setHorizontalScrollBarEnabled(false);
        i40Var.setVerticalScrollBarEnabled(false);
        this.b.addView(i40Var, mgf.e(-1, -1, 51));
        z40 z40Var = new z40(this, activity);
        this.s1 = z40Var;
        i40Var.setAdapter(z40Var);
        n9c.l(i40Var, 21, l8c.u5, h8cVar);
        i40Var.setOnItemClickListener(new m5((byte) 1));
        i40Var.setOnItemLongClickListener(new n30(this, (byte) 3));
        i40Var.setOnScrollListener(new x(this, (byte) 6));
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.setRoundRadius(24);
        this.x1 = f81Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new pr2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xo6.M0(2131753878, null));
        f81Var.setText(spannableStringBuilder);
        f81Var.setOnClickListener(new View.OnClickListener(this) { // from class: c40
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                h8c h8cVar2 = h8cVar;
                a50 a50Var = this.b;
                switch (b5) {
                    case 0:
                        fi7 fi7Var2 = MediaController.x().y0;
                        if (fi7Var2 != null && a50Var.y2 != null) {
                            a50Var.H0(fi7Var2, true, new wd((byte) 10), false);
                            a50Var.K0(true);
                            ax2.v(null, 2131753866, new d61((FrameLayout) a50Var.b, h8cVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        fi7 fi7Var3 = MediaController.x().y0;
                        if (fi7Var3 != null && a50Var.y2 != null) {
                            a50Var.H0(fi7Var3, false, new wd((byte) 10), false);
                            a50Var.K0(false);
                            ax2.v(null, 2131753865, new d61((FrameLayout) a50Var.b, h8cVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(f81Var, mgf.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        f81 f81Var2 = new f81(h8cVar, activity, true);
        f81Var2.setRoundRadius(24);
        f81Var2.e();
        this.y1 = f81Var2;
        f81Var2.setText(xo6.M0(2131753871, null));
        f81Var2.setOnClickListener(new View.OnClickListener(this) { // from class: c40
            public final /* synthetic */ a50 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                h8c h8cVar2 = h8cVar;
                a50 a50Var = this.b;
                switch (b52) {
                    case 0:
                        fi7 fi7Var2 = MediaController.x().y0;
                        if (fi7Var2 != null && a50Var.y2 != null) {
                            a50Var.H0(fi7Var2, true, new wd((byte) 10), false);
                            a50Var.K0(true);
                            ax2.v(null, 2131753866, new d61((FrameLayout) a50Var.b, h8cVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        fi7 fi7Var3 = MediaController.x().y0;
                        if (fi7Var3 != null && a50Var.y2 != null) {
                            a50Var.H0(fi7Var3, false, new wd((byte) 10), false);
                            a50Var.K0(false);
                            ax2.v(null, 2131753865, new d61((FrameLayout) a50Var.b, h8cVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.w1.addView(f81Var2, mgf.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        kq7 kq7Var = MediaController.x().U0;
        this.o2 = kq7Var;
        boolean z = kq7Var != null;
        this.m2 = z;
        this.l1.q0 = z;
        this.n2 = E0();
        this.p2 = MediaController.x().V0;
        if (E0()) {
            s6Var = y;
            this.c2 = s6Var.a(8, R.drawable.msg_add);
        } else {
            s6Var = y;
        }
        t7 a = s6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new j40(this, (byte) 0);
        this.d2 = a;
        a.setContentDescription(xo6.M0(2131745395, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(xo6.M0(2131745395, null));
        int i9 = l8c.xj;
        n9c.X(searchField, i9, h8cVar);
        n9c.D(searchField, l8c.Bj, h8cVar);
        n9c.l(searchField, 30, i9, h8cVar);
        if (z) {
            i40Var.z1();
            o0(l8c.u0(l8c.U6, h8cVar));
            this.l1.setAlpha(1.0f);
            this.k1.setAlpha(0.0f);
            n40 n40Var = this.K2;
            p40 p40Var2 = this.l1;
            Float valueOf = Float.valueOf(0.0f);
            n40Var.getClass();
            n40Var.a(p40Var2, valueOf);
        }
        boolean z2 = this.p2.size() > 1;
        z40Var.h = z2;
        if (z2) {
            i40Var.setVisibility(0);
            i40Var.setTranslationY(0.0f);
        } else {
            i40Var.setVisibility(8);
            i40Var.setTranslationY(cn.q.y);
        }
        z40Var.f();
        this.l1.setTitle(xo6.M0(2131753905, null));
        kq7 kq7Var2 = this.o2;
        if (kq7Var2 != null) {
            long j = kq7Var2.b;
            long e2 = hwc.h(this.a).e();
            p40 p40Var3 = this.l1;
            if (j == e2) {
                p40Var3.setTitle(xo6.M0(2131746204, null));
            } else {
                p40Var3.setTitle(xo6.a0(null, null, 2131746205, km3.s(this.o2.b)));
            }
        } else if (fi7Var != null && MediaController.x().G0 == null) {
            long E0 = fi7.E0(fi7Var.k);
            boolean B = km3.B(E0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat b1 = pq7.v1(i10).b1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (b1 != null && (a2 = pq7.v1(this.a).a2(Long.valueOf(b1.user_id))) != null) {
                    this.l1.setTitle(j03.m(0, a2.first_name, a2.last_name));
                }
            } else if (E0 == hwc.h(i10).e()) {
                long W1 = fi7Var.W1();
                p40 p40Var4 = this.l1;
                if (W1 == 2666000) {
                    p40Var4.setTitle(xo6.M0(2131754205, null));
                } else {
                    p40Var4.setTitle(xo6.M0(2131745460, null));
                }
            } else {
                boolean D = km3.D(E0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User a22 = pq7.v1(i11).a2(Long.valueOf(E0));
                    if (a22 != null) {
                        this.l1.setTitle(j03.m(0, a22.first_name, a22.last_name));
                    }
                } else {
                    TLRPC.Chat N0 = pq7.v1(i11).N0(Long.valueOf(-E0));
                    if (N0 != null) {
                        this.l1.setTitle(N0.title);
                    }
                }
            }
        }
        if (E0()) {
            f81Var.setVisibility(8);
            f81Var2.setVisibility(8);
            m76 m76Var = new m76(new k40(this, (byte) 0));
            this.z1 = m76Var;
            m76Var.h(i40Var);
        }
        this.b.addView(this.w1, mgf.e(-1, ((E0() || this.r2) ? 0 : 52) + j38.I2, 83));
        this.b.addView(this.n1, new FrameLayout.LayoutParams(-1, cn.i1(), 83));
        ((FrameLayout.LayoutParams) this.w1.getLayoutParams()).height = cn.M(((E0() || this.r2) ? 0 : 52) + j38.I2);
        ((FrameLayout.LayoutParams) this.n1.getLayoutParams()).bottomMargin = cn.M(j38.I2 + ((E0() || this.r2) ? 0 : 52));
        this.b.addView(this.m1, mgf.c(3.0f, -1));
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
        d40Var3.addView(yg0Var, mgf.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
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

    public static xz5 D0(fi7 fi7Var) {
        TLRPC.Document I0 = fi7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? ok4.y(I0.thumbs, 360, false, null, false) : null;
        if (!(y instanceof TLRPC.TL_photoSize) && !(y instanceof TLRPC.TL_photoSizeProgressive)) {
            y = null;
        }
        if (y != null) {
            return xz5.c(y, I0);
        }
        String v0 = fi7Var.v0(true);
        if (v0 != null) {
            return xz5.g(v0);
        }
        return null;
    }

    @Override // i01
    public final boolean A() {
        return false;
    }

    public final void A0() {
        t7 t7Var = this.T1;
        int u0 = l8c.u0(((Integer) t7Var.getTag()).intValue(), this.K0);
        int u02 = l8c.u0(l8c.Fj, this.K0);
        int u03 = l8c.u0(l8c.c6, this.K0);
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
            l8c.G1(t7Var.getBackground(), u03, true);
            l8c.G1(t7Var2.getBackground(), u03, true);
        }
        this.N2 = true;
        this.K1.setProgressColor(l8c.u0(l8c.Ej, this.K0));
        U0();
        int i = l8c.A8;
        t7Var.I(l8c.u0(i, this.K0));
        int i2 = l8c.y8;
        t7Var2.O(l8c.u0(i2, this.K0), false);
        t7Var2.O(l8c.u0(i2, this.K0), true);
        t7Var2.I(l8c.u0(i, this.K0));
    }

    public final void C0(fi7 fi7Var) {
        ArrayList r;
        TLRPC.TL_document tL_document;
        int i = hwc.w0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.y2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle k = rl4.k(3, "onlySelect", "dialogsType", true);
        k.putBoolean("canSelectTopics", true);
        gq3 gq3Var = new gq3(k);
        if (fi7Var.i1() >= 0) {
            r = yz6.r(fi7Var);
            tL_document = null;
        } else {
            if (!(fi7Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) fi7Var.I0();
            r = null;
        }
        gq3Var.H2 = new ov((Object) this, (Object) r, (Object) tL_document, (Object) fi7Var, (byte) 1);
        launchActivity.u0(gq3Var);
        dismiss();
    }

    public final boolean E0() {
        kq7 kq7Var = this.o2;
        return kq7Var != null && kq7Var.b == hwc.h(this.a).e();
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var == null || (launchActivity = this.y2) == null) {
            return;
        }
        if (i == 1) {
            C0(fi7Var);
            return;
        }
        if (i == 2) {
            L0(fi7Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                G0(fi7Var);
                return;
            }
            if (i == 6) {
                bm2.Q().a0(MediaController.x().v());
                this.I1.performClick();
                return;
            } else {
                if (i == 7) {
                    H0(fi7Var, false, new r30(this, fi7Var, b), false);
                    return;
                }
                if (i == 8) {
                    cka ckaVar = new cka(getContext(), true, null, new t30(this, b), null);
                    ckaVar.b2 = true;
                    ckaVar.T1 = false;
                    ckaVar.i2.O(true);
                    ckaVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = hwc.w0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.P0(i3);
        }
        Bundle bundle = new Bundle();
        long E0 = fi7.E0(fi7Var.k);
        if (km3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (km3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-E0));
            if (N0 != null && N0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -N0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", fi7Var.i1());
        j38.f(this.a).k(j38.s, new Object[0]);
        launchActivity.v0(new yx1(bundle), false, false);
        dismiss();
    }

    public final void G0(fi7 fi7Var) {
        if (Build.VERSION.SDK_INT <= 28 || g41.b) {
            LaunchActivity launchActivity = this.y2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = ok4.D(fi7Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = fi7Var.W0();
        }
        String str = D;
        String str2 = fi7Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !ds1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            ok4.I(this.a);
            str2 = ok4.P(fi7Var.k, false, true).toString();
        }
        String str3 = fi7Var.I0() != null ? fi7Var.I0().mime_type : "";
        MediaController.b0(str2, this.y2, 3, str, str3, new t30(this, b));
    }

    public final void H0(fi7 fi7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = fi7Var.I0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_saveMusic, new x30(this, z2, fi7Var, z, runnable, j, I0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I0(boolean z) {
        fi7 fi7Var = MediaController.x().y0;
        boolean z2 = false;
        if (fi7Var != null) {
            if (z) {
                i40 i40Var = this.q1;
                int childCount = i40Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = i40Var.getChildAt(i);
                    if (!(childAt instanceof b50) || ((b50) childAt).getMessageObject() != fi7Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.p2.indexOf(fi7Var);
            if (this.n2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = yxa.K0;
                z2 = true;
                di6 di6Var = this.r1;
                if (z3) {
                    di6Var.m0(indexOf);
                    return true;
                }
                di6Var.m0(this.p2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void J0(c8 c8Var, boolean z) {
        if (z) {
            int i = l8c.Gj;
            c8Var.setTextColor(l8c.u0(i, this.K0));
            c8Var.setIconColor(l8c.u0(i, this.K0));
        } else {
            int i2 = l8c.y8;
            c8Var.setTextColor(l8c.u0(i2, this.K0));
            c8Var.setIconColor(l8c.u0(i2, this.K0));
        }
    }

    public final void K0(final boolean z) {
        boolean E0 = E0();
        f81 f81Var = this.y1;
        f81 f81Var2 = this.x1;
        if (E0 || this.r2) {
            f81Var2.setVisibility(8);
            f81Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        f81Var2.setVisibility(0);
        f81Var.setVisibility(0);
        ViewPropertyAnimator duration = f81Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        m93 m93Var = m93.h;
        duration.setInterpolator(m93Var).withEndAction(new Runnable(this) { // from class: s30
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
        f81Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(m93Var).withEndAction(new Runnable(this) { // from class: s30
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

    @Override // i01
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
    public final void L0(fi7 fi7Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(fi7Var.k.attachPath)) {
                file = new File(fi7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                ok4.I(this.a);
                file = ok4.P(fi7Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.y2);
                alertDialog$Builder.a.V = xo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                alertDialog$Builder.a.X = xo6.M0(2131746779, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(fi7Var.x1());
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
            this.y2.startActivityForResult(Intent.createChooser(intent, xo6.M0(2131745012, null)), 500);
        } catch (Exception e) {
            tk4.g(e, true);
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
            qca.d(new o30(this, b));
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

    public final void N0(b50 b50Var, fi7 fi7Var) {
        byte b = 1;
        g76 J = g76.J(this.c, this.K0, b50Var, true);
        byte b2 = 3;
        if (E0()) {
            J.l(R.drawable.msg_forward, xo6.M0(2131750505, null), new w30(this, J, fi7Var, b2), !this.r2);
            J.l(R.drawable.msg_shareout, xo6.M0(2131745012, null), new w30(this, J, fi7Var, (byte) 4), !this.r2);
            J.b(R.drawable.msg_delete, xo6.M0(2131751521, null), new w30(this, fi7Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, xo6.M0(2131753870, null), new u30(J, z0(J, fi7Var), b), !this.r2);
            if (!this.r2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, xo6.M0(2131750505, null), new w30(this, J, fi7Var, (byte) 6), !this.r2);
            J.l(R.drawable.msg_share, xo6.M0(2131745012, null), new w30(this, J, fi7Var, (byte) 7), !this.r2);
            J.l(R.drawable.msg_view_file, xo6.M0(2131744895, null), new r30(this, fi7Var, b), fi7Var.i1() > 0);
        }
        J.Y(xo6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    @Override // i01
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 0);
        int i = l8c.xj;
        arrayList.add(new p9c(this.l1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.Bj;
        arrayList.add(new p9c(this.l1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, (o9c) null, l8c.b5));
        arrayList.add(new p9c(this.K1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ej));
        int i3 = l8c.q7;
        t7 t7Var = this.N1;
        arrayList.add(new p9c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.r7));
        int i4 = l8c.Fj;
        t7 t7Var2 = this.T1;
        arrayList.add(new p9c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i4));
        arrayList.add(new p9c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.Gj));
        int i5 = l8c.y8;
        arrayList.add(new p9c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i5));
        int i6 = l8c.A8;
        arrayList.add(new p9c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i6));
        t7 t7Var3 = this.F1;
        arrayList.add(new p9c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i4));
        arrayList.add(new p9c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i5));
        arrayList.add(new p9c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, i6));
        f40 f40Var = this.C1;
        arrayList.add(new p9c(f40Var, new vj9[]{f40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new p9c(f40Var, new vj9[]{f40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new p9c(f40Var, new vj9[]{f40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = l8c.c6;
        arrayList.add(new p9c(this.C1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i7));
        arrayList.add(new p9c(this.Y1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i7));
        g40 g40Var = this.D1;
        arrayList.add(new p9c(g40Var, new vj9[]{g40Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new p9c(g40Var, new vj9[]{g40Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new p9c(g40Var, new vj9[]{g40Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new p9c(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i7));
        int i8 = l8c.R5;
        arrayList.add(new p9c(this.u1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i8));
        arrayList.add(new p9c(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i8));
        arrayList.add(new p9c(this.K1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        arrayList.add(new p9c(this.K1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
        r40 r40Var = this.B1;
        arrayList.add(new p9c(r40Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(r40Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        r40 r40Var2 = this.E1;
        arrayList.add(new p9c(r40Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(r40Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.rj));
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

    @Override // i01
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
        eo9 eo9Var = (eo9) i40Var.J(childAt);
        int top = childAt instanceof b50 ? childAt.getTop() : childAt.getBottom();
        int M = cn.M(7.0f);
        if (top < cn.M(7.0f) || eo9Var == null || eo9Var.b() != 0) {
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
                this.u2.setInterpolator(m93.h);
                this.u2.addListener(new m40(this, b));
                this.u2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i40Var.getLayoutParams();
            h = ds1.h(11.0f, layoutParams.topMargin - cn.m, top);
            if (this.s2 != h) {
                this.s2 = h;
                i40Var.setTopGlowOffset((h - layoutParams.topMargin) - cn.m);
                this.b.invalidate();
            }
            int M2 = cn.M(13.0f);
            min = this.u0 + ((int) (i40Var.getTranslationY() + ((this.s2 - this.u0) - M2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.u0) / (cn.M(4.0f) + M2)) : 1.0f;
            this.F2 = min;
            if (min <= 0.5f && or2.h(l8c.u0(l8c.b5, this.K0)) > 0.699999988079071d) {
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
            this.u2.setInterpolator(m93.h);
            this.u2.addListener(new m40(this, b2));
            this.u2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) i40Var.getLayoutParams();
        h = ds1.h(11.0f, layoutParams2.topMargin - cn.m, top);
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
                int i2 = l8c.y8;
                c8Var.d(l8c.u0(i2, this.K0), l8c.u0(i2, this.K0));
            } else {
                c8 c8Var2 = c8VarArr[i];
                int i3 = l8c.zi;
                c8Var2.d(l8c.u0(i3, this.K0), l8c.u0(i3, this.K0));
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
    public final void S0(fi7 fi7Var, boolean z) {
        boolean z2;
        float f;
        int i;
        s40 s40Var = this.L1;
        if (s40Var != null) {
            if (s40Var.x) {
                i = (int) (fi7Var.P0() * s40Var.getProgress());
            } else {
                if (this.A2 >= 0.0f) {
                    int i2 = this.z2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        s40Var.e(z, fi7Var.b0);
                    } else {
                        s40Var.e(z, this.A2);
                    }
                    f = 1.0f;
                    if (!this.i2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                            if (MediaController.x().p0) {
                                f = ok4.I(this.a).v(this.t2, fi7Var.b0);
                            }
                            this.h2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        g9b g9bVar = this.g2;
                        g9bVar.m.i = f * 1000.0f;
                        g9bVar.h();
                    }
                    if (z2) {
                        i = fi7Var.i0;
                    } else {
                        i = (int) (fi7Var.P0() * s40Var.getProgress());
                        fi7Var.i0 = i;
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
            s40Var.g(fi7Var);
        }
    }

    public final void T0() {
        int i = yxa.O0;
        t7 t7Var = this.T1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = l8c.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(l8c.u0(i2, this.K0));
                l8c.G1(t7Var.getBackground(), l8c.u0(i2, this.K0) & 436207615, true);
                t7Var.setContentDescription(xo6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (yxa.J0) {
            if (i == 0) {
                t7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                t7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!yxa.K0) {
            t7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            t7Var.setIcon(R.drawable.player_new_order);
        } else {
            t7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !yxa.J0 && !yxa.K0) {
            int i3 = l8c.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(l8c.u0(i3, this.K0));
            l8c.G1(t7Var.getBackground(), l8c.u0(l8c.c6, this.K0), true);
            t7Var.setContentDescription(xo6.M0(2131754781, null));
            return;
        }
        int i4 = l8c.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(l8c.u0(i4, this.K0));
        l8c.G1(t7Var.getBackground(), l8c.u0(i4, this.K0) & 436207615, true);
        if (i != 0) {
            t7Var.setContentDescription(xo6.M0(2131754782, null));
        } else if (yxa.J0) {
            t7Var.setContentDescription(xo6.M0(2131744875, null));
        } else {
            t7Var.setContentDescription(xo6.M0(2131745585, null));
        }
    }

    public final void U0() {
        J0(this.W1, yxa.J0);
        J0(this.X1, yxa.K0);
        J0(this.V1, yxa.O0 == 1);
        J0(this.U1, yxa.O0 == 2);
    }

    public final void V0() {
        int u0 = l8c.u0(this.m2 ? l8c.U6 : l8c.b5, this.K0);
        if (u0 != this.M2) {
            this.M2 = u0;
            o0(u0);
        }
        int u02 = l8c.u0(l8c.Fj, this.K0);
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
            s40Var.setOuterColor(l8c.u0(l8c.Ej, this.K0));
        }
        boolean z = false;
        t7 t7Var = this.N1;
        if (t7Var != null) {
            float f = MediaController.x().u0;
            int u03 = l8c.u0(!B0(f, 1.0f) ? l8c.zi : l8c.r7, this.K0);
            j8b j8bVar = this.O1;
            if (j8bVar != null) {
                j8bVar.a.u(u03);
                Paint paint = j8bVar.b;
                if (paint != null) {
                    paint.setColor(u03);
                }
            }
            l8c.G1(t7Var.getBackground(), u03 & 436207615, true);
            int i = 0;
            while (true) {
                c8[] c8VarArr = this.R1;
                if (i >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i] != null) {
                    int u04 = l8c.u0(B0(f, S2[i]) ? l8c.zi : l8c.y8, this.K0);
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
            int u05 = l8c.u0(l8c.y8, this.K0);
            int u06 = l8c.u0(l8c.z8, this.K0);
            int i2 = l8c.xi;
            c8Var.f(u05, u06, l8c.u0(i2, this.K0), z);
            this.H1.setSelectorColor((h40Var == null || !h40Var.b()) ? l8c.u0(l8c.c6, this.K0) : l8c.q1(0.1f, l8c.u0(i2, this.K0)));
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
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var == null) {
            if (!z) {
                this.q2 = null;
                return;
            }
        } else if (fi7Var.U3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = fi7Var == this.q2;
            this.q2 = fi7Var;
            long j = fi7Var.T;
            t7 t7Var = this.F1;
            if (j != 0 || fi7Var.i1() <= -2000000000) {
                t7Var.setVisibility(4);
            } else {
                t7Var.setVisibility(0);
            }
            long E0 = fi7.E0(fi7Var.k);
            long j2 = fi7Var.I0() != null ? fi7Var.I0().id : 0L;
            boolean z3 = (E0 < 0 && pq7.v1(this.a).H2(E0)) || pq7.v1(this.a).H2(fi7.E0(fi7Var.k)) || fi7Var.k.noforwards;
            if (z3 != this.r2) {
                this.r2 = z3;
                d40 d40Var = this.w1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d40Var.getLayoutParams();
                layoutParams.height = cn.M(((z3 || E0()) ? 0 : 52) + j38.I2);
                d40Var.setLayoutParams(layoutParams);
                View view = this.n1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = cn.M(j38.I2 + ((E0() || z3) ? 0 : 52));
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
            String str2 = fi7Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(fi7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                ok4.I(this.a);
                file = ok4.P(fi7Var.k, false, true);
            }
            Object[] objArr2 = yxa.v0 && ((int) fi7.E0(fi7Var.k)) != 0 && fi7Var.U3();
            boolean exists = file.exists();
            ImageView imageView2 = this.Y1;
            s40 s40Var = this.L1;
            th6 th6Var = this.K1;
            if (exists || objArr2 == true) {
                ix3.q(this.a).v(this);
                th6Var.setVisibility(4);
                s40Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String W0 = fi7Var.W0();
                ix3.q(this.a).a(W0, null, this);
                Float s = wz5.z().s(W0);
                th6Var.a(false, s != null ? s.floatValue() : 0.0f);
                th6Var.setVisibility(0);
                s40Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            S0(fi7Var, !z2);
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
                ofFloat.setInterpolator(m93.g);
                ofFloat.addUpdateListener(new v40(objArr == true ? 1 : 0, yg0Var4, A));
                if (A) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yg0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(m93.i);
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
                this.t2 = ok4.t(null, fi7Var.I0());
                this.i2 = false;
                String v0 = fi7Var.v0(false);
                xz5 D0 = D0(fi7Var);
                if (TextUtils.isEmpty(v0)) {
                    yg0Var = yg0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (D0 != null) {
                        yg0Var.h(1, 0L, null, D0, fi7Var, null, null, null);
                    } else {
                        str = null;
                        yg0Var.setImageDrawable(null);
                        yg0Var.invalidate();
                    }
                } else {
                    xz5 g = xz5.g(v0);
                    yg0Var = yg0Var2;
                    imageView = imageView2;
                    i = 8;
                    yg0Var.h(1, 0L, g, D0, fi7Var, null, null, null);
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
            mw8 mw8Var = this.Z1;
            if (G) {
                mw8Var.a(false, true);
                imageView.setContentDescription(xo6.M0(2131754925, str));
            } else {
                mw8Var.a(true, true);
                imageView.setContentDescription(xo6.M0(2131754926, str));
            }
            String C1 = fi7Var.C1(true);
            String A1 = fi7Var.A1(true);
            this.B1.setText(C1);
            this.E1.setText(A1);
            jq7 J1 = pq7.v1(this.a).J1();
            this.x1.setLoading(J1.c);
            K0(J1.b.contains(Long.valueOf(j2)));
            int P0 = (int) fi7Var.P0();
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
                arrayList2.add((fi7) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((fi7) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    fi7 fi7Var2 = (fi7) arrayList2.get(i5);
                    xz5 D02 = D0(fi7Var2);
                    if (D02 != null) {
                        if (D02.g != null) {
                            wz5 z6 = wz5.z();
                            z6.s.b(new az5(z6, D02.g, (byte) 4));
                        } else {
                            ok4.I(this.a).Y(D02, fi7Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // i01
    public final boolean d0(View view) {
        d40 d40Var = this.a2;
        if (view != d40Var) {
            return false;
        }
        d40Var.layout(0, 0, d40Var.getMeasuredWidth(), d40Var.getMeasuredHeight());
        return true;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b50 b50Var;
        fi7 messageObject;
        b50 b50Var2;
        fi7 messageObject2;
        fi7 fi7Var;
        int i3 = j38.j2;
        int i4 = j38.h2;
        int i5 = j38.i2;
        i40 i40Var = this.q1;
        if (i == i3 || i == i5 || i == i4) {
            W0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = i40Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = i40Var.getChildAt(i6);
                    if ((childAt instanceof b50) && (messageObject = (b50Var = (b50) childAt).getMessageObject()) != null && (fi7.d5(messageObject.k) || messageObject.U3())) {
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
                if (((fi7) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = i40Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = i40Var.getChildAt(i7);
                    if ((childAt2 instanceof b50) && (messageObject2 = (b50Var2 = (b50) childAt2).getMessageObject()) != null && (fi7.d5(messageObject2.k) || messageObject2.U3())) {
                        b50Var2.b(false, true);
                    }
                }
            }
            ul2 ul2Var = this.G1;
            if (ul2Var != null) {
                ul2Var.a(hq.w());
                return;
            }
            return;
        }
        if (i == j38.g2) {
            fi7 fi7Var2 = MediaController.x().y0;
            if (fi7Var2 == null || !fi7Var2.U3()) {
                return;
            }
            S0(fi7Var2, false);
            return;
        }
        if (i == j38.S4) {
            R0(true);
            return;
        }
        int i8 = j38.M0;
        z40 z40Var = this.s1;
        if (i == i8) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            z40Var.f();
            return;
        }
        if (i == j38.N0) {
            this.o2 = MediaController.x().U0;
            this.p2 = MediaController.x().V0;
            z40Var.f();
            if (yxa.K0) {
                i40Var.I0();
                int intValue = ((Integer) objArr[0]).intValue();
                di6 di6Var = this.r1;
                di6Var.K0();
                int M0 = di6Var.M0();
                if (M0 != -1) {
                    View m = di6Var.m(M0);
                    di6Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == j38.a2) {
            if (((String) objArr[0]).equals(this.t2)) {
                W0(false);
                this.i2 = true;
                return;
            }
            return;
        }
        if (i != j38.Z1) {
            if (i == j38.b4) {
                W0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.t2) || (fi7Var = MediaController.x().y0) == null) {
            return;
        }
        if (!this.i2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.h2) >= 500) {
                r13 = MediaController.x().p0 ? ok4.I(this.a).v(this.t2, fi7Var.b0) : 1.0f;
                this.h2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            g9b g9bVar = this.g2;
            g9bVar.m.i = r13 * 1000.0f;
            g9bVar.h();
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        j38.f(this.a).n(this, j38.h2);
        j38.f(this.a).n(this, j38.i2);
        j38.f(this.a).n(this, j38.j2);
        j38.f(this.a).n(this, j38.g2);
        j38.f(this.a).n(this, j38.a2);
        j38.f(this.a).n(this, j38.Z1);
        j38.f(this.a).n(this, j38.M0);
        j38.f(this.a).n(this, j38.N0);
        j38.f(this.a).n(this, j38.b4);
        j38.e().n(this, j38.S4);
        ix3.q(this.a).v(this);
        if (R2 == this) {
            R2 = null;
        }
    }

    @Override // i01
    public final boolean e0(View view) {
        d40 d40Var = this.a2;
        if (view != d40Var) {
            return false;
        }
        zz0 zz0Var = this.c;
        d40Var.measure(View.MeasureSpec.makeMeasureSpec(zz0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(zz0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // gx3
    public final int getObserverTag() {
        return this.x2;
    }

    @Override // gx3
    public final void i(long j, long j2) {
        this.K1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // i01
    public final void l0() {
        super.l0();
        try {
            if (this.d2 != null && this.T1 != null && this.F1 != null && this.K1 != null) {
                A0();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        try {
            float f = this.F2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && or2.h(l8c.u0(l8c.b5, this.K0)) > 0.699999988079071d;
                if (z != this.E2) {
                    this.E2 = z;
                    cn.p3(this, z);
                }
            }
        } catch (Exception e3) {
            tk4.g(e3, true);
        }
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        p40 p40Var = this.l1;
        if (p40Var != null && p40Var.r0) {
            p40Var.s(true);
        } else if (this.a2.getTag() != null) {
            M0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        R2 = this;
    }

    public final void updateColors() {
        t7 t7Var = this.N1;
        if (t7Var != null) {
            int u0 = l8c.u0(!B0(MediaController.x().u0, 1.0f) ? l8c.zi : l8c.r7, this.K0);
            j8b j8bVar = this.O1;
            if (j8bVar != null) {
                j8bVar.a.u(u0);
                Paint paint = j8bVar.b;
                if (paint != null) {
                    paint.setColor(u0);
                }
            }
            t7Var.setBackground(l8c.d0(u0 & 436207615, 1, cn.M(14.0f)));
        }
        c8 c8Var = this.H1;
        if (c8Var != null) {
            h40 h40Var = this.I1;
            boolean z = h40Var != null && h40Var.b();
            int u02 = l8c.u0(l8c.y8, this.K0);
            int u03 = l8c.u0(l8c.z8, this.K0);
            int i = l8c.xi;
            c8Var.f(u02, u03, l8c.u0(i, this.K0), z);
            this.H1.setSelectorColor((h40Var == null || !h40Var.b()) ? l8c.u0(l8c.c6, this.K0) : l8c.q1(0.1f, l8c.u0(i, this.K0)));
        }
    }

    @Override // i01
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.Aj));
        hashSet.add(Integer.valueOf(l8c.Ej));
        hashSet.add(Integer.valueOf(l8c.Dj));
        hashSet.add(Integer.valueOf(l8c.Td));
        hashSet.add(Integer.valueOf(l8c.Ud));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.gd));
        hashSet.add(Integer.valueOf(l8c.fd));
        hashSet.add(Integer.valueOf(l8c.Ue));
        hashSet.add(Integer.valueOf(l8c.yc));
        hashSet.add(Integer.valueOf(l8c.Te));
    }

    public final g76 z0(g76 g76Var, fi7 fi7Var) {
        jq7 J1 = pq7.v1(this.a).J1();
        TLRPC.Document I0 = fi7Var.I0();
        long j = I0 != null ? I0.id : 0L;
        g76 M = g76Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, xo6.M0(2131753710, null), new yq1(g76Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, xo6.M0(2131753867, null), new w30(this, fi7Var, g76Var, b), !J1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, xo6.M0(2131753864, null), new w30(this, fi7Var, g76Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, xo6.M0(2131753868, null), new w30(this, fi7Var, g76Var, (byte) 2), false);
        M.k();
        M.p(12, cn.M(200.0f), xo6.M0(2131753869, null));
        return M;
    }

    @Override // gx3
    public final void G(boolean z) {
    }

    @Override // gx3
    public final void S(String str) {
    }

    @Override // gx3
    public final void n(long j, long j2) {
    }
}
