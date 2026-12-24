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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p30 extends ry0 implements tw7, mt3 {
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
    public final sb6 H1;
    public final c30 H2;
    public final h30 I1;
    public ValueAnimator I2;
    public final xxa J1;
    public int J2;
    public final t7 K1;
    public boolean K2;
    public final p0b L1;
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
    public final zp8 W1;
    public final s20 X1;
    public final mf0 Y1;
    public final t7 Z1;
    public final t7 a2;
    public boolean b2;
    public final View[] c2;
    public final l1b d2;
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
    public kk7 l2;
    public boolean m1;
    public ArrayList m2;
    public final x20 n1;
    public fc7 n2;
    public final cc6 o1;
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
    public final l61 u1;
    public final int u2;
    public final l61 v1;
    public final LaunchActivity v2;
    public final m16 w1;
    public int w2;
    public final f30 x1;
    public float x2;
    public final g30 y1;
    public int y2;
    public final u20 z1;
    public long z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p30(Activity activity, final k0c k0cVar) {
        super(1, k0cVar, (Context) activity, true);
        int i;
        s6 s6Var;
        TLRPC.User Z1;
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
        F();
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            i = fc7Var.K1;
            this.a = i;
        } else {
            i = znc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = ot3.q(i).k();
        xw7.f(this.a).b(this, xw7.h2);
        xw7.f(this.a).b(this, xw7.i2);
        xw7.f(this.a).b(this, xw7.j2);
        xw7.f(this.a).b(this, xw7.g2);
        xw7.f(this.a).b(this, xw7.a2);
        xw7.f(this.a).b(this, xw7.Z1);
        xw7.f(this.a).b(this, xw7.M0);
        xw7.f(this.a).b(this, xw7.N0);
        xw7.f(this.a).b(this, xw7.b4);
        xw7.e().b(this, xw7.R4);
        d30 d30Var = new d30(this, activity);
        this.b = d30Var;
        final byte b2 = 0;
        d30Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        e30 e30Var = new e30(this, activity, k0cVar, b2);
        this.i1 = e30Var;
        e30Var.setBackgroundColor(0);
        e30Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = p0c.xj;
        r1c.l(e30Var, 1, i3, k0cVar);
        r1c.l(e30Var, 3, p0c.wj, k0cVar);
        r1c.l(e30Var, 5, i3, k0cVar);
        r1c.l(e30Var, 6, p0c.yj, k0cVar);
        e30Var.setOccupyStatusBar(true);
        s6 w = e30Var.w();
        w.setLayoutParams(o6f.e(-1, -1, xw7.D1));
        View view = new View(activity);
        this.h1 = view;
        r1c.h(p0c.b5, k0cVar, view);
        e30Var.addView(view, 0, o6f.e(-1, -1, xw7.D1));
        view.setAlpha(0.0f);
        e30Var.setAlpha(0.0f);
        e30Var.setActionBarMenuOnItemClick(new u8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.k1 = view3;
        r1c.h(p0c.P5, k0cVar, view3);
        s20 s20Var = new s20(this, activity, (byte) 2);
        this.t1 = s20Var;
        f30 f30Var = new f30(this, activity);
        this.x1 = f30Var;
        s20Var.addView(f30Var, o6f.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        g30 g30Var = new g30(this, activity, activity, b2);
        this.y1 = g30Var;
        s20Var.addView(g30Var, o6f.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        g30 g30Var2 = new g30(this, activity, activity, b);
        this.B1 = g30Var2;
        s20Var.addView(g30Var2, o6f.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        h30 h30Var = new h30(this, activity, k0cVar);
        this.I1 = h30Var;
        h30Var.setLineWidth(4);
        h30Var.setDelegate(new vx9((Object) this, (byte) 8));
        h30Var.setReportChanges(true);
        s20Var.addView(h30Var, o6f.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        l1b l1bVar = new l1b(new to4(0.0f));
        m1b m1bVar = new m1b();
        m1bVar.b(750.0f);
        m1bVar.a(1.0f);
        l1bVar.m = m1bVar;
        l1bVar.b(new p20(this, b2));
        this.d2 = l1bVar;
        sb6 sb6Var = new sb6(activity);
        this.H1 = sb6Var;
        sb6Var.setVisibility(4);
        r1c.h(p0c.Cj, k0cVar, sb6Var);
        sb6Var.setProgressColor(p0c.u0(p0c.Ej, this.H0));
        s20Var.addView(sb6Var, o6f.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        xxa xxaVar = new xxa(activity);
        this.J1 = xxaVar;
        xxaVar.setTextSize(12);
        xxaVar.l("0:00", false);
        int i4 = p0c.Bj;
        r1c.W(xxaVar, i4, k0cVar);
        xxaVar.setImportantForAccessibility(2);
        s20Var.addView(xxaVar, o6f.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        r1c.X(textView, i4, k0cVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        s20Var.addView(textView, o6f.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        t7 t7Var = new t7(activity, null, 0, p0c.u0(i4, this.H0), false, k0cVar);
        this.K1 = t7Var;
        t7Var.setLongClickEnabled(false);
        t7Var.setShowSubmenuByMove(false);
        t7Var.setAdditionalYOffset(-bm.M(224.0f));
        t7Var.setContentDescription(wi6.M0(2131754800, null));
        t7Var.setDelegate(new c20(this, b2));
        p0b p0bVar = new p0b();
        this.L1 = p0bVar;
        t7Var.setIcon(p0bVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        x7 x7Var = new x7(getContext(), k0cVar);
        this.M1 = x7Var;
        x7Var.setRoundRadiusDp(6.0f);
        x7Var.setDrawShadow(true);
        x7Var.setOnValueChange(new d20(this, b2));
        c8VarArr[0] = t7Var.e(0, R.drawable.msg_speed_slow, wi6.M0(2131744747, null));
        c8VarArr[1] = t7Var.e(1, R.drawable.msg_speed_normal, wi6.M0(2131744748, null));
        c8VarArr[2] = t7Var.e(2, R.drawable.msg_speed_medium, wi6.M0(2131744749, null));
        c8VarArr[3] = t7Var.e(3, R.drawable.msg_speed_fast, wi6.M0(2131744751, null));
        c8VarArr[4] = t7Var.e(4, R.drawable.msg_speed_veryfast, wi6.M0(2131744745, null));
        c8VarArr[5] = t7Var.e(5, R.drawable.msg_speed_superfast, wi6.M0(2131744746, null));
        if (bm.p >= 3.0f) {
            t7Var.setPadding(0, 1, 0, 0);
        }
        t7Var.setAdditionalXOffset(bm.M(8.0f));
        t7Var.setAdditionalYOffset(-bm.M(400.0f));
        t7Var.setShowedFromBottom(true);
        s20Var.addView(t7Var, o6f.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        t7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        t7Var.setOnLongClickListener(new v0(this, k0cVar, b));
        R0(false);
        s20 s20Var2 = new s20(this, activity, b2);
        s20Var.addView(s20Var2, o6f.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        t7 t7Var2 = new t7(activity, null, 0, 0, false, k0cVar);
        this.Q1 = t7Var2;
        viewArr[0] = t7Var2;
        t7Var2.setLongClickEnabled(false);
        t7Var2.setShowSubmenuByMove(false);
        t7Var2.setAdditionalYOffset(-bm.M(166.0f));
        int i5 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i5, this.H0), 1, bm.M(18.0f));
        n1c M = r1c.M(i5);
        t7Var2.setBackground(d0);
        r1c.j(t7Var2, d0, null, M, k0cVar);
        s20Var2.addView(t7Var2, o6f.e(48, 48, 51));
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
                        p30Var.U0();
                        p30Var.Q1.U(null, null);
                        break;
                    default:
                        w20 w20Var = p30Var.F1;
                        fc7 fc7Var2 = MediaController.y().v0;
                        if (fc7Var2 != null) {
                            char c = 1;
                            g16 J = g16.J(p30Var.c, p30Var.H0, view4, true);
                            g16 z0 = p30Var.z0(J, fc7Var2);
                            byte b4 = 0;
                            if (!p30Var.E0()) {
                                J.l(R.drawable.msg_stories_save, wi6.M0(2131753902, null), new j20(J, z0, b4), !p30Var.o2);
                                if (!p30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, wi6.M0(2131750538, null), new k20(p30Var, J, b4), !p30Var.o2);
                            J.l(R.drawable.msg_shareout, wi6.M0(2131745043, null), new k20(p30Var, J, c == true ? 1 : 0), !p30Var.o2);
                            J.l(R.drawable.msg_message, wi6.M0(2131744926, null), new k20(p30Var, J, (byte) 2), fc7Var2.i1() > 0);
                            if (p30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                p30Var.E1 = c8Var;
                                c8Var.k(wi6.M0(2131743066, null), R.drawable.menu_video_chromecast, null);
                                p30Var.E1.setOnClickListener(new t(p30Var, J, (byte) 20));
                                bm.F2(w20Var);
                                p30Var.E1.addView(w20Var, 0, o6f.c(-1.0f, -1));
                                p30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new k20(p30Var, J, (byte) 3), wi6.M0(2131746237, null), p30Var.E0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.R1 = t7Var2.e(3, R.drawable.player_new_repeatone, wi6.M0(2131745863, null));
        this.S1 = t7Var2.e(4, R.drawable.player_new_repeatall, wi6.M0(2131745866, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.T1 = t7Var2.e(2, R.drawable.player_new_shuffle, wi6.M0(2131744906, null));
        t7Var2.a(-1).getLayoutParams().height = bm.M(4.0f);
        this.U1 = t7Var2.e(1, R.drawable.player_new_order, wi6.M0(2131745616, null));
        t7Var2.setShowedFromBottom(true);
        t7Var2.setDelegate(new c20(this, b));
        int i6 = p0c.Fj;
        int u0 = p0c.u0(i6, this.H0);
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
        tx9 d02 = p0c.d0(p0c.u0(i5, this.H0), 1, bm.M(22.0f));
        n1c M2 = r1c.M(i5);
        u20Var.setBackground(d02);
        r1c.j(u20Var, d02, null, M2, k0cVar);
        s20Var2.addView(u20Var, o6f.e(48, 48, 51));
        u20Var.setContentDescription(wi6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        zp8 zp8Var = new zp8(28);
        this.W1 = zp8Var;
        imageView.setImageDrawable(zp8Var);
        zp8Var.a(!MediaController.y().G(), false);
        r1c.s(imageView, i6, k0cVar, PorterDuff.Mode.MULTIPLY);
        tx9 d03 = p0c.d0(p0c.u0(i5, this.H0), 1, bm.M(24.0f));
        n1c M3 = r1c.M(i5);
        imageView.setBackground(d03);
        r1c.j(imageView, d03, null, M3, k0cVar);
        s20Var2.addView(imageView, o6f.e(48, 48, 51));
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
        tx9 d04 = p0c.d0(p0c.u0(i5, this.H0), 1, bm.M(22.0f));
        n1c M4 = r1c.M(i5);
        v20Var.setBackground(d04);
        r1c.j(v20Var, d04, null, M4, k0cVar);
        s20Var2.addView(v20Var, o6f.e(48, 48, 51));
        v20Var.setContentDescription(wi6.M0(2131747847, null));
        t7 t7Var3 = new t7(activity, null, 0, u0, false, k0cVar);
        this.C1 = t7Var3;
        viewArr[4] = t7Var3;
        oj2 oj2Var = new oj2(activity, R.drawable.ic_ab_other, k0cVar);
        this.D1 = oj2Var;
        t7Var3.setIcon(oj2Var);
        t7Var3.setLongClickEnabled(false);
        t7Var3.setAdditionalYOffset(-bm.M(197.0f));
        final byte b3 = 1;
        tx9 d05 = p0c.d0(p0c.u0(i5, this.H0), 1, bm.M(18.0f));
        n1c M5 = r1c.M(i5);
        t7Var3.setBackground(d05);
        r1c.j(t7Var3, d05, null, M5, k0cVar);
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
                        p30Var.U0();
                        p30Var.Q1.U(null, null);
                        break;
                    default:
                        w20 w20Var = p30Var.F1;
                        fc7 fc7Var2 = MediaController.y().v0;
                        if (fc7Var2 != null) {
                            char c = 1;
                            g16 J = g16.J(p30Var.c, p30Var.H0, view4, true);
                            g16 z0 = p30Var.z0(J, fc7Var2);
                            byte b4 = 0;
                            if (!p30Var.E0()) {
                                J.l(R.drawable.msg_stories_save, wi6.M0(2131753902, null), new j20(J, z0, b4), !p30Var.o2);
                                if (!p30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, wi6.M0(2131750538, null), new k20(p30Var, J, b4), !p30Var.o2);
                            J.l(R.drawable.msg_shareout, wi6.M0(2131745043, null), new k20(p30Var, J, c == true ? 1 : 0), !p30Var.o2);
                            J.l(R.drawable.msg_message, wi6.M0(2131744926, null), new k20(p30Var, J, (byte) 2), fc7Var2.i1() > 0);
                            if (p30Var.G1) {
                                c8 c8Var = new c8(0, J.d, J.e, false, false);
                                J.c(c8Var);
                                p30Var.E1 = c8Var;
                                c8Var.k(wi6.M0(2131743066, null), R.drawable.menu_video_chromecast, null);
                                p30Var.E1.setOnClickListener(new t(p30Var, J, (byte) 20));
                                bm.F2(w20Var);
                                p30Var.E1.addView(w20Var, 0, o6f.c(-1.0f, -1));
                                p30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new k20(p30Var, J, (byte) 3), wi6.M0(2131746237, null), p30Var.E0(), true);
                            J.a0(bm.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        s20Var2.addView(t7Var3, o6f.e(48, 48, 51));
        w20 w20Var = new w20(this, activity, (byte) 0);
        this.F1 = w20Var;
        this.G1 = true;
        try {
            w20Var.setRouteSelector(se1.c(activity).a());
        } catch (Exception e) {
            zf4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        oj2 oj2Var2 = this.D1;
        if (oj2Var2 != null) {
            oj2Var2.a(gp.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new c20(this, (byte) 2));
        this.C1.setContentDescription(wi6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, o6f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new s8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        r1c.s(imageView2, p0c.Q5, k0cVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, o6f.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i7 = p0c.R5;
        r1c.X(textView2, i7, k0cVar);
        textView2.setGravity(17);
        textView2.setText(wi6.M0(2131747840, null));
        textView2.setTypeface(bm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView2, o6f.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        r1c.X(textView3, i7, k0cVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(bm.M(40.0f), 0, bm.M(40.0f), 0);
        linearLayout.addView(textView3, o6f.t(-2, -2, 17, 0, 6, 0, 0));
        x20 x20Var = new x20(this, activity);
        this.n1 = x20Var;
        x20Var.setClipToPadding(false);
        getContext();
        cc6 cc6Var = new cc6(1, false);
        this.o1 = cc6Var;
        x20Var.setLayoutManager(cc6Var);
        x20Var.setHorizontalScrollBarEnabled(false);
        x20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(x20Var, o6f.e(-1, -1, 51));
        o30 o30Var = new o30(this, activity);
        this.p1 = o30Var;
        x20Var.setAdapter(o30Var);
        r1c.l(x20Var, 21, p0c.u5, k0cVar);
        x20Var.setOnItemClickListener(new m5((byte) 1));
        x20Var.setOnItemLongClickListener(new c20(this, (byte) 3));
        x20Var.setOnScrollListener(new y(this, (byte) 5));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        this.u1 = l61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new gp2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) wi6.M0(2131753910, null));
        l61Var.setText(spannableStringBuilder);
        l61Var.setOnClickListener(new View.OnClickListener(this) { // from class: r20
            public final /* synthetic */ p30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                k0c k0cVar2 = k0cVar;
                p30 p30Var = this.b;
                switch (b5) {
                    case 0:
                        fc7 fc7Var2 = MediaController.y().v0;
                        if (fc7Var2 != null && p30Var.v2 != null) {
                            p30Var.H0(fc7Var2, true, new vc((byte) 10), false);
                            p30Var.K0(true);
                            xu2.u(null, 2131753898, new j41((FrameLayout) p30Var.b, k0cVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        fc7 fc7Var3 = MediaController.y().v0;
                        if (fc7Var3 != null && p30Var.v2 != null) {
                            p30Var.H0(fc7Var3, false, new vc((byte) 10), false);
                            p30Var.K0(false);
                            xu2.u(null, 2131753897, new j41((FrameLayout) p30Var.b, k0cVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(l61Var, o6f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        l61 l61Var2 = new l61(k0cVar, activity, true);
        l61Var2.setRoundRadius(24);
        l61Var2.e();
        this.v1 = l61Var2;
        l61Var2.setText(wi6.M0(2131753903, null));
        l61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: r20
            public final /* synthetic */ p30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                k0c k0cVar2 = k0cVar;
                p30 p30Var = this.b;
                switch (b52) {
                    case 0:
                        fc7 fc7Var2 = MediaController.y().v0;
                        if (fc7Var2 != null && p30Var.v2 != null) {
                            p30Var.H0(fc7Var2, true, new vc((byte) 10), false);
                            p30Var.K0(true);
                            xu2.u(null, 2131753898, new j41((FrameLayout) p30Var.b, k0cVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        fc7 fc7Var3 = MediaController.y().v0;
                        if (fc7Var3 != null && p30Var.v2 != null) {
                            p30Var.H0(fc7Var3, false, new vc((byte) 10), false);
                            p30Var.K0(false);
                            xu2.u(null, 2131753897, new j41((FrameLayout) p30Var.b, k0cVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(l61Var2, o6f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        kk7 kk7Var = MediaController.y().R0;
        this.l2 = kk7Var;
        boolean z = kk7Var != null;
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = E0();
        this.m2 = MediaController.y().S0;
        if (E0()) {
            s6Var = w;
            this.Z1 = s6Var.a(8, R.drawable.msg_add);
        } else {
            s6Var = w;
        }
        t7 a = s6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(wi6.M0(2131745426, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(wi6.M0(2131745426, null));
        int i8 = p0c.xj;
        r1c.X(searchField, i8, k0cVar);
        r1c.D(searchField, p0c.Bj, k0cVar);
        r1c.l(searchField, 30, i8, k0cVar);
        if (z) {
            x20Var.z1();
            p0(p0c.u0(p0c.U6, k0cVar));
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
        this.i1.setTitle(wi6.M0(2131753937, null));
        kk7 kk7Var2 = this.l2;
        if (kk7Var2 != null) {
            long j = kk7Var2.b;
            long e2 = znc.h(this.a).e();
            e30 e30Var3 = this.i1;
            if (j == e2) {
                e30Var3.setTitle(wi6.M0(2131746235, null));
            } else {
                e30Var3.setTitle(wi6.a0(null, null, 2131746236, qi3.s(this.l2.b)));
            }
        } else if (fc7Var != null && MediaController.y().D0 == null) {
            long E0 = fc7.E0(fc7Var.k);
            boolean B = qi3.B(E0);
            int i9 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = pk7.u1(i9).a1(Integer.valueOf((int) (E0 & 4294967295L)));
                if (a1 != null && (Z1 = pk7.u1(this.a).Z1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(yx2.m(0, Z1.first_name, Z1.last_name));
                }
            } else if (E0 == znc.h(i9).e()) {
                long T1 = fc7Var.T1();
                e30 e30Var4 = this.i1;
                if (T1 == 2666000) {
                    e30Var4.setTitle(wi6.M0(2131754237, null));
                } else {
                    e30Var4.setTitle(wi6.M0(2131745491, null));
                }
            } else {
                boolean D = qi3.D(E0);
                int i10 = this.a;
                if (D) {
                    TLRPC.User Z12 = pk7.u1(i10).Z1(Long.valueOf(E0));
                    if (Z12 != null) {
                        this.i1.setTitle(yx2.m(0, Z12.first_name, Z12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = pk7.u1(i10).M0(Long.valueOf(-E0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (E0()) {
            l61Var.setVisibility(8);
            l61Var2.setVisibility(8);
            m16 m16Var = new m16(new z20(this, (byte) 0));
            this.w1 = m16Var;
            m16Var.h(x20Var);
        }
        this.b.addView(this.t1, o6f.e(-1, ((E0() || this.o2) ? 0 : 52) + xw7.I2, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, bm.i1(), 83));
        ((FrameLayout.LayoutParams) this.t1.getLayoutParams()).height = bm.M(((E0() || this.o2) ? 0 : 52) + xw7.I2);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = bm.M(xw7.I2 + ((E0() || this.o2) ? 0 : 52));
        this.b.addView(this.j1, o6f.c(3.0f, -1));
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
        s20Var3.addView(mf0Var, o6f.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        W0(false);
        T0();
        linearLayout.setVisibility((this.m1 && o30Var.b() == 0) ? 0 : 8);
        P0();
    }

    public static boolean B0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static gu5 D0(fc7 fc7Var) {
        TLRPC.Document I0 = fc7Var.I0();
        TLRPC.PhotoSize y = I0 != null ? uf4.y(I0.thumbs, 360, false, null, false) : null;
        if (!(y instanceof TLRPC.TL_photoSize) && !(y instanceof TLRPC.TL_photoSizeProgressive)) {
            y = null;
        }
        if (y != null) {
            return gu5.c(y, I0);
        }
        String v0 = fc7Var.v0(true);
        if (v0 != null) {
            return gu5.g(v0);
        }
        return null;
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    public final void A0() {
        t7 t7Var = this.Q1;
        int u0 = p0c.u0(((Integer) t7Var.getTag()).intValue(), this.H0);
        int u02 = p0c.u0(p0c.Fj, this.H0);
        int u03 = p0c.u0(p0c.c6, this.H0);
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
            p0c.F1(t7Var.getBackground(), u03, true);
            p0c.F1(t7Var2.getBackground(), u03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(p0c.u0(p0c.Ej, this.H0));
        U0();
        int i = p0c.A8;
        t7Var.I(p0c.u0(i, this.H0));
        int i2 = p0c.y8;
        t7Var2.O(p0c.u0(i2, this.H0), false);
        t7Var2.O(p0c.u0(i2, this.H0), true);
        t7Var2.I(p0c.u0(i, this.H0));
    }

    public final void C0(fc7 fc7Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = znc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.P0(i2);
        }
        Bundle j = ho4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        om3 om3Var = new om3(j);
        if (fc7Var.i1() >= 0) {
            t = ho4.t(fc7Var);
            tL_document = null;
        } else {
            if (!(fc7Var.I0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) fc7Var.I0();
            t = null;
        }
        om3Var.E2 = new mu((Object) this, (Object) t, (Object) tL_document, (Object) fc7Var, (byte) 1);
        launchActivity.u0(om3Var);
        dismiss();
    }

    public final boolean E0() {
        kk7 kk7Var = this.l2;
        return kk7Var != null && kk7Var.b == znc.h(this.a).e();
    }

    public final void F0(int i) {
        LaunchActivity launchActivity;
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null || (launchActivity = this.v2) == null) {
            return;
        }
        if (i == 1) {
            C0(fc7Var);
            return;
        }
        if (i == 2) {
            L0(fc7Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                G0(fc7Var);
                return;
            }
            if (i == 6) {
                vj2.K().a0(MediaController.y().w());
                this.F1.performClick();
                return;
            } else {
                if (i == 7) {
                    H0(fc7Var, false, new g20(this, fc7Var, b), false);
                    return;
                }
                if (i == 8) {
                    oca ocaVar = new oca(getContext(), true, null, new i20(this, b), null);
                    ocaVar.Y1 = true;
                    ocaVar.Q1 = false;
                    ocaVar.f2.O(true);
                    ocaVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = znc.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.P0(i3);
        }
        Bundle bundle = new Bundle();
        long E0 = fc7.E0(fc7Var.k);
        if (qi3.B(E0)) {
            bundle.putInt("enc_id", (int) (E0 & 4294967295L));
        } else if (qi3.D(E0)) {
            bundle.putLong("user_id", E0);
        } else {
            TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-E0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", E0);
                E0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -E0);
        }
        bundle.putInt("message_id", fc7Var.i1());
        xw7.f(this.a).k(xw7.s, new Object[0]);
        launchActivity.v0(new zv1(bundle), false, false);
        dismiss();
    }

    public final void G0(fc7 fc7Var) {
        if (Build.VERSION.SDK_INT <= 28 || l21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String D = uf4.D(fc7Var.I0());
        if (TextUtils.isEmpty(D)) {
            D = fc7Var.W0();
        }
        String str = D;
        String str2 = fc7Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !xr1.u(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            uf4.I(this.a);
            str2 = uf4.P(fc7Var.k, false, true).toString();
        }
        String str3 = fc7Var.I0() != null ? fc7Var.I0().mime_type : "";
        MediaController.b0(str2, this.v2, 3, str, str3, new i20(this, b));
    }

    public final void H0(fc7 fc7Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document I0 = fc7Var.I0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_saveMusic, new m20(this, z2, fc7Var, z, runnable, j, I0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I0(boolean z) {
        fc7 fc7Var = MediaController.y().v0;
        boolean z2 = false;
        if (fc7Var != null) {
            if (z) {
                x20 x20Var = this.n1;
                int childCount = x20Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = x20Var.getChildAt(i);
                    if (!(childAt instanceof q30) || ((q30) childAt).getMessageObject() != fc7Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.m2.indexOf(fc7Var);
            if (this.k2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = hqa.L0;
                z2 = true;
                cc6 cc6Var = this.o1;
                if (z3) {
                    cc6Var.m0(indexOf);
                    return true;
                }
                cc6Var.m0(this.m2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void J0(c8 c8Var, boolean z) {
        if (z) {
            int i = p0c.Gj;
            c8Var.setTextColor(p0c.u0(i, this.H0));
            c8Var.setIconColor(p0c.u0(i, this.H0));
        } else {
            int i2 = p0c.y8;
            c8Var.setTextColor(p0c.u0(i2, this.H0));
            c8Var.setIconColor(p0c.u0(i2, this.H0));
        }
    }

    public final void K0(final boolean z) {
        boolean E0 = E0();
        l61 l61Var = this.v1;
        l61 l61Var2 = this.u1;
        if (E0 || this.o2) {
            l61Var2.setVisibility(8);
            l61Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        l61Var2.setVisibility(0);
        l61Var.setVisibility(0);
        ViewPropertyAnimator duration = l61Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        a73 a73Var = a73.h;
        duration.setInterpolator(a73Var).withEndAction(new Runnable(this) { // from class: h20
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
        l61Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(a73Var).withEndAction(new Runnable(this) { // from class: h20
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

    @Override // ry0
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
        if (this.r0 + translationY < a.getCurrentActionBarHeight()) {
            float M2 = bm.M(4.0f) + M;
            translationY -= (int) ((a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + bm.m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r1.exists() == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(fc7 fc7Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(fc7Var.k.attachPath)) {
                file = new File(fc7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                uf4.I(this.a);
                file = uf4.P(fc7Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.v2);
                alertDialog$Builder.a.S = wi6.M0(R.string.AppName, null);
                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                alertDialog$Builder.a.U = wi6.M0(2131746810, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(fc7Var.x1());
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
            this.v2.startActivityForResult(Intent.createChooser(intent, wi6.M0(2131745043, null)), 500);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void M0(boolean z, boolean z2) {
        byte b = 1;
        mf0 mf0Var = this.Y1;
        s20 s20Var = this.X1;
        if (z) {
            if (s20Var.getVisibility() == 0 || this.b2) {
                return;
            }
            s20Var.setTag(1);
            f30 f30Var = this.x1;
            mf0Var.setImageBitmap(f30Var.a[f30Var.b ? 1 : 0].getImageReceiver().m());
            this.b2 = true;
            g5a.d(new d20(this, b));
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

    public final void N0(q30 q30Var, fc7 fc7Var) {
        byte b = 1;
        g16 J = g16.J(this.c, this.H0, q30Var, true);
        byte b2 = 3;
        if (E0()) {
            J.l(R.drawable.msg_forward, wi6.M0(2131750538, null), new l20(this, J, fc7Var, b2), !this.o2);
            J.l(R.drawable.msg_shareout, wi6.M0(2131745043, null), new l20(this, J, fc7Var, (byte) 4), !this.o2);
            J.b(R.drawable.msg_delete, wi6.M0(2131751554, null), new l20(this, fc7Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, wi6.M0(2131753902, null), new j20(J, z0(J, fc7Var), b), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, wi6.M0(2131750538, null), new l20(this, J, fc7Var, (byte) 6), !this.o2);
            J.l(R.drawable.msg_share, wi6.M0(2131745043, null), new l20(this, J, fc7Var, (byte) 7), !this.o2);
            J.l(R.drawable.msg_view_file, wi6.M0(2131744926, null), new g20(this, fc7Var, b), fc7Var.i1() > 0);
        }
        J.Y(wi6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void O0() {
        if (this.w2 == 1) {
            this.z2 = System.currentTimeMillis();
            this.x2 = MediaController.y().v0.b0;
            p1 p1Var = this.D2;
            bm.r(p1Var);
            bm.g3(p1Var);
        }
    }

    @Override // ry0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 0);
        int i = p0c.xj;
        e30 e30Var = this.i1;
        arrayList.add(new t1c(e30Var, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.Bj;
        arrayList.add(new t1c(e30Var, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (s1c) null, p0c.b5));
        arrayList.add(new t1c(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ej));
        int i3 = p0c.q7;
        t7 t7Var = this.K1;
        arrayList.add(new t1c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(t7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.r7));
        int i4 = p0c.Fj;
        t7 t7Var2 = this.Q1;
        arrayList.add(new t1c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new t1c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.Gj));
        int i5 = p0c.y8;
        arrayList.add(new t1c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i5));
        int i6 = p0c.A8;
        arrayList.add(new t1c(t7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i6));
        t7 t7Var3 = this.C1;
        arrayList.add(new t1c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i4));
        arrayList.add(new t1c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i5));
        arrayList.add(new t1c(t7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, i6));
        u20 u20Var = this.z1;
        arrayList.add(new t1c(u20Var, new cd9[]{u20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new t1c(u20Var, new cd9[]{u20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new t1c(u20Var, new cd9[]{u20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = p0c.c6;
        arrayList.add(new t1c(u20Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i7));
        arrayList.add(new t1c(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i7));
        v20 v20Var = this.A1;
        arrayList.add(new t1c(v20Var, new cd9[]{v20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new t1c(v20Var, new cd9[]{v20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new t1c(v20Var, new cd9[]{v20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new t1c(v20Var, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i7));
        int i8 = p0c.R5;
        arrayList.add(new t1c(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i8));
        arrayList.add(new t1c(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i8));
        arrayList.add(new t1c(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.b6));
        g30 g30Var = this.y1;
        arrayList.add(new t1c(g30Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(g30Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        g30 g30Var2 = this.B1;
        arrayList.add(new t1c(g30Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(g30Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.rj));
        return arrayList;
    }

    public final void P0() {
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.t1.getVisibility() == 0 ? bm.M(150.0f) : -bm.M(30.0f))) / 2);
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
        lh9 lh9Var = (lh9) x20Var.J(childAt);
        int top = childAt instanceof q30 ? childAt.getTop() : childAt.getBottom();
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || lh9Var == null || lh9Var.b() != 0) {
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
                this.r2.setInterpolator(a73.h);
                this.r2.addListener(new b30(this, b));
                this.r2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x20Var.getLayoutParams();
            k = xr1.k(11.0f, layoutParams.topMargin - bm.m, top);
            if (this.p2 != k) {
                this.p2 = k;
                x20Var.setTopGlowOffset((k - layoutParams.topMargin) - bm.m);
                this.b.invalidate();
            }
            int M2 = bm.M(13.0f);
            min = this.r0 + ((int) (x20Var.getTranslationY() + ((this.p2 - this.r0) - M2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.r0) / (bm.M(4.0f) + M2)) : 1.0f;
            this.C2 = min;
            if (min <= 0.5f && fp2.h(p0c.u0(p0c.b5, this.H0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.B2) {
                this.B2 = z2;
                bm.p3(this, z2);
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
            this.r2.setInterpolator(a73.h);
            this.r2.addListener(new b30(this, b2));
            this.r2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) x20Var.getLayoutParams();
        k = xr1.k(11.0f, layoutParams2.topMargin - bm.m, top);
        if (this.p2 != k) {
        }
        int M22 = bm.M(13.0f);
        if (this.r0 + ((int) (x20Var.getTranslationY() + ((this.p2 - this.r0) - M22))) < a.getCurrentActionBarHeight()) {
        }
        this.C2 = min;
        if (min <= 0.5f) {
            z2 = true;
        }
        if (z2 == this.B2) {
        }
    }

    @Override // ry0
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

    public final void R0(boolean z) {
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
            if (z2 || !B0(f, P2[i])) {
                c8 c8Var = c8VarArr[i];
                int i2 = p0c.y8;
                c8Var.d(p0c.u0(i2, this.H0), p0c.u0(i2, this.H0));
            } else {
                c8 c8Var2 = c8VarArr[i];
                int i3 = p0c.zi;
                c8Var2.d(p0c.u0(i3, this.H0), p0c.u0(i3, this.H0));
            }
            i++;
        }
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
    public final void S0(fc7 fc7Var, boolean z) {
        boolean z2;
        float f;
        int i;
        h30 h30Var = this.I1;
        if (h30Var != null) {
            if (h30Var.x) {
                i = (int) (fc7Var.P0() * h30Var.getProgress());
            } else {
                if (this.x2 >= 0.0f) {
                    int i2 = this.w2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        h30Var.e(z, fc7Var.b0);
                    } else {
                        h30Var.e(z, this.x2);
                    }
                    f = 1.0f;
                    if (!this.f2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                            if (MediaController.y().m0) {
                                f = uf4.I(this.a).v(this.q2, fc7Var.b0);
                            }
                            this.e2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        l1b l1bVar = this.d2;
                        l1bVar.m.i = f * 1000.0f;
                        l1bVar.h();
                    }
                    if (z2) {
                        i = fc7Var.i0;
                    } else {
                        i = (int) (fc7Var.P0() * h30Var.getProgress());
                        fc7Var.i0 = i;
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
            h30Var.g(fc7Var);
        }
    }

    public final void T0() {
        int i = hqa.P0;
        t7 t7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                t7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = p0c.Gj;
                t7Var.setTag(Integer.valueOf(i2));
                t7Var.setIconColor(p0c.u0(i2, this.H0));
                p0c.F1(t7Var.getBackground(), p0c.u0(i2, this.H0) & 436207615, true);
                t7Var.setContentDescription(wi6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (hqa.K0) {
            if (i == 0) {
                t7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                t7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!hqa.L0) {
            t7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            t7Var.setIcon(R.drawable.player_new_order);
        } else {
            t7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !hqa.K0 && !hqa.L0) {
            int i3 = p0c.Fj;
            t7Var.setTag(Integer.valueOf(i3));
            t7Var.setIconColor(p0c.u0(i3, this.H0));
            p0c.F1(t7Var.getBackground(), p0c.u0(p0c.c6, this.H0), true);
            t7Var.setContentDescription(wi6.M0(2131754781, null));
            return;
        }
        int i4 = p0c.Gj;
        t7Var.setTag(Integer.valueOf(i4));
        t7Var.setIconColor(p0c.u0(i4, this.H0));
        p0c.F1(t7Var.getBackground(), p0c.u0(i4, this.H0) & 436207615, true);
        if (i != 0) {
            t7Var.setContentDescription(wi6.M0(2131754782, null));
        } else if (hqa.K0) {
            t7Var.setContentDescription(wi6.M0(2131744906, null));
        } else {
            t7Var.setContentDescription(wi6.M0(2131745616, null));
        }
    }

    public final void U0() {
        J0(this.T1, hqa.K0);
        J0(this.U1, hqa.L0);
        J0(this.S1, hqa.P0 == 1);
        J0(this.R1, hqa.P0 == 2);
    }

    public final void V0() {
        int u0 = p0c.u0(this.j2 ? p0c.U6 : p0c.b5, this.H0);
        if (u0 != this.J2) {
            this.J2 = u0;
            p0(u0);
        }
        int u02 = p0c.u0(p0c.Fj, this.H0);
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
            h30Var.setOuterColor(p0c.u0(p0c.Ej, this.H0));
        }
        boolean z = false;
        t7 t7Var = this.K1;
        if (t7Var != null) {
            float f = MediaController.y().r0;
            int u03 = p0c.u0(!B0(f, 1.0f) ? p0c.zi : p0c.r7, this.H0);
            p0b p0bVar = this.L1;
            if (p0bVar != null) {
                p0bVar.a.u(u03);
                Paint paint = p0bVar.b;
                if (paint != null) {
                    paint.setColor(u03);
                }
            }
            p0c.F1(t7Var.getBackground(), u03 & 436207615, true);
            int i = 0;
            while (true) {
                c8[] c8VarArr = this.O1;
                if (i >= c8VarArr.length) {
                    break;
                }
                if (c8VarArr[i] != null) {
                    int u04 = p0c.u0(B0(f, P2[i]) ? p0c.zi : p0c.y8, this.H0);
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
            int u05 = p0c.u0(p0c.y8, this.H0);
            int u06 = p0c.u0(p0c.z8, this.H0);
            int i2 = p0c.xi;
            c8Var.f(u05, u06, p0c.u0(i2, this.H0), z);
            this.E1.setSelectorColor((w20Var == null || !w20Var.b()) ? p0c.u0(p0c.c6, this.H0) : p0c.p1(0.1f, p0c.u0(i2, this.H0)));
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
        mf0 mf0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        f30 f30Var;
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null) {
            if (!z) {
                this.n2 = null;
                return;
            }
        } else if (fc7Var.S3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = fc7Var == this.n2;
            this.n2 = fc7Var;
            long j = fc7Var.T;
            t7 t7Var = this.C1;
            if (j != 0 || fc7Var.i1() <= -2000000000) {
                t7Var.setVisibility(4);
            } else {
                t7Var.setVisibility(0);
            }
            long E0 = fc7.E0(fc7Var.k);
            long j2 = fc7Var.I0() != null ? fc7Var.I0().id : 0L;
            boolean z3 = (E0 < 0 && pk7.u1(this.a).F2(E0)) || pk7.u1(this.a).F2(fc7.E0(fc7Var.k)) || fc7Var.k.noforwards;
            if (z3 != this.o2) {
                this.o2 = z3;
                s20 s20Var = this.t1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s20Var.getLayoutParams();
                layoutParams.height = bm.M(((z3 || E0()) ? 0 : 52) + xw7.I2);
                s20Var.setLayoutParams(layoutParams);
                View view = this.k1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = bm.M(xw7.I2 + ((E0() || z3) ? 0 : 52));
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
            String str2 = fc7Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(fc7Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                uf4.I(this.a);
                file = uf4.P(fc7Var.k, false, true);
            }
            Object[] objArr2 = hqa.v0 && ((int) fc7.E0(fc7Var.k)) != 0 && fc7Var.S3();
            boolean exists = file.exists();
            ImageView imageView2 = this.V1;
            h30 h30Var = this.I1;
            sb6 sb6Var = this.H1;
            if (exists || objArr2 == true) {
                ot3.q(this.a).v(this);
                sb6Var.setVisibility(4);
                h30Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String W0 = fc7Var.W0();
                ot3.q(this.a).a(W0, null, this);
                Float s = fu5.z().s(W0);
                sb6Var.a(false, s != null ? s.floatValue() : 0.0f);
                sb6Var.setVisibility(0);
                h30Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            S0(fc7Var, !z2);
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
                boolean A = mf0Var3.getImageReceiver().A();
                mf0Var4.setAlpha(A ? 1.0f : 0.0f);
                mf0Var4.setScaleX(0.8f);
                mf0Var4.setScaleY(0.8f);
                mf0Var4.setVisibility(0);
                if (A) {
                    mf0Var3.bringToFront();
                } else {
                    mf0Var3.setVisibility(8);
                    mf0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(a73.g);
                ofFloat.addUpdateListener(new k30(objArr == true ? 1 : 0, mf0Var4, A));
                if (A) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(mf0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(a73.i);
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
                this.q2 = uf4.t(null, fc7Var.I0());
                this.f2 = false;
                String v0 = fc7Var.v0(false);
                gu5 D0 = D0(fc7Var);
                if (TextUtils.isEmpty(v0)) {
                    mf0Var = mf0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (D0 != null) {
                        mf0Var.i(1, 0L, null, D0, fc7Var, null, null, null);
                    } else {
                        str = null;
                        mf0Var.setImageDrawable(null);
                        mf0Var.invalidate();
                    }
                } else {
                    gu5 g = gu5.g(v0);
                    mf0Var = mf0Var2;
                    imageView = imageView2;
                    i = 8;
                    mf0Var.i(1, 0L, g, D0, fc7Var, null, null, null);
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
            zp8 zp8Var = this.W1;
            if (G) {
                zp8Var.a(false, true);
                imageView.setContentDescription(wi6.M0(2131754925, str));
            } else {
                zp8Var.a(true, true);
                imageView.setContentDescription(wi6.M0(2131754926, str));
            }
            String C1 = fc7Var.C1(true);
            String A1 = fc7Var.A1(true);
            this.y1.setText(C1);
            this.B1.setText(A1);
            jk7 I1 = pk7.u1(this.a).I1();
            this.u1.setLoading(I1.c);
            K0(I1.b.contains(Long.valueOf(j2)));
            int P0 = (int) fc7Var.P0();
            this.t2 = P0;
            TextView textView = this.P1;
            if (textView != null) {
                textView.setText(P0 != 0 ? bm.h0(P0, false, false) : "-:--");
            }
            t7 t7Var2 = this.K1;
            if (P0 > 600) {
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
                arrayList2.add((fc7) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((fc7) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    fc7 fc7Var2 = (fc7) arrayList2.get(i5);
                    gu5 D02 = D0(fc7Var2);
                    if (D02 != null) {
                        if (D02.g != null) {
                            fu5 z6 = fu5.z();
                            z6.s.b(new jt5(z6, D02.g, (byte) 4));
                        } else {
                            uf4.I(this.a).Y(D02, fc7Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // ry0
    public final boolean d0(View view) {
        s20 s20Var = this.X1;
        if (view != s20Var) {
            return false;
        }
        s20Var.layout(0, 0, s20Var.getMeasuredWidth(), s20Var.getMeasuredHeight());
        return true;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q30 q30Var;
        fc7 messageObject;
        q30 q30Var2;
        fc7 messageObject2;
        fc7 fc7Var;
        int i3 = xw7.j2;
        int i4 = xw7.h2;
        int i5 = xw7.i2;
        x20 x20Var = this.n1;
        if (i == i3 || i == i5 || i == i4) {
            W0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = x20Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = x20Var.getChildAt(i6);
                    if ((childAt instanceof q30) && (messageObject = (q30Var = (q30) childAt).getMessageObject()) != null && (fc7.b5(messageObject.k) || messageObject.S3())) {
                        q30Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.y().v0 != null) {
                    if (MediaController.y().G()) {
                        O0();
                    } else if (this.w2 == 1 && this.x2 != -1.0f) {
                        p1 p1Var = this.D2;
                        bm.r(p1Var);
                        this.A2 = 0L;
                        p1Var.run();
                        this.x2 = -1.0f;
                    }
                }
            } else {
                if (((fc7) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = x20Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = x20Var.getChildAt(i7);
                    if ((childAt2 instanceof q30) && (messageObject2 = (q30Var2 = (q30) childAt2).getMessageObject()) != null && (fc7.b5(messageObject2.k) || messageObject2.S3())) {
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
        if (i == xw7.g2) {
            fc7 fc7Var2 = MediaController.y().v0;
            if (fc7Var2 == null || !fc7Var2.S3()) {
                return;
            }
            S0(fc7Var2, false);
            return;
        }
        if (i == xw7.R4) {
            R0(true);
            return;
        }
        int i8 = xw7.M0;
        o30 o30Var = this.p1;
        if (i == i8) {
            this.l2 = MediaController.y().R0;
            this.m2 = MediaController.y().S0;
            o30Var.f();
            return;
        }
        if (i == xw7.N0) {
            this.l2 = MediaController.y().R0;
            this.m2 = MediaController.y().S0;
            o30Var.f();
            if (hqa.L0) {
                x20Var.I0();
                int intValue = ((Integer) objArr[0]).intValue();
                cc6 cc6Var = this.o1;
                cc6Var.K0();
                int M0 = cc6Var.M0();
                if (M0 != -1) {
                    View m = cc6Var.m(M0);
                    cc6Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == xw7.a2) {
            if (((String) objArr[0]).equals(this.q2)) {
                W0(false);
                this.f2 = true;
                return;
            }
            return;
        }
        if (i != xw7.Z1) {
            if (i == xw7.b4) {
                W0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.q2) || (fc7Var = MediaController.y().v0) == null) {
            return;
        }
        if (!this.f2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                r13 = MediaController.y().m0 ? uf4.I(this.a).v(this.q2, fc7Var.b0) : 1.0f;
                this.e2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            l1b l1bVar = this.d2;
            l1bVar.m.i = r13 * 1000.0f;
            l1bVar.h();
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        xw7.f(this.a).n(this, xw7.h2);
        xw7.f(this.a).n(this, xw7.i2);
        xw7.f(this.a).n(this, xw7.j2);
        xw7.f(this.a).n(this, xw7.g2);
        xw7.f(this.a).n(this, xw7.a2);
        xw7.f(this.a).n(this, xw7.Z1);
        xw7.f(this.a).n(this, xw7.M0);
        xw7.f(this.a).n(this, xw7.N0);
        xw7.f(this.a).n(this, xw7.b4);
        xw7.e().n(this, xw7.R4);
        ot3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override // ry0
    public final boolean e0(View view) {
        s20 s20Var = this.X1;
        if (view != s20Var) {
            return false;
        }
        iy0 iy0Var = this.c;
        s20Var.measure(View.MeasureSpec.makeMeasureSpec(iy0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(iy0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // mt3
    public final int getObserverTag() {
        return this.u2;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        this.H1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // ry0
    public final void l0() {
        super.l0();
        try {
            if (this.a2 != null && this.Q1 != null && this.C1 != null && this.H1 != null) {
                A0();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            V0();
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && fp2.h(p0c.u0(p0c.b5, this.H0)) > 0.699999988079071d;
                if (z != this.B2) {
                    this.B2 = z;
                    bm.p3(this, z);
                }
            }
        } catch (Exception e3) {
            zf4.g(e3, true);
        }
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        e30 e30Var = this.i1;
        if (e30Var != null && e30Var.o0) {
            e30Var.r(true);
        } else if (this.X1.getTag() != null) {
            M0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        super.show();
        O2 = this;
    }

    public final void updateColors() {
        t7 t7Var = this.K1;
        if (t7Var != null) {
            int u0 = p0c.u0(!B0(MediaController.y().r0, 1.0f) ? p0c.zi : p0c.r7, this.H0);
            p0b p0bVar = this.L1;
            if (p0bVar != null) {
                p0bVar.a.u(u0);
                Paint paint = p0bVar.b;
                if (paint != null) {
                    paint.setColor(u0);
                }
            }
            t7Var.setBackground(p0c.d0(u0 & 436207615, 1, bm.M(14.0f)));
        }
        c8 c8Var = this.E1;
        if (c8Var != null) {
            w20 w20Var = this.F1;
            boolean z = w20Var != null && w20Var.b();
            int u02 = p0c.u0(p0c.y8, this.H0);
            int u03 = p0c.u0(p0c.z8, this.H0);
            int i = p0c.xi;
            c8Var.f(u02, u03, p0c.u0(i, this.H0), z);
            this.E1.setSelectorColor((w20Var == null || !w20Var.b()) ? p0c.u0(p0c.c6, this.H0) : p0c.p1(0.1f, p0c.u0(i, this.H0)));
        }
    }

    @Override // ry0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.Aj));
        hashSet.add(Integer.valueOf(p0c.Ej));
        hashSet.add(Integer.valueOf(p0c.Dj));
        hashSet.add(Integer.valueOf(p0c.Td));
        hashSet.add(Integer.valueOf(p0c.Ud));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.gd));
        hashSet.add(Integer.valueOf(p0c.fd));
        hashSet.add(Integer.valueOf(p0c.Ue));
        hashSet.add(Integer.valueOf(p0c.yc));
        hashSet.add(Integer.valueOf(p0c.Te));
    }

    public final g16 z0(g16 g16Var, fc7 fc7Var) {
        jk7 I1 = pk7.u1(this.a).I1();
        TLRPC.Document I0 = fc7Var.I0();
        long j = I0 != null ? I0.id : 0L;
        g16 M = g16Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, wi6.M0(2131753742, null), new mo1(g16Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, wi6.M0(2131753899, null), new l20(this, fc7Var, g16Var, b), !I1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, wi6.M0(2131753896, null), new l20(this, fc7Var, g16Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, wi6.M0(2131753900, null), new l20(this, fc7Var, g16Var, (byte) 2), false);
        M.k();
        M.p(12, bm.M(200.0f), wi6.M0(2131753901, null));
        return M;
    }

    @Override // mt3
    public final void C(boolean z) {
    }

    @Override // mt3
    public final void N(String str) {
    }

    @Override // mt3
    public final void m(long j, long j2) {
    }
}
