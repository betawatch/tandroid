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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class s20 extends yx0 implements kr7, qr3 {
    public static s20 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final y10 A1;
    public long A2;
    public final j20 B1;
    public boolean B2;
    public final r7 C1;
    public float C2;
    public final gi2 D1;
    public final p1 D2;
    public a8 E1;
    public d20 E2;
    public final z10 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final q76 H1;
    public final f20 H2;
    public final k20 I1;
    public ValueAnimator I2;
    public final era J1;
    public int J2;
    public final r7 K1;
    public boolean K2;
    public final yta L1;
    public int L2;
    public final v7 M1;
    public int M2;
    public boolean N1;
    public int N2;
    public final a8[] O1;
    public final TextView P1;
    public final r7 Q1;
    public final a8 R1;
    public final a8 S1;
    public final a8 T1;
    public final a8 U1;
    public final ImageView V1;
    public final ck8 W1;
    public final v10 X1;
    public final ne0 Y1;
    public final r7 Z1;
    public final r7 a2;
    public boolean b2;
    public final View[] c2;
    public final uua d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final h20 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public ag7 l2;
    public boolean m1;
    public ArrayList m2;
    public final a20 n1;
    public z77 n2;
    public final a86 o1;
    public boolean o2;
    public final r20 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final v10 t1;
    public int t2;
    public final o51 u1;
    public final int u2;
    public final o51 v1;
    public final LaunchActivity v2;
    public final nx5 w1;
    public int w2;
    public final i20 x1;
    public float x2;
    public final j20 y1;
    public int y2;
    public final x10 z1;
    public long z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s20(Activity activity, final atb atbVar) {
        super(1, atbVar, (Context) activity, true);
        int i;
        r6 r6Var;
        TLRPC.User X1;
        byte b = 1;
        a8[] a8VarArr = new a8[6];
        this.O1 = a8VarArr;
        View[] viewArr = new View[5];
        this.c2 = viewArr;
        this.g2 = true;
        this.h2 = -1;
        this.p2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.x2 = -1.0f;
        this.C2 = -1.0f;
        this.D2 = new p1(this, (byte) 5);
        this.H2 = new f20(this);
        this.n = true;
        G();
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            i = z77Var.K1;
            this.a = i;
        } else {
            i = dgc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = sr3.q(i).k();
        or7.f(this.a).b(this, or7.f2);
        or7.f(this.a).b(this, or7.g2);
        or7.f(this.a).b(this, or7.h2);
        or7.f(this.a).b(this, or7.e2);
        or7.f(this.a).b(this, or7.Y1);
        or7.f(this.a).b(this, or7.X1);
        or7.f(this.a).b(this, or7.K0);
        or7.f(this.a).b(this, or7.L0);
        or7.f(this.a).b(this, or7.W3);
        or7.e().b(this, or7.M4);
        g20 g20Var = new g20(this, activity);
        this.b = g20Var;
        final byte b2 = 0;
        g20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        h20 h20Var = new h20(this, activity, atbVar, b2);
        this.i1 = h20Var;
        h20Var.setBackgroundColor(0);
        h20Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = etb.Fj;
        cub.l(h20Var, 1, i3, atbVar);
        cub.l(h20Var, 3, etb.Ej, atbVar);
        cub.l(h20Var, 5, i3, atbVar);
        cub.l(h20Var, 6, etb.Gj, atbVar);
        h20Var.setOccupyStatusBar(true);
        r6 x = h20Var.x();
        x.setLayoutParams(vxe.e(-1, -1, or7.D1));
        View view = new View(activity);
        this.h1 = view;
        cub.h(etb.h5, atbVar, view);
        h20Var.addView(view, 0, vxe.e(-1, -1, or7.D1));
        view.setAlpha(0.0f);
        h20Var.setAlpha(0.0f);
        h20Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.k1 = view3;
        cub.h(etb.V5, atbVar, view3);
        v10 v10Var = new v10(this, activity, (byte) 2);
        this.t1 = v10Var;
        i20 i20Var = new i20(this, activity);
        this.x1 = i20Var;
        v10Var.addView(i20Var, vxe.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        j20 j20Var = new j20(this, activity, activity, b2);
        this.y1 = j20Var;
        v10Var.addView(j20Var, vxe.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        j20 j20Var2 = new j20(this, activity, activity, b);
        this.B1 = j20Var2;
        v10Var.addView(j20Var2, vxe.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        k20 k20Var = new k20(this, activity, atbVar);
        this.I1 = k20Var;
        k20Var.setLineWidth(4);
        k20Var.setDelegate(new vr9((Object) this, (byte) 7));
        k20Var.setReportChanges(true);
        v10Var.addView(k20Var, vxe.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        uua uuaVar = new uua(new vm4(0.0f));
        vua vuaVar = new vua();
        vuaVar.b(750.0f);
        vuaVar.a(1.0f);
        uuaVar.m = vuaVar;
        uuaVar.b(new s10(this, b2));
        this.d2 = uuaVar;
        q76 q76Var = new q76(activity);
        this.H1 = q76Var;
        q76Var.setVisibility(4);
        cub.h(etb.Kj, atbVar, q76Var);
        q76Var.setProgressColor(etb.v0(etb.Mj, this.H0));
        v10Var.addView(q76Var, vxe.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        era eraVar = new era(activity);
        this.J1 = eraVar;
        eraVar.setTextSize(12);
        eraVar.l("0:00", false);
        int i4 = etb.Jj;
        cub.W(eraVar, i4, atbVar);
        eraVar.setImportantForAccessibility(2);
        v10Var.addView(eraVar, vxe.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        cub.X(textView, i4, atbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        v10Var.addView(textView, vxe.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, etb.v0(i4, this.H0), false, atbVar);
        this.K1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-gl.M(224.0f));
        r7Var.setContentDescription(ue6.M0(2131754800, null));
        r7Var.setDelegate(new f10(this, b2));
        yta ytaVar = new yta();
        this.L1 = ytaVar;
        r7Var.setIcon(ytaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), atbVar);
        this.M1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new g10(this, b2));
        a8VarArr[0] = r7Var.e(0, R.drawable.msg_speed_slow, ue6.M0(2131744910, null));
        a8VarArr[1] = r7Var.e(1, R.drawable.msg_speed_normal, ue6.M0(2131744911, null));
        a8VarArr[2] = r7Var.e(2, R.drawable.msg_speed_medium, ue6.M0(2131744912, null));
        a8VarArr[3] = r7Var.e(3, R.drawable.msg_speed_fast, ue6.M0(2131744914, null));
        a8VarArr[4] = r7Var.e(4, R.drawable.msg_speed_veryfast, ue6.M0(2131744908, null));
        a8VarArr[5] = r7Var.e(5, R.drawable.msg_speed_superfast, ue6.M0(2131744909, null));
        if (gl.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(gl.M(8.0f));
        r7Var.setAdditionalYOffset(-gl.M(400.0f));
        r7Var.setShowedFromBottom(true);
        v10Var.addView(r7Var, vxe.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, atbVar, b));
        Q0(false);
        v10 v10Var2 = new v10(this, activity, b2);
        v10Var.addView(v10Var2, vxe.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, atbVar);
        this.Q1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-gl.M(166.0f));
        int i5 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i5, this.H0), 1, gl.M(18.0f));
        ytb M = cub.M(i5);
        r7Var2.setBackground(f0);
        cub.j(r7Var2, f0, null, M, atbVar);
        v10Var2.addView(r7Var2, vxe.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: h10
            public final /* synthetic */ s20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b3 = b2;
                s20 s20Var = this.b;
                switch (b3) {
                    case 0:
                        s20Var.T0();
                        s20Var.Q1.U(null, null);
                        break;
                    default:
                        z10 z10Var = s20Var.F1;
                        z77 z77Var2 = MediaController.z().v0;
                        if (z77Var2 != null) {
                            char c = 1;
                            hx5 J = hx5.J(s20Var.c, s20Var.H0, view4, true);
                            hx5 y0 = s20Var.y0(J, z77Var2);
                            byte b4 = 0;
                            if (!s20Var.D0()) {
                                J.l(R.drawable.msg_stories_save, ue6.M0(2131753901, null), new m10(J, y0, b4), !s20Var.o2);
                                if (!s20Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, ue6.M0(2131750539, null), new n10(s20Var, J, b4), !s20Var.o2);
                            J.l(R.drawable.msg_shareout, ue6.M0(2131745174, null), new n10(s20Var, J, c == true ? 1 : 0), !s20Var.o2);
                            J.l(R.drawable.msg_message, ue6.M0(2131745057, null), new n10(s20Var, J, (byte) 2), z77Var2.e1() > 0);
                            if (s20Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                s20Var.E1 = a8Var;
                                a8Var.j(ue6.M0(2131743231, null), R.drawable.menu_video_chromecast, null);
                                s20Var.E1.setOnClickListener(new t(s20Var, J, (byte) 20));
                                gl.C2(z10Var);
                                s20Var.E1.addView(z10Var, 0, vxe.c(-1.0f, -1));
                                s20Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new n10(s20Var, J, (byte) 3), ue6.M0(2131746359, null), s20Var.D0(), true);
                            J.a0(gl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.R1 = r7Var2.e(3, R.drawable.player_new_repeatone, ue6.M0(2131745987, null));
        this.S1 = r7Var2.e(4, R.drawable.player_new_repeatall, ue6.M0(2131745990, null));
        r7Var2.a(-1).getLayoutParams().height = gl.M(4.0f);
        this.T1 = r7Var2.e(2, R.drawable.player_new_shuffle, ue6.M0(2131745037, null));
        r7Var2.a(-1).getLayoutParams().height = gl.M(4.0f);
        this.U1 = r7Var2.e(1, R.drawable.player_new_order, ue6.M0(2131745741, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new f10(this, b));
        int i6 = etb.Nj;
        int v0 = etb.v0(i6, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        x10 x10Var = new x10(this, activity, scaledTouchSlop);
        this.z1 = x10Var;
        viewArr[1] = x10Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        x10Var.setScaleType(scaleType);
        x10Var.f(R.raw.player_prev, 20, 20, null);
        x10Var.h(v0, "Triangle 3");
        x10Var.h(v0, "Triangle 4");
        x10Var.h(v0, "Rectangle 4");
        rf0 f02 = etb.f0(etb.v0(i5, this.H0), 1, gl.M(22.0f));
        ytb M2 = cub.M(i5);
        x10Var.setBackground(f02);
        cub.j(x10Var, f02, null, M2, atbVar);
        v10Var2.addView(x10Var, vxe.e(48, 48, 51));
        x10Var.setContentDescription(ue6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        ck8 ck8Var = new ck8(28);
        this.W1 = ck8Var;
        imageView.setImageDrawable(ck8Var);
        ck8Var.a(!MediaController.z().G(), false);
        cub.s(imageView, i6, atbVar, PorterDuff.Mode.MULTIPLY);
        rf0 f03 = etb.f0(etb.v0(i5, this.H0), 1, gl.M(24.0f));
        ytb M3 = cub.M(i5);
        imageView.setBackground(f03);
        cub.j(imageView, f03, null, M3, atbVar);
        v10Var2.addView(imageView, vxe.e(48, 48, 51));
        imageView.setOnClickListener(new i10((byte) 0));
        y10 y10Var = new y10(this, activity, scaledTouchSlop);
        this.A1 = y10Var;
        viewArr[3] = y10Var;
        y10Var.setScaleType(scaleType);
        y10Var.f(R.raw.player_prev, 20, 20, null);
        y10Var.h(v0, "Triangle 3");
        y10Var.h(v0, "Triangle 4");
        y10Var.h(v0, "Rectangle 4");
        y10Var.setRotation(180.0f);
        rf0 f04 = etb.f0(etb.v0(i5, this.H0), 1, gl.M(22.0f));
        ytb M4 = cub.M(i5);
        y10Var.setBackground(f04);
        cub.j(y10Var, f04, null, M4, atbVar);
        v10Var2.addView(y10Var, vxe.e(48, 48, 51));
        y10Var.setContentDescription(ue6.M0(2131747968, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, atbVar);
        this.C1 = r7Var3;
        viewArr[4] = r7Var3;
        gi2 gi2Var = new gi2(activity, R.drawable.ic_ab_other, atbVar);
        this.D1 = gi2Var;
        r7Var3.setIcon(gi2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-gl.M(197.0f));
        final byte b3 = 1;
        rf0 f05 = etb.f0(etb.v0(i5, this.H0), 1, gl.M(18.0f));
        ytb M5 = cub.M(i5);
        r7Var3.setBackground(f05);
        cub.j(r7Var3, f05, null, M5, atbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: h10
            public final /* synthetic */ s20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                s20 s20Var = this.b;
                switch (b32) {
                    case 0:
                        s20Var.T0();
                        s20Var.Q1.U(null, null);
                        break;
                    default:
                        z10 z10Var = s20Var.F1;
                        z77 z77Var2 = MediaController.z().v0;
                        if (z77Var2 != null) {
                            char c = 1;
                            hx5 J = hx5.J(s20Var.c, s20Var.H0, view4, true);
                            hx5 y0 = s20Var.y0(J, z77Var2);
                            byte b4 = 0;
                            if (!s20Var.D0()) {
                                J.l(R.drawable.msg_stories_save, ue6.M0(2131753901, null), new m10(J, y0, b4), !s20Var.o2);
                                if (!s20Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, ue6.M0(2131750539, null), new n10(s20Var, J, b4), !s20Var.o2);
                            J.l(R.drawable.msg_shareout, ue6.M0(2131745174, null), new n10(s20Var, J, c == true ? 1 : 0), !s20Var.o2);
                            J.l(R.drawable.msg_message, ue6.M0(2131745057, null), new n10(s20Var, J, (byte) 2), z77Var2.e1() > 0);
                            if (s20Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                s20Var.E1 = a8Var;
                                a8Var.j(ue6.M0(2131743231, null), R.drawable.menu_video_chromecast, null);
                                s20Var.E1.setOnClickListener(new t(s20Var, J, (byte) 20));
                                gl.C2(z10Var);
                                s20Var.E1.addView(z10Var, 0, vxe.c(-1.0f, -1));
                                s20Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new n10(s20Var, J, (byte) 3), ue6.M0(2131746359, null), s20Var.D0(), true);
                            J.a0(gl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        v10Var2.addView(r7Var3, vxe.e(48, 48, 51));
        z10 z10Var = new z10(this, activity, (byte) 0);
        this.F1 = z10Var;
        this.G1 = true;
        try {
            z10Var.setRouteSelector(wd1.c(activity).a());
        } catch (Exception e) {
            zd4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        gi2 gi2Var2 = this.D1;
        if (gi2Var2 != null) {
            gi2Var2.a(fo.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new f10(this, (byte) 2));
        this.C1.setContentDescription(ue6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, vxe.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        cub.s(imageView2, etb.W5, atbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, vxe.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i8 = etb.X5;
        cub.X(textView2, i8, atbVar);
        textView2.setGravity(17);
        textView2.setText(ue6.M0(2131747961, null));
        textView2.setTypeface(gl.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(textView2, vxe.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        cub.X(textView3, i8, atbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(textView3, vxe.t(-2, -2, 17, 0, 6, 0, 0));
        a20 a20Var = new a20(this, activity);
        this.n1 = a20Var;
        a20Var.setClipToPadding(false);
        getContext();
        a86 a86Var = new a86(1, false);
        this.o1 = a86Var;
        a20Var.setLayoutManager(a86Var);
        a20Var.setHorizontalScrollBarEnabled(false);
        a20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(a20Var, vxe.e(-1, -1, 51));
        r20 r20Var = new r20(this, activity);
        this.p1 = r20Var;
        a20Var.setAdapter(r20Var);
        cub.l(a20Var, 21, etb.A5, atbVar);
        a20Var.setOnItemClickListener(new m5((byte) 1));
        a20Var.setOnItemLongClickListener(new f10(this, (byte) 3));
        a20Var.setOnScrollListener(new y(this, (byte) 5));
        o51 o51Var = new o51(atbVar, activity, true);
        o51Var.setRoundRadius(24);
        this.u1 = o51Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new zn2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ue6.M0(2131753910, null));
        o51Var.setText(spannableStringBuilder);
        o51Var.setOnClickListener(new View.OnClickListener(this) { // from class: u10
            public final /* synthetic */ s20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                atb atbVar2 = atbVar;
                s20 s20Var = this.b;
                switch (b5) {
                    case 0:
                        z77 z77Var2 = MediaController.z().v0;
                        if (z77Var2 != null && s20Var.v2 != null) {
                            s20Var.G0(z77Var2, true, new jc((byte) 10), false);
                            s20Var.J0(true);
                            et2.u(null, 2131753897, new p31((FrameLayout) s20Var.b, atbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        z77 z77Var3 = MediaController.z().v0;
                        if (z77Var3 != null && s20Var.v2 != null) {
                            s20Var.G0(z77Var3, false, new jc((byte) 10), false);
                            s20Var.J0(false);
                            et2.u(null, 2131753896, new p31((FrameLayout) s20Var.b, atbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(o51Var, vxe.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        o51 o51Var2 = new o51(atbVar, activity, true);
        o51Var2.setRoundRadius(24);
        o51Var2.e();
        this.v1 = o51Var2;
        o51Var2.setText(ue6.M0(2131753902, null));
        o51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: u10
            public final /* synthetic */ s20 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                atb atbVar2 = atbVar;
                s20 s20Var = this.b;
                switch (b52) {
                    case 0:
                        z77 z77Var2 = MediaController.z().v0;
                        if (z77Var2 != null && s20Var.v2 != null) {
                            s20Var.G0(z77Var2, true, new jc((byte) 10), false);
                            s20Var.J0(true);
                            et2.u(null, 2131753897, new p31((FrameLayout) s20Var.b, atbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        z77 z77Var3 = MediaController.z().v0;
                        if (z77Var3 != null && s20Var.v2 != null) {
                            s20Var.G0(z77Var3, false, new jc((byte) 10), false);
                            s20Var.J0(false);
                            et2.u(null, 2131753896, new p31((FrameLayout) s20Var.b, atbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(o51Var2, vxe.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        ag7 ag7Var = MediaController.z().R0;
        this.l2 = ag7Var;
        boolean z = ag7Var != null;
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = D0();
        this.m2 = MediaController.z().S0;
        if (D0()) {
            r6Var = x;
            this.Z1 = r6Var.a(8, R.drawable.msg_add);
        } else {
            r6Var = x;
        }
        r7 a = r6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new b20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(ue6.M0(2131745551, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(ue6.M0(2131745551, null));
        int i9 = etb.Fj;
        cub.X(searchField, i9, atbVar);
        cub.D(searchField, etb.Jj, atbVar);
        cub.l(searchField, 30, i9, atbVar);
        if (z) {
            a20Var.x1();
            o0(etb.v0(etb.a7, atbVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            f20 f20Var = this.H2;
            h20 h20Var2 = this.i1;
            Float valueOf = Float.valueOf(0.0f);
            f20Var.getClass();
            f20Var.a(h20Var2, valueOf);
        }
        boolean z2 = this.m2.size() > 1;
        r20Var.h = z2;
        if (z2) {
            a20Var.setVisibility(0);
            a20Var.setTranslationY(0.0f);
        } else {
            a20Var.setVisibility(8);
            a20Var.setTranslationY(gl.q.y);
        }
        r20Var.f();
        this.i1.setTitle(ue6.M0(2131753937, null));
        ag7 ag7Var2 = this.l2;
        if (ag7Var2 != null) {
            long j = ag7Var2.b;
            long e2 = dgc.h(this.a).e();
            h20 h20Var3 = this.i1;
            if (j == e2) {
                h20Var3.setTitle(ue6.M0(2131746357, null));
            } else {
                h20Var3.setTitle(ue6.a0(null, null, 2131746358, bh3.s(this.l2.b)));
            }
        } else if (z77Var != null && MediaController.z().D0 == null) {
            long B0 = z77.B0(z77Var.k);
            boolean B = bh3.B(B0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = fg7.s1(i10).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = fg7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(pw2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == dgc.h(i10).e()) {
                long P1 = z77Var.P1();
                h20 h20Var4 = this.i1;
                if (P1 == 2666000) {
                    h20Var4.setTitle(ue6.M0(2131754237, null));
                } else {
                    h20Var4.setTitle(ue6.M0(2131745616, null));
                }
            } else {
                boolean D = bh3.D(B0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User X12 = fg7.s1(i11).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(pw2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = fg7.s1(i11).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            o51Var.setVisibility(8);
            o51Var2.setVisibility(8);
            nx5 nx5Var = new nx5(new c20(this, (byte) 0));
            this.w1 = nx5Var;
            nx5Var.h(a20Var);
        }
        this.b.addView(this.t1, vxe.e(-1, ((D0() || this.o2) ? 0 : 52) + or7.I2, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, gl.f1(), 83));
        ((FrameLayout.LayoutParams) this.t1.getLayoutParams()).height = gl.M(((D0() || this.o2) ? 0 : 52) + or7.I2);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = gl.M(or7.I2 + ((D0() || this.o2) ? 0 : 52));
        this.b.addView(this.j1, vxe.c(3.0f, -1));
        this.b.addView(this.i1);
        v10 v10Var3 = new v10(this, activity, (byte) 1);
        this.X1 = v10Var3;
        v10Var3.setAlpha(0.0f);
        v10Var3.setVisibility(4);
        this.c.addView(v10Var3);
        ne0 ne0Var = new ne0(activity);
        this.Y1 = ne0Var;
        ne0Var.setAspectFit(true);
        ne0Var.setRoundRadius(gl.M(8.0f));
        ne0Var.setScaleX(0.9f);
        ne0Var.setScaleY(0.9f);
        v10Var3.addView(ne0Var, vxe.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && r20Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        O0();
    }

    public static boolean A0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static iq5 C0(z77 z77Var) {
        TLRPC.Document F0 = z77Var.F0();
        TLRPC.PhotoSize x = F0 != null ? ud4.x(F0.thumbs, 360, false, null, false) : null;
        if (!(x instanceof TLRPC.TL_photoSize) && !(x instanceof TLRPC.TL_photoSizeProgressive)) {
            x = null;
        }
        if (x != null) {
            return iq5.c(x, F0);
        }
        String u0 = z77Var.u0(true);
        if (u0 != null) {
            return iq5.g(u0);
        }
        return null;
    }

    @Override // yx0
    public final boolean A() {
        return false;
    }

    public final void B0(z77 z77Var) {
        ArrayList u;
        TLRPC.TL_document tL_document;
        int i = dgc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = nf4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        yk3 yk3Var = new yk3(j);
        if (z77Var.e1() >= 0) {
            u = nf4.u(z77Var);
            tL_document = null;
        } else {
            if (!(z77Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) z77Var.F0();
            u = null;
        }
        yk3Var.E2 = new nt((Object) this, (Object) u, (Object) tL_document, (Object) z77Var, (byte) 1);
        launchActivity.t0(yk3Var);
        dismiss();
    }

    public final boolean D0() {
        ag7 ag7Var = this.l2;
        return ag7Var != null && ag7Var.b == dgc.h(this.a).e();
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null || (launchActivity = this.v2) == null) {
            return;
        }
        if (i == 1) {
            B0(z77Var);
            return;
        }
        if (i == 2) {
            K0(z77Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                F0(z77Var);
                return;
            }
            if (i == 6) {
                ni2.u().N(MediaController.z().x());
                this.F1.performClick();
                return;
            } else {
                if (i == 7) {
                    G0(z77Var, false, new j10(this, z77Var, b), false);
                    return;
                }
                if (i == 8) {
                    m6a m6aVar = new m6a(getContext(), true, null, new l10(this, b), null);
                    m6aVar.Y1 = true;
                    m6aVar.Q1 = false;
                    m6aVar.f2.O(true);
                    m6aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = dgc.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = z77.B0(z77Var.k);
        if (bh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (bh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", z77Var.e1());
        or7.f(this.a).k(or7.s, new Object[0]);
        launchActivity.u0(new ov1(bundle), false, false);
        dismiss();
    }

    public final void F0(z77 z77Var) {
        if (Build.VERSION.SDK_INT <= 28 || r11.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = ud4.C(z77Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = z77Var.S0();
        }
        String str = C;
        String str2 = z77Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !pp1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            ud4.H(this.a);
            str2 = ud4.O(z77Var.k, false, true).toString();
        }
        String str3 = z77Var.F0() != null ? z77Var.F0().mime_type : "";
        MediaController.g0(str2, this.v2, 3, str, str3, new l10(this, b));
    }

    public final void G0(z77 z77Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = z77Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new p10(this, z2, z77Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H0(boolean z) {
        z77 z77Var = MediaController.z().v0;
        boolean z2 = false;
        if (z77Var != null) {
            if (z) {
                a20 a20Var = this.n1;
                int childCount = a20Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = a20Var.getChildAt(i);
                    if (!(childAt instanceof t20) || ((t20) childAt).getMessageObject() != z77Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.m2.indexOf(z77Var);
            if (this.k2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = wja.K0;
                z2 = true;
                a86 a86Var = this.o1;
                if (z3) {
                    a86Var.m0(indexOf);
                    return true;
                }
                a86Var.m0(this.m2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void I0(a8 a8Var, boolean z) {
        if (z) {
            int i = etb.Oj;
            a8Var.setTextColor(etb.v0(i, this.H0));
            a8Var.setIconColor(etb.v0(i, this.H0));
        } else {
            int i2 = etb.E8;
            a8Var.setTextColor(etb.v0(i2, this.H0));
            a8Var.setIconColor(etb.v0(i2, this.H0));
        }
    }

    public final void J0(final boolean z) {
        boolean D0 = D0();
        o51 o51Var = this.v1;
        o51 o51Var2 = this.u1;
        if (D0 || this.o2) {
            o51Var2.setVisibility(8);
            o51Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        o51Var2.setVisibility(0);
        o51Var.setVisibility(0);
        ViewPropertyAnimator duration = o51Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        q53 q53Var = q53.h;
        duration.setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: k10
            public final /* synthetic */ s20 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                s20 s20Var = this.b;
                switch (b2) {
                    case 0:
                        s20Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        s20Var.v1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        o51Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(q53Var).withEndAction(new Runnable(this) { // from class: k10
            public final /* synthetic */ s20 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                s20 s20Var = this.b;
                switch (b22) {
                    case 0:
                        s20Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        s20Var.v1.setVisibility(z2 ? 0 : 8);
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
    public final void K0(z77 z77Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(z77Var.k.attachPath)) {
                file = new File(z77Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                ud4.H(this.a);
                file = ud4.O(z77Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.v2);
                alertDialog$Builder.a.S = ue6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                alertDialog$Builder.a.U = ue6.M0(2131746932, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(z77Var.t1());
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
            this.v2.startActivityForResult(Intent.createChooser(intent, ue6.M0(2131745174, null)), 500);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // yx0
    public final int L() {
        v10 v10Var = this.t1;
        if (v10Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return v10Var.getMeasuredHeight() + this.r0;
        }
        int M = gl.M(13.0f);
        int translationY = (int) (this.n1.getTranslationY() + ((this.p2 - this.r0) - M));
        if (this.r0 + translationY < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
            float M2 = gl.M(4.0f) + M;
            translationY -= (int) ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + gl.m);
    }

    public final void L0(boolean z, boolean z2) {
        byte b = 1;
        ne0 ne0Var = this.Y1;
        v10 v10Var = this.X1;
        if (z) {
            if (v10Var.getVisibility() == 0 || this.b2) {
                return;
            }
            v10Var.setTag(1);
            i20 i20Var = this.x1;
            ne0Var.setImageBitmap(i20Var.a[i20Var.b ? 1 : 0].getImageReceiver().n());
            this.b2 = true;
            gz9.d(new g10(this, b));
            v10Var.setVisibility(0);
            v10Var.animate().alpha(1.0f).setDuration(180L).setListener(new e20(this, (byte) 0)).start();
            ne0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (v10Var.getVisibility() != 0) {
            return;
        }
        v10Var.setTag(null);
        if (z2) {
            this.b2 = true;
            v10Var.animate().alpha(0.0f).setDuration(180L).setListener(new e20(this, b)).start();
            ne0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            v10Var.setAlpha(0.0f);
            v10Var.setVisibility(4);
            ne0Var.setImageBitmap(null);
            ne0Var.setScaleX(0.9f);
            ne0Var.setScaleY(0.9f);
        }
    }

    public final void M0(t20 t20Var, z77 z77Var) {
        byte b = 1;
        hx5 J = hx5.J(this.c, this.H0, t20Var, true);
        byte b2 = 3;
        if (D0()) {
            J.l(R.drawable.msg_forward, ue6.M0(2131750539, null), new o10(this, J, z77Var, b2), !this.o2);
            J.l(R.drawable.msg_shareout, ue6.M0(2131745174, null), new o10(this, J, z77Var, (byte) 4), !this.o2);
            J.b(R.drawable.msg_delete, ue6.M0(2131751555, null), new o10(this, z77Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, ue6.M0(2131753901, null), new m10(J, y0(J, z77Var), b), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, ue6.M0(2131750539, null), new o10(this, J, z77Var, (byte) 6), !this.o2);
            J.l(R.drawable.msg_share, ue6.M0(2131745174, null), new o10(this, J, z77Var, (byte) 7), !this.o2);
            J.l(R.drawable.msg_view_file, ue6.M0(2131745057, null), new j10(this, z77Var, b), z77Var.e1() > 0);
        }
        J.Y(ue6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void N0() {
        if (this.w2 == 1) {
            this.z2 = System.currentTimeMillis();
            this.x2 = MediaController.z().v0.b0;
            p1 p1Var = this.D2;
            gl.r(p1Var);
            gl.d3(p1Var);
        }
    }

    public final void O0() {
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.t1.getVisibility() == 0 ? gl.M(150.0f) : -gl.M(30.0f))) / 2);
    }

    @Override // yx0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        e10 e10Var = new e10(this, (byte) 0);
        int i = etb.Fj;
        arrayList.add(new eub(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        int i2 = etb.Jj;
        arrayList.add(new eub(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (dub) null, etb.h5));
        arrayList.add(new eub(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Mj));
        int i3 = etb.w7;
        r7 r7Var = this.K1;
        arrayList.add(new eub(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i3));
        arrayList.add(new eub(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.x7));
        int i4 = etb.Nj;
        r7 r7Var2 = this.Q1;
        arrayList.add(new eub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i4));
        arrayList.add(new eub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, etb.Oj));
        int i5 = etb.E8;
        arrayList.add(new eub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i5));
        int i6 = etb.G8;
        arrayList.add(new eub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i6));
        r7 r7Var3 = this.C1;
        arrayList.add(new eub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i4));
        arrayList.add(new eub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i5));
        arrayList.add(new eub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, i6));
        x10 x10Var = this.z1;
        arrayList.add(new eub(x10Var, new t69[]{x10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new eub(x10Var, new t69[]{x10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new eub(x10Var, new t69[]{x10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = etb.i6;
        arrayList.add(new eub(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i7));
        arrayList.add(new eub(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i7));
        y10 y10Var = this.A1;
        arrayList.add(new eub(y10Var, new t69[]{y10Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new eub(y10Var, new t69[]{y10Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new eub(y10Var, new t69[]{y10Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new eub(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i7));
        int i8 = etb.X5;
        arrayList.add(new eub(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i8));
        arrayList.add(new eub(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i8));
        arrayList.add(new eub(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.h6));
        j20 j20Var = this.y1;
        arrayList.add(new eub(j20Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(j20Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        j20 j20Var2 = this.B1;
        arrayList.add(new eub(j20Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(j20Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.zj));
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
        a20 a20Var = this.n1;
        if (a20Var.getChildCount() <= 0) {
            int paddingTop = a20Var.getPaddingTop();
            this.p2 = paddingTop;
            a20Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = a20Var.getChildAt(0);
        eb9 eb9Var = (eb9) a20Var.H(childAt);
        int top = childAt instanceof t20 ? childAt.getTop() : childAt.getBottom();
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || eb9Var == null || eb9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= gl.M(12.0f);
        h20 h20Var = this.i1;
        Object tag = h20Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                h20Var.setTag(num);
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
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(h20Var, (Property<h20, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(h20Var, this.H2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.h1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.r2.setDuration(320L);
                this.r2.setInterpolator(q53.h);
                this.r2.addListener(new e20(this, b));
                this.r2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a20Var.getLayoutParams();
            A = m00.A(11.0f, layoutParams.topMargin - gl.m, top);
            if (this.p2 != A) {
                this.p2 = A;
                a20Var.setTopGlowOffset((A - layoutParams.topMargin) - gl.m);
                this.b.invalidate();
            }
            int M2 = gl.M(13.0f);
            min = this.r0 + ((int) (a20Var.getTranslationY() + ((this.p2 - this.r0) - M2))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - r0) - this.r0) / (gl.M(4.0f) + M2)) : 1.0f;
            this.C2 = min;
            if (min <= 0.5f && yn2.h(etb.v0(etb.h5, this.H0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.B2) {
                this.B2 = z2;
                gl.m3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            h20Var.setTag(num);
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
            this.r2.setInterpolator(q53.h);
            this.r2.addListener(new e20(this, b2));
            this.r2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) a20Var.getLayoutParams();
        A = m00.A(11.0f, layoutParams2.topMargin - gl.m, top);
        if (this.p2 != A) {
        }
        int M22 = gl.M(13.0f);
        if (this.r0 + ((int) (a20Var.getTranslationY() + ((this.p2 - this.r0) - M22))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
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
            a8[] a8VarArr = this.O1;
            if (i >= a8VarArr.length) {
                return;
            }
            if (z2 || !A0(f, P2[i])) {
                a8 a8Var = a8VarArr[i];
                int i2 = etb.E8;
                a8Var.d(etb.v0(i2, this.H0), etb.v0(i2, this.H0));
            } else {
                a8 a8Var2 = a8VarArr[i];
                int i3 = etb.Hi;
                a8Var2.d(etb.v0(i3, this.H0), etb.v0(i3, this.H0));
            }
            i++;
        }
    }

    @Override // yx0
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
    public final void R0(z77 z77Var, boolean z) {
        boolean z2;
        float f;
        int i;
        k20 k20Var = this.I1;
        if (k20Var != null) {
            if (k20Var.x) {
                i = (int) (z77Var.L0() * k20Var.getProgress());
            } else {
                if (this.x2 >= 0.0f) {
                    int i2 = this.w2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        k20Var.e(z, z77Var.b0);
                    } else {
                        k20Var.e(z, this.x2);
                    }
                    f = 1.0f;
                    if (!this.f2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                            if (MediaController.z().m0) {
                                f = ud4.H(this.a).u(this.q2, z77Var.b0);
                            }
                            this.e2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        uua uuaVar = this.d2;
                        uuaVar.m.i = f * 1000.0f;
                        uuaVar.h();
                    }
                    if (z2) {
                        i = z77Var.i0;
                    } else {
                        i = (int) (z77Var.L0() * k20Var.getProgress());
                        z77Var.i0 = i;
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
                this.J1.l(gl.h0(i, false, false), false);
            }
            k20Var.g(z77Var);
        }
    }

    public final void S0() {
        int i = wja.O0;
        r7 r7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = etb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(etb.v0(i2, this.H0));
                etb.F1(r7Var.getBackground(), etb.v0(i2, this.H0) & 436207615, true);
                r7Var.setContentDescription(ue6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (wja.J0) {
            if (i == 0) {
                r7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                r7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!wja.K0) {
            r7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            r7Var.setIcon(R.drawable.player_new_order);
        } else {
            r7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !wja.J0 && !wja.K0) {
            int i3 = etb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(etb.v0(i3, this.H0));
            etb.F1(r7Var.getBackground(), etb.v0(etb.i6, this.H0), true);
            r7Var.setContentDescription(ue6.M0(2131754781, null));
            return;
        }
        int i4 = etb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(etb.v0(i4, this.H0));
        etb.F1(r7Var.getBackground(), etb.v0(i4, this.H0) & 436207615, true);
        if (i != 0) {
            r7Var.setContentDescription(ue6.M0(2131754782, null));
        } else if (wja.J0) {
            r7Var.setContentDescription(ue6.M0(2131745037, null));
        } else {
            r7Var.setContentDescription(ue6.M0(2131745741, null));
        }
    }

    public final void T0() {
        I0(this.T1, wja.J0);
        I0(this.U1, wja.K0);
        I0(this.S1, wja.O0 == 1);
        I0(this.R1, wja.O0 == 2);
    }

    public final void U0() {
        int v0 = etb.v0(this.j2 ? etb.a7 : etb.h5, this.H0);
        if (v0 != this.J2) {
            this.J2 = v0;
            o0(v0);
        }
        int v02 = etb.v0(etb.Nj, this.H0);
        x10 x10Var = this.z1;
        if (x10Var != null) {
            x10Var.h(v02, "Triangle 3");
            x10Var.h(v02, "Triangle 4");
            x10Var.h(v02, "Rectangle 4");
        }
        y10 y10Var = this.A1;
        if (y10Var != null) {
            y10Var.h(v02, "Triangle 3");
            y10Var.h(v02, "Triangle 4");
            y10Var.h(v02, "Rectangle 4");
        }
        k20 k20Var = this.I1;
        if (k20Var != null) {
            k20Var.setOuterColor(etb.v0(etb.Mj, this.H0));
        }
        boolean z = false;
        r7 r7Var = this.K1;
        if (r7Var != null) {
            float f = MediaController.z().r0;
            int v03 = etb.v0(!A0(f, 1.0f) ? etb.Hi : etb.x7, this.H0);
            yta ytaVar = this.L1;
            if (ytaVar != null) {
                ytaVar.a.u(v03);
                Paint paint = ytaVar.b;
                if (paint != null) {
                    paint.setColor(v03);
                }
            }
            etb.F1(r7Var.getBackground(), v03 & 436207615, true);
            int i = 0;
            while (true) {
                a8[] a8VarArr = this.O1;
                if (i >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i] != null) {
                    int v04 = etb.v0(A0(f, P2[i]) ? etb.Hi : etb.E8, this.H0);
                    a8VarArr[i].d(v04, v04);
                }
                i++;
            }
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            z10 z10Var = this.F1;
            if (z10Var != null && z10Var.b()) {
                z = true;
            }
            int v05 = etb.v0(etb.E8, this.H0);
            int v06 = etb.v0(etb.F8, this.H0);
            int i2 = etb.Fi;
            a8Var.e(v05, v06, etb.v0(i2, this.H0), z);
            this.E1.setSelectorColor((z10Var == null || !z10Var.b()) ? etb.v0(etb.i6, this.H0) : etb.p1(0.1f, etb.v0(i2, this.H0)));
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
        ne0 ne0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        i20 i20Var;
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null) {
            if (!z) {
                this.n2 = null;
                return;
            }
        } else if (z77Var.I3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = z77Var == this.n2;
            this.n2 = z77Var;
            long j = z77Var.T;
            r7 r7Var = this.C1;
            if (j != 0 || z77Var.e1() <= -2000000000) {
                r7Var.setVisibility(4);
            } else {
                r7Var.setVisibility(0);
            }
            long B0 = z77.B0(z77Var.k);
            long j2 = z77Var.F0() != null ? z77Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && fg7.s1(this.a).E2(B0)) || fg7.s1(this.a).E2(z77.B0(z77Var.k)) || z77Var.k.noforwards;
            if (z3 != this.o2) {
                this.o2 = z3;
                v10 v10Var = this.t1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) v10Var.getLayoutParams();
                layoutParams.height = gl.M(((z3 || D0()) ? 0 : 52) + or7.I2);
                v10Var.setLayoutParams(layoutParams);
                View view = this.k1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = gl.M(or7.I2 + ((D0() || z3) ? 0 : 52));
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
            String str2 = z77Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(z77Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                ud4.H(this.a);
                file = ud4.O(z77Var.k, false, true);
            }
            Object[] objArr2 = wja.x0 && ((int) z77.B0(z77Var.k)) != 0 && z77Var.I3();
            boolean exists = file.exists();
            ImageView imageView2 = this.V1;
            k20 k20Var = this.I1;
            q76 q76Var = this.H1;
            if (exists || objArr2 == true) {
                sr3.q(this.a).v(this);
                q76Var.setVisibility(4);
                k20Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String S0 = z77Var.S0();
                sr3.q(this.a).a(S0, null, this);
                Float s = hq5.z().s(S0);
                q76Var.a(false, s != null ? s.floatValue() : 0.0f);
                q76Var.setVisibility(0);
                k20Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            R0(z77Var, !z2);
            i20 i20Var2 = this.x1;
            ne0 ne0Var2 = !z2 ? i20Var2.a[!i20Var2.b ? 1 : 0] : i20Var2.a[i20Var2.b ? 1 : 0];
            r00 r00Var = MediaController.z().E0;
            if (!z2) {
                AnimatorSet animatorSet = i20Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                i20Var2.c = new AnimatorSet();
                boolean z4 = i20Var2.b;
                boolean z5 = !z4;
                i20Var2.b = z5;
                ne0[] ne0VarArr = i20Var2.a;
                ne0 ne0Var3 = ne0VarArr[z4 ? 1 : 0];
                ne0 ne0Var4 = ne0VarArr[z5 ? 1 : 0];
                boolean B = ne0Var3.getImageReceiver().B();
                ne0Var4.setAlpha(B ? 1.0f : 0.0f);
                ne0Var4.setScaleX(0.8f);
                ne0Var4.setScaleY(0.8f);
                ne0Var4.setVisibility(0);
                if (B) {
                    ne0Var3.bringToFront();
                } else {
                    ne0Var3.setVisibility(8);
                    ne0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(q53.g);
                ofFloat.addUpdateListener(new n20(objArr == true ? 1 : 0, ne0Var4, B));
                if (B) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ne0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(q53.i);
                    ofFloat2.addUpdateListener(new kk(ne0Var3, ne0Var4, b));
                    ofFloat2.addListener(new h0(ne0Var3, (byte) 16));
                    i20Var = i20Var2;
                    i20Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    i20Var = i20Var2;
                    i20Var.c.play(ofFloat);
                }
                i20Var.c.start();
            }
            if (r00Var == null || (bitmap = r00Var.o) == null) {
                this.q2 = ud4.s(null, z77Var.F0());
                this.f2 = false;
                String u0 = z77Var.u0(false);
                iq5 C0 = C0(z77Var);
                if (TextUtils.isEmpty(u0)) {
                    ne0Var = ne0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (C0 != null) {
                        ne0Var.i(1, 0L, null, C0, z77Var, null, null, null);
                    } else {
                        str = null;
                        ne0Var.setImageDrawable(null);
                        ne0Var.invalidate();
                    }
                } else {
                    iq5 g = iq5.g(u0);
                    ne0Var = ne0Var2;
                    imageView = imageView2;
                    i = 8;
                    ne0Var.i(1, 0L, g, C0, z77Var, null, null, null);
                }
                str = null;
                ne0Var.invalidate();
            } else {
                ne0Var2.setImageBitmap(bitmap);
                this.q2 = null;
                this.f2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.z().G();
            ck8 ck8Var = this.W1;
            if (G) {
                ck8Var.a(false, true);
                imageView.setContentDescription(ue6.M0(2131754925, str));
            } else {
                ck8Var.a(true, true);
                imageView.setContentDescription(ue6.M0(2131754926, str));
            }
            String y1 = z77Var.y1(true);
            String w1 = z77Var.w1(true);
            this.y1.setText(y1);
            this.B1.setText(w1);
            zf7 G1 = fg7.s1(this.a).G1();
            this.u1.setLoading(G1.c);
            J0(G1.b.contains(Long.valueOf(j2)));
            int L0 = (int) z77Var.L0();
            this.t2 = L0;
            TextView textView = this.P1;
            if (textView != null) {
                textView.setText(L0 != 0 ? gl.h0(L0, false, false) : "-:--");
            }
            r7 r7Var2 = this.K1;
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
                arrayList2.add((z77) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((z77) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    z77 z77Var2 = (z77) arrayList2.get(i5);
                    iq5 C02 = C0(z77Var2);
                    if (C02 != null) {
                        if (C02.g != null) {
                            hq5 z7 = hq5.z();
                            z7.s.c(new lp5(z7, C02.g, (byte) 4));
                        } else {
                            ud4.H(this.a).X(C02, z77Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // yx0
    public final boolean d0(View view) {
        v10 v10Var = this.X1;
        if (view != v10Var) {
            return false;
        }
        v10Var.layout(0, 0, v10Var.getMeasuredWidth(), v10Var.getMeasuredHeight());
        return true;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t20 t20Var;
        z77 messageObject;
        t20 t20Var2;
        z77 messageObject2;
        z77 z77Var;
        int i3 = or7.h2;
        int i4 = or7.f2;
        int i5 = or7.g2;
        a20 a20Var = this.n1;
        if (i == i3 || i == i5 || i == i4) {
            V0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = a20Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = a20Var.getChildAt(i6);
                    if ((childAt instanceof t20) && (messageObject = (t20Var = (t20) childAt).getMessageObject()) != null && (z77.Q4(messageObject.k) || messageObject.I3())) {
                        t20Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.z().v0 != null) {
                    if (MediaController.z().G()) {
                        N0();
                    } else if (this.w2 == 1 && this.x2 != -1.0f) {
                        p1 p1Var = this.D2;
                        gl.r(p1Var);
                        this.A2 = 0L;
                        p1Var.run();
                        this.x2 = -1.0f;
                    }
                }
            } else {
                if (((z77) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = a20Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = a20Var.getChildAt(i7);
                    if ((childAt2 instanceof t20) && (messageObject2 = (t20Var2 = (t20) childAt2).getMessageObject()) != null && (z77.Q4(messageObject2.k) || messageObject2.I3())) {
                        t20Var2.b(false, true);
                    }
                }
            }
            gi2 gi2Var = this.D1;
            if (gi2Var != null) {
                gi2Var.a(fo.w());
                return;
            }
            return;
        }
        if (i == or7.e2) {
            z77 z77Var2 = MediaController.z().v0;
            if (z77Var2 == null || !z77Var2.I3()) {
                return;
            }
            R0(z77Var2, false);
            return;
        }
        if (i == or7.M4) {
            Q0(true);
            return;
        }
        int i8 = or7.K0;
        r20 r20Var = this.p1;
        if (i == i8) {
            this.l2 = MediaController.z().R0;
            this.m2 = MediaController.z().S0;
            r20Var.f();
            return;
        }
        if (i == or7.L0) {
            this.l2 = MediaController.z().R0;
            this.m2 = MediaController.z().S0;
            r20Var.f();
            if (wja.K0) {
                a20Var.G0();
                int intValue = ((Integer) objArr[0]).intValue();
                a86 a86Var = this.o1;
                a86Var.K0();
                int M0 = a86Var.M0();
                if (M0 != -1) {
                    View m = a86Var.m(M0);
                    a86Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == or7.Y1) {
            if (((String) objArr[0]).equals(this.q2)) {
                V0(false);
                this.f2 = true;
                return;
            }
            return;
        }
        if (i != or7.X1) {
            if (i == or7.W3) {
                V0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.q2) || (z77Var = MediaController.z().v0) == null) {
            return;
        }
        if (!this.f2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                r13 = MediaController.z().m0 ? ud4.H(this.a).u(this.q2, z77Var.b0) : 1.0f;
                this.e2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            uua uuaVar = this.d2;
            uuaVar.m.i = r13 * 1000.0f;
            uuaVar.h();
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        or7.f(this.a).n(this, or7.f2);
        or7.f(this.a).n(this, or7.g2);
        or7.f(this.a).n(this, or7.h2);
        or7.f(this.a).n(this, or7.e2);
        or7.f(this.a).n(this, or7.Y1);
        or7.f(this.a).n(this, or7.X1);
        or7.f(this.a).n(this, or7.K0);
        or7.f(this.a).n(this, or7.L0);
        or7.f(this.a).n(this, or7.W3);
        or7.e().n(this, or7.M4);
        sr3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override // yx0
    public final boolean e0(View view) {
        v10 v10Var = this.X1;
        if (view != v10Var) {
            return false;
        }
        px0 px0Var = this.c;
        v10Var.measure(View.MeasureSpec.makeMeasureSpec(px0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(px0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // qr3
    public final int getObserverTag() {
        return this.u2;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        this.H1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // yx0
    public final void l0() {
        super.l0();
        try {
            if (this.a2 != null && this.Q1 != null && this.C1 != null && this.H1 != null) {
                z0();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && yn2.h(etb.v0(etb.h5, this.H0)) > 0.699999988079071d;
                if (z != this.B2) {
                    this.B2 = z;
                    gl.m3(this, z);
                }
            }
        } catch (Exception e3) {
            zd4.g(e3, true);
        }
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        h20 h20Var = this.i1;
        if (h20Var != null && h20Var.o0) {
            h20Var.r(true);
        } else if (this.X1.getTag() != null) {
            L0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        super.show();
        O2 = this;
    }

    public final void updateColors() {
        r7 r7Var = this.K1;
        if (r7Var != null) {
            int v0 = etb.v0(!A0(MediaController.z().r0, 1.0f) ? etb.Hi : etb.x7, this.H0);
            yta ytaVar = this.L1;
            if (ytaVar != null) {
                ytaVar.a.u(v0);
                Paint paint = ytaVar.b;
                if (paint != null) {
                    paint.setColor(v0);
                }
            }
            r7Var.setBackground(etb.f0(v0 & 436207615, 1, gl.M(14.0f)));
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            z10 z10Var = this.F1;
            boolean z = z10Var != null && z10Var.b();
            int v02 = etb.v0(etb.E8, this.H0);
            int v03 = etb.v0(etb.F8, this.H0);
            int i = etb.Fi;
            a8Var.e(v02, v03, etb.v0(i, this.H0), z);
            this.E1.setSelectorColor((z10Var == null || !z10Var.b()) ? etb.v0(etb.i6, this.H0) : etb.p1(0.1f, etb.v0(i, this.H0)));
        }
    }

    @Override // yx0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.Ij));
        hashSet.add(Integer.valueOf(etb.Mj));
        hashSet.add(Integer.valueOf(etb.Lj));
        hashSet.add(Integer.valueOf(etb.Zd));
        hashSet.add(Integer.valueOf(etb.ae));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.md));
        hashSet.add(Integer.valueOf(etb.ld));
        hashSet.add(Integer.valueOf(etb.af));
        hashSet.add(Integer.valueOf(etb.Ec));
        hashSet.add(Integer.valueOf(etb.Ze));
    }

    public final hx5 y0(hx5 hx5Var, z77 z77Var) {
        zf7 G1 = fg7.s1(this.a).G1();
        TLRPC.Document F0 = z77Var.F0();
        long j = F0 != null ? F0.id : 0L;
        hx5 M = hx5Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, ue6.M0(2131753741, null), new jo1(hx5Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, ue6.M0(2131753898, null), new o10(this, z77Var, hx5Var, b), !G1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, ue6.M0(2131753895, null), new o10(this, z77Var, hx5Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, ue6.M0(2131753899, null), new o10(this, z77Var, hx5Var, (byte) 2), false);
        M.k();
        M.p(12, gl.M(200.0f), ue6.M0(2131753900, null));
        return M;
    }

    public final void z0() {
        r7 r7Var = this.Q1;
        int v0 = etb.v0(((Integer) r7Var.getTag()).intValue(), this.H0);
        int v02 = etb.v0(etb.Nj, this.H0);
        int v03 = etb.v0(etb.i6, this.H0);
        if (!this.K2 || v0 != this.L2) {
            this.L2 = v0;
            r7Var.setIconColor(v0);
        }
        boolean z = this.K2;
        r7 r7Var2 = this.C1;
        if (!z || v02 != this.M2) {
            this.M2 = v02;
            r7Var2.setIconColor(v02);
        }
        if (!this.K2 || v03 != this.N2) {
            this.N2 = v03;
            etb.F1(r7Var.getBackground(), v03, true);
            etb.F1(r7Var2.getBackground(), v03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(etb.v0(etb.Mj, this.H0));
        T0();
        int i = etb.G8;
        r7Var.I(etb.v0(i, this.H0));
        int i2 = etb.E8;
        r7Var2.O(etb.v0(i2, this.H0), false);
        r7Var2.O(etb.v0(i2, this.H0), true);
        r7Var2.I(etb.v0(i, this.H0));
    }

    @Override // qr3
    public final void B(boolean z) {
    }

    @Override // qr3
    public final void O(String str) {
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
