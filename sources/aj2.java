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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aj2 extends h01 implements r28 {
    public static final /* synthetic */ int e2 = 0;
    public final View A1;
    public final kp B1;
    public final kp C1;
    public final TextView D1;
    public zi2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public eac J1;
    public float K1;
    public ValueAnimator L1;
    public ts5 M1;
    public boolean N1;
    public f64 O1;
    public e P1;
    public y42 Q1;
    public xfa R1;
    public kp S1;
    public boolean T1;
    public nr2 U1;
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
    public final yi2 p1;
    public final ux1 q1;
    public final f64 r1;
    public final boolean s1;
    public final wx1 t1;
    public final un9 u1;
    public final bi6 v1;
    public final nt4 w1;
    public final vi9 x1;
    public final fl1 y1;
    public final ui2 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj2(wx1 wx1Var, ux1 ux1Var) {
        super(1, (z6c) ux1Var, (Context) wx1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = wx1Var;
        this.q1 = ux1Var;
        this.r1 = ux1Var.f;
        this.o1 = ux1Var.g;
        this.s1 = d7c.I.o();
        yi2 yi2Var = new yi2(this.a, wx1Var.a(), ux1Var, 0);
        this.p1 = yi2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = d7c.c5;
            this.I0 = d7c.u0(i, this.K0);
            cn.s3(this, d7c.u0(i, this.K0), false, null);
            cn.m3(this, ((double) cn.B(this.I0)) > 0.721d);
        } else {
            H(d7c.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(uo6.M0(2131745207, null));
        pl4.w(textView, d7c.d5, this.K0, 1, 20.0f);
        textView.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = cn.M(10.0f);
        imageView.setPadding(M, M, M, M);
        ag0 ag0Var = new ag0(false);
        this.l1 = ag0Var;
        imageView.setImageDrawable(ag0Var);
        imageView.setOnClickListener(new ki2(this, b));
        frameLayout.addView(imageView, eff.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, eff.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = d7c.xi;
        int u0 = d7c.u0(i2, this.K0);
        int M2 = cn.M(28.0f);
        vi9 vi9Var = new vi9(R.raw.sun_outline, M2, M2, false, null);
        this.x1 = vi9Var;
        this.F1 = !d7c.I.o();
        K0(d7c.I.o(), false);
        vi9Var.F(true);
        vi9Var.h = true;
        this.c2 = u0;
        vi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        fl1 fl1Var = new fl1((byte) 1, getContext(), this);
        this.y1 = fl1Var;
        fl1Var.setAnimation(vi9Var);
        fl1Var.setScaleType(ImageView.ScaleType.CENTER);
        fl1Var.setOnClickListener(new ki2(this, (byte) 2));
        frameLayout.addView(fl1Var, eff.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new ui2(getContext());
        un9 un9Var = new un9(getContext(), null);
        this.u1 = un9Var;
        un9Var.setAdapter(yi2Var);
        un9Var.setDrawSelection(false);
        un9Var.setClipChildren(false);
        un9Var.setClipToPadding(false);
        un9Var.setHasFixedSize(true);
        un9Var.setItemAnimator(null);
        un9Var.setNestedScrollingEnabled(false);
        getContext();
        bi6 bi6Var = new bi6(0, false);
        this.v1 = bi6Var;
        un9Var.setLayoutManager(bi6Var);
        un9Var.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        un9Var.setOnItemClickListener(new t(this, (byte) 13));
        un9Var.setOnScrollListener(new x(this, (byte) 28));
        nt4 nt4Var = new nt4(getContext(), this.K0);
        this.w1 = nt4Var;
        nt4Var.setViewType(14);
        nt4Var.setVisibility(0);
        frameLayout.addView(nt4Var, eff.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(un9Var, eff.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = cn.M(24.0f);
        int u02 = d7c.u0(i2, this.K0);
        int i3 = d7c.zi;
        int u03 = d7c.u0(i3, this.K0);
        Drawable h0 = d7c.h0(M3, M3, M3, M3, u02, u03, u03);
        b8c M4 = f8c.M(i2);
        b8c M5 = f8c.M(i3);
        z6c z6cVar = this.K0;
        view.setBackground(h0);
        f8c.j(view, h0, M4, M5, z6cVar);
        view.setOnClickListener(new ki2(this, (byte) 3));
        frameLayout.addView(view, eff.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(uo6.M0(2131752061, null));
        } else {
            textView2.setText(uo6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, eff.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        kp kpVar = new kp(getContext(), true, true, true);
        this.B1 = kpVar;
        kpVar.getDrawable().q(true);
        kpVar.n = false;
        kpVar.setGravity(17);
        int i4 = d7c.Bi;
        f8c.U(kpVar, i4, this.K0);
        kpVar.setTextSize(cn.M(15.0f));
        kpVar.setTypeface(cn.o());
        frameLayout.addView(kpVar, eff.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        kp kpVar2 = new kp(getContext(), true, true, true);
        this.C1 = kpVar2;
        kpVar2.getDrawable().q(true);
        kpVar2.n = false;
        kpVar2.setGravity(17);
        f8c.U(kpVar2, i4, this.K0);
        kpVar2.setTextSize(cn.M(12.0f));
        kpVar2.setAlpha(0.0f);
        kpVar2.setTranslationY(cn.M(11.0f));
        frameLayout.addView(kpVar2, eff.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(uo6.M0(2131745646, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new te1((Object) this, (Object) wx1Var, (byte) 20));
            frameLayout.addView(textView3, eff.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (wx1Var.j() != null) {
                str = lvc.k(wx1Var.j(), true);
            } else {
                TLRPC.Chat chat = wx1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(uo6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, eff.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(eac eacVar) {
        if (eacVar == null) {
            return;
        }
        float width = eacVar.getWidth() / 2.0f;
        float width2 = eacVar.getWidth();
        float height = eacVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(eacVar, eac.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(xz3.e);
        ofFloat.addListener(new xi2((Object) eacVar, (byte) 0));
        ofFloat.start();
    }

    public static c7c z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (d7c.Q0(string) != null && !d7c.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (d7c.Q0(string2) != null && d7c.Q0(string2).o()) {
            str2 = string2;
        }
        return z ? d7c.Q0(str2) : d7c.Q0(str);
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
        wx1 wx1Var = this.t1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < wx1Var.getMessagesController().r4.u2.f()) {
            wx1Var.getMessagesController().I0().b(wx1Var.a(), this.X1, new ji2(this, b));
            return;
        }
        f64 f64Var = this.E1.a;
        u51 u51Var = null;
        if (f64Var != this.O1) {
            TLRPC.ChatTheme chatTheme = !f64Var.a ? f64Var.d : null;
            if (f64Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) mj2.e(f64Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) f64Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    TL_stars.TL_starGiftUnique h = f64Var.h();
                    if (j == 0 && h != null && !z) {
                        el.k0(getContext(), this.K0, this.a, h, j, new ii2(this, b));
                        return;
                    }
                    mj2.e(this.a).a(wx1Var.a(), false, false);
                    mj2.e(this.a).q(wx1Var.a(), k8c.c(chatTheme), chatTheme, true);
                    TLRPC.WallPaper wallPaper = !F0() ? null : this.q1.g;
                    boolean z4 = this.F1;
                    boolean z5 = this.s1;
                    eac B0 = z4 == z5 ? B0() : null;
                    z2 = f64Var.a;
                    ux1 ux1Var = this.q1;
                    if (z2) {
                        c = 0;
                        ux1Var.s(f64Var, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                    } else {
                        c = 0;
                        ux1Var.s(null, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                    }
                    N0(B0);
                    this.G1 = true;
                    j2 = wx1Var.j();
                    if (j2 != null && !j2.self) {
                        z3 = f64Var.a;
                        dmb dmbVar = new dmb(getContext(), null, 1, -1, f64Var.e(), wx1Var.getResourceProvider());
                        dmbVar.c.setVisibility(8);
                        String str = j2.first_name;
                        TextView textView = dmbVar.b;
                        if (z3) {
                            Object[] objArr = new Object[1];
                            objArr[c] = str;
                            hd9.q("ThemeAlsoAppliedForHint", null, 2131743638, objArr, textView);
                        } else {
                            Object[] objArr2 = new Object[1];
                            objArr2[c] = str;
                            hd9.q("ThemeAlsoDisabledForHint", null, 2131743637, objArr2, textView);
                        }
                        textView.setTypeface(null);
                        u51Var = u51.g(wx1Var, dmbVar, 2750);
                    }
                }
            }
            j = 0;
            TL_stars.TL_starGiftUnique h2 = f64Var.h();
            if (j == 0) {
            }
            mj2.e(this.a).a(wx1Var.a(), false, false);
            mj2.e(this.a).q(wx1Var.a(), k8c.c(chatTheme), chatTheme, true);
            if (!F0()) {
            }
            boolean z42 = this.F1;
            boolean z52 = this.s1;
            if (z42 == z52) {
            }
            z2 = f64Var.a;
            ux1 ux1Var2 = this.q1;
            if (z2) {
            }
            N0(B0);
            this.G1 = true;
            j2 = wx1Var.j();
            if (j2 != null) {
                z3 = f64Var.a;
                dmb dmbVar2 = new dmb(getContext(), null, 1, -1, f64Var.e(), wx1Var.getResourceProvider());
                dmbVar2.c.setVisibility(8);
                String str2 = j2.first_name;
                TextView textView2 = dmbVar2.b;
                if (z3) {
                }
                textView2.setTypeface(null);
                u51Var = u51.g(wx1Var, dmbVar2, 2750);
            }
        }
        dismiss();
        if (u51Var != null) {
            u51Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eac B0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        wx1 wx1Var = this.t1;
        Activity parentActivity = wx1Var != null ? wx1Var.getParentActivity() : null;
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
                    rk4.g(th, true);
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
        eac eacVar = new eac(parentActivity);
        eacVar.setScaleType(ImageView.ScaleType.MATRIX);
        eacVar.setImageBitmap(bitmap2);
        eacVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        eacVar.setRadius(0.0f);
        frameLayout.addView(eacVar, new FrameLayout.LayoutParams(-1, -1));
        return eacVar;
    }

    public final void C0() {
        if (!F0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = uo6.M0(2131752119, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131752120, null);
        alertDialog$Builder.j(uo6.M0(2131752122, null), new we(this) { // from class: li2
            public final /* synthetic */ aj2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b2 = b;
                aj2 aj2Var = this.b;
                switch (b2) {
                    case 0:
                        aj2Var.A0(false);
                        break;
                    default:
                        aj2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(uo6.M0(2131752121, null), new we(this) { // from class: li2
            public final /* synthetic */ aj2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i) {
                byte b22 = b2;
                aj2 aj2Var = this.b;
                switch (b22) {
                    case 0:
                        aj2Var.A0(false);
                        break;
                    default:
                        aj2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void D0() {
        try {
            int u0 = d7c.u0(d7c.xi, this.K0);
            vi9 vi9Var = this.x1;
            if (vi9Var != null && u0 != this.c2) {
                this.c2 = u0;
                vi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            ag0 ag0Var = this.l1;
            if (ag0Var != null) {
                int i = d7c.d5;
                ag0Var.a(d7c.u0(i, this.K0));
                ag0Var.b(d7c.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = d7c.u0(d7c.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                o0(u02);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void E0() {
        if (this.L || this.G1) {
            return;
        }
        d7c.b = false;
        TLRPC.WallPaper wallPaper = F0() ? null : this.q1.g;
        f64 f64Var = this.E1.a;
        boolean z = f64Var.a;
        boolean z2 = this.F1;
        ux1 ux1Var = this.q1;
        if (z) {
            ux1Var.s(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            ux1Var.s(f64Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        y42 y42Var = this.Q1;
        if (y42Var != null) {
            w52 w52Var = y42Var.A1;
            if (w52Var != null) {
                boolean z3 = this.F1;
                h11 h11Var = w52Var.P;
                ((ArrayList) h11Var.e).clear();
                WallpapersListActivity.I0((ArrayList) h11Var.e, z3);
                h11Var.f();
            }
            this.Q1.N();
        }
        yi2 yi2Var = this.p1;
        if (yi2Var == null || yi2Var.d == null) {
            return;
        }
        for (int i = 0; i < yi2Var.d.size(); i++) {
            ((zi2) yi2Var.d.get(i)).c = this.F1 ? 1 : 0;
        }
        yi2Var.f();
    }

    public final boolean F0() {
        if (this.E1 == null) {
            return false;
        }
        f64 f64Var = this.O1;
        k8c k8cVar = f64Var != null ? f64Var.c : null;
        if (k8cVar == null) {
            k8cVar = k8c.d("❌");
        }
        f64 f64Var2 = this.E1.a;
        k8c k8cVar2 = f64Var2 != null ? f64Var2.c : null;
        if (k8cVar2 == null) {
            k8cVar2 = k8c.d("❌");
        }
        return !k8c.a(k8cVar, k8cVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (this.T1) {
            return;
        }
        mj2 e = mj2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.T1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new vi2(this, e), false);
                return;
            }
            wi2 wi2Var = new wi2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            lj2 lj2Var = e.f;
            boolean z = currentTimeMillis - lj2Var.b > 7200000;
            if (((ArrayList) lj2Var.d) == null || !lj2Var.c || z) {
                TLMethod_account_getUniqueGiftChatThemes tLMethod_account_getUniqueGiftChatThemes = new TLMethod_account_getUniqueGiftChatThemes();
                lj2 lj2Var2 = e.f;
                tLMethod_account_getUniqueGiftChatThemes.offset = (String) lj2Var2.e;
                tLMethod_account_getUniqueGiftChatThemes.hash = lj2Var2.a;
                tLMethod_account_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                nv3 nv3Var = mj2.s;
                Objects.requireNonNull(nv3Var);
                connectionsManager.sendRequestTyped(tLMethod_account_getUniqueGiftChatThemes, new bj2(nv3Var, b), new cj2(e, wi2Var, b));
            }
        }
    }

    public final void H0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        zi2 zi2Var = new zi2((f64) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            f64 f64Var = this.q1.f;
            this.O1 = f64Var;
            if (f64Var != null) {
                f64Var.l();
            }
        }
        arrayList2.add(0, zi2Var);
        if (!this.N1) {
            this.E1 = zi2Var;
        }
        f64 f64Var2 = this.O1;
        k8c k8cVar = f64Var2 != null ? f64Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            f64 f64Var3 = (f64) arrayList.get(i);
            zi2 zi2Var2 = new zi2(f64Var3);
            f64Var3.n(this.a);
            zi2Var2.c = this.F1 ? 1 : 0;
            if (k8c.a(f64Var3.c, k8cVar)) {
                arrayList2.add(1, zi2Var2);
                z = true;
            } else {
                arrayList2.add(zi2Var2);
            }
            i++;
            z = z;
        }
        f64 f64Var4 = this.O1;
        if (f64Var4 != null && !z) {
            zi2 zi2Var3 = new zi2(f64Var4);
            f64Var4.n(this.a);
            zi2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, zi2Var3);
        }
        yi2 yi2Var = this.p1;
        yi2Var.d = arrayList2;
        yi2Var.f();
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
        f64 f64Var = this.E1.a;
        boolean z = f64Var.a;
        boolean z2 = this.F1;
        ux1 ux1Var = this.q1;
        if (z) {
            ux1Var.s(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            ux1Var.s(f64Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void J0(boolean z) {
        yi2 yi2Var = this.p1;
        ArrayList arrayList = yi2Var.d;
        f64 f64Var = this.O1;
        bi6 bi6Var = this.v1;
        un9 un9Var = this.u1;
        if (f64Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (k8c.a(((zi2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (zi2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.I1 = i;
                yi2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, yi2Var.d.size() - 1);
                if (z) {
                    un9Var.E0(min);
                } else {
                    bi6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (zi2) arrayList.get(0);
            yi2Var.E(0);
            if (z) {
                un9Var.E0(0);
            } else {
                bi6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        if (this.F1 != z) {
            this.F1 = z;
            cn.q3(this.c, !z);
            fl1 fl1Var = this.y1;
            vi9 vi9Var = this.x1;
            if (z2) {
                vi9Var.L(z ? vi9Var.e[0] : 0);
                if (fl1Var != null) {
                    fl1Var.d();
                    return;
                }
                return;
            }
            int i = z ? vi9Var.e[0] - 1 : 0;
            vi9Var.J(i, false, true);
            vi9Var.L(i);
            if (fl1Var != null) {
                fl1Var.invalidate();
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
        wx1 wx1Var = this.t1;
        FrameLayout frameLayout = (FrameLayout) wx1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = wx1Var.getParentActivity().getWindow();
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
                    fl1 fl1Var = this.y1;
                    if (bitmap == null) {
                        eac.a(bitmap, null, fl1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        fl1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        fl1Var.setAlpha(1.0f);
                    }
                    fl1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (fl1Var.getMeasuredWidth() / 2.0f) + r3[0];
                    float measuredHeight = (fl1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    q02 q02Var = eac.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    eac eacVar = new eac(getContext());
                    eacVar.setScaleType(ImageView.ScaleType.MATRIX);
                    eacVar.setImageBitmap(bitmap);
                    eacVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.x1.getColorFilter();
                    eacVar.n = fl1Var;
                    eacVar.r = colorFilter;
                    eacVar.setRadius(!z ? 0.0f : sqrt);
                    this.J1 = eacVar;
                    eacVar.setOnTouchListener(new v72((byte) 2));
                    this.K1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.L1 = ofFloat;
                    ofFloat.addUpdateListener(new ni2(this, eacVar, sqrt, z));
                    this.L1.addListener(new p01(this, (byte) 29));
                    this.L1.setDuration(400L);
                    this.L1.setInterpolator(xz3.e);
                    this.L1.start();
                    frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
                    cn.g3(new xuc((byte) 12, this, z));
                }
                C0.recycle();
            }
        }
        bitmap = null;
        fl1 fl1Var2 = this.y1;
        if (bitmap == null) {
        }
        fl1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (fl1Var2.getMeasuredWidth() / 2.0f) + r3[0];
        float measuredHeight2 = (fl1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        q02 q02Var2 = eac.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        eac eacVar2 = new eac(getContext());
        eacVar2.setScaleType(ImageView.ScaleType.MATRIX);
        eacVar2.setImageBitmap(bitmap);
        eacVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.x1.getColorFilter();
        eacVar2.n = fl1Var2;
        eacVar2.r = colorFilter2;
        eacVar2.setRadius(!z ? 0.0f : sqrt2);
        this.J1 = eacVar2;
        eacVar2.setOnTouchListener(new v72((byte) 2));
        this.K1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.L1 = ofFloat2;
        ofFloat2.addUpdateListener(new ni2(this, eacVar2, sqrt2, z));
        this.L1.addListener(new p01(this, (byte) 29));
        this.L1.setDuration(400L);
        this.L1.setInterpolator(xz3.e);
        this.L1.start();
        frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
        cn.g3(new xuc((byte) 12, this, z));
    }

    public final void M0(y9c y9cVar) {
        wi0 wi0Var = new wi0();
        wi0Var.a = true;
        wx1 wx1Var = this.t1;
        y9cVar.a.a = wx1Var.getResourceProvider();
        y9cVar.u1 = new ti2(this);
        wi0Var.c = new wd((byte) 24);
        wi0Var.d = new ii2(this, (byte) 5);
        wi0Var.b = new ii2(this, (byte) 6);
        wi0Var.e = true;
        this.P1 = y9cVar;
        wx1Var.showAsSheet(y9cVar, wi0Var);
    }

    @Override // h01
    public final ArrayList O() {
        mi2 mi2Var = new mi2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.A7) {
            e eVar = this.P1;
            if (eVar instanceof y9c) {
                arrayList.addAll(((y9c) eVar).c1());
                return arrayList;
            }
        }
        y42 y42Var = this.Q1;
        if (y42Var != null) {
            arrayList.addAll(y42Var.h());
        }
        int i = 0;
        arrayList.add(new h8c((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, mi2Var, d7c.b5));
        int i2 = d7c.xi;
        View view = this.A1;
        arrayList.add(new h8c(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((h8c) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(c7c c7cVar) {
        if (c7cVar == null || c7cVar == d7c.I) {
            return;
        }
        this.a2 = true;
        try {
            v28.e().k(v28.C4, c7cVar, Boolean.FALSE, null, -1);
        } finally {
            this.a2 = false;
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            f8c.X(textView, d7c.j5, this.K0);
            int M = cn.M(24.0f);
            int i = d7c.xi;
            int p = mr2.p(d7c.u0(i, this.K0), 76);
            k3a h0 = d7c.h0(M, M, M, M, 0, p, p);
            b8c g = f8c.g(i, 76);
            z6c z6cVar = this.K0;
            textView.setBackground(h0);
            f8c.j(textView, h0, null, g, z6cVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = d7c.j7;
            f8c.X(textView2, i2, this.K0);
            int M2 = cn.M(24.0f);
            int p2 = mr2.p(d7c.u0(i2, this.K0), 76);
            k3a h02 = d7c.h0(M2, M2, M2, M2, 0, p2, p2);
            b8c g2 = f8c.g(i2, 76);
            z6c z6cVar2 = this.K0;
            textView2.setBackground(h02);
            f8c.j(textView2, h02, null, g2, z6cVar2);
        }
        int i3 = d7c.d5;
        k3a d0 = d7c.d0(mr2.p(d7c.u0(i3, this.K0), 30), 1, -1);
        b8c g3 = f8c.g(i3, 30);
        z6c z6cVar3 = this.K0;
        ImageView imageView = this.k1;
        f8c.R(imageView, d0, null, g3, z6cVar3);
        int u0 = d7c.u0(i3, this.K0);
        ag0 ag0Var = this.l1;
        ag0Var.a(u0);
        ag0Var.b(d7c.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = d7c.xi;
        f8c.R(this.y1, d7c.d0(mr2.p(d7c.u0(i4, this.K0), 30), 1, -1), null, f8c.g(i4, 30), this.K0);
        int i5 = d7c.g5;
        z6c z6cVar4 = this.K0;
        TextView textView3 = this.D1;
        f8c.X(textView3, i5, z6cVar4);
        int M3 = cn.M(24.0f);
        int p3 = mr2.p(d7c.u0(i4, this.K0), 76);
        f8c.R(textView3, d7c.h0(M3, M3, M3, M3, 0, p3, p3), null, f8c.g(i4, 76), this.K0);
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
        f64 f64Var;
        wx1 wx1Var = this.t1;
        TLRPC.Chat chat = wx1Var.e;
        byte b = 0;
        if (chat != null && !this.V1 && !this.W1 && this.X1 == null) {
            this.V1 = true;
            wx1Var.getMessagesController().I0().a(wx1Var.a(), new ji2(this, b));
        }
        boolean z4 = this.N1;
        nt4 nt4Var = this.w1;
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
            cn.X3(nt4Var, true, 1.0f, true, z);
            return;
        }
        cn.X3(nt4Var, false, 1.0f, true, z);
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
        zi2 zi2Var = this.E1;
        if (zi2Var == null || (f64Var = zi2Var.a) == null || !f64Var.a) {
            kpVar.setText(uo6.M0(2131752171, null));
            if (chat != null && (tL_premium_boostsStatus = this.X1) != null && tL_premium_boostsStatus.level < wx1Var.getMessagesController().r4.u2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                nr2 nr2Var = this.U1;
                if (nr2Var == null) {
                    nr2Var = new nr2(R.drawable.mini_switch_lock, 0);
                    this.U1 = nr2Var;
                    nr2Var.n = 1;
                }
                spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.G(wx1Var.getMessagesController().r4.u2.f(), "ReactionLevelRequiredBtn", new Object[0]));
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
                    ofFloat.addUpdateListener(new av1(this, (byte) 14));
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
            kpVar.setText(uo6.M0(2131752138, null));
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

    @Override // h01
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

    @Override // h01
    public final void a0(float f) {
        ts5 ts5Var = this.M1;
        if (ts5Var != null) {
            ts5Var.a();
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            v28.f(this.a).d(new ii2(this, (byte) 0));
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        g5b g5bVar;
        v28.e().n(this, v28.r4);
        super.dismiss();
        wx1 wx1Var = this.t1;
        wx1Var.getClass();
        boolean z = this.G1;
        boolean z2 = this.s1;
        eac B0 = (z || this.F1 == z2) ? null : B0();
        if (!this.G1) {
            ux1 ux1Var = this.q1;
            TLRPC.WallPaper wallPaper = ux1Var.g;
            if (wallPaper == null) {
                wallPaper = this.o1;
            }
            ux1Var.s(this.r1, wallPaper, B0 == null, Boolean.valueOf(z2), false);
        }
        if (this.F1 != z2) {
            c7c z0 = d7c.I.o() == z2 ? d7c.I : z0(z2);
            if (this.b2) {
                O0(z0);
            } else {
                d7c.q(z0, false, z2);
            }
            if ((wx1Var.getFragmentView() instanceof j5b) && (g5bVar = ((j5b) wx1Var.getFragmentView()).P) != null) {
                g5bVar.invalidate();
            }
        }
        this.b2 = false;
        N0(B0);
    }

    @Override // h01
    public final void l0() {
        int u0;
        super.l0();
        D0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.H0 != -1 || this.I0 == (u0 = d7c.u0(d7c.c5, this.K0))) {
                return;
            }
            this.I0 = u0;
            cn.s3(this, u0, false, null);
            cn.m3(this, ((double) cn.B(u0)) > 0.721d);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        C0();
    }

    @Override // h01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        mj2 e = mj2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        v28.e().b(this, v28.r4);
        this.G1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            G0();
        } else {
            H0(e.d(7));
        }
        if (this.t1.j() == null || xwa.a1 <= 0 || this.t1.j().self) {
            return;
        }
        xwa.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", xwa.a1).apply();
        ts5 ts5Var = new ts5(9, this.t1.getResourceProvider(), getContext(), false);
        this.M1 = ts5Var;
        ts5Var.setVisibility(4);
        this.M1.setShowingDuration(5000L);
        this.M1.setBottomOffset(-cn.M(8.0f));
        boolean z = this.F1;
        ts5 ts5Var2 = this.M1;
        if (z) {
            ts5Var2.setText(cn.W2(uo6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
        } else {
            ts5Var2.setText(cn.W2(uo6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
        }
        cn.h3(new ii2(this, b), 1500L);
        this.c.addView(this.M1, eff.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // h01
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.c5));
    }
}
