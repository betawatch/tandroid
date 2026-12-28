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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hg2 extends dz0 implements uv7 {
    public static final /* synthetic */ int e2 = 0;
    public final View A1;
    public final vo B1;
    public final vo C1;
    public final TextView D1;
    public gg2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public vle J1;
    public float K1;
    public ValueAnimator L1;
    public zm5 M1;
    public boolean N1;
    public x24 O1;
    public e P1;
    public v22 Q1;
    public u6a R1;
    public vo S1;
    public boolean T1;
    public so2 U1;
    public boolean V1;
    public boolean W1;
    public ahd X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final ff0 l1;
    public final TextView m1;
    public final TextView n1;
    public s1d o1;
    public final fg2 p1;
    public final wv1 q1;
    public final x24 r1;
    public final boolean s1;
    public final yv1 t1;
    public final kf9 u1;
    public final tb6 v1;
    public final kp4 w1;
    public final pa9 x1;
    public final qj1 y1;
    public final cg2 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg2(yv1 yv1Var, wv1 wv1Var) {
        super(1, (wie) wv1Var, (Context) yv1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = yv1Var;
        this.q1 = wv1Var;
        this.r1 = wv1Var.f;
        this.o1 = wv1Var.g;
        this.s1 = aje.I.o();
        fg2 fg2Var = new fg2(this.a, yv1Var.a(), wv1Var, 0);
        this.p1 = fg2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = aje.c5;
            this.I0 = aje.u0(i, this.K0);
            nm.t3(this, aje.u0(i, this.K0), false, null);
            nm.n3(this, ((double) nm.B(this.I0)) > 0.721d);
        } else {
            F(aje.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(ki6.M0(2131745207, null));
        rh4.w(textView, aje.d5, this.K0, 1, 20.0f);
        textView.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = nm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ff0 ff0Var = new ff0(false);
        this.l1 = ff0Var;
        imageView.setImageDrawable(ff0Var);
        imageView.setOnClickListener(new uf2(this, b));
        frameLayout.addView(imageView, nqh.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = aje.xi;
        int u0 = aje.u0(i2, this.K0);
        int M2 = nm.M(28.0f);
        pa9 pa9Var = new pa9(R.raw.sun_outline, M2, M2, false, null);
        this.x1 = pa9Var;
        this.F1 = !aje.I.o();
        K0(aje.I.o(), false);
        pa9Var.F(true);
        pa9Var.h = true;
        this.c2 = u0;
        pa9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        qj1 qj1Var = new qj1((byte) 1, getContext(), this);
        this.y1 = qj1Var;
        qj1Var.setAnimation(pa9Var);
        qj1Var.setScaleType(ImageView.ScaleType.CENTER);
        qj1Var.setOnClickListener(new uf2(this, (byte) 2));
        frameLayout.addView(qj1Var, nqh.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new cg2(getContext());
        kf9 kf9Var = new kf9(getContext(), null);
        this.u1 = kf9Var;
        kf9Var.setAdapter(fg2Var);
        kf9Var.setDrawSelection(false);
        kf9Var.setClipChildren(false);
        kf9Var.setClipToPadding(false);
        kf9Var.setHasFixedSize(true);
        kf9Var.setItemAnimator(null);
        kf9Var.setNestedScrollingEnabled(false);
        getContext();
        tb6 tb6Var = new tb6(0, false);
        this.v1 = tb6Var;
        kf9Var.setLayoutManager(tb6Var);
        kf9Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        kf9Var.setOnItemClickListener(new t(this, (byte) 13));
        kf9Var.setOnScrollListener(new x(this, (byte) 28));
        kp4 kp4Var = new kp4(getContext(), this.K0);
        this.w1 = kp4Var;
        kp4Var.setViewType(14);
        kp4Var.setVisibility(0);
        frameLayout.addView(kp4Var, nqh.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(kf9Var, nqh.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = nm.M(24.0f);
        int u02 = aje.u0(i2, this.K0);
        int i3 = aje.zi;
        int u03 = aje.u0(i3, this.K0);
        Drawable h0 = aje.h0(M3, M3, M3, M3, u02, u03, u03);
        yje M4 = cke.M(i2);
        yje M5 = cke.M(i3);
        wie wieVar = this.K0;
        view.setBackground(h0);
        cke.j(view, h0, M4, M5, wieVar);
        view.setOnClickListener(new uf2(this, (byte) 3));
        frameLayout.addView(view, nqh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(ki6.M0(2131752061, null));
        } else {
            textView2.setText(ki6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, nqh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vo voVar = new vo(getContext(), true, true, true);
        this.B1 = voVar;
        voVar.getDrawable().q(true);
        voVar.n = false;
        voVar.setGravity(17);
        int i4 = aje.Bi;
        cke.U(voVar, i4, this.K0);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        frameLayout.addView(voVar, nqh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vo voVar2 = new vo(getContext(), true, true, true);
        this.C1 = voVar2;
        voVar2.getDrawable().q(true);
        voVar2.n = false;
        voVar2.setGravity(17);
        cke.U(voVar2, i4, this.K0);
        voVar2.setTextSize(nm.M(12.0f));
        voVar2.setAlpha(0.0f);
        voVar2.setTranslationY(nm.M(11.0f));
        frameLayout.addView(voVar2, nqh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(ki6.M0(2131745646, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new gd1((Object) this, (Object) yv1Var, (byte) 20));
            frameLayout.addView(textView3, nqh.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (yv1Var.i() != null) {
                str = n6f.k(yv1Var.i(), true);
            } else {
                tub tubVar = yv1Var.e;
                str = tubVar != null ? tubVar.title : "";
            }
            textView4.setText(ki6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, nqh.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(vle vleVar) {
        if (vleVar == null) {
            return;
        }
        float width = vleVar.getWidth() / 2.0f;
        float width2 = vleVar.getWidth();
        float height = vleVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vleVar, vle.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(sw3.e);
        ofFloat.addListener(new sz0(vleVar, (byte) 29));
        ofFloat.start();
    }

    public static zie z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (aje.Q0(string) != null && !aje.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (aje.Q0(string2) != null && aje.Q0(string2).o()) {
            str2 = string2;
        }
        return z ? aje.Q0(str2) : aje.Q0(str);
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
        qzc i;
        boolean z3;
        if (this.V1) {
            return;
        }
        ahd ahdVar = this.X1;
        byte b = 1;
        yv1 yv1Var = this.t1;
        if (ahdVar != null && ahdVar.level < yv1Var.getMessagesController().r4.v2.f()) {
            yv1Var.getMessagesController().I0().b(yv1Var.a(), this.X1, new tf2(this, b));
            return;
        }
        x24 x24Var = this.E1.a;
        n41 n41Var = null;
        if (x24Var != this.O1) {
            uwb uwbVar = !x24Var.a ? x24Var.d : null;
            if (x24Var.d instanceof wwb) {
                Long l = (Long) sg2.e(x24Var.g).r.get(((wwb) x24Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    TL_stars.TL_starGiftUnique h = x24Var.h();
                    if (j == 0 && h != null && !z) {
                        qk.k0(getContext(), this.K0, this.a, h, j, new sf2(this, b));
                        return;
                    }
                    sg2.e(this.a).a(yv1Var.a(), false, false);
                    sg2.e(this.a).q(yv1Var.a(), hke.c(uwbVar), uwbVar, true);
                    s1d s1dVar = !F0() ? null : this.q1.g;
                    boolean z4 = this.F1;
                    boolean z5 = this.s1;
                    vle B0 = z4 == z5 ? B0() : null;
                    z2 = x24Var.a;
                    wv1 wv1Var = this.q1;
                    if (z2) {
                        c = 0;
                        wv1Var.s(x24Var, s1dVar, B0 == null, Boolean.valueOf(z5), false);
                    } else {
                        c = 0;
                        wv1Var.s(null, s1dVar, B0 == null, Boolean.valueOf(z5), false);
                    }
                    N0(B0);
                    this.G1 = true;
                    i = yv1Var.i();
                    if (i != null && !i.self) {
                        z3 = x24Var.a;
                        nbb nbbVar = new nbb(getContext(), null, 1, -1, x24Var.e(), yv1Var.getResourceProvider());
                        nbbVar.c.setVisibility(8);
                        String str = i.first_name;
                        TextView textView = nbbVar.b;
                        if (z3) {
                            Object[] objArr = new Object[1];
                            objArr[c] = str;
                            g59.q("ThemeAlsoAppliedForHint", null, 2131743638, objArr, textView);
                        } else {
                            Object[] objArr2 = new Object[1];
                            objArr2[c] = str;
                            g59.q("ThemeAlsoDisabledForHint", null, 2131743637, objArr2, textView);
                        }
                        textView.setTypeface(null);
                        n41Var = n41.g(yv1Var, nbbVar, 2750);
                    }
                }
            }
            j = 0;
            TL_stars.TL_starGiftUnique h2 = x24Var.h();
            if (j == 0) {
            }
            sg2.e(this.a).a(yv1Var.a(), false, false);
            sg2.e(this.a).q(yv1Var.a(), hke.c(uwbVar), uwbVar, true);
            if (!F0()) {
            }
            boolean z42 = this.F1;
            boolean z52 = this.s1;
            if (z42 == z52) {
            }
            z2 = x24Var.a;
            wv1 wv1Var2 = this.q1;
            if (z2) {
            }
            N0(B0);
            this.G1 = true;
            i = yv1Var.i();
            if (i != null) {
                z3 = x24Var.a;
                nbb nbbVar2 = new nbb(getContext(), null, 1, -1, x24Var.e(), yv1Var.getResourceProvider());
                nbbVar2.c.setVisibility(8);
                String str2 = i.first_name;
                TextView textView2 = nbbVar2.b;
                if (z3) {
                }
                textView2.setTypeface(null);
                n41Var = n41.g(yv1Var, nbbVar2, 2750);
            }
        }
        dismiss();
        if (n41Var != null) {
            n41Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vle B0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        yv1 yv1Var = this.t1;
        Activity parentActivity = yv1Var != null ? yv1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? nm.C0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = nm.M3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    tg4.g(th, true);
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
        vle vleVar = new vle(parentActivity);
        vleVar.setScaleType(ImageView.ScaleType.MATRIX);
        vleVar.setImageBitmap(bitmap2);
        vleVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        vleVar.setRadius(0.0f);
        frameLayout.addView(vleVar, new FrameLayout.LayoutParams(-1, -1));
        return vleVar;
    }

    public final void C0() {
        if (!F0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = ki6.M0(2131752119, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131752120, null);
        alertDialog$Builder.j(ki6.M0(2131752122, null), new re(this) { // from class: vf2
            public final /* synthetic */ hg2 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar2, int i) {
                byte b2 = b;
                hg2 hg2Var = this.b;
                switch (b2) {
                    case 0:
                        hg2Var.A0(false);
                        break;
                    default:
                        hg2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(ki6.M0(2131752121, null), new re(this) { // from class: vf2
            public final /* synthetic */ hg2 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar2, int i) {
                byte b22 = b2;
                hg2 hg2Var = this.b;
                switch (b22) {
                    case 0:
                        hg2Var.A0(false);
                        break;
                    default:
                        hg2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void D0() {
        try {
            int u0 = aje.u0(aje.xi, this.K0);
            pa9 pa9Var = this.x1;
            if (pa9Var != null && u0 != this.c2) {
                this.c2 = u0;
                pa9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ff0 ff0Var = this.l1;
            if (ff0Var != null) {
                int i = aje.d5;
                ff0Var.a(aje.u0(i, this.K0));
                ff0Var.b(aje.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = aje.u0(aje.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void E0() {
        if (this.L || this.G1) {
            return;
        }
        aje.b = false;
        s1d s1dVar = F0() ? null : this.q1.g;
        x24 x24Var = this.E1.a;
        boolean z = x24Var.a;
        boolean z2 = this.F1;
        wv1 wv1Var = this.q1;
        if (z) {
            wv1Var.s(null, s1dVar, false, Boolean.valueOf(z2), true);
        } else {
            wv1Var.s(x24Var, s1dVar, false, Boolean.valueOf(z2), true);
        }
        v22 v22Var = this.Q1;
        if (v22Var != null) {
            t32 t32Var = v22Var.A1;
            if (t32Var != null) {
                boolean z3 = this.F1;
                zq0 zq0Var = t32Var.P;
                ((ArrayList) zq0Var.d).clear();
                WallpapersListActivity.I0((ArrayList) zq0Var.d, z3);
                zq0Var.f();
            }
            this.Q1.N();
        }
        fg2 fg2Var = this.p1;
        if (fg2Var == null || fg2Var.d == null) {
            return;
        }
        for (int i = 0; i < fg2Var.d.size(); i++) {
            ((gg2) fg2Var.d.get(i)).c = this.F1 ? 1 : 0;
        }
        fg2Var.f();
    }

    public final boolean F0() {
        if (this.E1 == null) {
            return false;
        }
        x24 x24Var = this.O1;
        hke hkeVar = x24Var != null ? x24Var.c : null;
        if (hkeVar == null) {
            hkeVar = hke.d("❌");
        }
        x24 x24Var2 = this.E1.a;
        hke hkeVar2 = x24Var2 != null ? x24Var2.c : null;
        if (hkeVar2 == null) {
            hkeVar2 = hke.d("❌");
        }
        return !hke.a(hkeVar, hkeVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (this.T1) {
            return;
        }
        sg2 e = sg2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.T1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new dg2(this, e), false);
                return;
            }
            eg2 eg2Var = new eg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            rg2 rg2Var = e.f;
            boolean z = currentTimeMillis - rg2Var.b > 7200000;
            if (((ArrayList) rg2Var.d) == null || !rg2Var.c || z) {
                fld fldVar = new fld();
                rg2 rg2Var2 = e.f;
                fldVar.offset = (String) rg2Var2.e;
                fldVar.hash = rg2Var2.a;
                fldVar.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                is3 is3Var = sg2.s;
                Objects.requireNonNull(is3Var);
                connectionsManager.sendRequestTyped(fldVar, new ig2(is3Var, b), new jg2(e, eg2Var, b));
            }
        }
    }

    public final void H0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        gg2 gg2Var = new gg2((x24) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            x24 x24Var = this.q1.f;
            this.O1 = x24Var;
            if (x24Var != null) {
                x24Var.l();
            }
        }
        arrayList2.add(0, gg2Var);
        if (!this.N1) {
            this.E1 = gg2Var;
        }
        x24 x24Var2 = this.O1;
        hke hkeVar = x24Var2 != null ? x24Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            x24 x24Var3 = (x24) arrayList.get(i);
            gg2 gg2Var2 = new gg2(x24Var3);
            x24Var3.n(this.a);
            gg2Var2.c = this.F1 ? 1 : 0;
            if (hke.a(x24Var3.c, hkeVar)) {
                arrayList2.add(1, gg2Var2);
                z = true;
            } else {
                arrayList2.add(gg2Var2);
            }
            i++;
            z = z;
        }
        x24 x24Var4 = this.O1;
        if (x24Var4 != null && !z) {
            gg2 gg2Var3 = new gg2(x24Var4);
            x24Var4.n(this.a);
            gg2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, gg2Var3);
        }
        fg2 fg2Var = this.p1;
        fg2Var.d = arrayList2;
        fg2Var.f();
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
        s1d s1dVar = F0() ? null : this.o1;
        x24 x24Var = this.E1.a;
        boolean z = x24Var.a;
        boolean z2 = this.F1;
        wv1 wv1Var = this.q1;
        if (z) {
            wv1Var.s(null, s1dVar, true, Boolean.valueOf(z2), false);
        } else {
            wv1Var.s(x24Var, s1dVar, true, Boolean.valueOf(z2), false);
        }
    }

    public final void J0(boolean z) {
        fg2 fg2Var = this.p1;
        ArrayList arrayList = fg2Var.d;
        x24 x24Var = this.O1;
        tb6 tb6Var = this.v1;
        kf9 kf9Var = this.u1;
        if (x24Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (hke.a(((gg2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (gg2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.I1 = i;
                fg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, fg2Var.d.size() - 1);
                if (z) {
                    kf9Var.E0(min);
                } else {
                    tb6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (gg2) arrayList.get(0);
            fg2Var.E(0);
            if (z) {
                kf9Var.E0(0);
            } else {
                tb6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        if (this.F1 != z) {
            this.F1 = z;
            nm.r3(this.c, !z);
            qj1 qj1Var = this.y1;
            pa9 pa9Var = this.x1;
            if (z2) {
                pa9Var.L(z ? pa9Var.e[0] : 0);
                if (qj1Var != null) {
                    qj1Var.d();
                    return;
                }
                return;
            }
            int i = z ? pa9Var.e[0] - 1 : 0;
            pa9Var.J(i, false, true);
            pa9Var.L(i);
            if (qj1Var != null) {
                qj1Var.invalidate();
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
        yv1 yv1Var = this.t1;
        FrameLayout frameLayout = (FrameLayout) yv1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = yv1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap C0 = nm.C0(window);
            Bitmap C02 = C0 != null ? nm.C0(window2) : null;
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
                    qj1 qj1Var = this.y1;
                    if (bitmap == null) {
                        vle.a(bitmap, null, qj1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        qj1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        qj1Var.setAlpha(1.0f);
                    }
                    qj1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (qj1Var.getMeasuredWidth() / 2.0f) + r3[0];
                    float measuredHeight = (qj1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    qy1 qy1Var = vle.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    vle vleVar = new vle(getContext());
                    vleVar.setScaleType(ImageView.ScaleType.MATRIX);
                    vleVar.setImageBitmap(bitmap);
                    vleVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.x1.getColorFilter();
                    vleVar.n = qj1Var;
                    vleVar.r = colorFilter;
                    vleVar.setRadius(!z ? 0.0f : sqrt);
                    this.J1 = vleVar;
                    vleVar.setOnTouchListener(new q52((byte) 2));
                    this.K1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.L1 = ofFloat;
                    ofFloat.addUpdateListener(new xf2(this, vleVar, sqrt, z));
                    this.L1.addListener(new sz0(this, (byte) 28));
                    this.L1.setDuration(400L);
                    this.L1.setInterpolator(sw3.e);
                    this.L1.start();
                    frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
                    nm.h3(new a6f(this, z, (byte) 12));
                }
                C0.recycle();
            }
        }
        bitmap = null;
        qj1 qj1Var2 = this.y1;
        if (bitmap == null) {
        }
        qj1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (qj1Var2.getMeasuredWidth() / 2.0f) + r3[0];
        float measuredHeight2 = (qj1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        qy1 qy1Var2 = vle.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        vle vleVar2 = new vle(getContext());
        vleVar2.setScaleType(ImageView.ScaleType.MATRIX);
        vleVar2.setImageBitmap(bitmap);
        vleVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.x1.getColorFilter();
        vleVar2.n = qj1Var2;
        vleVar2.r = colorFilter2;
        vleVar2.setRadius(!z ? 0.0f : sqrt2);
        this.J1 = vleVar2;
        vleVar2.setOnTouchListener(new q52((byte) 2));
        this.K1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.L1 = ofFloat2;
        ofFloat2.addUpdateListener(new xf2(this, vleVar2, sqrt2, z));
        this.L1.addListener(new sz0(this, (byte) 28));
        this.L1.setDuration(400L);
        this.L1.setInterpolator(sw3.e);
        this.L1.start();
        frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
        nm.h3(new a6f(this, z, (byte) 12));
    }

    public final void M0(ple pleVar) {
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        yv1 yv1Var = this.t1;
        pleVar.a.a = yv1Var.getResourceProvider();
        pleVar.u1 = new pp6(this, (byte) 23);
        ai0Var.c = new sd((byte) 24);
        ai0Var.d = new sf2(this, (byte) 5);
        ai0Var.b = new sf2(this, (byte) 6);
        ai0Var.e = true;
        this.P1 = pleVar;
        yv1Var.showAsSheet(pleVar, ai0Var);
    }

    @Override // dz0
    public final ArrayList O() {
        wf2 wf2Var = new wf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.B7) {
            e eVar = this.P1;
            if (eVar instanceof ple) {
                arrayList.addAll(((ple) eVar).c1());
                return arrayList;
            }
        }
        v22 v22Var = this.Q1;
        if (v22Var != null) {
            arrayList.addAll(v22Var.h());
        }
        int i = 0;
        arrayList.add(new eke((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, wf2Var, aje.b5));
        int i2 = aje.xi;
        View view = this.A1;
        arrayList.add(new eke(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((eke) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(zie zieVar) {
        if (zieVar == null || zieVar == aje.I) {
            return;
        }
        this.a2 = true;
        try {
            yv7.e().k(yv7.C4, zieVar, Boolean.FALSE, null, -1);
        } finally {
            this.a2 = false;
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            cke.X(textView, aje.j5, this.K0);
            int M = nm.M(24.0f);
            int i = aje.xi;
            int p = ro2.p(aje.u0(i, this.K0), 76);
            wu9 h0 = aje.h0(M, M, M, M, 0, p, p);
            yje g = cke.g(i, 76);
            wie wieVar = this.K0;
            textView.setBackground(h0);
            cke.j(textView, h0, null, g, wieVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = aje.j7;
            cke.X(textView2, i2, this.K0);
            int M2 = nm.M(24.0f);
            int p2 = ro2.p(aje.u0(i2, this.K0), 76);
            wu9 h02 = aje.h0(M2, M2, M2, M2, 0, p2, p2);
            yje g2 = cke.g(i2, 76);
            wie wieVar2 = this.K0;
            textView2.setBackground(h02);
            cke.j(textView2, h02, null, g2, wieVar2);
        }
        int i3 = aje.d5;
        wu9 d0 = aje.d0(ro2.p(aje.u0(i3, this.K0), 30), 1, -1);
        yje g3 = cke.g(i3, 30);
        wie wieVar3 = this.K0;
        ImageView imageView = this.k1;
        cke.R(imageView, d0, null, g3, wieVar3);
        int u0 = aje.u0(i3, this.K0);
        ff0 ff0Var = this.l1;
        ff0Var.a(u0);
        ff0Var.b(aje.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = aje.xi;
        cke.R(this.y1, aje.d0(ro2.p(aje.u0(i4, this.K0), 30), 1, -1), null, cke.g(i4, 30), this.K0);
        int i5 = aje.g5;
        wie wieVar4 = this.K0;
        TextView textView3 = this.D1;
        cke.X(textView3, i5, wieVar4);
        int M3 = nm.M(24.0f);
        int p3 = ro2.p(aje.u0(i4, this.K0), 76);
        cke.R(textView3, aje.h0(M3, M3, M3, M3, 0, p3, p3), null, cke.g(i4, 76), this.K0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, vo] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(boolean z) {
        ahd ahdVar;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        x24 x24Var;
        yv1 yv1Var = this.t1;
        tub tubVar = yv1Var.e;
        byte b = 0;
        if (tubVar != null && !this.V1 && !this.W1 && this.X1 == null) {
            this.V1 = true;
            yv1Var.getMessagesController().I0().a(yv1Var.a(), new tf2(this, b));
        }
        boolean z4 = this.N1;
        kp4 kp4Var = this.w1;
        ff0 ff0Var = this.l1;
        TextView textView = this.n1;
        ?? r10 = this.C1;
        TextView textView2 = this.m1;
        TextView textView3 = this.D1;
        View view = this.A1;
        vo voVar = this.B1;
        if (!z4) {
            ff0Var.c(z, 1.0f);
            view.setEnabled(false);
            nm.Y3(textView3, false, 0.9f, false, z);
            nm.Y3(textView2, false, 0.9f, false, z);
            nm.Y3(view, false, 1.0f, false, z);
            nm.Y3(voVar, false, 0.9f, false, z);
            nm.Y3(r10, false, 0.9f, false, z);
            nm.Y3(textView, false, 0.9f, false, z);
            nm.Y3(kp4Var, true, 1.0f, true, z);
            return;
        }
        nm.Y3(kp4Var, false, 1.0f, true, z);
        if (!F0()) {
            ff0Var.c(z, 1.0f);
            view.setEnabled(false);
            nm.Y3(textView3, true, 0.9f, false, z);
            nm.Y3(textView2, true, 0.9f, false, z);
            nm.Y3(view, false, 1.0f, false, z);
            nm.Y3(voVar, false, 0.9f, false, z);
            nm.Y3(r10, false, 0.9f, false, z);
            nm.Y3(textView, false, 0.9f, false, z);
            return;
        }
        ff0Var.c(z, 0.0f);
        view.setEnabled(true);
        gg2 gg2Var = this.E1;
        if (gg2Var == null || (x24Var = gg2Var.a) == null || !x24Var.a) {
            voVar.setText(ki6.M0(2131752171, null));
            if (tubVar != null && (ahdVar = this.X1) != null && ahdVar.level < yv1Var.getMessagesController().r4.v2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                so2 so2Var = this.U1;
                if (so2Var == null) {
                    so2Var = new so2(R.drawable.mini_switch_lock, 0);
                    this.U1 = so2Var;
                    so2Var.n = 1;
                }
                spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.G(yv1Var.getMessagesController().r4.v2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || voVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.Z1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Z1 = null;
                }
                if (z3) {
                    this.Y1 = z2 ? 1.0f : 0.0f;
                    voVar.setTranslationY((-nm.M(7.0f)) * this.Y1);
                } else {
                    float f = this.Y1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.Z1 = ofFloat;
                    ofFloat.addUpdateListener(new ht1(this, (byte) 14));
                    this.Z1.addListener(new y7((Object) this, z2, (byte) 19));
                    this.Z1.start();
                }
                nm.Y3(textView3, false, 0.9f, false, z);
                nm.Y3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                nm.Y3(view, z5, 1.0f, false, z);
                nm.Y3(voVar, z5, 0.9f, false, z);
                nm.X3(r10, z2, 0.9f, false, 0.7f, z, null);
                nm.Y3(textView, z5, 0.9f, false, z);
            }
        } else {
            voVar.setText(ki6.M0(2131752138, null));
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
        nm.Y3(textView3, false, 0.9f, false, z);
        nm.Y3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        nm.Y3(view, z52, 1.0f, false, z);
        nm.Y3(voVar, z52, 0.9f, false, z);
        nm.X3(r10, z2, 0.9f, false, 0.7f, z, null);
        nm.Y3(textView, z52, 0.9f, false, z);
    }

    @Override // dz0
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

    @Override // dz0
    public final void b0(float f) {
        zm5 zm5Var = this.M1;
        if (zm5Var != null) {
            zm5Var.a();
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            yv7.f(this.a).d(new sf2(this, (byte) 0));
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        wua wuaVar;
        yv7.e().n(this, yv7.r4);
        super.dismiss();
        yv1 yv1Var = this.t1;
        yv1Var.getClass();
        boolean z = this.G1;
        boolean z2 = this.s1;
        vle B0 = (z || this.F1 == z2) ? null : B0();
        if (!this.G1) {
            wv1 wv1Var = this.q1;
            s1d s1dVar = wv1Var.g;
            if (s1dVar == null) {
                s1dVar = this.o1;
            }
            wv1Var.s(this.r1, s1dVar, B0 == null, Boolean.valueOf(z2), false);
        }
        if (this.F1 != z2) {
            zie z0 = aje.I.o() == z2 ? aje.I : z0(z2);
            if (this.b2) {
                O0(z0);
            } else {
                aje.q(z0, false, z2);
            }
            if ((yv1Var.getFragmentView() instanceof zua) && (wuaVar = ((zua) yv1Var.getFragmentView()).P) != null) {
                wuaVar.invalidate();
            }
        }
        this.b2 = false;
        N0(B0);
    }

    @Override // dz0
    public final void m0() {
        int u0;
        super.m0();
        D0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.H0 != -1 || this.I0 == (u0 = aje.u0(aje.c5, this.K0))) {
                return;
            }
            this.I0 = u0;
            nm.t3(this, u0, false, null);
            nm.n3(this, ((double) nm.B(u0)) > 0.721d);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        C0();
    }

    @Override // dz0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        sg2 e = sg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        yv7.e().b(this, yv7.r4);
        this.G1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            G0();
        } else {
            H0(e.d(7));
        }
        if (this.t1.i() == null || fna.a1 <= 0 || this.t1.i().self) {
            return;
        }
        fna.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", fna.a1).apply();
        zm5 zm5Var = new zm5(9, this.t1.getResourceProvider(), getContext(), false);
        this.M1 = zm5Var;
        zm5Var.setVisibility(4);
        this.M1.setShowingDuration(5000L);
        this.M1.setBottomOffset(-nm.M(8.0f));
        boolean z = this.F1;
        zm5 zm5Var2 = this.M1;
        if (z) {
            zm5Var2.setText(nm.X2(ki6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
        } else {
            zm5Var2.setText(nm.X2(ki6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
        }
        nm.i3(new sf2(this, b), 1500L);
        this.c.addView(this.M1, nqh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // dz0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.c5));
    }
}
