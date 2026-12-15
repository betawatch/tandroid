// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class i1d extends tjc implements nv7 {
    public static Typeface d1;
    public LinearLayout A0;
    public jo B0;
    public jo C0;
    public s1d D0;
    public View E;
    public z0d E0;
    public n4b F;
    public float F0;
    public boolean G;
    public float G0;
    public qyb H0;
    public float I0;
    public o61 J0;
    public o61 K0;
    public b L0;
    public t85 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public f0d S;
    public ValueAnimator S0;
    public t0d T;
    public FrameLayout U;
    public iva U0;
    public TextView V;
    public m89 V0;
    public FrameLayout W;
    public int W0;
    public TextView X;
    public FrameLayout Y;
    public TextView Z;
    public SpannableString Z0;
    public FrameLayout a0;
    public boolean a1;
    public TextView b0;
    public boolean b1;
    public k5d c0;
    public f33 c1;
    public boolean d0;
    public w0d e;
    public u0d f;
    public fd6 f0;
    public u0d g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public ctc m0;
    public x0d n;
    public FrameLayout n0;
    public c4d o0;
    public n3d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public f0d t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public rs1 x0;
    public FrameLayout y;
    public e1d y0;
    public final aua w = new aua((Object) this, (byte) 16);
    public final gw3 x = new gw3(this, 3);
    public final Rect H = new Rect();
    public final Matrix I = new Matrix();
    public final Matrix J = new Matrix();
    public final Matrix K = new Matrix();
    public final float[] L = new float[8];
    public final float[] M = new float[8];
    public final float[] N = new float[8];
    public final int[] O = new int[2];
    public final int[] P = new int[2];
    public final int[] Q = new int[2];
    public final int[] R = new int[2];
    public final pzc e0 = new pzc(this, 5);
    public int k0 = 0;
    public String q0 = "";
    public final wjc[] z0 = new wjc[2];
    public final pzc O0 = new pzc(this, 6);
    public final pzc T0 = new pzc(this, 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [dtc, i0d] */
    public static void M0(Context context, int i, TL_wallet.walletTransaction wallettransaction, smc smcVar, qmc qmcVar, byte[] bArr, ki2 ki2Var, yxb yxbVar) {
        TL_wallet.nftItem nftitem;
        xr7[] xr7VarArr;
        View[] viewArr;
        qmc qmcVar2;
        LinearLayout l0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                s4b s4bVar = new s4b(context, i, 0L, yxbVar, null);
                s4bVar.d3 = wallettransaction;
                w18 c = w18.c(wallettransaction);
                s4bVar.W1.setStatusPill(c != null ? c.e() : null);
                s4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                s4bVar.show();
                return;
            }
        }
        xr7[] xr7VarArr2 = new xr7[1];
        View[] viewArr2 = new View[1];
        b H = c.D(i).H();
        ArrayList arrayList = new ArrayList(H.c);
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (arrayList.get(i2) == wallettransaction || c.A0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                break;
            } else {
                i2++;
            }
        }
        if (smcVar == null && ki2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? i0dVar = new i0d(context, yxbVar, arrayList, H, i, rect, viewArr);
            i0dVar.setPosition(i2);
            xr7VarArr = xr7VarArr2;
            i0dVar.setAdapter(new j0d(arrayList, context, yxbVar, rect, i, xr7VarArr2));
            qmcVar2 = qmcVar;
            l0 = i0dVar;
        } else {
            xr7VarArr = xr7VarArr2;
            viewArr = viewArr2;
            qmcVar2 = qmcVar;
            l0 = l0(context, i, wallettransaction, smcVar, qmcVar, bArr, ki2Var, yxbVar, xr7VarArr, false);
        }
        xr7[] xr7VarArr3 = xr7VarArr;
        k0d k0dVar = new k0d(context, l0, yxbVar, l0, viewArr, context);
        xr7VarArr3[0] = k0dVar;
        if ((l0 instanceof dtc) && qmcVar2 != null) {
            k0dVar.n(new xxc(qmcVar2, wallettransaction, (byte) 7));
        }
        xr7VarArr3[0].r0(smcVar != null);
        xr7 xr7Var = xr7VarArr3[0];
        xr7Var.R0 = false;
        xr7Var.show();
    }

    public static void O0(Context context, yxb yxbVar) {
        vy0 g = ps9.g(1, yxbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(16.0f);
        int i = cyb.b5;
        Drawable Y = cyb.Y(M, cyb.u0(i, yxbVar));
        azb M2 = ezb.M(i);
        frameLayout.setBackground(Y);
        ezb.j(frameLayout, Y, M2, null, yxbVar);
        frameLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, h3f.c(-2.0f, -1));
        linearLayout.addView(new o2d(rv7.p2, context, false), h3f.t(rv7.p2, rv7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131742649, null));
        ezb.X(textView, cyb.d5, yxbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = ct8.m(linearLayout, textView, h3f.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(hi6.M0(2131742648, null));
        int i2 = cyb.t6;
        ezb.X(m, i2, yxbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(m, h3f.t(-1, -2, 1, 0, 0, 0, 24));
        b1d b1dVar = new b1d(context, yxbVar);
        b1dVar.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        b1dVar.a(R.drawable.wallet_learn_instant, hi6.M0(2131742552, null), hi6.M0(2131742551, null));
        linearLayout.addView(b1dVar, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        b1d b1dVar2 = new b1d(context, yxbVar);
        b1dVar2.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        b1dVar2.a(R.drawable.wallet_learn_fees, hi6.M0(2131742620, null), hi6.M0(2131742619, null));
        linearLayout.addView(b1dVar2, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        b1d b1dVar3 = new b1d(context, yxbVar);
        b1dVar3.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        b1dVar3.a(R.drawable.wallet_learn_verified, hi6.M0(2131742735, null), hi6.M0(2131742734, null));
        linearLayout.addView(b1dVar3, h3f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        o61 i3 = j4c.i(24, yxbVar, context, true);
        i3.setText(hi6.M0(2131742653, null));
        linearLayout.addView(i3, h3f.t(-1, 48, 1, 0, 0, 0, 0));
        r9f.b(i3, 0.02f, 1.1f);
        fd6 fd6Var = new fd6(context, null);
        ezb.X(fd6Var, i2, yxbVar);
        fd6Var.setTextSize(1, 13.0f);
        fd6Var.setGravity(17);
        fd6Var.setText(Z0(hi6.M0(2131742477, null), cyb.Rc, yxbVar, new jh1(context, (byte) 26)));
        linearLayout.addView(fd6Var, h3f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        g.N = frameLayout;
        vy0[] vy0VarArr = {g};
        vy0VarArr[0].n0(true);
        vy0VarArr[0].G();
        i3.setOnClickListener(new g5(vy0VarArr, (byte) 8));
        vy0VarArr[0].show();
    }

    public static void P0(int i, yxb yxbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            Q0(context, i, y, true, null, yxbVar);
        }
    }

    public static void Q0(Context context, final int i, String str, final boolean z, final ua8 ua8Var, final yxb yxbVar) {
        final vy0 vy0Var = new vy0(1, yxbVar, context, false);
        vy0Var.o0(-12207881);
        vy0Var.H(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new h1d());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, h3f.f(-2.0f, -1, 55, bm.M(12.0f), bm.M(30.0f), bm.M(12.0f), bm.M(12.0f) + bm.n));
        g1d g1dVar = new g1d(context, str);
        if (!z) {
            g1dVar.b.setText(hi6.M0(2131746142, null));
        }
        linearLayout.addView(g1dVar, h3f.r(rv7.K4, rv7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(hi6.M0(2131742574, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(textView, h3f.t(-1, -2, 1, 24, 0, 24, 20));
        final o61 o61Var = new o61(null, context, true);
        o61Var.setRoundRadius(24);
        o61Var.setColor(-1);
        o61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new ip2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) hi6.M0(2131742733, null));
        } else {
            ip2 ip2Var = new ip2(R.drawable.mini_gram_24, 0);
            ip2Var.c(bm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) hi6.M0(2131742550, null));
        }
        o61Var.setText(spannableStringBuilder);
        linearLayout.addView(o61Var, h3f.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            o61Var.setVisibility(ua8Var != null ? 0 : 8);
        }
        View k = io4.k(context, R.drawable.ic_close_white);
        k.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        k.setContentDescription(hi6.M0(2131752000, null));
        r9f.a(k);
        frameLayout.addView(k, h3f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        vy0Var.N = frameLayout;
        vy0Var.w = true;
        vy0Var.t0 = false;
        vy0Var.u0 = false;
        vy0Var.H(-12207881);
        k.setOnClickListener(new lh(vy0Var, (byte) 7));
        g1dVar.f = new ix2(str, b);
        vy0Var.show();
        vy0Var.t0(-12207881);
        bm.r3(vy0Var, -12207881, false, null);
        bm.l3(vy0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && vy0Var.getWindow() != null) {
            vy0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        o61Var.setOnClickListener(new View.OnClickListener() { // from class: rzc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                vy0 vy0Var2 = vy0Var;
                if (!z2) {
                    vy0Var2.dismiss();
                    ua8Var.run();
                    return;
                }
                o61 o61Var2 = o61Var;
                if (o61Var2.R) {
                    return;
                }
                o61Var2.setLoading(true);
                xzc xzcVar = new xzc(o61Var2, vy0Var2, yxbVar, (byte) 0);
                int i2 = i;
                c D = c.D(i2);
                D.E0(new k2c(i2, xzcVar, D, (byte) 4));
            }
        });
    }

    public static SpannableStringBuilder Z0(String str, int i, yxb yxbVar, Runnable runnable) {
        int i2;
        int i3;
        int indexOf = str.indexOf("**");
        int indexOf2 = str.indexOf("**", indexOf + 1);
        String replace = str.replace("**", "");
        if (indexOf < 0 || indexOf2 < 0 || (i3 = indexOf2 - indexOf) <= 2) {
            indexOf = -1;
            i2 = 0;
        } else {
            i2 = i3 - 2;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(replace);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new th1(i, yxbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void h1(wjc wjcVar, boolean z) {
        boolean canScrollVertically = wjcVar.canScrollVertically(-1);
        wjcVar.h3.O(z);
        wjcVar.d0();
        if (canScrollVertically) {
            return;
        }
        wjcVar.g3.g1(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x054e  */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout l0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, smc smcVar, qmc qmcVar, byte[] bArr, ki2 ki2Var, yxb yxbVar, xr7[] xr7VarArr, boolean z) {
        String y;
        String str;
        l0d l0dVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        byte b;
        jtb jtbVar;
        SpannableString[] spannableStringArr;
        boolean[] zArr;
        LinearLayout linearLayout;
        final String[] strArr;
        TL_wallet.walletTransaction wallettransaction2;
        ImageView imageView2;
        TextView[] textViewArr;
        m0d m0dVar;
        int i3;
        o0d o0dVar;
        final xr7[] xr7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        final yxb yxbVar2 = yxbVar;
        boolean z2 = smcVar != null;
        final ?? i4 = ps9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        i4.addView(frameLayout, h3f.o(-1, 56));
        int i5 = cyb.A6;
        cyb.u0(i5, yxbVar2);
        int i6 = cyb.c6;
        int u0 = cyb.u0(i6, yxbVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ezb.s(imageView3, i5, yxbVar2, mode);
        wv9 c0 = cyb.c0(u0, 1, -1);
        azb M = ezb.M(i6);
        imageView3.setBackground(c0);
        ezb.j(imageView3, c0, null, M, yxbVar2);
        imageView3.setContentDescription(hi6.M0(2131752000, null));
        frameLayout.addView(imageView3, h3f.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        ezb.s(imageView4, i5, yxbVar2, mode);
        wv9 c02 = cyb.c0(u0, 1, -1);
        azb M2 = ezb.M(i6);
        imageView4.setBackground(c02);
        ezb.j(imageView4, c02, null, M2, yxbVar2);
        imageView4.setContentDescription(hi6.M0(2131754834, null));
        imageView4.setVisibility(smcVar != null ? 8 : 0);
        frameLayout.addView(imageView4, h3f.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        i4.addView(linearLayout2, h3f.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        o2d o2dVar = new o2d(rv7.E1, context, z);
        o2dVar.setTag(o2d.class);
        linearLayout2.addView(o2dVar, h3f.t(rv7.E1, rv7.E1, 1, 0, 0, 0, -8));
        l0d l0dVar2 = new l0d(context);
        l0dVar2.setSingleLine(true);
        l0dVar2.setGravity(17);
        l0dVar2.setIncludeFontPadding(false);
        l0dVar2.setTextSize(1, 40.0f);
        l0dVar2.setTypeface(bm.o());
        linearLayout2.addView(l0dVar2, h3f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i7 = cyb.t6;
        ezb.X(textView2, i7, yxbVar2);
        linearLayout2.addView(textView2, h3f.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(cyb.I(bm.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, h3f.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, h3f.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(hi6.M0(2131742633, null));
            zu2.s(textView3, i5, yxbVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, h3f.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            mf0 mf0Var = new mf0(context);
            mf0Var.setRoundRadius(bm.M(12.0f));
            mf0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            ezb.x(mf0Var, mutate, i7, yxbVar2, mode);
            st5 c = bo2.c(nftitem, false);
            if (c != null) {
                mf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                mf0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(mf0Var, h3f.r(rv7.E1, rv7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? hi6.M0(2131742729, null) : nftitem.name);
            zu2.s(textView4, i5, yxbVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, h3f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (smcVar != null) {
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            kza kzaVar = new kza(yxbVar2, context, false);
                            kzaVar.r = false;
                            kzaVar.setTextSize(1, 15.0f);
                            ezb.X(kzaVar, i5, yxbVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i8 = 0;
                            for (int i9 = 25; i8 < i9; i9 = 25) {
                                sb.append("a");
                                i8++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            vwb vwbVar = new vwb();
                            vwbVar.a |= 256;
                            spannableString.setSpan(new wwb(vwbVar, 0), 0, spannableString.length(), 33);
                            kzaVar.setText(spannableString);
                            z97 z97Var = new z97(0, false, false, null);
                            z97Var.x = false;
                            z97Var.w = Integer.valueOf(cyb.u0(cyb.Sl, yxbVar2));
                            kzaVar.setBackground(z97Var);
                            kzaVar.setPadding(bm.M(19.0f), bm.M(6.0f), bm.M(15.0f), bm.M(11.0f));
                            linearLayout2.addView(kzaVar, h3f.t(-2, -2, 1, 32, 15, 32, 0));
                            r9f.a(kzaVar);
                            i2 = 1;
                            l0dVar = l0dVar2;
                            textView = textView2;
                            imageView = imageView4;
                            b = 8;
                            yxbVar2 = yxbVar;
                            kzaVar.setOnClickListener(new g93(new boolean[]{false}, xr7VarArr, yxbVar, kzaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            jtb jtbVar2 = new jtb(context, yxbVar2);
                            i4.addView(jtbVar2, h3f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (smcVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = bm.M(22.0f);
                                int M4 = bm.M(22.0f);
                                int i10 = cyb.U6;
                                ShapeDrawable Z = cyb.Z(M3, M4, cyb.u0(i10, yxbVar2));
                                azb M5 = ezb.M(i10);
                                frameLayout3.setBackground(Z);
                                ezb.j(frameLayout3, Z, M5, null, yxbVar2);
                                final xxc xxcVar = new xxc(textViewArr2, spannableStringArr2, b);
                                final Runnable[] runnableArr = new Runnable[1];
                                yxb yxbVar3 = yxbVar2;
                                final kl0 kl0Var = new kl0(runnableArr, textViewArr2, i, yxbVar3, wallettransaction, strArr2, zArr2, bArr);
                                jtbVar = jtbVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                m0d m0dVar2 = new m0d(context, yxbVar3);
                                m0dVar2.setHint(hi6.M0(2131742592, null));
                                m0dVar2.setText(strArr2[0]);
                                m0dVar2.setPadding(bm.M(16.0f), bm.M(f), bm.M(64.0f), bm.M(12.0f));
                                int i11 = cyb.A6;
                                ezb.X(m0dVar2, i11, yxbVar3);
                                azb K = ezb.K(0.65f, i11);
                                spannableStringArr = spannableStringArr2;
                                ezb.n(m0dVar2, 1, K.a, -1, 2, K.d, yxbVar);
                                yxbVar2 = yxbVar;
                                m0dVar2.setMaxLines(4);
                                frameLayout3.addView(m0dVar2, h3f.d(-1, -2.0f, rv7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                m0dVar2.addTextChangedListener(new n0d(strArr2, xxcVar, runnableArr, kl0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = i4;
                                    m0dVar = m0dVar2;
                                    imageView2 = imageView3;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    r9f.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, h3f.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    ezb.s(imageView6, zArr2[0] ? cyb.xi : cyb.t6, yxbVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i12 = cyb.c6;
                                    strArr = strArr2;
                                    wv9 c03 = cyb.c0(cyb.u0(i12, yxbVar2), 1, -1);
                                    azb M6 = ezb.M(i12);
                                    imageView6.setBackground(c03);
                                    ezb.j(imageView6, c03, null, M6, yxbVar2);
                                    final um5[] um5VarArr = new um5[1];
                                    m0dVar = m0dVar2;
                                    imageView2 = imageView3;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: zzc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new ea1(imageView6, new AtomicBoolean(), zArr3, yxbVar2, (byte) 1));
                                            duration.setInterpolator(f73.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            um5[] um5VarArr2 = um5VarArr;
                                            um5 um5Var = um5VarArr2[0];
                                            if (um5Var != null) {
                                                um5Var.f(true);
                                                um5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = i4;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                um5 um5Var2 = new um5(context, 3);
                                                um5VarArr2[0] = um5Var2;
                                                um5Var2.s();
                                                um5Var2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                                                um5Var2.u(hi6.M0(zArr3[0] ? 2131742580 : 2131742575, null));
                                                um5Var2.setTranslationY(-(bm.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                um5Var2.p(1.0f, -bm.M(26.0f));
                                                um5Var2.r(20.0f);
                                                um5Var2.t(bm.M(12.0f), bm.M(4.0f), cyb.p1(0.25f, -16777216));
                                                frameLayout5.addView(um5Var2, h3f.e(-1, rv7.d3, 87));
                                                um5Var2.w();
                                                um5Var2.r0 = new oh(um5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            xxcVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            kl0 kl0Var2 = kl0Var;
                                            bm.r(kl0Var2);
                                            bm.g3(kl0Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = i4;
                                    viewGroup = frameLayout3;
                                    yxbVar2 = yxbVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, h3f.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, h3f.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                jtbVar = jtbVar2;
                                spannableStringArr = spannableStringArr2;
                                zArr = zArr2;
                                linearLayout = i4;
                                strArr = strArr2;
                                wallettransaction2 = wallettransaction;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                m0dVar = null;
                            }
                            o61 i13 = j4c.i(24, yxbVar2, context, true);
                            i13.setText(hi6.M0(2131747473, null));
                            linearLayout.addView(i13, h3f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b2 = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            lm5 lm5Var = new lm5(linearLayout, l0dVar, textView, xr7VarArr, yxbVar2, i, jtbVar, smcVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new xxc(lm5Var, wallettransactionArr, (byte) 9));
                            lm5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                o0dVar = null;
                            } else {
                                i3 = i;
                                o0d o0dVar2 = new o0d(i3, wallettransactionArr, lm5Var);
                                if (wallettransaction2.preview) {
                                    c D = c.D(i3);
                                    String str2 = wallettransaction2.id;
                                    xt7 xt7Var = new xt7((Object) wallettransaction2, (Object) lm5Var, (Object) wallettransactionArr, (byte) 14);
                                    HashMap hashMap = D.O;
                                    b bVar = D.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i14 = 0;
                                        while (i14 < size) {
                                            Object obj = arrayList.get(i14);
                                            i14++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                xt7Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        xt7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        TL_wallet.getTransactionsByIDs gettransactionsbyids = new TL_wallet.getTransactionsByIDs();
                                        gettransactionsbyids.id.add(str2);
                                        ConnectionsManager.getInstance(D.a).sendRequestTyped(gettransactionsbyids, new tc(b2), new p((Object) D, (Object) xt7Var, (Object) str2, (byte) 15));
                                    }
                                }
                                o0dVar = o0dVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new p0d(lm5Var, wallettransactionArr, o0dVar, i3, qmcVar, xr7VarArr, strArr3, zArr3));
                            if (smcVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                i13.setText(hi6.V(null, null, 2131742554, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? hi6.M0(2131742729, null) : wallettransaction2.nft.name : c.w(Math.abs(wallettransaction2.amount), false)));
                                xr7VarArr2 = xr7VarArr;
                                i13.setOnClickListener(new mc5(i13, m0dVar, smcVar, strArr3, zArr3, xr7VarArr2, yxbVar, (byte) 2));
                            } else {
                                xr7VarArr2 = xr7VarArr;
                                if (ki2Var != null) {
                                    i13.setText(hi6.M0(2131742593, null));
                                    i13.setOnClickListener(new fsb(ki2Var, xr7VarArr2, (byte) 20));
                                } else {
                                    i13.setOnClickListener(new View.OnClickListener() { // from class: yzc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b2;
                                            xr7[] xr7VarArr3 = xr7VarArr2;
                                            switch (b3) {
                                                case 0:
                                                    xr7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    xr7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b3 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: yzc
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b32 = b3;
                                    xr7[] xr7VarArr3 = xr7VarArr2;
                                    switch (b32) {
                                        case 0:
                                            xr7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            xr7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new ve(xr7VarArr2, yxbVar, imageView7, i, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        kza kzaVar2 = new kza(context);
                        kzaVar2.setTextSize(1, 15.0f);
                        ezb.X(kzaVar2, i5, yxbVar2);
                        f = 11.0f;
                        kzaVar2.setText(qy3.m(wallettransaction.comment, kzaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        kzaVar2.setTextIsSelectable(true);
                        z97 z97Var2 = new z97(0, false, false, null);
                        z97Var2.x = false;
                        z97Var2.w = Integer.valueOf(cyb.u0(cyb.Sl, yxbVar2));
                        kzaVar2.setBackground(z97Var2);
                        kzaVar2.setPadding(bm.M(19.0f), bm.M(9.0f), bm.M(15.0f), bm.M(8.0f));
                        linearLayout2.addView(kzaVar2, h3f.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    l0dVar = l0dVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    l0dVar = l0dVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                b = 8;
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                jtb jtbVar22 = new jtb(context, yxbVar2);
                i4.addView(jtbVar22, h3f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (smcVar != null) {
                }
                o61 i132 = j4c.i(24, yxbVar2, context, true);
                i132.setText(hi6.M0(2131747473, null));
                linearLayout.addView(i132, h3f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b22 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                lm5 lm5Var2 = new lm5(linearLayout, l0dVar, textView, xr7VarArr, yxbVar2, i, jtbVar, smcVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new xxc(lm5Var2, wallettransactionArr2, (byte) 9));
                lm5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new p0d(lm5Var2, wallettransactionArr2, o0dVar, i3, qmcVar, xr7VarArr, strArr32, zArr32));
                if (smcVar != null) {
                }
                final byte b32 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: yzc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b322 = b32;
                        xr7[] xr7VarArr3 = xr7VarArr2;
                        switch (b322) {
                            case 0:
                                xr7VarArr3[0].dismiss();
                                break;
                            default:
                                xr7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new ve(xr7VarArr2, yxbVar, imageView72, i, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            y = walletTransactionPeer.address;
        } else {
            y = c.D(i).y();
        }
        str = y;
        if (smcVar != null) {
        }
        b = 8;
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        jtb jtbVar222 = new jtb(context, yxbVar2);
        i4.addView(jtbVar222, h3f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (smcVar != null) {
        }
        o61 i1322 = j4c.i(24, yxbVar2, context, true);
        i1322.setText(hi6.M0(2131747473, null));
        linearLayout.addView(i1322, h3f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b222 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        lm5 lm5Var22 = new lm5(linearLayout, l0dVar, textView, xr7VarArr, yxbVar2, i, jtbVar, smcVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new xxc(lm5Var22, wallettransactionArr22, (byte) 9));
        lm5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new p0d(lm5Var22, wallettransactionArr22, o0dVar, i3, qmcVar, xr7VarArr, strArr322, zArr322));
        if (smcVar != null) {
        }
        final byte b322 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: yzc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3222 = b322;
                xr7[] xr7VarArr3 = xr7VarArr2;
                switch (b3222) {
                    case 0:
                        xr7VarArr3[0].dismiss();
                        break;
                    default:
                        xr7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new ve(xr7VarArr2, yxbVar, imageView722, i, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
    }

    public static String o0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static Uri o1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (x0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static CharSequence p0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return hi6.M0(2131742444, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        while (true) {
            char c = '\n';
            if (i >= str.length()) {
                spannableStringBuilder.setSpan(new r1((Object) str, runnable, (byte) c), 0, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
            if (i > 0 && i % 4 == 0) {
                spannableStringBuilder.append(i % 16 != 0 ? ' ' : '\n');
                spannableStringBuilder.length();
            }
            spannableStringBuilder.append(str.charAt(i));
            if (i % 4 == 3) {
                spannableStringBuilder.length();
            }
            i++;
        }
    }

    public static String p1(Uri uri) {
        if (!x0(uri.getHost())) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() != 1) {
            return null;
        }
        String str = pathSegments.get(0);
        if ("sendgrams".equalsIgnoreCase(str) || !str.matches("[a-zA-Z][a-zA-Z0-9_]{3,31}")) {
            return null;
        }
        return str;
    }

    public static SpannableStringBuilder q0(int i, long j, yxb yxbVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        ip2 ip2Var = new ip2(R.drawable.wallet_gram_small, 2);
        ip2Var.d = false;
        ip2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence q = c.D(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new es4(cyb.t6, yxbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface t0(Context context) {
        Typeface typeface = d1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface q1 = bm.q1("fonts/rmono.ttf");
            d1 = q1;
            return q1;
        }
        al.e();
        Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
        d1 = build;
        return build;
    }

    public static boolean x0(String str) {
        if (str != null) {
            return "t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str);
        }
        return false;
    }

    public static boolean y0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && x0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && p1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void A0() {
        v11.u(getParentActivity(), c.D(this.currentAccount).j);
    }

    public final void B0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = l95.c(this.currentAccount).b();
        if (b == null || b.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            k95 k95Var = new k95();
            k95Var.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = k95Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = b.pending_ton;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            M0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0() {
        String str;
        int i;
        TL_wallet.walletStakingInfo b = l95.c(this.currentAccount).b();
        if (b == null || b.staked <= 0) {
            m5d.i(getParentActivity(), this.currentAccount, getResourceProvider(), new pzc(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        yxb resourceProvider = getResourceProvider();
        pzc pzcVar = new pzc(this, (byte) 10);
        pzc pzcVar2 = new pzc(this, (byte) 11);
        TL_wallet.walletStakingInfo b2 = l95.c(i2).b();
        if (b2 == null) {
            return;
        }
        vy0 i3 = ct8.i(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout h = m5d.h(2131742480, resourceProvider, parentActivity);
        frameLayout.addView(h, h3f.c(-2.0f, -1));
        jtb jtbVar = new jtb(parentActivity, resourceProvider);
        jtbVar.g(hi6.M0(2131742497, null), m5d.j(i2, m5d.f(m5d.d(b2.staked), false), b2.staked, false, resourceProvider), null, null);
        if (b2.hasEarnedTotal()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m5d.f(m5d.e(b2.earned_total, true), false));
            if (b2.earned_total > 0) {
                spannableStringBuilder.setSpan(new es4(cyb.dk, resourceProvider), 1, spannableStringBuilder.length(), 33);
            }
            jtbVar.g(hi6.M0(2131742503, null), m5d.j(i2, spannableStringBuilder, b2.earned_total, false, resourceProvider), null, null);
        }
        jtbVar.g(hi6.M0(2131742500, null), hi6.a0(null, null, 2131742509, m5d.b(b2.apr)), null, null);
        if (b2.hasDailyProfit() && b2.daily_profit > 0) {
            String M0 = hi6.M0(2131742502, null);
            long j = b2.daily_profit;
            jtbVar.g(M0, m5d.j(i2, m5d.f(m5d.e(j, false), false), j, true, resourceProvider), null, null);
        }
        if (b2.hasMonthlyProfit() && b2.monthly_profit > 0) {
            String M02 = hi6.M0(2131742501, null);
            long j2 = b2.monthly_profit;
            jtbVar.g(M02, m5d.j(i2, m5d.f(m5d.e(j2, false), false), j2, true, resourceProvider), null, null);
        }
        h.addView(jtbVar, h3f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (b2.halted) {
            i = 2131742516;
        } else {
            if (!b2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    ezb.X(textView, cyb.t6, resourceProvider);
                    textView.setText(str);
                    h.addView(textView, h3f.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (b2.halted) {
                    LinearLayout k = zu2.k(parentActivity, 0);
                    h.addView(k, h3f.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    o61 o61Var = new o61(resourceProvider, parentActivity, true);
                    byte b3 = 24;
                    o61Var.setRoundRadius(24);
                    int i4 = cyb.fk;
                    o61Var.setColor(cyb.u0(i4, resourceProvider));
                    o61Var.i(m5d.k(cyb.u0(i4, resourceProvider), hi6.M0(2131742485, null), false), false, true);
                    o61Var.setOnClickListener(new fsb(i3, pzcVar, (byte) 23));
                    k.addView(o61Var, h3f.m(1.0f, 0, 48, 0, b2.deposits_closed ? 0 : 5, 0));
                    if (!b2.deposits_closed) {
                        o61 o61Var2 = new o61(resourceProvider, parentActivity, true);
                        o61Var2.setRoundRadius(24);
                        o61Var2.i(m5d.k(cyb.u0(cyb.xi, resourceProvider), hi6.M0(2131742492, null), true), false, true);
                        o61Var2.setOnClickListener(new fsb(i3, pzcVar2, b3));
                        k.addView(o61Var2, h3f.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    h.setPadding(h.getPaddingLeft(), h.getPaddingTop(), h.getPaddingRight(), bm.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                ezb.s(imageView, cyb.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i5 = cyb.c6;
                wv9 c0 = cyb.c0(cyb.u0(i5, resourceProvider), 1, -1);
                azb M = ezb.M(i5);
                imageView.setBackground(c0);
                ezb.j(imageView, c0, null, M, resourceProvider);
                imageView.setContentDescription(hi6.M0(2131752000, null));
                imageView.setOnClickListener(new lh(i3, (byte) 9));
                frameLayout.addView(imageView, h3f.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                i3.N = frameLayout;
                i3.show();
            }
            i = 2131742527;
        }
        str = hi6.M0(i, null);
        if (str != null) {
        }
        if (b2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        ezb.s(imageView2, cyb.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i52 = cyb.c6;
        wv9 c02 = cyb.c0(cyb.u0(i52, resourceProvider), 1, -1);
        azb M2 = ezb.M(i52);
        imageView2.setBackground(c02);
        ezb.j(imageView2, c02, null, M2, resourceProvider);
        imageView2.setContentDescription(hi6.M0(2131752000, null));
        imageView2.setOnClickListener(new lh(i3, (byte) 9));
        frameLayout.addView(imageView2, h3f.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
        i3.N = frameLayout;
        i3.show();
    }

    public final void D0() {
        P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void F0() {
        c D = c.D(this.currentAccount);
        o61 o61Var = this.K0;
        if (o61Var.R) {
            return;
        }
        o61Var.setLoading(true);
        boolean z = false;
        D.E0(new pb1((Object) D, (Object) new to9(this, D, (byte) 24), z, z, (byte) 3));
    }

    public final void G0(String str, c cVar, s06 s06Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        c8Var.setText(currencyrate.currency);
        c8Var.setSubtext(!TextUtils.isEmpty(currencyrate.translatedTitle) ? currencyrate.translatedTitle : currencyrate.title);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        c8Var.b.setPadding(0, 0, bm.M(equals ? 42.0f : 0.0f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new tx4(cVar, currencyrate, s06Var, (byte) 28));
        linearLayout.addView(c8Var, h3f.o(rv7.d3, -2));
    }

    public final void H0(LinearLayout linearLayout, c cVar, s06 s06Var) {
        TL_wallet.currencyRate currencyrate;
        i1d i1dVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                qo4 qo4Var = new qo4(getParentActivity(), getResourceProvider());
                qo4Var.setIsSingleCell(true);
                qo4Var.setViewType(31);
                linearLayout2.addView(qo4Var, h3f.o(rv7.d3, -2));
            }
            return;
        }
        n73 n73Var = cVar2.h;
        n73Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = n73Var.f();
        TL_wallet.currencyRate currencyrate2 = null;
        if (f2 == null || (arrayList = f2.rates) == null) {
            currencyrate = null;
        } else {
            int size = arrayList.size();
            currencyrate = null;
            int i2 = 0;
            while (i2 < size) {
                TL_wallet.currencyRate currencyrate3 = arrayList.get(i2);
                i2++;
                TL_wallet.currencyRate currencyrate4 = currencyrate3;
                if (currencyrate4 != null) {
                    if (TextUtils.equals(currencyrate4.currency, "USD")) {
                        currencyrate2 = currencyrate4;
                    } else if (TextUtils.equals(currencyrate4.currency, "EUR")) {
                        currencyrate = currencyrate4;
                    }
                }
            }
        }
        if (currencyrate2 == null) {
            currencyrate2 = n73.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(n73Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    n73.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            n73.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
            n73.a(linkedHashSet, lj7.s1(n73Var.a).n4.b0.f);
            n73.c(linkedHashSet, hi6.D0().y);
            n73.c(linkedHashSet, hi6.D0().z);
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<TL_wallet.currencyRate> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            TL_wallet.currencyRate currencyrate5 = arrayList3.get(i3);
                            i3++;
                            TL_wallet.currencyRate currencyrate6 = currencyrate5;
                            if (currencyrate6 != null && TextUtils.equals(currencyrate6.currency, str)) {
                                arrayList2.add(currencyrate6);
                                break;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            TL_wallet.currencyRate currencyrate7 = (TL_wallet.currencyRate) arrayList2.get(i4);
            if (currencyrate7 != null && hashSet.add(currencyrate7.currency)) {
                G0(g, cVar2, s06Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            i1dVar = this;
        } else {
            i1dVar = this;
            linearLayout2.addView(new l8(getParentActivity(), i1dVar.resourceProvider), h3f.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                i1dVar.G0(g, cVar, s06Var, linearLayout2, currencyrate8);
            }
            i5++;
            i1dVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void I0(String str) {
        Uri o1 = o1(str);
        String p1 = p1(o1);
        if (p1 != null) {
            int i = this.currentAccount;
            lj7.s1(i).a2().a(p1, null, new sr0(i, (Object) new tzc(this, (byte) 4), (byte) 7));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new uc6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(o1)) {
                return;
            }
            bm.f3(new pzc(this, (byte) 17));
        }
    }

    public final void J0() {
        b bVar;
        wjc wjcVar = this.z0[0];
        if (wjcVar == null || !wjcVar.H || (bVar = this.L0) == null || bVar.l || bVar.i || wjcVar.g3.M0() < wjcVar.h3.E.size() - 3) {
            return;
        }
        this.L0.i();
    }

    public final CharSequence K0(int i) {
        jo joVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                joVar = this.B0;
                f = 100.0f;
            } else {
                joVar = this.C0;
                f = 50.0f;
            }
            qh6 qh6Var = new qh6(bm.M(f), joVar);
            qh6Var.a(cyb.p1(0.45f, -1), cyb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(qh6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void L0(boolean z) {
        if (l95.c(this.currentAccount).f()) {
            zu2.u(null, 2131742484, m41.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new j5d(z));
        }
    }

    public final void N0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            s4b s4bVar = new s4b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            s4bVar.a3 = nftitem;
            if (this.p0 != null) {
                s4bVar.b3 = new r0d(this, tL_starGiftUnique, nftitem);
                s4bVar.c3 = new s0d(this, nftitem);
            }
            s4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(s4bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        yxb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i = cyb.U6;
            int u0 = cyb.u0(i, resourceProvider);
            int i2 = cyb.A6;
            cyb.u0(i2, resourceProvider);
            g0d g0dVar = new g0d(1, resourceProvider, parentActivity, false);
            g0dVar.a0 = i;
            g0dVar.o0(u0);
            g0dVar.H(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(bm.M(12.0f), bm.M(28.0f), bm.M(12.0f), bm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            mf0 mf0Var = new mf0(parentActivity);
            mf0Var.setRoundRadius(bm.M(12.0f));
            mf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i3 = cyb.t6;
            ezb.x(mf0Var, mutate, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
            st5 c = bo2.c(nftitem, false);
            if (c != null) {
                mf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                mf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(mf0Var, h3f.r(rv7.E1, rv7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? hi6.M0(2131742729, null) : nftitem.name);
            zu2.s(textView, i2, resourceProvider, 1, 17.0f);
            int i4 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, h3f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            ezb.X(textView2, i3, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, h3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, h3f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i5 = 0;
            while (i5 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i4);
                int M = bm.M(16.0f);
                int i6 = cyb.X5;
                int u02 = cyb.u0(i6, resourceProvider);
                int i7 = cyb.c6;
                int u03 = cyb.u0(i7, resourceProvider);
                wv9 g0 = cyb.g0(M, M, M, M, u02, u03, u03);
                azb M2 = ezb.M(i6);
                azb M3 = ezb.M(i7);
                linearLayout3.setBackground(g0);
                ezb.j(linearLayout3, g0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = hi6.M0(i5 == 0 ? 2131742452 : 2131742556, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i5 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i8 = cyb.A6;
                ezb.s(imageView, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, h3f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                zu2.s(textView3, i8, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, h3f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, h3f.m(1.0f, 0, -1, i5 == 0 ? 0 : 4, i5 == 0 ? 4 : 0, 0));
                i5++;
                i4 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                jtb jtbVar = new jtb(parentActivity, resourceProvider);
                int M4 = bm.M(10.0f);
                int i9 = cyb.X5;
                ShapeDrawable Y = cyb.Y(M4, cyb.u0(i9, resourceProvider));
                azb M5 = ezb.M(i9);
                jtbVar.setBackground(Y);
                ezb.j(jtbVar, Y, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i10);
                    i10++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    jtbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(jtbVar, h3f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            o61 o61Var = new o61(resourceProvider, parentActivity, true);
            o61Var.setRoundRadius(24);
            o61Var.setText(hi6.M0(2131742615, null));
            linearLayout.addView(o61Var, h3f.o(-1, 48));
            g0dVar.N = scrollView;
            g0dVar.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new fsb(g0dVar, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new mra(parentActivity, (byte) 28));
            o61Var.setOnClickListener(new mra(g0dVar, (byte) 29));
            g0dVar.show();
            g0dVar.H(u0);
            bm.r3(g0dVar, u0, false, null);
        }
    }

    public final void R0() {
        if (getParentActivity() == null || this.V0 != null || this.U0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.V0 = m89.k(this, this.U0, new vb((byte) 14), new tzc(this, (byte) 3), new pzc(this, (byte) 14));
        }
    }

    public final void S0(boolean z) {
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        }
        if (this.x0 == null || this.n0 == null) {
            return;
        }
        if (!z) {
            this.o0.b(false);
            this.x0.setPosition(0);
        }
        k1();
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        boolean z2 = this.t0.isAttachedToWindow() && this.t0.isLaidOut();
        if (z) {
            this.x0.m(false);
        }
        if (!z2 || this.r0 == f) {
            T0(f);
            this.x0.m(false);
        } else {
            this.n0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
            this.s0 = ofFloat;
            ofFloat.setDuration(250L);
            this.s0.setInterpolator(f73.h);
            this.s0.addUpdateListener(new szc(this, (byte) 0));
            this.s0.addListener(new v7(this, f, (byte) 8));
            this.s0.start();
        }
        if (this.a == null || this.w0 == U0()) {
            return;
        }
        g1(false);
    }

    public final void T0(float f) {
        this.r0 = f;
        this.n0.setAlpha(f);
        j1();
        int round = Math.round(bm.M(46.0f) * f);
        if (this.u0 != round) {
            this.u0 = round;
            i1(0);
            i1(1);
        }
    }

    public final boolean U0() {
        b bVar;
        if (this.l0 || (bVar = this.L0) == null || !bVar.c.isEmpty()) {
            return false;
        }
        b bVar2 = this.L0;
        return !bVar2.l && bVar2.i;
    }

    public final boolean V0() {
        TL_wallet.walletStakingInfo b = l95.c(this.currentAccount).b();
        if (b == null) {
            return false;
        }
        if (b.staked <= 0) {
            return (b.halted || b.deposits_closed) ? false : true;
        }
        return true;
    }

    public final void W0(long j) {
        if (this.a != null) {
            c4d c4dVar = this.o0;
            if (c4dVar != null) {
                c4dVar.a();
            }
            if (this.R0 <= 0.0f && v0()) {
                int top = this.a.g3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.H0();
                if (top < 0) {
                    this.a.B0(0, top, f73.h);
                    return;
                }
                return;
            }
            this.a.H0();
            j0(true);
            pzc pzcVar = this.T0;
            bm.r(pzcVar);
            if (j > 0) {
                bm.g3(pzcVar, j + 260);
            }
        }
    }

    public final void X0() {
        this.N0 = false;
        c4d c4dVar = this.o0;
        if (c4dVar != null) {
            c4dVar.b(false);
        }
        this.k0 = 0;
        rs1 rs1Var = this.x0;
        if (rs1Var != null) {
            rs1Var.setPosition(0);
        }
    }

    public final void Y0() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        w0d w0dVar = this.e;
        if (w0dVar != null) {
            w0dVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // tjc
    public final void a0(ArrayList arrayList, rjc rjcVar) {
        c D = c.D(this.currentAccount);
        n1();
        arrayList.add(gic.m(this.S));
        this.h = arrayList.size();
        u0d u0dVar = this.f;
        gic gicVar = new gic(-4);
        gicVar.c = u0dVar;
        gicVar.A = -1;
        gicVar.e = true;
        arrayList.add(gicVar);
        arrayList.add(gic.m(this.H0));
        boolean z = this.c0 != null && V0();
        this.d0 = z;
        if (z) {
            l95 c = l95.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(gic.m(this.c0));
        }
        boolean U0 = U0();
        this.w0 = U0;
        if (U0) {
            String M0 = hi6.M0(2131742552, null);
            String M02 = hi6.M0(2131742551, null);
            int i = a1d.b;
            gic M = gic.M(a1d.class);
            M.k = R.drawable.wallet_learn_instant;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = hi6.M0(2131742620, null);
            String M04 = hi6.M0(2131742619, null);
            gic M2 = gic.M(a1d.class);
            M2.k = R.drawable.wallet_learn_fees;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = hi6.M0(2131742735, null);
            String M06 = hi6.M0(2131742734, null);
            gic M3 = gic.M(a1d.class);
            M3.k = R.drawable.wallet_learn_verified;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(gic.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(gic.k(this.i0));
            }
            arrayList.add(gic.r(this.t0, true));
        }
        fd6 fd6Var = this.f0;
        if (fd6Var != null) {
            this.h0 = false;
            fd6Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void a1() {
        c D = c.D(this.currentAccount);
        n1();
        this.K0.setEnabled(D.P() && D.e());
        if (!D.P()) {
            this.B0.setText(K0(0));
            this.C0.setText(K0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            w0d w0dVar = this.e;
            w0dVar.getClass();
            s1d s1dVar = new s1d(w0dVar);
            this.D0 = s1dVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(s1dVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) u1d.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) hi6.M0(2131749254, null));
        z0d z0dVar = this.E0;
        if (z0dVar == null) {
            z0dVar = new z0d();
            z0dVar.a = -9577217;
            this.E0 = z0dVar;
        }
        spannableStringBuilder.setSpan(z0dVar, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        jo joVar = this.C0;
        if (isEmpty) {
            joVar.setText(K0(1));
        } else {
            joVar.setText(q);
        }
        d1(this.F0);
        l95.c(this.currentAccount).g(false);
        l1();
        t85 t85Var = this.M0;
        if (t85Var != null && !t85Var.h && !t85Var.i && t85Var.m == null) {
            t85Var.e();
        }
        String y = D.y();
        if (TextUtils.isEmpty(y)) {
            return;
        }
        this.e.setCardNumber(o0(y.toUpperCase()));
    }

    @Override // tjc
    public final CharSequence b0() {
        return hi6.M0(2131742474, null);
    }

    public final void b1() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.H;
        if (rect.isEmpty() || !this.E.isAttachedToWindow()) {
            return;
        }
        w0d w0dVar = this.e;
        n4b n4bVar = this.F;
        Matrix matrix = this.I;
        if (w0dVar.g(n4bVar, matrix)) {
            float width = rect.width();
            float height = rect.height();
            int i = 0;
            while (true) {
                fArr = this.L;
                fArr2 = this.M;
                float f = 0.0f;
                if (i >= 4) {
                    break;
                }
                float f2 = (i == 1 || i == 2) ? width : 0.0f;
                if (i >= 2) {
                    f = height;
                }
                int i2 = i << 1;
                fArr[i2] = f2;
                int i3 = i2 + 1;
                fArr[i3] = f;
                fArr2[i2] = rect.left + f2;
                fArr2[i3] = rect.top + f;
                i++;
            }
            matrix.mapPoints(fArr2);
            n4b n4bVar2 = this.F;
            int[] iArr = this.P;
            n4bVar2.getLocationInWindow(iArr);
            View view = this.E;
            int[] iArr2 = this.O;
            view.getLocationInWindow(iArr2);
            this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float i4 = ds1.i(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i5 = 0; i5 < 4; i5++) {
                int i6 = i5 << 1;
                float U1 = bm.U1(fArr2[i6], (fArr[i6] * 0.7826087f) + f3, this.F0);
                float[] fArr3 = this.N;
                fArr3[i6] = U1;
                int i7 = i6 + 1;
                fArr3[i7] = bm.U1(fArr2[i7], (fArr[i7] * 0.7826087f) + i4, this.F0);
            }
            Matrix matrix2 = this.K;
            boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
            Matrix matrix3 = this.J;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.F.invalidate();
            }
            w0d w0dVar2 = this.e;
            Matrix matrix4 = w0dVar2.c;
            Matrix matrix5 = w0dVar2.e;
            Matrix matrix6 = w0dVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!w0dVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    w0dVar2.n = true;
                    w0dVar2.O.invalidate();
                }
            }
            float U12 = bm.U1(1.0f, 1.0952381f, this.F0);
            this.C0.setPivotX(0.0f);
            this.C0.setPivotY(0.0f);
            this.C0.setScaleX(U12);
            this.C0.setScaleY(U12);
        }
    }

    @Override // tjc
    public final void c0(gic gicVar, View view) {
        t85 t85Var;
        Object obj = gicVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            N0((TL_wallet.nftItem) obj);
            return;
        }
        if (gicVar.d == -10001 && (t85Var = this.M0) != null) {
            t85Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            M0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) gicVar.H, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void c1() {
        n4b n4bVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.A0 == null || this.E == null || (n4bVar = this.F) == null || this.simpleActionBar == null) {
            return;
        }
        n4bVar.bringToFront();
        View m = this.a.g3.m(this.h);
        float i = m == null ? this.a.g3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.G0 = i;
        float f2 = this.R0;
        boolean z = f2 > 0.0f || this.Q0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.Q0) * i;
        }
        this.F0 = i;
        f1();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + bm.M(24.0f)) * this.F0 : 0.0f;
        float U1 = bm.U1(1.0f, 0.8f, this.F0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(U1);
        this.e.setScaleY(U1);
        this.e.setAlpha(1.0f - Utilities.l(bm.A1(i, 0.75f, 1.0f)));
        this.e.setVisibility((z || (m != null && i < 1.0f && m.getBottom() > this.a.getPaddingTop() && m.getTop() < this.a.getHeight() - this.a.getPaddingBottom())) ? 0 : 4);
        int[] iArr = this.R;
        int[] iArr2 = this.Q;
        if (m != null) {
            this.a.getLocationInWindow(iArr2);
            this.n.getLocationInWindow(iArr);
            r16 = 1;
            this.e.setTranslationX(((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]));
            this.e.setTranslationY(this.f.getY() + m.getY() + (iArr2[1] - iArr[1]) + max);
        } else {
            r16 = 1;
        }
        if (z) {
            boolean z2 = this.R0 == 0.0f ? r16 : false;
            float f3 = this.Q0;
            if (z2) {
                min = 0.3f * f3;
                f = 0.6f;
            } else {
                min = Math.min(1.0f, 1.8f * f3) * 0.06f;
                f = 0.84f;
            }
            float f4 = min + f;
            this.simpleActionBar.getLocationInWindow(iArr2);
            this.n.getLocationInWindow(iArr);
            float M = (bm.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M = io4.A(0.9f - f4, this.e.getHeight(), 2.0f, M);
            }
            float width = (this.n.getWidth() - this.e.getWidth()) / 2.0f;
            if (!z2) {
                f3 = Math.min(1.0f, f3 * 2.0f);
            }
            if (m != null) {
                this.a.getLocationInWindow(iArr2);
                float width2 = ((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]);
                float y = this.f.getY() + m.getY() + (iArr2[r16] - iArr[r16]);
                float l = Utilities.l(1.0f - ((M - y) / (this.e.getHeight() * 0.5f)));
                if (l >= 1.0f) {
                    bm.r(this.T0);
                    ValueAnimator valueAnimator = this.S0;
                    if (valueAnimator != null) {
                        this.S0 = null;
                        valueAnimator.cancel();
                    }
                    this.Q0 = 0.0f;
                    this.R0 = 0.0f;
                    c1();
                    return;
                }
                width = bm.U1(width, width2, l);
                M = bm.U1(M, y, l);
                f4 = bm.U1(f4, 1.0f, l);
                f3 = bm.U1(f3, 1.0f, l);
            }
            this.e.setPivotX(r1.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(f4);
            this.e.setScaleY(f4);
            this.e.setTranslationX(width);
            this.e.setTranslationY(M);
            this.e.setAlpha(f3);
        }
        boolean z3 = i > 0.0f ? r16 : false;
        if (this.G != z3 && (linearLayout = this.A0) != null) {
            Rect rect = this.H;
            if (z3) {
                if (linearLayout.getWidth() != 0 && this.A0.getHeight() != 0) {
                    rect.set(this.A0.getLeft(), this.A0.getTop(), this.A0.getRight(), this.A0.getBottom());
                }
            }
            this.e.setOnFrontContentPresented(null);
            bm.E2(this.A0);
            this.G = z3;
            if (z3) {
                this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.A0.layout(0, 0, rect.width(), rect.height());
                b1();
            } else {
                w0d w0dVar = this.e;
                w0dVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = w0dVar.N;
                bm.E2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                r1d r1dVar = w0dVar.P;
                r1dVar.setScaleX(1.0f);
                r1dVar.setScaleY(1.0f);
                w0dVar.F.addView(linearLayout2, w0dVar.Q);
                this.A0.layout(rect.left, rect.top, rect.right, rect.bottom);
                this.e.getClass();
                b1();
            }
            this.F.invalidate();
        }
        d1(i);
        if (this.G) {
            b1();
        }
        float f5 = 1.0f - i;
        this.simpleActionBar.setTitlesAlpha(f5);
        if (this.simpleActionBar.getTitleTextView() != null) {
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-bm.M(8.0f)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        n3d n3dVar = this.p0;
        return (n3dVar == null || !n3dVar.q0) && super.canBeginSlide();
    }

    @Override // tjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        Y0();
        e1d e1dVar = this.y0;
        if (e1dVar != null) {
            e1dVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        wjc[] wjcVarArr = this.z0;
        final byte b = 0;
        wjcVarArr[0] = null;
        byte b2 = 1;
        wjcVarArr[1] = null;
        t85 t85Var = this.M0;
        boolean z = (t85Var == null || t85Var.a.isEmpty()) ? false : true;
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        } else if (this.N0) {
            this.k0 = 1;
        }
        n3d n3dVar = this.p0;
        if (n3dVar != null) {
            n3dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        lj6 lj6Var = new lj6(this, context);
        lj6Var.addView(createView, h3f.c(-1.0f, -1));
        this.fragmentView = lj6Var;
        ezb.h(cyb.U6, getResourceProvider(), lj6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        hva D = this.simpleActionBar.D();
        final byte b3 = 2;
        iva a = D.a(2, R.drawable.scan_qr);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: nzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                i1d i1dVar = this.b;
                switch (b4) {
                    case 0:
                        i1dVar.R0();
                        break;
                    case 1:
                        i1dVar.presentFragment(new thc(6, null));
                        break;
                    case 2:
                        i1dVar.D0();
                        break;
                    case 3:
                        i1dVar.E0();
                        break;
                    default:
                        i1dVar.F0();
                        break;
                }
            }
        });
        iva a2 = D.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new tx4(this, context, a2, (byte) 27));
        f0d f0dVar = new f0d(this, context, b2);
        this.S = f0dVar;
        f0dVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(4.0f));
        t0d t0dVar = new t0d(this, context);
        this.T = t0dVar;
        t0dVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new pzc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(hi6.M0(2131742419, null));
        this.U = m0(this.V, new pzc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = m0(textView2, new pzc(this, b));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = m0(textView3, new pzc(this, b2));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = m0(textView4, new pzc(this, b3));
        final byte b4 = 3;
        final byte b5 = 4;
        this.c0 = new k5d(context, getResourceProvider(), new pzc(this, b4), new pzc(this, b5));
        this.S.addView(this.T, h3f.c(-2.0f, -1));
        fd6 fd6Var = new fd6(context, null);
        this.f0 = fd6Var;
        this.h0 = false;
        fd6Var.setAlpha(0.0f);
        fd6 fd6Var2 = this.f0;
        int i = cyb.t6;
        ezb.X(fd6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Z0(hi6.M0(2131742477, null), cyb.Rc, this.resourceProvider, new jh1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, h3f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        u0d u0dVar = new u0d(this, context, b);
        this.g0 = u0dVar;
        u0dVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = cyb.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = cyb.c6;
        wv9 W = cyb.W(themedColor, cyb.s(themedColor2, getThemedColor(i3)), 16, 16);
        azb M = ezb.M(i2);
        azb p = ezb.p(i2, i3);
        yxb resourceProvider = getResourceProvider();
        frameLayout.setBackground(W);
        ezb.j(frameLayout, W, M, p, resourceProvider);
        this.i0.addView(this.j0, h3f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = bm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new v0d());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.j0.addView(imageView, h3f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        ezb.X(textView5, cyb.k7, this.resourceProvider);
        zu2.p(16.0f, 1, 2131742577, textView5, null);
        this.j0.addView(textView5, h3f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.j0.setOnClickListener(new View.OnClickListener(this) { // from class: nzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                i1d i1dVar = this.b;
                switch (b42) {
                    case 0:
                        i1dVar.R0();
                        break;
                    case 1:
                        i1dVar.presentFragment(new thc(6, null));
                        break;
                    case 2:
                        i1dVar.D0();
                        break;
                    case 3:
                        i1dVar.E0();
                        break;
                    default:
                        i1dVar.F0();
                        break;
                }
            }
        });
        r9f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, h3f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, h3f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        n4b n4bVar = new n4b(this, context);
        this.F = n4bVar;
        n4bVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        w0d w0dVar = new w0d(this, context);
        this.e = w0dVar;
        w0dVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: nzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                i1d i1dVar = this.b;
                switch (b42) {
                    case 0:
                        i1dVar.R0();
                        break;
                    case 1:
                        i1dVar.presentFragment(new thc(6, null));
                        break;
                    case 2:
                        i1dVar.D0();
                        break;
                    case 3:
                        i1dVar.E0();
                        break;
                    default:
                        i1dVar.F0();
                        break;
                }
            }
        });
        this.a.E2.b.add(this.x);
        u0d u0dVar2 = new u0d(this, context, (byte) 1);
        this.f = u0dVar2;
        u0dVar2.setImportantForAccessibility(2);
        x0d x0dVar = new x0d(this, context);
        this.n = x0dVar;
        x0dVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, h3f.c(-2.0f, -1));
        lj6Var.addView(this.n, h3f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(rlc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        qyb qybVar = new qyb((byte) 22, context, this);
        this.H0 = qybVar;
        qybVar.setOrientation(0);
        this.H0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        o61 o61Var = new o61(this.resourceProvider, context, true);
        o61Var.setRoundRadius(24);
        this.J0 = o61Var;
        o61Var.setText(hi6.M0(2131742757, null));
        this.H0.addView(this.J0, h3f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: nzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                i1d i1dVar = this.b;
                switch (b42) {
                    case 0:
                        i1dVar.R0();
                        break;
                    case 1:
                        i1dVar.presentFragment(new thc(6, null));
                        break;
                    case 2:
                        i1dVar.D0();
                        break;
                    case 3:
                        i1dVar.E0();
                        break;
                    default:
                        i1dVar.F0();
                        break;
                }
            }
        });
        o61 o61Var2 = new o61(this.resourceProvider, context, true);
        o61Var2.setRoundRadius(24);
        this.K0 = o61Var2;
        o61Var2.setText(hi6.M0(2131742555, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: nzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                i1d i1dVar = this.b;
                switch (b42) {
                    case 0:
                        i1dVar.R0();
                        break;
                    case 1:
                        i1dVar.presentFragment(new thc(6, null));
                        break;
                    case 2:
                        i1dVar.D0();
                        break;
                    case 3:
                        i1dVar.E0();
                        break;
                    default:
                        i1dVar.F0();
                        break;
                }
            }
        });
        this.H0.addView(this.K0, h3f.m(1.0f, 0, 48, 4, 0, 0));
        e1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        n3d n3dVar2 = new n3d(this, this.e, new qgc(this, lj6Var, b5), null);
        this.p0 = n3dVar2;
        lj6Var.addView(n3dVar2, h3f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new f0d(this, context, b);
        rs1 rs1Var = new rs1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new ko0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        ctc l = this.x0.l(-2, true);
        this.m0 = l;
        l.i(i, cyb.A6, i, i3, i2);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        xm0 l2 = q4e.l(this.resourceProvider);
        ctc ctcVar = this.m0;
        rm0 c = baseSimpleGlass.c.c(ctcVar, null, false);
        c.q(l2);
        c.s(bm.M(20.0f));
        ctcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(bm.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        c4d c4dVar = new c4d(context, this.m0, this.resourceProvider, new tzc(this, b), new tzc(this, (byte) 1), new tzc(this, b3));
        this.o0 = c4dVar;
        c4dVar.setClipChildren(false);
        c4d c4dVar2 = this.o0;
        rm0 c2 = baseSimpleGlass.c.c(c4dVar2, null, false);
        c2.q(l2);
        c2.s(bm.M(20.0f));
        c4dVar2.y = c2;
        c4dVar2.invalidate();
        this.n0.addView(this.o0, h3f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        k1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        n3d n3dVar3 = this.p0;
        viewGroup.addView(frameLayout4, n3dVar3 != null ? viewGroup.indexOfChild(n3dVar3) : viewGroup.getChildCount(), h3f.e(-1, 40, 48));
        S0(this.l0);
        t85 t85Var2 = this.M0;
        if (t85Var2 != null) {
            this.p0.a0(t85Var2);
        }
        this.a.k(new n8b(this, (byte) 13));
        rjc rjcVar = this.a.h3;
        rjcVar.r = false;
        rjcVar.O(false);
        e1d e1dVar2 = new e1d(this);
        this.y0 = e1dVar2;
        e1dVar2.b(this.a);
        a1();
        this.L0.i();
        this.simpleActionBar.post(new pzc(this, (byte) 15));
        this.a.post(new pzc(this, (byte) 16));
        return this.fragmentView;
    }

    @Override // tjc
    public final boolean d0(gic gicVar, View view) {
        n3d n3dVar;
        if (!(view instanceof b3d) || (n3dVar = this.p0) == null) {
            return false;
        }
        n3dVar.T((b3d) view);
        return true;
    }

    public final void d1(float f) {
        int themedColor = getThemedColor(cyb.A6);
        this.B0.setTextColor(bm.e2(f, -1, themedColor));
        jo joVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = hp2.f(fArr[8], c3d.p(-7868417, 0, fArr), c3d.p(-7868417, 3, fArr));
        }
        joVar.setTextColor(bm.e2(f, i, hp2.o(themedColor, rv7.Y1)));
        s1d s1dVar = this.D0;
        if (s1dVar != null) {
            s1dVar.y = bm.e2(f, -1, getThemedColor(cyb.xi));
        }
        z0d z0dVar = this.E0;
        if (z0dVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = hp2.f(fArr2[8], c3d.p(-9577217, 0, fArr2), c3d.p(-9577217, 3, fArr2));
            }
            z0dVar.a = hp2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        rjc rjcVar;
        if (i2 == this.currentAccount) {
            if (i == rv7.e4 && this.B0 != null) {
                a1();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == rv7.B3) {
                n1();
                return;
            }
            if (i == rv7.g4) {
                l1();
                return;
            }
            byte b = 0;
            if (i == rv7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 == null || (rjcVar = zaVar2.h3) == null) {
                            return;
                        }
                        rjcVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc(b), new f9b(this, (byte) 12));
                return;
            }
            if (i != rv7.f4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.L0;
            if (obj2 != bVar || (zaVar = this.a) == null || zaVar.h3 == null) {
                return;
            }
            if (bVar.b.isEmpty()) {
                b bVar2 = this.L0;
                if (!bVar2.i) {
                    bVar2.i();
                }
            }
            g1(true);
        }
    }

    public final void e1(float[] fArr) {
        float f;
        if (this.J0 == null || this.K0 == null) {
            return;
        }
        float f2 = c3d.j(getThemedColor(cyb.U6))[0];
        boolean z = f2 < 0.6f;
        int themedColor = getThemedColor(cyb.xi);
        float f3 = 0.0f;
        if (fArr != null && fArr.length >= 18) {
            int[] iArr = new int[2];
            for (int i = 0; i < 2; i++) {
                int i2 = i << 2;
                float f4 = fArr[i2 + 10];
                iArr[i] = f4 < 0.0f ? themedColor : c3d.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
            }
            themedColor = hp2.f(fArr[8], iArr[0], iArr[1]);
        }
        if (z) {
            f3 = f2 + 0.25f;
            f = 1.0f;
        } else {
            f = f2 - 0.2f;
        }
        float[] j = c3d.j(themedColor);
        float f5 = j[0];
        if (f5 < f3 || f5 > f) {
            themedColor = (themedColor & (-16777216)) | (c3d.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
        }
        if (themedColor != this.W0) {
            this.W0 = themedColor;
            int themedColor2 = hp2.h(themedColor) <= 0.550000011920929d ? getThemedColor(cyb.Bi) : -16777216;
            o61[] o61VarArr = {this.J0, this.K0};
            for (int i3 = 0; i3 < 2; i3++) {
                o61 o61Var = o61VarArr[i3];
                o61Var.setColor(themedColor);
                o61Var.setTextColor(themedColor2);
            }
        }
    }

    public final void f1() {
        za zaVar = this.a;
        if (zaVar == null || this.e == null) {
            return;
        }
        float b = zaVar.E2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
    }

    public final void g1(boolean z) {
        boolean U0 = U0();
        za zaVar = this.a;
        wjc[] wjcVarArr = this.z0;
        if (zaVar != null && this.w0 != U0) {
            this.w0 = U0;
            zaVar.H0();
            for (wjc wjcVar : wjcVarArr) {
                if (wjcVar != null) {
                    wjcVar.H0();
                }
            }
            this.a.h3.O(false);
            this.a.g3.g1(0, 0);
            this.a.post(new pzc(this, (byte) 16));
        }
        if (U0) {
            return;
        }
        for (wjc wjcVar2 : wjcVarArr) {
            if (wjcVar2 != null) {
                h1(wjcVar2, z);
            }
        }
        f0d f0dVar = this.t0;
        if (f0dVar != null) {
            f0dVar.post(new pzc(this, (byte) 8));
            this.t0.post(new pzc(this, (byte) 9));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i1(int i) {
        wjc wjcVar = this.z0[i];
        if (wjcVar != null) {
            za zaVar = this.a;
            int paddingTop = (zaVar != null ? zaVar.getPaddingTop() : 0) + this.u0 + (i == 1 ? bm.M(4.0f) : 0);
            za zaVar2 = this.a;
            int paddingBottom = (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + (i == 1 ? bm.M(12.0f) : 0);
            if (wjcVar.getPaddingTop() == paddingTop && wjcVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = wjcVar.canScrollVertically(-1);
            if (i == 1) {
                wjcVar.setPadding(bm.M(9.0f), paddingTop, bm.M(9.0f), paddingBottom);
            } else {
                wjcVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            wjcVar.g3.g1(0, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        bm.r(this.T0);
        float f = z ? 1.0f : 0.0f;
        if (this.R0 == f) {
            return;
        }
        this.R0 = f;
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q0, f);
        this.S0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.S0.setInterpolator(z ? new f73(0.05d, 0.7d, 0.1d, 1.0d) : new f73(0.4d, 0.0d, 0.2d, 1.0d));
        this.S0.addUpdateListener(new szc(this, (byte) 1));
        this.S0.addListener(new zwc(this, (byte) 4));
        this.S0.start();
    }

    public final void j1() {
        f0d f0dVar;
        if (this.n0 != null) {
            boolean w0 = w0();
            if (this.v0 != w0 && (f0dVar = this.t0) != null) {
                this.v0 = w0;
                f0dVar.invalidate();
            }
            View view = u0() ? (View) this.t0.getParent() : null;
            boolean z = view != null && (this.r0 > 0.0f || this.s0 != null);
            this.n0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            bva bvaVar = this.simpleActionBar;
            int height = bvaVar != null ? bvaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + bm.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + bm.M(2.0f);
                float M = (bm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.r0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (M * f)));
            }
            n0(this.S);
            n0(this.H0);
            n0(this.i0);
            View view3 = this.P0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.P0.getLayoutParams().height = height;
            this.P0.requestLayout();
        }
    }

    public final void k0() {
        bva bvaVar;
        if (this.F == null || (bvaVar = this.simpleActionBar) == null || !(bvaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.F.getParent() != this.simpleActionBar) {
            bm.E2(this.F);
            this.simpleActionBar.addView(this.F, h3f.c(56.0f, -1));
        }
        this.F.bringToFront();
        this.F.post(new pzc(this, (byte) 16));
    }

    public final void k1() {
        c4d c4dVar = this.o0;
        if (c4dVar == null || this.x0 == null || c4dVar.x == 0.0f) {
            return;
        }
        c4dVar.x = 0.0f;
        c4dVar.c.setVisibility(8);
        c4dVar.invalidate();
    }

    public final void l1() {
        za zaVar;
        rjc rjcVar;
        k5d k5dVar;
        l95 c = l95.c(this.currentAccount);
        boolean V0 = V0();
        if (V0 && (k5dVar = this.c0) != null) {
            k5dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        n1();
        if (V0 == this.d0 || (zaVar = this.a) == null || (rjcVar = zaVar.h3) == null) {
            return;
        }
        rjcVar.O(true);
    }

    public final FrameLayout m0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(16.0f), bm.M(14.0f), bm.M(16.0f), bm.M(14.0f));
        int i = cyb.c6;
        wv9 c0 = cyb.c0(getThemedColor(i), 2, -1);
        azb M = ezb.M(i);
        yxb resourceProvider = getResourceProvider();
        frameLayout.setBackground(c0);
        ezb.j(frameLayout, c0, null, M, resourceProvider);
        ezb.X(textView, cyb.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, h3f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        ezb.s(imageView, cyb.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, h3f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new xn3(runnable, (byte) 11));
        textView.setDuplicateParentStateEnabled(true);
        r9f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, h3f.o(-1, -2));
        return frameLayout;
    }

    public final void m1() {
        l95 c;
        TL_wallet.walletStakingInfo b;
        pzc pzcVar = this.e0;
        bm.r(pzcVar);
        if (this.b0 == null || (b = (c = l95.c(this.currentAccount)).b()) == null || b.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        ip2 ip2Var = new ip2(R.drawable.mini_gram_16, 0);
        ip2Var.d = false;
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
        spannableStringBuilder.setSpan(new es4(cyb.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int k = c.k();
        this.b0.setText(k > 0 ? hi6.V(null, null, 2131742487, spannableStringBuilder, l95.a(k)) : hi6.V(null, null, 2131742486, spannableStringBuilder));
        if (k > 0) {
            bm.g3(pzcVar, 1000L);
        }
    }

    public final void n0(ViewGroup viewGroup) {
        float f;
        if (viewGroup != null) {
            float f2 = 0.0f;
            View view = viewGroup;
            while (true) {
                if (view == null) {
                    break;
                }
                if (view != this.a) {
                    f2 += view.getY();
                    view = view.getParent() instanceof View ? (View) view.getParent() : null;
                } else if (viewGroup.getHeight() > 0) {
                    f = Utilities.l(((f2 + viewGroup.getHeight()) - this.a.getPaddingTop()) / viewGroup.getHeight());
                }
            }
            f = 1.0f;
            if (viewGroup.getAlpha() != f) {
                viewGroup.setAlpha(f);
            }
        }
    }

    public final void n1() {
        long j;
        if (this.T == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        boolean z = false;
        boolean z2 = this.T.isAttachedToWindow() && this.T.isLaidOut();
        t0d t0dVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        t0dVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(D.j)) ? false : true, z2);
        if (TextUtils.isEmpty(D.y())) {
            j = 0;
        } else {
            ArrayList arrayList = D.K;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x85 x85Var = (x85) obj;
                if (!x85Var.e) {
                    long j2 = x85Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.X.setText(r0(2131742614, j));
        }
        this.T.j(this.W, z3, z2);
        long j3 = d7b.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.Z.setText(r0(2131742652, j3));
        }
        this.T.j(this.Y, z4, z2);
        TL_wallet.walletStakingInfo b = l95.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z = true;
        }
        m1();
        this.T.j(this.a0, z, z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        m89 m89Var = this.V0;
        if (m89Var != null) {
            if (z) {
                m89Var.e();
            }
            return false;
        }
        c4d c4dVar = this.o0;
        if (c4dVar == null || !c4dVar.E) {
            return super.onBackPressed(z);
        }
        if (z) {
            c4dVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        e1d e1dVar = this.y0;
        if (e1dVar != null) {
            e1dVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H0();
        }
        wjc s0 = s0();
        if (s0 != null) {
            s0.H0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (k1d.k0.compareAndSet(false, true)) {
            k1d.l0.postRunnable(new jh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, rv7.e4);
        getNotificationCenter().b(this, rv7.B3);
        getNotificationCenter().b(this, rv7.f4);
        getNotificationCenter().b(this, rv7.g4);
        getNotificationCenter().b(this, rv7.s0);
        c D = c.D(this.currentAccount);
        t85 B = D.B();
        this.M0 = B;
        pzc pzcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(pzcVar)) {
            arrayList.add(pzcVar);
        }
        f33 f33Var = this.c1;
        if (f33Var != null) {
            f33Var.run();
        }
        int i = D.G;
        D.G = i + 1;
        HashSet hashSet = D.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new f33((Object) D, i, (byte) 14);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new tc(b), new f9b(this, (byte) 12));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        m89 m89Var = this.V0;
        if (m89Var != null) {
            m89Var.g();
            bm.E2(this.V0);
            this.V0 = null;
        }
        bm.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        n3d n3dVar = this.p0;
        if (n3dVar != null) {
            n3dVar.p();
        }
        w0d w0dVar = this.e;
        if (w0dVar != null) {
            w0dVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        t85 t85Var = this.M0;
        if (t85Var != null) {
            t85Var.d.remove(this.O0);
        }
        Y0();
        e1d e1dVar = this.y0;
        if (e1dVar != null) {
            e1dVar.b(null);
        }
        getNotificationCenter().n(this, rv7.e4);
        getNotificationCenter().n(this, rv7.B3);
        getNotificationCenter().n(this, rv7.f4);
        getNotificationCenter().n(this, rv7.g4);
        getNotificationCenter().n(this, rv7.s0);
        bm.r(this.e0);
        bm.E2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        f33 f33Var = this.c1;
        if (f33Var != null) {
            f33Var.run();
            this.c1 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.t0 != null) {
            i1(0);
            i1(1);
            this.t0.requestLayout();
        }
        fd6 fd6Var = this.f0;
        if (fd6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fd6Var.getLayoutParams();
            layoutParams.bottomMargin = bm.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        m89 m89Var = this.V0;
        if (m89Var != null) {
            m89Var.g();
            bm.E2(this.V0);
            this.V0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            R0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = bm.V2(hi6.M0(2131746145, null));
        alertDialog$Builder.j(hi6.M0(2131746942, null), new qzc(this));
        alertDialog$Builder.g(hi6.M0(2131751731, null), null);
        int i2 = cyb.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, cyb.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            bvaVar.post(new pzc(this, (byte) 15));
        }
        c.D(this.currentAccount).M();
        if (this.M0 != null && c.D(this.currentAccount).P()) {
            this.M0.d();
        }
        a1();
        if (this.a != null) {
            g1(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.B0 != null && this.C0 != null && this.e != null) {
                d1(this.F0);
            }
            w0d w0dVar = this.e;
            if (w0dVar != null && this.J0 != null && this.K0 != null) {
                e1(w0dVar.getStickerStyle());
            }
            fd6 fd6Var = this.f0;
            if (fd6Var != null) {
                fd6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            t0d t0dVar = this.T;
            if (t0dVar != null) {
                t0dVar.invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null && bvaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(bm.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, h3f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        bva bvaVar2 = this.simpleActionBar;
        if (bvaVar2 != null) {
            bvaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(bm.M(20.0f));
        }
        getBaseSimpleGlass().p = new jc0(this, (byte) 13);
    }

    public final CharSequence r0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        ip2 ip2Var = new ip2(R.drawable.mini_gram_16, 0);
        ip2Var.d = false;
        spannableStringBuilder.setSpan(ip2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new es4(cyb.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return hi6.V(null, null, i, spannableStringBuilder);
    }

    public final wjc s0() {
        if (u0()) {
            rs1 rs1Var = this.x0;
            View currentView = rs1Var == null ? null : rs1Var.getCurrentView();
            if (currentView instanceof wjc) {
                return (wjc) currentView;
            }
        }
        return null;
    }

    public final boolean u0() {
        f0d f0dVar;
        if (this.w0 || (f0dVar = this.t0) == null || !f0dVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.t0.getParent();
        za zaVar = this.a;
        return parent == zaVar.g3.m(zaVar.h3.E.size() - 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean v0() {
        View m;
        za zaVar = this.a;
        return zaVar != null && (m = zaVar.g3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean w0() {
        f0d f0dVar = this.t0;
        return f0dVar != null && this.a != null && (f0dVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(Context context, iva ivaVar, View view) {
        c D = c.D(this.currentAccount);
        final s06 L = s06.L(this, view);
        L.d0(0.0f, -bm.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        s06 M = L.M();
        M.b(R.drawable.ic_ab_back, hi6.M0(2131742745, null), new uo1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        vzc vzcVar = new vzc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, h3f.o(-1, rv7.U5));
        L.b(R.drawable.wallet_globe, hi6.M0(2131742701, null), new fub(vzcVar, L, M, (byte) 28), false);
        c8 B = L.B();
        n73 n73Var = D.h;
        String i = n73Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131748497, null));
            spannableStringBuilder.setSpan(new qh6(bm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final vzc vzcVar2 = new vzc(D, new boolean[]{n73Var.f() != null}, B, vzcVar);
        this.Y0.add(vzcVar2);
        vzcVar.run();
        L.b(R.drawable.wallet_lock, hi6.M0(2131747299, null), new Runnable(this) { // from class: wzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                s06 s06Var = L;
                i1d i1dVar = this.b;
                i1dVar.getClass();
                switch (b3) {
                    case 0:
                        s06Var.v();
                        i1dVar.presentFragment(PasscodeActivity.o0());
                        break;
                    case 1:
                        s06Var.v();
                        i1dVar.presentFragment(new x3d());
                        break;
                    case 2:
                        s06Var.v();
                        i1dVar.presentFragment(new s5d());
                        break;
                    default:
                        s06Var.v();
                        i1d.O0(i1dVar.getParentActivity(), i1dVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, hi6.M0(2131742632, null), new Runnable(this) { // from class: wzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                s06 s06Var = L;
                i1d i1dVar = this.b;
                i1dVar.getClass();
                switch (b3) {
                    case 0:
                        s06Var.v();
                        i1dVar.presentFragment(PasscodeActivity.o0());
                        break;
                    case 1:
                        s06Var.v();
                        i1dVar.presentFragment(new x3d());
                        break;
                    case 2:
                        s06Var.v();
                        i1dVar.presentFragment(new s5d());
                        break;
                    default:
                        s06Var.v();
                        i1d.O0(i1dVar.getParentActivity(), i1dVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        boolean z = !D.g.d.isEmpty();
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, hi6.M0(2131742709, null), new Runnable(this) { // from class: wzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                s06 s06Var = L;
                i1d i1dVar = this.b;
                i1dVar.getClass();
                switch (b32) {
                    case 0:
                        s06Var.v();
                        i1dVar.presentFragment(PasscodeActivity.o0());
                        break;
                    case 1:
                        s06Var.v();
                        i1dVar.presentFragment(new x3d());
                        break;
                    case 2:
                        s06Var.v();
                        i1dVar.presentFragment(new s5d());
                        break;
                    default:
                        s06Var.v();
                        i1d.O0(i1dVar.getParentActivity(), i1dVar.getResourceProvider());
                        break;
                }
            }
        }, z);
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, hi6.M0(2131742417, null), new Runnable(this) { // from class: wzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                s06 s06Var = L;
                i1d i1dVar = this.b;
                i1dVar.getClass();
                switch (b32) {
                    case 0:
                        s06Var.v();
                        i1dVar.presentFragment(PasscodeActivity.o0());
                        break;
                    case 1:
                        s06Var.v();
                        i1dVar.presentFragment(new x3d());
                        break;
                    case 2:
                        s06Var.v();
                        i1dVar.presentFragment(new s5d());
                        break;
                    default:
                        s06Var.v();
                        i1d.O0(i1dVar.getParentActivity(), i1dVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        kva simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(bm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                bva bvaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                kva menuOverlay = bvaVar.getMenuOverlay();
                if (menuOverlay != null && ivaVar.getParent() == bvaVar.d) {
                    menuOverlay.f(bvaVar, ivaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new ky0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: uzc
                        public final /* synthetic */ i1d b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            vzc vzcVar3 = vzcVar2;
                            i1d i1dVar = this.b;
                            switch (b5) {
                                case 0:
                                    i1dVar.Y0.remove(vzcVar3);
                                    break;
                                default:
                                    i1dVar.Y0.remove(vzcVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: uzc
            public final /* synthetic */ i1d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                vzc vzcVar3 = vzcVar2;
                i1d i1dVar = this.b;
                switch (b5) {
                    case 0:
                        i1dVar.Y0.remove(vzcVar3);
                        break;
                    default:
                        i1dVar.Y0.remove(vzcVar3);
                        break;
                }
            }
        };
        L.c0();
    }
}
