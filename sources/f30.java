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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f30 extends ky0 implements zr7, ks3 {
    public static f30 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final l20 A1;
    public long A2;
    public final w20 B1;
    public boolean B2;
    public final r7 C1;
    public float C2;
    public final ti2 D1;
    public final p1 D2;
    public a8 E1;
    public q20 E2;
    public final m20 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final k86 H1;
    public final s20 H2;
    public final x20 I1;
    public ValueAnimator I2;
    public final tra J1;
    public int J2;
    public final r7 K1;
    public boolean K2;
    public final qua L1;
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
    public final rk8 W1;
    public final i20 X1;
    public final af0 Y1;
    public final r7 Z1;
    public final r7 a2;
    public boolean b2;
    public final View[] c2;
    public final mva d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final u20 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public tg7 l2;
    public boolean m1;
    public ArrayList m2;
    public final n20 n1;
    public s87 n2;
    public final u86 o1;
    public boolean o2;
    public final e30 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final i20 t1;
    public int t2;
    public final a61 u1;
    public final int u2;
    public final a61 v1;
    public final LaunchActivity v2;
    public final hy5 w1;
    public int w2;
    public final v20 x1;
    public float x2;
    public final w20 y1;
    public int y2;
    public final k20 z1;
    public long z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f30(Activity activity, final rtb rtbVar) {
        super(1, rtbVar, (Context) activity, true);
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
        this.H2 = new s20(this);
        this.n = true;
        F();
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            i = s87Var.K1;
            this.a = i;
        } else {
            i = xgc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = ms3.q(i).k();
        ds7.f(this.a).b(this, ds7.f2);
        ds7.f(this.a).b(this, ds7.g2);
        ds7.f(this.a).b(this, ds7.h2);
        ds7.f(this.a).b(this, ds7.e2);
        ds7.f(this.a).b(this, ds7.Y1);
        ds7.f(this.a).b(this, ds7.X1);
        ds7.f(this.a).b(this, ds7.K0);
        ds7.f(this.a).b(this, ds7.L0);
        ds7.f(this.a).b(this, ds7.W3);
        ds7.e().b(this, ds7.M4);
        t20 t20Var = new t20(this, activity);
        this.b = t20Var;
        final byte b2 = 0;
        t20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        u20 u20Var = new u20(this, activity, rtbVar, b2);
        this.i1 = u20Var;
        u20Var.setBackgroundColor(0);
        u20Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = wtb.Fj;
        uub.l(u20Var, 1, i3, rtbVar);
        uub.l(u20Var, 3, wtb.Ej, rtbVar);
        uub.l(u20Var, 5, i3, rtbVar);
        uub.l(u20Var, 6, wtb.Gj, rtbVar);
        u20Var.setOccupyStatusBar(true);
        r6 w = u20Var.w();
        w.setLayoutParams(sye.e(-1, -1, ds7.D1));
        View view = new View(activity);
        this.h1 = view;
        uub.h(wtb.h5, rtbVar, view);
        u20Var.addView(view, 0, sye.e(-1, -1, ds7.D1));
        view.setAlpha(0.0f);
        u20Var.setAlpha(0.0f);
        u20Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.k1 = view3;
        uub.h(wtb.V5, rtbVar, view3);
        i20 i20Var = new i20(this, activity, (byte) 2);
        this.t1 = i20Var;
        v20 v20Var = new v20(this, activity);
        this.x1 = v20Var;
        i20Var.addView(v20Var, sye.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        w20 w20Var = new w20(this, activity, activity, b2);
        this.y1 = w20Var;
        i20Var.addView(w20Var, sye.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        w20 w20Var2 = new w20(this, activity, activity, b);
        this.B1 = w20Var2;
        i20Var.addView(w20Var2, sye.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        x20 x20Var = new x20(this, activity, rtbVar);
        this.I1 = x20Var;
        x20Var.setLineWidth(4);
        x20Var.setDelegate(new ks9((Object) this, (byte) 7));
        x20Var.setReportChanges(true);
        i20Var.addView(x20Var, sye.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        mva mvaVar = new mva(new on4(0.0f));
        nva nvaVar = new nva();
        nvaVar.b(750.0f);
        nvaVar.a(1.0f);
        mvaVar.m = nvaVar;
        mvaVar.b(new f20(this, b2));
        this.d2 = mvaVar;
        k86 k86Var = new k86(activity);
        this.H1 = k86Var;
        k86Var.setVisibility(4);
        uub.h(wtb.Kj, rtbVar, k86Var);
        k86Var.setProgressColor(wtb.v0(wtb.Mj, this.H0));
        i20Var.addView(k86Var, sye.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        tra traVar = new tra(activity);
        this.J1 = traVar;
        traVar.setTextSize(12);
        traVar.l("0:00", false);
        int i4 = wtb.Jj;
        uub.W(traVar, i4, rtbVar);
        traVar.setImportantForAccessibility(2);
        i20Var.addView(traVar, sye.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        uub.X(textView, i4, rtbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        i20Var.addView(textView, sye.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, wtb.v0(i4, this.H0), false, rtbVar);
        this.K1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-ol.M(224.0f));
        r7Var.setContentDescription(of6.M0(2131754800, null));
        r7Var.setDelegate(new s10(this, b2));
        qua quaVar = new qua();
        this.L1 = quaVar;
        r7Var.setIcon(quaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), rtbVar);
        this.M1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new t10(this, b2));
        a8VarArr[0] = r7Var.e(0, R.drawable.msg_speed_slow, of6.M0(2131744909, null));
        a8VarArr[1] = r7Var.e(1, R.drawable.msg_speed_normal, of6.M0(2131744910, null));
        a8VarArr[2] = r7Var.e(2, R.drawable.msg_speed_medium, of6.M0(2131744911, null));
        a8VarArr[3] = r7Var.e(3, R.drawable.msg_speed_fast, of6.M0(2131744913, null));
        a8VarArr[4] = r7Var.e(4, R.drawable.msg_speed_veryfast, of6.M0(2131744907, null));
        a8VarArr[5] = r7Var.e(5, R.drawable.msg_speed_superfast, of6.M0(2131744908, null));
        if (ol.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(ol.M(8.0f));
        r7Var.setAdditionalYOffset(-ol.M(400.0f));
        r7Var.setShowedFromBottom(true);
        i20Var.addView(r7Var, sye.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, rtbVar, b));
        Q0(false);
        i20 i20Var2 = new i20(this, activity, b2);
        i20Var.addView(i20Var2, sye.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, rtbVar);
        this.Q1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-ol.M(166.0f));
        int i5 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i5, this.H0), 1, ol.M(18.0f));
        qub M = uub.M(i5);
        r7Var2.setBackground(f0);
        uub.j(r7Var2, f0, null, M, rtbVar);
        i20Var2.addView(r7Var2, sye.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: u10
            public final /* synthetic */ f30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b3 = b2;
                f30 f30Var = this.b;
                switch (b3) {
                    case 0:
                        f30Var.T0();
                        f30Var.Q1.U(null, null);
                        break;
                    default:
                        m20 m20Var = f30Var.F1;
                        s87 s87Var2 = MediaController.y().v0;
                        if (s87Var2 != null) {
                            char c = 1;
                            by5 J = by5.J(f30Var.c, f30Var.H0, view4, true);
                            by5 y0 = f30Var.y0(J, s87Var2);
                            byte b4 = 0;
                            if (!f30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, of6.M0(2131753901, null), new z10(J, y0, b4), !f30Var.o2);
                                if (!f30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, of6.M0(2131750539, null), new a20(f30Var, J, b4), !f30Var.o2);
                            J.l(R.drawable.msg_shareout, of6.M0(2131745174, null), new a20(f30Var, J, c == true ? 1 : 0), !f30Var.o2);
                            J.l(R.drawable.msg_message, of6.M0(2131745057, null), new a20(f30Var, J, (byte) 2), s87Var2.e1() > 0);
                            if (f30Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                f30Var.E1 = a8Var;
                                a8Var.j(of6.M0(2131743230, null), R.drawable.menu_video_chromecast, null);
                                f30Var.E1.setOnClickListener(new t(f30Var, J, (byte) 20));
                                ol.C2(m20Var);
                                f30Var.E1.addView(m20Var, 0, sye.c(-1.0f, -1));
                                f30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new a20(f30Var, J, (byte) 3), of6.M0(2131746359, null), f30Var.D0(), true);
                            J.a0(ol.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.R1 = r7Var2.e(3, R.drawable.player_new_repeatone, of6.M0(2131745987, null));
        this.S1 = r7Var2.e(4, R.drawable.player_new_repeatall, of6.M0(2131745990, null));
        r7Var2.a(-1).getLayoutParams().height = ol.M(4.0f);
        this.T1 = r7Var2.e(2, R.drawable.player_new_shuffle, of6.M0(2131745037, null));
        r7Var2.a(-1).getLayoutParams().height = ol.M(4.0f);
        this.U1 = r7Var2.e(1, R.drawable.player_new_order, of6.M0(2131745741, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new s10(this, b));
        int i6 = wtb.Nj;
        int v0 = wtb.v0(i6, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        k20 k20Var = new k20(this, activity, scaledTouchSlop);
        this.z1 = k20Var;
        viewArr[1] = k20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k20Var.setScaleType(scaleType);
        k20Var.f(R.raw.player_prev, 20, 20, null);
        k20Var.h(v0, "Triangle 3");
        k20Var.h(v0, "Triangle 4");
        k20Var.h(v0, "Rectangle 4");
        eg0 f02 = wtb.f0(wtb.v0(i5, this.H0), 1, ol.M(22.0f));
        qub M2 = uub.M(i5);
        k20Var.setBackground(f02);
        uub.j(k20Var, f02, null, M2, rtbVar);
        i20Var2.addView(k20Var, sye.e(48, 48, 51));
        k20Var.setContentDescription(of6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        rk8 rk8Var = new rk8(28);
        this.W1 = rk8Var;
        imageView.setImageDrawable(rk8Var);
        rk8Var.a(!MediaController.y().F(), false);
        uub.s(imageView, i6, rtbVar, PorterDuff.Mode.MULTIPLY);
        eg0 f03 = wtb.f0(wtb.v0(i5, this.H0), 1, ol.M(24.0f));
        qub M3 = uub.M(i5);
        imageView.setBackground(f03);
        uub.j(imageView, f03, null, M3, rtbVar);
        i20Var2.addView(imageView, sye.e(48, 48, 51));
        imageView.setOnClickListener(new v10((byte) 0));
        l20 l20Var = new l20(this, activity, scaledTouchSlop);
        this.A1 = l20Var;
        viewArr[3] = l20Var;
        l20Var.setScaleType(scaleType);
        l20Var.f(R.raw.player_prev, 20, 20, null);
        l20Var.h(v0, "Triangle 3");
        l20Var.h(v0, "Triangle 4");
        l20Var.h(v0, "Rectangle 4");
        l20Var.setRotation(180.0f);
        eg0 f04 = wtb.f0(wtb.v0(i5, this.H0), 1, ol.M(22.0f));
        qub M4 = uub.M(i5);
        l20Var.setBackground(f04);
        uub.j(l20Var, f04, null, M4, rtbVar);
        i20Var2.addView(l20Var, sye.e(48, 48, 51));
        l20Var.setContentDescription(of6.M0(2131747968, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, rtbVar);
        this.C1 = r7Var3;
        viewArr[4] = r7Var3;
        ti2 ti2Var = new ti2(activity, R.drawable.ic_ab_other, rtbVar);
        this.D1 = ti2Var;
        r7Var3.setIcon(ti2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-ol.M(197.0f));
        final byte b3 = 1;
        eg0 f05 = wtb.f0(wtb.v0(i5, this.H0), 1, ol.M(18.0f));
        qub M5 = uub.M(i5);
        r7Var3.setBackground(f05);
        uub.j(r7Var3, f05, null, M5, rtbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: u10
            public final /* synthetic */ f30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                f30 f30Var = this.b;
                switch (b32) {
                    case 0:
                        f30Var.T0();
                        f30Var.Q1.U(null, null);
                        break;
                    default:
                        m20 m20Var = f30Var.F1;
                        s87 s87Var2 = MediaController.y().v0;
                        if (s87Var2 != null) {
                            char c = 1;
                            by5 J = by5.J(f30Var.c, f30Var.H0, view4, true);
                            by5 y0 = f30Var.y0(J, s87Var2);
                            byte b4 = 0;
                            if (!f30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, of6.M0(2131753901, null), new z10(J, y0, b4), !f30Var.o2);
                                if (!f30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, of6.M0(2131750539, null), new a20(f30Var, J, b4), !f30Var.o2);
                            J.l(R.drawable.msg_shareout, of6.M0(2131745174, null), new a20(f30Var, J, c == true ? 1 : 0), !f30Var.o2);
                            J.l(R.drawable.msg_message, of6.M0(2131745057, null), new a20(f30Var, J, (byte) 2), s87Var2.e1() > 0);
                            if (f30Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                f30Var.E1 = a8Var;
                                a8Var.j(of6.M0(2131743230, null), R.drawable.menu_video_chromecast, null);
                                f30Var.E1.setOnClickListener(new t(f30Var, J, (byte) 20));
                                ol.C2(m20Var);
                                f30Var.E1.addView(m20Var, 0, sye.c(-1.0f, -1));
                                f30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new a20(f30Var, J, (byte) 3), of6.M0(2131746359, null), f30Var.D0(), true);
                            J.a0(ol.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        i20Var2.addView(r7Var3, sye.e(48, 48, 51));
        m20 m20Var = new m20(this, activity, (byte) 0);
        this.F1 = m20Var;
        this.G1 = true;
        try {
            m20Var.setRouteSelector(ie1.c(activity).a());
        } catch (Exception e) {
            ue4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        ti2 ti2Var2 = this.D1;
        if (ti2Var2 != null) {
            ti2Var2.a(so.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new s10(this, (byte) 2));
        this.C1.setContentDescription(of6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, sye.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        uub.s(imageView2, wtb.W5, rtbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, sye.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i8 = wtb.X5;
        uub.X(textView2, i8, rtbVar);
        textView2.setGravity(17);
        textView2.setText(of6.M0(2131747961, null));
        textView2.setTypeface(ol.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
        linearLayout.addView(textView2, sye.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        uub.X(textView3, i8, rtbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
        linearLayout.addView(textView3, sye.t(-2, -2, 17, 0, 6, 0, 0));
        n20 n20Var = new n20(this, activity);
        this.n1 = n20Var;
        n20Var.setClipToPadding(false);
        getContext();
        u86 u86Var = new u86(1, false);
        this.o1 = u86Var;
        n20Var.setLayoutManager(u86Var);
        n20Var.setHorizontalScrollBarEnabled(false);
        n20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(n20Var, sye.e(-1, -1, 51));
        e30 e30Var = new e30(this, activity);
        this.p1 = e30Var;
        n20Var.setAdapter(e30Var);
        uub.l(n20Var, 21, wtb.A5, rtbVar);
        n20Var.setOnItemClickListener(new m5((byte) 1));
        n20Var.setOnItemLongClickListener(new s10(this, (byte) 3));
        n20Var.setOnScrollListener(new y(this, (byte) 5));
        a61 a61Var = new a61(rtbVar, activity, true);
        a61Var.setRoundRadius(24);
        this.u1 = a61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new mo2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) of6.M0(2131753910, null));
        a61Var.setText(spannableStringBuilder);
        a61Var.setOnClickListener(new View.OnClickListener(this) { // from class: h20
            public final /* synthetic */ f30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                rtb rtbVar2 = rtbVar;
                f30 f30Var = this.b;
                switch (b5) {
                    case 0:
                        s87 s87Var2 = MediaController.y().v0;
                        if (s87Var2 != null && f30Var.v2 != null) {
                            f30Var.G0(s87Var2, true, new rc((byte) 10), false);
                            f30Var.J0(true);
                            wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, rtbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        s87 s87Var3 = MediaController.y().v0;
                        if (s87Var3 != null && f30Var.v2 != null) {
                            f30Var.G0(s87Var3, false, new rc((byte) 10), false);
                            f30Var.J0(false);
                            wt2.v(null, 2131753896, new b41((FrameLayout) f30Var.b, rtbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(a61Var, sye.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        a61 a61Var2 = new a61(rtbVar, activity, true);
        a61Var2.setRoundRadius(24);
        a61Var2.e();
        this.v1 = a61Var2;
        a61Var2.setText(of6.M0(2131753902, null));
        a61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: h20
            public final /* synthetic */ f30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                rtb rtbVar2 = rtbVar;
                f30 f30Var = this.b;
                switch (b52) {
                    case 0:
                        s87 s87Var2 = MediaController.y().v0;
                        if (s87Var2 != null && f30Var.v2 != null) {
                            f30Var.G0(s87Var2, true, new rc((byte) 10), false);
                            f30Var.J0(true);
                            wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, rtbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        s87 s87Var3 = MediaController.y().v0;
                        if (s87Var3 != null && f30Var.v2 != null) {
                            f30Var.G0(s87Var3, false, new rc((byte) 10), false);
                            f30Var.J0(false);
                            wt2.v(null, 2131753896, new b41((FrameLayout) f30Var.b, rtbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(a61Var2, sye.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        tg7 tg7Var = MediaController.y().R0;
        this.l2 = tg7Var;
        boolean z = tg7Var != null;
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = D0();
        this.m2 = MediaController.y().S0;
        if (D0()) {
            r6Var = w;
            this.Z1 = r6Var.a(8, R.drawable.msg_add);
        } else {
            r6Var = w;
        }
        r7 a = r6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new o20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(of6.M0(2131745551, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(of6.M0(2131745551, null));
        int i9 = wtb.Fj;
        uub.X(searchField, i9, rtbVar);
        uub.D(searchField, wtb.Jj, rtbVar);
        uub.l(searchField, 30, i9, rtbVar);
        if (z) {
            n20Var.y1();
            o0(wtb.v0(wtb.a7, rtbVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            s20 s20Var = this.H2;
            u20 u20Var2 = this.i1;
            s20Var.getClass();
            s20Var.b(u20Var2, 0.0f);
        }
        boolean z2 = this.m2.size() > 1;
        e30Var.h = z2;
        if (z2) {
            n20Var.setVisibility(0);
            n20Var.setTranslationY(0.0f);
        } else {
            n20Var.setVisibility(8);
            n20Var.setTranslationY(ol.q.y);
        }
        e30Var.f();
        this.i1.setTitle(of6.M0(2131753937, null));
        tg7 tg7Var2 = this.l2;
        if (tg7Var2 != null) {
            long j = tg7Var2.b;
            long e2 = xgc.h(this.a).e();
            u20 u20Var3 = this.i1;
            if (j == e2) {
                u20Var3.setTitle(of6.M0(2131746357, null));
            } else {
                u20Var3.setTitle(of6.a0(null, null, 2131746358, uh3.s(this.l2.b)));
            }
        } else if (s87Var != null && MediaController.y().D0 == null) {
            long B0 = s87.B0(s87Var.k);
            boolean B = uh3.B(B0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = yg7.s1(i10).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = yg7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(ix2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == xgc.h(i10).e()) {
                long P1 = s87Var.P1();
                u20 u20Var4 = this.i1;
                if (P1 == 2666000) {
                    u20Var4.setTitle(of6.M0(2131754237, null));
                } else {
                    u20Var4.setTitle(of6.M0(2131745616, null));
                }
            } else {
                boolean D = uh3.D(B0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User X12 = yg7.s1(i11).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(ix2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = yg7.s1(i11).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            a61Var.setVisibility(8);
            a61Var2.setVisibility(8);
            hy5 hy5Var = new hy5(new p20(this, (byte) 0));
            this.w1 = hy5Var;
            hy5Var.h(n20Var);
        }
        this.b.addView(this.t1, sye.e(-1, ((D0() || this.o2) ? 0 : 52) + ds7.I2, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, ol.f1(), 83));
        ((FrameLayout.LayoutParams) this.t1.getLayoutParams()).height = ol.M(((D0() || this.o2) ? 0 : 52) + ds7.I2);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = ol.M(ds7.I2 + ((D0() || this.o2) ? 0 : 52));
        this.b.addView(this.j1, sye.c(3.0f, -1));
        this.b.addView(this.i1);
        i20 i20Var3 = new i20(this, activity, (byte) 1);
        this.X1 = i20Var3;
        i20Var3.setAlpha(0.0f);
        i20Var3.setVisibility(4);
        this.c.addView(i20Var3);
        af0 af0Var = new af0(activity);
        this.Y1 = af0Var;
        af0Var.setAspectFit(true);
        af0Var.setRoundRadius(ol.M(8.0f));
        af0Var.setScaleX(0.9f);
        af0Var.setScaleY(0.9f);
        i20Var3.addView(af0Var, sye.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && e30Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        O0();
    }

    public static boolean A0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static cr5 C0(s87 s87Var) {
        TLRPC.Document F0 = s87Var.F0();
        TLRPC.PhotoSize x = F0 != null ? pe4.x(F0.thumbs, 360, false, null, false) : null;
        if (!(x instanceof TLRPC.TL_photoSize) && !(x instanceof TLRPC.TL_photoSizeProgressive)) {
            x = null;
        }
        if (x != null) {
            return cr5.c(x, F0);
        }
        String u0 = s87Var.u0(true);
        if (u0 != null) {
            return cr5.g(u0);
        }
        return null;
    }

    public final void B0(s87 s87Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = xgc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = ig4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        rl3 rl3Var = new rl3(j);
        if (s87Var.e1() >= 0) {
            t = ig4.t(s87Var);
            tL_document = null;
        } else {
            if (!(s87Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) s87Var.F0();
            t = null;
        }
        rl3Var.E2 = new au((Object) this, (Object) t, (Object) tL_document, (Object) s87Var, (byte) 1);
        launchActivity.t0(rl3Var);
        dismiss();
    }

    public final boolean D0() {
        tg7 tg7Var = this.l2;
        return tg7Var != null && tg7Var.b == xgc.h(this.a).e();
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        s87 s87Var = MediaController.y().v0;
        if (s87Var == null || (launchActivity = this.v2) == null) {
            return;
        }
        if (i == 1) {
            B0(s87Var);
            return;
        }
        if (i == 2) {
            K0(s87Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                F0(s87Var);
                return;
            }
            if (i == 6) {
                aj2.z().P(MediaController.y().w());
                this.F1.performClick();
                return;
            } else {
                if (i == 7) {
                    G0(s87Var, false, new w10(this, s87Var, b), false);
                    return;
                }
                if (i == 8) {
                    b7a b7aVar = new b7a(getContext(), true, null, new y10(this, b), null);
                    b7aVar.Y1 = true;
                    b7aVar.Q1 = false;
                    b7aVar.f2.O(true);
                    b7aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = xgc.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = s87.B0(s87Var.k);
        if (uh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (uh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = yg7.s1(this.a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", s87Var.e1());
        ds7.f(this.a).k(ds7.s, new Object[0]);
        launchActivity.u0(new bw1(bundle), false, false);
        dismiss();
    }

    public final void F0(s87 s87Var) {
        if (Build.VERSION.SDK_INT <= 28 || d21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = pe4.C(s87Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = s87Var.S0();
        }
        String str = C;
        String str2 = s87Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !cq1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            pe4.H(this.a);
            str2 = pe4.O(s87Var.k, false, true).toString();
        }
        String str3 = s87Var.F0() != null ? s87Var.F0().mime_type : "";
        MediaController.f0(str2, this.v2, 3, str, str3, new y10(this, b));
    }

    public final void G0(s87 s87Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = s87Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new c20(this, z2, s87Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H0(boolean z) {
        s87 s87Var = MediaController.y().v0;
        boolean z2 = false;
        if (s87Var != null) {
            if (z) {
                n20 n20Var = this.n1;
                int childCount = n20Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = n20Var.getChildAt(i);
                    if (!(childAt instanceof g30) || ((g30) childAt).getMessageObject() != s87Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.m2.indexOf(s87Var);
            if (this.k2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = lka.J0;
                z2 = true;
                u86 u86Var = this.o1;
                if (z3) {
                    u86Var.m0(indexOf);
                    return true;
                }
                u86Var.m0(this.m2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void I0(a8 a8Var, boolean z) {
        if (z) {
            int i = wtb.Oj;
            a8Var.setTextColor(wtb.v0(i, this.H0));
            a8Var.setIconColor(wtb.v0(i, this.H0));
        } else {
            int i2 = wtb.E8;
            a8Var.setTextColor(wtb.v0(i2, this.H0));
            a8Var.setIconColor(wtb.v0(i2, this.H0));
        }
    }

    public final void J0(final boolean z) {
        boolean D0 = D0();
        a61 a61Var = this.v1;
        a61 a61Var2 = this.u1;
        if (D0 || this.o2) {
            a61Var2.setVisibility(8);
            a61Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        a61Var2.setVisibility(0);
        a61Var.setVisibility(0);
        ViewPropertyAnimator duration = a61Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        j63 j63Var = j63.h;
        duration.setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: x10
            public final /* synthetic */ f30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                f30 f30Var = this.b;
                switch (b2) {
                    case 0:
                        f30Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        f30Var.v1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        a61Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: x10
            public final /* synthetic */ f30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                f30 f30Var = this.b;
                switch (b22) {
                    case 0:
                        f30Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        f30Var.v1.setVisibility(z2 ? 0 : 8);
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
    public final void K0(s87 s87Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(s87Var.k.attachPath)) {
                file = new File(s87Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                pe4.H(this.a);
                file = pe4.O(s87Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.v2);
                alertDialog$Builder.a.S = of6.M0(R.string.AppName, null);
                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                alertDialog$Builder.a.U = of6.M0(2131746932, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(s87Var.t1());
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
            this.v2.startActivityForResult(Intent.createChooser(intent, of6.M0(2131745174, null)), 500);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // ky0
    public final int L() {
        i20 i20Var = this.t1;
        if (i20Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return i20Var.getMeasuredHeight() + this.r0;
        }
        int M = ol.M(13.0f);
        int translationY = (int) (this.n1.getTranslationY() + ((this.p2 - this.r0) - M));
        if (this.r0 + translationY < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
            float M2 = ol.M(4.0f) + M;
            translationY -= (int) ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + ol.m);
    }

    public final void L0(boolean z, boolean z2) {
        byte b = 1;
        af0 af0Var = this.Y1;
        i20 i20Var = this.X1;
        if (z) {
            if (i20Var.getVisibility() == 0 || this.b2) {
                return;
            }
            i20Var.setTag(1);
            v20 v20Var = this.x1;
            af0Var.setImageBitmap(v20Var.a[v20Var.b ? 1 : 0].getImageReceiver().n());
            this.b2 = true;
            vz9.d(new t10(this, b));
            i20Var.setVisibility(0);
            i20Var.animate().alpha(1.0f).setDuration(180L).setListener(new r20(this, (byte) 0)).start();
            af0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (i20Var.getVisibility() != 0) {
            return;
        }
        i20Var.setTag(null);
        if (z2) {
            this.b2 = true;
            i20Var.animate().alpha(0.0f).setDuration(180L).setListener(new r20(this, b)).start();
            af0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            i20Var.setAlpha(0.0f);
            i20Var.setVisibility(4);
            af0Var.setImageBitmap(null);
            af0Var.setScaleX(0.9f);
            af0Var.setScaleY(0.9f);
        }
    }

    public final void M0(g30 g30Var, s87 s87Var) {
        byte b = 1;
        by5 J = by5.J(this.c, this.H0, g30Var, true);
        byte b2 = 3;
        if (D0()) {
            J.l(R.drawable.msg_forward, of6.M0(2131750539, null), new b20(this, J, s87Var, b2), !this.o2);
            J.l(R.drawable.msg_shareout, of6.M0(2131745174, null), new b20(this, J, s87Var, (byte) 4), !this.o2);
            J.b(R.drawable.msg_delete, of6.M0(2131751555, null), new b20(this, s87Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, of6.M0(2131753901, null), new z10(J, y0(J, s87Var), b), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, of6.M0(2131750539, null), new b20(this, J, s87Var, (byte) 6), !this.o2);
            J.l(R.drawable.msg_share, of6.M0(2131745174, null), new b20(this, J, s87Var, (byte) 7), !this.o2);
            J.l(R.drawable.msg_view_file, of6.M0(2131745057, null), new w10(this, s87Var, b), s87Var.e1() > 0);
        }
        J.Y(of6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void N0() {
        if (this.w2 == 1) {
            this.z2 = System.currentTimeMillis();
            this.x2 = MediaController.y().v0.b0;
            p1 p1Var = this.D2;
            ol.r(p1Var);
            ol.d3(p1Var);
        }
    }

    public final void O0() {
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.t1.getVisibility() == 0 ? ol.M(150.0f) : -ol.M(30.0f))) / 2);
    }

    @Override // ky0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        r10 r10Var = new r10(this, (byte) 0);
        int i = wtb.Fj;
        arrayList.add(new wub(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.Jj;
        arrayList.add(new wub(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (vub) null, wtb.h5));
        arrayList.add(new wub(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Mj));
        int i3 = wtb.w7;
        r7 r7Var = this.K1;
        arrayList.add(new wub(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.x7));
        int i4 = wtb.Nj;
        r7 r7Var2 = this.Q1;
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i4));
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, wtb.Oj));
        int i5 = wtb.E8;
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i5));
        int i6 = wtb.G8;
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i6));
        r7 r7Var3 = this.C1;
        arrayList.add(new wub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i4));
        arrayList.add(new wub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i5));
        arrayList.add(new wub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, i6));
        k20 k20Var = this.z1;
        arrayList.add(new wub(k20Var, new k79[]{k20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new wub(k20Var, new k79[]{k20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new wub(k20Var, new k79[]{k20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = wtb.i6;
        arrayList.add(new wub(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        arrayList.add(new wub(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        l20 l20Var = this.A1;
        arrayList.add(new wub(l20Var, new k79[]{l20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new wub(l20Var, new k79[]{l20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new wub(l20Var, new k79[]{l20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new wub(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        int i8 = wtb.X5;
        arrayList.add(new wub(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i8));
        arrayList.add(new wub(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i8));
        arrayList.add(new wub(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        w20 w20Var = this.y1;
        arrayList.add(new wub(w20Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(w20Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        w20 w20Var2 = this.B1;
        arrayList.add(new wub(w20Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(w20Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.zj));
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
        n20 n20Var = this.n1;
        if (n20Var.getChildCount() <= 0) {
            int paddingTop = n20Var.getPaddingTop();
            this.p2 = paddingTop;
            n20Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = n20Var.getChildAt(0);
        vb9 vb9Var = (vb9) n20Var.H(childAt);
        int top = childAt instanceof g30 ? childAt.getTop() : childAt.getBottom();
        int M = ol.M(7.0f);
        if (top < ol.M(7.0f) || vb9Var == null || vb9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= ol.M(12.0f);
        u20 u20Var = this.i1;
        Object tag = u20Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                u20Var.setTag(num);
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
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(u20Var, (Property<u20, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u20Var, this.H2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.h1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.r2.setDuration(320L);
                this.r2.setInterpolator(j63.h);
                this.r2.addListener(new r20(this, b));
                this.r2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n20Var.getLayoutParams();
            A = z00.A(11.0f, layoutParams.topMargin - ol.m, top);
            if (this.p2 != A) {
                this.p2 = A;
                n20Var.setTopGlowOffset((A - layoutParams.topMargin) - ol.m);
                this.b.invalidate();
            }
            int M2 = ol.M(13.0f);
            min = this.r0 + ((int) (n20Var.getTranslationY() + ((this.p2 - this.r0) - M2))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - r0) - this.r0) / (ol.M(4.0f) + M2)) : 1.0f;
            this.C2 = min;
            if (min <= 0.5f && lo2.h(wtb.v0(wtb.h5, this.H0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.B2) {
                this.B2 = z2;
                ol.m3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            u20Var.setTag(num);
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
            this.r2.setInterpolator(j63.h);
            this.r2.addListener(new r20(this, b2));
            this.r2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) n20Var.getLayoutParams();
        A = z00.A(11.0f, layoutParams2.topMargin - ol.m, top);
        if (this.p2 != A) {
        }
        int M22 = ol.M(13.0f);
        if (this.r0 + ((int) (n20Var.getTranslationY() + ((this.p2 - this.r0) - M22))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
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
            a8[] a8VarArr = this.O1;
            if (i >= a8VarArr.length) {
                return;
            }
            if (z2 || !A0(f, P2[i])) {
                a8 a8Var = a8VarArr[i];
                int i2 = wtb.E8;
                a8Var.d(wtb.v0(i2, this.H0), wtb.v0(i2, this.H0));
            } else {
                a8 a8Var2 = a8VarArr[i];
                int i3 = wtb.Hi;
                a8Var2.d(wtb.v0(i3, this.H0), wtb.v0(i3, this.H0));
            }
            i++;
        }
    }

    @Override // ky0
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
    
        if (org.telegram.messenger.MediaController.y().F() == false) goto L14;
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
    public final void R0(s87 s87Var, boolean z) {
        boolean z2;
        float f;
        int i;
        x20 x20Var = this.I1;
        if (x20Var != null) {
            if (x20Var.x) {
                i = (int) (s87Var.L0() * x20Var.getProgress());
            } else {
                if (this.x2 >= 0.0f) {
                    int i2 = this.w2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        x20Var.e(z, s87Var.b0);
                    } else {
                        x20Var.e(z, this.x2);
                    }
                    f = 1.0f;
                    if (!this.f2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                            if (MediaController.y().m0) {
                                f = pe4.H(this.a).u(this.q2, s87Var.b0);
                            }
                            this.e2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        mva mvaVar = this.d2;
                        mvaVar.m.i = f * 1000.0f;
                        mvaVar.h();
                    }
                    if (z2) {
                        i = s87Var.i0;
                    } else {
                        i = (int) (s87Var.L0() * x20Var.getProgress());
                        s87Var.i0 = i;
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
                this.J1.l(ol.h0(i, false, false), false);
            }
            x20Var.g(s87Var);
        }
    }

    public final void S0() {
        int i = lka.N0;
        r7 r7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = wtb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(wtb.v0(i2, this.H0));
                wtb.F1(r7Var.getBackground(), wtb.v0(i2, this.H0) & 436207615, true);
                r7Var.setContentDescription(of6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (lka.I0) {
            if (i == 0) {
                r7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                r7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!lka.J0) {
            r7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            r7Var.setIcon(R.drawable.player_new_order);
        } else {
            r7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !lka.I0 && !lka.J0) {
            int i3 = wtb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(wtb.v0(i3, this.H0));
            wtb.F1(r7Var.getBackground(), wtb.v0(wtb.i6, this.H0), true);
            r7Var.setContentDescription(of6.M0(2131754781, null));
            return;
        }
        int i4 = wtb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(wtb.v0(i4, this.H0));
        wtb.F1(r7Var.getBackground(), wtb.v0(i4, this.H0) & 436207615, true);
        if (i != 0) {
            r7Var.setContentDescription(of6.M0(2131754782, null));
        } else if (lka.I0) {
            r7Var.setContentDescription(of6.M0(2131745037, null));
        } else {
            r7Var.setContentDescription(of6.M0(2131745741, null));
        }
    }

    public final void T0() {
        I0(this.T1, lka.I0);
        I0(this.U1, lka.J0);
        I0(this.S1, lka.N0 == 1);
        I0(this.R1, lka.N0 == 2);
    }

    public final void U0() {
        int v0 = wtb.v0(this.j2 ? wtb.a7 : wtb.h5, this.H0);
        if (v0 != this.J2) {
            this.J2 = v0;
            o0(v0);
        }
        int v02 = wtb.v0(wtb.Nj, this.H0);
        k20 k20Var = this.z1;
        if (k20Var != null) {
            k20Var.h(v02, "Triangle 3");
            k20Var.h(v02, "Triangle 4");
            k20Var.h(v02, "Rectangle 4");
        }
        l20 l20Var = this.A1;
        if (l20Var != null) {
            l20Var.h(v02, "Triangle 3");
            l20Var.h(v02, "Triangle 4");
            l20Var.h(v02, "Rectangle 4");
        }
        x20 x20Var = this.I1;
        if (x20Var != null) {
            x20Var.setOuterColor(wtb.v0(wtb.Mj, this.H0));
        }
        boolean z = false;
        r7 r7Var = this.K1;
        if (r7Var != null) {
            float f = MediaController.y().r0;
            int v03 = wtb.v0(!A0(f, 1.0f) ? wtb.Hi : wtb.x7, this.H0);
            qua quaVar = this.L1;
            if (quaVar != null) {
                quaVar.a.u(v03);
                Paint paint = quaVar.b;
                if (paint != null) {
                    paint.setColor(v03);
                }
            }
            wtb.F1(r7Var.getBackground(), v03 & 436207615, true);
            int i = 0;
            while (true) {
                a8[] a8VarArr = this.O1;
                if (i >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i] != null) {
                    int v04 = wtb.v0(A0(f, P2[i]) ? wtb.Hi : wtb.E8, this.H0);
                    a8VarArr[i].d(v04, v04);
                }
                i++;
            }
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            m20 m20Var = this.F1;
            if (m20Var != null && m20Var.b()) {
                z = true;
            }
            int v05 = wtb.v0(wtb.E8, this.H0);
            int v06 = wtb.v0(wtb.F8, this.H0);
            int i2 = wtb.Fi;
            a8Var.e(v05, v06, wtb.v0(i2, this.H0), z);
            this.E1.setSelectorColor((m20Var == null || !m20Var.b()) ? wtb.v0(wtb.i6, this.H0) : wtb.p1(0.1f, wtb.v0(i2, this.H0)));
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
        af0 af0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        v20 v20Var;
        s87 s87Var = MediaController.y().v0;
        if (s87Var == null) {
            if (!z) {
                this.n2 = null;
                return;
            }
        } else if (s87Var.I3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = s87Var == this.n2;
            this.n2 = s87Var;
            long j = s87Var.T;
            r7 r7Var = this.C1;
            if (j != 0 || s87Var.e1() <= -2000000000) {
                r7Var.setVisibility(4);
            } else {
                r7Var.setVisibility(0);
            }
            long B0 = s87.B0(s87Var.k);
            long j2 = s87Var.F0() != null ? s87Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && yg7.s1(this.a).D2(B0)) || yg7.s1(this.a).D2(s87.B0(s87Var.k)) || s87Var.k.noforwards;
            if (z3 != this.o2) {
                this.o2 = z3;
                i20 i20Var = this.t1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i20Var.getLayoutParams();
                layoutParams.height = ol.M(((z3 || D0()) ? 0 : 52) + ds7.I2);
                i20Var.setLayoutParams(layoutParams);
                View view = this.k1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = ol.M(ds7.I2 + ((D0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                r7Var.u(1);
                r7Var.u(2);
                r7Var.u(5);
                r7Var.u(6);
                r7Var.setAdditionalYOffset(-ol.M(16.0f));
            } else {
                r7Var.S(1);
                r7Var.S(2);
                r7Var.S(5);
                r7Var.setAdditionalYOffset(-ol.M(197.0f));
            }
            String str2 = s87Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(s87Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                pe4.H(this.a);
                file = pe4.O(s87Var.k, false, true);
            }
            Object[] objArr2 = lka.w0 && ((int) s87.B0(s87Var.k)) != 0 && s87Var.I3();
            boolean exists = file.exists();
            ImageView imageView2 = this.V1;
            x20 x20Var = this.I1;
            k86 k86Var = this.H1;
            if (exists || objArr2 == true) {
                ms3.q(this.a).v(this);
                k86Var.setVisibility(4);
                x20Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String S0 = s87Var.S0();
                ms3.q(this.a).a(S0, null, this);
                Float s = br5.z().s(S0);
                k86Var.a(false, s != null ? s.floatValue() : 0.0f);
                k86Var.setVisibility(0);
                x20Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            R0(s87Var, !z2);
            v20 v20Var2 = this.x1;
            af0 af0Var2 = !z2 ? v20Var2.a[!v20Var2.b ? 1 : 0] : v20Var2.a[v20Var2.b ? 1 : 0];
            e10 e10Var = MediaController.y().E0;
            if (!z2) {
                AnimatorSet animatorSet = v20Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                v20Var2.c = new AnimatorSet();
                boolean z4 = v20Var2.b;
                boolean z5 = !z4;
                v20Var2.b = z5;
                af0[] af0VarArr = v20Var2.a;
                af0 af0Var3 = af0VarArr[z4 ? 1 : 0];
                af0 af0Var4 = af0VarArr[z5 ? 1 : 0];
                boolean B = af0Var3.getImageReceiver().B();
                af0Var4.setAlpha(B ? 1.0f : 0.0f);
                af0Var4.setScaleX(0.8f);
                af0Var4.setScaleY(0.8f);
                af0Var4.setVisibility(0);
                if (B) {
                    af0Var3.bringToFront();
                } else {
                    af0Var3.setVisibility(8);
                    af0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(j63.g);
                ofFloat.addUpdateListener(new a30(objArr == true ? 1 : 0, af0Var4, B));
                if (B) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(af0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(j63.i);
                    ofFloat2.addUpdateListener(new sk(af0Var3, af0Var4, b));
                    ofFloat2.addListener(new h0(af0Var3, (byte) 16));
                    v20Var = v20Var2;
                    v20Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    v20Var = v20Var2;
                    v20Var.c.play(ofFloat);
                }
                v20Var.c.start();
            }
            if (e10Var == null || (bitmap = e10Var.o) == null) {
                this.q2 = pe4.s(null, s87Var.F0());
                this.f2 = false;
                String u0 = s87Var.u0(false);
                cr5 C0 = C0(s87Var);
                if (TextUtils.isEmpty(u0)) {
                    af0Var = af0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (C0 != null) {
                        af0Var.i(1, 0L, null, C0, s87Var, null, null, null);
                    } else {
                        str = null;
                        af0Var.setImageDrawable(null);
                        af0Var.invalidate();
                    }
                } else {
                    cr5 g = cr5.g(u0);
                    af0Var = af0Var2;
                    imageView = imageView2;
                    i = 8;
                    af0Var.i(1, 0L, g, C0, s87Var, null, null, null);
                }
                str = null;
                af0Var.invalidate();
            } else {
                af0Var2.setImageBitmap(bitmap);
                this.q2 = null;
                this.f2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean F = MediaController.y().F();
            rk8 rk8Var = this.W1;
            if (F) {
                rk8Var.a(false, true);
                imageView.setContentDescription(of6.M0(2131754925, str));
            } else {
                rk8Var.a(true, true);
                imageView.setContentDescription(of6.M0(2131754926, str));
            }
            String y1 = s87Var.y1(true);
            String w1 = s87Var.w1(true);
            this.y1.setText(y1);
            this.B1.setText(w1);
            sg7 G1 = yg7.s1(this.a).G1();
            this.u1.setLoading(G1.c);
            J0(G1.b.contains(Long.valueOf(j2)));
            int L0 = (int) s87Var.L0();
            this.t2 = L0;
            TextView textView = this.P1;
            if (textView != null) {
                textView.setText(L0 != 0 ? ol.h0(L0, false, false) : "-:--");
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
                arrayList2.add((s87) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((s87) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    s87 s87Var2 = (s87) arrayList2.get(i5);
                    cr5 C02 = C0(s87Var2);
                    if (C02 != null) {
                        if (C02.g != null) {
                            br5 z6 = br5.z();
                            z6.s.c(new fq5(z6, C02.g, (byte) 4));
                        } else {
                            pe4.H(this.a).X(C02, s87Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // ky0
    public final boolean d0(View view) {
        i20 i20Var = this.X1;
        if (view != i20Var) {
            return false;
        }
        i20Var.layout(0, 0, i20Var.getMeasuredWidth(), i20Var.getMeasuredHeight());
        return true;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        g30 g30Var;
        s87 messageObject;
        g30 g30Var2;
        s87 messageObject2;
        s87 s87Var;
        int i3 = ds7.h2;
        int i4 = ds7.f2;
        int i5 = ds7.g2;
        n20 n20Var = this.n1;
        if (i == i3 || i == i5 || i == i4) {
            V0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = n20Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = n20Var.getChildAt(i6);
                    if ((childAt instanceof g30) && (messageObject = (g30Var = (g30) childAt).getMessageObject()) != null && (s87.Q4(messageObject.k) || messageObject.I3())) {
                        g30Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.y().v0 != null) {
                    if (MediaController.y().F()) {
                        N0();
                    } else if (this.w2 == 1 && this.x2 != -1.0f) {
                        p1 p1Var = this.D2;
                        ol.r(p1Var);
                        this.A2 = 0L;
                        p1Var.run();
                        this.x2 = -1.0f;
                    }
                }
            } else {
                if (((s87) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = n20Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = n20Var.getChildAt(i7);
                    if ((childAt2 instanceof g30) && (messageObject2 = (g30Var2 = (g30) childAt2).getMessageObject()) != null && (s87.Q4(messageObject2.k) || messageObject2.I3())) {
                        g30Var2.b(false, true);
                    }
                }
            }
            ti2 ti2Var = this.D1;
            if (ti2Var != null) {
                ti2Var.a(so.w());
                return;
            }
            return;
        }
        if (i == ds7.e2) {
            s87 s87Var2 = MediaController.y().v0;
            if (s87Var2 == null || !s87Var2.I3()) {
                return;
            }
            R0(s87Var2, false);
            return;
        }
        if (i == ds7.M4) {
            Q0(true);
            return;
        }
        int i8 = ds7.K0;
        e30 e30Var = this.p1;
        if (i == i8) {
            this.l2 = MediaController.y().R0;
            this.m2 = MediaController.y().S0;
            e30Var.f();
            return;
        }
        if (i == ds7.L0) {
            this.l2 = MediaController.y().R0;
            this.m2 = MediaController.y().S0;
            e30Var.f();
            if (lka.J0) {
                n20Var.G0();
                int intValue = ((Integer) objArr[0]).intValue();
                u86 u86Var = this.o1;
                u86Var.K0();
                int M0 = u86Var.M0();
                if (M0 != -1) {
                    View m = u86Var.m(M0);
                    u86Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == ds7.Y1) {
            if (((String) objArr[0]).equals(this.q2)) {
                V0(false);
                this.f2 = true;
                return;
            }
            return;
        }
        if (i != ds7.X1) {
            if (i == ds7.W3) {
                V0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.q2) || (s87Var = MediaController.y().v0) == null) {
            return;
        }
        if (!this.f2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                r13 = MediaController.y().m0 ? pe4.H(this.a).u(this.q2, s87Var.b0) : 1.0f;
                this.e2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            mva mvaVar = this.d2;
            mvaVar.m.i = r13 * 1000.0f;
            mvaVar.h();
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        ds7.f(this.a).n(this, ds7.f2);
        ds7.f(this.a).n(this, ds7.g2);
        ds7.f(this.a).n(this, ds7.h2);
        ds7.f(this.a).n(this, ds7.e2);
        ds7.f(this.a).n(this, ds7.Y1);
        ds7.f(this.a).n(this, ds7.X1);
        ds7.f(this.a).n(this, ds7.K0);
        ds7.f(this.a).n(this, ds7.L0);
        ds7.f(this.a).n(this, ds7.W3);
        ds7.e().n(this, ds7.M4);
        ms3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override // ky0
    public final boolean e0(View view) {
        i20 i20Var = this.X1;
        if (view != i20Var) {
            return false;
        }
        by0 by0Var = this.c;
        i20Var.measure(View.MeasureSpec.makeMeasureSpec(by0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(by0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // ks3
    public final int getObserverTag() {
        return this.u2;
    }

    @Override // ks3
    public final void h(long j, long j2) {
        this.H1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        try {
            if (this.a2 != null && this.Q1 != null && this.C1 != null && this.H1 != null) {
                z0();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && lo2.h(wtb.v0(wtb.h5, this.H0)) > 0.699999988079071d;
                if (z != this.B2) {
                    this.B2 = z;
                    ol.m3(this, z);
                }
            }
        } catch (Exception e3) {
            ue4.g(e3, true);
        }
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        u20 u20Var = this.i1;
        if (u20Var != null && u20Var.o0) {
            u20Var.r(true);
        } else if (this.X1.getTag() != null) {
            L0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // ky0, android.app.Dialog
    public final void show() {
        super.show();
        O2 = this;
    }

    public final void updateColors() {
        r7 r7Var = this.K1;
        if (r7Var != null) {
            int v0 = wtb.v0(!A0(MediaController.y().r0, 1.0f) ? wtb.Hi : wtb.x7, this.H0);
            qua quaVar = this.L1;
            if (quaVar != null) {
                quaVar.a.u(v0);
                Paint paint = quaVar.b;
                if (paint != null) {
                    paint.setColor(v0);
                }
            }
            r7Var.setBackground(wtb.f0(v0 & 436207615, 1, ol.M(14.0f)));
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            m20 m20Var = this.F1;
            boolean z = m20Var != null && m20Var.b();
            int v02 = wtb.v0(wtb.E8, this.H0);
            int v03 = wtb.v0(wtb.F8, this.H0);
            int i = wtb.Fi;
            a8Var.e(v02, v03, wtb.v0(i, this.H0), z);
            this.E1.setSelectorColor((m20Var == null || !m20Var.b()) ? wtb.v0(wtb.i6, this.H0) : wtb.p1(0.1f, wtb.v0(i, this.H0)));
        }
    }

    @Override // ky0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.Ij));
        hashSet.add(Integer.valueOf(wtb.Mj));
        hashSet.add(Integer.valueOf(wtb.Lj));
        hashSet.add(Integer.valueOf(wtb.Zd));
        hashSet.add(Integer.valueOf(wtb.ae));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.md));
        hashSet.add(Integer.valueOf(wtb.ld));
        hashSet.add(Integer.valueOf(wtb.af));
        hashSet.add(Integer.valueOf(wtb.Ec));
        hashSet.add(Integer.valueOf(wtb.Ze));
    }

    public final by5 y0(by5 by5Var, s87 s87Var) {
        sg7 G1 = yg7.s1(this.a).G1();
        TLRPC.Document F0 = s87Var.F0();
        long j = F0 != null ? F0.id : 0L;
        by5 M = by5Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, of6.M0(2131753741, null), new wo1(by5Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, of6.M0(2131753898, null), new b20(this, s87Var, by5Var, b), !G1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, of6.M0(2131753895, null), new b20(this, s87Var, by5Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, of6.M0(2131753899, null), new b20(this, s87Var, by5Var, (byte) 2), false);
        M.k();
        M.p(12, ol.M(200.0f), of6.M0(2131753900, null));
        return M;
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        r7 r7Var = this.Q1;
        int v0 = wtb.v0(((Integer) r7Var.getTag()).intValue(), this.H0);
        int v02 = wtb.v0(wtb.Nj, this.H0);
        int v03 = wtb.v0(wtb.i6, this.H0);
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
            wtb.F1(r7Var.getBackground(), v03, true);
            wtb.F1(r7Var2.getBackground(), v03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(wtb.v0(wtb.Mj, this.H0));
        T0();
        int i = wtb.G8;
        r7Var.I(wtb.v0(i, this.H0));
        int i2 = wtb.E8;
        r7Var2.O(wtb.v0(i2, this.H0), false);
        r7Var2.O(wtb.v0(i2, this.H0), true);
        r7Var2.I(wtb.v0(i, this.H0));
    }

    @Override // ks3
    public final void B(boolean z) {
    }

    @Override // ks3
    public final void O(String str) {
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }
}
