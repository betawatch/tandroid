// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class be2 extends ny0 implements fq7 {
    public static final /* synthetic */ int e2 = 0;
    public final View A1;
    public final xo B1;
    public final xo C1;
    public final TextView D1;
    public ae2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public uxe J1;
    public float K1;
    public ValueAnimator L1;
    public zh5 M1;
    public boolean N1;
    public oz3 O1;
    public e P1;
    public f12 Q1;
    public ey9 R1;
    public xo S1;
    public boolean T1;
    public jm2 U1;
    public boolean V1;
    public boolean W1;
    public usd X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final ye0 l1;
    public final TextView m1;
    public final TextView n1;
    public mbd o1;
    public final zd2 p1;
    public final iu1 q1;
    public final oz3 r1;
    public final boolean s1;
    public final ku1 t1;
    public final a89 u1;
    public final h66 v1;
    public final fl4 w1;
    public final n39 x1;
    public final ti1 y1;
    public final yd2 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be2(ku1 ku1Var, iu1 iu1Var) {
        super(1, (ave) iu1Var, (Context) ku1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = ku1Var;
        this.q1 = iu1Var;
        this.r1 = iu1Var.f;
        this.o1 = iu1Var.g;
        this.s1 = eve.I.o();
        zd2 zd2Var = new zd2(this.a, ku1Var.a(), iu1Var, 0);
        this.p1 = zd2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = eve.c5;
            this.I0 = eve.u0(i, this.K0);
            pm.t3(this, eve.u0(i, this.K0), false, null);
            pm.n3(this, ((double) pm.B(this.I0)) > 0.721d);
        } else {
            G(eve.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(md6.M0(2131745174, null));
        vd4.x(textView, eve.d5, this.K0, 1, 20.0f);
        textView.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = pm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ye0 ye0Var = new ye0(false);
        this.l1 = ye0Var;
        imageView.setImageDrawable(ye0Var);
        imageView.setOnClickListener(new qd2(this, b));
        frameLayout.addView(imageView, f2i.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, f2i.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = eve.xi;
        int u0 = eve.u0(i2, this.K0);
        int M2 = pm.M(28.0f);
        n39 n39Var = new n39(R.raw.sun_outline, M2, M2, false, null);
        this.x1 = n39Var;
        this.F1 = !eve.I.o();
        K0(eve.I.o(), false);
        n39Var.F(true);
        n39Var.h = true;
        this.c2 = u0;
        n39Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        ti1 ti1Var = new ti1((byte) 1, getContext(), this);
        this.y1 = ti1Var;
        ti1Var.setAnimation(n39Var);
        ti1Var.setScaleType(ImageView.ScaleType.CENTER);
        ti1Var.setOnClickListener(new qd2(this, (byte) 2));
        frameLayout.addView(ti1Var, f2i.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new yd2(getContext());
        a89 a89Var = new a89(getContext(), null);
        this.u1 = a89Var;
        a89Var.setAdapter(zd2Var);
        a89Var.setDrawSelection(false);
        a89Var.setClipChildren(false);
        a89Var.setClipToPadding(false);
        a89Var.setHasFixedSize(true);
        a89Var.setItemAnimator(null);
        a89Var.setNestedScrollingEnabled(false);
        getContext();
        h66 h66Var = new h66(0, false);
        this.v1 = h66Var;
        a89Var.setLayoutManager(h66Var);
        a89Var.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        a89Var.setOnItemClickListener(new t(this, (byte) 13));
        a89Var.setOnScrollListener(new x(this, (byte) 28));
        fl4 fl4Var = new fl4(getContext(), this.K0);
        this.w1 = fl4Var;
        fl4Var.setViewType(14);
        fl4Var.setVisibility(0);
        frameLayout.addView(fl4Var, f2i.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(a89Var, f2i.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = pm.M(24.0f);
        int u02 = eve.u0(i2, this.K0);
        int i3 = eve.zi;
        int u03 = eve.u0(i3, this.K0);
        Drawable h0 = eve.h0(M3, M3, M3, M3, u02, u03, u03);
        bwe M4 = fwe.M(i2);
        bwe M5 = fwe.M(i3);
        ave aveVar = this.K0;
        view.setBackground(h0);
        fwe.j(view, h0, M4, M5, aveVar);
        view.setOnClickListener(new qd2(this, (byte) 3));
        frameLayout.addView(view, f2i.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(md6.M0(2131752061, null));
        } else {
            textView2.setText(md6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new i6(this, (byte) 4));
        frameLayout.addView(textView2, f2i.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        xo xoVar = new xo(getContext(), true, true, true);
        this.B1 = xoVar;
        xoVar.getDrawable().q(true);
        xoVar.n = false;
        xoVar.setGravity(17);
        int i4 = eve.Bi;
        fwe.U(xoVar, i4, this.K0);
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTypeface(pm.o());
        frameLayout.addView(xoVar, f2i.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        xo xoVar2 = new xo(getContext(), true, true, true);
        this.C1 = xoVar2;
        xoVar2.getDrawable().q(true);
        xoVar2.n = false;
        xoVar2.setGravity(17);
        fwe.U(xoVar2, i4, this.K0);
        xoVar2.setTextSize(pm.M(12.0f));
        xoVar2.setAlpha(0.0f);
        xoVar2.setTranslationY(pm.M(11.0f));
        frameLayout.addView(xoVar2, f2i.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(md6.M0(2131745613, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new mc1((Object) this, (Object) ku1Var, (byte) 19));
            frameLayout.addView(textView3, f2i.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (ku1Var.l() != null) {
                str = hif.k(ku1Var.l(), true);
            } else {
                jlb jlbVar = ku1Var.e;
                str = jlbVar != null ? jlbVar.title : "";
            }
            textView4.setText(md6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, f2i.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(uxe uxeVar) {
        if (uxeVar == null) {
            return;
        }
        float width = uxeVar.getWidth() / 2.0f;
        float width2 = uxeVar.getWidth();
        float height = uxeVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uxeVar, uxe.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(tt3.e);
        ofFloat.addListener(new cz0(uxeVar, (byte) 29));
        ofFloat.start();
    }

    public static dve z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (eve.Q0(string) != null && !eve.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (eve.Q0(string2) != null && eve.Q0(string2).o()) {
            str2 = string2;
        }
        return z ? eve.Q0(str2) : eve.Q0(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(boolean z) {
        long j;
        boolean z2;
        char c;
        w8d l;
        boolean z3;
        if (this.V1) {
            return;
        }
        usd usdVar = this.X1;
        byte b = 1;
        ku1 ku1Var = this.t1;
        if (usdVar != null && usdVar.level < ku1Var.getMessagesController().r4.x2.f()) {
            ku1Var.getMessagesController().I0().W(ku1Var.a(), this.X1, new pd2(this, b));
            return;
        }
        oz3 oz3Var = this.E1.a;
        w31 w31Var = null;
        if (oz3Var != this.O1) {
            job jobVar = !oz3Var.a ? oz3Var.d : null;
            if (oz3Var.d instanceof lob) {
                Long l2 = (Long) le2.e(oz3Var.g).r.get(((lob) oz3Var.d).gift.slug);
                if (l2 != null) {
                    j = l2.longValue();
                    kxc h = oz3Var.h();
                    if (j == 0 && h != null && !z) {
                        sk.k0(getContext(), this.K0, this.a, h, j, new od2(this, b));
                        return;
                    }
                    le2.e(this.a).a(ku1Var.a(), false, false);
                    le2.e(this.a).q(ku1Var.a(), kwe.c(jobVar), jobVar, true);
                    mbd mbdVar = !F0() ? null : this.q1.g;
                    boolean z4 = this.F1;
                    boolean z5 = this.s1;
                    uxe B0 = z4 == z5 ? B0() : null;
                    z2 = oz3Var.a;
                    iu1 iu1Var = this.q1;
                    if (z2) {
                        c = 0;
                        iu1Var.s(oz3Var, mbdVar, B0 == null, Boolean.valueOf(z5), false);
                    } else {
                        c = 0;
                        iu1Var.s(null, mbdVar, B0 == null, Boolean.valueOf(z5), false);
                    }
                    N0(B0);
                    this.G1 = true;
                    l = ku1Var.l();
                    if (l != null && !l.self) {
                        z3 = oz3Var.a;
                        f1b f1bVar = new f1b(getContext(), null, 1, -1, oz3Var.e(), ku1Var.getResourceProvider());
                        f1bVar.c.setVisibility(8);
                        String str = l.first_name;
                        TextView textView = f1bVar.b;
                        if (z3) {
                            Object[] objArr = new Object[1];
                            objArr[c] = str;
                            s98.p("ThemeAlsoAppliedForHint", null, 2131743540, objArr, textView);
                        } else {
                            Object[] objArr2 = new Object[1];
                            objArr2[c] = str;
                            s98.p("ThemeAlsoDisabledForHint", null, 2131743539, objArr2, textView);
                        }
                        textView.setTypeface(null);
                        w31Var = w31.g(ku1Var, f1bVar, 2750);
                    }
                }
            }
            j = 0;
            kxc h2 = oz3Var.h();
            if (j == 0) {
            }
            le2.e(this.a).a(ku1Var.a(), false, false);
            le2.e(this.a).q(ku1Var.a(), kwe.c(jobVar), jobVar, true);
            if (!F0()) {
            }
            boolean z42 = this.F1;
            boolean z52 = this.s1;
            if (z42 == z52) {
            }
            z2 = oz3Var.a;
            iu1 iu1Var2 = this.q1;
            if (z2) {
            }
            N0(B0);
            this.G1 = true;
            l = ku1Var.l();
            if (l != null) {
                z3 = oz3Var.a;
                f1b f1bVar2 = new f1b(getContext(), null, 1, -1, oz3Var.e(), ku1Var.getResourceProvider());
                f1bVar2.c.setVisibility(8);
                String str2 = l.first_name;
                TextView textView2 = f1bVar2.b;
                if (z3) {
                }
                textView2.setTypeface(null);
                w31Var = w31.g(ku1Var, f1bVar2, 2750);
            }
        }
        dismiss();
        if (w31Var != null) {
            w31Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uxe B0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        ku1 ku1Var = this.t1;
        Activity parentActivity = ku1Var != null ? ku1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? pm.C0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = pm.M3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    xc4.g(th, true);
                    bitmap2 = bitmap;
                    if (bitmap2 != null) {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap = null;
        }
        if (bitmap2 != null) {
            return null;
        }
        uxe uxeVar = new uxe(parentActivity);
        uxeVar.setScaleType(ImageView.ScaleType.MATRIX);
        uxeVar.setImageBitmap(bitmap2);
        uxeVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        uxeVar.setRadius(0.0f);
        frameLayout.addView(uxeVar, new FrameLayout.LayoutParams(-1, -1));
        return uxeVar;
    }

    public final void C0() {
        if (!F0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = md6.M0(2131752119, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131752120, null);
        alertDialog$Builder.j(md6.M0(2131752122, null), new te(this) { // from class: rd2
            public final /* synthetic */ be2 b;

            {
                this.b = this;
            }

            @Override // te
            public final void r(bf bfVar2, int i) {
                byte b2 = b;
                be2 be2Var = this.b;
                switch (b2) {
                    case 0:
                        be2Var.A0(false);
                        break;
                    default:
                        be2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(md6.M0(2131752121, null), new te(this) { // from class: rd2
            public final /* synthetic */ be2 b;

            {
                this.b = this;
            }

            @Override // te
            public final void r(bf bfVar2, int i) {
                byte b22 = b2;
                be2 be2Var = this.b;
                switch (b22) {
                    case 0:
                        be2Var.A0(false);
                        break;
                    default:
                        be2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void D0() {
        try {
            int u0 = eve.u0(eve.xi, this.K0);
            n39 n39Var = this.x1;
            if (n39Var != null && u0 != this.c2) {
                this.c2 = u0;
                n39Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ye0 ye0Var = this.l1;
            if (ye0Var != null) {
                int i = eve.d5;
                ye0Var.a(eve.u0(i, this.K0));
                ye0Var.b(eve.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = eve.u0(eve.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void E0() {
        if (this.L || this.G1) {
            return;
        }
        eve.b = false;
        mbd mbdVar = F0() ? null : this.q1.g;
        oz3 oz3Var = this.E1.a;
        boolean z = oz3Var.a;
        boolean z2 = this.F1;
        iu1 iu1Var = this.q1;
        if (z) {
            iu1Var.s(null, mbdVar, false, Boolean.valueOf(z2), true);
        } else {
            iu1Var.s(oz3Var, mbdVar, false, Boolean.valueOf(z2), true);
        }
        f12 f12Var = this.Q1;
        if (f12Var != null) {
            d22 d22Var = f12Var.A1;
            if (d22Var != null) {
                boolean z3 = this.F1;
                oq0 oq0Var = d22Var.P;
                ((ArrayList) oq0Var.d).clear();
                WallpapersListActivity.I0((ArrayList) oq0Var.d, z3);
                oq0Var.f();
            }
            this.Q1.N();
        }
        zd2 zd2Var = this.p1;
        if (zd2Var == null || zd2Var.d == null) {
            return;
        }
        for (int i = 0; i < zd2Var.d.size(); i++) {
            ((ae2) zd2Var.d.get(i)).c = this.F1 ? 1 : 0;
        }
        zd2Var.f();
    }

    public final boolean F0() {
        if (this.E1 == null) {
            return false;
        }
        oz3 oz3Var = this.O1;
        kwe kweVar = oz3Var != null ? oz3Var.c : null;
        if (kweVar == null) {
            kweVar = kwe.d("❌");
        }
        oz3 oz3Var2 = this.E1.a;
        kwe kweVar2 = oz3Var2 != null ? oz3Var2.c : null;
        if (kweVar2 == null) {
            kweVar2 = kwe.d("❌");
        }
        return !kwe.a(kweVar, kweVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0() {
        ArrayList arrayList;
        if (this.T1) {
            return;
        }
        le2 e = le2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.T1 = true;
            boolean z = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (e.f.c) {
                e.o(new xy6(this, e, z, (byte) 18), false);
                return;
            }
            yg2 yg2Var = new yg2(this, e, (byte) 19);
            long currentTimeMillis = System.currentTimeMillis();
            ke2 ke2Var = e.f;
            boolean z2 = currentTimeMillis - ke2Var.b > 7200000;
            if (((ArrayList) ke2Var.d) == null || !ke2Var.c || z2) {
                hxd hxdVar = new hxd();
                ke2 ke2Var2 = e.f;
                hxdVar.offset = (String) ke2Var2.e;
                hxdVar.hash = ke2Var2.a;
                hxdVar.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                kp3 kp3Var = le2.s;
                Objects.requireNonNull(kp3Var);
                connectionsManager.sendRequestTyped(hxdVar, new ce2(kp3Var, objArr2 == true ? 1 : 0), new de2((Object) e, (Object) yg2Var, (byte) (objArr == true ? 1 : 0)));
            }
        }
    }

    public final void H0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        ae2 ae2Var = new ae2((oz3) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            oz3 oz3Var = this.q1.f;
            this.O1 = oz3Var;
            if (oz3Var != null) {
                oz3Var.l();
            }
        }
        arrayList2.add(0, ae2Var);
        if (!this.N1) {
            this.E1 = ae2Var;
        }
        oz3 oz3Var2 = this.O1;
        kwe kweVar = oz3Var2 != null ? oz3Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            oz3 oz3Var3 = (oz3) arrayList.get(i);
            ae2 ae2Var2 = new ae2(oz3Var3);
            oz3Var3.n(this.a);
            ae2Var2.c = this.F1 ? 1 : 0;
            if (kwe.a(oz3Var3.c, kweVar)) {
                arrayList2.add(1, ae2Var2);
                z = true;
            } else {
                arrayList2.add(ae2Var2);
            }
            i++;
            z = z;
        }
        oz3 oz3Var4 = this.O1;
        if (oz3Var4 != null && !z) {
            ae2 ae2Var3 = new ae2(oz3Var4);
            oz3Var4.n(this.a);
            ae2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, ae2Var3);
        }
        zd2 zd2Var = this.p1;
        zd2Var.d = arrayList2;
        zd2Var.f();
        this.y1.setVisibility(0);
        if (!this.N1) {
            J0(false);
            this.u1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.N1 = true;
        Q0(true);
    }

    public final void I0() {
        if (this.L || this.G1) {
            return;
        }
        this.H1 = false;
        this.t1.getClass();
        mbd mbdVar = F0() ? null : this.o1;
        oz3 oz3Var = this.E1.a;
        boolean z = oz3Var.a;
        boolean z2 = this.F1;
        iu1 iu1Var = this.q1;
        if (z) {
            iu1Var.s(null, mbdVar, true, Boolean.valueOf(z2), false);
        } else {
            iu1Var.s(oz3Var, mbdVar, true, Boolean.valueOf(z2), false);
        }
    }

    public final void J0(boolean z) {
        zd2 zd2Var = this.p1;
        ArrayList arrayList = zd2Var.d;
        oz3 oz3Var = this.O1;
        h66 h66Var = this.v1;
        a89 a89Var = this.u1;
        if (oz3Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (kwe.a(((ae2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (ae2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.I1 = i;
                zd2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, zd2Var.d.size() - 1);
                if (z) {
                    a89Var.E0(min);
                } else {
                    h66Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (ae2) arrayList.get(0);
            zd2Var.E(0);
            if (z) {
                a89Var.E0(0);
            } else {
                h66Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        if (this.F1 != z) {
            this.F1 = z;
            pm.r3(this.c, !z);
            ti1 ti1Var = this.y1;
            n39 n39Var = this.x1;
            if (z2) {
                n39Var.L(z ? n39Var.e[0] : 0);
                if (ti1Var != null) {
                    ti1Var.d();
                    return;
                }
                return;
            }
            int i = z ? n39Var.e[0] - 1 : 0;
            n39Var.J(i, false, true);
            n39Var.L(i);
            if (ti1Var != null) {
                ti1Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(boolean z) {
        Bitmap bitmap;
        if (this.L || this.a2) {
            return;
        }
        ValueAnimator valueAnimator = this.L1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ku1 ku1Var = this.t1;
        FrameLayout frameLayout = (FrameLayout) ku1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = ku1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap C0 = pm.C0(window);
            Bitmap C02 = C0 != null ? pm.C0(window2) : null;
            if (C0 != null) {
                if (C02 != null) {
                    frameLayout.getLocationOnScreen(new int[2]);
                    frameLayout2.getLocationOnScreen(new int[2]);
                    bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    canvas.drawBitmap(C0, r6[0] - r7[0], r6[1] - r7[1], (Paint) null);
                    canvas.drawBitmap(C02, 0.0f, 0.0f, (Paint) null);
                    C0.recycle();
                    C02.recycle();
                    ti1 ti1Var = this.y1;
                    if (bitmap == null) {
                        uxe.a(bitmap, null, ti1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        ti1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        ti1Var.setAlpha(1.0f);
                    }
                    ti1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (ti1Var.getMeasuredWidth() / 2.0f) + r3[0];
                    float measuredHeight = (ti1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    ex1 ex1Var = uxe.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    uxe uxeVar = new uxe(getContext());
                    uxeVar.setScaleType(ImageView.ScaleType.MATRIX);
                    uxeVar.setImageBitmap(bitmap);
                    uxeVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.x1.getColorFilter();
                    uxeVar.n = ti1Var;
                    uxeVar.r = colorFilter;
                    uxeVar.setRadius(!z ? 0.0f : sqrt);
                    this.J1 = uxeVar;
                    uxeVar.setOnTouchListener(new a42((byte) 2));
                    this.K1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.L1 = ofFloat;
                    ofFloat.addUpdateListener(new td2(this, uxeVar, sqrt, z));
                    this.L1.addListener(new cz0(this, (byte) 28));
                    this.L1.setDuration(400L);
                    this.L1.setInterpolator(tt3.e);
                    this.L1.start();
                    frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
                    pm.h3(new xhf(this, z, (byte) 12));
                }
                C0.recycle();
            }
        }
        bitmap = null;
        ti1 ti1Var2 = this.y1;
        if (bitmap == null) {
        }
        ti1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (ti1Var2.getMeasuredWidth() / 2.0f) + r3[0];
        float measuredHeight2 = (ti1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        ex1 ex1Var2 = uxe.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        uxe uxeVar2 = new uxe(getContext());
        uxeVar2.setScaleType(ImageView.ScaleType.MATRIX);
        uxeVar2.setImageBitmap(bitmap);
        uxeVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.x1.getColorFilter();
        uxeVar2.n = ti1Var2;
        uxeVar2.r = colorFilter2;
        uxeVar2.setRadius(!z ? 0.0f : sqrt2);
        this.J1 = uxeVar2;
        uxeVar2.setOnTouchListener(new a42((byte) 2));
        this.K1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.L1 = ofFloat2;
        ofFloat2.addUpdateListener(new td2(this, uxeVar2, sqrt2, z));
        this.L1.addListener(new cz0(this, (byte) 28));
        this.L1.setDuration(400L);
        this.L1.setInterpolator(tt3.e);
        this.L1.start();
        frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
        pm.h3(new xhf(this, z, (byte) 12));
    }

    public final void M0(oxe oxeVar) {
        th0 th0Var = new th0();
        th0Var.a = true;
        ku1 ku1Var = this.t1;
        oxeVar.a.a = ku1Var.getResourceProvider();
        oxeVar.u1 = new pk6(this, (byte) 22);
        th0Var.c = new ud((byte) 24);
        th0Var.d = new od2(this, (byte) 5);
        th0Var.b = new od2(this, (byte) 6);
        th0Var.e = true;
        this.P1 = oxeVar;
        ku1Var.showAsSheet(oxeVar, th0Var);
    }

    @Override // ny0
    public final ArrayList O() {
        sd2 sd2Var = new sd2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.B7) {
            e eVar = this.P1;
            if (eVar instanceof oxe) {
                arrayList.addAll(((oxe) eVar).c1());
                return arrayList;
            }
        }
        f12 f12Var = this.Q1;
        if (f12Var != null) {
            arrayList.addAll(f12Var.h());
        }
        int i = 0;
        arrayList.add(new hwe((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, sd2Var, eve.b5));
        int i2 = eve.xi;
        View view = this.A1;
        arrayList.add(new hwe(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hwe) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(dve dveVar) {
        if (dveVar == null || dveVar == eve.I) {
            return;
        }
        this.a2 = true;
        try {
            jq7.e().k(jq7.C4, dveVar, Boolean.FALSE, null, -1);
        } finally {
            this.a2 = false;
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            fwe.X(textView, eve.j5, this.K0);
            int M = pm.M(24.0f);
            int i = eve.xi;
            int p = im2.p(eve.u0(i, this.K0), 76);
            km9 h0 = eve.h0(M, M, M, M, 0, p, p);
            bwe g = fwe.g(i, 76);
            ave aveVar = this.K0;
            textView.setBackground(h0);
            fwe.j(textView, h0, null, g, aveVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = eve.j7;
            fwe.X(textView2, i2, this.K0);
            int M2 = pm.M(24.0f);
            int p2 = im2.p(eve.u0(i2, this.K0), 76);
            km9 h02 = eve.h0(M2, M2, M2, M2, 0, p2, p2);
            bwe g2 = fwe.g(i2, 76);
            ave aveVar2 = this.K0;
            textView2.setBackground(h02);
            fwe.j(textView2, h02, null, g2, aveVar2);
        }
        int i3 = eve.d5;
        km9 d0 = eve.d0(im2.p(eve.u0(i3, this.K0), 30), 1, -1);
        bwe g3 = fwe.g(i3, 30);
        ave aveVar3 = this.K0;
        ImageView imageView = this.k1;
        fwe.R(imageView, d0, null, g3, aveVar3);
        int u0 = eve.u0(i3, this.K0);
        ye0 ye0Var = this.l1;
        ye0Var.a(u0);
        ye0Var.b(eve.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = eve.xi;
        fwe.R(this.y1, eve.d0(im2.p(eve.u0(i4, this.K0), 30), 1, -1), null, fwe.g(i4, 30), this.K0);
        int i5 = eve.g5;
        ave aveVar4 = this.K0;
        TextView textView3 = this.D1;
        fwe.X(textView3, i5, aveVar4);
        int M3 = pm.M(24.0f);
        int p3 = im2.p(eve.u0(i4, this.K0), 76);
        fwe.R(textView3, eve.h0(M3, M3, M3, M3, 0, p3, p3), null, fwe.g(i4, 76), this.K0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, xo] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(boolean z) {
        usd usdVar;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        oz3 oz3Var;
        ku1 ku1Var = this.t1;
        jlb jlbVar = ku1Var.e;
        byte b = 0;
        if (jlbVar != null && !this.V1 && !this.W1 && this.X1 == null) {
            this.V1 = true;
            ku1Var.getMessagesController().I0().B(ku1Var.a(), new pd2(this, b));
        }
        boolean z4 = this.N1;
        fl4 fl4Var = this.w1;
        ye0 ye0Var = this.l1;
        TextView textView = this.n1;
        ?? r10 = this.C1;
        TextView textView2 = this.m1;
        TextView textView3 = this.D1;
        View view = this.A1;
        xo xoVar = this.B1;
        if (!z4) {
            ye0Var.c(z, 1.0f);
            view.setEnabled(false);
            pm.Y3(textView3, false, 0.9f, false, z);
            pm.Y3(textView2, false, 0.9f, false, z);
            pm.Y3(view, false, 1.0f, false, z);
            pm.Y3(xoVar, false, 0.9f, false, z);
            pm.Y3(r10, false, 0.9f, false, z);
            pm.Y3(textView, false, 0.9f, false, z);
            pm.Y3(fl4Var, true, 1.0f, true, z);
            return;
        }
        pm.Y3(fl4Var, false, 1.0f, true, z);
        if (!F0()) {
            ye0Var.c(z, 1.0f);
            view.setEnabled(false);
            pm.Y3(textView3, true, 0.9f, false, z);
            pm.Y3(textView2, true, 0.9f, false, z);
            pm.Y3(view, false, 1.0f, false, z);
            pm.Y3(xoVar, false, 0.9f, false, z);
            pm.Y3(r10, false, 0.9f, false, z);
            pm.Y3(textView, false, 0.9f, false, z);
            return;
        }
        ye0Var.c(z, 0.0f);
        view.setEnabled(true);
        ae2 ae2Var = this.E1;
        if (ae2Var == null || (oz3Var = ae2Var.a) == null || !oz3Var.a) {
            xoVar.setText(md6.M0(2131752171, null));
            if (jlbVar != null && (usdVar = this.X1) != null && usdVar.level < ku1Var.getMessagesController().r4.x2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                jm2 jm2Var = this.U1;
                if (jm2Var == null) {
                    jm2Var = new jm2(R.drawable.mini_switch_lock, 0);
                    this.U1 = jm2Var;
                    jm2Var.n = 1;
                }
                spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.G(ku1Var.getMessagesController().r4.x2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || xoVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.Z1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Z1 = null;
                }
                if (z3) {
                    this.Y1 = z2 ? 1.0f : 0.0f;
                    xoVar.setTranslationY((-pm.M(7.0f)) * this.Y1);
                } else {
                    float f = this.Y1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.Z1 = ofFloat;
                    ofFloat.addUpdateListener(new ds1(this, (byte) 14));
                    this.Z1.addListener(new a8((Object) this, z2, (byte) 19));
                    this.Z1.start();
                }
                pm.Y3(textView3, false, 0.9f, false, z);
                pm.Y3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                pm.Y3(view, z5, 1.0f, false, z);
                pm.Y3(xoVar, z5, 0.9f, false, z);
                pm.X3(r10, z2, 0.9f, false, 0.7f, z, null);
                pm.Y3(textView, z5, 0.9f, false, z);
            }
        } else {
            xoVar.setText(md6.M0(2131752138, null));
        }
        r17 = 1;
        z2 = false;
        if (z) {
        }
        valueAnimator = this.Z1;
        if (valueAnimator != null) {
        }
        if (z3) {
        }
        pm.Y3(textView3, false, 0.9f, false, z);
        pm.Y3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        pm.Y3(view, z52, 1.0f, false, z);
        pm.Y3(xoVar, z52, 0.9f, false, z);
        pm.X3(r10, z2, 0.9f, false, 0.7f, z, null);
        pm.Y3(textView, z52, 0.9f, false, z);
    }

    @Override // ny0
    public final boolean Z(MotionEvent motionEvent) {
        if (motionEvent == null || !F0()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        if (((int) motionEvent.getY()) >= this.b.getTop() && x >= this.b.getLeft() && x <= this.b.getRight()) {
            return false;
        }
        this.t1.getFragmentView().dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // ny0
    public final void a0(float f) {
        zh5 zh5Var = this.M1;
        if (zh5Var != null) {
            zh5Var.a();
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            jq7.f(this.a).d(new od2(this, (byte) 0));
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        dla dlaVar;
        jq7.e().n(this, jq7.r4);
        super.dismiss();
        ku1 ku1Var = this.t1;
        ku1Var.getClass();
        boolean z = this.G1;
        boolean z2 = this.s1;
        uxe B0 = (z || this.F1 == z2) ? null : B0();
        if (!this.G1) {
            iu1 iu1Var = this.q1;
            mbd mbdVar = iu1Var.g;
            if (mbdVar == null) {
                mbdVar = this.o1;
            }
            iu1Var.s(this.r1, mbdVar, B0 == null, Boolean.valueOf(z2), false);
        }
        if (this.F1 != z2) {
            dve z0 = eve.I.o() == z2 ? eve.I : z0(z2);
            if (this.b2) {
                O0(z0);
            } else {
                eve.q(z0, false, z2);
            }
            if ((ku1Var.getFragmentView() instanceof gla) && (dlaVar = ((gla) ku1Var.getFragmentView()).P) != null) {
                dlaVar.invalidate();
            }
        }
        this.b2 = false;
        N0(B0);
    }

    @Override // ny0
    public final void m0() {
        int u0;
        super.m0();
        D0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.H0 != -1 || this.I0 == (u0 = eve.u0(eve.c5, this.K0))) {
                return;
            }
            this.I0 = u0;
            pm.t3(this, u0, false, null);
            pm.n3(this, ((double) pm.B(u0)) > 0.721d);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        C0();
    }

    @Override // ny0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        le2 e = le2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        jq7.e().b(this, jq7.r4);
        this.G1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            G0();
        } else {
            H0(e.d(7));
        }
        if (this.t1.l() == null || yda.a1 <= 0 || this.t1.l().self) {
            return;
        }
        yda.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", yda.a1).apply();
        zh5 zh5Var = new zh5(9, this.t1.getResourceProvider(), getContext(), false);
        this.M1 = zh5Var;
        zh5Var.setVisibility(4);
        this.M1.setShowingDuration(5000L);
        this.M1.setBottomOffset(-pm.M(8.0f));
        boolean z = this.F1;
        zh5 zh5Var2 = this.M1;
        if (z) {
            zh5Var2.setText(pm.X2(md6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
        } else {
            zh5Var2.setText(pm.X2(md6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
        }
        pm.i3(new od2(this, b), 1500L);
        this.c.addView(this.M1, f2i.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // ny0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.c5));
    }
}
