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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ig2 extends dz0 implements ax7 {
    public static final /* synthetic */ int e2 = 0;
    public final View A1;
    public final vo B1;
    public final vo C1;
    public final TextView D1;
    public hg2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public uoe J1;
    public float K1;
    public ValueAnimator L1;
    public bn5 M1;
    public boolean N1;
    public y24 O1;
    public e P1;
    public w22 Q1;
    public p8a R1;
    public vo S1;
    public boolean T1;
    public to2 U1;
    public boolean V1;
    public boolean W1;
    public ujd X1;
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
    public m4d o1;
    public final gg2 p1;
    public final wv1 q1;
    public final y24 r1;
    public final boolean s1;
    public final yv1 t1;
    public final ch9 u1;
    public final xb6 v1;
    public final lp4 w1;
    public final ic9 x1;
    public final rj1 y1;
    public final dg2 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig2(yv1 yv1Var, wv1 wv1Var) {
        super(1, (ule) wv1Var, (Context) yv1Var.getParentActivity(), true);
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
        this.s1 = yle.I.o();
        gg2 gg2Var = new gg2(this.a, yv1Var.a(), wv1Var, 0);
        this.p1 = gg2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = yle.c5;
            this.I0 = yle.u0(i, this.K0);
            nm.t3(this, yle.u0(i, this.K0), false, null);
            nm.n3(this, ((double) nm.B(this.I0)) > 0.721d);
        } else {
            F(yle.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(fj6.M0(2131745174, null));
        sh4.w(textView, yle.d5, this.K0, 1, 20.0f);
        textView.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = nm.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ff0 ff0Var = new ff0(false);
        this.l1 = ff0Var;
        imageView.setImageDrawable(ff0Var);
        imageView.setOnClickListener(new vf2(this, b));
        frameLayout.addView(imageView, euh.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, euh.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = yle.xi;
        int u0 = yle.u0(i2, this.K0);
        int M2 = nm.M(28.0f);
        ic9 ic9Var = new ic9(R.raw.sun_outline, M2, M2, false, null);
        this.x1 = ic9Var;
        this.F1 = !yle.I.o();
        K0(yle.I.o(), false);
        ic9Var.F(true);
        ic9Var.h = true;
        this.c2 = u0;
        ic9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        rj1 rj1Var = new rj1((byte) 1, getContext(), this);
        this.y1 = rj1Var;
        rj1Var.setAnimation(ic9Var);
        rj1Var.setScaleType(ImageView.ScaleType.CENTER);
        rj1Var.setOnClickListener(new vf2(this, (byte) 2));
        frameLayout.addView(rj1Var, euh.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new dg2(getContext());
        ch9 ch9Var = new ch9(getContext(), null);
        this.u1 = ch9Var;
        ch9Var.setAdapter(gg2Var);
        ch9Var.setDrawSelection(false);
        ch9Var.setClipChildren(false);
        ch9Var.setClipToPadding(false);
        ch9Var.setHasFixedSize(true);
        ch9Var.setItemAnimator(null);
        ch9Var.setNestedScrollingEnabled(false);
        getContext();
        xb6 xb6Var = new xb6(0, false);
        this.v1 = xb6Var;
        ch9Var.setLayoutManager(xb6Var);
        ch9Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        ch9Var.setOnItemClickListener(new t(this, (byte) 13));
        ch9Var.setOnScrollListener(new x(this, (byte) 28));
        lp4 lp4Var = new lp4(getContext(), this.K0);
        this.w1 = lp4Var;
        lp4Var.setViewType(14);
        lp4Var.setVisibility(0);
        frameLayout.addView(lp4Var, euh.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(ch9Var, euh.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = nm.M(24.0f);
        int u02 = yle.u0(i2, this.K0);
        int i3 = yle.zi;
        int u03 = yle.u0(i3, this.K0);
        Drawable h0 = yle.h0(M3, M3, M3, M3, u02, u03, u03);
        wme M4 = ane.M(i2);
        wme M5 = ane.M(i3);
        ule uleVar = this.K0;
        view.setBackground(h0);
        ane.j(view, h0, M4, M5, uleVar);
        view.setOnClickListener(new vf2(this, (byte) 3));
        frameLayout.addView(view, euh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(fj6.M0(2131752061, null));
        } else {
            textView2.setText(fj6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, euh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vo voVar = new vo(getContext(), true, true, true);
        this.B1 = voVar;
        voVar.getDrawable().q(true);
        voVar.n = false;
        voVar.setGravity(17);
        int i4 = yle.Bi;
        ane.U(voVar, i4, this.K0);
        voVar.setTextSize(nm.M(15.0f));
        voVar.setTypeface(nm.o());
        frameLayout.addView(voVar, euh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        vo voVar2 = new vo(getContext(), true, true, true);
        this.C1 = voVar2;
        voVar2.getDrawable().q(true);
        voVar2.n = false;
        voVar2.setGravity(17);
        ane.U(voVar2, i4, this.K0);
        voVar2.setTextSize(nm.M(12.0f));
        voVar2.setAlpha(0.0f);
        voVar2.setTranslationY(nm.M(11.0f));
        frameLayout.addView(voVar2, euh.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(fj6.M0(2131745613, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new hd1((Object) this, (Object) yv1Var, (byte) 20));
            frameLayout.addView(textView3, euh.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (yv1Var.i() != null) {
                str = faf.k(yv1Var.i(), true);
            } else {
                bxb bxbVar = yv1Var.e;
                str = bxbVar != null ? bxbVar.title : "";
            }
            textView4.setText(fj6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, euh.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(uoe uoeVar) {
        if (uoeVar == null) {
            return;
        }
        float width = uoeVar.getWidth() / 2.0f;
        float width2 = uoeVar.getWidth();
        float height = uoeVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(uoeVar, uoe.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(tw3.e);
        ofFloat.addListener(new sz0(uoeVar, (byte) 29));
        ofFloat.start();
    }

    public static xle z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (yle.Q0(string) != null && !yle.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (yle.Q0(string2) != null && yle.Q0(string2).o()) {
            str2 = string2;
        }
        return z ? yle.Q0(str2) : yle.Q0(str);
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
        k2d i;
        boolean z3;
        if (this.V1) {
            return;
        }
        ujd ujdVar = this.X1;
        byte b = 1;
        yv1 yv1Var = this.t1;
        if (ujdVar != null && ujdVar.level < yv1Var.getMessagesController().r4.x2.f()) {
            yv1Var.getMessagesController().I0().b(yv1Var.a(), this.X1, new uf2(this, b));
            return;
        }
        y24 y24Var = this.E1.a;
        o41 o41Var = null;
        if (y24Var != this.O1) {
            czb czbVar = !y24Var.a ? y24Var.d : null;
            if (y24Var.d instanceof ezb) {
                Long l = (Long) tg2.e(y24Var.g).r.get(((ezb) y24Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    TL_stars.TL_starGiftUnique h = y24Var.h();
                    if (j == 0 && h != null && !z) {
                        qk.k0(getContext(), this.K0, this.a, h, j, new tf2(this, b));
                        return;
                    }
                    tg2.e(this.a).a(yv1Var.a(), false, false);
                    tg2.e(this.a).q(yv1Var.a(), fne.c(czbVar), czbVar, true);
                    m4d m4dVar = !F0() ? null : this.q1.g;
                    boolean z4 = this.F1;
                    boolean z5 = this.s1;
                    uoe B0 = z4 == z5 ? B0() : null;
                    z2 = y24Var.a;
                    wv1 wv1Var = this.q1;
                    if (z2) {
                        c = 0;
                        wv1Var.s(y24Var, m4dVar, B0 == null, Boolean.valueOf(z5), false);
                    } else {
                        c = 0;
                        wv1Var.s(null, m4dVar, B0 == null, Boolean.valueOf(z5), false);
                    }
                    N0(B0);
                    this.G1 = true;
                    i = yv1Var.i();
                    if (i != null && !i.self) {
                        z3 = y24Var.a;
                        gdb gdbVar = new gdb(getContext(), null, 1, -1, y24Var.e(), yv1Var.getResourceProvider());
                        gdbVar.c.setVisibility(8);
                        String str = i.first_name;
                        TextView textView = gdbVar.b;
                        if (z3) {
                            Object[] objArr = new Object[1];
                            objArr[c] = str;
                            y69.q("ThemeAlsoAppliedForHint", null, 2131743604, objArr, textView);
                        } else {
                            Object[] objArr2 = new Object[1];
                            objArr2[c] = str;
                            y69.q("ThemeAlsoDisabledForHint", null, 2131743603, objArr2, textView);
                        }
                        textView.setTypeface(null);
                        o41Var = o41.g(yv1Var, gdbVar, 2750);
                    }
                }
            }
            j = 0;
            TL_stars.TL_starGiftUnique h2 = y24Var.h();
            if (j == 0) {
            }
            tg2.e(this.a).a(yv1Var.a(), false, false);
            tg2.e(this.a).q(yv1Var.a(), fne.c(czbVar), czbVar, true);
            if (!F0()) {
            }
            boolean z42 = this.F1;
            boolean z52 = this.s1;
            if (z42 == z52) {
            }
            z2 = y24Var.a;
            wv1 wv1Var2 = this.q1;
            if (z2) {
            }
            N0(B0);
            this.G1 = true;
            i = yv1Var.i();
            if (i != null) {
                z3 = y24Var.a;
                gdb gdbVar2 = new gdb(getContext(), null, 1, -1, y24Var.e(), yv1Var.getResourceProvider());
                gdbVar2.c.setVisibility(8);
                String str2 = i.first_name;
                TextView textView2 = gdbVar2.b;
                if (z3) {
                }
                textView2.setTypeface(null);
                o41Var = o41.g(yv1Var, gdbVar2, 2750);
            }
        }
        dismiss();
        if (o41Var != null) {
            o41Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uoe B0() {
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
                    ug4.g(th, true);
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
        uoe uoeVar = new uoe(parentActivity);
        uoeVar.setScaleType(ImageView.ScaleType.MATRIX);
        uoeVar.setImageBitmap(bitmap2);
        uoeVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        uoeVar.setRadius(0.0f);
        frameLayout.addView(uoeVar, new FrameLayout.LayoutParams(-1, -1));
        return uoeVar;
    }

    public final void C0() {
        if (!F0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = fj6.M0(2131752119, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131752120, null);
        alertDialog$Builder.j(fj6.M0(2131752122, null), new re(this) { // from class: wf2
            public final /* synthetic */ ig2 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar2, int i) {
                byte b2 = b;
                ig2 ig2Var = this.b;
                switch (b2) {
                    case 0:
                        ig2Var.A0(false);
                        break;
                    default:
                        ig2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(fj6.M0(2131752121, null), new re(this) { // from class: wf2
            public final /* synthetic */ ig2 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar2, int i) {
                byte b22 = b2;
                ig2 ig2Var = this.b;
                switch (b22) {
                    case 0:
                        ig2Var.A0(false);
                        break;
                    default:
                        ig2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void D0() {
        try {
            int u0 = yle.u0(yle.xi, this.K0);
            ic9 ic9Var = this.x1;
            if (ic9Var != null && u0 != this.c2) {
                this.c2 = u0;
                ic9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ff0 ff0Var = this.l1;
            if (ff0Var != null) {
                int i = yle.d5;
                ff0Var.a(yle.u0(i, this.K0));
                ff0Var.b(yle.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = yle.u0(yle.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void E0() {
        if (this.L || this.G1) {
            return;
        }
        yle.b = false;
        m4d m4dVar = F0() ? null : this.q1.g;
        y24 y24Var = this.E1.a;
        boolean z = y24Var.a;
        boolean z2 = this.F1;
        wv1 wv1Var = this.q1;
        if (z) {
            wv1Var.s(null, m4dVar, false, Boolean.valueOf(z2), true);
        } else {
            wv1Var.s(y24Var, m4dVar, false, Boolean.valueOf(z2), true);
        }
        w22 w22Var = this.Q1;
        if (w22Var != null) {
            u32 u32Var = w22Var.A1;
            if (u32Var != null) {
                boolean z3 = this.F1;
                zq0 zq0Var = u32Var.P;
                ((ArrayList) zq0Var.d).clear();
                WallpapersListActivity.I0((ArrayList) zq0Var.d, z3);
                zq0Var.f();
            }
            this.Q1.N();
        }
        gg2 gg2Var = this.p1;
        if (gg2Var == null || gg2Var.d == null) {
            return;
        }
        for (int i = 0; i < gg2Var.d.size(); i++) {
            ((hg2) gg2Var.d.get(i)).c = this.F1 ? 1 : 0;
        }
        gg2Var.f();
    }

    public final boolean F0() {
        if (this.E1 == null) {
            return false;
        }
        y24 y24Var = this.O1;
        fne fneVar = y24Var != null ? y24Var.c : null;
        if (fneVar == null) {
            fneVar = fne.d("❌");
        }
        y24 y24Var2 = this.E1.a;
        fne fneVar2 = y24Var2 != null ? y24Var2.c : null;
        if (fneVar2 == null) {
            fneVar2 = fne.d("❌");
        }
        return !fne.a(fneVar, fneVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (this.T1) {
            return;
        }
        tg2 e = tg2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.T1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new eg2(this, e), false);
                return;
            }
            fg2 fg2Var = new fg2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            sg2 sg2Var = e.f;
            boolean z = currentTimeMillis - sg2Var.b > 7200000;
            if (((ArrayList) sg2Var.d) == null || !sg2Var.c || z) {
                aod aodVar = new aod();
                sg2 sg2Var2 = e.f;
                aodVar.offset = (String) sg2Var2.e;
                aodVar.hash = sg2Var2.a;
                aodVar.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                js3 js3Var = tg2.s;
                Objects.requireNonNull(js3Var);
                connectionsManager.sendRequestTyped(aodVar, new jg2(js3Var, b), new kg2(e, fg2Var, b));
            }
        }
    }

    public final void H0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        hg2 hg2Var = new hg2((y24) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            y24 y24Var = this.q1.f;
            this.O1 = y24Var;
            if (y24Var != null) {
                y24Var.l();
            }
        }
        arrayList2.add(0, hg2Var);
        if (!this.N1) {
            this.E1 = hg2Var;
        }
        y24 y24Var2 = this.O1;
        fne fneVar = y24Var2 != null ? y24Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            y24 y24Var3 = (y24) arrayList.get(i);
            hg2 hg2Var2 = new hg2(y24Var3);
            y24Var3.n(this.a);
            hg2Var2.c = this.F1 ? 1 : 0;
            if (fne.a(y24Var3.c, fneVar)) {
                arrayList2.add(1, hg2Var2);
                z = true;
            } else {
                arrayList2.add(hg2Var2);
            }
            i++;
            z = z;
        }
        y24 y24Var4 = this.O1;
        if (y24Var4 != null && !z) {
            hg2 hg2Var3 = new hg2(y24Var4);
            y24Var4.n(this.a);
            hg2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, hg2Var3);
        }
        gg2 gg2Var = this.p1;
        gg2Var.d = arrayList2;
        gg2Var.f();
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
        m4d m4dVar = F0() ? null : this.o1;
        y24 y24Var = this.E1.a;
        boolean z = y24Var.a;
        boolean z2 = this.F1;
        wv1 wv1Var = this.q1;
        if (z) {
            wv1Var.s(null, m4dVar, true, Boolean.valueOf(z2), false);
        } else {
            wv1Var.s(y24Var, m4dVar, true, Boolean.valueOf(z2), false);
        }
    }

    public final void J0(boolean z) {
        gg2 gg2Var = this.p1;
        ArrayList arrayList = gg2Var.d;
        y24 y24Var = this.O1;
        xb6 xb6Var = this.v1;
        ch9 ch9Var = this.u1;
        if (y24Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (fne.a(((hg2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (hg2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.I1 = i;
                gg2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, gg2Var.d.size() - 1);
                if (z) {
                    ch9Var.E0(min);
                } else {
                    xb6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (hg2) arrayList.get(0);
            gg2Var.E(0);
            if (z) {
                ch9Var.E0(0);
            } else {
                xb6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        if (this.F1 != z) {
            this.F1 = z;
            nm.r3(this.c, !z);
            rj1 rj1Var = this.y1;
            ic9 ic9Var = this.x1;
            if (z2) {
                ic9Var.L(z ? ic9Var.e[0] : 0);
                if (rj1Var != null) {
                    rj1Var.d();
                    return;
                }
                return;
            }
            int i = z ? ic9Var.e[0] - 1 : 0;
            ic9Var.J(i, false, true);
            ic9Var.L(i);
            if (rj1Var != null) {
                rj1Var.invalidate();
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
                    rj1 rj1Var = this.y1;
                    if (bitmap == null) {
                        uoe.a(bitmap, null, rj1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        rj1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        rj1Var.setAlpha(1.0f);
                    }
                    rj1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (rj1Var.getMeasuredWidth() / 2.0f) + r3[0];
                    float measuredHeight = (rj1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    ry1 ry1Var = uoe.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    uoe uoeVar = new uoe(getContext());
                    uoeVar.setScaleType(ImageView.ScaleType.MATRIX);
                    uoeVar.setImageBitmap(bitmap);
                    uoeVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.x1.getColorFilter();
                    uoeVar.n = rj1Var;
                    uoeVar.r = colorFilter;
                    uoeVar.setRadius(!z ? 0.0f : sqrt);
                    this.J1 = uoeVar;
                    uoeVar.setOnTouchListener(new r52((byte) 2));
                    this.K1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.L1 = ofFloat;
                    ofFloat.addUpdateListener(new yf2(this, uoeVar, sqrt, z));
                    this.L1.addListener(new sz0(this, (byte) 28));
                    this.L1.setDuration(400L);
                    this.L1.setInterpolator(tw3.e);
                    this.L1.start();
                    frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
                    nm.h3(new s9f(this, z, (byte) 12));
                }
                C0.recycle();
            }
        }
        bitmap = null;
        rj1 rj1Var2 = this.y1;
        if (bitmap == null) {
        }
        rj1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (rj1Var2.getMeasuredWidth() / 2.0f) + r3[0];
        float measuredHeight2 = (rj1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        ry1 ry1Var2 = uoe.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        uoe uoeVar2 = new uoe(getContext());
        uoeVar2.setScaleType(ImageView.ScaleType.MATRIX);
        uoeVar2.setImageBitmap(bitmap);
        uoeVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.x1.getColorFilter();
        uoeVar2.n = rj1Var2;
        uoeVar2.r = colorFilter2;
        uoeVar2.setRadius(!z ? 0.0f : sqrt2);
        this.J1 = uoeVar2;
        uoeVar2.setOnTouchListener(new r52((byte) 2));
        this.K1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.L1 = ofFloat2;
        ofFloat2.addUpdateListener(new yf2(this, uoeVar2, sqrt2, z));
        this.L1.addListener(new sz0(this, (byte) 28));
        this.L1.setDuration(400L);
        this.L1.setInterpolator(tw3.e);
        this.L1.start();
        frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
        nm.h3(new s9f(this, z, (byte) 12));
    }

    public final void M0(ooe ooeVar) {
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        yv1 yv1Var = this.t1;
        ooeVar.a.a = yv1Var.getResourceProvider();
        ooeVar.u1 = new kq6(this, (byte) 23);
        ai0Var.c = new sd((byte) 24);
        ai0Var.d = new tf2(this, (byte) 5);
        ai0Var.b = new tf2(this, (byte) 6);
        ai0Var.e = true;
        this.P1 = ooeVar;
        yv1Var.showAsSheet(ooeVar, ai0Var);
    }

    @Override // dz0
    public final ArrayList O() {
        xf2 xf2Var = new xf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.B7) {
            e eVar = this.P1;
            if (eVar instanceof ooe) {
                arrayList.addAll(((ooe) eVar).c1());
                return arrayList;
            }
        }
        w22 w22Var = this.Q1;
        if (w22Var != null) {
            arrayList.addAll(w22Var.h());
        }
        int i = 0;
        arrayList.add(new cne((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, xf2Var, yle.b5));
        int i2 = yle.xi;
        View view = this.A1;
        arrayList.add(new cne(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cne) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(xle xleVar) {
        if (xleVar == null || xleVar == yle.I) {
            return;
        }
        this.a2 = true;
        try {
            ex7.e().k(ex7.C4, xleVar, Boolean.FALSE, null, -1);
        } finally {
            this.a2 = false;
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            ane.X(textView, yle.j5, this.K0);
            int M = nm.M(24.0f);
            int i = yle.xi;
            int p = so2.p(yle.u0(i, this.K0), 76);
            qw9 h0 = yle.h0(M, M, M, M, 0, p, p);
            wme g = ane.g(i, 76);
            ule uleVar = this.K0;
            textView.setBackground(h0);
            ane.j(textView, h0, null, g, uleVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = yle.j7;
            ane.X(textView2, i2, this.K0);
            int M2 = nm.M(24.0f);
            int p2 = so2.p(yle.u0(i2, this.K0), 76);
            qw9 h02 = yle.h0(M2, M2, M2, M2, 0, p2, p2);
            wme g2 = ane.g(i2, 76);
            ule uleVar2 = this.K0;
            textView2.setBackground(h02);
            ane.j(textView2, h02, null, g2, uleVar2);
        }
        int i3 = yle.d5;
        qw9 d0 = yle.d0(so2.p(yle.u0(i3, this.K0), 30), 1, -1);
        wme g3 = ane.g(i3, 30);
        ule uleVar3 = this.K0;
        ImageView imageView = this.k1;
        ane.R(imageView, d0, null, g3, uleVar3);
        int u0 = yle.u0(i3, this.K0);
        ff0 ff0Var = this.l1;
        ff0Var.a(u0);
        ff0Var.b(yle.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = yle.xi;
        ane.R(this.y1, yle.d0(so2.p(yle.u0(i4, this.K0), 30), 1, -1), null, ane.g(i4, 30), this.K0);
        int i5 = yle.g5;
        ule uleVar4 = this.K0;
        TextView textView3 = this.D1;
        ane.X(textView3, i5, uleVar4);
        int M3 = nm.M(24.0f);
        int p3 = so2.p(yle.u0(i4, this.K0), 76);
        ane.R(textView3, yle.h0(M3, M3, M3, M3, 0, p3, p3), null, ane.g(i4, 76), this.K0);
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
        ujd ujdVar;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        y24 y24Var;
        yv1 yv1Var = this.t1;
        bxb bxbVar = yv1Var.e;
        byte b = 0;
        if (bxbVar != null && !this.V1 && !this.W1 && this.X1 == null) {
            this.V1 = true;
            yv1Var.getMessagesController().I0().a(yv1Var.a(), new uf2(this, b));
        }
        boolean z4 = this.N1;
        lp4 lp4Var = this.w1;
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
            nm.Y3(lp4Var, true, 1.0f, true, z);
            return;
        }
        nm.Y3(lp4Var, false, 1.0f, true, z);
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
        hg2 hg2Var = this.E1;
        if (hg2Var == null || (y24Var = hg2Var.a) == null || !y24Var.a) {
            voVar.setText(fj6.M0(2131752171, null));
            if (bxbVar != null && (ujdVar = this.X1) != null && ujdVar.level < yv1Var.getMessagesController().r4.x2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                to2 to2Var = this.U1;
                if (to2Var == null) {
                    to2Var = new to2(R.drawable.mini_switch_lock, 0);
                    this.U1 = to2Var;
                    to2Var.n = 1;
                }
                spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.G(yv1Var.getMessagesController().r4.x2.f(), "ReactionLevelRequiredBtn", new Object[0]));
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
                    ofFloat.addUpdateListener(new jt1(this, (byte) 14));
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
            voVar.setText(fj6.M0(2131752138, null));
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
    public final boolean a0(MotionEvent motionEvent) {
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
        bn5 bn5Var = this.M1;
        if (bn5Var != null) {
            bn5Var.a();
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            ex7.f(this.a).d(new tf2(this, (byte) 0));
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        rwa rwaVar;
        ex7.e().n(this, ex7.r4);
        super.dismiss();
        yv1 yv1Var = this.t1;
        yv1Var.getClass();
        boolean z = this.G1;
        boolean z2 = this.s1;
        uoe B0 = (z || this.F1 == z2) ? null : B0();
        if (!this.G1) {
            wv1 wv1Var = this.q1;
            m4d m4dVar = wv1Var.g;
            if (m4dVar == null) {
                m4dVar = this.o1;
            }
            wv1Var.s(this.r1, m4dVar, B0 == null, Boolean.valueOf(z2), false);
        }
        if (this.F1 != z2) {
            xle z0 = yle.I.o() == z2 ? yle.I : z0(z2);
            if (this.b2) {
                O0(z0);
            } else {
                yle.q(z0, false, z2);
            }
            if ((yv1Var.getFragmentView() instanceof uwa) && (rwaVar = ((uwa) yv1Var.getFragmentView()).P) != null) {
                rwaVar.invalidate();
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
            if (Build.VERSION.SDK_INT < 30 || this.H0 != -1 || this.I0 == (u0 = yle.u0(yle.c5, this.K0))) {
                return;
            }
            this.I0 = u0;
            nm.t3(this, u0, false, null);
            nm.n3(this, ((double) nm.B(u0)) > 0.721d);
        } catch (Exception e) {
            ug4.g(e, true);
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
        tg2 e = tg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        ex7.e().b(this, ex7.r4);
        this.G1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            G0();
        } else {
            H0(e.d(7));
        }
        if (this.t1.i() == null || apa.a1 <= 0 || this.t1.i().self) {
            return;
        }
        apa.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", apa.a1).apply();
        bn5 bn5Var = new bn5(9, this.t1.getResourceProvider(), getContext(), false);
        this.M1 = bn5Var;
        bn5Var.setVisibility(4);
        this.M1.setShowingDuration(5000L);
        this.M1.setBottomOffset(-nm.M(8.0f));
        boolean z = this.F1;
        bn5 bn5Var2 = this.M1;
        if (z) {
            bn5Var2.setText(nm.X2(fj6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
        } else {
            bn5Var2.setText(nm.X2(fj6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
        }
        nm.i3(new tf2(this, b), 1500L);
        this.c.addView(this.M1, euh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // dz0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.c5));
    }
}
