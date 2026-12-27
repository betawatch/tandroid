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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ti2 extends d01 implements a38 {
    public static final /* synthetic */ int e2 = 0;
    public final View A1;
    public final ip B1;
    public final ip C1;
    public final TextView D1;
    public si2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public pud J1;
    public float K1;
    public ValueAnimator L1;
    public os5 M1;
    public boolean N1;
    public b64 O1;
    public e P1;
    public t42 Q1;
    public pga R1;
    public ip S1;
    public boolean T1;
    public hr2 U1;
    public boolean V1;
    public boolean W1;
    public opc X1;
    public float Y1;
    public ValueAnimator Z1;
    public boolean a2;
    public boolean b2;
    public int c2;
    public int d2;
    public final ImageView k1;
    public final yf0 l1;
    public final TextView m1;
    public final TextView n1;
    public TLRPC.WallPaper o1;
    public final ri2 p1;
    public final px1 q1;
    public final b64 r1;
    public final boolean s1;
    public final rx1 t1;
    public final oo9 u1;
    public final xh6 v1;
    public final it4 w1;
    public final qj9 x1;
    public final bl1 y1;
    public final ni2 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti2(rx1 rx1Var, px1 px1Var) {
        super(1, (krd) px1Var, (Context) rx1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = rx1Var;
        this.q1 = px1Var;
        this.r1 = px1Var.f;
        this.o1 = px1Var.g;
        this.s1 = ord.I.o();
        ri2 ri2Var = new ri2(this.a, rx1Var.a(), px1Var, 0);
        this.p1 = ri2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = ord.c5;
            this.I0 = ord.u0(i, this.K0);
            an.t3(this, ord.u0(i, this.K0), false, null);
            an.n3(this, ((double) an.B(this.I0)) > 0.721d);
        } else {
            G(ord.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(qo6.M0(2131745207, null));
        kl4.w(textView, ord.d5, this.K0, 1, 20.0f);
        textView.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = an.M(10.0f);
        imageView.setPadding(M, M, M, M);
        yf0 yf0Var = new yf0(false);
        this.l1 = yf0Var;
        imageView.setImageDrawable(yf0Var);
        imageView.setOnClickListener(new di2(this, b));
        frameLayout.addView(imageView, tzg.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = ord.xi;
        int u0 = ord.u0(i2, this.K0);
        int M2 = an.M(28.0f);
        qj9 qj9Var = new qj9(R.raw.sun_outline, M2, M2, false, null);
        this.x1 = qj9Var;
        this.F1 = !ord.I.o();
        K0(ord.I.o(), false);
        qj9Var.F(true);
        qj9Var.h = true;
        this.c2 = u0;
        qj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        bl1 bl1Var = new bl1((byte) 1, getContext(), this);
        this.y1 = bl1Var;
        bl1Var.setAnimation(qj9Var);
        bl1Var.setScaleType(ImageView.ScaleType.CENTER);
        bl1Var.setOnClickListener(new di2(this, (byte) 2));
        frameLayout.addView(bl1Var, tzg.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new ni2(getContext());
        oo9 oo9Var = new oo9(getContext(), null);
        this.u1 = oo9Var;
        oo9Var.setAdapter(ri2Var);
        oo9Var.setDrawSelection(false);
        oo9Var.setClipChildren(false);
        oo9Var.setClipToPadding(false);
        oo9Var.setHasFixedSize(true);
        oo9Var.setItemAnimator(null);
        oo9Var.setNestedScrollingEnabled(false);
        getContext();
        xh6 xh6Var = new xh6(0, false);
        this.v1 = xh6Var;
        oo9Var.setLayoutManager(xh6Var);
        oo9Var.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        oo9Var.setOnItemClickListener(new t(this, (byte) 13));
        oo9Var.setOnScrollListener(new x(this, (byte) 28));
        it4 it4Var = new it4(getContext(), this.K0);
        this.w1 = it4Var;
        it4Var.setViewType(14);
        it4Var.setVisibility(0);
        frameLayout.addView(it4Var, tzg.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(oo9Var, tzg.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = an.M(24.0f);
        int u02 = ord.u0(i2, this.K0);
        int i3 = ord.zi;
        int u03 = ord.u0(i3, this.K0);
        Drawable h0 = ord.h0(M3, M3, M3, M3, u02, u03, u03);
        msd M4 = qsd.M(i2);
        msd M5 = qsd.M(i3);
        krd krdVar = this.K0;
        view.setBackground(h0);
        qsd.j(view, h0, M4, M5, krdVar);
        view.setOnClickListener(new di2(this, (byte) 3));
        frameLayout.addView(view, tzg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(qo6.M0(2131752061, null));
        } else {
            textView2.setText(qo6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, tzg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ip ipVar = new ip(getContext(), true, true, true);
        this.B1 = ipVar;
        ipVar.getDrawable().q(true);
        ipVar.n = false;
        ipVar.setGravity(17);
        int i4 = ord.Bi;
        qsd.U(ipVar, i4, this.K0);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTypeface(an.o());
        frameLayout.addView(ipVar, tzg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ip ipVar2 = new ip(getContext(), true, true, true);
        this.C1 = ipVar2;
        ipVar2.getDrawable().q(true);
        ipVar2.n = false;
        ipVar2.setGravity(17);
        qsd.U(ipVar2, i4, this.K0);
        ipVar2.setTextSize(an.M(12.0f));
        ipVar2.setAlpha(0.0f);
        ipVar2.setTranslationY(an.M(11.0f));
        frameLayout.addView(ipVar2, tzg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(qo6.M0(2131745646, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new pe1((Object) this, (Object) rx1Var, (byte) 20));
            frameLayout.addView(textView3, tzg.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (rx1Var.j() != null) {
                str = zfe.k(rx1Var.j(), true);
            } else {
                TLRPC.Chat chat = rx1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(qo6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, tzg.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(pud pudVar) {
        if (pudVar == null) {
            return;
        }
        float width = pudVar.getWidth() / 2.0f;
        float width2 = pudVar.getWidth();
        float height = pudVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pudVar, pud.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(tz3.e);
        ofFloat.addListener(new qi2((Object) pudVar, (byte) 0));
        ofFloat.start();
    }

    public static nrd z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (ord.Q0(string) != null && !ord.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (ord.Q0(string2) != null && ord.Q0(string2).o()) {
            str2 = string2;
        }
        return z ? ord.Q0(str2) : ord.Q0(str);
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
        opc opcVar = this.X1;
        byte b = 1;
        rx1 rx1Var = this.t1;
        if (opcVar != null && opcVar.level < rx1Var.getMessagesController().r4.w2.f()) {
            rx1Var.getMessagesController().I0().b(rx1Var.a(), this.X1, new ci2(this, b));
            return;
        }
        b64 b64Var = this.E1.a;
        q51 q51Var = null;
        if (b64Var != this.O1) {
            TLRPC.ChatTheme chatTheme = !b64Var.a ? b64Var.d : null;
            if (b64Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) fj2.e(b64Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) b64Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    TL_stars.TL_starGiftUnique h = b64Var.h();
                    if (j == 0 && h != null && !z) {
                        dl.k0(getContext(), this.K0, this.a, h, j, new bi2(this, b));
                        return;
                    }
                    fj2.e(this.a).a(rx1Var.a(), false, false);
                    fj2.e(this.a).q(rx1Var.a(), vsd.c(chatTheme), chatTheme, true);
                    TLRPC.WallPaper wallPaper = !F0() ? null : this.q1.g;
                    boolean z4 = this.F1;
                    boolean z5 = this.s1;
                    pud B0 = z4 == z5 ? B0() : null;
                    z2 = b64Var.a;
                    px1 px1Var = this.q1;
                    if (z2) {
                        c = 0;
                        px1Var.s(b64Var, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                    } else {
                        c = 0;
                        px1Var.s(null, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                    }
                    N0(B0);
                    this.G1 = true;
                    j2 = rx1Var.j();
                    if (j2 != null && !j2.self) {
                        z3 = b64Var.a;
                        vmb vmbVar = new vmb(getContext(), null, 1, -1, b64Var.e(), rx1Var.getResourceProvider());
                        vmbVar.c.setVisibility(8);
                        String str = j2.first_name;
                        TextView textView = vmbVar.b;
                        if (z3) {
                            Object[] objArr = new Object[1];
                            objArr[c] = str;
                            de9.q("ThemeAlsoAppliedForHint", null, 2131743638, objArr, textView);
                        } else {
                            Object[] objArr2 = new Object[1];
                            objArr2[c] = str;
                            de9.q("ThemeAlsoDisabledForHint", null, 2131743637, objArr2, textView);
                        }
                        textView.setTypeface(null);
                        q51Var = q51.g(rx1Var, vmbVar, 2750);
                    }
                }
            }
            j = 0;
            TL_stars.TL_starGiftUnique h2 = b64Var.h();
            if (j == 0) {
            }
            fj2.e(this.a).a(rx1Var.a(), false, false);
            fj2.e(this.a).q(rx1Var.a(), vsd.c(chatTheme), chatTheme, true);
            if (!F0()) {
            }
            boolean z42 = this.F1;
            boolean z52 = this.s1;
            if (z42 == z52) {
            }
            z2 = b64Var.a;
            px1 px1Var2 = this.q1;
            if (z2) {
            }
            N0(B0);
            this.G1 = true;
            j2 = rx1Var.j();
            if (j2 != null) {
                z3 = b64Var.a;
                vmb vmbVar2 = new vmb(getContext(), null, 1, -1, b64Var.e(), rx1Var.getResourceProvider());
                vmbVar2.c.setVisibility(8);
                String str2 = j2.first_name;
                TextView textView2 = vmbVar2.b;
                if (z3) {
                }
                textView2.setTypeface(null);
                q51Var = q51.g(rx1Var, vmbVar2, 2750);
            }
        }
        dismiss();
        if (q51Var != null) {
            q51Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pud B0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        rx1 rx1Var = this.t1;
        Activity parentActivity = rx1Var != null ? rx1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? an.C0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = an.M3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    mk4.g(th, true);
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
        pud pudVar = new pud(parentActivity);
        pudVar.setScaleType(ImageView.ScaleType.MATRIX);
        pudVar.setImageBitmap(bitmap2);
        pudVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        pudVar.setRadius(0.0f);
        frameLayout.addView(pudVar, new FrameLayout.LayoutParams(-1, -1));
        return pudVar;
    }

    public final void C0() {
        if (!F0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = qo6.M0(2131752119, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131752120, null);
        alertDialog$Builder.j(qo6.M0(2131752122, null), new ve(this) { // from class: ei2
            public final /* synthetic */ ti2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i) {
                byte b2 = b;
                ti2 ti2Var = this.b;
                switch (b2) {
                    case 0:
                        ti2Var.A0(false);
                        break;
                    default:
                        ti2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(qo6.M0(2131752121, null), new ve(this) { // from class: ei2
            public final /* synthetic */ ti2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i) {
                byte b22 = b2;
                ti2 ti2Var = this.b;
                switch (b22) {
                    case 0:
                        ti2Var.A0(false);
                        break;
                    default:
                        ti2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void D0() {
        try {
            int u0 = ord.u0(ord.xi, this.K0);
            qj9 qj9Var = this.x1;
            if (qj9Var != null && u0 != this.c2) {
                this.c2 = u0;
                qj9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            yf0 yf0Var = this.l1;
            if (yf0Var != null) {
                int i = ord.d5;
                yf0Var.a(ord.u0(i, this.K0));
                yf0Var.b(ord.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = ord.u0(ord.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void E0() {
        if (this.L || this.G1) {
            return;
        }
        ord.b = false;
        TLRPC.WallPaper wallPaper = F0() ? null : this.q1.g;
        b64 b64Var = this.E1.a;
        boolean z = b64Var.a;
        boolean z2 = this.F1;
        px1 px1Var = this.q1;
        if (z) {
            px1Var.s(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            px1Var.s(b64Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        t42 t42Var = this.Q1;
        if (t42Var != null) {
            r52 r52Var = t42Var.A1;
            if (r52Var != null) {
                boolean z3 = this.F1;
                c11 c11Var = r52Var.P;
                ((ArrayList) c11Var.e).clear();
                WallpapersListActivity.I0((ArrayList) c11Var.e, z3);
                c11Var.f();
            }
            this.Q1.M();
        }
        ri2 ri2Var = this.p1;
        if (ri2Var == null || ri2Var.d == null) {
            return;
        }
        for (int i = 0; i < ri2Var.d.size(); i++) {
            ((si2) ri2Var.d.get(i)).c = this.F1 ? 1 : 0;
        }
        ri2Var.f();
    }

    public final boolean F0() {
        if (this.E1 == null) {
            return false;
        }
        b64 b64Var = this.O1;
        vsd vsdVar = b64Var != null ? b64Var.c : null;
        if (vsdVar == null) {
            vsdVar = vsd.d("❌");
        }
        b64 b64Var2 = this.E1.a;
        vsd vsdVar2 = b64Var2 != null ? b64Var2.c : null;
        if (vsdVar2 == null) {
            vsdVar2 = vsd.d("❌");
        }
        return !vsd.a(vsdVar, vsdVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (this.T1) {
            return;
        }
        fj2 e = fj2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.T1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new oi2(this, e), false);
                return;
            }
            pi2 pi2Var = new pi2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            ej2 ej2Var = e.f;
            boolean z = currentTimeMillis - ej2Var.b > 7200000;
            if (((ArrayList) ej2Var.d) == null || !ej2Var.c || z) {
                atc atcVar = new atc();
                ej2 ej2Var2 = e.f;
                atcVar.offset = (String) ej2Var2.e;
                atcVar.hash = ej2Var2.a;
                atcVar.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                jv3 jv3Var = fj2.s;
                Objects.requireNonNull(jv3Var);
                connectionsManager.sendRequestTyped(atcVar, new ui2(jv3Var, b), new vi2(e, pi2Var, b));
            }
        }
    }

    public final void H0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        si2 si2Var = new si2((b64) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            b64 b64Var = this.q1.f;
            this.O1 = b64Var;
            if (b64Var != null) {
                b64Var.l();
            }
        }
        arrayList2.add(0, si2Var);
        if (!this.N1) {
            this.E1 = si2Var;
        }
        b64 b64Var2 = this.O1;
        vsd vsdVar = b64Var2 != null ? b64Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            b64 b64Var3 = (b64) arrayList.get(i);
            si2 si2Var2 = new si2(b64Var3);
            b64Var3.n(this.a);
            si2Var2.c = this.F1 ? 1 : 0;
            if (vsd.a(b64Var3.c, vsdVar)) {
                arrayList2.add(1, si2Var2);
                z = true;
            } else {
                arrayList2.add(si2Var2);
            }
            i++;
            z = z;
        }
        b64 b64Var4 = this.O1;
        if (b64Var4 != null && !z) {
            si2 si2Var3 = new si2(b64Var4);
            b64Var4.n(this.a);
            si2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, si2Var3);
        }
        ri2 ri2Var = this.p1;
        ri2Var.d = arrayList2;
        ri2Var.f();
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
        b64 b64Var = this.E1.a;
        boolean z = b64Var.a;
        boolean z2 = this.F1;
        px1 px1Var = this.q1;
        if (z) {
            px1Var.s(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            px1Var.s(b64Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void J0(boolean z) {
        ri2 ri2Var = this.p1;
        ArrayList arrayList = ri2Var.d;
        b64 b64Var = this.O1;
        xh6 xh6Var = this.v1;
        oo9 oo9Var = this.u1;
        if (b64Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (vsd.a(((si2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (si2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.I1 = i;
                ri2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, ri2Var.d.size() - 1);
                if (z) {
                    oo9Var.E0(min);
                } else {
                    xh6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (si2) arrayList.get(0);
            ri2Var.E(0);
            if (z) {
                oo9Var.E0(0);
            } else {
                xh6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        if (this.F1 != z) {
            this.F1 = z;
            an.r3(this.c, !z);
            bl1 bl1Var = this.y1;
            qj9 qj9Var = this.x1;
            if (z2) {
                qj9Var.L(z ? qj9Var.e[0] : 0);
                if (bl1Var != null) {
                    bl1Var.d();
                    return;
                }
                return;
            }
            int i = z ? qj9Var.e[0] - 1 : 0;
            qj9Var.J(i, false, true);
            qj9Var.L(i);
            if (bl1Var != null) {
                bl1Var.invalidate();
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
        rx1 rx1Var = this.t1;
        FrameLayout frameLayout = (FrameLayout) rx1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = rx1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap C0 = an.C0(window);
            Bitmap C02 = C0 != null ? an.C0(window2) : null;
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
                    bl1 bl1Var = this.y1;
                    if (bitmap == null) {
                        pud.a(bitmap, null, bl1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        bl1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        bl1Var.setAlpha(1.0f);
                    }
                    bl1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (bl1Var.getMeasuredWidth() / 2.0f) + r3[0];
                    float measuredHeight = (bl1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    l02 l02Var = pud.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    pud pudVar = new pud(getContext());
                    pudVar.setScaleType(ImageView.ScaleType.MATRIX);
                    pudVar.setImageBitmap(bitmap);
                    pudVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.x1.getColorFilter();
                    pudVar.n = bl1Var;
                    pudVar.r = colorFilter;
                    pudVar.setRadius(!z ? 0.0f : sqrt);
                    this.J1 = pudVar;
                    pudVar.setOnTouchListener(new q72((byte) 2));
                    this.K1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.L1 = ofFloat;
                    ofFloat.addUpdateListener(new gi2(this, pudVar, sqrt, z));
                    this.L1.addListener(new k01(this, (byte) 29));
                    this.L1.setDuration(400L);
                    this.L1.setInterpolator(tz3.e);
                    this.L1.start();
                    frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
                    an.h3(new lfe((byte) 12, this, z));
                }
                C0.recycle();
            }
        }
        bitmap = null;
        bl1 bl1Var2 = this.y1;
        if (bitmap == null) {
        }
        bl1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (bl1Var2.getMeasuredWidth() / 2.0f) + r3[0];
        float measuredHeight2 = (bl1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        l02 l02Var2 = pud.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        pud pudVar2 = new pud(getContext());
        pudVar2.setScaleType(ImageView.ScaleType.MATRIX);
        pudVar2.setImageBitmap(bitmap);
        pudVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.x1.getColorFilter();
        pudVar2.n = bl1Var2;
        pudVar2.r = colorFilter2;
        pudVar2.setRadius(!z ? 0.0f : sqrt2);
        this.J1 = pudVar2;
        pudVar2.setOnTouchListener(new q72((byte) 2));
        this.K1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.L1 = ofFloat2;
        ofFloat2.addUpdateListener(new gi2(this, pudVar2, sqrt2, z));
        this.L1.addListener(new k01(this, (byte) 29));
        this.L1.setDuration(400L);
        this.L1.setInterpolator(tz3.e);
        this.L1.start();
        frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
        an.h3(new lfe((byte) 12, this, z));
    }

    public final void M0(jud judVar) {
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        rx1 rx1Var = this.t1;
        judVar.a.a = rx1Var.getResourceProvider();
        judVar.u1 = new mi2(this);
        ti0Var.c = new wd((byte) 24);
        ti0Var.d = new bi2(this, (byte) 5);
        ti0Var.b = new bi2(this, (byte) 6);
        ti0Var.e = true;
        this.P1 = judVar;
        rx1Var.showAsSheet(judVar, ti0Var);
    }

    @Override // d01
    public final ArrayList N() {
        fi2 fi2Var = new fi2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.B7) {
            e eVar = this.P1;
            if (eVar instanceof jud) {
                arrayList.addAll(((jud) eVar).c1());
                return arrayList;
            }
        }
        t42 t42Var = this.Q1;
        if (t42Var != null) {
            arrayList.addAll(t42Var.h());
        }
        int i = 0;
        arrayList.add(new ssd((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, fi2Var, ord.b5));
        int i2 = ord.xi;
        View view = this.A1;
        arrayList.add(new ssd(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ssd) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(nrd nrdVar) {
        if (nrdVar == null || nrdVar == ord.I) {
            return;
        }
        this.a2 = true;
        try {
            e38.e().k(e38.C4, nrdVar, Boolean.FALSE, null, -1);
        } finally {
            this.a2 = false;
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            qsd.X(textView, ord.j5, this.K0);
            int M = an.M(24.0f);
            int i = ord.xi;
            int p = gr2.p(ord.u0(i, this.K0), 76);
            e4a h0 = ord.h0(M, M, M, M, 0, p, p);
            msd g = qsd.g(i, 76);
            krd krdVar = this.K0;
            textView.setBackground(h0);
            qsd.j(textView, h0, null, g, krdVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = ord.j7;
            qsd.X(textView2, i2, this.K0);
            int M2 = an.M(24.0f);
            int p2 = gr2.p(ord.u0(i2, this.K0), 76);
            e4a h02 = ord.h0(M2, M2, M2, M2, 0, p2, p2);
            msd g2 = qsd.g(i2, 76);
            krd krdVar2 = this.K0;
            textView2.setBackground(h02);
            qsd.j(textView2, h02, null, g2, krdVar2);
        }
        int i3 = ord.d5;
        e4a d0 = ord.d0(gr2.p(ord.u0(i3, this.K0), 30), 1, -1);
        msd g3 = qsd.g(i3, 30);
        krd krdVar3 = this.K0;
        ImageView imageView = this.k1;
        qsd.R(imageView, d0, null, g3, krdVar3);
        int u0 = ord.u0(i3, this.K0);
        yf0 yf0Var = this.l1;
        yf0Var.a(u0);
        yf0Var.b(ord.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = ord.xi;
        qsd.R(this.y1, ord.d0(gr2.p(ord.u0(i4, this.K0), 30), 1, -1), null, qsd.g(i4, 30), this.K0);
        int i5 = ord.g5;
        krd krdVar4 = this.K0;
        TextView textView3 = this.D1;
        qsd.X(textView3, i5, krdVar4);
        int M3 = an.M(24.0f);
        int p3 = gr2.p(ord.u0(i4, this.K0), 76);
        qsd.R(textView3, ord.h0(M3, M3, M3, M3, 0, p3, p3), null, qsd.g(i4, 76), this.K0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, ip] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(boolean z) {
        opc opcVar;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        b64 b64Var;
        rx1 rx1Var = this.t1;
        TLRPC.Chat chat = rx1Var.e;
        byte b = 0;
        if (chat != null && !this.V1 && !this.W1 && this.X1 == null) {
            this.V1 = true;
            rx1Var.getMessagesController().I0().a(rx1Var.a(), new ci2(this, b));
        }
        boolean z4 = this.N1;
        it4 it4Var = this.w1;
        yf0 yf0Var = this.l1;
        TextView textView = this.n1;
        ?? r10 = this.C1;
        TextView textView2 = this.m1;
        TextView textView3 = this.D1;
        View view = this.A1;
        ip ipVar = this.B1;
        if (!z4) {
            yf0Var.c(z, 1.0f);
            view.setEnabled(false);
            an.Y3(textView3, false, 0.9f, false, z);
            an.Y3(textView2, false, 0.9f, false, z);
            an.Y3(view, false, 1.0f, false, z);
            an.Y3(ipVar, false, 0.9f, false, z);
            an.Y3(r10, false, 0.9f, false, z);
            an.Y3(textView, false, 0.9f, false, z);
            an.Y3(it4Var, true, 1.0f, true, z);
            return;
        }
        an.Y3(it4Var, false, 1.0f, true, z);
        if (!F0()) {
            yf0Var.c(z, 1.0f);
            view.setEnabled(false);
            an.Y3(textView3, true, 0.9f, false, z);
            an.Y3(textView2, true, 0.9f, false, z);
            an.Y3(view, false, 1.0f, false, z);
            an.Y3(ipVar, false, 0.9f, false, z);
            an.Y3(r10, false, 0.9f, false, z);
            an.Y3(textView, false, 0.9f, false, z);
            return;
        }
        yf0Var.c(z, 0.0f);
        view.setEnabled(true);
        si2 si2Var = this.E1;
        if (si2Var == null || (b64Var = si2Var.a) == null || !b64Var.a) {
            ipVar.setText(qo6.M0(2131752171, null));
            if (chat != null && (opcVar = this.X1) != null && opcVar.level < rx1Var.getMessagesController().r4.w2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                hr2 hr2Var = this.U1;
                if (hr2Var == null) {
                    hr2Var = new hr2(R.drawable.mini_switch_lock, 0);
                    this.U1 = hr2Var;
                    hr2Var.n = 1;
                }
                spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.G(rx1Var.getMessagesController().r4.w2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || ipVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.Z1;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Z1 = null;
                }
                if (z3) {
                    this.Y1 = z2 ? 1.0f : 0.0f;
                    ipVar.setTranslationY((-an.M(7.0f)) * this.Y1);
                } else {
                    float f = this.Y1;
                    float f2 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.Z1 = ofFloat;
                    ofFloat.addUpdateListener(new vu1(this, (byte) 14));
                    this.Z1.addListener(new a8((byte) 19, (Object) this, z2));
                    this.Z1.start();
                }
                an.Y3(textView3, false, 0.9f, false, z);
                an.Y3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                an.Y3(view, z5, 1.0f, false, z);
                an.Y3(ipVar, z5, 0.9f, false, z);
                an.X3(r10, z2, 0.9f, false, 0.7f, z, null);
                an.Y3(textView, z5, 0.9f, false, z);
            }
        } else {
            ipVar.setText(qo6.M0(2131752138, null));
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
        an.Y3(textView3, false, 0.9f, false, z);
        an.Y3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        an.Y3(view, z52, 1.0f, false, z);
        an.Y3(ipVar, z52, 0.9f, false, z);
        an.X3(r10, z2, 0.9f, false, 0.7f, z, null);
        an.Y3(textView, z52, 0.9f, false, z);
    }

    @Override // d01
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

    @Override // d01
    public final void a0(float f) {
        os5 os5Var = this.M1;
        if (os5Var != null) {
            os5Var.a();
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            e38.f(this.a).d(new bi2(this, (byte) 0));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        y5b y5bVar;
        e38.e().n(this, e38.r4);
        super.dismiss();
        rx1 rx1Var = this.t1;
        rx1Var.getClass();
        boolean z = this.G1;
        boolean z2 = this.s1;
        pud B0 = (z || this.F1 == z2) ? null : B0();
        if (!this.G1) {
            px1 px1Var = this.q1;
            TLRPC.WallPaper wallPaper = px1Var.g;
            if (wallPaper == null) {
                wallPaper = this.o1;
            }
            px1Var.s(this.r1, wallPaper, B0 == null, Boolean.valueOf(z2), false);
        }
        if (this.F1 != z2) {
            nrd z0 = ord.I.o() == z2 ? ord.I : z0(z2);
            if (this.b2) {
                O0(z0);
            } else {
                ord.q(z0, false, z2);
            }
            if ((rx1Var.getFragmentView() instanceof b6b) && (y5bVar = ((b6b) rx1Var.getFragmentView()).P) != null) {
                y5bVar.invalidate();
            }
        }
        this.b2 = false;
        N0(B0);
    }

    @Override // d01
    public final void m0() {
        int u0;
        super.m0();
        D0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.H0 != -1 || this.I0 == (u0 = ord.u0(ord.c5, this.K0))) {
                return;
            }
            this.I0 = u0;
            an.t3(this, u0, false, null);
            an.n3(this, ((double) an.B(u0)) > 0.721d);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        C0();
    }

    @Override // d01, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        fj2 e = fj2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e38.e().b(this, e38.r4);
        this.G1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            G0();
        } else {
            H0(e.d(7));
        }
        if (this.t1.j() == null || pxa.a1 <= 0 || this.t1.j().self) {
            return;
        }
        pxa.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", pxa.a1).apply();
        os5 os5Var = new os5(9, this.t1.getResourceProvider(), getContext(), false);
        this.M1 = os5Var;
        os5Var.setVisibility(4);
        this.M1.setShowingDuration(5000L);
        this.M1.setBottomOffset(-an.M(8.0f));
        boolean z = this.F1;
        os5 os5Var2 = this.M1;
        if (z) {
            os5Var2.setText(an.X2(qo6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
        } else {
            os5Var2.setText(an.X2(qo6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
        }
        an.i3(new bi2(this, b), 1500L);
        this.c.addView(this.M1, tzg.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // d01
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.c5));
    }
}
