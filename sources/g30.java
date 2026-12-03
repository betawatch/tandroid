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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class g30 extends ly0 implements as7, ls3 {
    public static g30 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final m20 A1;
    public long A2;
    public final x20 B1;
    public boolean B2;
    public final r7 C1;
    public float C2;
    public final ui2 D1;
    public final p1 D2;
    public a8 E1;
    public r20 E2;
    public final n20 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final m86 H1;
    public final t20 H2;
    public final y20 I1;
    public ValueAnimator I2;
    public final ura J1;
    public int J2;
    public final r7 K1;
    public boolean K2;
    public final rua L1;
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
    public final sk8 W1;
    public final j20 X1;
    public final bf0 Y1;
    public final r7 Z1;
    public final r7 a2;
    public boolean b2;
    public final View[] c2;
    public final nva d2;
    public long e2;
    public boolean f2;
    public boolean g2;
    public final View h1;
    public int h2;
    public final v20 i1;
    public int i2;
    public final View j1;
    public final boolean j2;
    public final View k1;
    public final boolean k2;
    public boolean l1;
    public vg7 l2;
    public boolean m1;
    public ArrayList m2;
    public final o20 n1;
    public u87 n2;
    public final w86 o1;
    public boolean o2;
    public final f30 p1;
    public int p2;
    public final LinearLayout q1;
    public String q2;
    public final TextView r1;
    public AnimatorSet r2;
    public final TextView s1;
    public int s2;
    public final j20 t1;
    public int t2;
    public final b61 u1;
    public final int u2;
    public final b61 v1;
    public final LaunchActivity v2;
    public final jy5 w1;
    public int w2;
    public final w20 x1;
    public float x2;
    public final x20 y1;
    public int y2;
    public final l20 z1;
    public long z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g30(Activity activity, final stb stbVar) {
        super(1, stbVar, (Context) activity, true);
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
        this.H2 = new t20(this);
        this.n = true;
        F();
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null) {
            i = u87Var.K1;
            this.a = i;
        } else {
            i = ygc.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = ns3.q(i).k();
        es7.f(this.a).b(this, es7.f2);
        es7.f(this.a).b(this, es7.g2);
        es7.f(this.a).b(this, es7.h2);
        es7.f(this.a).b(this, es7.e2);
        es7.f(this.a).b(this, es7.Y1);
        es7.f(this.a).b(this, es7.X1);
        es7.f(this.a).b(this, es7.K0);
        es7.f(this.a).b(this, es7.L0);
        es7.f(this.a).b(this, es7.W3);
        es7.e().b(this, es7.M4);
        u20 u20Var = new u20(this, activity);
        this.b = u20Var;
        final byte b2 = 0;
        u20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        v20 v20Var = new v20(this, activity, stbVar, b2);
        this.i1 = v20Var;
        v20Var.setBackgroundColor(0);
        v20Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = wtb.Fj;
        uub.l(v20Var, 1, i3, stbVar);
        uub.l(v20Var, 3, wtb.Ej, stbVar);
        uub.l(v20Var, 5, i3, stbVar);
        uub.l(v20Var, 6, wtb.Gj, stbVar);
        v20Var.setOccupyStatusBar(true);
        r6 w = v20Var.w();
        w.setLayoutParams(sye.e(-1, -1, es7.D1));
        View view = new View(activity);
        this.h1 = view;
        uub.h(wtb.h5, stbVar, view);
        v20Var.addView(view, 0, sye.e(-1, -1, es7.D1));
        view.setAlpha(0.0f);
        v20Var.setAlpha(0.0f);
        v20Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.k1 = view3;
        uub.h(wtb.V5, stbVar, view3);
        j20 j20Var = new j20(this, activity, (byte) 2);
        this.t1 = j20Var;
        w20 w20Var = new w20(this, activity);
        this.x1 = w20Var;
        j20Var.addView(w20Var, sye.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        x20 x20Var = new x20(this, activity, activity, b2);
        this.y1 = x20Var;
        j20Var.addView(x20Var, sye.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        x20 x20Var2 = new x20(this, activity, activity, b);
        this.B1 = x20Var2;
        j20Var.addView(x20Var2, sye.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        y20 y20Var = new y20(this, activity, stbVar);
        this.I1 = y20Var;
        y20Var.setLineWidth(4);
        y20Var.setDelegate(new ls9((Object) this, (byte) 7));
        y20Var.setReportChanges(true);
        j20Var.addView(y20Var, sye.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        nva nvaVar = new nva(new qn4(0.0f));
        ova ovaVar = new ova();
        ovaVar.b(750.0f);
        ovaVar.a(1.0f);
        nvaVar.m = ovaVar;
        nvaVar.b(new g20(this, b2));
        this.d2 = nvaVar;
        m86 m86Var = new m86(activity);
        this.H1 = m86Var;
        m86Var.setVisibility(4);
        uub.h(wtb.Kj, stbVar, m86Var);
        m86Var.setProgressColor(wtb.v0(wtb.Mj, this.H0));
        j20Var.addView(m86Var, sye.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        ura uraVar = new ura(activity);
        this.J1 = uraVar;
        uraVar.setTextSize(12);
        uraVar.l("0:00", false);
        int i4 = wtb.Jj;
        uub.W(uraVar, i4, stbVar);
        uraVar.setImportantForAccessibility(2);
        j20Var.addView(uraVar, sye.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        uub.X(textView, i4, stbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        j20Var.addView(textView, sye.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, wtb.v0(i4, this.H0), false, stbVar);
        this.K1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-pl.M(224.0f));
        r7Var.setContentDescription(qf6.M0(2131754800, null));
        r7Var.setDelegate(new t10(this, b2));
        rua ruaVar = new rua();
        this.L1 = ruaVar;
        r7Var.setIcon(ruaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), stbVar);
        this.M1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new u10(this, b2));
        a8VarArr[0] = r7Var.e(0, R.drawable.msg_speed_slow, qf6.M0(2131744907, null));
        a8VarArr[1] = r7Var.e(1, R.drawable.msg_speed_normal, qf6.M0(2131744908, null));
        a8VarArr[2] = r7Var.e(2, R.drawable.msg_speed_medium, qf6.M0(2131744909, null));
        a8VarArr[3] = r7Var.e(3, R.drawable.msg_speed_fast, qf6.M0(2131744911, null));
        a8VarArr[4] = r7Var.e(4, R.drawable.msg_speed_veryfast, qf6.M0(2131744905, null));
        a8VarArr[5] = r7Var.e(5, R.drawable.msg_speed_superfast, qf6.M0(2131744906, null));
        if (pl.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(pl.M(8.0f));
        r7Var.setAdditionalYOffset(-pl.M(400.0f));
        r7Var.setShowedFromBottom(true);
        j20Var.addView(r7Var, sye.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, stbVar, b));
        Q0(false);
        j20 j20Var2 = new j20(this, activity, b2);
        j20Var.addView(j20Var2, sye.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, stbVar);
        this.Q1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-pl.M(166.0f));
        int i5 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i5, this.H0), 1, pl.M(18.0f));
        qub M = uub.M(i5);
        r7Var2.setBackground(f0);
        uub.j(r7Var2, f0, null, M, stbVar);
        j20Var2.addView(r7Var2, sye.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: v10
            public final /* synthetic */ g30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b3 = b2;
                g30 g30Var = this.b;
                switch (b3) {
                    case 0:
                        g30Var.T0();
                        g30Var.Q1.U(null, null);
                        break;
                    default:
                        n20 n20Var = g30Var.F1;
                        u87 u87Var2 = MediaController.z().v0;
                        if (u87Var2 != null) {
                            char c = 1;
                            dy5 J = dy5.J(g30Var.c, g30Var.H0, view4, true);
                            dy5 y0 = g30Var.y0(J, u87Var2);
                            byte b4 = 0;
                            if (!g30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, qf6.M0(2131753901, null), new a20(J, y0, b4), !g30Var.o2);
                                if (!g30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, qf6.M0(2131750539, null), new b20(g30Var, J, b4), !g30Var.o2);
                            J.l(R.drawable.msg_shareout, qf6.M0(2131745172, null), new b20(g30Var, J, c == true ? 1 : 0), !g30Var.o2);
                            J.l(R.drawable.msg_message, qf6.M0(2131745055, null), new b20(g30Var, J, (byte) 2), u87Var2.f1() > 0);
                            if (g30Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                g30Var.E1 = a8Var;
                                a8Var.j(qf6.M0(2131743228, null), R.drawable.menu_video_chromecast, null);
                                g30Var.E1.setOnClickListener(new t(g30Var, J, (byte) 20));
                                pl.D2(n20Var);
                                g30Var.E1.addView(n20Var, 0, sye.c(-1.0f, -1));
                                g30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new b20(g30Var, J, (byte) 3), qf6.M0(2131746359, null), g30Var.D0(), true);
                            J.a0(pl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.R1 = r7Var2.e(3, R.drawable.player_new_repeatone, qf6.M0(2131745985, null));
        this.S1 = r7Var2.e(4, R.drawable.player_new_repeatall, qf6.M0(2131745988, null));
        r7Var2.a(-1).getLayoutParams().height = pl.M(4.0f);
        this.T1 = r7Var2.e(2, R.drawable.player_new_shuffle, qf6.M0(2131745035, null));
        r7Var2.a(-1).getLayoutParams().height = pl.M(4.0f);
        this.U1 = r7Var2.e(1, R.drawable.player_new_order, qf6.M0(2131745739, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new t10(this, b));
        int i6 = wtb.Nj;
        int v0 = wtb.v0(i6, this.H0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        l20 l20Var = new l20(this, activity, scaledTouchSlop);
        this.z1 = l20Var;
        viewArr[1] = l20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        l20Var.setScaleType(scaleType);
        l20Var.f(R.raw.player_prev, 20, 20, null);
        l20Var.h(v0, "Triangle 3");
        l20Var.h(v0, "Triangle 4");
        l20Var.h(v0, "Rectangle 4");
        fg0 f02 = wtb.f0(wtb.v0(i5, this.H0), 1, pl.M(22.0f));
        qub M2 = uub.M(i5);
        l20Var.setBackground(f02);
        uub.j(l20Var, f02, null, M2, stbVar);
        j20Var2.addView(l20Var, sye.e(48, 48, 51));
        l20Var.setContentDescription(qf6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        sk8 sk8Var = new sk8(28);
        this.W1 = sk8Var;
        imageView.setImageDrawable(sk8Var);
        sk8Var.a(!MediaController.z().G(), false);
        uub.s(imageView, i6, stbVar, PorterDuff.Mode.MULTIPLY);
        fg0 f03 = wtb.f0(wtb.v0(i5, this.H0), 1, pl.M(24.0f));
        qub M3 = uub.M(i5);
        imageView.setBackground(f03);
        uub.j(imageView, f03, null, M3, stbVar);
        j20Var2.addView(imageView, sye.e(48, 48, 51));
        imageView.setOnClickListener(new w10((byte) 0));
        m20 m20Var = new m20(this, activity, scaledTouchSlop);
        this.A1 = m20Var;
        viewArr[3] = m20Var;
        m20Var.setScaleType(scaleType);
        m20Var.f(R.raw.player_prev, 20, 20, null);
        m20Var.h(v0, "Triangle 3");
        m20Var.h(v0, "Triangle 4");
        m20Var.h(v0, "Rectangle 4");
        m20Var.setRotation(180.0f);
        fg0 f04 = wtb.f0(wtb.v0(i5, this.H0), 1, pl.M(22.0f));
        qub M4 = uub.M(i5);
        m20Var.setBackground(f04);
        uub.j(m20Var, f04, null, M4, stbVar);
        j20Var2.addView(m20Var, sye.e(48, 48, 51));
        m20Var.setContentDescription(qf6.M0(2131747968, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, stbVar);
        this.C1 = r7Var3;
        viewArr[4] = r7Var3;
        ui2 ui2Var = new ui2(activity, R.drawable.ic_ab_other, stbVar);
        this.D1 = ui2Var;
        r7Var3.setIcon(ui2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-pl.M(197.0f));
        final byte b3 = 1;
        fg0 f05 = wtb.f0(wtb.v0(i5, this.H0), 1, pl.M(18.0f));
        qub M5 = uub.M(i5);
        r7Var3.setBackground(f05);
        uub.j(r7Var3, f05, null, M5, stbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: v10
            public final /* synthetic */ g30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                g30 g30Var = this.b;
                switch (b32) {
                    case 0:
                        g30Var.T0();
                        g30Var.Q1.U(null, null);
                        break;
                    default:
                        n20 n20Var = g30Var.F1;
                        u87 u87Var2 = MediaController.z().v0;
                        if (u87Var2 != null) {
                            char c = 1;
                            dy5 J = dy5.J(g30Var.c, g30Var.H0, view4, true);
                            dy5 y0 = g30Var.y0(J, u87Var2);
                            byte b4 = 0;
                            if (!g30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, qf6.M0(2131753901, null), new a20(J, y0, b4), !g30Var.o2);
                                if (!g30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, qf6.M0(2131750539, null), new b20(g30Var, J, b4), !g30Var.o2);
                            J.l(R.drawable.msg_shareout, qf6.M0(2131745172, null), new b20(g30Var, J, c == true ? 1 : 0), !g30Var.o2);
                            J.l(R.drawable.msg_message, qf6.M0(2131745055, null), new b20(g30Var, J, (byte) 2), u87Var2.f1() > 0);
                            if (g30Var.G1) {
                                a8 a8Var = new a8(0, J.d, J.e, false, false);
                                J.c(a8Var);
                                g30Var.E1 = a8Var;
                                a8Var.j(qf6.M0(2131743228, null), R.drawable.menu_video_chromecast, null);
                                g30Var.E1.setOnClickListener(new t(g30Var, J, (byte) 20));
                                pl.D2(n20Var);
                                g30Var.E1.addView(n20Var, 0, sye.c(-1.0f, -1));
                                g30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new b20(g30Var, J, (byte) 3), qf6.M0(2131746359, null), g30Var.D0(), true);
                            J.a0(pl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        j20Var2.addView(r7Var3, sye.e(48, 48, 51));
        n20 n20Var = new n20(this, activity, (byte) 0);
        this.F1 = n20Var;
        this.G1 = true;
        try {
            n20Var.setRouteSelector(je1.c(activity).a());
        } catch (Exception e) {
            ve4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        ui2 ui2Var2 = this.D1;
        if (ui2Var2 != null) {
            ui2Var2.a(to.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new t10(this, (byte) 2));
        this.C1.setContentDescription(qf6.M0(2131754834, null));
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
        uub.s(imageView2, wtb.W5, stbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, sye.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i8 = wtb.X5;
        uub.X(textView2, i8, stbVar);
        textView2.setGravity(17);
        textView2.setText(qf6.M0(2131747961, null));
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
        linearLayout.addView(textView2, sye.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        uub.X(textView3, i8, stbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
        linearLayout.addView(textView3, sye.t(-2, -2, 17, 0, 6, 0, 0));
        o20 o20Var = new o20(this, activity);
        this.n1 = o20Var;
        o20Var.setClipToPadding(false);
        getContext();
        w86 w86Var = new w86(1, false);
        this.o1 = w86Var;
        o20Var.setLayoutManager(w86Var);
        o20Var.setHorizontalScrollBarEnabled(false);
        o20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(o20Var, sye.e(-1, -1, 51));
        f30 f30Var = new f30(this, activity);
        this.p1 = f30Var;
        o20Var.setAdapter(f30Var);
        uub.l(o20Var, 21, wtb.A5, stbVar);
        o20Var.setOnItemClickListener(new m5((byte) 1));
        o20Var.setOnItemLongClickListener(new t10(this, (byte) 3));
        o20Var.setOnScrollListener(new y(this, (byte) 5));
        b61 b61Var = new b61(stbVar, activity, true);
        b61Var.setRoundRadius(24);
        this.u1 = b61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new no2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qf6.M0(2131753910, null));
        b61Var.setText(spannableStringBuilder);
        b61Var.setOnClickListener(new View.OnClickListener(this) { // from class: i20
            public final /* synthetic */ g30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                stb stbVar2 = stbVar;
                g30 g30Var = this.b;
                switch (b5) {
                    case 0:
                        u87 u87Var2 = MediaController.z().v0;
                        if (u87Var2 != null && g30Var.v2 != null) {
                            g30Var.G0(u87Var2, true, new sc((byte) 10), false);
                            g30Var.J0(true);
                            zt2.v(null, 2131753897, new c41((FrameLayout) g30Var.b, stbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        u87 u87Var3 = MediaController.z().v0;
                        if (u87Var3 != null && g30Var.v2 != null) {
                            g30Var.G0(u87Var3, false, new sc((byte) 10), false);
                            g30Var.J0(false);
                            zt2.v(null, 2131753896, new c41((FrameLayout) g30Var.b, stbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(b61Var, sye.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        b61 b61Var2 = new b61(stbVar, activity, true);
        b61Var2.setRoundRadius(24);
        b61Var2.e();
        this.v1 = b61Var2;
        b61Var2.setText(qf6.M0(2131753902, null));
        b61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: i20
            public final /* synthetic */ g30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                stb stbVar2 = stbVar;
                g30 g30Var = this.b;
                switch (b52) {
                    case 0:
                        u87 u87Var2 = MediaController.z().v0;
                        if (u87Var2 != null && g30Var.v2 != null) {
                            g30Var.G0(u87Var2, true, new sc((byte) 10), false);
                            g30Var.J0(true);
                            zt2.v(null, 2131753897, new c41((FrameLayout) g30Var.b, stbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        u87 u87Var3 = MediaController.z().v0;
                        if (u87Var3 != null && g30Var.v2 != null) {
                            g30Var.G0(u87Var3, false, new sc((byte) 10), false);
                            g30Var.J0(false);
                            zt2.v(null, 2131753896, new c41((FrameLayout) g30Var.b, stbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(b61Var2, sye.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        vg7 vg7Var = MediaController.z().R0;
        this.l2 = vg7Var;
        boolean z = vg7Var != null;
        this.j2 = z;
        this.i1.n0 = z;
        this.k2 = D0();
        this.m2 = MediaController.z().S0;
        if (D0()) {
            r6Var = w;
            this.Z1 = r6Var.a(8, R.drawable.msg_add);
        } else {
            r6Var = w;
        }
        r7 a = r6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new p20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(qf6.M0(2131745549, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(qf6.M0(2131745549, null));
        int i9 = wtb.Fj;
        uub.X(searchField, i9, stbVar);
        uub.D(searchField, wtb.Jj, stbVar);
        uub.l(searchField, 30, i9, stbVar);
        if (z) {
            o20Var.y1();
            o0(wtb.v0(wtb.a7, stbVar));
            this.i1.setAlpha(1.0f);
            this.h1.setAlpha(0.0f);
            t20 t20Var = this.H2;
            v20 v20Var2 = this.i1;
            Float valueOf = Float.valueOf(0.0f);
            t20Var.getClass();
            t20Var.a(v20Var2, valueOf);
        }
        boolean z2 = this.m2.size() > 1;
        f30Var.h = z2;
        if (z2) {
            o20Var.setVisibility(0);
            o20Var.setTranslationY(0.0f);
        } else {
            o20Var.setVisibility(8);
            o20Var.setTranslationY(pl.q.y);
        }
        f30Var.f();
        this.i1.setTitle(qf6.M0(2131753937, null));
        vg7 vg7Var2 = this.l2;
        if (vg7Var2 != null) {
            long j = vg7Var2.b;
            long e2 = ygc.h(this.a).e();
            v20 v20Var3 = this.i1;
            if (j == e2) {
                v20Var3.setTitle(qf6.M0(2131746357, null));
            } else {
                v20Var3.setTitle(qf6.a0(null, null, 2131746358, vh3.s(this.l2.b)));
            }
        } else if (u87Var != null && MediaController.z().D0 == null) {
            long B0 = u87.B0(u87Var.k);
            boolean B = vh3.B(B0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = ah7.s1(i10).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = ah7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(jx2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == ygc.h(i10).e()) {
                long Q1 = u87Var.Q1();
                v20 v20Var4 = this.i1;
                if (Q1 == 2666000) {
                    v20Var4.setTitle(qf6.M0(2131754237, null));
                } else {
                    v20Var4.setTitle(qf6.M0(2131745614, null));
                }
            } else {
                boolean D = vh3.D(B0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User X12 = ah7.s1(i11).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(jx2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = ah7.s1(i11).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            b61Var.setVisibility(8);
            b61Var2.setVisibility(8);
            jy5 jy5Var = new jy5(new q20(this, (byte) 0));
            this.w1 = jy5Var;
            jy5Var.h(o20Var);
        }
        this.b.addView(this.t1, sye.e(-1, ((D0() || this.o2) ? 0 : 52) + es7.I2, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, pl.g1(), 83));
        ((FrameLayout.LayoutParams) this.t1.getLayoutParams()).height = pl.M(((D0() || this.o2) ? 0 : 52) + es7.I2);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = pl.M(es7.I2 + ((D0() || this.o2) ? 0 : 52));
        this.b.addView(this.j1, sye.c(3.0f, -1));
        this.b.addView(this.i1);
        j20 j20Var3 = new j20(this, activity, (byte) 1);
        this.X1 = j20Var3;
        j20Var3.setAlpha(0.0f);
        j20Var3.setVisibility(4);
        this.c.addView(j20Var3);
        bf0 bf0Var = new bf0(activity);
        this.Y1 = bf0Var;
        bf0Var.setAspectFit(true);
        bf0Var.setRoundRadius(pl.M(8.0f));
        bf0Var.setScaleX(0.9f);
        bf0Var.setScaleY(0.9f);
        j20Var3.addView(bf0Var, sye.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        V0(false);
        S0();
        if (this.m1 && f30Var.b() == 0) {
            i7 = 0;
        }
        linearLayout.setVisibility(i7);
        O0();
    }

    public static boolean A0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static er5 C0(u87 u87Var) {
        TLRPC.Document F0 = u87Var.F0();
        TLRPC.PhotoSize x = F0 != null ? qe4.x(F0.thumbs, 360, false, null, false) : null;
        if (!(x instanceof TLRPC.TL_photoSize) && !(x instanceof TLRPC.TL_photoSizeProgressive)) {
            x = null;
        }
        if (x != null) {
            return er5.c(x, F0);
        }
        String u0 = u87Var.u0(true);
        if (u0 != null) {
            return er5.g(u0);
        }
        return null;
    }

    public final void B0(u87 u87Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = ygc.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = en4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        sl3 sl3Var = new sl3(j);
        if (u87Var.f1() >= 0) {
            t = en4.t(u87Var);
            tL_document = null;
        } else {
            if (!(u87Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) u87Var.F0();
            t = null;
        }
        sl3Var.E2 = new bu((Object) this, (Object) t, (Object) tL_document, (Object) u87Var, (byte) 1);
        launchActivity.t0(sl3Var);
        dismiss();
    }

    public final boolean D0() {
        vg7 vg7Var = this.l2;
        return vg7Var != null && vg7Var.b == ygc.h(this.a).e();
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        u87 u87Var = MediaController.z().v0;
        if (u87Var == null || (launchActivity = this.v2) == null) {
            return;
        }
        if (i == 1) {
            B0(u87Var);
            return;
        }
        if (i == 2) {
            K0(u87Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                F0(u87Var);
                return;
            }
            if (i == 6) {
                bj2.z().P(MediaController.z().x());
                this.F1.performClick();
                return;
            } else {
                if (i == 7) {
                    G0(u87Var, false, new x10(this, u87Var, b), false);
                    return;
                }
                if (i == 8) {
                    c7a c7aVar = new c7a(getContext(), true, null, new z10(this, b), null);
                    c7aVar.Y1 = true;
                    c7aVar.Q1 = false;
                    c7aVar.f2.O(true);
                    c7aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = ygc.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = u87.B0(u87Var.k);
        if (vh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (vh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = ah7.s1(this.a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", u87Var.f1());
        es7.f(this.a).k(es7.s, new Object[0]);
        launchActivity.u0(new cw1(bundle), false, false);
        dismiss();
    }

    public final void F0(u87 u87Var) {
        if (Build.VERSION.SDK_INT <= 28 || e21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = qe4.C(u87Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = u87Var.T0();
        }
        String str = C;
        String str2 = u87Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !dq1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            qe4.H(this.a);
            str2 = qe4.O(u87Var.k, false, true).toString();
        }
        String str3 = u87Var.F0() != null ? u87Var.F0().mime_type : "";
        MediaController.g0(str2, this.v2, 3, str, str3, new z10(this, b));
    }

    public final void G0(u87 u87Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = u87Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new d20(this, z2, u87Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H0(boolean z) {
        u87 u87Var = MediaController.z().v0;
        boolean z2 = false;
        if (u87Var != null) {
            if (z) {
                o20 o20Var = this.n1;
                int childCount = o20Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = o20Var.getChildAt(i);
                    if (!(childAt instanceof h30) || ((h30) childAt).getMessageObject() != u87Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.m2.indexOf(u87Var);
            if (this.k2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = mka.J0;
                z2 = true;
                w86 w86Var = this.o1;
                if (z3) {
                    w86Var.m0(indexOf);
                    return true;
                }
                w86Var.m0(this.m2.size() - indexOf);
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
        b61 b61Var = this.v1;
        b61 b61Var2 = this.u1;
        if (D0 || this.o2) {
            b61Var2.setVisibility(8);
            b61Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        b61Var2.setVisibility(0);
        b61Var.setVisibility(0);
        ViewPropertyAnimator duration = b61Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        k63 k63Var = k63.h;
        duration.setInterpolator(k63Var).withEndAction(new Runnable(this) { // from class: y10
            public final /* synthetic */ g30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                g30 g30Var = this.b;
                switch (b2) {
                    case 0:
                        g30Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        g30Var.v1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        b61Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(k63Var).withEndAction(new Runnable(this) { // from class: y10
            public final /* synthetic */ g30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                g30 g30Var = this.b;
                switch (b22) {
                    case 0:
                        g30Var.u1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        g30Var.v1.setVisibility(z2 ? 0 : 8);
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
    public final void K0(u87 u87Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(u87Var.k.attachPath)) {
                file = new File(u87Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                qe4.H(this.a);
                file = qe4.O(u87Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.v2);
                alertDialog$Builder.a.S = qf6.M0(R.string.AppName, null);
                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                alertDialog$Builder.a.U = qf6.M0(2131746932, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(u87Var.u1());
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
            this.v2.startActivityForResult(Intent.createChooser(intent, qf6.M0(2131745172, null)), 500);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ly0
    public final int L() {
        j20 j20Var = this.t1;
        if (j20Var == null) {
            return 0;
        }
        if (this.m2.size() <= 1) {
            return j20Var.getMeasuredHeight() + this.r0;
        }
        int M = pl.M(13.0f);
        int translationY = (int) (this.n1.getTranslationY() + ((this.p2 - this.r0) - M));
        if (this.r0 + translationY < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
            float M2 = pl.M(4.0f) + M;
            translationY -= (int) ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - M2) * Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - translationY) - this.r0) / M2));
        }
        return this.c.getMeasuredHeight() - (translationY + pl.m);
    }

    public final void L0(boolean z, boolean z2) {
        byte b = 1;
        bf0 bf0Var = this.Y1;
        j20 j20Var = this.X1;
        if (z) {
            if (j20Var.getVisibility() == 0 || this.b2) {
                return;
            }
            j20Var.setTag(1);
            w20 w20Var = this.x1;
            bf0Var.setImageBitmap(w20Var.a[w20Var.b ? 1 : 0].getImageReceiver().n());
            this.b2 = true;
            wz9.d(new u10(this, b));
            j20Var.setVisibility(0);
            j20Var.animate().alpha(1.0f).setDuration(180L).setListener(new s20(this, (byte) 0)).start();
            bf0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (j20Var.getVisibility() != 0) {
            return;
        }
        j20Var.setTag(null);
        if (z2) {
            this.b2 = true;
            j20Var.animate().alpha(0.0f).setDuration(180L).setListener(new s20(this, b)).start();
            bf0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            j20Var.setAlpha(0.0f);
            j20Var.setVisibility(4);
            bf0Var.setImageBitmap(null);
            bf0Var.setScaleX(0.9f);
            bf0Var.setScaleY(0.9f);
        }
    }

    public final void M0(h30 h30Var, u87 u87Var) {
        byte b = 1;
        dy5 J = dy5.J(this.c, this.H0, h30Var, true);
        byte b2 = 3;
        if (D0()) {
            J.l(R.drawable.msg_forward, qf6.M0(2131750539, null), new c20(this, J, u87Var, b2), !this.o2);
            J.l(R.drawable.msg_shareout, qf6.M0(2131745172, null), new c20(this, J, u87Var, (byte) 4), !this.o2);
            J.b(R.drawable.msg_delete, qf6.M0(2131751555, null), new c20(this, u87Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, qf6.M0(2131753901, null), new a20(J, y0(J, u87Var), b), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, qf6.M0(2131750539, null), new c20(this, J, u87Var, (byte) 6), !this.o2);
            J.l(R.drawable.msg_share, qf6.M0(2131745172, null), new c20(this, J, u87Var, (byte) 7), !this.o2);
            J.l(R.drawable.msg_view_file, qf6.M0(2131745055, null), new x10(this, u87Var, b), u87Var.f1() > 0);
        }
        J.Y(qf6.a0 ? (byte) 3 : (byte) 5);
        J.c0();
    }

    public final void N0() {
        if (this.w2 == 1) {
            this.z2 = System.currentTimeMillis();
            this.x2 = MediaController.z().v0.b0;
            p1 p1Var = this.D2;
            pl.r(p1Var);
            pl.e3(p1Var);
        }
    }

    public final void O0() {
        LinearLayout linearLayout = this.q1;
        if (linearLayout.getVisibility() != 0) {
            return;
        }
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.t1.getVisibility() == 0 ? pl.M(150.0f) : -pl.M(30.0f))) / 2);
    }

    @Override // ly0
    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        s10 s10Var = new s10(this, (byte) 0);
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
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i4));
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.Oj));
        int i5 = wtb.E8;
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i5));
        int i6 = wtb.G8;
        arrayList.add(new wub(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i6));
        r7 r7Var3 = this.C1;
        arrayList.add(new wub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i4));
        arrayList.add(new wub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i5));
        arrayList.add(new wub(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i6));
        l20 l20Var = this.z1;
        arrayList.add(new wub(l20Var, new l79[]{l20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new wub(l20Var, new l79[]{l20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new wub(l20Var, new l79[]{l20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = wtb.i6;
        arrayList.add(new wub(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        arrayList.add(new wub(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        m20 m20Var = this.A1;
        arrayList.add(new wub(m20Var, new l79[]{m20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new wub(m20Var, new l79[]{m20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new wub(m20Var, new l79[]{m20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new wub(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i7));
        int i8 = wtb.X5;
        arrayList.add(new wub(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i8));
        arrayList.add(new wub(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i8));
        arrayList.add(new wub(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h6));
        x20 x20Var = this.y1;
        arrayList.add(new wub(x20Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(x20Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i));
        x20 x20Var2 = this.B1;
        arrayList.add(new wub(x20Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(x20Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, i2));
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
        o20 o20Var = this.n1;
        if (o20Var.getChildCount() <= 0) {
            int paddingTop = o20Var.getPaddingTop();
            this.p2 = paddingTop;
            o20Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = o20Var.getChildAt(0);
        wb9 wb9Var = (wb9) o20Var.H(childAt);
        int top = childAt instanceof h30 ? childAt.getTop() : childAt.getBottom();
        int M = pl.M(7.0f);
        if (top < pl.M(7.0f) || wb9Var == null || wb9Var.b() != 0) {
            top = M;
        }
        boolean z3 = top <= pl.M(12.0f);
        v20 v20Var = this.i1;
        Object tag = v20Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                v20Var.setTag(num);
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
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(v20Var, (Property<v20, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(v20Var, this.H2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.h1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.r2.setDuration(320L);
                this.r2.setInterpolator(k63.h);
                this.r2.addListener(new s20(this, b));
                this.r2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o20Var.getLayoutParams();
            A = a10.A(11.0f, layoutParams.topMargin - pl.m, top);
            if (this.p2 != A) {
                this.p2 = A;
                o20Var.setTopGlowOffset((A - layoutParams.topMargin) - pl.m);
                this.b.invalidate();
            }
            int M2 = pl.M(13.0f);
            min = this.r0 + ((int) (o20Var.getTranslationY() + ((this.p2 - this.r0) - M2))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() - r0) - this.r0) / (pl.M(4.0f) + M2)) : 1.0f;
            this.C2 = min;
            if (min <= 0.5f && mo2.h(wtb.v0(wtb.h5, this.H0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.B2) {
                this.B2 = z2;
                pl.n3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            v20Var.setTag(num);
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
            this.r2.setInterpolator(k63.h);
            this.r2.addListener(new s20(this, b2));
            this.r2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) o20Var.getLayoutParams();
        A = a10.A(11.0f, layoutParams2.topMargin - pl.m, top);
        if (this.p2 != A) {
        }
        int M22 = pl.M(13.0f);
        if (this.r0 + ((int) (o20Var.getTranslationY() + ((this.p2 - this.r0) - M22))) < org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) {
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

    @Override // ly0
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
    public final void R0(u87 u87Var, boolean z) {
        boolean z2;
        float f;
        int i;
        y20 y20Var = this.I1;
        if (y20Var != null) {
            if (y20Var.x) {
                i = (int) (u87Var.M0() * y20Var.getProgress());
            } else {
                if (this.x2 >= 0.0f) {
                    int i2 = this.w2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        y20Var.e(z, u87Var.b0);
                    } else {
                        y20Var.e(z, this.x2);
                    }
                    f = 1.0f;
                    if (!this.f2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                            if (MediaController.z().m0) {
                                f = qe4.H(this.a).u(this.q2, u87Var.b0);
                            }
                            this.e2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        nva nvaVar = this.d2;
                        nvaVar.m.i = f * 1000.0f;
                        nvaVar.h();
                    }
                    if (z2) {
                        i = u87Var.i0;
                    } else {
                        i = (int) (u87Var.M0() * y20Var.getProgress());
                        u87Var.i0 = i;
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
                this.J1.l(pl.h0(i, false, false), false);
            }
            y20Var.g(u87Var);
        }
    }

    public final void S0() {
        int i = mka.N0;
        r7 r7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = wtb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(wtb.v0(i2, this.H0));
                wtb.F1(r7Var.getBackground(), wtb.v0(i2, this.H0) & 436207615, true);
                r7Var.setContentDescription(qf6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (mka.I0) {
            if (i == 0) {
                r7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                r7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!mka.J0) {
            r7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            r7Var.setIcon(R.drawable.player_new_order);
        } else {
            r7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !mka.I0 && !mka.J0) {
            int i3 = wtb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(wtb.v0(i3, this.H0));
            wtb.F1(r7Var.getBackground(), wtb.v0(wtb.i6, this.H0), true);
            r7Var.setContentDescription(qf6.M0(2131754781, null));
            return;
        }
        int i4 = wtb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(wtb.v0(i4, this.H0));
        wtb.F1(r7Var.getBackground(), wtb.v0(i4, this.H0) & 436207615, true);
        if (i != 0) {
            r7Var.setContentDescription(qf6.M0(2131754782, null));
        } else if (mka.I0) {
            r7Var.setContentDescription(qf6.M0(2131745035, null));
        } else {
            r7Var.setContentDescription(qf6.M0(2131745739, null));
        }
    }

    public final void T0() {
        I0(this.T1, mka.I0);
        I0(this.U1, mka.J0);
        I0(this.S1, mka.N0 == 1);
        I0(this.R1, mka.N0 == 2);
    }

    public final void U0() {
        int v0 = wtb.v0(this.j2 ? wtb.a7 : wtb.h5, this.H0);
        if (v0 != this.J2) {
            this.J2 = v0;
            o0(v0);
        }
        int v02 = wtb.v0(wtb.Nj, this.H0);
        l20 l20Var = this.z1;
        if (l20Var != null) {
            l20Var.h(v02, "Triangle 3");
            l20Var.h(v02, "Triangle 4");
            l20Var.h(v02, "Rectangle 4");
        }
        m20 m20Var = this.A1;
        if (m20Var != null) {
            m20Var.h(v02, "Triangle 3");
            m20Var.h(v02, "Triangle 4");
            m20Var.h(v02, "Rectangle 4");
        }
        y20 y20Var = this.I1;
        if (y20Var != null) {
            y20Var.setOuterColor(wtb.v0(wtb.Mj, this.H0));
        }
        boolean z = false;
        r7 r7Var = this.K1;
        if (r7Var != null) {
            float f = MediaController.z().r0;
            int v03 = wtb.v0(!A0(f, 1.0f) ? wtb.Hi : wtb.x7, this.H0);
            rua ruaVar = this.L1;
            if (ruaVar != null) {
                ruaVar.a.u(v03);
                Paint paint = ruaVar.b;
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
            n20 n20Var = this.F1;
            if (n20Var != null && n20Var.b()) {
                z = true;
            }
            int v05 = wtb.v0(wtb.E8, this.H0);
            int v06 = wtb.v0(wtb.F8, this.H0);
            int i2 = wtb.Fi;
            a8Var.e(v05, v06, wtb.v0(i2, this.H0), z);
            this.E1.setSelectorColor((n20Var == null || !n20Var.b()) ? wtb.v0(wtb.i6, this.H0) : wtb.p1(0.1f, wtb.v0(i2, this.H0)));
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
        bf0 bf0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        w20 w20Var;
        u87 u87Var = MediaController.z().v0;
        if (u87Var == null) {
            if (!z) {
                this.n2 = null;
                return;
            }
        } else if (u87Var.J3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = u87Var == this.n2;
            this.n2 = u87Var;
            long j = u87Var.T;
            r7 r7Var = this.C1;
            if (j != 0 || u87Var.f1() <= -2000000000) {
                r7Var.setVisibility(4);
            } else {
                r7Var.setVisibility(0);
            }
            long B0 = u87.B0(u87Var.k);
            long j2 = u87Var.F0() != null ? u87Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && ah7.s1(this.a).E2(B0)) || ah7.s1(this.a).E2(u87.B0(u87Var.k)) || u87Var.k.noforwards;
            if (z3 != this.o2) {
                this.o2 = z3;
                j20 j20Var = this.t1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j20Var.getLayoutParams();
                layoutParams.height = pl.M(((z3 || D0()) ? 0 : 52) + es7.I2);
                j20Var.setLayoutParams(layoutParams);
                View view = this.k1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = pl.M(es7.I2 + ((D0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                r7Var.u(1);
                r7Var.u(2);
                r7Var.u(5);
                r7Var.u(6);
                r7Var.setAdditionalYOffset(-pl.M(16.0f));
            } else {
                r7Var.S(1);
                r7Var.S(2);
                r7Var.S(5);
                r7Var.setAdditionalYOffset(-pl.M(197.0f));
            }
            String str2 = u87Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(u87Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                qe4.H(this.a);
                file = qe4.O(u87Var.k, false, true);
            }
            Object[] objArr2 = mka.w0 && ((int) u87.B0(u87Var.k)) != 0 && u87Var.J3();
            boolean exists = file.exists();
            ImageView imageView2 = this.V1;
            y20 y20Var = this.I1;
            m86 m86Var = this.H1;
            if (exists || objArr2 == true) {
                ns3.q(this.a).v(this);
                m86Var.setVisibility(4);
                y20Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String T0 = u87Var.T0();
                ns3.q(this.a).a(T0, null, this);
                Float s = dr5.z().s(T0);
                m86Var.a(false, s != null ? s.floatValue() : 0.0f);
                m86Var.setVisibility(0);
                y20Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            R0(u87Var, !z2);
            w20 w20Var2 = this.x1;
            bf0 bf0Var2 = !z2 ? w20Var2.a[!w20Var2.b ? 1 : 0] : w20Var2.a[w20Var2.b ? 1 : 0];
            f10 f10Var = MediaController.z().E0;
            if (!z2) {
                AnimatorSet animatorSet = w20Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                w20Var2.c = new AnimatorSet();
                boolean z4 = w20Var2.b;
                boolean z5 = !z4;
                w20Var2.b = z5;
                bf0[] bf0VarArr = w20Var2.a;
                bf0 bf0Var3 = bf0VarArr[z4 ? 1 : 0];
                bf0 bf0Var4 = bf0VarArr[z5 ? 1 : 0];
                boolean B = bf0Var3.getImageReceiver().B();
                bf0Var4.setAlpha(B ? 1.0f : 0.0f);
                bf0Var4.setScaleX(0.8f);
                bf0Var4.setScaleY(0.8f);
                bf0Var4.setVisibility(0);
                if (B) {
                    bf0Var3.bringToFront();
                } else {
                    bf0Var3.setVisibility(8);
                    bf0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(k63.g);
                ofFloat.addUpdateListener(new b30(objArr == true ? 1 : 0, bf0Var4, B));
                if (B) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(bf0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(k63.i);
                    ofFloat2.addUpdateListener(new tk(bf0Var3, bf0Var4, b));
                    ofFloat2.addListener(new h0(bf0Var3, (byte) 16));
                    w20Var = w20Var2;
                    w20Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    w20Var = w20Var2;
                    w20Var.c.play(ofFloat);
                }
                w20Var.c.start();
            }
            if (f10Var == null || (bitmap = f10Var.o) == null) {
                this.q2 = qe4.s(null, u87Var.F0());
                this.f2 = false;
                String u0 = u87Var.u0(false);
                er5 C0 = C0(u87Var);
                if (TextUtils.isEmpty(u0)) {
                    bf0Var = bf0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (C0 != null) {
                        bf0Var.i(1, 0L, null, C0, u87Var, null, null, null);
                    } else {
                        str = null;
                        bf0Var.setImageDrawable(null);
                        bf0Var.invalidate();
                    }
                } else {
                    er5 g = er5.g(u0);
                    bf0Var = bf0Var2;
                    imageView = imageView2;
                    i = 8;
                    bf0Var.i(1, 0L, g, C0, u87Var, null, null, null);
                }
                str = null;
                bf0Var.invalidate();
            } else {
                bf0Var2.setImageBitmap(bitmap);
                this.q2 = null;
                this.f2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.z().G();
            sk8 sk8Var = this.W1;
            if (G) {
                sk8Var.a(false, true);
                imageView.setContentDescription(qf6.M0(2131754925, str));
            } else {
                sk8Var.a(true, true);
                imageView.setContentDescription(qf6.M0(2131754926, str));
            }
            String z1 = u87Var.z1(true);
            String x1 = u87Var.x1(true);
            this.y1.setText(z1);
            this.B1.setText(x1);
            ug7 G1 = ah7.s1(this.a).G1();
            this.u1.setLoading(G1.c);
            J0(G1.b.contains(Long.valueOf(j2)));
            int M0 = (int) u87Var.M0();
            this.t2 = M0;
            TextView textView = this.P1;
            if (textView != null) {
                textView.setText(M0 != 0 ? pl.h0(M0, false, false) : "-:--");
            }
            r7 r7Var2 = this.K1;
            if (M0 > 600) {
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
                arrayList2.add((u87) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((u87) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    u87 u87Var2 = (u87) arrayList2.get(i5);
                    er5 C02 = C0(u87Var2);
                    if (C02 != null) {
                        if (C02.g != null) {
                            dr5 z7 = dr5.z();
                            z7.s.b(new hq5(z7, C02.g, (byte) 4));
                        } else {
                            qe4.H(this.a).X(C02, u87Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // ly0
    public final boolean d0(View view) {
        j20 j20Var = this.X1;
        if (view != j20Var) {
            return false;
        }
        j20Var.layout(0, 0, j20Var.getMeasuredWidth(), j20Var.getMeasuredHeight());
        return true;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h30 h30Var;
        u87 messageObject;
        h30 h30Var2;
        u87 messageObject2;
        u87 u87Var;
        int i3 = es7.h2;
        int i4 = es7.f2;
        int i5 = es7.g2;
        o20 o20Var = this.n1;
        if (i == i3 || i == i5 || i == i4) {
            V0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = o20Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = o20Var.getChildAt(i6);
                    if ((childAt instanceof h30) && (messageObject = (h30Var = (h30) childAt).getMessageObject()) != null && (u87.R4(messageObject.k) || messageObject.J3())) {
                        h30Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.z().v0 != null) {
                    if (MediaController.z().G()) {
                        N0();
                    } else if (this.w2 == 1 && this.x2 != -1.0f) {
                        p1 p1Var = this.D2;
                        pl.r(p1Var);
                        this.A2 = 0L;
                        p1Var.run();
                        this.x2 = -1.0f;
                    }
                }
            } else {
                if (((u87) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = o20Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = o20Var.getChildAt(i7);
                    if ((childAt2 instanceof h30) && (messageObject2 = (h30Var2 = (h30) childAt2).getMessageObject()) != null && (u87.R4(messageObject2.k) || messageObject2.J3())) {
                        h30Var2.b(false, true);
                    }
                }
            }
            ui2 ui2Var = this.D1;
            if (ui2Var != null) {
                ui2Var.a(to.w());
                return;
            }
            return;
        }
        if (i == es7.e2) {
            u87 u87Var2 = MediaController.z().v0;
            if (u87Var2 == null || !u87Var2.J3()) {
                return;
            }
            R0(u87Var2, false);
            return;
        }
        if (i == es7.M4) {
            Q0(true);
            return;
        }
        int i8 = es7.K0;
        f30 f30Var = this.p1;
        if (i == i8) {
            this.l2 = MediaController.z().R0;
            this.m2 = MediaController.z().S0;
            f30Var.f();
            return;
        }
        if (i == es7.L0) {
            this.l2 = MediaController.z().R0;
            this.m2 = MediaController.z().S0;
            f30Var.f();
            if (mka.J0) {
                o20Var.G0();
                int intValue = ((Integer) objArr[0]).intValue();
                w86 w86Var = this.o1;
                w86Var.K0();
                int M0 = w86Var.M0();
                if (M0 != -1) {
                    View m = w86Var.m(M0);
                    w86Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == es7.Y1) {
            if (((String) objArr[0]).equals(this.q2)) {
                V0(false);
                this.f2 = true;
                return;
            }
            return;
        }
        if (i != es7.X1) {
            if (i == es7.W3) {
                V0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.q2) || (u87Var = MediaController.z().v0) == null) {
            return;
        }
        if (!this.f2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                r13 = MediaController.z().m0 ? qe4.H(this.a).u(this.q2, u87Var.b0) : 1.0f;
                this.e2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            nva nvaVar = this.d2;
            nvaVar.m.i = r13 * 1000.0f;
            nvaVar.h();
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        es7.f(this.a).n(this, es7.f2);
        es7.f(this.a).n(this, es7.g2);
        es7.f(this.a).n(this, es7.h2);
        es7.f(this.a).n(this, es7.e2);
        es7.f(this.a).n(this, es7.Y1);
        es7.f(this.a).n(this, es7.X1);
        es7.f(this.a).n(this, es7.K0);
        es7.f(this.a).n(this, es7.L0);
        es7.f(this.a).n(this, es7.W3);
        es7.e().n(this, es7.M4);
        ns3.q(this.a).v(this);
        if (O2 == this) {
            O2 = null;
        }
    }

    @Override // ly0
    public final boolean e0(View view) {
        j20 j20Var = this.X1;
        if (view != j20Var) {
            return false;
        }
        cy0 cy0Var = this.c;
        j20Var.measure(View.MeasureSpec.makeMeasureSpec(cy0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cy0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // ls3
    public final int getObserverTag() {
        return this.u2;
    }

    @Override // ls3
    public final void h(long j, long j2) {
        this.H1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        try {
            if (this.a2 != null && this.Q1 != null && this.C1 != null && this.H1 != null) {
                z0();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && mo2.h(wtb.v0(wtb.h5, this.H0)) > 0.699999988079071d;
                if (z != this.B2) {
                    this.B2 = z;
                    pl.n3(this, z);
                }
            }
        } catch (Exception e3) {
            ve4.g(e3, true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        v20 v20Var = this.i1;
        if (v20Var != null && v20Var.o0) {
            v20Var.r(true);
        } else if (this.X1.getTag() != null) {
            L0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        super.show();
        O2 = this;
    }

    public final void updateColors() {
        r7 r7Var = this.K1;
        if (r7Var != null) {
            int v0 = wtb.v0(!A0(MediaController.z().r0, 1.0f) ? wtb.Hi : wtb.x7, this.H0);
            rua ruaVar = this.L1;
            if (ruaVar != null) {
                ruaVar.a.u(v0);
                Paint paint = ruaVar.b;
                if (paint != null) {
                    paint.setColor(v0);
                }
            }
            r7Var.setBackground(wtb.f0(v0 & 436207615, 1, pl.M(14.0f)));
        }
        a8 a8Var = this.E1;
        if (a8Var != null) {
            n20 n20Var = this.F1;
            boolean z = n20Var != null && n20Var.b();
            int v02 = wtb.v0(wtb.E8, this.H0);
            int v03 = wtb.v0(wtb.F8, this.H0);
            int i = wtb.Fi;
            a8Var.e(v02, v03, wtb.v0(i, this.H0), z);
            this.E1.setSelectorColor((n20Var == null || !n20Var.b()) ? wtb.v0(wtb.i6, this.H0) : wtb.p1(0.1f, wtb.v0(i, this.H0)));
        }
    }

    @Override // ly0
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

    public final dy5 y0(dy5 dy5Var, u87 u87Var) {
        ug7 G1 = ah7.s1(this.a).G1();
        TLRPC.Document F0 = u87Var.F0();
        long j = F0 != null ? F0.id : 0L;
        dy5 M = dy5Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new jo1(dy5Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, qf6.M0(2131753898, null), new c20(this, u87Var, dy5Var, b), !G1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, qf6.M0(2131753895, null), new c20(this, u87Var, dy5Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, qf6.M0(2131753899, null), new c20(this, u87Var, dy5Var, (byte) 2), false);
        M.k();
        M.p(12, pl.M(200.0f), qf6.M0(2131753900, null));
        return M;
    }

    @Override // ly0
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

    @Override // ls3
    public final void B(boolean z) {
    }

    @Override // ls3
    public final void O(String str) {
    }

    @Override // ls3
    public final void m(long j, long j2) {
    }
}
