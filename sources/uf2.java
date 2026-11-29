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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uf2 extends my0 implements kp7 {
    public static final /* synthetic */ int f2 = 0;
    public final pf2 A1;
    public final View B1;
    public final jo C1;
    public final jo D1;
    public final TextView E1;
    public tf2 F1;
    public boolean G1;
    public boolean H1;
    public boolean I1;
    public int J1;
    public wtb K1;
    public float L1;
    public ValueAnimator M1;
    public fi5 N1;
    public boolean O1;
    public j04 P1;
    public e Q1;
    public o22 R1;
    public su S1;
    public jo T1;
    public boolean U1;
    public do2 V1;
    public boolean W1;
    public boolean X1;
    public TL_stories.TL_premium_boostsStatus Y1;
    public float Z1;
    public ValueAnimator a2;
    public boolean b2;
    public boolean c2;
    public int d2;
    public int e2;
    public final ImageView l1;
    public final ge0 m1;
    public final TextView n1;
    public final TextView o1;
    public TLRPC.WallPaper p1;
    public final sf2 q1;
    public final xv1 r1;
    public final j04 s1;
    public final boolean t1;
    public final zv1 u1;
    public final u99 v1;
    public final v66 w1;
    public final xl4 x1;
    public final q49 y1;
    public final dj1 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf2(zv1 zv1Var, xv1 xv1Var) {
        super(1, (wqb) xv1Var, (Context) zv1Var.getParentActivity(), true);
        String str;
        byte b = 1;
        this.J1 = -1;
        this.W1 = false;
        this.X1 = false;
        this.Z1 = 0.0f;
        this.u1 = zv1Var;
        this.r1 = xv1Var;
        this.s1 = xv1Var.f;
        this.p1 = xv1Var.g;
        this.t1 = brb.I.o();
        sf2 sf2Var = new sf2(this.a, zv1Var.a(), xv1Var, 0);
        this.q1 = sf2Var;
        this.p0 = false;
        this.c0 = false;
        this.w0 = false;
        if (Build.VERSION.SDK_INT >= 30) {
            this.G0 = -1;
            int i = brb.i5;
            this.H0 = brb.v0(i, this.J0);
            hm.o3(this, brb.v0(i, this.J0), false, null);
            hm.i3(this, ((double) hm.B(this.H0)) > 0.721d);
        } else {
            L(brb.i5);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.O = frameLayout;
        TextView textView = new TextView(getContext());
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setText(nd6.M0(2131745347, null));
        te4.w(textView, brb.j5, this.J0, 1, 20.0f);
        textView.setPadding(hm.L(12.0f), hm.L(6.0f), hm.L(12.0f), hm.L(8.0f));
        ImageView imageView = new ImageView(getContext());
        this.l1 = imageView;
        int L = hm.L(10.0f);
        imageView.setPadding(L, L, L, L);
        ge0 ge0Var = new ge0(false);
        this.m1 = ge0Var;
        imageView.setImageDrawable(ge0Var);
        imageView.setOnClickListener(new ff2(this, b));
        frameLayout.addView(imageView, dve.d(44, 44.0f, 8388659, 4.0f, -2.0f, 62.0f, 12.0f));
        frameLayout.addView(textView, dve.d(-1, -2.0f, 8388659, 44.0f, 0.0f, 62.0f, 0.0f));
        int i2 = brb.Fi;
        int v0 = brb.v0(i2, this.J0);
        int L2 = hm.L(28.0f);
        q49 q49Var = new q49(R.raw.sun_outline, L2, L2, false, null);
        this.y1 = q49Var;
        this.G1 = !brb.I.o();
        P0(brb.I.o(), false);
        q49Var.E(true);
        q49Var.h = true;
        this.d2 = v0;
        q49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        dj1 dj1Var = new dj1((byte) 1, getContext(), this);
        this.z1 = dj1Var;
        dj1Var.setAnimation(q49Var);
        dj1Var.setScaleType(ImageView.ScaleType.CENTER);
        dj1Var.setOnClickListener(new ff2(this, (byte) 2));
        frameLayout.addView(dj1Var, dve.d(44, 44.0f, 8388661, 0.0f, -2.0f, 7.0f, 0.0f));
        this.A1 = new pf2(getContext());
        u99 u99Var = new u99(getContext(), null);
        this.v1 = u99Var;
        u99Var.setAdapter(sf2Var);
        u99Var.setDrawSelection(false);
        u99Var.setClipChildren(false);
        u99Var.setClipToPadding(false);
        u99Var.setHasFixedSize(true);
        u99Var.setItemAnimator(null);
        u99Var.setNestedScrollingEnabled(false);
        getContext();
        v66 v66Var = new v66(0, false);
        this.w1 = v66Var;
        u99Var.setLayoutManager(v66Var);
        u99Var.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        u99Var.setOnItemClickListener(new u(this, (byte) 13));
        u99Var.setOnScrollListener(new y(this, (byte) 27));
        xl4 xl4Var = new xl4(getContext(), this.J0);
        this.x1 = xl4Var;
        xl4Var.setViewType(14);
        xl4Var.setVisibility(0);
        frameLayout.addView(xl4Var, dve.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        frameLayout.addView(u99Var, dve.d(-1, 104.0f, 8388611, 0.0f, 44.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        this.B1 = view;
        int L3 = hm.L(6.0f);
        int v02 = brb.v0(i2, this.J0);
        int i3 = brb.Hi;
        int v03 = brb.v0(i3, this.J0);
        Drawable i0 = brb.i0(L3, L3, L3, L3, v02, v03, v03);
        wrb M = asb.M(i2);
        wrb M2 = asb.M(i3);
        wqb wqbVar = this.J0;
        view.setBackground(i0);
        asb.j(view, i0, M, M2, wqbVar);
        view.setOnClickListener(new ff2(this, (byte) 3));
        frameLayout.addView(view, dve.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(getContext());
        this.E1 = textView2;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setLines(1);
        textView2.setSingleLine(true);
        if (this.p1 == null) {
            textView2.setText(nd6.M0(2131752071, null));
        } else {
            textView2.setText(nd6.M0(2131752073, null));
        }
        textView2.setTextSize(1, 15.0f);
        textView2.setOnClickListener(new g6(this, (byte) 4));
        frameLayout.addView(textView2, dve.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar = new jo(getContext(), true, true, true);
        this.C1 = joVar;
        joVar.getDrawable().q(true);
        joVar.n = false;
        joVar.setGravity(17);
        int i4 = brb.Ji;
        asb.U(joVar, i4, this.J0);
        joVar.setTextSize(hm.L(15.0f));
        joVar.setTypeface(hm.o());
        frameLayout.addView(joVar, dve.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        jo joVar2 = new jo(getContext(), true, true, true);
        this.D1 = joVar2;
        joVar2.getDrawable().q(true);
        joVar2.n = false;
        joVar2.setGravity(17);
        asb.U(joVar2, i4, this.J0);
        joVar2.setTextSize(hm.L(12.0f));
        joVar2.setAlpha(0.0f);
        joVar2.setTranslationY(hm.L(11.0f));
        frameLayout.addView(joVar2, dve.d(-1, 48.0f, 8388611, 16.0f, 162.0f, 16.0f, 16.0f));
        if (this.p1 != null) {
            TextView textView3 = new TextView(getContext());
            this.n1 = textView3;
            textView3.setEllipsize(truncateAt);
            textView3.setGravity(17);
            textView3.setLines(1);
            textView3.setSingleLine(true);
            textView3.setText(nd6.M0(2131745780, null));
            textView3.setTextSize(1, 15.0f);
            textView3.setOnClickListener(new tc1((Object) this, (Object) zv1Var, (byte) 20));
            frameLayout.addView(textView3, dve.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
            TextView textView4 = new TextView(getContext());
            this.o1 = textView4;
            textView4.setEllipsize(truncateAt);
            textView4.setGravity(17);
            textView4.setLines(1);
            textView4.setSingleLine(true);
            if (zv1Var.i() != null) {
                str = nec.k(zv1Var.i(), true);
            } else {
                TLRPC.Chat chat = zv1Var.e;
                str = chat != null ? chat.title : "";
            }
            textView4.setText(nd6.a0("ChatThemeApplyHint", null, 2131752139, str));
            textView4.setTextSize(1, 15.0f);
            frameLayout.addView(textView4, dve.d(-1, 48.0f, 8388611, 16.0f, 214.0f, 16.0f, 12.0f));
        }
        U0();
        V0(false);
    }

    public static arb E0(boolean z) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
        String str = "Blue";
        String string = sharedPreferences.getString("lastDayTheme", "Blue");
        if (brb.O0(string) != null && !brb.O0(string).o()) {
            str = string;
        }
        String str2 = "Dark Blue";
        String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
        if (brb.O0(string2) != null && brb.O0(string2).o()) {
            str2 = string2;
        }
        return z ? brb.O0(str2) : brb.O0(str);
    }

    public static void S0(wtb wtbVar) {
        if (wtbVar == null) {
            return;
        }
        float width = wtbVar.getWidth() / 2.0f;
        float width2 = wtbVar.getWidth();
        float height = wtbVar.getHeight();
        float max = Math.max(width, width2 - width);
        float max2 = Math.max(0.0f, height - 0.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wtbVar, wtb.x, 0.0f, ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f);
        ofFloat.setDuration(450L);
        ofFloat.setInterpolator(mu3.e);
        ofFloat.addListener(new c91((Object) wtbVar, (byte) 27));
        ofFloat.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(boolean z) {
        long j;
        TLRPC.ChatTheme chatTheme;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        boolean z2;
        char c;
        TLRPC.User i;
        boolean z3;
        if (this.W1) {
            return;
        }
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.Y1;
        byte b = 1;
        zv1 zv1Var = this.u1;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < zv1Var.getMessagesController().m4.n2.f()) {
            zv1Var.getMessagesController().H0().b(zv1Var.a(), this.Y1, new ef2(this, b));
            return;
        }
        j04 j04Var = this.F1.a;
        v31 v31Var = null;
        if (j04Var != this.P1) {
            TLRPC.ChatTheme chatTheme2 = !j04Var.a ? j04Var.d : null;
            if (j04Var.d instanceof TLRPC.TL_chatThemeUniqueGift) {
                Long l = (Long) gg2.e(j04Var.g).r.get(((TLRPC.TL_chatThemeUniqueGift) j04Var.d).gift.slug);
                if (l != null) {
                    j = l.longValue();
                    chatTheme = j04Var.d;
                    if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                        TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                            if (j == 0 && tL_starGiftUnique != null && !z) {
                                jk.k0(getContext(), this.J0, this.a, tL_starGiftUnique, j, new df2(this, b));
                                return;
                            }
                            gg2.e(this.a).a(zv1Var.a(), false, false);
                            gg2.e(this.a).q(zv1Var.a(), fsb.c(chatTheme2), chatTheme2, true);
                            TLRPC.WallPaper wallPaper = K0() ? null : this.r1.g;
                            boolean z4 = this.G1;
                            boolean z5 = this.t1;
                            wtb G0 = z4 != z5 ? G0() : null;
                            z2 = j04Var.a;
                            xv1 xv1Var = this.r1;
                            if (z2) {
                                c = 0;
                                xv1Var.q(null, wallPaper, G0 == null, Boolean.valueOf(z5), false);
                            } else {
                                c = 0;
                                xv1Var.q(j04Var, wallPaper, G0 == null, Boolean.valueOf(z5), false);
                            }
                            S0(G0);
                            this.H1 = true;
                            i = zv1Var.i();
                            if (i != null && !i.self) {
                                z3 = j04Var.a;
                                i6b i6bVar = new i6b(getContext(), null, 1, -1, j04Var.e(), zv1Var.getResourceProvider());
                                i6bVar.c.setVisibility(8);
                                String str = i.first_name;
                                TextView textView = i6bVar.b;
                                if (z3) {
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str;
                                    mk9.r("ThemeAlsoAppliedForHint", null, 2131743810, objArr, textView);
                                } else {
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c] = str;
                                    mk9.r("ThemeAlsoDisabledForHint", null, 2131743809, objArr2, textView);
                                }
                                textView.setTypeface(null);
                                v31Var = v31.g(zv1Var, i6bVar, 2750);
                            }
                        }
                    }
                    tL_starGiftUnique = null;
                    if (j == 0) {
                    }
                    gg2.e(this.a).a(zv1Var.a(), false, false);
                    gg2.e(this.a).q(zv1Var.a(), fsb.c(chatTheme2), chatTheme2, true);
                    if (K0()) {
                    }
                    boolean z42 = this.G1;
                    boolean z52 = this.t1;
                    if (z42 != z52) {
                    }
                    z2 = j04Var.a;
                    xv1 xv1Var2 = this.r1;
                    if (z2) {
                    }
                    S0(G0);
                    this.H1 = true;
                    i = zv1Var.i();
                    if (i != null) {
                        z3 = j04Var.a;
                        i6b i6bVar2 = new i6b(getContext(), null, 1, -1, j04Var.e(), zv1Var.getResourceProvider());
                        i6bVar2.c.setVisibility(8);
                        String str2 = i.first_name;
                        TextView textView2 = i6bVar2.b;
                        if (z3) {
                        }
                        textView2.setTypeface(null);
                        v31Var = v31.g(zv1Var, i6bVar2, 2750);
                    }
                }
            }
            j = 0;
            chatTheme = j04Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            }
            tL_starGiftUnique = null;
            if (j == 0) {
            }
            gg2.e(this.a).a(zv1Var.a(), false, false);
            gg2.e(this.a).q(zv1Var.a(), fsb.c(chatTheme2), chatTheme2, true);
            if (K0()) {
            }
            boolean z422 = this.G1;
            boolean z522 = this.t1;
            if (z422 != z522) {
            }
            z2 = j04Var.a;
            xv1 xv1Var22 = this.r1;
            if (z2) {
            }
            S0(G0);
            this.H1 = true;
            i = zv1Var.i();
            if (i != null) {
            }
        }
        dismiss();
        if (v31Var != null) {
            v31Var.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wtb G0() {
        Bitmap bitmap;
        Bitmap bitmap2;
        zv1 zv1Var = this.u1;
        Activity parentActivity = zv1Var != null ? zv1Var.getParentActivity() : null;
        if (parentActivity == null || parentActivity.getWindow() == null || !(parentActivity.getWindow().getDecorView() instanceof FrameLayout)) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) parentActivity.getWindow().getDecorView();
        if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0) {
            return null;
        }
        try {
            bitmap2 = Build.VERSION.SDK_INT >= 26 ? hm.A0(parentActivity.getWindow()) : null;
            if (bitmap2 == null) {
                try {
                    bitmap2 = hm.H3(frameLayout);
                } catch (Throwable th) {
                    bitmap = bitmap2;
                    th = th;
                    fd4.g(th, true);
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
        wtb wtbVar = new wtb(parentActivity);
        wtbVar.setScaleType(ImageView.ScaleType.MATRIX);
        wtbVar.setImageBitmap(bitmap2);
        wtbVar.b(frameLayout.getWidth() / 2.0f, 0.0f, true);
        wtbVar.setRadius(0.0f);
        frameLayout.addView(wtbVar, new FrameLayout.LayoutParams(-1, -1));
        return wtbVar;
    }

    public final void H0() {
        if (!K0()) {
            dismiss();
            return;
        }
        final byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.J0, getContext());
        String M0 = nd6.M0(2131752129, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752130, null);
        alertDialog$Builder.j(nd6.M0(2131752132, null), new fe(this) { // from class: gf2
            public final /* synthetic */ uf2 b;

            {
                this.b = this;
            }

            @Override // fe
            public final void v(ie ieVar2, int i) {
                byte b2 = b;
                uf2 uf2Var = this.b;
                switch (b2) {
                    case 0:
                        uf2Var.F0(false);
                        break;
                    default:
                        uf2Var.dismiss();
                        break;
                }
            }
        });
        final byte b2 = 1;
        alertDialog$Builder.g(nd6.M0(2131752131, null), new fe(this) { // from class: gf2
            public final /* synthetic */ uf2 b;

            {
                this.b = this;
            }

            @Override // fe
            public final void v(ie ieVar2, int i) {
                byte b22 = b2;
                uf2 uf2Var = this.b;
                switch (b22) {
                    case 0:
                        uf2Var.F0(false);
                        break;
                    default:
                        uf2Var.dismiss();
                        break;
                }
            }
        });
        alertDialog$Builder.o();
    }

    public final void I0() {
        try {
            int v0 = brb.v0(brb.Fi, this.J0);
            q49 q49Var = this.y1;
            if (q49Var != null && v0 != this.d2) {
                this.d2 = v0;
                q49Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            ge0 ge0Var = this.m1;
            if (ge0Var != null) {
                int i = brb.j5;
                ge0Var.a(brb.v0(i, this.J0));
                ge0Var.b(brb.v0(i, this.J0));
                ImageView imageView = this.l1;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
            int v02 = brb.v0(brb.h5, this.J0);
            if (v02 != this.e2) {
                this.e2 = v02;
                t0(v02);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void J0() {
        if (this.J || this.H1) {
            return;
        }
        brb.b = false;
        TLRPC.WallPaper wallPaper = K0() ? null : this.r1.g;
        j04 j04Var = this.F1.a;
        boolean z = j04Var.a;
        boolean z2 = this.G1;
        xv1 xv1Var = this.r1;
        if (z) {
            xv1Var.q(null, wallPaper, false, Boolean.valueOf(z2), true);
        } else {
            xv1Var.q(j04Var, wallPaper, false, Boolean.valueOf(z2), true);
        }
        o22 o22Var = this.R1;
        if (o22Var != null) {
            n32 n32Var = o22Var.l2;
            if (n32Var != null) {
                boolean z3 = this.G1;
                lz0 lz0Var = n32Var.w;
                ((ArrayList) lz0Var.e).clear();
                WallpapersListActivity.A0((ArrayList) lz0Var.e, z3);
                lz0Var.f();
            }
            this.R1.I0();
        }
        sf2 sf2Var = this.q1;
        if (sf2Var == null || sf2Var.d == null) {
            return;
        }
        for (int i = 0; i < sf2Var.d.size(); i++) {
            ((tf2) sf2Var.d.get(i)).c = this.G1 ? 1 : 0;
        }
        sf2Var.f();
    }

    public final boolean K0() {
        if (this.F1 == null) {
            return false;
        }
        j04 j04Var = this.P1;
        fsb fsbVar = j04Var != null ? j04Var.c : null;
        if (fsbVar == null) {
            fsbVar = fsb.d("❌");
        }
        j04 j04Var2 = this.F1.a;
        fsb fsbVar2 = j04Var2 != null ? j04Var2.c : null;
        if (fsbVar2 == null) {
            fsbVar2 = fsb.d("❌");
        }
        return !fsb.a(fsbVar, fsbVar2);
    }

    public final void L0() {
        ArrayList arrayList;
        if (this.U1) {
            return;
        }
        gg2 e = gg2.e(this.a);
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            this.U1 = true;
            byte b = 0;
            if (e.f.c) {
                e.o(new qf2(this, e), false);
                return;
            }
            rf2 rf2Var = new rf2(this, e);
            long currentTimeMillis = System.currentTimeMillis();
            fg2 fg2Var = e.f;
            boolean z = currentTimeMillis - fg2Var.b > 7200000;
            if (((ArrayList) fg2Var.d) == null || !fg2Var.c || z) {
                TL_account.Tl_getUniqueGiftChatThemes tl_getUniqueGiftChatThemes = new TL_account.Tl_getUniqueGiftChatThemes();
                fg2 fg2Var2 = e.f;
                tl_getUniqueGiftChatThemes.offset = (String) fg2Var2.e;
                tl_getUniqueGiftChatThemes.hash = fg2Var2.a;
                tl_getUniqueGiftChatThemes.limit = 50;
                ConnectionsManager connectionsManager = e.getConnectionsManager();
                aq3 aq3Var = gg2.s;
                Objects.requireNonNull(aq3Var);
                connectionsManager.sendRequestTyped(tl_getUniqueGiftChatThemes, new vf2(aq3Var, b), new wf2(e, rf2Var, b));
            }
        }
    }

    public final void M0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        tf2 tf2Var = new tf2((j04) arrayList.get(0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        if (!this.O1) {
            j04 j04Var = this.r1.f;
            this.P1 = j04Var;
            if (j04Var != null) {
                j04Var.k();
            }
        }
        arrayList2.add(0, tf2Var);
        if (!this.O1) {
            this.F1 = tf2Var;
        }
        j04 j04Var2 = this.P1;
        fsb fsbVar = j04Var2 != null ? j04Var2.c : null;
        boolean z = false;
        int i = 1;
        while (i < arrayList.size()) {
            j04 j04Var3 = (j04) arrayList.get(i);
            tf2 tf2Var2 = new tf2(j04Var3);
            j04Var3.m(this.a);
            tf2Var2.c = this.G1 ? 1 : 0;
            if (fsb.a(j04Var3.c, fsbVar)) {
                arrayList2.add(1, tf2Var2);
                z = true;
            } else {
                arrayList2.add(tf2Var2);
            }
            i++;
            z = z;
        }
        j04 j04Var4 = this.P1;
        if (j04Var4 != null && !z) {
            tf2 tf2Var3 = new tf2(j04Var4);
            j04Var4.m(this.a);
            tf2Var3.c = this.G1 ? 1 : 0;
            arrayList2.add(1, tf2Var3);
        }
        sf2 sf2Var = this.q1;
        sf2Var.d = arrayList2;
        sf2Var.f();
        this.z1.setVisibility(0);
        if (!this.O1) {
            O0(false);
            this.v1.animate().alpha(1.0f).setDuration(150L).start();
        }
        this.O1 = true;
        V0(true);
    }

    public final void N0() {
        if (this.J || this.H1) {
            return;
        }
        this.I1 = false;
        this.u1.getClass();
        TLRPC.WallPaper wallPaper = K0() ? null : this.p1;
        j04 j04Var = this.F1.a;
        boolean z = j04Var.a;
        boolean z2 = this.G1;
        xv1 xv1Var = this.r1;
        if (z) {
            xv1Var.q(null, wallPaper, true, Boolean.valueOf(z2), false);
        } else {
            xv1Var.q(j04Var, wallPaper, true, Boolean.valueOf(z2), false);
        }
    }

    public final void O0(boolean z) {
        sf2 sf2Var = this.q1;
        ArrayList arrayList = sf2Var.d;
        j04 j04Var = this.P1;
        v66 v66Var = this.w1;
        u99 u99Var = this.v1;
        if (j04Var != null) {
            int i = 0;
            while (true) {
                if (i == arrayList.size()) {
                    i = -1;
                    break;
                } else {
                    if (fsb.a(((tf2) arrayList.get(i)).a.c, this.P1.c)) {
                        this.F1 = (tf2) arrayList.get(i);
                        break;
                    }
                    i++;
                }
            }
            if (i != -1) {
                this.J1 = i;
                sf2Var.E(i);
                if (i > 0 && i < arrayList.size() / 2) {
                    i--;
                }
                int min = Math.min(i, sf2Var.d.size() - 1);
                if (z) {
                    u99Var.A0(min);
                } else {
                    v66Var.g1(min, 0);
                }
            }
        } else {
            this.F1 = (tf2) arrayList.get(0);
            sf2Var.E(0);
            if (z) {
                u99Var.A0(0);
            } else {
                v66Var.g1(0, 0);
            }
        }
        N0();
    }

    public final void P0(boolean z, boolean z2) {
        if (this.G1 != z) {
            this.G1 = z;
            dj1 dj1Var = this.z1;
            q49 q49Var = this.y1;
            if (z2) {
                q49Var.K(z ? q49Var.e[0] : 0);
                if (dj1Var != null) {
                    dj1Var.d();
                    return;
                }
                return;
            }
            int i = z ? q49Var.e[0] - 1 : 0;
            q49Var.I(i, false, true);
            q49Var.K(i);
            if (dj1Var != null) {
                dj1Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q0(boolean z) {
        char c;
        Bitmap bitmap;
        if (this.J || this.b2) {
            return;
        }
        ValueAnimator valueAnimator = this.M1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        zv1 zv1Var = this.u1;
        FrameLayout frameLayout = (FrameLayout) zv1Var.getParentActivity().getWindow().getDecorView();
        FrameLayout frameLayout2 = (FrameLayout) getWindow().getDecorView();
        Window window = zv1Var.getParentActivity().getWindow();
        Window window2 = getWindow();
        byte b = 26;
        if (Build.VERSION.SDK_INT >= 26 && frameLayout2.getWidth() > 0 && frameLayout2.getHeight() > 0) {
            Bitmap A0 = hm.A0(window);
            Bitmap A02 = A0 != null ? hm.A0(window2) : null;
            if (A0 != null) {
                if (A02 != null) {
                    frameLayout.getLocationOnScreen(new int[2]);
                    frameLayout2.getLocationOnScreen(new int[2]);
                    c = 0;
                    bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmap);
                    canvas.drawBitmap(A0, r6[0] - r13[0], r6[1] - r13[1], (Paint) null);
                    canvas.drawBitmap(A02, 0.0f, 0.0f, (Paint) null);
                    A0.recycle();
                    A02.recycle();
                    dj1 dj1Var = this.z1;
                    if (bitmap == null) {
                        wtb.a(bitmap, null, dj1Var);
                    } else {
                        bitmap = Bitmap.createBitmap(frameLayout2.getWidth(), frameLayout2.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap);
                        dj1Var.setAlpha(0.0f);
                        frameLayout.draw(canvas2);
                        frameLayout2.draw(canvas2);
                        dj1Var.setAlpha(1.0f);
                    }
                    dj1Var.getLocationInWindow(new int[2]);
                    float measuredWidth = (dj1Var.getMeasuredWidth() / 2.0f) + r3[c];
                    float measuredHeight = (dj1Var.getMeasuredHeight() / 2.0f) + r3[1];
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    qy1 qy1Var = wtb.x;
                    float max = Math.max(measuredWidth, width - measuredWidth);
                    float max2 = Math.max(measuredHeight, height - measuredHeight);
                    float sqrt = ((float) Math.sqrt((max2 * max2) + (max * max))) / 0.6f;
                    wtb wtbVar = new wtb(getContext());
                    wtbVar.setScaleType(ImageView.ScaleType.MATRIX);
                    wtbVar.setImageBitmap(bitmap);
                    wtbVar.b(measuredWidth, measuredHeight, z);
                    ColorFilter colorFilter = this.y1.getColorFilter();
                    wtbVar.n = dj1Var;
                    wtbVar.r = colorFilter;
                    wtbVar.setRadius(!z ? 0.0f : sqrt);
                    this.K1 = wtbVar;
                    wtbVar.setOnTouchListener(new a12((byte) 4));
                    this.L1 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M1 = ofFloat;
                    ofFloat.addUpdateListener(new if2(this, wtbVar, sqrt, z));
                    this.M1.addListener(new c91(this, b));
                    this.M1.setDuration(400L);
                    this.M1.setInterpolator(mu3.e);
                    this.M1.start();
                    frameLayout2.addView(this.K1, new ViewGroup.LayoutParams(-1, -1));
                    hm.c3(new zdc((byte) 12, this, z));
                }
                A0.recycle();
            }
        }
        c = 0;
        bitmap = null;
        dj1 dj1Var2 = this.z1;
        if (bitmap == null) {
        }
        dj1Var2.getLocationInWindow(new int[2]);
        float measuredWidth2 = (dj1Var2.getMeasuredWidth() / 2.0f) + r3[c];
        float measuredHeight2 = (dj1Var2.getMeasuredHeight() / 2.0f) + r3[1];
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        qy1 qy1Var2 = wtb.x;
        float max3 = Math.max(measuredWidth2, width2 - measuredWidth2);
        float max22 = Math.max(measuredHeight2, height2 - measuredHeight2);
        float sqrt2 = ((float) Math.sqrt((max22 * max22) + (max3 * max3))) / 0.6f;
        wtb wtbVar2 = new wtb(getContext());
        wtbVar2.setScaleType(ImageView.ScaleType.MATRIX);
        wtbVar2.setImageBitmap(bitmap);
        wtbVar2.b(measuredWidth2, measuredHeight2, z);
        ColorFilter colorFilter2 = this.y1.getColorFilter();
        wtbVar2.n = dj1Var2;
        wtbVar2.r = colorFilter2;
        wtbVar2.setRadius(!z ? 0.0f : sqrt2);
        this.K1 = wtbVar2;
        wtbVar2.setOnTouchListener(new a12((byte) 4));
        this.L1 = 0.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.M1 = ofFloat2;
        ofFloat2.addUpdateListener(new if2(this, wtbVar2, sqrt2, z));
        this.M1.addListener(new c91(this, b));
        this.M1.setDuration(400L);
        this.M1.setInterpolator(mu3.e);
        this.M1.start();
        frameLayout2.addView(this.K1, new ViewGroup.LayoutParams(-1, -1));
        hm.c3(new zdc((byte) 12, this, z));
    }

    public final void R0(stb stbVar) {
        ch0 ch0Var = new ch0();
        ch0Var.a = true;
        zv1 zv1Var = this.u1;
        stbVar.a.a = zv1Var.getResourceProvider();
        stbVar.r1 = new of2(this);
        ch0Var.c = new kd((byte) 24);
        ch0Var.d = new df2(this, (byte) 5);
        ch0Var.b = new df2(this, (byte) 6);
        ch0Var.e = true;
        this.Q1 = stbVar;
        zv1Var.showAsSheet(stbVar, ch0Var);
    }

    @Override // my0
    public final ArrayList S() {
        hf2 hf2Var = new hf2(this);
        ArrayList arrayList = new ArrayList();
        if (this.u1.w7) {
            e eVar = this.Q1;
            if (eVar instanceof stb) {
                arrayList.addAll(((stb) eVar).U0());
                return arrayList;
            }
        }
        o22 o22Var = this.R1;
        if (o22Var != null) {
            arrayList.addAll(o22Var.S());
        }
        int i = 0;
        arrayList.add(new csb((View) null, 32, (Class[]) null, (Paint) null, new Drawable[]{this.s0}, hf2Var, brb.h5));
        int i2 = brb.Fi;
        View view = this.B1;
        arrayList.add(new csb(view, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(view, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Hi));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((csb) obj).n = this.r1;
        }
        return arrayList;
    }

    public final void T0(arb arbVar) {
        if (arbVar == null || arbVar == brb.I) {
            return;
        }
        this.b2 = true;
        try {
            op7.e().k(op7.w4, arbVar, Boolean.FALSE, null, -1);
        } finally {
            this.b2 = false;
        }
    }

    public final void U0() {
        TextView textView = this.o1;
        if (textView != null) {
            asb.X(textView, brb.p5, this.J0);
            int L = hm.L(6.0f);
            int i = brb.Fi;
            int p = co2.p(brb.v0(i, this.J0), 76);
            hg0 i0 = brb.i0(L, L, L, L, 0, p, p);
            wrb g = asb.g(i, 76);
            wqb wqbVar = this.J0;
            textView.setBackground(i0);
            asb.j(textView, i0, null, g, wqbVar);
        }
        TextView textView2 = this.n1;
        if (textView2 != null) {
            int i2 = brb.p7;
            asb.X(textView2, i2, this.J0);
            int L2 = hm.L(6.0f);
            int p2 = co2.p(brb.v0(i2, this.J0), 76);
            hg0 i02 = brb.i0(L2, L2, L2, L2, 0, p2, p2);
            wrb g2 = asb.g(i2, 76);
            wqb wqbVar2 = this.J0;
            textView2.setBackground(i02);
            asb.j(textView2, i02, null, g2, wqbVar2);
        }
        int i3 = brb.j5;
        hg0 f0 = brb.f0(co2.p(brb.v0(i3, this.J0), 30), 1, -1);
        wrb g3 = asb.g(i3, 30);
        wqb wqbVar3 = this.J0;
        ImageView imageView = this.l1;
        asb.R(imageView, f0, null, g3, wqbVar3);
        int v0 = brb.v0(i3, this.J0);
        ge0 ge0Var = this.m1;
        ge0Var.a(v0);
        ge0Var.b(brb.v0(i3, this.J0));
        imageView.invalidate();
        int i4 = brb.Fi;
        asb.R(this.z1, brb.f0(co2.p(brb.v0(i4, this.J0), 30), 1, -1), null, asb.g(i4, 30), this.J0);
        int i5 = brb.m5;
        wqb wqbVar4 = this.J0;
        TextView textView3 = this.E1;
        asb.X(textView3, i5, wqbVar4);
        int L3 = hm.L(6.0f);
        int p3 = co2.p(brb.v0(i4, this.J0), 76);
        asb.R(textView3, brb.i0(L3, L3, L3, L3, 0, p3, p3), null, asb.g(i4, 76), this.J0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.view.View, jo] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V0(boolean z) {
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus;
        ?? r17;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        j04 j04Var;
        zv1 zv1Var = this.u1;
        TLRPC.Chat chat = zv1Var.e;
        byte b = 0;
        if (chat != null && !this.W1 && !this.X1 && this.Y1 == null) {
            this.W1 = true;
            zv1Var.getMessagesController().H0().a(zv1Var.a(), new ef2(this, b));
        }
        boolean z4 = this.O1;
        xl4 xl4Var = this.x1;
        ge0 ge0Var = this.m1;
        TextView textView = this.o1;
        ?? r10 = this.D1;
        TextView textView2 = this.n1;
        TextView textView3 = this.E1;
        View view = this.B1;
        jo joVar = this.C1;
        if (!z4) {
            ge0Var.c(z, 1.0f);
            view.setEnabled(false);
            hm.T3(textView3, false, 0.9f, false, z);
            hm.T3(textView2, false, 0.9f, false, z);
            hm.T3(view, false, 1.0f, false, z);
            hm.T3(joVar, false, 0.9f, false, z);
            hm.T3(r10, false, 0.9f, false, z);
            hm.T3(textView, false, 0.9f, false, z);
            hm.T3(xl4Var, true, 1.0f, true, z);
            return;
        }
        hm.T3(xl4Var, false, 1.0f, true, z);
        if (!K0()) {
            ge0Var.c(z, 1.0f);
            view.setEnabled(false);
            hm.T3(textView3, true, 0.9f, false, z);
            hm.T3(textView2, true, 0.9f, false, z);
            hm.T3(view, false, 1.0f, false, z);
            hm.T3(joVar, false, 0.9f, false, z);
            hm.T3(r10, false, 0.9f, false, z);
            hm.T3(textView, false, 0.9f, false, z);
            return;
        }
        ge0Var.c(z, 0.0f);
        view.setEnabled(true);
        tf2 tf2Var = this.F1;
        if (tf2Var == null || (j04Var = tf2Var.a) == null || !j04Var.a) {
            joVar.setText(nd6.M0(2131752180, null));
            if (chat != null && (tL_premium_boostsStatus = this.Y1) != null && tL_premium_boostsStatus.level < zv1Var.getMessagesController().m4.n2.f()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                do2 do2Var = this.V1;
                if (do2Var == null) {
                    do2Var = new do2(R.drawable.mini_switch_lock, 0);
                    this.V1 = do2Var;
                    do2Var.n = 1;
                }
                spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
                r17 = 1;
                spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.G(zv1Var.getMessagesController().m4.n2.f(), "ReactionLevelRequiredBtn", new Object[0]));
                r10.setText(spannableStringBuilder);
                z2 = true;
                z3 = (z || joVar.getAlpha() <= 0.8f) ? false : r17;
                valueAnimator = this.a2;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.a2 = null;
                }
                if (z3) {
                    this.Z1 = z2 ? 1.0f : 0.0f;
                    joVar.setTranslationY((-hm.L(7.0f)) * this.Z1);
                } else {
                    float f = this.Z1;
                    float f3 = z2 ? 1.0f : 0.0f;
                    float[] fArr = new float[2];
                    fArr[0] = f;
                    fArr[r17] = f3;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    this.a2 = ofFloat;
                    ofFloat.addUpdateListener(new ft1(this, (byte) 11));
                    this.a2.addListener(new y7((byte) 20, (Object) this, z2));
                    this.a2.start();
                }
                hm.T3(textView3, false, 0.9f, false, z);
                hm.T3(textView2, false, 0.9f, false, z);
                boolean z5 = r17;
                hm.T3(view, z5, 1.0f, false, z);
                hm.T3(joVar, z5, 0.9f, false, z);
                hm.S3(r10, z2, 0.9f, false, 0.7f, z, null);
                hm.T3(textView, z5, 0.9f, false, z);
            }
        } else {
            joVar.setText(nd6.M0(2131752147, null));
        }
        r17 = 1;
        z2 = false;
        if (z) {
        }
        valueAnimator = this.a2;
        if (valueAnimator != null) {
        }
        if (z3) {
        }
        hm.T3(textView3, false, 0.9f, false, z);
        hm.T3(textView2, false, 0.9f, false, z);
        boolean z52 = r17;
        hm.T3(view, z52, 1.0f, false, z);
        hm.T3(joVar, z52, 0.9f, false, z);
        hm.S3(r10, z2, 0.9f, false, 0.7f, z, null);
        hm.T3(textView, z52, 0.9f, false, z);
    }

    @Override // my0
    public final boolean d0(MotionEvent motionEvent) {
        if (motionEvent == null || !K0()) {
            return false;
        }
        int x = (int) motionEvent.getX();
        if (((int) motionEvent.getY()) >= this.b.getTop() && x >= this.b.getLeft() && x <= this.b.getRight()) {
            return false;
        }
        this.u1.getFragmentView().dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            op7.f(this.a).d(new df2(this, (byte) 0));
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        op7.e().n(this, op7.l4);
        super.dismiss();
        this.u1.getClass();
        boolean z = this.H1;
        boolean z2 = this.t1;
        wtb G0 = (z || this.G1 == z2) ? null : G0();
        if (!this.H1) {
            xv1 xv1Var = this.r1;
            TLRPC.WallPaper wallPaper = xv1Var.g;
            if (wallPaper == null) {
                wallPaper = this.p1;
            }
            xv1Var.q(this.s1, wallPaper, G0 == null, Boolean.valueOf(z2), false);
        }
        if (this.G1 != z2) {
            arb E0 = brb.I.o() == z2 ? brb.I : E0(z2);
            if (this.c2) {
                T0(E0);
            } else {
                brb.t(E0, false, z2);
            }
        }
        this.c2 = false;
        S0(G0);
    }

    @Override // my0
    public final void e0(float f) {
        fi5 fi5Var = this.N1;
        if (fi5Var != null) {
            fi5Var.a();
        }
    }

    @Override // my0, android.app.Dialog
    public final void onBackPressed() {
        H0();
    }

    @Override // my0, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ArrayList arrayList;
        super.onCreate(bundle);
        gg2 e = gg2.e(this.a);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        op7.e().b(this, op7.l4);
        this.H1 = false;
        byte b = 7;
        if (!e.f.c || (arrayList = e.b) == null || arrayList.isEmpty()) {
            L0();
        } else {
            M0(e.d(7));
        }
        if (this.u1.i() == null || rha.a1 <= 0 || this.u1.i().self) {
            return;
        }
        rha.a1--;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("dayNightThemeSwitchHintCount", rha.a1).apply();
        fi5 fi5Var = new fi5(9, this.u1.getResourceProvider(), getContext(), false);
        this.N1 = fi5Var;
        fi5Var.setVisibility(4);
        this.N1.setShowingDuration(5000L);
        this.N1.setBottomOffset(-hm.L(8.0f));
        boolean z = this.G1;
        fi5 fi5Var2 = this.N1;
        if (z) {
            fi5Var2.setText(hm.S2(nd6.a0("ChatThemeDaySwitchTooltip", null, 2131752136, new Object[0])));
        } else {
            fi5Var2.setText(hm.S2(nd6.a0("ChatThemeNightSwitchTooltip", null, 2131752133, new Object[0])));
        }
        hm.d3(new df2(this, b), 1500L);
        this.c.addView(this.N1, dve.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
    }

    @Override // my0
    public final void q0() {
        int v0;
        super.q0();
        I0();
        try {
            if (Build.VERSION.SDK_INT < 30 || this.G0 != -1 || this.H0 == (v0 = brb.v0(brb.i5, this.J0))) {
                return;
            }
            this.H0 = v0;
            hm.o3(this, v0, false, null);
            hm.i3(this, ((double) hm.B(v0)) > 0.721d);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // my0
    public final void z(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.i5));
    }
}
