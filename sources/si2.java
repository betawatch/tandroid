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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class si2 extends d01 implements m28 {
    public static final /* synthetic */ int e2 = 0;
    public final View A1;
    public final ip B1;
    public final ip C1;
    public final TextView D1;
    public ri2 E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public int I1;
    public gtd J1;
    public float K1;
    public ValueAnimator L1;
    public ms5 M1;
    public boolean N1;
    public a64 O1;
    public e P1;
    public s42 Q1;
    public qfa R1;
    public ip S1;
    public boolean T1;
    public gr2 U1;
    public boolean V1;
    public boolean W1;
    public goc X1;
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
    public final qi2 p1;
    public final ox1 q1;
    public final a64 r1;
    public final boolean s1;
    public final qx1 t1;
    public final pn9 u1;
    public final vh6 v1;
    public final ht4 w1;
    public final qi9 x1;
    public final al1 y1;
    public final mi2 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si2(qx1 qx1Var, ox1 ox1Var) {
        super(1, (bqd) ox1Var, (Context) qx1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.I1 = -1;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = 0.0f;
        this.t1 = qx1Var;
        this.q1 = ox1Var;
        this.r1 = ox1Var.f;
        this.o1 = ox1Var.g;
        this.s1 = fqd.I.o();
        qi2 qi2Var = new qi2(this.a, qx1Var.a(), ox1Var, 0);
        this.p1 = qi2Var;
        this.q0 = false;
        this.e0 = false;
        this.x0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.H0 = -1;
            int i = fqd.c5;
            this.I0 = fqd.u0(i, this.K0);
            an.t3(this, fqd.u0(i, this.K0), false, null);
            an.n3(this, ((double) an.B(this.I0)) > 0.721d);
        } else {
            G(fqd.c5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.Q = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(oo6.M0(2131745207, null));
        jl4.w(textView, fqd.d5, this.K0, 1, 20.0f);
        textView.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.k1 = imageView;
        int M = an.M(10.0f);
        imageView.setPadding(M, M, M, M);
        yf0 yf0Var = new yf0(false);
        this.l1 = yf0Var;
        imageView.setImageDrawable(yf0Var);
        imageView.setOnClickListener(new ci2(this, b));
        frameLayout.addView(imageView, hyg.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, hyg.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = fqd.xi;
        int u0 = fqd.u0(i2, this.K0);
        int M2 = an.M(28.0f);
        qi9 qi9Var = new qi9(R.raw.sun_outline, M2, M2, false, null);
        this.x1 = qi9Var;
        this.F1 = !fqd.I.o();
        K0(fqd.I.o(), false);
        qi9Var.F(true);
        qi9Var.h = true;
        this.c2 = u0;
        qi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
        al1 al1Var = new al1((byte) 1, getContext(), this);
        this.y1 = al1Var;
        al1Var.setAnimation(qi9Var);
        al1Var.setScaleType(ImageView.ScaleType.CENTER);
        al1Var.setOnClickListener(new ci2(this, (byte) 2));
        frameLayout.addView(al1Var, hyg.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.z1 = new mi2(getContext());
        pn9 pn9Var = new pn9(getContext(), null);
        this.u1 = pn9Var;
        pn9Var.setAdapter(qi2Var);
        pn9Var.setDrawSelection(false);
        pn9Var.setClipChildren(false);
        pn9Var.setClipToPadding(false);
        pn9Var.setHasFixedSize(true);
        pn9Var.setItemAnimator(null);
        pn9Var.setNestedScrollingEnabled(false);
        getContext();
        vh6 vh6Var = new vh6(0, false);
        this.v1 = vh6Var;
        pn9Var.setLayoutManager(vh6Var);
        pn9Var.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        pn9Var.setOnItemClickListener(new t(this, (byte) 13));
        pn9Var.setOnScrollListener(new x(this, (byte) 28));
        ht4 ht4Var = new ht4(getContext(), this.K0);
        this.w1 = ht4Var;
        ht4Var.setViewType(14);
        ht4Var.setVisibility(0);
        frameLayout.addView(ht4Var, hyg.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(pn9Var, hyg.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.A1 = view;
        int M3 = an.M(24.0f);
        int u02 = fqd.u0(i2, this.K0);
        int i3 = fqd.zi;
        int u03 = fqd.u0(i3, this.K0);
        Drawable h0 = fqd.h0(M3, M3, M3, M3, u02, u03, u03);
        drd M4 = hrd.M(i2);
        drd M5 = hrd.M(i3);
        bqd bqdVar = this.K0;
        view.setBackground(h0);
        hrd.j(view, h0, M4, M5, bqdVar);
        view.setOnClickListener(new ci2(this, (byte) 3));
        frameLayout.addView(view, hyg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.D1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.o1 == null) {
            textView2.setText(oo6.M0(2131752061, null));
        } else {
            textView2.setText(oo6.M0(2131752063, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new h6(this, (byte) 4));
        frameLayout.addView(textView2, hyg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ip ipVar = new ip(getContext(), true, true, true);
        this.B1 = ipVar;
        ipVar.getDrawable().q(true);
        ipVar.n = false;
        ipVar.setGravity(17);
        int i4 = fqd.Bi;
        hrd.U(ipVar, i4, this.K0);
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTypeface(an.o());
        frameLayout.addView(ipVar, hyg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        ip ipVar2 = new ip(getContext(), true, true, true);
        this.C1 = ipVar2;
        ipVar2.getDrawable().q(true);
        ipVar2.n = false;
        ipVar2.setGravity(17);
        hrd.U(ipVar2, i4, this.K0);
        ipVar2.setTextSize(an.M(12.0f));
        ipVar2.setAlpha(0.0f);
        ipVar2.setTranslationY(an.M(11.0f));
        frameLayout.addView(ipVar2, hyg.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.o1 != null) {
            TextView textView3 = new TextView(getContext());
            this.m1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(oo6.M0(2131745646, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new oe1((Object) this, (Object) qx1Var, (byte) 20));
            frameLayout.addView(textView3, hyg.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.n1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (qx1Var.j() != null) {
                str = nee.k(qx1Var.j(), true);
            } else {
                TLRPC.Chat chat = qx1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(oo6.a0("ChatThemeApplyHint", null, 2131752129, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, hyg.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        P0();
        Q0(false);
    }

    public static void N0(gtd gtdVar) {
        if (gtdVar == null) {
            return;
        }
        float width = gtdVar.getWidth() / 2.0f;
        float width2 = gtdVar.getWidth();
        float height = gtdVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gtdVar, gtd.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(sz3.e);
        ofFloat.addListener(new pi2((Object) gtdVar, (byte) 0));
        ofFloat.start();
    }

    public static eqd z0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (fqd.Q0(string) != null && !fqd.Q0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (fqd.Q0(string2) != null && fqd.Q0(string2).o()) {
            str2 = string2;
        }
        return z ? fqd.Q0(str2) : fqd.Q0(str);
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
        goc gocVar = this.X1;
        byte b = 1;
        qx1 qx1Var = this.t1;
        if (gocVar != null && gocVar.level < qx1Var.getMessagesController().r4.v2.f()) {
            qx1Var.getMessagesController().I0().b(qx1Var.a(), this.X1, new bi2(this, b));
            return;
        }
        a64 a64Var = this.E1.a;
        p51 p51Var = null;
        if (a64Var != this.O1) {
            TLRPC.ChatTheme chatTheme = !a64Var.a ? a64Var.d : null;
            if (a64Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) ej2.e(a64Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) a64Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    TL_stars.TL_starGiftUnique h = a64Var.h();
                    if (j == 0 && h != null && !z) {
                        dl.k0(getContext(), this.K0, this.a, h, j, new ai2(this, b));
                        return;
                    }
                    ej2.e(this.a).a(qx1Var.a(), false, false);
                    ej2.e(this.a).q(qx1Var.a(), mrd.c(chatTheme), chatTheme, true);
                    TLRPC.WallPaper wallPaper = !F0() ? null : this.q1.g;
                    boolean z4 = this.F1;
                    boolean z5 = this.s1;
                    gtd B0 = z4 == z5 ? B0() : null;
                    z2 = a64Var.a;
                    ox1 ox1Var = this.q1;
                    if (z2) {
                        c = 0;
                        ox1Var.s(a64Var, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                    } else {
                        c = 0;
                        ox1Var.s(null, wallPaper, B0 == null, Boolean.valueOf(z5), false);
                    }
                    N0(B0);
                    this.G1 = true;
                    j2 = qx1Var.j();
                    if (j2 != null && !j2.self) {
                        z3 = a64Var.a;
                        wlb wlbVar = new wlb(getContext(), null, 1, -1, a64Var.e(), qx1Var.getResourceProvider());
                        wlbVar.c.setVisibility(8);
                        String str = j2.first_name;
                        TextView textView = wlbVar.b;
                        if (z3) {
                            Object[] objArr = new Object[1];
                            objArr[c] = str;
                            dd9.q("ThemeAlsoAppliedForHint", null, 2131743638, objArr, textView);
                        } else {
                            Object[] objArr2 = new Object[1];
                            objArr2[c] = str;
                            dd9.q("ThemeAlsoDisabledForHint", null, 2131743637, objArr2, textView);
                        }
                        textView.setTypeface(null);
                        p51Var = p51.g(qx1Var, wlbVar, 2750);
                    }
                }
            }
            j = 0;
            TL_stars.TL_starGiftUnique h2 = a64Var.h();
            if (j == 0) {
            }
            ej2.e(this.a).a(qx1Var.a(), false, false);
            ej2.e(this.a).q(qx1Var.a(), mrd.c(chatTheme), chatTheme, true);
            if (!F0()) {
            }
            boolean z42 = this.F1;
            boolean z52 = this.s1;
            if (z42 == z52) {
            }
            z2 = a64Var.a;
            ox1 ox1Var2 = this.q1;
            if (z2) {
            }
            N0(B0);
            this.G1 = true;
            j2 = qx1Var.j();
            if (j2 != null) {
                z3 = a64Var.a;
                wlb wlbVar2 = new wlb(getContext(), null, 1, -1, a64Var.e(), qx1Var.getResourceProvider());
                wlbVar2.c.setVisibility(8);
                String str2 = j2.first_name;
                TextView textView2 = wlbVar2.b;
                if (z3) {
                }
                textView2.setTypeface(null);
                p51Var = p51.g(qx1Var, wlbVar2, 2750);
            }
        }
        dismiss();
        if (p51Var != null) {
            p51Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gtd B0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        qx1 qx1Var = this.t1;
        Activity parentActivity = qx1Var != null ? qx1Var.getParentActivity() : null;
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
                    lk4.g(th, true);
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
        gtd gtdVar = new gtd(parentActivity);
        gtdVar.setScaleType(ImageView.ScaleType.MATRIX);
        gtdVar.setImageBitmap(bitmap2);
        gtdVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        gtdVar.setRadius(0.0f);
        frameLayout.addView(gtdVar, new FrameLayout.LayoutParams(-1, -1));
        return gtdVar;
    }

    public final void C0() {
        if (!F0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = oo6.M0(2131752119, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131752120, null);
        alertDialog$Builder.j(oo6.M0(2131752122, null), new ve(this) { // from class: di2
            public final /* synthetic */ si2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i) {
                byte b2 = b;
                si2 si2Var = this.b;
                switch (b2) {
                    case 0:
                        si2Var.A0(false);
                        break;
                    default:
                        si2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(oo6.M0(2131752121, null), new ve(this) { // from class: di2
            public final /* synthetic */ si2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i) {
                byte b22 = b2;
                si2 si2Var = this.b;
                switch (b22) {
                    case 0:
                        si2Var.A0(false);
                        break;
                    default:
                        si2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void D0() {
        try {
            int u0 = fqd.u0(fqd.xi, this.K0);
            qi9 qi9Var = this.x1;
            if (qi9Var != null && u0 != this.c2) {
                this.c2 = u0;
                qi9Var.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
            yf0 yf0Var = this.l1;
            if (yf0Var != null) {
                int i = fqd.d5;
                yf0Var.a(fqd.u0(i, this.K0));
                yf0Var.b(fqd.u0(i, this.K0));
                ImageView imageView = this.k1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int u02 = fqd.u0(fqd.b5, this.K0);
            if (u02 != this.d2) {
                this.d2 = u02;
                p0(u02);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void E0() {
        if (this.L || this.G1) {
            return;
        }
        fqd.b = false;
        TLRPC.WallPaper wallPaper = F0() ? null : this.q1.g;
        a64 a64Var = this.E1.a;
        boolean z = a64Var.a;
        boolean z2 = this.F1;
        ox1 ox1Var = this.q1;
        if (z) {
            ox1Var.s(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            ox1Var.s(a64Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        s42 s42Var = this.Q1;
        if (s42Var != null) {
            q52 q52Var = s42Var.A1;
            if (q52Var != null) {
                boolean z3 = this.F1;
                c11 c11Var = q52Var.P;
                ((ArrayList) c11Var.e).clear();
                WallpapersListActivity.I0((ArrayList) c11Var.e, z3);
                c11Var.f();
            }
            this.Q1.M();
        }
        qi2 qi2Var = this.p1;
        if (qi2Var == null || qi2Var.d == null) {
            return;
        }
        for (int i = 0; i < qi2Var.d.size(); i++) {
            ((ri2) qi2Var.d.get(i)).c = this.F1 ? 1 : 0;
        }
        qi2Var.f();
    }

    public final boolean F0() {
        if (this.E1 == null) {
            return false;
        }
        a64 a64Var = this.O1;
        mrd mrdVar = a64Var != null ? a64Var.c : null;
        if (mrdVar == null) {
            mrdVar = mrd.d("❌");
        }
        a64 a64Var2 = this.E1.a;
        mrd mrdVar2 = a64Var2 != null ? a64Var2.c : null;
        if (mrdVar2 == null) {
            mrdVar2 = mrd.d("❌");
        }
        return !mrd.a(mrdVar, mrdVar2);
    }

    public final void G0() {
        ArrayList arrayList;
        if (this.T1) {
            return;
        }
        ej2 e = ej2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.T1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new ni2(this, e), false);
                return;
            }
            oi2 oi2Var = new oi2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            dj2 dj2Var = e.f;
            boolean z = currentTimeMillis - dj2Var.b > 7200000;
            if (((ArrayList) dj2Var.d) == null || !dj2Var.c || z) {
                src srcVar = new src();
                dj2 dj2Var2 = e.f;
                srcVar.offset = (String) dj2Var2.e;
                srcVar.hash = dj2Var2.a;
                srcVar.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                iv3 iv3Var = ej2.s;
                Objects.requireNonNull(iv3Var);
                connectionsManager.sendRequestTyped(srcVar, new ti2(iv3Var, b), new ui2(e, oi2Var, b));
            }
        }
    }

    public final void H0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        ri2 ri2Var = new ri2((a64) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.N1) {
            a64 a64Var = this.q1.f;
            this.O1 = a64Var;
            if (a64Var != null) {
                a64Var.l();
            }
        }
        arrayList2.add(0, ri2Var);
        if (!this.N1) {
            this.E1 = ri2Var;
        }
        a64 a64Var2 = this.O1;
        mrd mrdVar = a64Var2 != null ? a64Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            a64 a64Var3 = (a64) arrayList.get(i);
            ri2 ri2Var2 = new ri2(a64Var3);
            a64Var3.n(this.a);
            ri2Var2.c = this.F1 ? 1 : 0;
            if (mrd.a(a64Var3.c, mrdVar)) {
                arrayList2.add(1, ri2Var2);
                z = true;
            } else {
                arrayList2.add(ri2Var2);
            }
            i++;
            z = z;
        }
        a64 a64Var4 = this.O1;
        if (a64Var4 != null && !z) {
            ri2 ri2Var3 = new ri2(a64Var4);
            a64Var4.n(this.a);
            ri2Var3.c = this.F1 ? 1 : 0;
            arrayList2.add(1, ri2Var3);
        }
        qi2 qi2Var = this.p1;
        qi2Var.d = arrayList2;
        qi2Var.f();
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
        a64 a64Var = this.E1.a;
        boolean z = a64Var.a;
        boolean z2 = this.F1;
        ox1 ox1Var = this.q1;
        if (z) {
            ox1Var.s(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            ox1Var.s(a64Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void J0(boolean z) {
        qi2 qi2Var = this.p1;
        ArrayList arrayList = qi2Var.d;
        a64 a64Var = this.O1;
        vh6 vh6Var = this.v1;
        pn9 pn9Var = this.u1;
        if (a64Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (mrd.a(((ri2) arrayList.get(i)).a.c, this.O1.c)) {
                        this.E1 = (ri2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.I1 = i;
                qi2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, qi2Var.d.size() - 1);
                if (z) {
                    pn9Var.E0(min);
                } else {
                    vh6Var.g1(min, 0);
                }
            }
        } else {
            this.E1 = (ri2) arrayList.get(0);
            qi2Var.E(0);
            if (z) {
                pn9Var.E0(0);
            } else {
                vh6Var.g1(0, 0);
            }
        }
        I0();
    }

    public final void K0(boolean z, boolean z2) {
        if (this.F1 != z) {
            this.F1 = z;
            an.r3(this.c, !z);
            al1 al1Var = this.y1;
            qi9 qi9Var = this.x1;
            if (z2) {
                qi9Var.L(z ? qi9Var.e[0] : 0);
                if (al1Var != null) {
                    al1Var.d();
                    return;
                }
                return;
            }
            int i = z ? qi9Var.e[0] - 1 : 0;
            qi9Var.J(i, false, true);
            qi9Var.L(i);
            if (al1Var != null) {
                al1Var.invalidate();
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
        qx1 qx1Var = this.t1;
        FrameLayout frameLayout = (FrameLayout) qx1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = qx1Var.getParentActivity().getWindow();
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
                    al1 al1Var = this.y1;
                    if (bitmap == null) {
                        gtd.a(bitmap, null, al1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        al1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        al1Var.setAlpha(1.0f);
                    }
                    al1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (al1Var.getMeasuredWidth() / 2.0f) + r3[0];
                    float measuredHeight = (al1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    k02 k02Var = gtd.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    gtd gtdVar = new gtd(getContext());
                    gtdVar.setScaleType(ImageView.ScaleType.MATRIX);
                    gtdVar.setImageBitmap(bitmap);
                    gtdVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.x1.getColorFilter();
                    gtdVar.n = al1Var;
                    gtdVar.r = colorFilter;
                    gtdVar.setRadius(!z ? 0.0f : sqrt);
                    this.J1 = gtdVar;
                    gtdVar.setOnTouchListener(new p72((byte) 2));
                    this.K1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.L1 = ofFloat;
                    ofFloat.addUpdateListener(new fi2(this, gtdVar, sqrt, z));
                    this.L1.addListener(new k01(this, (byte) 29));
                    this.L1.setDuration(400L);
                    this.L1.setInterpolator(sz3.e);
                    this.L1.start();
                    frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
                    an.h3(new zde((byte) 12, this, z));
                }
                C0.recycle();
            }
        }
        bitmap = null;
        al1 al1Var2 = this.y1;
        if (bitmap == null) {
        }
        al1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (al1Var2.getMeasuredWidth() / 2.0f) + r3[0];
        float measuredHeight2 = (al1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        k02 k02Var2 = gtd.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        gtd gtdVar2 = new gtd(getContext());
        gtdVar2.setScaleType(ImageView.ScaleType.MATRIX);
        gtdVar2.setImageBitmap(bitmap);
        gtdVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.x1.getColorFilter();
        gtdVar2.n = al1Var2;
        gtdVar2.r = colorFilter2;
        gtdVar2.setRadius(!z ? 0.0f : sqrt2);
        this.J1 = gtdVar2;
        gtdVar2.setOnTouchListener(new p72((byte) 2));
        this.K1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.L1 = ofFloat2;
        ofFloat2.addUpdateListener(new fi2(this, gtdVar2, sqrt2, z));
        this.L1.addListener(new k01(this, (byte) 29));
        this.L1.setDuration(400L);
        this.L1.setInterpolator(sz3.e);
        this.L1.start();
        frameLayout2.addView(this.J1, new ViewGroup.LayoutParams(-1, -1));
        an.h3(new zde((byte) 12, this, z));
    }

    public final void M0(atd atdVar) {
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        qx1 qx1Var = this.t1;
        atdVar.a.a = qx1Var.getResourceProvider();
        atdVar.u1 = new li2(this);
        ti0Var.c = new wd((byte) 24);
        ti0Var.d = new ai2(this, (byte) 5);
        ti0Var.b = new ai2(this, (byte) 6);
        ti0Var.e = true;
        this.P1 = atdVar;
        qx1Var.showAsSheet(atdVar, ti0Var);
    }

    @Override // d01
    public final ArrayList N() {
        ei2 ei2Var = new ei2(this);
        ArrayList arrayList = new ArrayList();
        if (this.t1.B7) {
            e eVar = this.P1;
            if (eVar instanceof atd) {
                arrayList.addAll(((atd) eVar).c1());
                return arrayList;
            }
        }
        s42 s42Var = this.Q1;
        if (s42Var != null) {
            arrayList.addAll(s42Var.h());
        }
        int i = 0;
        arrayList.add(new jrd((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.t0}, ei2Var, fqd.b5));
        int i2 = fqd.xi;
        View view = this.A1;
        arrayList.add(new jrd(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.zi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jrd) obj).n = this.q1;
        }
        return arrayList;
    }

    public final void O0(eqd eqdVar) {
        if (eqdVar == null || eqdVar == fqd.I) {
            return;
        }
        this.a2 = true;
        try {
            q28.e().k(q28.C4, eqdVar, Boolean.FALSE, null, -1);
        } finally {
            this.a2 = false;
        }
    }

    public final void P0() {
        TextView textView = this.n1;
        if (textView != null) {
            hrd.X(textView, fqd.j5, this.K0);
            int M = an.M(24.0f);
            int i = fqd.xi;
            int p = fr2.p(fqd.u0(i, this.K0), 76);
            f3a h0 = fqd.h0(M, M, M, M, 0, p, p);
            drd g = hrd.g(i, 76);
            bqd bqdVar = this.K0;
            textView.setBackground(h0);
            hrd.j(textView, h0, null, g, bqdVar);
        }
        TextView textView2 = this.m1;
        if (textView2 != null) {
            int i2 = fqd.j7;
            hrd.X(textView2, i2, this.K0);
            int M2 = an.M(24.0f);
            int p2 = fr2.p(fqd.u0(i2, this.K0), 76);
            f3a h02 = fqd.h0(M2, M2, M2, M2, 0, p2, p2);
            drd g2 = hrd.g(i2, 76);
            bqd bqdVar2 = this.K0;
            textView2.setBackground(h02);
            hrd.j(textView2, h02, null, g2, bqdVar2);
        }
        int i3 = fqd.d5;
        f3a d0 = fqd.d0(fr2.p(fqd.u0(i3, this.K0), 30), 1, -1);
        drd g3 = hrd.g(i3, 30);
        bqd bqdVar3 = this.K0;
        ImageView imageView = this.k1;
        hrd.R(imageView, d0, null, g3, bqdVar3);
        int u0 = fqd.u0(i3, this.K0);
        yf0 yf0Var = this.l1;
        yf0Var.a(u0);
        yf0Var.b(fqd.u0(i3, this.K0));
        imageView.invalidate();
        int i4 = fqd.xi;
        hrd.R(this.y1, fqd.d0(fr2.p(fqd.u0(i4, this.K0), 30), 1, -1), null, hrd.g(i4, 30), this.K0);
        int i5 = fqd.g5;
        bqd bqdVar4 = this.K0;
        TextView textView3 = this.D1;
        hrd.X(textView3, i5, bqdVar4);
        int M3 = an.M(24.0f);
        int p3 = fr2.p(fqd.u0(i4, this.K0), 76);
        hrd.R(textView3, fqd.h0(M3, M3, M3, M3, 0, p3, p3), null, hrd.g(i4, 76), this.K0);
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
        goc gocVar;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        a64 a64Var;
        qx1 qx1Var = this.t1;
        TLRPC.Chat chat = qx1Var.e;
        byte b = 0;
        if (chat != null && !this.V1 && !this.W1 && this.X1 == null) {
            this.V1 = true;
            qx1Var.getMessagesController().I0().a(qx1Var.a(), new bi2(this, b));
        }
        boolean z4 = this.N1;
        ht4 ht4Var = this.w1;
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
            an.Y3(ht4Var, true, 1.0f, true, z);
            return;
        }
        an.Y3(ht4Var, false, 1.0f, true, z);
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
        ri2 ri2Var = this.E1;
        if (ri2Var == null || (a64Var = ri2Var.a) == null || !a64Var.a) {
            ipVar.setText(oo6.M0(2131752171, null));
            if (chat != null && (gocVar = this.X1) != null && gocVar.level < qx1Var.getMessagesController().r4.v2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                gr2 gr2Var = this.U1;
                if (gr2Var == null) {
                    gr2Var = new gr2(R.drawable.mini_switch_lock, 0);
                    this.U1 = gr2Var;
                    gr2Var.n = 1;
                }
                spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) oo6.G(qx1Var.getMessagesController().r4.v2.f(), "ReactionLevelRequiredBtn", new Object[0]));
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
                    ofFloat.addUpdateListener(new uu1(this, (byte) 14));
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
            ipVar.setText(oo6.M0(2131752138, null));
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
        ms5 ms5Var = this.M1;
        if (ms5Var != null) {
            ms5Var.a();
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            q28.f(this.a).d(new ai2(this, (byte) 0));
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        z4b z4bVar;
        q28.e().n(this, q28.r4);
        super.dismiss();
        qx1 qx1Var = this.t1;
        qx1Var.getClass();
        boolean z = this.G1;
        boolean z2 = this.s1;
        gtd B0 = (z || this.F1 == z2) ? null : B0();
        if (!this.G1) {
            ox1 ox1Var = this.q1;
            TLRPC.WallPaper wallPaper = ox1Var.g;
            if (wallPaper == null) {
                wallPaper = this.o1;
            }
            ox1Var.s(this.r1, wallPaper, B0 == null, Boolean.valueOf(z2), false);
        }
        if (this.F1 != z2) {
            eqd z0 = fqd.I.o() == z2 ? fqd.I : z0(z2);
            if (this.b2) {
                O0(z0);
            } else {
                fqd.q(z0, false, z2);
            }
            if ((qx1Var.getFragmentView() instanceof c5b) && (z4bVar = ((c5b) qx1Var.getFragmentView()).P) != null) {
                z4bVar.invalidate();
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
            if (Build.VERSION.SDK_INT < 30 || this.H0 != -1 || this.I0 == (u0 = fqd.u0(fqd.c5, this.K0))) {
                return;
            }
            this.I0 = u0;
            an.t3(this, u0, false, null);
            an.n3(this, ((double) an.B(u0)) > 0.721d);
        } catch (Exception e) {
            lk4.g(e, true);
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
        ej2 e = ej2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        q28.e().b(this, q28.r4);
        this.G1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            G0();
        } else {
            H0(e.d(7));
        }
        if (this.t1.j() == null || pwa.a1 <= 0 || this.t1.j().self) {
            return;
        }
        pwa.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", pwa.a1).apply();
        ms5 ms5Var = new ms5(9, this.t1.getResourceProvider(), getContext(), false);
        this.M1 = ms5Var;
        ms5Var.setVisibility(4);
        this.M1.setShowingDuration(5000L);
        this.M1.setBottomOffset(-an.M(8.0f));
        boolean z = this.F1;
        ms5 ms5Var2 = this.M1;
        if (z) {
            ms5Var2.setText(an.X2(oo6.a0("ChatThemeDaySwitchTooltip", null, 2131752126, new Object[0])));
        } else {
            ms5Var2.setText(an.X2(oo6.a0("ChatThemeNightSwitchTooltip", null, 2131752123, new Object[0])));
        }
        an.i3(new ai2(this, b), 1500L);
        this.c.addView(this.M1, hyg.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // d01
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.c5));
    }
}
