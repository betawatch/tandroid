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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i30 extends my0 implements kp7, qr3 {
    public static i30 S2;
    public static final float[] T2 = {0.5f, 1.0f, 1.2f, 1.5f, 1.7f, 2.0f};
    public final hw5 A1;
    public int A2;
    public final y20 B1;
    public float B2;
    public final z20 C1;
    public int C2;
    public final m20 D1;
    public long D2;
    public final n20 E1;
    public long E2;
    public final z20 F1;
    public boolean F2;
    public final r7 G1;
    public float G2;
    public final li2 H1;
    public final p1 H2;
    public a8 I1;
    public t20 I2;
    public final o20 J1;
    public long J2;
    public final boolean K1;
    public float K2;
    public final l66 L1;
    public final v20 L2;
    public final a30 M1;
    public ValueAnimator M2;
    public final yoa N1;
    public int N2;
    public final r7 O1;
    public boolean O2;
    public final ura P1;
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
    public final xh8 a2;
    public final k20 b2;
    public final df0 c2;
    public final r7 d2;
    public final r7 e2;
    public boolean f2;
    public final View[] g2;
    public final qsa h2;
    public long i2;
    public boolean j2;
    public boolean k2;
    public final View l1;
    public int l2;
    public final x20 m1;
    public int m2;
    public final View n1;
    public final boolean n2;
    public final View o1;
    public final boolean o2;
    public boolean p1;
    public te7 p2;
    public boolean q1;
    public ArrayList q2;
    public final p20 r1;
    public s67 r2;
    public final v66 s1;
    public boolean s2;
    public final h30 t1;
    public int t2;
    public final LinearLayout u1;
    public String u2;
    public final TextView v1;
    public AnimatorSet v2;
    public final TextView w1;
    public int w2;
    public final k20 x1;
    public int x2;
    public final c61 y1;
    public final int y2;
    public final c61 z1;
    public final LaunchActivity z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i30(Activity activity, final wqb wqbVar) {
        super(1, wqbVar, (Context) activity, true);
        int i;
        r6 r6Var;
        TLRPC.User Y1;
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
        this.L2 = new v20(this);
        this.r = true;
        J();
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            i = s67Var.K1;
            this.a = i;
        } else {
            i = aec.t0;
            this.a = i;
        }
        this.z2 = (LaunchActivity) activity;
        this.y2 = sr3.q(i).k();
        op7.f(this.a).b(this, op7.f2);
        op7.f(this.a).b(this, op7.g2);
        op7.f(this.a).b(this, op7.h2);
        op7.f(this.a).b(this, op7.e2);
        op7.f(this.a).b(this, op7.Y1);
        op7.f(this.a).b(this, op7.X1);
        op7.f(this.a).b(this, op7.K0);
        op7.f(this.a).b(this, op7.L0);
        op7.f(this.a).b(this, op7.W3);
        op7.e().b(this, op7.M4);
        w20 w20Var = new w20(this, activity);
        this.b = w20Var;
        final byte b2 = 0;
        w20Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, 0, i2, 0);
        x20 x20Var = new x20(this, activity, wqbVar, b2);
        this.m1 = x20Var;
        x20Var.setBackgroundColor(0);
        x20Var.setBackButtonImage(R.drawable.ic_ab_back);
        int i3 = brb.Fj;
        asb.l(x20Var, 1, i3, wqbVar);
        asb.l(x20Var, 3, brb.Ej, wqbVar);
        asb.l(x20Var, 5, i3, wqbVar);
        asb.l(x20Var, 6, brb.Gj, wqbVar);
        x20Var.setOccupyStatusBar(true);
        r6 u = x20Var.u();
        u.setLayoutParams(dve.e(-1, -1, op7.D1));
        View view = new View(activity);
        this.l1 = view;
        asb.h(brb.h5, wqbVar, view);
        x20Var.addView(view, 0, dve.e(-1, -1, op7.D1));
        view.setAlpha(0.0f);
        x20Var.setAlpha(0.0f);
        x20Var.setActionBarMenuOnItemClick(new r8(this, (byte) 3));
        View view2 = new View(activity);
        this.n1 = view2;
        view2.setAlpha(0.0f);
        view2.setBackgroundResource(R.drawable.header_shadow);
        View view3 = new View(activity);
        this.o1 = view3;
        asb.h(brb.V5, wqbVar, view3);
        k20 k20Var = new k20(this, activity, (byte) 2);
        this.x1 = k20Var;
        y20 y20Var = new y20(this, activity);
        this.B1 = y20Var;
        k20Var.addView(y20Var, dve.d(44, 44.0f, 53, 0.0f, 20.0f, 20.0f, 0.0f));
        z20 z20Var = new z20(this, activity, activity, b2);
        this.C1 = z20Var;
        k20Var.addView(z20Var, dve.d(-1, -2.0f, 51, 20.0f, 20.0f, 20.0f, 0.0f));
        z20 z20Var2 = new z20(this, activity, activity, b);
        this.F1 = z20Var2;
        k20Var.addView(z20Var2, dve.d(-1, -2.0f, 51, 14.0f, 47.0f, 20.0f, 0.0f));
        a30 a30Var = new a30(this, activity, wqbVar);
        this.M1 = a30Var;
        a30Var.setLineWidth(4);
        a30Var.setDelegate(new tp9((Object) this, (byte) 8));
        a30Var.setReportChanges(true);
        k20Var.addView(a30Var, dve.d(-1, 44.0f, 51, 5.0f, 67.0f, 5.0f, 0.0f));
        qsa qsaVar = new qsa(new bm4(0.0f));
        rsa rsaVar = new rsa();
        rsaVar.b(750.0f);
        rsaVar.a(1.0f);
        qsaVar.m = rsaVar;
        qsaVar.b(new h20(this, b2));
        this.h2 = qsaVar;
        l66 l66Var = new l66(activity);
        this.L1 = l66Var;
        l66Var.setVisibility(4);
        asb.h(brb.Kj, wqbVar, l66Var);
        l66Var.setProgressColor(brb.v0(brb.Mj, this.J0));
        k20Var.addView(l66Var, dve.d(-1, 2.0f, 51, 21.0f, 90.0f, 21.0f, 0.0f));
        yoa yoaVar = new yoa(activity);
        this.N1 = yoaVar;
        yoaVar.setTextSize(12);
        yoaVar.l("0:00", false);
        int i4 = brb.Jj;
        asb.W(yoaVar, i4, wqbVar);
        yoaVar.setImportantForAccessibility(2);
        k20Var.addView(yoaVar, dve.d(100, -2.0f, 51, 20.0f, 98.0f, 0.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.T1 = textView;
        textView.setTextSize(1, 12.0f);
        asb.X(textView, i4, wqbVar);
        textView.setGravity(17);
        textView.setImportantForAccessibility(2);
        k20Var.addView(textView, dve.d(-2, -2.0f, 53, 0.0f, 96.0f, 20.0f, 0.0f));
        r7 r7Var = new r7(activity, null, 0, brb.v0(i4, this.J0), false, wqbVar);
        this.O1 = r7Var;
        r7Var.setLongClickEnabled(false);
        r7Var.setShowSubmenuByMove(false);
        r7Var.setAdditionalYOffset(-hm.L(224.0f));
        r7Var.setContentDescription(nd6.M0(2131754800, null));
        r7Var.setDelegate(new u10(this, b2));
        ura uraVar = new ura();
        this.P1 = uraVar;
        r7Var.setIcon(uraVar);
        float[] fArr = {1.0f, 1.5f, 2.0f};
        v7 v7Var = new v7(getContext(), wqbVar);
        this.Q1 = v7Var;
        v7Var.setRoundRadiusDp(6.0f);
        v7Var.setDrawShadow(true);
        v7Var.setOnValueChange(new v10(this, b2));
        a8VarArr[0] = r7Var.e(0, R.drawable.msg_speed_slow, nd6.M0(2131744891, null));
        a8VarArr[1] = r7Var.e(1, R.drawable.msg_speed_normal, nd6.M0(2131744892, null));
        a8VarArr[2] = r7Var.e(2, R.drawable.msg_speed_medium, nd6.M0(2131744893, null));
        a8VarArr[3] = r7Var.e(3, R.drawable.msg_speed_fast, nd6.M0(2131744895, null));
        a8VarArr[4] = r7Var.e(4, R.drawable.msg_speed_veryfast, nd6.M0(2131744889, null));
        a8VarArr[5] = r7Var.e(5, R.drawable.msg_speed_superfast, nd6.M0(2131744890, null));
        if (hm.p >= 3.0f) {
            r7Var.setPadding(0, 1, 0, 0);
        }
        r7Var.setAdditionalXOffset(hm.L(8.0f));
        r7Var.setAdditionalYOffset(-hm.L(400.0f));
        r7Var.setShowedFromBottom(true);
        k20Var.addView(r7Var, dve.d(36, 36.0f, 53, 0.0f, 86.0f, 20.0f, 0.0f));
        r7Var.setOnClickListener(new t(this, fArr, (byte) 19));
        r7Var.setOnLongClickListener(new v0(this, wqbVar, b));
        W0(false);
        k20 k20Var2 = new k20(this, activity, b2);
        k20Var.addView(k20Var2, dve.d(-1, 66.0f, 51, 0.0f, 111.0f, 0.0f, 0.0f));
        r7 r7Var2 = new r7(activity, null, 0, 0, false, wqbVar);
        this.U1 = r7Var2;
        viewArr[0] = r7Var2;
        r7Var2.setLongClickEnabled(false);
        r7Var2.setShowSubmenuByMove(false);
        r7Var2.setAdditionalYOffset(-hm.L(166.0f));
        int i5 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i5, this.J0), 1, hm.L(18.0f));
        wrb M = asb.M(i5);
        r7Var2.setBackground(f0);
        asb.j(r7Var2, f0, null, M, wqbVar);
        k20Var2.addView(r7Var2, dve.e(48, 48, 51));
        r7Var2.setOnClickListener(new View.OnClickListener(this) { // from class: w10
            public final /* synthetic */ i30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b3 = b2;
                i30 i30Var = this.b;
                switch (b3) {
                    case 0:
                        i30Var.Z0();
                        i30Var.U1.U(null, null);
                        break;
                    default:
                        o20 o20Var = i30Var.J1;
                        s67 s67Var2 = MediaController.z().v0;
                        if (s67Var2 != null) {
                            char c = 1;
                            bw5 H = bw5.H(i30Var.c, i30Var.J0, view4, true);
                            bw5 E0 = i30Var.E0(H, s67Var2);
                            byte b4 = 0;
                            if (!i30Var.J0()) {
                                H.k(R.drawable.msg_stories_save, nd6.M0(2131753877, null), new b20(H, E0, b4), !i30Var.s2);
                                if (!i30Var.s2 && H.z() != null) {
                                    H.z().setRightIcon(R.drawable.msg_arrowright);
                                }
                                H.j();
                            }
                            H.k(R.drawable.msg_forward, nd6.M0(2131750515, null), new c20(i30Var, H, b4), !i30Var.s2);
                            H.k(R.drawable.msg_shareout, nd6.M0(2131745155, null), new c20(i30Var, H, c == true ? 1 : 0), !i30Var.s2);
                            H.k(R.drawable.msg_message, nd6.M0(2131745038, null), new c20(i30Var, H, (byte) 2), s67Var2.e1() > 0);
                            if (i30Var.K1) {
                                a8 a8Var = new a8(0, H.d, H.e, false, false);
                                H.c(a8Var);
                                i30Var.I1 = a8Var;
                                a8Var.j(nd6.M0(2131743212, null), R.drawable.menu_video_chromecast, null);
                                i30Var.I1.setOnClickListener(new t(i30Var, H, (byte) 20));
                                hm.B2(o20Var);
                                i30Var.I1.addView(o20Var, 0, dve.c(-1.0f, -1));
                                i30Var.updateColors();
                            }
                            H.l(R.drawable.msg_delete, new c20(i30Var, H, (byte) 3), nd6.M0(2131746340, null), i30Var.J0(), true);
                            H.Y(hm.L(64.0f));
                            H.a0();
                            break;
                        }
                        break;
                }
            }
        });
        this.V1 = r7Var2.e(3, R.drawable.player_new_repeatone, nd6.M0(2131745968, null));
        this.W1 = r7Var2.e(4, R.drawable.player_new_repeatall, nd6.M0(2131745971, null));
        r7Var2.a(-1).getLayoutParams().height = hm.L(4.0f);
        this.X1 = r7Var2.e(2, R.drawable.player_new_shuffle, nd6.M0(2131745018, null));
        r7Var2.a(-1).getLayoutParams().height = hm.L(4.0f);
        this.Y1 = r7Var2.e(1, R.drawable.player_new_order, nd6.M0(2131745722, null));
        r7Var2.setShowedFromBottom(true);
        r7Var2.setDelegate(new u10(this, b));
        int i6 = brb.Nj;
        int v0 = brb.v0(i6, this.J0);
        float scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        m20 m20Var = new m20(this, activity, scaledTouchSlop);
        this.D1 = m20Var;
        viewArr[1] = m20Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        m20Var.setScaleType(scaleType);
        m20Var.f(R.raw.player_prev, 20, 20, null);
        m20Var.h(v0, "Triangle 3");
        m20Var.h(v0, "Triangle 4");
        m20Var.h(v0, "Rectangle 4");
        hg0 f02 = brb.f0(brb.v0(i5, this.J0), 1, hm.L(22.0f));
        wrb M2 = asb.M(i5);
        m20Var.setBackground(f02);
        asb.j(m20Var, f02, null, M2, wqbVar);
        k20Var2.addView(m20Var, dve.e(48, 48, 51));
        m20Var.setContentDescription(nd6.M0(2131754795, null));
        ImageView imageView = new ImageView(activity);
        this.Z1 = imageView;
        viewArr[2] = imageView;
        imageView.setScaleType(scaleType);
        xh8 xh8Var = new xh8(28);
        this.a2 = xh8Var;
        imageView.setImageDrawable(xh8Var);
        xh8Var.a(!MediaController.z().G(), false);
        asb.s(imageView, i6, wqbVar, PorterDuff.Mode.MULTIPLY);
        hg0 f03 = brb.f0(brb.v0(i5, this.J0), 1, hm.L(24.0f));
        wrb M3 = asb.M(i5);
        imageView.setBackground(f03);
        asb.j(imageView, f03, null, M3, wqbVar);
        k20Var2.addView(imageView, dve.e(48, 48, 51));
        imageView.setOnClickListener(new x10((byte) 0));
        n20 n20Var = new n20(this, activity, scaledTouchSlop);
        this.E1 = n20Var;
        viewArr[3] = n20Var;
        n20Var.setScaleType(scaleType);
        n20Var.f(R.raw.player_prev, 20, 20, null);
        n20Var.h(v0, "Triangle 3");
        n20Var.h(v0, "Triangle 4");
        n20Var.h(v0, "Rectangle 4");
        n20Var.setRotation(180.0f);
        hg0 f04 = brb.f0(brb.v0(i5, this.J0), 1, hm.L(22.0f));
        wrb M4 = asb.M(i5);
        n20Var.setBackground(f04);
        asb.j(n20Var, f04, null, M4, wqbVar);
        k20Var2.addView(n20Var, dve.e(48, 48, 51));
        n20Var.setContentDescription(nd6.M0(2131747949, null));
        r7 r7Var3 = new r7(activity, null, 0, v0, false, wqbVar);
        this.G1 = r7Var3;
        viewArr[4] = r7Var3;
        li2 li2Var = new li2(activity, R.drawable.ic_ab_other, wqbVar);
        this.H1 = li2Var;
        r7Var3.setIcon(li2Var);
        r7Var3.setLongClickEnabled(false);
        r7Var3.setAdditionalYOffset(-hm.L(197.0f));
        final byte b3 = 1;
        hg0 f05 = brb.f0(brb.v0(i5, this.J0), 1, hm.L(18.0f));
        wrb M5 = asb.M(i5);
        r7Var3.setBackground(f05);
        asb.j(r7Var3, f05, null, M5, wqbVar);
        r7Var3.setOnClickListener(new View.OnClickListener(this) { // from class: w10
            public final /* synthetic */ i30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                i30 i30Var = this.b;
                switch (b32) {
                    case 0:
                        i30Var.Z0();
                        i30Var.U1.U(null, null);
                        break;
                    default:
                        o20 o20Var = i30Var.J1;
                        s67 s67Var2 = MediaController.z().v0;
                        if (s67Var2 != null) {
                            char c = 1;
                            bw5 H = bw5.H(i30Var.c, i30Var.J0, view4, true);
                            bw5 E0 = i30Var.E0(H, s67Var2);
                            byte b4 = 0;
                            if (!i30Var.J0()) {
                                H.k(R.drawable.msg_stories_save, nd6.M0(2131753877, null), new b20(H, E0, b4), !i30Var.s2);
                                if (!i30Var.s2 && H.z() != null) {
                                    H.z().setRightIcon(R.drawable.msg_arrowright);
                                }
                                H.j();
                            }
                            H.k(R.drawable.msg_forward, nd6.M0(2131750515, null), new c20(i30Var, H, b4), !i30Var.s2);
                            H.k(R.drawable.msg_shareout, nd6.M0(2131745155, null), new c20(i30Var, H, c == true ? 1 : 0), !i30Var.s2);
                            H.k(R.drawable.msg_message, nd6.M0(2131745038, null), new c20(i30Var, H, (byte) 2), s67Var2.e1() > 0);
                            if (i30Var.K1) {
                                a8 a8Var = new a8(0, H.d, H.e, false, false);
                                H.c(a8Var);
                                i30Var.I1 = a8Var;
                                a8Var.j(nd6.M0(2131743212, null), R.drawable.menu_video_chromecast, null);
                                i30Var.I1.setOnClickListener(new t(i30Var, H, (byte) 20));
                                hm.B2(o20Var);
                                i30Var.I1.addView(o20Var, 0, dve.c(-1.0f, -1));
                                i30Var.updateColors();
                            }
                            H.l(R.drawable.msg_delete, new c20(i30Var, H, (byte) 3), nd6.M0(2131746340, null), i30Var.J0(), true);
                            H.Y(hm.L(64.0f));
                            H.a0();
                            break;
                        }
                        break;
                }
            }
        });
        k20Var2.addView(r7Var3, dve.e(48, 48, 51));
        o20 o20Var = new o20(this, activity, (byte) 0);
        this.J1 = o20Var;
        this.K1 = true;
        try {
            o20Var.setRouteSelector(je1.c(activity).a());
        } catch (Exception e) {
            fd4.g(e, true);
            this.K1 = false;
        }
        this.J1.setVisibility(4);
        li2 li2Var2 = this.H1;
        if (li2Var2 != null) {
            li2Var2.a(gp.w());
        }
        this.G1.setShowedFromBottom(true);
        this.G1.setDelegate(new u10(this, (byte) 2));
        this.G1.setContentDescription(nd6.M0(2131754834, null));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.u1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        this.b.addView(linearLayout, dve.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p8((byte) 15));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.music_empty);
        asb.s(imageView2, brb.W5, wqbVar, PorterDuff.Mode.MULTIPLY);
        linearLayout.addView(imageView2, dve.o(-2, -2));
        TextView textView2 = new TextView(activity);
        this.v1 = textView2;
        int i7 = brb.X5;
        asb.X(textView2, i7, wqbVar);
        textView2.setGravity(17);
        textView2.setText(nd6.M0(2131747942, null));
        textView2.setTypeface(hm.o());
        textView2.setTextSize(1, 17.0f);
        textView2.setPadding(hm.L(40.0f), 0, hm.L(40.0f), 0);
        linearLayout.addView(textView2, dve.t(-2, -2, 17, 0, 11, 0, 0));
        TextView textView3 = new TextView(activity);
        this.w1 = textView3;
        asb.X(textView3, i7, wqbVar);
        textView3.setGravity(17);
        textView3.setTextSize(1, 15.0f);
        textView3.setPadding(hm.L(40.0f), 0, hm.L(40.0f), 0);
        linearLayout.addView(textView3, dve.t(-2, -2, 17, 0, 6, 0, 0));
        p20 p20Var = new p20(this, activity);
        this.r1 = p20Var;
        p20Var.setClipToPadding(false);
        getContext();
        v66 v66Var = new v66(1, false);
        this.s1 = v66Var;
        p20Var.setLayoutManager(v66Var);
        p20Var.setHorizontalScrollBarEnabled(false);
        p20Var.setVerticalScrollBarEnabled(false);
        this.b.addView(p20Var, dve.e(-1, -1, 51));
        h30 h30Var = new h30(this, activity);
        this.t1 = h30Var;
        p20Var.setAdapter(h30Var);
        asb.l(p20Var, 21, brb.A5, wqbVar);
        p20Var.setOnItemClickListener(new m5((byte) 1));
        p20Var.setOnItemLongClickListener(new u10(this, (byte) 3));
        p20Var.setOnScrollListener(new y(this, (byte) 6));
        c61 c61Var = new c61(wqbVar, activity, true);
        c61Var.setRoundRadius(24);
        this.y1 = c61Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "+ ");
        final byte b4 = 0;
        spannableStringBuilder.setSpan(new do2(R.drawable.filled_track_add, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) nd6.M0(2131753886, null));
        c61Var.setText(spannableStringBuilder);
        c61Var.setOnClickListener(new View.OnClickListener(this) { // from class: j20
            public final /* synthetic */ i30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b5 = b4;
                wqb wqbVar2 = wqbVar;
                i30 i30Var = this.b;
                switch (b5) {
                    case 0:
                        s67 s67Var2 = MediaController.z().v0;
                        if (s67Var2 != null && i30Var.z2 != null) {
                            i30Var.M0(s67Var2, true, new kd((byte) 10), false);
                            i30Var.P0(true);
                            ht2.v(null, 2131753873, new d41((FrameLayout) i30Var.b, wqbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        s67 s67Var3 = MediaController.z().v0;
                        if (s67Var3 != null && i30Var.z2 != null) {
                            i30Var.M0(s67Var3, false, new kd((byte) 10), false);
                            i30Var.P0(false);
                            ht2.v(null, 2131753872, new d41((FrameLayout) i30Var.b, wqbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.x1.addView(c61Var, dve.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        final byte b5 = 1;
        c61 c61Var2 = new c61(wqbVar, activity, true);
        c61Var2.setRoundRadius(24);
        c61Var2.e();
        this.z1 = c61Var2;
        c61Var2.setText(nd6.M0(2131753878, null));
        c61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: j20
            public final /* synthetic */ i30 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b52 = b5;
                wqb wqbVar2 = wqbVar;
                i30 i30Var = this.b;
                switch (b52) {
                    case 0:
                        s67 s67Var2 = MediaController.z().v0;
                        if (s67Var2 != null && i30Var.z2 != null) {
                            i30Var.M0(s67Var2, true, new kd((byte) 10), false);
                            i30Var.P0(true);
                            ht2.v(null, 2131753873, new d41((FrameLayout) i30Var.b, wqbVar2), R.raw.saved_messages, 36);
                            break;
                        }
                        break;
                    default:
                        s67 s67Var3 = MediaController.z().v0;
                        if (s67Var3 != null && i30Var.z2 != null) {
                            i30Var.M0(s67Var3, false, new kd((byte) 10), false);
                            i30Var.P0(false);
                            ht2.v(null, 2131753872, new d41((FrameLayout) i30Var.b, wqbVar2), R.raw.ic_delete, 36);
                            break;
                        }
                        break;
                }
            }
        });
        this.x1.addView(c61Var2, dve.d(-1, 42.0f, 87, 12.0f, 12.0f, 12.0f, 12.0f));
        te7 te7Var = MediaController.z().R0;
        this.p2 = te7Var;
        boolean z = te7Var != null;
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
        a.I = new q20(this, (byte) 0);
        this.e2 = a;
        a.setContentDescription(nd6.M0(2131745532, null));
        EditTextBoldCursor searchField = a.getSearchField();
        searchField.setHint(nd6.M0(2131745532, null));
        int i8 = brb.Fj;
        asb.X(searchField, i8, wqbVar);
        asb.D(searchField, brb.Jj, wqbVar);
        asb.l(searchField, 30, i8, wqbVar);
        if (z) {
            p20Var.t1();
            t0(brb.v0(brb.a7, wqbVar));
            this.m1.setAlpha(1.0f);
            this.l1.setAlpha(0.0f);
            v20 v20Var = this.L2;
            x20 x20Var2 = this.m1;
            Float valueOf = Float.valueOf(0.0f);
            v20Var.getClass();
            v20Var.a(x20Var2, valueOf);
        }
        boolean z2 = this.q2.size() > 1;
        h30Var.h = z2;
        if (z2) {
            p20Var.setVisibility(0);
            p20Var.setTranslationY(0.0f);
        } else {
            p20Var.setVisibility(8);
            p20Var.setTranslationY(hm.q.y);
        }
        h30Var.f();
        this.m1.setTitle(nd6.M0(2131753913, null));
        te7 te7Var2 = this.p2;
        if (te7Var2 != null) {
            long j = te7Var2.b;
            long e2 = aec.h(this.a).e();
            x20 x20Var3 = this.m1;
            if (j == e2) {
                x20Var3.setTitle(nd6.M0(2131746338, null));
            } else {
                x20Var3.setTitle(nd6.a0(null, null, 2131746339, fh3.s(this.p2.b)));
            }
        } else if (s67Var != null && MediaController.z().D0 == null) {
            long B0 = s67.B0(s67Var.k);
            boolean B = fh3.B(B0);
            int i9 = this.a;
            if (B) {
                TLRPC.EncryptedChat b1 = ye7.t1(i9).b1(Integer.valueOf((int) (B0 & 4294967295L)));
                if (b1 != null && (Y1 = ye7.t1(this.a).Y1(Long.valueOf(b1.user_id))) != null) {
                    this.m1.setTitle(rw2.m(0, Y1.first_name, Y1.last_name));
                }
            } else if (B0 == aec.h(i9).e()) {
                long P1 = s67Var.P1();
                x20 x20Var4 = this.m1;
                if (P1 == 2666000) {
                    x20Var4.setTitle(nd6.M0(2131754213, null));
                } else {
                    x20Var4.setTitle(nd6.M0(2131745597, null));
                }
            } else {
                boolean D = fh3.D(B0);
                int i10 = this.a;
                if (D) {
                    TLRPC.User Y12 = ye7.t1(i10).Y1(Long.valueOf(B0));
                    if (Y12 != null) {
                        this.m1.setTitle(rw2.m(0, Y12.first_name, Y12.last_name));
                    }
                } else {
                    TLRPC.Chat N0 = ye7.t1(i10).N0(Long.valueOf(-B0));
                    if (N0 != null) {
                        this.m1.setTitle(N0.title);
                    }
                }
            }
        }
        if (J0()) {
            c61Var.setVisibility(8);
            c61Var2.setVisibility(8);
            hw5 hw5Var = new hw5(new r20(this, (byte) 0));
            this.A1 = hw5Var;
            hw5Var.h(p20Var);
        }
        this.b.addView(this.x1, dve.e(-1, ((J0() || this.s2) ? 0 : 52) + op7.I2, 83));
        this.b.addView(this.o1, new FrameLayout.LayoutParams(-1, hm.e1(), 83));
        ((FrameLayout.LayoutParams) this.x1.getLayoutParams()).height = hm.L(((J0() || this.s2) ? 0 : 52) + op7.I2);
        ((FrameLayout.LayoutParams) this.o1.getLayoutParams()).bottomMargin = hm.L(op7.I2 + ((J0() || this.s2) ? 0 : 52));
        this.b.addView(this.n1, dve.c(3.0f, -1));
        this.b.addView(this.m1);
        k20 k20Var3 = new k20(this, activity, (byte) 1);
        this.b2 = k20Var3;
        k20Var3.setAlpha(0.0f);
        k20Var3.setVisibility(4);
        this.c.addView(k20Var3);
        df0 df0Var = new df0(activity);
        this.c2 = df0Var;
        df0Var.setAspectFit(true);
        df0Var.setRoundRadius(hm.L(8.0f));
        df0Var.setScaleX(0.9f);
        df0Var.setScaleY(0.9f);
        k20Var3.addView(df0Var, dve.d(-1, -1.0f, 51, 30.0f, 30.0f, 30.0f, 30.0f));
        b1(false);
        Y0();
        linearLayout.setVisibility((this.q1 && h30Var.b() == 0) ? 0 : 8);
        U0();
    }

    public static boolean G0(float f, float f2) {
        return Math.abs(f - f2) < 0.05f;
    }

    public static ep5 I0(s67 s67Var) {
        TLRPC.Document F0 = s67Var.F0();
        TLRPC.PhotoSize w = F0 != null ? ad4.w(F0.thumbs, 360, false, null, false) : null;
        if (!(w instanceof TLRPC.TL_photoSize) && !(w instanceof TLRPC.TL_photoSizeProgressive)) {
            w = null;
        }
        if (w != null) {
            return ep5.c(w, F0);
        }
        String u0 = s67Var.u0(true);
        if (u0 != null) {
            return ep5.g(u0);
        }
        return null;
    }

    @Override // my0
    public final boolean D() {
        return false;
    }

    public final bw5 E0(bw5 bw5Var, s67 s67Var) {
        se7 H1 = ye7.t1(this.a).H1();
        TLRPC.Document F0 = s67Var.F0();
        long j = F0 != null ? F0.id : 0L;
        bw5 K = bw5Var.K();
        byte b = 0;
        K.b(R.drawable.ic_ab_back, nd6.M0(2131753717, null), new vo1(bw5Var, b), false);
        K.j();
        K.k(R.drawable.left_status_profile, nd6.M0(2131753874, null), new d20(this, s67Var, bw5Var, b), !H1.b.contains(Long.valueOf(j)));
        K.b(R.drawable.msg_saved, nd6.M0(2131753871, null), new d20(this, s67Var, bw5Var, (byte) 1), false);
        K.b(R.drawable.menu_download_round, nd6.M0(2131753875, null), new d20(this, s67Var, bw5Var, (byte) 2), false);
        K.j();
        K.o(12, hm.L(200.0f), nd6.M0(2131753876, null));
        return K;
    }

    public final void F0() {
        r7 r7Var = this.U1;
        int v0 = brb.v0(((Integer) r7Var.getTag()).intValue(), this.J0);
        int v02 = brb.v0(brb.Nj, this.J0);
        int v03 = brb.v0(brb.i6, this.J0);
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
            brb.F1(r7Var.getBackground(), v03, true);
            brb.F1(r7Var2.getBackground(), v03, true);
        }
        this.O2 = true;
        this.L1.setProgressColor(brb.v0(brb.Mj, this.J0));
        Z0();
        int i = brb.G8;
        r7Var.I(brb.v0(i, this.J0));
        int i2 = brb.E8;
        r7Var2.O(brb.v0(i2, this.J0), false);
        r7Var2.O(brb.v0(i2, this.J0), true);
        r7Var2.I(brb.v0(i, this.J0));
    }

    public final void H0(s67 s67Var) {
        ArrayList t;
        TLRPC.TL_document tL_document;
        int i = aec.t0;
        int i2 = this.a;
        LaunchActivity launchActivity = this.z2;
        if (i != i2) {
            launchActivity.N0(i2);
        }
        Bundle j = te4.j(3, "onlySelect", "dialogsType", true);
        j.putBoolean("canSelectTopics", true);
        bl3 bl3Var = new bl3(j);
        if (s67Var.e1() >= 0) {
            t = te4.t(s67Var);
            tL_document = null;
        } else {
            if (!(s67Var.F0() instanceof TLRPC.TL_document)) {
                return;
            }
            tL_document = (TLRPC.TL_document) s67Var.F0();
            t = null;
        }
        bl3Var.E2 = new ou((Object) this, (Object) t, (Object) tL_document, (Object) s67Var, (byte) 1);
        launchActivity.t0(bl3Var);
        dismiss();
    }

    public final boolean J0() {
        te7 te7Var = this.p2;
        return te7Var != null && te7Var.b == aec.h(this.a).e();
    }

    public final void K0(int i) {
        LaunchActivity launchActivity;
        s67 s67Var = MediaController.z().v0;
        if (s67Var == null || (launchActivity = this.z2) == null) {
            return;
        }
        if (i == 1) {
            H0(s67Var);
            return;
        }
        if (i == 2) {
            Q0(s67Var);
            return;
        }
        byte b = 0;
        if (i != 4) {
            if (i == 5) {
                L0(s67Var);
                return;
            }
            if (i == 6) {
                si2.C().R(MediaController.z().x());
                this.J1.performClick();
                return;
            } else {
                if (i == 7) {
                    M0(s67Var, false, new y10(this, s67Var, b), false);
                    return;
                }
                if (i == 8) {
                    k4a k4aVar = new k4a(getContext(), true, null, new a20(this, b), null);
                    k4aVar.c2 = true;
                    k4aVar.U1 = false;
                    k4aVar.j2.O(true);
                    k4aVar.show();
                    return;
                }
                return;
            }
        }
        int i2 = aec.t0;
        int i3 = this.a;
        if (i2 != i3) {
            launchActivity.N0(i3);
        }
        Bundle bundle = new Bundle();
        long B0 = s67.B0(s67Var.k);
        if (fh3.B(B0)) {
            bundle.putInt("enc_id", (int) (B0 & 4294967295L));
        } else if (fh3.D(B0)) {
            bundle.putLong("user_id", B0);
        } else {
            TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-B0));
            if (N0 != null && N0.migrated_to != null) {
                bundle.putLong("migrated_to", B0);
                B0 = -N0.migrated_to.channel_id;
            }
            bundle.putLong("chat_id", -B0);
        }
        bundle.putInt("message_id", s67Var.e1());
        op7.f(this.a).k(op7.s, new Object[0]);
        launchActivity.u0(new zv1(bundle), false, false);
        dismiss();
    }

    public final void L0(s67 s67Var) {
        if (Build.VERSION.SDK_INT <= 28 || f21.b) {
            LaunchActivity launchActivity = this.z2;
            if (launchActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                launchActivity.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                return;
            }
        }
        String B = ad4.B(s67Var.F0());
        if (TextUtils.isEmpty(B)) {
            B = s67Var.S0();
        }
        String str = B;
        String str2 = s67Var.k.attachPath;
        if (str2 != null && str2.length() > 0 && !bq1.t(str2)) {
            str2 = null;
        }
        byte b = 1;
        if (str2 == null || str2.length() == 0) {
            ad4.G(this.a);
            str2 = ad4.M(s67Var.k, false, true).toString();
        }
        String str3 = s67Var.F0() != null ? s67Var.F0().mime_type : "";
        MediaController.g0(str2, this.z2, 3, str, str3, new a20(this, b));
    }

    public final void M0(s67 s67Var, boolean z, Runnable runnable, boolean z2) {
        TLRPC.Document F0 = s67Var.F0();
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_account_saveMusic, new e20(this, z2, s67Var, z, runnable, j, F0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r4.getBottom() <= r7.getMeasuredHeight()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N0(boolean z) {
        s67 s67Var = MediaController.z().v0;
        boolean z2 = false;
        if (s67Var != null) {
            if (z) {
                p20 p20Var = this.r1;
                int childCount = p20Var.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = p20Var.getChildAt(i);
                    if (!(childAt instanceof j30) || ((j30) childAt).getMessageObject() != s67Var) {
                        i++;
                    }
                }
            }
            int indexOf = this.q2.indexOf(s67Var);
            if (this.o2) {
                indexOf++;
            }
            if (indexOf >= 0) {
                boolean z3 = rha.K0;
                z2 = true;
                v66 v66Var = this.s1;
                if (z3) {
                    v66Var.m0(indexOf);
                    return true;
                }
                v66Var.m0(this.q2.size() - indexOf);
            }
        }
        return z2;
    }

    public final void O0(a8 a8Var, boolean z) {
        if (z) {
            int i = brb.Oj;
            a8Var.setTextColor(brb.v0(i, this.J0));
            a8Var.setIconColor(brb.v0(i, this.J0));
        } else {
            int i2 = brb.E8;
            a8Var.setTextColor(brb.v0(i2, this.J0));
            a8Var.setIconColor(brb.v0(i2, this.J0));
        }
    }

    @Override // my0
    public final int P() {
        k20 k20Var = this.x1;
        if (k20Var == null) {
            return 0;
        }
        if (this.q2.size() <= 1) {
            return k20Var.getMeasuredHeight() + this.t0;
        }
        int L = hm.L(13.0f);
        int translationY = (int) (this.r1.getTranslationY() + ((this.t2 - this.t0) - L));
        if (this.t0 + translationY < a.getCurrentActionBarHeight()) {
            float L2 = hm.L(4.0f) + L;
            translationY -= (int) ((a.getCurrentActionBarHeight() - L2) * Math.min(1.0f, ((a.getCurrentActionBarHeight() - translationY) - this.t0) / L2));
        }
        return this.c.getMeasuredHeight() - (translationY + hm.m);
    }

    public final void P0(final boolean z) {
        boolean J0 = J0();
        c61 c61Var = this.z1;
        c61 c61Var2 = this.y1;
        if (J0 || this.s2) {
            c61Var2.setVisibility(8);
            c61Var.setVisibility(8);
            return;
        }
        final byte b = 0;
        c61Var2.setVisibility(0);
        c61Var.setVisibility(0);
        ViewPropertyAnimator duration = c61Var2.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f).setDuration(420L);
        r53 r53Var = r53.h;
        duration.setInterpolator(r53Var).withEndAction(new Runnable(this) { // from class: z10
            public final /* synthetic */ i30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z2 = z;
                i30 i30Var = this.b;
                switch (b2) {
                    case 0:
                        i30Var.y1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        i30Var.z1.setVisibility(z2 ? 0 : 8);
                        break;
                }
            }
        }).start();
        final byte b2 = 1;
        c61Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(!z ? 0.8f : 1.0f).scaleY(z ? 1.0f : 0.8f).setDuration(420L).setInterpolator(r53Var).withEndAction(new Runnable(this) { // from class: z10
            public final /* synthetic */ i30 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z2 = z;
                i30 i30Var = this.b;
                switch (b22) {
                    case 0:
                        i30Var.y1.setVisibility(z2 ? 8 : 0);
                        break;
                    default:
                        i30Var.z1.setVisibility(z2 ? 0 : 8);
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
    public final void Q0(s67 s67Var) {
        File file;
        try {
            if (!TextUtils.isEmpty(s67Var.k.attachPath)) {
                file = new File(s67Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                ad4.G(this.a);
                file = ad4.M(s67Var.k, false, true);
            }
            if (!file.exists()) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.z2);
                alertDialog$Builder.a.S = nd6.M0(R.string.AppName, null);
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                alertDialog$Builder.a.U = nd6.M0(2131746913, null);
                alertDialog$Builder.o();
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(s67Var.t1());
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
            this.z2.startActivityForResult(Intent.createChooser(intent, nd6.M0(2131745155, null)), 500);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void R0(boolean z, boolean z2) {
        byte b = 1;
        df0 df0Var = this.c2;
        k20 k20Var = this.b2;
        if (z) {
            if (k20Var.getVisibility() == 0 || this.f2) {
                return;
            }
            k20Var.setTag(1);
            y20 y20Var = this.B1;
            df0Var.setImageBitmap(y20Var.a[y20Var.b ? 1 : 0].getImageReceiver().n());
            this.f2 = true;
            ex9.d(new v10(this, b));
            k20Var.setVisibility(0);
            k20Var.animate().alpha(1.0f).setDuration(180L).setListener(new u20(this, (byte) 0)).start();
            df0Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
            return;
        }
        if (k20Var.getVisibility() != 0) {
            return;
        }
        k20Var.setTag(null);
        if (z2) {
            this.f2 = true;
            k20Var.animate().alpha(0.0f).setDuration(180L).setListener(new u20(this, b)).start();
            df0Var.animate().scaleX(0.9f).scaleY(0.9f).setDuration(180L).start();
        } else {
            k20Var.setAlpha(0.0f);
            k20Var.setVisibility(4);
            df0Var.setImageBitmap(null);
            df0Var.setScaleX(0.9f);
            df0Var.setScaleY(0.9f);
        }
    }

    @Override // my0
    public final ArrayList S() {
        ArrayList arrayList = new ArrayList();
        t10 t10Var = new t10(this, (byte) 0);
        int i = brb.Fj;
        arrayList.add(new csb(this.m1, 1024, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        int i2 = brb.Jj;
        arrayList.add(new csb(this.m1, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.b, 0, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, (bsb) null, brb.h5));
        arrayList.add(new csb(this.L1, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Mj));
        int i3 = brb.w7;
        r7 r7Var = this.O1;
        arrayList.add(new csb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(r7Var, 262152, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.x7));
        int i4 = brb.Nj;
        r7 r7Var2 = this.U1;
        arrayList.add(new csb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i4));
        arrayList.add(new csb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.Oj));
        int i5 = brb.E8;
        arrayList.add(new csb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i5));
        int i6 = brb.G8;
        arrayList.add(new csb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i6));
        r7 r7Var3 = this.G1;
        arrayList.add(new csb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i4));
        arrayList.add(new csb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i5));
        arrayList.add(new csb(r7Var3, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, i6));
        m20 m20Var = this.D1;
        arrayList.add(new csb(m20Var, new q49[]{m20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new csb(m20Var, new q49[]{m20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new csb(m20Var, new q49[]{m20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        int i7 = brb.i6;
        arrayList.add(new csb(this.D1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i7));
        arrayList.add(new csb(this.Z1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i7));
        n20 n20Var = this.E1;
        arrayList.add(new csb(n20Var, new q49[]{n20Var.getAnimatedDrawable()}, "Triangle 3", i4));
        arrayList.add(new csb(n20Var, new q49[]{n20Var.getAnimatedDrawable()}, "Triangle 4", i4));
        arrayList.add(new csb(n20Var, new q49[]{n20Var.getAnimatedDrawable()}, "Rectangle 4", i4));
        arrayList.add(new csb(this.E1, 131080, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i7));
        int i8 = brb.X5;
        arrayList.add(new csb(this.v1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i8));
        arrayList.add(new csb(this.w1, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i8));
        arrayList.add(new csb(this.L1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        arrayList.add(new csb(this.L1, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h6));
        z20 z20Var = this.C1;
        arrayList.add(new csb(z20Var.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(z20Var.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        z20 z20Var2 = this.F1;
        arrayList.add(new csb(z20Var2.getTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(z20Var2.getNextTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.zj));
        return arrayList;
    }

    public final void S0(j30 j30Var, s67 s67Var) {
        byte b = 1;
        bw5 H = bw5.H(this.c, this.J0, j30Var, true);
        byte b2 = 3;
        if (J0()) {
            H.k(R.drawable.msg_forward, nd6.M0(2131750515, null), new d20(this, H, s67Var, b2), !this.s2);
            H.k(R.drawable.msg_shareout, nd6.M0(2131745155, null), new d20(this, H, s67Var, (byte) 4), !this.s2);
            H.b(R.drawable.msg_delete, nd6.M0(2131751531, null), new d20(this, s67Var, H, r1), true);
        } else {
            H.k(R.drawable.msg_stories_save, nd6.M0(2131753877, null), new b20(H, E0(H, s67Var), b), !this.s2);
            if (!this.s2 && H.z() != null) {
                H.z().setRightIcon(R.drawable.msg_arrowright);
            }
            H.j();
            H.k(R.drawable.msg_forward, nd6.M0(2131750515, null), new d20(this, H, s67Var, (byte) 6), !this.s2);
            H.k(R.drawable.msg_share, nd6.M0(2131745155, null), new d20(this, H, s67Var, (byte) 7), !this.s2);
            H.k(R.drawable.msg_view_file, nd6.M0(2131745038, null), new y10(this, s67Var, b), s67Var.e1() > 0);
        }
        H.W(nd6.a0 ? (byte) 3 : (byte) 5);
        H.a0();
    }

    public final void T0() {
        if (this.A2 == 1) {
            this.D2 = System.currentTimeMillis();
            this.B2 = MediaController.z().v0.b0;
            p1 p1Var = this.H2;
            hm.r(p1Var);
            hm.c3(p1Var);
        }
    }

    @Override // my0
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
        linearLayout.setTranslationY(((linearLayout.getMeasuredHeight() - this.b.getMeasuredHeight()) - (this.x1.getVisibility() == 0 ? hm.L(150.0f) : -hm.L(30.0f))) / 2);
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
        p20 p20Var = this.r1;
        if (p20Var.getChildCount() <= 0) {
            int paddingTop = p20Var.getPaddingTop();
            this.t2 = paddingTop;
            p20Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        boolean z2 = false;
        View childAt = p20Var.getChildAt(0);
        e99 e99Var = (e99) p20Var.H(childAt);
        int top = childAt instanceof j30 ? childAt.getTop() : childAt.getBottom();
        int L = hm.L(7.0f);
        if (top < hm.L(7.0f) || e99Var == null || e99Var.b() != 0) {
            top = L;
        }
        boolean z3 = top <= hm.L(12.0f);
        x20 x20Var = this.m1;
        Object tag = x20Var.getTag();
        if (z3) {
            if (tag == null) {
                num = 1;
                x20Var.setTag(num);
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
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(x20Var, (Property<x20, Float>) property, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z3 ? 1.0f : 0.0f));
                } else {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x20Var, this.L2, z3 ? 1.0f : 0.0f);
                    Property property2 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(this.l1, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, z3 ? 1.0f : 0.0f));
                }
                this.v2.setDuration(320L);
                this.v2.setInterpolator(r53.h);
                this.v2.addListener(new u20(this, b));
                this.v2.start();
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p20Var.getLayoutParams();
            A = b10.A(11.0f, layoutParams.topMargin - hm.m, top);
            if (this.t2 != A) {
                this.t2 = A;
                p20Var.setTopGlowOffset((A - layoutParams.topMargin) - hm.m);
                this.b.invalidate();
            }
            int L2 = hm.L(13.0f);
            min = this.t0 + ((int) (p20Var.getTranslationY() + ((this.t2 - this.t0) - L2))) < a.getCurrentActionBarHeight() ? 1.0f - Math.min(1.0f, ((a.getCurrentActionBarHeight() - r0) - this.t0) / (hm.L(4.0f) + L2)) : 1.0f;
            this.G2 = min;
            if (min <= 0.5f && co2.h(brb.v0(brb.h5, this.J0)) > 0.699999988079071d) {
                z2 = true;
            }
            if (z2 == this.F2) {
                this.F2 = z2;
                hm.l3(this, z2);
                return;
            }
            return;
        }
        if (tag != null) {
            num = null;
            x20Var.setTag(num);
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
            this.v2.setInterpolator(r53.h);
            this.v2.addListener(new u20(this, b2));
            this.v2.start();
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) p20Var.getLayoutParams();
        A = b10.A(11.0f, layoutParams2.topMargin - hm.m, top);
        if (this.t2 != A) {
        }
        int L22 = hm.L(13.0f);
        if (this.t0 + ((int) (p20Var.getTranslationY() + ((this.t2 - this.t0) - L22))) < a.getCurrentActionBarHeight()) {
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
                int i2 = brb.E8;
                a8Var.d(brb.v0(i2, this.J0), brb.v0(i2, this.J0));
            } else {
                a8 a8Var2 = a8VarArr[i];
                int i3 = brb.Hi;
                a8Var2.d(brb.v0(i3, this.J0), brb.v0(i3, this.J0));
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
    public final void X0(s67 s67Var, boolean z) {
        boolean z2;
        float f;
        int i;
        a30 a30Var = this.M1;
        if (a30Var != null) {
            if (a30Var.x) {
                i = (int) (s67Var.L0() * a30Var.getProgress());
            } else {
                if (this.B2 >= 0.0f) {
                    int i2 = this.A2;
                    z2 = true;
                    if (i2 != -1) {
                        if (i2 == 1) {
                        }
                    }
                    if (z2) {
                        a30Var.e(z, s67Var.b0);
                    } else {
                        a30Var.e(z, this.B2);
                    }
                    f = 1.0f;
                    if (!this.j2) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (Math.abs(elapsedRealtime - this.i2) >= 500) {
                            if (MediaController.z().m0) {
                                f = ad4.G(this.a).t(this.u2, s67Var.b0);
                            }
                            this.i2 = elapsedRealtime;
                        } else {
                            f = -1.0f;
                        }
                    }
                    if (f != -1.0f) {
                        qsa qsaVar = this.h2;
                        qsaVar.m.i = f * 1000.0f;
                        qsaVar.h();
                    }
                    if (z2) {
                        i = s67Var.i0;
                    } else {
                        i = (int) (s67Var.L0() * a30Var.getProgress());
                        s67Var.i0 = i;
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
                this.N1.l(hm.g0(i, false, false), false);
            }
            a30Var.g(s67Var);
        }
    }

    public final void Y0() {
        int i = rha.O0;
        r7 r7Var = this.U1;
        if (i != 0 && i != 1) {
            if (i == 2) {
                r7Var.setIcon(R.drawable.player_new_repeatone);
                int i2 = brb.Oj;
                r7Var.setTag(Integer.valueOf(i2));
                r7Var.setIconColor(brb.v0(i2, this.J0));
                brb.F1(r7Var.getBackground(), brb.v0(i2, this.J0) & 436207615, true);
                r7Var.setContentDescription(nd6.M0(2131754780, null));
                return;
            }
            return;
        }
        if (rha.J0) {
            if (i == 0) {
                r7Var.setIcon(R.drawable.player_new_shuffle);
            } else {
                r7Var.setIcon(R.drawable.player_new_repeat_shuffle);
            }
        } else if (!rha.K0) {
            r7Var.setIcon(R.drawable.player_new_repeatall);
        } else if (i == 0) {
            r7Var.setIcon(R.drawable.player_new_order);
        } else {
            r7Var.setIcon(R.drawable.player_new_repeat_reverse);
        }
        if (i == 0 && !rha.J0 && !rha.K0) {
            int i3 = brb.Nj;
            r7Var.setTag(Integer.valueOf(i3));
            r7Var.setIconColor(brb.v0(i3, this.J0));
            brb.F1(r7Var.getBackground(), brb.v0(brb.i6, this.J0), true);
            r7Var.setContentDescription(nd6.M0(2131754781, null));
            return;
        }
        int i4 = brb.Oj;
        r7Var.setTag(Integer.valueOf(i4));
        r7Var.setIconColor(brb.v0(i4, this.J0));
        brb.F1(r7Var.getBackground(), brb.v0(i4, this.J0) & 436207615, true);
        if (i != 0) {
            r7Var.setContentDescription(nd6.M0(2131754782, null));
        } else if (rha.J0) {
            r7Var.setContentDescription(nd6.M0(2131745018, null));
        } else {
            r7Var.setContentDescription(nd6.M0(2131745722, null));
        }
    }

    public final void Z0() {
        O0(this.X1, rha.J0);
        O0(this.Y1, rha.K0);
        O0(this.W1, rha.O0 == 1);
        O0(this.V1, rha.O0 == 2);
    }

    public final void a1() {
        int v0 = brb.v0(this.n2 ? brb.a7 : brb.h5, this.J0);
        if (v0 != this.N2) {
            this.N2 = v0;
            t0(v0);
        }
        int v02 = brb.v0(brb.Nj, this.J0);
        m20 m20Var = this.D1;
        if (m20Var != null) {
            m20Var.h(v02, "Triangle 3");
            m20Var.h(v02, "Triangle 4");
            m20Var.h(v02, "Rectangle 4");
        }
        n20 n20Var = this.E1;
        if (n20Var != null) {
            n20Var.h(v02, "Triangle 3");
            n20Var.h(v02, "Triangle 4");
            n20Var.h(v02, "Rectangle 4");
        }
        a30 a30Var = this.M1;
        if (a30Var != null) {
            a30Var.setOuterColor(brb.v0(brb.Mj, this.J0));
        }
        boolean z = false;
        r7 r7Var = this.O1;
        if (r7Var != null) {
            float f = MediaController.z().r0;
            int v03 = brb.v0(!G0(f, 1.0f) ? brb.Hi : brb.x7, this.J0);
            ura uraVar = this.P1;
            if (uraVar != null) {
                uraVar.a.u(v03);
                Paint paint = uraVar.b;
                if (paint != null) {
                    paint.setColor(v03);
                }
            }
            brb.F1(r7Var.getBackground(), v03 & 436207615, true);
            int i = 0;
            while (true) {
                a8[] a8VarArr = this.S1;
                if (i >= a8VarArr.length) {
                    break;
                }
                if (a8VarArr[i] != null) {
                    int v04 = brb.v0(G0(f, T2[i]) ? brb.Hi : brb.E8, this.J0);
                    a8VarArr[i].d(v04, v04);
                }
                i++;
            }
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o20 o20Var = this.J1;
            if (o20Var != null && o20Var.b()) {
                z = true;
            }
            int v05 = brb.v0(brb.E8, this.J0);
            int v06 = brb.v0(brb.F8, this.J0);
            int i2 = brb.Fi;
            a8Var.e(v05, v06, brb.v0(i2, this.J0), z);
            this.I1.setSelectorColor((o20Var == null || !o20Var.b()) ? brb.v0(brb.i6, this.J0) : brb.p1(0.1f, brb.v0(i2, this.J0)));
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
        df0 df0Var;
        ImageView imageView;
        int i;
        String str;
        Bitmap bitmap;
        y20 y20Var;
        s67 s67Var = MediaController.z().v0;
        if (s67Var == null) {
            if (!z) {
                this.r2 = null;
                return;
            }
        } else if (s67Var.I3()) {
            byte b = 1;
            Object[] objArr = 0;
            boolean z2 = s67Var == this.r2;
            this.r2 = s67Var;
            long j = s67Var.T;
            r7 r7Var = this.G1;
            if (j != 0 || s67Var.e1() <= -2000000000) {
                r7Var.setVisibility(4);
            } else {
                r7Var.setVisibility(0);
            }
            long B0 = s67.B0(s67Var.k);
            long j2 = s67Var.F0() != null ? s67Var.F0().id : 0L;
            boolean z3 = (B0 < 0 && ye7.t1(this.a).F2(B0)) || ye7.t1(this.a).F2(s67.B0(s67Var.k)) || s67Var.k.noforwards;
            if (z3 != this.s2) {
                this.s2 = z3;
                k20 k20Var = this.x1;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k20Var.getLayoutParams();
                layoutParams.height = hm.L(((z3 || J0()) ? 0 : 52) + op7.I2);
                k20Var.setLayoutParams(layoutParams);
                View view = this.o1;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.bottomMargin = hm.L(op7.I2 + ((J0() || z3) ? 0 : 52));
                view.setLayoutParams(layoutParams2);
            }
            if (z3) {
                r7Var.u(1);
                r7Var.u(2);
                r7Var.u(5);
                r7Var.u(6);
                r7Var.setAdditionalYOffset(-hm.L(16.0f));
            } else {
                r7Var.S(1);
                r7Var.S(2);
                r7Var.S(5);
                r7Var.setAdditionalYOffset(-hm.L(197.0f));
            }
            String str2 = s67Var.k.attachPath;
            if (str2 != null && str2.length() > 0) {
                file = new File(s67Var.k.attachPath);
            }
            file = null;
            if (file == null) {
                ad4.G(this.a);
                file = ad4.M(s67Var.k, false, true);
            }
            Object[] objArr2 = rha.x0 && ((int) s67.B0(s67Var.k)) != 0 && s67Var.I3();
            boolean exists = file.exists();
            ImageView imageView2 = this.Z1;
            a30 a30Var = this.M1;
            l66 l66Var = this.L1;
            if (exists || objArr2 == true) {
                sr3.q(this.a).v(this);
                l66Var.setVisibility(4);
                a30Var.setVisibility(0);
                imageView2.setEnabled(true);
            } else {
                String S0 = s67Var.S0();
                sr3.q(this.a).a(S0, null, this);
                Float s = dp5.z().s(S0);
                l66Var.a(false, s != null ? s.floatValue() : 0.0f);
                l66Var.setVisibility(0);
                a30Var.setVisibility(4);
                imageView2.setEnabled(false);
            }
            X0(s67Var, !z2);
            y20 y20Var2 = this.B1;
            df0 df0Var2 = !z2 ? y20Var2.a[!y20Var2.b ? 1 : 0] : y20Var2.a[y20Var2.b ? 1 : 0];
            g10 g10Var = MediaController.z().E0;
            if (!z2) {
                AnimatorSet animatorSet = y20Var2.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                y20Var2.c = new AnimatorSet();
                boolean z4 = y20Var2.b;
                boolean z5 = !z4;
                y20Var2.b = z5;
                df0[] df0VarArr = y20Var2.a;
                df0 df0Var3 = df0VarArr[z4 ? 1 : 0];
                df0 df0Var4 = df0VarArr[z5 ? 1 : 0];
                boolean B = df0Var3.getImageReceiver().B();
                df0Var4.setAlpha(B ? 1.0f : 0.0f);
                df0Var4.setScaleX(0.8f);
                df0Var4.setScaleY(0.8f);
                df0Var4.setVisibility(0);
                if (B) {
                    df0Var3.bringToFront();
                } else {
                    df0Var3.setVisibility(8);
                    df0Var3.setImageDrawable(null);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
                ofFloat.setDuration(125L);
                ofFloat.setInterpolator(r53.g);
                ofFloat.addUpdateListener(new d30(objArr == true ? 1 : 0, df0Var4, B));
                if (B) {
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(df0Var3.getScaleX(), 0.8f);
                    ofFloat2.setDuration(125L);
                    ofFloat2.setInterpolator(r53.i);
                    ofFloat2.addUpdateListener(new ll(df0Var3, df0Var4, b));
                    ofFloat2.addListener(new h0(df0Var3, (byte) 16));
                    y20Var = y20Var2;
                    y20Var.c.playSequentially(ofFloat2, ofFloat);
                } else {
                    y20Var = y20Var2;
                    y20Var.c.play(ofFloat);
                }
                y20Var.c.start();
            }
            if (g10Var == null || (bitmap = g10Var.o) == null) {
                this.u2 = ad4.r(null, s67Var.F0());
                this.j2 = false;
                String u0 = s67Var.u0(false);
                ep5 I0 = I0(s67Var);
                if (TextUtils.isEmpty(u0)) {
                    df0Var = df0Var2;
                    imageView = imageView2;
                    i = 8;
                    if (I0 != null) {
                        df0Var.i(1, 0L, null, I0, s67Var, null, null, null);
                    } else {
                        str = null;
                        df0Var.setImageDrawable(null);
                        df0Var.invalidate();
                    }
                } else {
                    ep5 g = ep5.g(u0);
                    df0Var = df0Var2;
                    imageView = imageView2;
                    i = 8;
                    df0Var.i(1, 0L, g, I0, s67Var, null, null, null);
                }
                str = null;
                df0Var.invalidate();
            } else {
                df0Var2.setImageBitmap(bitmap);
                this.u2 = null;
                this.j2 = true;
                str = null;
                imageView = imageView2;
                i = 8;
            }
            boolean G = MediaController.z().G();
            xh8 xh8Var = this.a2;
            if (G) {
                xh8Var.a(false, true);
                imageView.setContentDescription(nd6.M0(2131754925, str));
            } else {
                xh8Var.a(true, true);
                imageView.setContentDescription(nd6.M0(2131754926, str));
            }
            String y1 = s67Var.y1(true);
            String w1 = s67Var.w1(true);
            this.C1.setText(y1);
            this.F1.setText(w1);
            se7 H1 = ye7.t1(this.a).H1();
            this.y1.setLoading(H1.c);
            P0(H1.b.contains(Long.valueOf(j2)));
            int L0 = (int) s67Var.L0();
            this.x2 = L0;
            TextView textView = this.T1;
            if (textView != null) {
                textView.setText(L0 != 0 ? hm.g0(L0, false, false) : "-:--");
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
                arrayList2.add((s67) arrayList.get(i3));
                if (i3 != i4) {
                    arrayList2.add((s67) arrayList.get(i4));
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    s67 s67Var2 = (s67) arrayList2.get(i5);
                    ep5 I02 = I0(s67Var2);
                    if (I02 != null) {
                        if (I02.g != null) {
                            dp5 z7 = dp5.z();
                            z7.s.c(new go5(z7, I02.g, (byte) 4));
                        } else {
                            ad4.G(this.a).V(I02, s67Var2, null, 0, 1);
                        }
                    }
                }
                return;
            }
            return;
        }
        dismiss();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j30 j30Var;
        s67 messageObject;
        j30 j30Var2;
        s67 messageObject2;
        s67 s67Var;
        int i3 = op7.h2;
        int i4 = op7.f2;
        int i5 = op7.g2;
        p20 p20Var = this.r1;
        if (i == i3 || i == i5 || i == i4) {
            b1(i == i4 && ((Boolean) objArr[1]).booleanValue());
            if (i == i4 || i == i5) {
                int childCount = p20Var.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = p20Var.getChildAt(i6);
                    if ((childAt instanceof j30) && (messageObject = (j30Var = (j30) childAt).getMessageObject()) != null && (s67.Q4(messageObject.k) || messageObject.I3())) {
                        j30Var.b(false, true);
                    }
                }
                if (i == i5 && MediaController.z().v0 != null) {
                    if (MediaController.z().G()) {
                        T0();
                    } else if (this.A2 == 1 && this.B2 != -1.0f) {
                        p1 p1Var = this.H2;
                        hm.r(p1Var);
                        this.E2 = 0L;
                        p1Var.run();
                        this.B2 = -1.0f;
                    }
                }
            } else {
                if (((s67) objArr[0]).T != 0) {
                    return;
                }
                int childCount2 = p20Var.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt2 = p20Var.getChildAt(i7);
                    if ((childAt2 instanceof j30) && (messageObject2 = (j30Var2 = (j30) childAt2).getMessageObject()) != null && (s67.Q4(messageObject2.k) || messageObject2.I3())) {
                        j30Var2.b(false, true);
                    }
                }
            }
            li2 li2Var = this.H1;
            if (li2Var != null) {
                li2Var.a(gp.w());
                return;
            }
            return;
        }
        if (i == op7.e2) {
            s67 s67Var2 = MediaController.z().v0;
            if (s67Var2 == null || !s67Var2.I3()) {
                return;
            }
            X0(s67Var2, false);
            return;
        }
        if (i == op7.M4) {
            W0(true);
            return;
        }
        int i8 = op7.K0;
        h30 h30Var = this.t1;
        if (i == i8) {
            this.p2 = MediaController.z().R0;
            this.q2 = MediaController.z().S0;
            h30Var.f();
            return;
        }
        if (i == op7.L0) {
            this.p2 = MediaController.z().R0;
            this.q2 = MediaController.z().S0;
            h30Var.f();
            if (rha.K0) {
                p20Var.E0();
                int intValue = ((Integer) objArr[0]).intValue();
                v66 v66Var = this.s1;
                v66Var.K0();
                int M0 = v66Var.M0();
                if (M0 != -1) {
                    View m = v66Var.m(M0);
                    v66Var.g1(M0 + intValue, m != null ? m.getTop() : 0);
                    return;
                }
                return;
            }
            return;
        }
        if (i == op7.Y1) {
            if (((String) objArr[0]).equals(this.u2)) {
                b1(false);
                this.j2 = true;
                return;
            }
            return;
        }
        if (i != op7.X1) {
            if (i == op7.W3) {
                b1(false);
                return;
            }
            return;
        }
        if (!((String) objArr[0]).equals(this.u2) || (s67Var = MediaController.z().v0) == null) {
            return;
        }
        if (!this.j2) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(elapsedRealtime - this.i2) >= 500) {
                r13 = MediaController.z().m0 ? ad4.G(this.a).t(this.u2, s67Var.b0) : 1.0f;
                this.i2 = elapsedRealtime;
            } else {
                r13 = -1.0f;
            }
        }
        if (r13 != -1.0f) {
            qsa qsaVar = this.h2;
            qsaVar.m.i = r13 * 1000.0f;
            qsaVar.h();
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        op7.f(this.a).n(this, op7.f2);
        op7.f(this.a).n(this, op7.g2);
        op7.f(this.a).n(this, op7.h2);
        op7.f(this.a).n(this, op7.e2);
        op7.f(this.a).n(this, op7.Y1);
        op7.f(this.a).n(this, op7.X1);
        op7.f(this.a).n(this, op7.K0);
        op7.f(this.a).n(this, op7.L0);
        op7.f(this.a).n(this, op7.W3);
        op7.e().n(this, op7.M4);
        sr3.q(this.a).v(this);
        if (S2 == this) {
            S2 = null;
        }
    }

    @Override // qr3
    public final int getObserverTag() {
        return this.y2;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        this.L1.a(true, Math.min(1.0f, j / j2));
    }

    @Override // my0
    public final boolean i0(View view, int i, int i2, int i3, int i4) {
        k20 k20Var = this.b2;
        if (view != k20Var) {
            return false;
        }
        k20Var.layout(0, 0, k20Var.getMeasuredWidth(), k20Var.getMeasuredHeight());
        return true;
    }

    @Override // my0
    public final boolean j0(View view, int i, int i2) {
        k20 k20Var = this.b2;
        if (view != k20Var) {
            return false;
        }
        dy0 dy0Var = this.c;
        k20Var.measure(View.MeasureSpec.makeMeasureSpec(dy0Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(dy0Var.getMeasuredHeight(), TLObject.FLAG_30));
        return true;
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        x20 x20Var = this.m1;
        if (x20Var != null && x20Var.o0) {
            x20Var.p(true);
        } else if (this.b2.getTag() != null) {
            R0(false, true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // my0
    public final void q0() {
        super.q0();
        try {
            if (this.e2 != null && this.U1 != null && this.G1 != null && this.L1 != null) {
                F0();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            a1();
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        try {
            float f = this.G2;
            if (f >= 0.0f) {
                boolean z = f <= 0.5f && co2.h(brb.v0(brb.h5, this.J0)) > 0.699999988079071d;
                if (z != this.F2) {
                    this.F2 = z;
                    hm.l3(this, z);
                }
            }
        } catch (Exception e3) {
            fd4.g(e3, true);
        }
    }

    @Override // my0, android.app.Dialog
    public final void show() {
        super.show();
        S2 = this;
    }

    public final void updateColors() {
        r7 r7Var = this.O1;
        if (r7Var != null) {
            int v0 = brb.v0(!G0(MediaController.z().r0, 1.0f) ? brb.Hi : brb.x7, this.J0);
            ura uraVar = this.P1;
            if (uraVar != null) {
                uraVar.a.u(v0);
                Paint paint = uraVar.b;
                if (paint != null) {
                    paint.setColor(v0);
                }
            }
            r7Var.setBackground(brb.f0(v0 & 436207615, 1, hm.L(14.0f)));
        }
        a8 a8Var = this.I1;
        if (a8Var != null) {
            o20 o20Var = this.J1;
            boolean z = o20Var != null && o20Var.b();
            int v02 = brb.v0(brb.E8, this.J0);
            int v03 = brb.v0(brb.F8, this.J0);
            int i = brb.Fi;
            a8Var.e(v02, v03, brb.v0(i, this.J0), z);
            this.I1.setSelectorColor((o20Var == null || !o20Var.b()) ? brb.v0(brb.i6, this.J0) : brb.p1(0.1f, brb.v0(i, this.J0)));
        }
    }

    @Override // my0
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.Ij));
        hashSet.add(Integer.valueOf(brb.Mj));
        hashSet.add(Integer.valueOf(brb.Lj));
        hashSet.add(Integer.valueOf(brb.Zd));
        hashSet.add(Integer.valueOf(brb.ae));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.md));
        hashSet.add(Integer.valueOf(brb.ld));
        hashSet.add(Integer.valueOf(brb.af));
        hashSet.add(Integer.valueOf(brb.Ec));
        hashSet.add(Integer.valueOf(brb.Ze));
    }

    @Override // qr3
    public final void A(boolean z) {
    }

    @Override // qr3
    public final void N(String str) {
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
