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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class g30 extends ly0 implements nt7, ms3 {
    public static g30 O2;
    public static final float[] P2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final m20 A1;
    public long A2;
    public final x20 B1;
    public boolean B2;
    public final s7 C1;
    public float C2;
    public final ti2 D1;
    public final p1 D2;
    public b8 E1;
    public r20 E2;
    public final n20 F1;
    public long F2;
    public final boolean G1;
    public float G2;
    public final w86 H1;
    public final t20 H2;
    public final y20 I1;
    public ValueAnimator I2;
    public final gta J1;
    public int J2;
    public final s7 K1;
    public boolean K2;
    public final ewa L1;
    public int L2;
    public final w7 M1;
    public int M2;
    public boolean N1;
    public int N2;
    public final b8[] O1;
    public final TextView P1;
    public final s7 Q1;
    public final b8 R1;
    public final b8 S1;
    public final b8 T1;
    public final b8 U1;
    public final ImageView V1;
    public final zl8 W1;
    public final j20 X1;
    public final bf0 Y1;
    public final s7 Z1;
    public final s7 a2;
    public boolean b2;
    public final View[] c2;
    public final axa d2;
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
    public fh7 l2;
    public boolean m1;
    public ArrayList m2;
    public final o20 n1;
    public e97 n2;
    public final g96 o1;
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
    public final ty5 w1;
    public int w2;
    public final w20 x1;
    public float x2;
    public final x20 y1;
    public int y2;
    public final l20 z1;
    public long z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g30(Activity activity, final hvb hvbVar) {
        super(1, hvbVar, (Context) activity, true);
        int i;
        r6 r6Var;
        TLRPC.User X1;
        byte b = 1;
        b8[] b8VarArr = new b8[6];
        this.O1 = b8VarArr;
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
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            i = e97Var.K1;
            this.a = i;
        } else {
            i = nic.t0;
            this.a = i;
        }
        this.v2 = (LaunchActivity) activity;
        this.u2 = os3.q(i).k();
        rt7.f(this.a).b(this, rt7.h2);
        rt7.f(this.a).b(this, rt7.i2);
        rt7.f(this.a).b(this, rt7.j2);
        rt7.f(this.a).b(this, rt7.g2);
        rt7.f(this.a).b(this, rt7.a2);
        rt7.f(this.a).b(this, rt7.Z1);
        rt7.f(this.a).b(this, rt7.M0);
        rt7.f(this.a).b(this, rt7.N0);
        rt7.f(this.a).b(this, rt7.Y3);
        rt7.e().b(this, rt7.O4);
        u20 u20Var = new u20(this, activity);
        this.b = u20Var;
        final byte b2 = 0;
        u20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        v20 v20Var = new v20(this, activity, hvbVar, b2);
        this.i1 = v20Var;
        v20Var.setBackgroundColor(0);
        v20Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = lvb.Fj;
        jwb.l(v20Var, 1, i3, hvbVar);
        jwb.l(v20Var, 3, lvb.Ej, hvbVar);
        jwb.l(v20Var, 5, i3, hvbVar);
        jwb.l(v20Var, 6, lvb.Gj, hvbVar);
        v20Var.setOccupyStatusBar(true);
        r6 w = v20Var.w();
        w.setLayoutParams(j0f.e(-1, -1, rt7.D1));
        View view = new View(activity);
        this.h1 = view;
        jwb.h(lvb.h5, hvbVar, view);
        v20Var.addView(view, 0, j0f.e(-1, -1, rt7.D1));
        view.setAlpha(0.0f);
        v20Var.setAlpha(0.0f);
        v20Var.setActionBarMenuOnItemClick(new s8(this, (byte) 3));
        View view2 = new View(activity);
        this.j1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.k1 = view3;
        jwb.h(lvb.V5, hvbVar, view3);
        j20 j20Var = new j20(this, activity, (byte) 2);
        this.t1 = j20Var;
        w20 w20Var = new w20(this, activity);
        this.x1 = w20Var;
        j20Var.addView(w20Var, j0f.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        x20 x20Var = new x20(this, activity, activity, b2);
        this.y1 = x20Var;
        j20Var.addView(x20Var, j0f.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        x20 x20Var2 = new x20(this, activity, activity, b);
        this.B1 = x20Var2;
        j20Var.addView(x20Var2, j0f.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        y20 y20Var = new y20(this, activity, hvbVar);
        this.I1 = y20Var;
        y20Var.setLineWidth(4);
        y20Var.setDelegate(new qt9((Object) this, (byte) 7));
        y20Var.setReportChanges(true);
        j20Var.addView(y20Var, j0f.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        axa axaVar = new axa(new zn4(0.0f));
        bxa bxaVar = new bxa();
        bxaVar.b(750.0f);
        bxaVar.a(1.0f);
        axaVar.m = bxaVar;
        axaVar.b(new g20(this, b2));
        this.d2 = axaVar;
        w86 w86Var = new w86(activity);
        this.H1 = w86Var;
        w86Var.setVisibility(4);
        jwb.h(lvb.Kj, hvbVar, w86Var);
        w86Var.setProgressColor(lvb.v0(lvb.Mj, this.H0));
        j20Var.addView(w86Var, j0f.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        gta gtaVar = new gta(activity);
        this.J1 = gtaVar;
        gtaVar.setTextSize(12);
        gtaVar.l("0:00", false);
        int i4 = lvb.Jj;
        jwb.W(gtaVar, i4, hvbVar);
        gtaVar.setImportantForAccessibility(2);
        j20Var.addView(gtaVar, j0f.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.P1 = textView;
        textView.setTextSize(1, 12.0f);
        jwb.X(textView, i4, hvbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        j20Var.addView(textView, j0f.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        s7 s7Var = new s7(activity, null, 0, lvb.v0(i4, this.H0), false, hvbVar);
        this.K1 = s7Var;
        s7Var.setLongClickEnabled(false);
        s7Var.setShowSubmenuByMove(false);
        s7Var.setAdditionalYOffset(-pl.M(224.0f));
        s7Var.setContentDescription(ag6.M0(2131754800, null));
        s7Var.setDelegate(new t10(this, b2));
        ewa ewaVar = new ewa();
        this.L1 = ewaVar;
        s7Var.setIcon(ewaVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        w7 w7Var = new w7(getContext(), hvbVar);
        this.M1 = w7Var;
        w7Var.setRoundRadiusDp(6.0f);
        w7Var.setDrawShadow(true);
        w7Var.setOnValueChange(new u10(this, b2));
        b8VarArr[0] = s7Var.e(0, R.drawable.msg_speed_slow, ag6.M0(2131744864, null));
        b8VarArr[1] = s7Var.e(1, R.drawable.msg_speed_normal, ag6.M0(2131744865, null));
        b8VarArr[2] = s7Var.e(2, R.drawable.msg_speed_medium, ag6.M0(2131744866, null));
        b8VarArr[3] = s7Var.e(3, R.drawable.msg_speed_fast, ag6.M0(2131744868, null));
        b8VarArr[4] = s7Var.e(4, R.drawable.msg_speed_veryfast, ag6.M0(2131744862, null));
        b8VarArr[5] = s7Var.e(5, R.drawable.msg_speed_superfast, ag6.M0(2131744863, null));
        if (pl.p >= 3.0f) {
            s7Var.setPadding(0, 1, 0, 0);
        }
        s7Var.setAdditionalXOffset(pl.M(8.0f));
        s7Var.setAdditionalYOffset(-pl.M(400.0f));
        s7Var.setShowedFromBottom(true);
        j20Var.addView(s7Var, j0f.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        s7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        s7Var.setOnLongClickListener(new v0(this, hvbVar, b));
        Q0(false);
        j20 j20Var2 = new j20(this, activity, b2);
        j20Var.addView(j20Var2, j0f.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        s7 s7Var2 = new s7(activity, null, 0, 0, false, hvbVar);
        this.Q1 = s7Var2;
        viewArr[0] = s7Var2;
        s7Var2.setLongClickEnabled(false);
        s7Var2.setShowSubmenuByMove(false);
        s7Var2.setAdditionalYOffset(-pl.M(166.0f));
        int i5 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i5, this.H0), 1, pl.M(18.0f));
        fwb M = jwb.M(i5);
        s7Var2.setBackground(f0);
        jwb.j(s7Var2, f0, null, M, hvbVar);
        j20Var2.addView(s7Var2, j0f.e(48, 48, 51));
        s7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: v10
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
                        e97 e97Var2 = MediaController.z().v0;
                        if (e97Var2 != null) {
                            char c = 1;
                            ny5 J = ny5.J(g30Var.c, g30Var.H0, view4, true);
                            ny5 y0 = g30Var.y0(J, e97Var2);
                            byte b4 = 0;
                            if (!g30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, ag6.M0(2131753901, null), new a20(J, y0, b4), !g30Var.o2);
                                if (!g30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, ag6.M0(2131750539, null), new b20(g30Var, J, b4), !g30Var.o2);
                            J.l(R.drawable.msg_shareout, ag6.M0(2131745131, null), new b20(g30Var, J, c == true ? 1 : 0), !g30Var.o2);
                            J.l(R.drawable.msg_message, ag6.M0(2131745014, null), new b20(g30Var, J, (byte) 2), e97Var2.f1() > 0);
                            if (g30Var.G1) {
                                b8 b8Var = new b8(0, J.d, J.e, false, false);
                                J.c(b8Var);
                                g30Var.E1 = b8Var;
                                b8Var.j(ag6.M0(2131743185, null), R.drawable.menu_video_chromecast, null);
                                g30Var.E1.setOnClickListener(new t(g30Var, J, (byte) 20));
                                pl.D2(n20Var);
                                g30Var.E1.addView(n20Var, 0, j0f.c(-1.0f, -1));
                                g30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new b20(g30Var, J, (byte) 3), ag6.M0(2131746319, null), g30Var.D0(), true);
                            J.a0(pl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        this.R1 = s7Var2.e(3, R.drawable.player_new_repeatone, ag6.M0(2131745945, null));
        this.S1 = s7Var2.e(4, R.drawable.player_new_repeatall, ag6.M0(2131745948, null));
        s7Var2.a(-1).getLayoutParams().height = pl.M(4.0f);
        this.T1 = s7Var2.e(2, R.drawable.player_new_shuffle, ag6.M0(2131744994, null));
        s7Var2.a(-1).getLayoutParams().height = pl.M(4.0f);
        this.U1 = s7Var2.e(1, R.drawable.player_new_order, ag6.M0(2131745698, null));
        s7Var2.setShowedFromBottom(true);
        s7Var2.setDelegate(new t10(this, b));
        int i6 = lvb.Nj;
        int v0 = lvb.v0(i6, this.H0);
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
        fg0 f02 = lvb.f0(lvb.v0(i5, this.H0), 1, pl.M(22.0f));
        fwb M2 = jwb.M(i5);
        l20Var.setBackground(f02);
        jwb.j(l20Var, f02, null, M2, hvbVar);
        j20Var2.addView(l20Var, j0f.e(48, 48, 51));
        l20Var.setContentDescription(ag6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.V1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        zl8 zl8Var = new zl8(28);
        this.W1 = zl8Var;
        imageView.setImageDrawable(zl8Var);
        zl8Var.a(!MediaController.z().G(), false);
        jwb.s(imageView, i6, hvbVar, PorterDuff.Mode.MULTIPLY);
        fg0 f03 = lvb.f0(lvb.v0(i5, this.H0), 1, pl.M(24.0f));
        fwb M3 = jwb.M(i5);
        imageView.setBackground(f03);
        jwb.j(imageView, f03, null, M3, hvbVar);
        j20Var2.addView(imageView, j0f.e(48, 48, 51));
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
        fg0 f04 = lvb.f0(lvb.v0(i5, this.H0), 1, pl.M(22.0f));
        fwb M4 = jwb.M(i5);
        m20Var.setBackground(f04);
        jwb.j(m20Var, f04, null, M4, hvbVar);
        j20Var2.addView(m20Var, j0f.e(48, 48, 51));
        m20Var.setContentDescription(ag6.M0(2131747928, null));
        s7 s7Var3 = new s7(activity, null, 0, v0, false, hvbVar);
        this.C1 = s7Var3;
        viewArr[4] = s7Var3;
        ti2 ti2Var = new ti2(activity, R.drawable.ic_ab_other, hvbVar);
        this.D1 = ti2Var;
        s7Var3.setIcon(ti2Var);
        s7Var3.setLongClickEnabled(false);
        s7Var3.setAdditionalYOffset(-pl.M(197.0f));
        final byte b3 = 1;
        fg0 f05 = lvb.f0(lvb.v0(i5, this.H0), 1, pl.M(18.0f));
        fwb M5 = jwb.M(i5);
        s7Var3.setBackground(f05);
        jwb.j(s7Var3, f05, null, M5, hvbVar);
        s7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: v10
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
                        e97 e97Var2 = MediaController.z().v0;
                        if (e97Var2 != null) {
                            char c = 1;
                            ny5 J = ny5.J(g30Var.c, g30Var.H0, view4, true);
                            ny5 y0 = g30Var.y0(J, e97Var2);
                            byte b4 = 0;
                            if (!g30Var.D0()) {
                                J.l(R.drawable.msg_stories_save, ag6.M0(2131753901, null), new a20(J, y0, b4), !g30Var.o2);
                                if (!g30Var.o2 && J.B() != null) {
                                    J.B().setRightIcon(R.drawable.msg_arrowright);
                                }
                                J.k();
                            }
                            J.l(R.drawable.msg_forward, ag6.M0(2131750539, null), new b20(g30Var, J, b4), !g30Var.o2);
                            J.l(R.drawable.msg_shareout, ag6.M0(2131745131, null), new b20(g30Var, J, c == true ? 1 : 0), !g30Var.o2);
                            J.l(R.drawable.msg_message, ag6.M0(2131745014, null), new b20(g30Var, J, (byte) 2), e97Var2.f1() > 0);
                            if (g30Var.G1) {
                                b8 b8Var = new b8(0, J.d, J.e, false, false);
                                J.c(b8Var);
                                g30Var.E1 = b8Var;
                                b8Var.j(ag6.M0(2131743185, null), R.drawable.menu_video_chromecast, null);
                                g30Var.E1.setOnClickListener(new t(g30Var, J, (byte) 20));
                                pl.D2(n20Var);
                                g30Var.E1.addView(n20Var, 0, j0f.c(-1.0f, -1));
                                g30Var.updateColors();
                            }
                            J.m(R.drawable.msg_delete, new b20(g30Var, J, (byte) 3), ag6.M0(2131746319, null), g30Var.D0(), true);
                            J.a0(pl.M(64.0f));
                            J.c0();
                            break;
                        }
                        break;
                }
            }
        });
        j20Var2.addView(s7Var3, j0f.e(48, 48, 51));
        n20 n20Var = new n20(this, activity, (byte) 0);
        this.F1 = n20Var;
        this.G1 = true;
        try {
            n20Var.setRouteSelector(je1.c(activity).a());
        } catch (Exception e) {
            ef4.g(e, true);
            this.G1 = false;
        }
        this.F1.setVisibility(4);
        ti2 ti2Var2 = this.D1;
        if (ti2Var2 != null) {
            ti2Var2.a(to.w());
        }
        this.C1.setShowedFromBottom(true);
        this.C1.setDelegate(new t10(this, (byte) 2));
        this.C1.setContentDescription(ag6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i7 = 8;
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, j0f.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new q8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        jwb.s(imageView2, lvb.W5, hvbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, j0f.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.r1 = textView2;
        int i8 = lvb.X5;
        jwb.X(textView2, i8, hvbVar);
        textView2.setGravity(17);
        textView2.setText(ag6.M0(2131747921, null));
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
        linearLayout.addView(textView2, j0f.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.s1 = textView3;
        jwb.X(textView3, i8, hvbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
        linearLayout.addView(textView3, j0f.t(-2, -2, 17, 0, 6, 0, 0));
        o20 o20Var = new o20(this, activity);
        this.n1 = o20Var;
        o20Var.setClipToPadding(false);
        getContext();
        g96 g96Var = new g96(1, false);
        this.o1 = g96Var;
        o20Var.setLayoutManager(g96Var);
        o20Var.setHorizontalScrollBarEnabled(false);
        o20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(o20Var, j0f.e(-1, -1, 51));
        f30 f30Var = new f30(this, activity);
        this.p1 = f30Var;
        o20Var.setAdapter(f30Var);
        jwb.l(o20Var, 21, lvb.A5, hvbVar);
        o20Var.setOnItemClickListener(new m5((byte) 1));
        o20Var.setOnItemLongClickListener(new t10(this, (byte) 3));
        o20Var.setOnScrollListener(new y(this, (byte) 5));
        b61 b61Var = new b61(hvbVar, activity, true);
        b61Var.setRoundRadius(24);
        this.u1 = b61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new no2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) ag6.M0(2131753910, null));
        b61Var.setText(spannableStringBuilder);
        b61Var.setOnClickListener(new View.OnClickListener(this) { // from class: i20
            public final /* synthetic */ g30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                hvb hvbVar2 = hvbVar;
                g30 g30Var = this.b;
                switch (b5) {
                    case 0:
                        e97 e97Var2 = MediaController.z().v0;
                        if (e97Var2 != null && g30Var.v2 != null) {
                            g30Var.G0(e97Var2, true, new sc((byte) 10), false);
                            g30Var.J0(true);
                            zt2.u(null, 2131753897, new c41((FrameLayout) g30Var.b, hvbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        e97 e97Var3 = MediaController.z().v0;
                        if (e97Var3 != null && g30Var.v2 != null) {
                            g30Var.G0(e97Var3, false, new sc((byte) 10), false);
                            g30Var.J0(false);
                            zt2.u(null, 2131753896, new c41((FrameLayout) g30Var.b, hvbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(b61Var, j0f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        b61 b61Var2 = new b61(hvbVar, activity, true);
        b61Var2.setRoundRadius(24);
        b61Var2.e();
        this.v1 = b61Var2;
        b61Var2.setText(ag6.M0(2131753902, null));
        b61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: i20
            public final /* synthetic */ g30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                hvb hvbVar2 = hvbVar;
                g30 g30Var = this.b;
                switch (b52) {
                    case 0:
                        e97 e97Var2 = MediaController.z().v0;
                        if (e97Var2 != null && g30Var.v2 != null) {
                            g30Var.G0(e97Var2, true, new sc((byte) 10), false);
                            g30Var.J0(true);
                            zt2.u(null, 2131753897, new c41((FrameLayout) g30Var.b, hvbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        e97 e97Var3 = MediaController.z().v0;
                        if (e97Var3 != null && g30Var.v2 != null) {
                            g30Var.G0(e97Var3, false, new sc((byte) 10), false);
                            g30Var.J0(false);
                            zt2.u(null, 2131753896, new c41((FrameLayout) g30Var.b, hvbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.t1.addView(b61Var2, j0f.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        fh7 fh7Var = MediaController.z().R0;
        this.l2 = fh7Var;
        boolean z = fh7Var != null;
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
        s7 a = r6Var.a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new p20(this, (byte) 0);
        this.a2 = a;
        a.setContentDescription(ag6.M0(2131745508, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(ag6.M0(2131745508, null));
        int i9 = lvb.Fj;
        jwb.X(searchField, i9, hvbVar);
        jwb.D(searchField, lvb.Jj, hvbVar);
        jwb.l(searchField, 30, i9, hvbVar);
        if (z) {
            o20Var.x1();
            o0(lvb.v0(lvb.a7, hvbVar));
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
        this.i1.setTitle(ag6.M0(2131753937, null));
        fh7 fh7Var2 = this.l2;
        if (fh7Var2 != null) {
            long j = fh7Var2.b;
            long e2 = nic.h(this.a).e();
            v20 v20Var3 = this.i1;
            if (j == e2) {
                v20Var3.setTitle(ag6.M0(2131746317, null));
            } else {
                v20Var3.setTitle(ag6.a0(null, null, 2131746318, uh3.s(this.l2.b)));
            }
        } else if (e97Var != null && MediaController.z().D0 == null) {
            long B0 = e97.B0(e97Var.k);
            boolean B = uh3.B(B0);
            int i10 = this.a;
            if (B) {
                TLRPC.EncryptedChat a1 = kh7.s1(i10).a1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (a1 != null && (X1 = kh7.s1(this.a).X1(Long.valueOf(a1.user_id))) != null) {
                    this.i1.setTitle(ix2.m(0, X1.first_name, X1.last_name));
                }
            } else if (B0 == nic.h(i10).e()) {
                long Q1 = e97Var.Q1();
                v20 v20Var4 = this.i1;
                if (Q1 == 2666000) {
                    v20Var4.setTitle(ag6.M0(2131754237, null));
                } else {
                    v20Var4.setTitle(ag6.M0(2131745573, null));
                }
            } else {
                boolean D = uh3.D(B0);
                int i11 = this.a;
                if (D) {
                    TLRPC.User X12 = kh7.s1(i11).X1(Long.valueOf(B0));
                    if (X12 != null) {
                        this.i1.setTitle(ix2.m(0, X12.first_name, X12.last_name));
                    }
                } else {
                    TLRPC.Chat M0 = kh7.s1(i11).M0(Long.valueOf(-B0));
                    if (M0 != null) {
                        this.i1.setTitle(M0.title);
                    }
                }
            }
        }
        if (D0()) {
            b61Var.setVisibility(8);
            b61Var2.setVisibility(8);
            ty5 ty5Var = new ty5(new q20(this, (byte) 0));
            this.w1 = ty5Var;
            ty5Var.h(o20Var);
        }
        this.b.addView(this.t1, j0f.e(-1, ((D0() || this.o2) ? 0 : 52) + rt7.I2, 83));
        this.b.addView(this.k1, new FrameLayout.LayoutParams(-1, pl.g1(), 83));
        ((FrameLayout.LayoutParams) this.t1.getLayoutParams()).height = pl.M(((D0() || this.o2) ? 0 : 52) + rt7.I2);
        ((FrameLayout.LayoutParams) this.k1.getLayoutParams()).bottomMargin = pl.M(rt7.I2 + ((D0() || this.o2) ? 0 : 52));
        this.b.addView(this.j1, j0f.c(3.0f, -1));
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
        j20Var3.addView(bf0Var, j0f.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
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

    public static lr5 C0(e97 e97Var) {
        TLRPC.Document F0 = e97Var.F0();
        TLRPC.PhotoSize x = F0 != null ? ze4.x(F0.thumbs, 360, false, null, false) : null;
        if (!(x instanceof TLRPC.TL_photoSize) && !(x instanceof TLRPC.TL_photoSizeProgressive)) {
            x = null;
        }
        if (x != null) {
            return lr5.c(x, F0);
        }
        String u0 = e97Var.u0(true);
        if (u0 != null) {
            return lr5.g(u0);
        }
        return null;
    }

    public final void B0(e97 e97Var) {
        ArrayList u;
        TLRPC.TL_document tL_document;
        int i = nic.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.v2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = tg4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        rl3 rl3Var = new rl3(j);
        if (e97Var.f1() >= 0) {
            u = tg4.u(e97Var);
            tL_document = null;
        } else {
            if (!(e97Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) e97Var.F0();
            u = null;
        }
        rl3Var.E2 = new bu((Object) this, (Object) u, (Object) tL_document, (Object) e97Var, (byte) 1);
        launchActivity.t0(rl3Var);
        dismiss();
    }

    public final boolean D0() {
        fh7 fh7Var = this.l2;
        return fh7Var != null && fh7Var.b == nic.h(this.a).e();
    }

    public final void E0(int i) {
        LaunchActivity launchActivity;
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null || (launchActivity = this.v2) == null) {
            return;
        }
        if (i == 1) {
            B0(e97Var);
            return;
        }
        if (i == 2) {
            K0(e97Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                F0(e97Var);
                return;
            }
            if (i == 6) {
                aj2.z().P(MediaController.z().x());
                this.F1.performClick();
                return;
            } else {
                if (i == 7) {
                    G0(e97Var, false, new x10(this, e97Var, b), false);
                    return;
                }
                if (i == 8) {
                    k8a k8aVar = new k8a(getContext(), true, null, new z10(this, b), null);
                    k8aVar.Y1 = true;
                    k8aVar.Q1 = false;
                    k8aVar.f2.O(true);
                    k8aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = nic.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = e97.B0(e97Var.k);
        if (uh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (uh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat M0 = kh7.s1(this.a).M0(Long.valueOf(-B0));
            if (M0 != null && M0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -M0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", e97Var.f1());
        rt7.f(this.a).k(rt7.s, new Object[0]);
        launchActivity.u0(new bw1(bundle), false, false);
        dismiss();
    }

    public final void F0(e97 e97Var) {
        if (Build.VERSION.SDK_INT <= 28 || e21.b) {
            LaunchActivity launchActivity = this.v2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String C = ze4.C(e97Var.F0());
        if (TextUtils.isEmpty(C)) {
            C = e97Var.T0();
        }
        String str = C;
        String str2 = e97Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !cq1.u(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            ze4.H(this.a);
            str2 = ze4.O(e97Var.k, false, true).toString();
        }
        String str3 = e97Var.F0() != null ? e97Var.F0().mime_type : "";
        MediaController.g0(str2, this.v2, 3, str, str3, new z10(this, b));
    }

    public final void G0(e97 e97Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = e97Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new d20(this, z2, e97Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H0(boolean z) {
        e97 e97Var = MediaController.z().v0;
        boolean z2 = false;
        if (e97Var != null) {
            if (z) {
                o20 o20Var = this.n1;
                int childCount = o20Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = o20Var.getChildAt(i);
                    if (!(childAt instanceof h30) || ((h30) childAt).getMessageObject() != e97Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.m2.indexOf(e97Var);
            if (this.k2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = tla.J0;
                z2 = true;
                g96 g96Var = this.o1;
                if (z3) {
                    g96Var.m0(indexOf);
                    return true;
                }
                g96Var.m0(this.m2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void I0(b8 b8Var, boolean z) {
        if (z) {
            int i = lvb.Oj;
            b8Var.setTextColor(lvb.v0(i, this.H0));
            b8Var.setIconColor(lvb.v0(i, this.H0));
        } else {
            int i2 = lvb.E8;
            b8Var.setTextColor(lvb.v0(i2, this.H0));
            b8Var.setIconColor(lvb.v0(i2, this.H0));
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
        j63 j63Var = j63.h;
        duration.setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: y10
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
        b61Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(j63Var).withEndAction(new Runnable(this) { // from class: y10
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
    public final void K0(e97 e97Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(e97Var.k.attachPath)) {
                file = new File(e97Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                ze4.H(this.a);
                file = ze4.O(e97Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.v2);
                alertDialog$Builder.a.S = ag6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                alertDialog$Builder.a.U = ag6.M0(2131746892, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(e97Var.u1());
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
            this.v2.startActivityForResult(Intent.createChooser(intent, ag6.M0(2131745131, null)), 500);
        } catch (Exception e) {
            ef4.g(e, true);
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
            d1a.d(new u10(this, b));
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

    public final void M0(h30 h30Var, e97 e97Var) {
        byte b = 1;
        ny5 J = ny5.J(this.c, this.H0, h30Var, true);
        byte b2 = 3;
        if (D0()) {
            J.l(R.drawable.msg_forward, ag6.M0(2131750539, null), new c20(this, J, e97Var, b2), !this.o2);
            J.l(R.drawable.msg_shareout, ag6.M0(2131745131, null), new c20(this, J, e97Var, (byte) 4), !this.o2);
            J.b(R.drawable.msg_delete, ag6.M0(2131751555, null), new c20(this, e97Var, J, r1), true);
        } else {
            J.l(R.drawable.msg_stories_save, ag6.M0(2131753901, null), new a20(J, y0(J, e97Var), b), !this.o2);
            if (!this.o2 && J.B() != null) {
                J.B().setRightIcon(R.drawable.msg_arrowright);
            }
            J.k();
            J.l(R.drawable.msg_forward, ag6.M0(2131750539, null), new c20(this, J, e97Var, (byte) 6), !this.o2);
            J.l(R.drawable.msg_share, ag6.M0(2131745131, null), new c20(this, J, e97Var, (byte) 7), !this.o2);
            J.l(R.drawable.msg_view_file, ag6.M0(2131745014, null), new x10(this, e97Var, b), e97Var.f1() > 0);
        }
        J.Y(ag6.a0 ? (byte) 3 : (byte) 5);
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
        int i = lvb.Fj;
        arrayList.add(new lwb(this.i1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.Jj;
        arrayList.add(new lwb(this.i1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.q0}, (kwb) null, lvb.h5));
        arrayList.add(new lwb(this.H1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Mj));
        int i3 = lvb.w7;
        s7 s7Var = this.K1;
        arrayList.add(new lwb(s7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i3));
        arrayList.add(new lwb(s7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.x7));
        int i4 = lvb.Nj;
        s7 s7Var2 = this.Q1;
        arrayList.add(new lwb(s7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i4));
        arrayList.add(new lwb(s7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, lvb.Oj));
        int i5 = lvb.E8;
        arrayList.add(new lwb(s7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i5));
        int i6 = lvb.G8;
        arrayList.add(new lwb(s7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i6));
        s7 s7Var3 = this.C1;
        arrayList.add(new lwb(s7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i4));
        arrayList.add(new lwb(s7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i5));
        arrayList.add(new lwb(s7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, i6));
        l20 l20Var = this.z1;
        arrayList.add(new lwb(l20Var, new u89[]{l20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new lwb(l20Var, new u89[]{l20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new lwb(l20Var, new u89[]{l20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = lvb.i6;
        arrayList.add(new lwb(this.z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i7));
        arrayList.add(new lwb(this.V1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i7));
        m20 m20Var = this.A1;
        arrayList.add(new lwb(m20Var, new u89[]{m20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new lwb(m20Var, new u89[]{m20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new lwb(m20Var, new u89[]{m20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new lwb(this.A1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i7));
        int i8 = lvb.X5;
        arrayList.add(new lwb(this.r1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i8));
        arrayList.add(new lwb(this.s1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i8));
        arrayList.add(new lwb(this.H1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
        arrayList.add(new lwb(this.H1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h6));
        x20 x20Var = this.y1;
        arrayList.add(new lwb(x20Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(x20Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        x20 x20Var2 = this.B1;
        arrayList.add(new lwb(x20Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(x20Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.zj));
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
        dd9 dd9Var = (dd9) o20Var.H(childAt);
        int top = childAt instanceof h30 ? childAt.getTop() : childAt.getBottom();
        int M = pl.M(7.0f);
        if (top < pl.M(7.0f) || dd9Var == null || dd9Var.b() != 0) {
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
                this.r2.setInterpolator(j63.h);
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
            if (min <= 0.5f && mo2.h(lvb.v0(lvb.h5, this.H0)) > 0.699999988079071d) {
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
            this.r2.setInterpolator(j63.h);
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
            b8[] b8VarArr = this.O1;
            if (i >= b8VarArr.length) {
                return;
            }
            if (z2 || !A0(f, P2[i])) {
                b8 b8Var = b8VarArr[i];
                int i2 = lvb.E8;
                b8Var.d(lvb.v0(i2, this.H0), lvb.v0(i2, this.H0));
            } else {
                b8 b8Var2 = b8VarArr[i];
                int i3 = lvb.Hi;
                b8Var2.d(lvb.v0(i3, this.H0), lvb.v0(i3, this.H0));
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
    public final void R0(e97 e97Var, boolean z) {
        boolean z2;
        float f;
        int i;
        y20 y20Var = this.I1;
        if (y20Var != null) {
            if (y20Var.x) {
                i = (int) (e97Var.M0() * y20Var.getProgress());
            } else {
                if (this.x2 >= 0.0f) {
                    int i2 = this.w2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        y20Var.e(z, e97Var.b0);
                    } else {
                        y20Var.e(z, this.x2);
                    }
                    f = 1.0f;
                    if (!this.f2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                            if (MediaController.z().m0) {
                                f = ze4.H(this.a).u(this.q2, e97Var.b0);
                            }
                            this.e2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        axa axaVar = this.d2;
                        axaVar.m.i = f * 1000.0f;
                        axaVar.h();
                    }
                    if (z2) {
                        i = e97Var.i0;
                    } else {
                        i = (int) (e97Var.M0() * y20Var.getProgress());
                        e97Var.i0 = i;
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
            y20Var.g(e97Var);
        }
    }

    public final void S0() {
        int i = tla.N0;
        s7 s7Var = this.Q1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                s7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = lvb.Oj;
                s7Var.setTag(Integer.valueOf(i2));
                s7Var.setIconColor(lvb.v0(i2, this.H0));
                lvb.F1(s7Var.getBackground(), lvb.v0(i2, this.H0) & 436207615, true);
                s7Var.setContentDescription(ag6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (tla.I0) {
            if (i == 0) {
                s7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                s7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!tla.J0) {
            s7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            s7Var.setIcon(R.drawable.player_new_order);
        } else {
            s7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !tla.I0 && !tla.J0) {
            int i3 = lvb.Nj;
            s7Var.setTag(Integer.valueOf(i3));
            s7Var.setIconColor(lvb.v0(i3, this.H0));
            lvb.F1(s7Var.getBackground(), lvb.v0(lvb.i6, this.H0), true);
            s7Var.setContentDescription(ag6.M0(2131754781, null));
            return;
        }
        int i4 = lvb.Oj;
        s7Var.setTag(Integer.valueOf(i4));
        s7Var.setIconColor(lvb.v0(i4, this.H0));
        lvb.F1(s7Var.getBackground(), lvb.v0(i4, this.H0) & 436207615, true);
        if (i != 0) {
            s7Var.setContentDescription(ag6.M0(2131754782, null));
        } else if (tla.I0) {
            s7Var.setContentDescription(ag6.M0(2131744994, null));
        } else {
            s7Var.setContentDescription(ag6.M0(2131745698, null));
        }
    }

    public final void T0() {
        I0(this.T1, tla.I0);
        I0(this.U1, tla.J0);
        I0(this.S1, tla.N0 == 1);
        I0(this.R1, tla.N0 == 2);
    }

    public final void U0() {
        int v0 = lvb.v0(this.j2 ? lvb.a7 : lvb.h5, this.H0);
        if (v0 != this.J2) {
            this.J2 = v0;
            o0(v0);
        }
        int v02 = lvb.v0(lvb.Nj, this.H0);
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
            y20Var.setOuterColor(lvb.v0(lvb.Mj, this.H0));
        }
        boolean z = false;
        s7 s7Var = this.K1;
        if (s7Var != null) {
            float f = MediaController.z().r0;
            int v03 = lvb.v0(!A0(f, 1.0f) ? lvb.Hi : lvb.x7, this.H0);
            ewa ewaVar = this.L1;
            if (ewaVar != null) {
                ewaVar.a.u(v03);
                Paint paint = ewaVar.b;
                if (paint != null) {
                    paint.setColor(v03);
                }
            }
            lvb.F1(s7Var.getBackground(), v03 & 436207615, true);
            int i = 0;
            while (true) {
                b8[] b8VarArr = this.O1;
                if (i >= b8VarArr.length) {
                    break;
                }
                if (b8VarArr[i] != null) {
                    int v04 = lvb.v0(A0(f, P2[i]) ? lvb.Hi : lvb.E8, this.H0);
                    b8VarArr[i].d(v04, v04);
                }
                i++;
            }
        }
        b8 b8Var = this.E1;
        if (b8Var != null) {
            n20 n20Var = this.F1;
            if (n20Var != null && n20Var.b()) {
                z = true;
            }
            int v05 = lvb.v0(lvb.E8, this.H0);
            int v06 = lvb.v0(lvb.F8, this.H0);
            int i2 = lvb.Fi;
            b8Var.e(v05, v06, lvb.v0(i2, this.H0), z);
            this.E1.setSelectorColor((n20Var == null || !n20Var.b()) ? lvb.v0(lvb.i6, this.H0) : lvb.p1(0.1f, lvb.v0(i2, this.H0)));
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
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null) {
            if (!z) {
                this.n2 = null;
                return;
            }
        } else if (e97Var.J3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = e97Var == this.n2;
            this.n2 = e97Var;
            long j = e97Var.T;
            s7 s7Var = this.C1;
            if (j != 0 || e97Var.f1() <= -2000000000) {
                s7Var.setVisibility(4);
            } else {
                s7Var.setVisibility(0);
            }
            long B0 = e97.B0(e97Var.k);
            long j2 = e97Var.F0() != null ? e97Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && kh7.s1(this.a).E2(B0)) || kh7.s1(this.a).E2(e97.B0(e97Var.k)) || e97Var.k.noforwards;
            if (z3 != this.o2) {
                this.o2 = z3;
                j20 j20Var = this.t1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j20Var.getLayoutParams();
                layoutParams.height = pl.M(((z3 || D0()) ? 0 : 52) + rt7.I2);
                j20Var.setLayoutParams(layoutParams);
                View view = this.k1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = pl.M(rt7.I2 + ((D0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                s7Var.u(1);
                s7Var.u(2);
                s7Var.u(5);
                s7Var.u(6);
                s7Var.setAdditionalYOffset(-pl.M(16.0f));
            } else {
                s7Var.S(1);
                s7Var.S(2);
                s7Var.S(5);
                s7Var.setAdditionalYOffset(-pl.M(197.0f));
            }
            String str2 = e97Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(e97Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                ze4.H(this.a);
                file = ze4.O(e97Var.k, false, true);
            }
            Object[] objArr2 = tla.w0 && ((int) e97.B0(e97Var.k)) != 0 && e97Var.J3();
            boolean exists = file.exists();
            ImageView imageView2 = this.V1;
            y20 y20Var = this.I1;
            w86 w86Var = this.H1;
            if (exists || objArr2 == true) {
                os3.q(this.a).v(this);
                w86Var.setVisibility(4);
                y20Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String T0 = e97Var.T0();
                os3.q(this.a).a(T0, null, this);
                Float s = kr5.z().s(T0);
                w86Var.a(false, s != null ? s.floatValue() : 0.0f);
                w86Var.setVisibility(0);
                y20Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            R0(e97Var, !z2);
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
                ofFloat.setInterpolator(j63.g);
                ofFloat.addUpdateListener(new b30(objArr == true ? 1 : 0, bf0Var4, B));
                if (B) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(bf0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(j63.i);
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
                this.q2 = ze4.s(null, e97Var.F0());
                this.f2 = false;
                String u0 = e97Var.u0(false);
                lr5 C0 = C0(e97Var);
                if (TextUtils.isEmpty(u0)) {
                    bf0Var = bf0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (C0 != null) {
                        bf0Var.h(1, 0L, null, C0, e97Var, null, null, null);
                    } else {
                        str = null;
                        bf0Var.setImageDrawable(null);
                        bf0Var.invalidate();
                    }
                } else {
                    lr5 g = lr5.g(u0);
                    bf0Var = bf0Var2;
                    imageView = imageView2;
                    i = 8;
                    bf0Var.h(1, 0L, g, C0, e97Var, null, null, null);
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
            zl8 zl8Var = this.W1;
            if (G) {
                zl8Var.a(false, true);
                imageView.setContentDescription(ag6.M0(2131754925, str));
            } else {
                zl8Var.a(true, true);
                imageView.setContentDescription(ag6.M0(2131754926, str));
            }
            String z1 = e97Var.z1(true);
            String x1 = e97Var.x1(true);
            this.y1.setText(z1);
            this.B1.setText(x1);
            eh7 G1 = kh7.s1(this.a).G1();
            this.u1.setLoading(G1.c);
            J0(G1.b.contains(Long.valueOf(j2)));
            int M0 = (int) e97Var.M0();
            this.t2 = M0;
            TextView textView = this.P1;
            if (textView != null) {
                textView.setText(M0 != 0 ? pl.h0(M0, false, false) : "-:--");
            }
            s7 s7Var2 = this.K1;
            if (M0 > 600) {
                s7Var2.setVisibility(0);
            } else {
                s7Var2.setVisibility(i);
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
                arrayList2.add((e97) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((e97) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    e97 e97Var2 = (e97) arrayList2.get(i5);
                    lr5 C02 = C0(e97Var2);
                    if (C02 != null) {
                        if (C02.g != null) {
                            kr5 z7 = kr5.z();
                            z7.s.b(new oq5(z7, C02.g, (byte) 4));
                        } else {
                            ze4.H(this.a).X(C02, e97Var2, null, 0, 1);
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h30 h30Var;
        e97 messageObject;
        h30 h30Var2;
        e97 messageObject2;
        e97 e97Var;
        int i3 = rt7.j2;
        int i4 = rt7.h2;
        int i5 = rt7.i2;
        o20 o20Var = this.n1;
        if (i == i3 || i == i5 || i == i4) {
            V0(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = o20Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = o20Var.getChildAt(i6);
                    if ((childAt instanceof h30) && (messageObject = (h30Var = (h30) childAt).getMessageObject()) != null && (e97.R4(messageObject.k) || messageObject.J3())) {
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
                if (((e97) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = o20Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = o20Var.getChildAt(i7);
                    if ((childAt2 instanceof h30) && (messageObject2 = (h30Var2 = (h30) childAt2).getMessageObject()) != null && (e97.R4(messageObject2.k) || messageObject2.J3())) {
                        h30Var2.b(false, true);
                    }
                }
            }
            ti2 ti2Var = this.D1;
            if (ti2Var != null) {
                ti2Var.a(to.w());
                return;
            }
            return;
        }
        if (i == rt7.g2) {
            e97 e97Var2 = MediaController.z().v0;
            if (e97Var2 == null || !e97Var2.J3()) {
                return;
            }
            R0(e97Var2, false);
            return;
        }
        if (i == rt7.O4) {
            Q0(true);
            return;
        }
        int i8 = rt7.M0;
        f30 f30Var = this.p1;
        if (i == i8) {
            this.l2 = MediaController.z().R0;
            this.m2 = MediaController.z().S0;
            f30Var.f();
            return;
        }
        if (i == rt7.N0) {
            this.l2 = MediaController.z().R0;
            this.m2 = MediaController.z().S0;
            f30Var.f();
            if (tla.J0) {
                o20Var.G0();
                int intValue = ((Integer) objArr[0]).intValue();
                g96 g96Var = this.o1;
                g96Var.K0();
                int M0 = g96Var.M0();
                if (M0 != -1) {
                    View m = g96Var.m(M0);
                    g96Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == rt7.a2) {
            if (((String) objArr[0]).equals(this.q2)) {
                V0(false);
                this.f2 = true;
                return;
            }
            return;
        }
        if (i != rt7.Z1) {
            if (i == rt7.Y3) {
                V0(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.q2) || (e97Var = MediaController.z().v0) == null) {
            return;
        }
        if (!this.f2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.e2) >= 500) {
                r13 = MediaController.z().m0 ? ze4.H(this.a).u(this.q2, e97Var.b0) : 1.0f;
                this.e2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            axa axaVar = this.d2;
            axaVar.m.i = r13 * 1000.0f;
            axaVar.h();
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        rt7.f(this.a).n(this, rt7.h2);
        rt7.f(this.a).n(this, rt7.i2);
        rt7.f(this.a).n(this, rt7.j2);
        rt7.f(this.a).n(this, rt7.g2);
        rt7.f(this.a).n(this, rt7.a2);
        rt7.f(this.a).n(this, rt7.Z1);
        rt7.f(this.a).n(this, rt7.M0);
        rt7.f(this.a).n(this, rt7.N0);
        rt7.f(this.a).n(this, rt7.Y3);
        rt7.e().n(this, rt7.O4);
        os3.q(this.a).v(this);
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

    @Override // ms3
    public final int getObserverTag() {
        return this.u2;
    }

    @Override // ms3
    public final void i(long j, long j2) {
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
            ef4.g(e, true);
        }
        try {
            U0();
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
        try {
            float f = this.C2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && mo2.h(lvb.v0(lvb.h5, this.H0)) > 0.699999988079071d;
                if (z != this.B2) {
                    this.B2 = z;
                    pl.n3(this, z);
                }
            }
        } catch (Exception e3) {
            ef4.g(e3, true);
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
        s7 s7Var = this.K1;
        if (s7Var != null) {
            int v0 = lvb.v0(!A0(MediaController.z().r0, 1.0f) ? lvb.Hi : lvb.x7, this.H0);
            ewa ewaVar = this.L1;
            if (ewaVar != null) {
                ewaVar.a.u(v0);
                Paint paint = ewaVar.b;
                if (paint != null) {
                    paint.setColor(v0);
                }
            }
            s7Var.setBackground(lvb.f0(v0 & 436207615, 1, pl.M(14.0f)));
        }
        b8 b8Var = this.E1;
        if (b8Var != null) {
            n20 n20Var = this.F1;
            boolean z = n20Var != null && n20Var.b();
            int v02 = lvb.v0(lvb.E8, this.H0);
            int v03 = lvb.v0(lvb.F8, this.H0);
            int i = lvb.Fi;
            b8Var.e(v02, v03, lvb.v0(i, this.H0), z);
            this.E1.setSelectorColor((n20Var == null || !n20Var.b()) ? lvb.v0(lvb.i6, this.H0) : lvb.p1(0.1f, lvb.v0(i, this.H0)));
        }
    }

    @Override // ly0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.Ij));
        hashSet.add(Integer.valueOf(lvb.Mj));
        hashSet.add(Integer.valueOf(lvb.Lj));
        hashSet.add(Integer.valueOf(lvb.Zd));
        hashSet.add(Integer.valueOf(lvb.ae));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.md));
        hashSet.add(Integer.valueOf(lvb.ld));
        hashSet.add(Integer.valueOf(lvb.af));
        hashSet.add(Integer.valueOf(lvb.Ec));
        hashSet.add(Integer.valueOf(lvb.Ze));
    }

    public final ny5 y0(ny5 ny5Var, e97 e97Var) {
        eh7 G1 = kh7.s1(this.a).G1();
        TLRPC.Document F0 = e97Var.F0();
        long j = F0 != null ? F0.id : 0L;
        ny5 M = ny5Var.M();
        byte b = 0;
        M.b(R.drawable.ic_ab_back, ag6.M0(2131753741, null), new oo1(ny5Var, b), false);
        M.k();
        M.l(R.drawable.left_status_profile, ag6.M0(2131753898, null), new c20(this, e97Var, ny5Var, b), !G1.b.contains(Long.valueOf(j)));
        M.b(R.drawable.msg_saved, ag6.M0(2131753895, null), new c20(this, e97Var, ny5Var, (byte) 1), false);
        M.b(R.drawable.menu_download_round, ag6.M0(2131753899, null), new c20(this, e97Var, ny5Var, (byte) 2), false);
        M.k();
        M.p(12, pl.M(200.0f), ag6.M0(2131753900, null));
        return M;
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        s7 s7Var = this.Q1;
        int v0 = lvb.v0(((Integer) s7Var.getTag()).intValue(), this.H0);
        int v02 = lvb.v0(lvb.Nj, this.H0);
        int v03 = lvb.v0(lvb.i6, this.H0);
        if (!this.K2 || v0 != this.L2) {
            this.L2 = v0;
            s7Var.setIconColor(v0);
        }
        boolean z = this.K2;
        s7 s7Var2 = this.C1;
        if (!z || v02 != this.M2) {
            this.M2 = v02;
            s7Var2.setIconColor(v02);
        }
        if (!this.K2 || v03 != this.N2) {
            this.N2 = v03;
            lvb.F1(s7Var.getBackground(), v03, true);
            lvb.F1(s7Var2.getBackground(), v03, true);
        }
        this.K2 = true;
        this.H1.setProgressColor(lvb.v0(lvb.Mj, this.H0));
        T0();
        int i = lvb.G8;
        s7Var.I(lvb.v0(i, this.H0));
        int i2 = lvb.E8;
        s7Var2.O(lvb.v0(i2, this.H0), false);
        s7Var2.O(lvb.v0(i2, this.H0), true);
        s7Var2.I(lvb.v0(i, this.H0));
    }

    @Override // ms3
    public final void C(boolean z) {
    }

    @Override // ms3
    public final void O(String str) {
    }

    @Override // ms3
    public final void m(long j, long j2) {
    }
}
