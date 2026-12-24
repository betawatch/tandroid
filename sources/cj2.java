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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getUniqueGiftChatThemes;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cj2 extends i01 implements f38 {
    public static final /* synthetic */ int e2 = 0;
    public final View A1;
    public final kp B1;
    public final kp C1;
    public final TextView D1;
    public bj2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public nbc J1;
    public float K1;
    public ValueAnimator L1;
    public xs5 M1;
    public boolean N1;
    public h64 O1;
    public e P1;
    public a52 Q1;
    public wga R1;
    public kp S1;
    public boolean T1;
    public pr2 U1;
    public boolean V1;
    public boolean W1;
    public TL_stories.TL_premium_boostsStatus X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final ag0 l1;
    public final TextView m1;
    public final TextView n1;
    public TLRPC.WallPaper o1;
    public final aj2 p1;
    public final wx1 q1;
    public final h64 r1;
    public final boolean s1;
    public final yx1 t1;
    public final uo9 u1;
    public final di6 v1;
    public final pt4 w1;
    public final vj9 x1;
    public final hl1 y1;
    public final wi2 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj2(yx1 yx1Var, wx1 wx1Var) {
        super(1, (h8c) wx1Var, (Context) yx1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = yx1Var;
        this.q1 = wx1Var;
        this.r1 = wx1Var.f;
        this.o1 = wx1Var.g;
        this.s1 = l8c.I.o();
        aj2 aj2Var = new aj2(this.a, yx1Var.a(), wx1Var, 0);
        this.p1 = aj2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = l8c.c5;
            this.I0 = l8c.u0(i, this.K0);
            cn.s3(this, l8c.u0(i, this.K0), false, null);
            cn.m3(this, ((double) cn.B(this.I0)) > 0.721d);
        } else {
            H(l8c.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(xo6.M0(2131745204, null));
        rl4.w(textView, l8c.d5, this.K0, 1, 20.0f);
        textView.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = cn.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ag0 ag0Var = new ag0(false);
        this.l1 = ag0Var;
        imageView.setImageDrawable(ag0Var);
        imageView.setOnClickListener(new mi2(this, b));
        frameLayout.addView(imageView, mgf.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = l8c.xi;
        int u0 = l8c.u0(i2, this.K0);
        int M2 = cn.M(28.0f);
        vj9 vj9Var = new vj9(R.raw.sun_outline, M2, M2, false, null);
        this.x1 = vj9Var;
        this.F1 = !l8c.I.o();
        K0(l8c.I.o(), false);
        vj9Var.F(true);
        vj9Var.h = true;
        this.c2 = u0;
        vj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        hl1 hl1Var = new hl1((byte) 1, getContext(), this);
        this.y1 = hl1Var;
        hl1Var.setAnimation(vj9Var);
        hl1Var.setScaleType(ImageView.ScaleType.CENTER);
        hl1Var.setOnClickListener(new mi2(this, (byte) 2));
        frameLayout.addView(hl1Var, mgf.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new wi2(getContext());
        uo9 uo9Var = new uo9(getContext(), null);
        this.u1 = uo9Var;
        uo9Var.setAdapter(aj2Var);
        uo9Var.setDrawSelection(false);
        uo9Var.setClipChildren(false);
        uo9Var.setClipToPadding(false);
        uo9Var.setHasFixedSize(true);
        uo9Var.setItemAnimator(null);
        uo9Var.setNestedScrollingEnabled(false);
        getContext();
        di6 di6Var = new di6(0, false);
        this.v1 = di6Var;
        uo9Var.setLayoutManager(di6Var);
        uo9Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        uo9Var.setOnItemClickListener(new t(this, (byte) 13));
        uo9Var.setOnScrollListener(new x(this, (byte) 28));
        pt4 pt4Var = new pt4(getContext(), this.K0);
        this.w1 = pt4Var;
        pt4Var.setViewType(14);
        pt4Var.setVisibility(0);
        frameLayout.addView(pt4Var, mgf.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(uo9Var, mgf.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = cn.M(24.0f);
        int u02 = l8c.u0(i2, this.K0);
        int i3 = l8c.zi;
        int u03 = l8c.u0(i3, this.K0);
        Drawable h0 = l8c.h0(M3, M3, M3, M3, u02, u03, u03);
        j9c M4 = n9c.M(i2);
        j9c M5 = n9c.M(i3);
        h8c h8cVar = this.K0;
        view.setBackground(h0);
        n9c.j(view, h0, M4, M5, h8cVar);
        view.setOnClickListener(new mi2(this, (byte) 3));
        frameLayout.addView(view, mgf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(xo6.M0(2131752061, null));
        } else {
            textView2.setText(xo6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, mgf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        kp kpVar = new kp(getContext(), true, true, true);
        this.B1 = kpVar;
        kpVar.getDrawable().q(true);
        kpVar.n = false;
        kpVar.setGravity(17);
        int i4 = l8c.Bi;
        n9c.U(kpVar, i4, this.K0);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTypeface(cn.o());
        frameLayout.addView(kpVar, mgf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        kp kpVar2 = new kp(getContext(), true, true, true);
        this.C1 = kpVar2;
        kpVar2.getDrawable().q(true);
        kpVar2.n = false;
        kpVar2.setGravity(17);
        n9c.U(kpVar2, i4, this.K0);
        kpVar2.setTextSize(cn.M(12.0f));
        kpVar2.setAlpha(0.0f);
        kpVar2.setTranslationY(cn.M(11.0f));
        frameLayout.addView(kpVar2, mgf.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(xo6.M0(2131745643, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new ve1((Object) this, (Object) yx1Var, (byte) 20));
            frameLayout.addView(textView3, mgf.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (yx1Var.j() != null) {
                str = uwc.k(yx1Var.j(), true);
            } else {
                TLRPC.Chat chat = yx1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(xo6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, mgf.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(nbc nbcVar) {
        if (nbcVar == null) {
            return;
        }
        float width = nbcVar.getWidth() / 2.0f;
        float width2 = nbcVar.getWidth();
        float height = nbcVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(nbcVar, nbc.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(zz3.e);
        ofFloat.addListener(new zi2((Object) nbcVar, (byte) 0));
        ofFloat.start();
    }

    public static k8c z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (l8c.Q0(string) != null && !l8c.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (l8c.Q0(string2) != null && l8c.Q0(string2).o()) {
            str2 = string2;
        }
        return z ? l8c.Q0(str2) : l8c.Q0(str);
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
        TLRPC.User j2;
        boolean z3;
        if (this.V1) {
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X1;
        byte b = 1;
        yx1 yx1Var = this.t1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < yx1Var.getMessagesController().r4.u2.f()) {
            yx1Var.getMessagesController().H0().b(yx1Var.a(), this.X1, new li2(this, b));
            return;
        }
        h64 h64Var = this.E1.a;
        w51 w51Var = null;
        if (h64Var != this.O1) {
            TLRPC.ChatTheme chatTheme = !h64Var.a ? h64Var.d : null;
            if (h64Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) oj2.e(h64Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) h64Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    TL_stars.TL_starGiftUnique h = h64Var.h();
                    if (j == 0 && h != null && !z) {
                        el.k0(getContext(), this.K0, this.a, h, j, new ki2(this, b));
                        return;
                    }
                    oj2.e(this.a).a(yx1Var.a(), false, false);
                    oj2.e(this.a).q(yx1Var.a(), s9c.c(chatTheme), chatTheme, true);
                    TLRPC.WallPaper wallPaper = !F0() ? null : this.q1.g;
                    boolean z4 = this.F1;
                    boolean z5 = this.s1;
                    nbc B0 = z4 == z5 ? B0() : null;
                    z2 = h64Var.a;
                    wx1 wx1Var = this.q1;
                    if (z2) {
                        c = 0;
                        wx1Var.s(h64Var, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                    } else {
                        c = 0;
                        wx1Var.s(null, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                    }
                    N0(B0);
                    this.G1 = true;
                    j2 = yx1Var.j();
                    if (j2 != null && !j2.self) {
                        z3 = h64Var.a;
                        cnb cnbVar = new cnb(getContext(), null, 1, -1, h64Var.e(), yx1Var.getResourceProvider());
                        cnbVar.c.setVisibility(8);
                        String str = j2.first_name;
                        TextView textView = cnbVar.b;
                        if (z3) {
                            Object[] objArr = new Object[1];
                            objArr[c] = str;
                            dg9.r("ThemeAlsoAppliedForHint", null, 2131743635, objArr, textView);
                        } else {
                            Object[] objArr2 = new Object[1];
                            objArr2[c] = str;
                            dg9.r("ThemeAlsoDisabledForHint", null, 2131743634, objArr2, textView);
                        }
                        textView.setTypeface(null);
                        w51Var = w51.g(yx1Var, cnbVar, 2750);
                    }
                }
            }
            j = 0;
            TL_stars.TL_starGiftUnique h2 = h64Var.h();
            if (j == 0) {
            }
            oj2.e(this.a).a(yx1Var.a(), false, false);
            oj2.e(this.a).q(yx1Var.a(), s9c.c(chatTheme), chatTheme, true);
            if (!F0()) {
            }
            boolean z42 = this.F1;
            boolean z52 = this.s1;
            if (z42 == z52) {
            }
            z2 = h64Var.a;
            wx1 wx1Var2 = this.q1;
            if (z2) {
            }
            N0(B0);
            this.G1 = true;
            j2 = yx1Var.j();
            if (j2 != null) {
                z3 = h64Var.a;
                cnb cnbVar2 = new cnb(getContext(), null, 1, -1, h64Var.e(), yx1Var.getResourceProvider());
                cnbVar2.c.setVisibility(8);
                String str2 = j2.first_name;
                TextView textView2 = cnbVar2.b;
                if (z3) {
                }
                textView2.setTypeface(null);
                w51Var = w51.g(yx1Var, cnbVar2, 2750);
            }
        }
        dismiss();
        if (w51Var != null) {
            w51Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nbc B0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        yx1 yx1Var = this.t1;
        Activity parentActivity = yx1Var != null ? yx1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? cn.C0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = cn.L3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    tk4.g(th, true);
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
        nbc nbcVar = new nbc(parentActivity);
        nbcVar.setScaleType(ImageView.ScaleType.MATRIX);
        nbcVar.setImageBitmap(bitmap2);
        nbcVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        nbcVar.setRadius(0.0f);
        frameLayout.addView(nbcVar, new FrameLayout.LayoutParams(-1, -1));
        return nbcVar;
    }

    public final void C0() {
        if (!F0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = xo6.M0(2131752119, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131752120, null);
        alertDialog$Builder.j(xo6.M0(2131752122, null), new we(this) { // from class: ni2
            public final /* synthetic */ cj2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b2 = b;
                cj2 cj2Var = this.b;
                switch (b2) {
                    case 0:
                        cj2Var.A0(false);
                        break;
                    default:
                        cj2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(xo6.M0(2131752121, null), new we(this) { // from class: ni2
            public final /* synthetic */ cj2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b22 = b2;
                cj2 cj2Var = this.b;
                switch (b22) {
                    case 0:
                        cj2Var.A0(false);
                        break;
                    default:
                        cj2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void D0() {
        try {
            int u0 = l8c.u0(l8c.xi, this.K0);
            vj9 vj9Var = this.x1;
            if (vj9Var != null && u0 != this.c2) {
                this.c2 = u0;
                vj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ag0 ag0Var = this.l1;
            if (ag0Var != null) {
                int i = l8c.d5;
                ag0Var.a(l8c.u0(i, this.K0));
                ag0Var.b(l8c.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = l8c.u0(l8c.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                o0(u02);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void E0() {
        if (this.L || this.G1) {
            return;
        }
        l8c.b = false;
        TLRPC.WallPaper wallPaper = F0() ? null : this.q1.g;
        h64 h64Var = this.E1.a;
        boolean z = h64Var.a;
        boolean z2 = this.F1;
        wx1 wx1Var = this.q1;
        if (z) {
            wx1Var.s(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            wx1Var.s(h64Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        a52 a52Var = this.Q1;
        if (a52Var != null) {
            y52 y52Var = a52Var.A1;
            if (y52Var != null) {
                boolean z3 = this.F1;
                i11 i11Var = y52Var.P;
                ((ArrayList) i11Var.e).clear();
                WallpapersListActivity.I0((ArrayList) i11Var.e, z3);
                i11Var.f();
            }
            this.Q1.N();
        }
        aj2 aj2Var = this.p1;
        if (aj2Var == null || aj2Var.d == null) {
            return;
        }
        for (int i = 0; i < aj2Var.d.size(); i++) {
            ((bj2) aj2Var.d.get(i)).c = this.F1 ? 1 : 0;
        }
        aj2Var.f();
    }

    public final boolean F0() {
        if (this.E1 == null) {
            return false;
        }
        h64 h64Var = this.O1;
        s9c s9cVar = h64Var != null ? h64Var.c : null;
        if (s9cVar == null) {
            s9cVar = s9c.d("❌");
        }
        h64 h64Var2 = this.E1.a;
        s9c s9cVar2 = h64Var2 != null ? h64Var2.c : null;
        if (s9cVar2 == null) {
            s9cVar2 = s9c.d("❌");
        }
        return !s9c.a(s9cVar, s9cVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (this.T1) {
            return;
        }
        oj2 e = oj2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.T1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new xi2(this, e), false);
                return;
            }
            yi2 yi2Var = new yi2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            nj2 nj2Var = e.f;
            boolean z = currentTimeMillis - nj2Var.b > 7200000;
            if (((ArrayList) nj2Var.d) == null || !nj2Var.c || z) {
                TLMethod_account_getUniqueGiftChatThemes tLMethod_account_getUniqueGiftChatThemes = new TLMethod_account_getUniqueGiftChatThemes();
                nj2 nj2Var2 = e.f;
                tLMethod_account_getUniqueGiftChatThemes.offset = (String) nj2Var2.e;
                tLMethod_account_getUniqueGiftChatThemes.hash = nj2Var2.a;
                tLMethod_account_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                pv3 pv3Var = oj2.s;
                Objects.requireNonNull(pv3Var);
                connectionsManager.sendRequestTyped(tLMethod_account_getUniqueGiftChatThemes, new dj2(pv3Var, b), new ej2(e, yi2Var, b));
            }
        }
    }

    public final void H0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        bj2 bj2Var = new bj2((h64) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            h64 h64Var = this.q1.f;
            this.O1 = h64Var;
            if (h64Var != null) {
                h64Var.l();
            }
        }
        arrayList2.add(0, bj2Var);
        if (!this.N1) {
            this.E1 = bj2Var;
        }
        h64 h64Var2 = this.O1;
        s9c s9cVar = h64Var2 != null ? h64Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            h64 h64Var3 = (h64) arrayList.get(i);
            bj2 bj2Var2 = new bj2(h64Var3);
            h64Var3.n(this.a);
            bj2Var2.c = this.F1 ? 1 : 0;
            if (s9c.a(h64Var3.c, s9cVar)) {
                arrayList2.add(1, bj2Var2);
                z = true;
            } else {
                arrayList2.add(bj2Var2);
            }
            i++;
            z = z;
        }
        h64 h64Var4 = this.O1;
        if (h64Var4 != null && !z) {
            bj2 bj2Var3 = new bj2(h64Var4);
            h64Var4.n(this.a);
            bj2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, bj2Var3);
        }
        aj2 aj2Var = this.p1;
        aj2Var.d = arrayList2;
        aj2Var.f();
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
        TLRPC.WallPaper wallPaper = F0() ? null : this.o1;
        h64 h64Var = this.E1.a;
        boolean z = h64Var.a;
        boolean z2 = this.F1;
        wx1 wx1Var = this.q1;
        if (z) {
            wx1Var.s(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            wx1Var.s(h64Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void J0(boolean z) {
        aj2 aj2Var = this.p1;
        ArrayList arrayList = aj2Var.d;
        h64 h64Var = this.O1;
        di6 di6Var = this.v1;
        uo9 uo9Var = this.u1;
        if (h64Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (s9c.a(((bj2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (bj2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.I1 = i;
                aj2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, aj2Var.d.size() - 1);
                if (z) {
                    uo9Var.E0(min);
                } else {
                    di6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (bj2) arrayList.get(0);
            aj2Var.E(0);
            if (z) {
                uo9Var.E0(0);
            } else {
                di6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        if (this.F1 != z) {
            this.F1 = z;
            cn.q3(this.c, !z);
            hl1 hl1Var = this.y1;
            vj9 vj9Var = this.x1;
            if (z2) {
                vj9Var.L(z ? vj9Var.e[0] : 0);
                if (hl1Var != null) {
                    hl1Var.d();
                    return;
                }
                return;
            }
            int i = z ? vj9Var.e[0] - 1 : 0;
            vj9Var.J(i, false, true);
            vj9Var.L(i);
            if (hl1Var != null) {
                hl1Var.invalidate();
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
        yx1 yx1Var = this.t1;
        FrameLayout frameLayout = (FrameLayout) yx1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = yx1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap C0 = cn.C0(window);
            Bitmap C02 = C0 != null ? cn.C0(window2) : null;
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
                    hl1 hl1Var = this.y1;
                    if (bitmap == null) {
                        nbc.a(bitmap, null, hl1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        hl1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        hl1Var.setAlpha(1.0f);
                    }
                    hl1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (hl1Var.getMeasuredWidth() / 2.0f) + r3[0];
                    float measuredHeight = (hl1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    s02 s02Var = nbc.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    nbc nbcVar = new nbc(getContext());
                    nbcVar.setScaleType(ImageView.ScaleType.MATRIX);
                    nbcVar.setImageBitmap(bitmap);
                    nbcVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.x1.getColorFilter();
                    nbcVar.n = hl1Var;
                    nbcVar.r = colorFilter;
                    nbcVar.setRadius(!z ? 0.0f : sqrt);
                    this.J1 = nbcVar;
                    nbcVar.setOnTouchListener(new x72((byte) 2));
                    this.K1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.L1 = ofFloat;
                    ofFloat.addUpdateListener(new pi2(this, nbcVar, sqrt, z));
                    this.L1.addListener(new q01(this, (byte) 29));
                    this.L1.setDuration(400L);
                    this.L1.setInterpolator(zz3.e);
                    this.L1.start();
                    frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
                    cn.g3(new gwc((byte) 12, this, z));
                }
                C0.recycle();
            }
        }
        bitmap = null;
        hl1 hl1Var2 = this.y1;
        if (bitmap == null) {
        }
        hl1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (hl1Var2.getMeasuredWidth() / 2.0f) + r3[0];
        float measuredHeight2 = (hl1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        s02 s02Var2 = nbc.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        nbc nbcVar2 = new nbc(getContext());
        nbcVar2.setScaleType(ImageView.ScaleType.MATRIX);
        nbcVar2.setImageBitmap(bitmap);
        nbcVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.x1.getColorFilter();
        nbcVar2.n = hl1Var2;
        nbcVar2.r = colorFilter2;
        nbcVar2.setRadius(!z ? 0.0f : sqrt2);
        this.J1 = nbcVar2;
        nbcVar2.setOnTouchListener(new x72((byte) 2));
        this.K1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.L1 = ofFloat2;
        ofFloat2.addUpdateListener(new pi2(this, nbcVar2, sqrt2, z));
        this.L1.addListener(new q01(this, (byte) 29));
        this.L1.setDuration(400L);
        this.L1.setInterpolator(zz3.e);
        this.L1.start();
        frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
        cn.g3(new gwc((byte) 12, this, z));
    }

    public final void M0(hbc hbcVar) {
        wi0 wi0Var = new wi0();
        wi0Var.a = true;
        yx1 yx1Var = this.t1;
        hbcVar.a.a = yx1Var.getResourceProvider();
        hbcVar.u1 = new vi2(this);
        wi0Var.c = new wd((byte) 24);
        wi0Var.d = new ki2(this, (byte) 5);
        wi0Var.b = new ki2(this, (byte) 6);
        wi0Var.e = true;
        this.P1 = hbcVar;
        yx1Var.showAsSheet(hbcVar, wi0Var);
    }

    @Override // i01
    public final ArrayList O() {
        oi2 oi2Var = new oi2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.A7) {
            e eVar = this.P1;
            if (eVar instanceof hbc) {
                arrayList.addAll(((hbc) eVar).c1());
                return arrayList;
            }
        }
        a52 a52Var = this.Q1;
        if (a52Var != null) {
            arrayList.addAll(a52Var.h());
        }
        int i = 0;
        arrayList.add(new p9c((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, oi2Var, l8c.b5));
        int i2 = l8c.xi;
        View view = this.A1;
        arrayList.add(new p9c(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p9c) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(k8c k8cVar) {
        if (k8cVar == null || k8cVar == l8c.I) {
            return;
        }
        this.a2 = true;
        try {
            j38.e().k(j38.C4, k8cVar, Boolean.FALSE, null, -1);
        } finally {
            this.a2 = false;
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            n9c.X(textView, l8c.j5, this.K0);
            int M = cn.M(24.0f);
            int i = l8c.xi;
            int p = or2.p(l8c.u0(i, this.K0), 76);
            l4a h0 = l8c.h0(M, M, M, M, 0, p, p);
            j9c g = n9c.g(i, 76);
            h8c h8cVar = this.K0;
            textView.setBackground(h0);
            n9c.j(textView, h0, null, g, h8cVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = l8c.j7;
            n9c.X(textView2, i2, this.K0);
            int M2 = cn.M(24.0f);
            int p2 = or2.p(l8c.u0(i2, this.K0), 76);
            l4a h02 = l8c.h0(M2, M2, M2, M2, 0, p2, p2);
            j9c g2 = n9c.g(i2, 76);
            h8c h8cVar2 = this.K0;
            textView2.setBackground(h02);
            n9c.j(textView2, h02, null, g2, h8cVar2);
        }
        int i3 = l8c.d5;
        l4a d0 = l8c.d0(or2.p(l8c.u0(i3, this.K0), 30), 1, -1);
        j9c g3 = n9c.g(i3, 30);
        h8c h8cVar3 = this.K0;
        ImageView imageView = this.k1;
        n9c.R(imageView, d0, null, g3, h8cVar3);
        int u0 = l8c.u0(i3, this.K0);
        ag0 ag0Var = this.l1;
        ag0Var.a(u0);
        ag0Var.b(l8c.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = l8c.xi;
        n9c.R(this.y1, l8c.d0(or2.p(l8c.u0(i4, this.K0), 30), 1, -1), null, n9c.g(i4, 30), this.K0);
        int i5 = l8c.g5;
        h8c h8cVar4 = this.K0;
        TextView textView3 = this.D1;
        n9c.X(textView3, i5, h8cVar4);
        int M3 = cn.M(24.0f);
        int p3 = or2.p(l8c.u0(i4, this.K0), 76);
        n9c.R(textView3, l8c.h0(M3, M3, M3, M3, 0, p3, p3), null, n9c.g(i4, 76), this.K0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, kp] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(boolean z) {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        h64 h64Var;
        yx1 yx1Var = this.t1;
        TLRPC.Chat chat = yx1Var.e;
        byte b = 0;
        if (chat != null && !this.V1 && !this.W1 && this.X1 == null) {
            this.V1 = true;
            yx1Var.getMessagesController().H0().a(yx1Var.a(), new li2(this, b));
        }
        boolean z4 = this.N1;
        pt4 pt4Var = this.w1;
        ag0 ag0Var = this.l1;
        TextView textView = this.n1;
        ?? r10 = this.C1;
        TextView textView2 = this.m1;
        TextView textView3 = this.D1;
        View view = this.A1;
        kp kpVar = this.B1;
        if (!z4) {
            ag0Var.c(z, 1.0f);
            view.setEnabled(false);
            cn.X3(textView3, false, 0.9f, false, z);
            cn.X3(textView2, false, 0.9f, false, z);
            cn.X3(view, false, 1.0f, false, z);
            cn.X3(kpVar, false, 0.9f, false, z);
            cn.X3(r10, false, 0.9f, false, z);
            cn.X3(textView, false, 0.9f, false, z);
            cn.X3(pt4Var, true, 1.0f, true, z);
            return;
        }
        cn.X3(pt4Var, false, 1.0f, true, z);
        if (!F0()) {
            ag0Var.c(z, 1.0f);
            view.setEnabled(false);
            cn.X3(textView3, true, 0.9f, false, z);
            cn.X3(textView2, true, 0.9f, false, z);
            cn.X3(view, false, 1.0f, false, z);
            cn.X3(kpVar, false, 0.9f, false, z);
            cn.X3(r10, false, 0.9f, false, z);
            cn.X3(textView, false, 0.9f, false, z);
            return;
        }
        ag0Var.c(z, 0.0f);
        view.setEnabled(true);
        bj2 bj2Var = this.E1;
        if (bj2Var == null || (h64Var = bj2Var.a) == null || !h64Var.a) {
            kpVar.setText(xo6.M0(2131752171, null));
            if (chat != null && (tL_premium_boostsStatus = this.X1) != null && tL_premium_boostsStatus.level < yx1Var.getMessagesController().r4.u2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                pr2 pr2Var = this.U1;
                if (pr2Var == null) {
                    pr2Var = new pr2(R.drawable.mini_switch_lock, 0);
                    this.U1 = pr2Var;
                    pr2Var.n = 1;
                }
                spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xo6.G(yx1Var.getMessagesController().r4.u2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || kpVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.Z1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Z1 = null;
                }
                if (z3) {
                    this.Y1 = z2 ? 1.0f : 0.0f;
                    kpVar.setTranslationY((-cn.M(7.0f)) * this.Y1);
                } else {
                    float f = this.Y1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.Z1 = ofFloat;
                    ofFloat.addUpdateListener(new cv1(this, (byte) 14));
                    this.Z1.addListener(new a8((byte) 19, (Object) this, z2));
                    this.Z1.start();
                }
                cn.X3(textView3, false, 0.9f, false, z);
                cn.X3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                cn.X3(view, z5, 1.0f, false, z);
                cn.X3(kpVar, z5, 0.9f, false, z);
                cn.W3(r10, z2, 0.9f, false, 0.7f, z, null);
                cn.X3(textView, z5, 0.9f, false, z);
            }
        } else {
            kpVar.setText(xo6.M0(2131752138, null));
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
        cn.X3(textView3, false, 0.9f, false, z);
        cn.X3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        cn.X3(view, z52, 1.0f, false, z);
        cn.X3(kpVar, z52, 0.9f, false, z);
        cn.W3(r10, z2, 0.9f, false, 0.7f, z, null);
        cn.X3(textView, z52, 0.9f, false, z);
    }

    @Override // i01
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

    @Override // i01
    public final void a0(float f) {
        xs5 xs5Var = this.M1;
        if (xs5Var != null) {
            xs5Var.a();
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            j38.f(this.a).d(new ki2(this, (byte) 0));
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        f6b f6bVar;
        j38.e().n(this, j38.r4);
        super.dismiss();
        yx1 yx1Var = this.t1;
        yx1Var.getClass();
        boolean z = this.G1;
        boolean z2 = this.s1;
        nbc B0 = (z || this.F1 == z2) ? null : B0();
        if (!this.G1) {
            wx1 wx1Var = this.q1;
            TLRPC.WallPaper wallPaper = wx1Var.g;
            if (wallPaper == null) {
                wallPaper = this.o1;
            }
            wx1Var.s(this.r1, wallPaper, B0 == null, Boolean.valueOf(z2), false);
        }
        if (this.F1 != z2) {
            k8c z0 = l8c.I.o() == z2 ? l8c.I : z0(z2);
            if (this.b2) {
                O0(z0);
            } else {
                l8c.q(z0, false, z2);
            }
            if ((yx1Var.getFragmentView() instanceof i6b) && (f6bVar = ((i6b) yx1Var.getFragmentView()).P) != null) {
                f6bVar.invalidate();
            }
        }
        this.b2 = false;
        N0(B0);
    }

    @Override // i01
    public final void l0() {
        int u0;
        super.l0();
        D0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.H0 != -1 || this.I0 == (u0 = l8c.u0(l8c.c5, this.K0))) {
                return;
            }
            this.I0 = u0;
            cn.s3(this, u0, false, null);
            cn.m3(this, ((double) cn.B(u0)) > 0.721d);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        C0();
    }

    @Override // i01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        oj2 e = oj2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        j38.e().b(this, j38.r4);
        this.G1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            G0();
        } else {
            H0(e.d(7));
        }
        if (this.t1.j() == null || yxa.a1 <= 0 || this.t1.j().self) {
            return;
        }
        yxa.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", yxa.a1).apply();
        xs5 xs5Var = new xs5(9, this.t1.getResourceProvider(), getContext(), false);
        this.M1 = xs5Var;
        xs5Var.setVisibility(4);
        this.M1.setShowingDuration(5000L);
        this.M1.setBottomOffset(-cn.M(8.0f));
        boolean z = this.F1;
        xs5 xs5Var2 = this.M1;
        if (z) {
            xs5Var2.setText(cn.W2(xo6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
        } else {
            xs5Var2.setText(cn.W2(xo6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
        }
        cn.h3(new ki2(this, b), 1500L);
        this.c.addView(this.M1, mgf.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // i01
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.c5));
    }
}
