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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class hzc extends thc implements nu7 {
    public static Typeface d1;
    public LinearLayout A0;
    public io B0;
    public io C0;
    public rzc D0;
    public View E;
    public yyc E0;
    public y2b F;
    public float F0;
    public boolean G;
    public float G0;
    public xwb H0;
    public float I0;
    public l61 J0;
    public l61 K0;
    public b L0;
    public b85 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public dyc S;
    public ValueAnimator S0;
    public syc T;
    public FrameLayout U;
    public xta U0;
    public TextView V;
    public i79 V0;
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
    public h3d c0;
    public t23 c1;
    public boolean d0;
    public vyc e;
    public tyc f;
    public hc6 f0;
    public tyc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public brc m0;
    public wyc n;
    public FrameLayout n0;
    public y1d o0;
    public k1d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public dyc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public rs1 x0;
    public FrameLayout y;
    public dzc y0;
    public final osa w = new osa((Object) this, (byte) 15);
    public final qv3 x = new qv3(this, 3);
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
    public final nxc e0 = new nxc(this, 5);
    public int k0 = 0;
    public String q0 = "";
    public final whc[] z0 = new whc[2];
    public final nxc O0 = new nxc(this, 6);
    public final nxc T0 = new nxc(this, 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [crc, gyc] */
    public static void M0(Context context, int i, TL_wallet.walletTransaction wallettransaction, skc skcVar, qkc qkcVar, byte[] bArr, fm1 fm1Var, ewb ewbVar) {
        TL_wallet.nftItem nftitem;
        yq7[] yq7VarArr;
        View[] viewArr;
        qkc qkcVar2;
        LinearLayout l0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                d3b d3bVar = new d3b(context, i, 0L, ewbVar, null);
                d3bVar.d3 = wallettransaction;
                r08 c = r08.c(wallettransaction);
                d3bVar.W1.setStatusPill(c != null ? c.e() : null);
                d3bVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                d3bVar.show();
                return;
            }
        }
        yq7[] yq7VarArr2 = new yq7[1];
        View[] viewArr2 = new View[1];
        b H = c.D(i).H();
        ArrayList arrayList = new ArrayList(H.c);
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (arrayList.get(i2) == wallettransaction || c.z0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                break;
            } else {
                i2++;
            }
        }
        if (skcVar == null && fm1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? gycVar = new gyc(context, ewbVar, arrayList, H, i, rect, viewArr);
            gycVar.setPosition(i2);
            yq7VarArr = yq7VarArr2;
            gycVar.setAdapter(new hyc(arrayList, context, ewbVar, rect, i, yq7VarArr2));
            qkcVar2 = qkcVar;
            l0 = gycVar;
        } else {
            yq7VarArr = yq7VarArr2;
            viewArr = viewArr2;
            qkcVar2 = qkcVar;
            l0 = l0(context, i, wallettransaction, skcVar, qkcVar, bArr, fm1Var, ewbVar, yq7VarArr, false);
        }
        yq7[] yq7VarArr3 = yq7VarArr;
        iyc iycVar = new iyc(context, l0, ewbVar, l0, viewArr, context);
        yq7VarArr3[0] = iycVar;
        if ((l0 instanceof crc) && qkcVar2 != null) {
            iycVar.n(new xvc(qkcVar2, wallettransaction, (byte) 7));
        }
        yq7VarArr3[0].r0(skcVar != null);
        yq7 yq7Var = yq7VarArr3[0];
        yq7Var.R0 = false;
        yq7Var.show();
    }

    public static void O0(Context context, ewb ewbVar) {
        vy0 h = gp9.h(1, ewbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = am.M(16.0f);
        int i = jwb.h5;
        Drawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        frameLayout.setBackground(b0);
        hxb.j(frameLayout, b0, M2, null, ewbVar);
        frameLayout.setPadding(am.M(36.0f), 0, am.M(36.0f), am.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, b1f.c(-2.0f, -1));
        linearLayout.addView(new m0d(ru7.p2, context, false), b1f.t(ru7.p2, ru7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131742666, null));
        hxb.X(textView, jwb.j5, ewbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(am.q1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = zr8.m(linearLayout, textView, b1f.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(jh6.M0(2131742665, null));
        int i2 = jwb.z6;
        hxb.X(m, i2, ewbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(am.M(1.0f), 1.0f);
        linearLayout.addView(m, b1f.t(-1, -2, 1, 0, 0, 0, 24));
        azc azcVar = new azc(context, ewbVar);
        azcVar.setPadding(am.M(0.0f), am.M(8.0f), am.M(0.0f), am.M(8.0f));
        azcVar.a(R.drawable.wallet_learn_instant, jh6.M0(2131742569, null), jh6.M0(2131742568, null));
        linearLayout.addView(azcVar, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        azc azcVar2 = new azc(context, ewbVar);
        azcVar2.setPadding(am.M(0.0f), am.M(8.0f), am.M(0.0f), am.M(8.0f));
        azcVar2.a(R.drawable.wallet_learn_fees, jh6.M0(2131742637, null), jh6.M0(2131742636, null));
        linearLayout.addView(azcVar2, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        azc azcVar3 = new azc(context, ewbVar);
        azcVar3.setPadding(am.M(0.0f), am.M(8.0f), am.M(0.0f), am.M(8.0f));
        azcVar3.a(R.drawable.wallet_learn_verified, jh6.M0(2131742752, null), jh6.M0(2131742751, null));
        linearLayout.addView(azcVar3, b1f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        l61 i3 = gwb.i(24, ewbVar, context, true);
        i3.setText(jh6.M0(2131742670, null));
        linearLayout.addView(i3, b1f.t(-1, 48, 1, 0, 0, 0, 0));
        n7f.b(i3, 0.02f, 1.1f);
        hc6 hc6Var = new hc6(context, null);
        hxb.X(hc6Var, i2, ewbVar);
        hc6Var.setTextSize(1, 13.0f);
        hc6Var.setGravity(17);
        hc6Var.setText(Z0(jh6.M0(2131742497, null), jwb.Xc, ewbVar, new gh1(context, (byte) 26)));
        linearLayout.addView(hc6Var, b1f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        vy0[] vy0VarArr = {h};
        vy0VarArr[0].n0(true);
        vy0VarArr[0].F();
        i3.setOnClickListener(new g5(vy0VarArr, (byte) 9));
        vy0VarArr[0].show();
    }

    public static void P0(int i, ewb ewbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            Q0(context, i, y, true, null, ewbVar);
        }
    }

    public static void Q0(Context context, final int i, String str, final boolean z, final p98 p98Var, final ewb ewbVar) {
        final vy0 vy0Var = new vy0(1, ewbVar, context, false);
        vy0Var.o0(-12207881);
        vy0Var.G(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new gzc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, b1f.f(-2.0f, -1, 55, am.M(12.0f), am.M(30.0f), am.M(12.0f), am.M(12.0f) + am.n));
        fzc fzcVar = new fzc(context, str);
        if (!z) {
            fzcVar.b.setText(jh6.M0(2131746158, null));
        }
        linearLayout.addView(fzcVar, b1f.r(ru7.K4, ru7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131742591, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(am.M(1.0f), 1.0f);
        linearLayout.addView(textView, b1f.t(-1, -2, 1, 24, 0, 24, 20));
        final l61 l61Var = new l61(null, context, true);
        l61Var.setRoundRadius(24);
        l61Var.setColor(-1);
        l61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new wo2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131742750, null));
        } else {
            wo2 wo2Var = new wo2(R.drawable.mini_gram_24, 0);
            wo2Var.c(am.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) jh6.M0(2131742567, null));
        }
        l61Var.setText(spannableStringBuilder);
        linearLayout.addView(l61Var, b1f.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            l61Var.setVisibility(p98Var != null ? 0 : 8);
        }
        View k = ah4.k(context, R.drawable.ic_close_white);
        k.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        k.setContentDescription(jh6.M0(2131752000, null));
        n7f.a(k);
        frameLayout.addView(k, b1f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        vy0Var.N = frameLayout;
        vy0Var.w = true;
        vy0Var.t0 = false;
        vy0Var.u0 = false;
        vy0Var.G(-12207881);
        k.setOnClickListener(new kh(vy0Var, (byte) 7));
        fzcVar.f = new vw2(str, b);
        vy0Var.show();
        vy0Var.t0(-12207881);
        am.r3(vy0Var, -12207881, false, null);
        am.l3(vy0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && vy0Var.getWindow() != null) {
            vy0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        l61Var.setOnClickListener(new View.OnClickListener() { // from class: pxc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                vy0 vy0Var2 = vy0Var;
                if (!z2) {
                    vy0Var2.dismiss();
                    p98Var.run();
                    return;
                }
                l61 l61Var2 = l61Var;
                if (l61Var2.R) {
                    return;
                }
                l61Var2.setLoading(true);
                wxc wxcVar = new wxc(l61Var2, vy0Var2, ewbVar, (byte) 0);
                int i2 = i;
                c D = c.D(i2);
                D.D0(new o1c(i2, wxcVar, D, (byte) 3));
            }
        });
    }

    public static SpannableStringBuilder Z0(String str, int i, ewb ewbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new qh1(i, ewbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void h1(whc whcVar, boolean z) {
        boolean canScrollVertically = whcVar.canScrollVertically(-1);
        whcVar.h3.O(z);
        whcVar.c0();
        if (canScrollVertically) {
            return;
        }
        whcVar.g3.g1(0, 0);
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
    public static LinearLayout l0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, skc skcVar, qkc qkcVar, byte[] bArr, fm1 fm1Var, ewb ewbVar, yq7[] yq7VarArr, boolean z) {
        String y;
        String str;
        jyc jycVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        byte b;
        qrb qrbVar;
        SpannableString[] spannableStringArr;
        boolean[] zArr;
        LinearLayout linearLayout;
        final String[] strArr;
        TL_wallet.walletTransaction wallettransaction2;
        ImageView imageView2;
        TextView[] textViewArr;
        kyc kycVar;
        int i3;
        myc mycVar;
        final yq7[] yq7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        final ewb ewbVar2 = ewbVar;
        boolean z2 = skcVar != null;
        final ?? j = gp9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        j.addView(frameLayout, b1f.o(-1, 56));
        int i4 = jwb.G6;
        jwb.w0(i4, ewbVar2);
        int i5 = jwb.i6;
        int w0 = jwb.w0(i5, ewbVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView3, i4, ewbVar2, mode);
        pg0 f0 = jwb.f0(w0, 1, -1);
        dxb M = hxb.M(i5);
        imageView3.setBackground(f0);
        hxb.j(imageView3, f0, null, M, ewbVar2);
        imageView3.setContentDescription(jh6.M0(2131752000, null));
        frameLayout.addView(imageView3, b1f.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        hxb.s(imageView4, i4, ewbVar2, mode);
        pg0 f02 = jwb.f0(w0, 1, -1);
        dxb M2 = hxb.M(i5);
        imageView4.setBackground(f02);
        hxb.j(imageView4, f02, null, M2, ewbVar2);
        imageView4.setContentDescription(jh6.M0(2131754834, null));
        imageView4.setVisibility(skcVar != null ? 8 : 0);
        frameLayout.addView(imageView4, b1f.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, b1f.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        m0d m0dVar = new m0d(ru7.E1, context, z);
        m0dVar.setTag(m0d.class);
        linearLayout2.addView(m0dVar, b1f.t(ru7.E1, ru7.E1, 1, 0, 0, 0, -8));
        jyc jycVar2 = new jyc(context);
        jycVar2.setSingleLine(true);
        jycVar2.setGravity(17);
        jycVar2.setIncludeFontPadding(false);
        jycVar2.setTextSize(1, 40.0f);
        jycVar2.setTypeface(am.o());
        linearLayout2.addView(jycVar2, b1f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i6 = jwb.z6;
        hxb.X(textView2, i6, ewbVar2);
        linearLayout2.addView(textView2, b1f.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(jwb.L(am.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, b1f.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, b1f.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(jh6.M0(2131742650, null));
            ah4.w(textView3, i4, ewbVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, b1f.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            lf0 lf0Var = new lf0(context);
            lf0Var.setRoundRadius(am.M(12.0f));
            lf0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            hxb.x(lf0Var, mutate, i6, ewbVar2, mode);
            vs5 c = pn2.c(nftitem, false);
            if (c != null) {
                lf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                lf0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(lf0Var, b1f.r(ru7.E1, ru7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? jh6.M0(2131742746, null) : nftitem.name);
            ah4.w(textView4, i4, ewbVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, b1f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (skcVar != null) {
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            xxa xxaVar = new xxa(ewbVar2, context, false);
                            xxaVar.r = false;
                            xxaVar.setTextSize(1, 15.0f);
                            hxb.X(xxaVar, i4, ewbVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i7 = 0;
                            for (int i8 = 25; i7 < i8; i8 = 25) {
                                sb.append("a");
                                i7++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            bvb bvbVar = new bvb();
                            bvbVar.a |= 256;
                            spannableString.setSpan(new cvb(bvbVar, 0), 0, spannableString.length(), 33);
                            xxaVar.setText(spannableString);
                            b97 b97Var = new b97(0, false, false, null);
                            b97Var.x = false;
                            b97Var.w = Integer.valueOf(jwb.w0(jwb.Yl, ewbVar2));
                            xxaVar.setBackground(b97Var);
                            xxaVar.setPadding(am.M(19.0f), am.M(6.0f), am.M(15.0f), am.M(11.0f));
                            linearLayout2.addView(xxaVar, b1f.t(-2, -2, 1, 32, 15, 32, 0));
                            n7f.a(xxaVar);
                            i2 = 1;
                            jycVar = jycVar2;
                            textView = textView2;
                            imageView = imageView4;
                            b = 8;
                            ewbVar2 = ewbVar;
                            xxaVar.setOnClickListener(new s83(new boolean[]{false}, yq7VarArr, ewbVar, xxaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            qrb qrbVar2 = new qrb(context, ewbVar2);
                            j.addView(qrbVar2, b1f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (skcVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = am.M(22.0f);
                                int M4 = am.M(22.0f);
                                int i9 = jwb.a7;
                                ShapeDrawable c0 = jwb.c0(M3, M4, jwb.w0(i9, ewbVar2));
                                dxb M5 = hxb.M(i9);
                                frameLayout3.setBackground(c0);
                                hxb.j(frameLayout3, c0, M5, null, ewbVar2);
                                final xvc xvcVar = new xvc(textViewArr2, spannableStringArr2, b);
                                final Runnable[] runnableArr = new Runnable[1];
                                ewb ewbVar3 = ewbVar2;
                                final kl0 kl0Var = new kl0(runnableArr, textViewArr2, i, ewbVar3, wallettransaction, strArr2, zArr2, bArr);
                                qrbVar = qrbVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                kyc kycVar2 = new kyc(context, ewbVar3);
                                kycVar2.setHint(jh6.M0(2131742609, null));
                                kycVar2.setText(strArr2[0]);
                                kycVar2.setPadding(am.M(16.0f), am.M(f), am.M(64.0f), am.M(12.0f));
                                int i10 = jwb.G6;
                                hxb.X(kycVar2, i10, ewbVar3);
                                dxb K = hxb.K(0.65f, i10);
                                spannableStringArr = spannableStringArr2;
                                hxb.n(kycVar2, 1, K.a, -1, 2, K.d, ewbVar);
                                ewbVar2 = ewbVar;
                                kycVar2.setMaxLines(4);
                                frameLayout3.addView(kycVar2, b1f.d(-1, -2.0f, ru7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                kycVar2.addTextChangedListener(new lyc(strArr2, xvcVar, runnableArr, kl0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = j;
                                    kycVar = kycVar2;
                                    imageView2 = imageView3;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    n7f.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, b1f.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    hxb.s(imageView6, zArr2[0] ? jwb.Di : jwb.z6, ewbVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = jwb.i6;
                                    strArr = strArr2;
                                    pg0 f03 = jwb.f0(jwb.w0(i11, ewbVar2), 1, -1);
                                    dxb M6 = hxb.M(i11);
                                    imageView6.setBackground(f03);
                                    hxb.j(imageView6, f03, null, M6, ewbVar2);
                                    final xl5[] xl5VarArr = new xl5[1];
                                    kycVar = kycVar2;
                                    imageView2 = imageView3;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: yxc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new ba1(imageView6, new AtomicBoolean(), zArr3, ewbVar2, (byte) 1));
                                            duration.setInterpolator(r63.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            xl5[] xl5VarArr2 = xl5VarArr;
                                            xl5 xl5Var = xl5VarArr2[0];
                                            if (xl5Var != null) {
                                                xl5Var.f(true);
                                                xl5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                xl5 xl5Var2 = new xl5(context, 3);
                                                xl5VarArr2[0] = xl5Var2;
                                                xl5Var2.s();
                                                xl5Var2.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
                                                xl5Var2.u(jh6.M0(zArr3[0] ? 2131742597 : 2131742592, null));
                                                xl5Var2.setTranslationY(-(am.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                xl5Var2.p(1.0f, -am.M(26.0f));
                                                xl5Var2.r(20.0f);
                                                xl5Var2.t(am.M(12.0f), am.M(4.0f), jwb.r1(0.25f, -16777216));
                                                frameLayout5.addView(xl5Var2, b1f.e(-1, ru7.d3, 87));
                                                xl5Var2.w();
                                                xl5Var2.r0 = new nh(xl5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            xvcVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            kl0 kl0Var2 = kl0Var;
                                            am.r(kl0Var2);
                                            am.g3(kl0Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = j;
                                    viewGroup = frameLayout3;
                                    ewbVar2 = ewbVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, b1f.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, b1f.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                qrbVar = qrbVar2;
                                spannableStringArr = spannableStringArr2;
                                zArr = zArr2;
                                linearLayout = j;
                                strArr = strArr2;
                                wallettransaction2 = wallettransaction;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                kycVar = null;
                            }
                            l61 i12 = gwb.i(24, ewbVar2, context, true);
                            i12.setText(jh6.M0(2131747489, null));
                            linearLayout.addView(i12, b1f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b2 = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            ol5 ol5Var = new ol5(linearLayout, jycVar, textView, yq7VarArr, ewbVar2, i, qrbVar, skcVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new xvc(ol5Var, wallettransactionArr, (byte) 9));
                            ol5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                mycVar = null;
                            } else {
                                i3 = i;
                                myc mycVar2 = new myc(i3, wallettransactionArr, ol5Var);
                                if (wallettransaction2.preview) {
                                    c D = c.D(i3);
                                    String str2 = wallettransaction2.id;
                                    xs7 xs7Var = new xs7((Object) wallettransaction2, (Object) ol5Var, (Object) wallettransactionArr, (byte) 14);
                                    HashMap hashMap = D.N;
                                    b bVar = D.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i13 = 0;
                                        while (i13 < size) {
                                            Object obj = arrayList.get(i13);
                                            i13++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                xs7Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        xs7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        TL_wallet.getTransactionsByIDs gettransactionsbyids = new TL_wallet.getTransactionsByIDs();
                                        gettransactionsbyids.id.add(str2);
                                        ConnectionsManager.getInstance(D.a).sendRequestTyped(gettransactionsbyids, new sc(b2), new p((Object) D, (Object) xs7Var, (Object) str2, (byte) 15));
                                    }
                                }
                                mycVar = mycVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new oyc(ol5Var, wallettransactionArr, mycVar, i3, qkcVar, yq7VarArr, strArr3, zArr3));
                            if (skcVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                i12.setText(jh6.V(null, null, 2131742571, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? jh6.M0(2131742746, null) : wallettransaction2.nft.name : c.w(Math.abs(wallettransaction2.amount), false)));
                                yq7VarArr2 = yq7VarArr;
                                i12.setOnClickListener(new nb5(i12, kycVar, skcVar, strArr3, zArr3, yq7VarArr2, ewbVar, (byte) 2));
                            } else {
                                yq7VarArr2 = yq7VarArr;
                                if (fm1Var != null) {
                                    i12.setText(jh6.M0(2131742610, null));
                                    i12.setOnClickListener(new tib(fm1Var, yq7VarArr2, (byte) 21));
                                } else {
                                    i12.setOnClickListener(new View.OnClickListener() { // from class: xxc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b2;
                                            yq7[] yq7VarArr3 = yq7VarArr2;
                                            switch (b3) {
                                                case 0:
                                                    yq7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    yq7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b3 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: xxc
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b32 = b3;
                                    yq7[] yq7VarArr3 = yq7VarArr2;
                                    switch (b32) {
                                        case 0:
                                            yq7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            yq7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new ue(yq7VarArr2, ewbVar, imageView7, i, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        xxa xxaVar2 = new xxa(context);
                        xxaVar2.setTextSize(1, 15.0f);
                        hxb.X(xxaVar2, i4, ewbVar2);
                        f = 11.0f;
                        xxaVar2.setText(ay3.m(wallettransaction.comment, xxaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        xxaVar2.setTextIsSelectable(true);
                        b97 b97Var2 = new b97(0, false, false, null);
                        b97Var2.x = false;
                        b97Var2.w = Integer.valueOf(jwb.w0(jwb.Yl, ewbVar2));
                        xxaVar2.setBackground(b97Var2);
                        xxaVar2.setPadding(am.M(19.0f), am.M(9.0f), am.M(15.0f), am.M(8.0f));
                        linearLayout2.addView(xxaVar2, b1f.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    jycVar = jycVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    jycVar = jycVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                b = 8;
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                qrb qrbVar22 = new qrb(context, ewbVar2);
                j.addView(qrbVar22, b1f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (skcVar != null) {
                }
                l61 i122 = gwb.i(24, ewbVar2, context, true);
                i122.setText(jh6.M0(2131747489, null));
                linearLayout.addView(i122, b1f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b22 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                ol5 ol5Var2 = new ol5(linearLayout, jycVar, textView, yq7VarArr, ewbVar2, i, qrbVar, skcVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new xvc(ol5Var2, wallettransactionArr2, (byte) 9));
                ol5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new oyc(ol5Var2, wallettransactionArr2, mycVar, i3, qkcVar, yq7VarArr, strArr32, zArr32));
                if (skcVar != null) {
                }
                final byte b32 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: xxc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b322 = b32;
                        yq7[] yq7VarArr3 = yq7VarArr2;
                        switch (b322) {
                            case 0:
                                yq7VarArr3[0].dismiss();
                                break;
                            default:
                                yq7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new ue(yq7VarArr2, ewbVar, imageView72, i, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            y = walletTransactionPeer.address;
        } else {
            y = c.D(i).y();
        }
        str = y;
        if (skcVar != null) {
        }
        b = 8;
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        qrb qrbVar222 = new qrb(context, ewbVar2);
        j.addView(qrbVar222, b1f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (skcVar != null) {
        }
        l61 i1222 = gwb.i(24, ewbVar2, context, true);
        i1222.setText(jh6.M0(2131747489, null));
        linearLayout.addView(i1222, b1f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b222 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        ol5 ol5Var22 = new ol5(linearLayout, jycVar, textView, yq7VarArr, ewbVar2, i, qrbVar, skcVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new xvc(ol5Var22, wallettransactionArr22, (byte) 9));
        ol5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new oyc(ol5Var22, wallettransactionArr22, mycVar, i3, qkcVar, yq7VarArr, strArr322, zArr322));
        if (skcVar != null) {
        }
        final byte b322 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: xxc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3222 = b322;
                yq7[] yq7VarArr3 = yq7VarArr2;
                switch (b3222) {
                    case 0:
                        yq7VarArr3[0].dismiss();
                        break;
                    default:
                        yq7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new ue(yq7VarArr2, ewbVar, imageView722, i, wallettransactionArr22, context, (byte) 5));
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
            return jh6.M0(2131742464, null);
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

    public static SpannableStringBuilder q0(int i, long j, ewb ewbVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        wo2 wo2Var = new wo2(R.drawable.wallet_gram_small, 2);
        wo2Var.d = false;
        wo2Var.c(am.M(16.0f));
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence q = c.D(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new pr4(jwb.z6, ewbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface t0(Context context) {
        Typeface typeface = d1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface q1 = am.q1("fonts/rmono.ttf");
            d1 = q1;
            return q1;
        }
        zk.e();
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
        TL_wallet.walletStakingInfo b = s85.c(this.currentAccount).b();
        if (b == null || b.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            r85 r85Var = new r85();
            r85Var.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = r85Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = b.pending_ton;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            M0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0() {
        String str;
        int i;
        TL_wallet.walletStakingInfo b = s85.c(this.currentAccount).b();
        if (b == null || b.staked <= 0) {
            j3d.h(getParentActivity(), this.currentAccount, getResourceProvider(), new nxc(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        ewb resourceProvider = getResourceProvider();
        nxc nxcVar = new nxc(this, (byte) 10);
        nxc nxcVar2 = new nxc(this, (byte) 11);
        TL_wallet.walletStakingInfo b2 = s85.c(i2).b();
        if (b2 == null) {
            return;
        }
        vy0 i3 = zr8.i(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout g = j3d.g(2131742500, resourceProvider, parentActivity);
        frameLayout.addView(g, b1f.c(-2.0f, -1));
        qrb qrbVar = new qrb(parentActivity, resourceProvider);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j3d.e(j3d.d(b2.staked), false));
        CharSequence q = c.D(i2).q(b2.staked, false);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) " ≈").append(q);
            spannableStringBuilder.setSpan(new pr4(jwb.z6, resourceProvider), length, spannableStringBuilder.length(), 33);
        }
        qrbVar.g(jh6.M0(2131742517, null), spannableStringBuilder, null, null);
        qrbVar.g(jh6.M0(2131742520, null), jh6.a0(null, null, 2131742526, j3d.b(b2.apr)), null, null);
        g.addView(qrbVar, b1f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (b2.halted) {
            i = 2131742533;
        } else {
            if (!b2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    hxb.X(textView, jwb.z6, resourceProvider);
                    textView.setText(str);
                    g.addView(textView, b1f.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (b2.halted) {
                    LinearLayout l = ku2.l(parentActivity, 0);
                    g.addView(l, b1f.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    l61 l61Var = new l61(resourceProvider, parentActivity, true);
                    l61Var.setRoundRadius(24);
                    int i4 = jwb.lk;
                    l61Var.setColor(jwb.w0(i4, resourceProvider));
                    l61Var.i(j3d.i(jwb.w0(i4, resourceProvider), jh6.M0(2131742505, null), false), false, true);
                    l61Var.setOnClickListener(new tib(i3, nxcVar, (byte) 24));
                    l.addView(l61Var, b1f.m(1.0f, 0, 48, 0, b2.deposits_closed ? 0 : 5, 0));
                    if (!b2.deposits_closed) {
                        l61 l61Var2 = new l61(resourceProvider, parentActivity, true);
                        l61Var2.setRoundRadius(24);
                        l61Var2.i(j3d.i(jwb.w0(jwb.Di, resourceProvider), jh6.M0(2131742512, null), true), false, true);
                        l61Var2.setOnClickListener(new tib(i3, nxcVar2, (byte) 25));
                        l.addView(l61Var2, b1f.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    g.setPadding(g.getPaddingLeft(), g.getPaddingTop(), g.getPaddingRight(), am.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                hxb.s(imageView, jwb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i5 = jwb.i6;
                pg0 f0 = jwb.f0(jwb.w0(i5, resourceProvider), 1, -1);
                dxb M = hxb.M(i5);
                imageView.setBackground(f0);
                hxb.j(imageView, f0, null, M, resourceProvider);
                imageView.setContentDescription(jh6.M0(2131752000, null));
                imageView.setOnClickListener(new kh(i3, (byte) 9));
                frameLayout.addView(imageView, b1f.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                i3.N = frameLayout;
                i3.show();
            }
            i = 2131742544;
        }
        str = jh6.M0(i, null);
        if (str != null) {
        }
        if (b2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        hxb.s(imageView2, jwb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i52 = jwb.i6;
        pg0 f02 = jwb.f0(jwb.w0(i52, resourceProvider), 1, -1);
        dxb M2 = hxb.M(i52);
        imageView2.setBackground(f02);
        hxb.j(imageView2, f02, null, M2, resourceProvider);
        imageView2.setContentDescription(jh6.M0(2131752000, null));
        imageView2.setOnClickListener(new kh(i3, (byte) 9));
        frameLayout.addView(imageView2, b1f.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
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
        l61 l61Var = this.K0;
        if (l61Var.R) {
            return;
        }
        l61Var.setLoading(true);
        boolean z = false;
        D.D0(new mb1((Object) D, (Object) new yn9(this, D, (byte) 22), z, z, (byte) 3));
    }

    public final void G0(String str, c cVar, uz5 uz5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
        c8Var.setText(currencyrate.currency);
        c8Var.setSubtext(!TextUtils.isEmpty(currencyrate.translatedTitle) ? currencyrate.translatedTitle : currencyrate.title);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        c8Var.b.setPadding(0, 0, am.M(equals ? 42.0f : 0.0f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new n15(cVar, currencyrate, uz5Var, (byte) 27));
        linearLayout.addView(c8Var, b1f.o(ru7.d3, -2));
    }

    public final void H0(LinearLayout linearLayout, c cVar, uz5 uz5Var) {
        TL_wallet.currencyRate currencyrate;
        hzc hzcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                ao4 ao4Var = new ao4(getParentActivity(), getResourceProvider());
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(31);
                linearLayout2.addView(ao4Var, b1f.o(ru7.d3, -2));
            }
            return;
        }
        z63 z63Var = cVar2.h;
        z63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = z63Var.f();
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
            currencyrate2 = z63.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(z63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    z63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            z63.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
            z63.a(linkedHashSet, li7.s1(z63Var.a).n4.b0.f);
            z63.c(linkedHashSet, jh6.D0().y);
            z63.c(linkedHashSet, jh6.D0().z);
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
                G0(g, cVar2, uz5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            hzcVar = this;
        } else {
            hzcVar = this;
            linearLayout2.addView(new l8(getParentActivity(), hzcVar.resourceProvider), b1f.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                hzcVar.G0(g, cVar, uz5Var, linearLayout2, currencyrate8);
            }
            i5++;
            hzcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void I0(String str) {
        Uri o1 = o1(str);
        String p1 = p1(o1);
        if (p1 != null) {
            int i = this.currentAccount;
            li7.s1(i).a2().a(p1, null, new sr0(i, (Object) new rxc(this, (byte) 4), (byte) 7));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new wb6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(o1)) {
                return;
            }
            am.f3(new nxc(this, (byte) 17));
        }
    }

    public final void J0() {
        b bVar;
        whc whcVar = this.z0[0];
        if (whcVar == null || !whcVar.H || (bVar = this.L0) == null || bVar.l || bVar.i || whcVar.g3.M0() < whcVar.h3.E.size() - 3) {
            return;
        }
        this.L0.i();
    }

    public final CharSequence K0(int i) {
        io ioVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                ioVar = this.B0;
                f = 100.0f;
            } else {
                ioVar = this.C0;
                f = 50.0f;
            }
            sg6 sg6Var = new sg6(am.M(f), ioVar);
            sg6Var.a(jwb.r1(0.45f, -1), jwb.r1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(sg6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void L0(boolean z) {
        if (s85.c(this.currentAccount).f()) {
            ku2.u(null, 2131742504, m41.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new g3d(z));
        }
    }

    public final void N0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            d3b d3bVar = new d3b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            d3bVar.a3 = nftitem;
            if (this.p0 != null) {
                d3bVar.b3 = new qyc(this, tL_starGiftUnique, nftitem);
                d3bVar.c3 = new ryc(this, nftitem);
            }
            d3bVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(d3bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        ewb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i = jwb.a7;
            int w0 = jwb.w0(i, resourceProvider);
            int i2 = jwb.G6;
            jwb.w0(i2, resourceProvider);
            byte b = 1;
            eyc eycVar = new eyc(1, resourceProvider, parentActivity, false);
            eycVar.a0 = i;
            eycVar.o0(w0);
            eycVar.G(w0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(am.M(12.0f), am.M(28.0f), am.M(12.0f), am.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            lf0 lf0Var = new lf0(parentActivity);
            lf0Var.setRoundRadius(am.M(12.0f));
            lf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i3 = jwb.z6;
            hxb.x(lf0Var, mutate, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
            vs5 c = pn2.c(nftitem, false);
            if (c != null) {
                lf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                lf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(lf0Var, b1f.r(ru7.E1, ru7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? jh6.M0(2131742746, null) : nftitem.name);
            ah4.w(textView, i2, resourceProvider, 1, 17.0f);
            int i4 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, b1f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            hxb.X(textView2, i3, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, b1f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, b1f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i5 = 0;
            while (i5 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i4);
                int M = am.M(16.0f);
                int i6 = jwb.d6;
                int w02 = jwb.w0(i6, resourceProvider);
                int i7 = jwb.i6;
                int w03 = jwb.w0(i7, resourceProvider);
                pg0 i0 = jwb.i0(M, M, M, M, w02, w03, w03);
                dxb M2 = hxb.M(i6);
                dxb M3 = hxb.M(i7);
                linearLayout3.setBackground(i0);
                hxb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = jh6.M0(i5 == 0 ? 2131742472 : 2131742573, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i5 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i8 = jwb.G6;
                hxb.s(imageView, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, b1f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                ah4.w(textView3, i8, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, b1f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, b1f.m(1.0f, 0, -1, i5 == 0 ? 0 : 4, i5 == 0 ? 4 : 0, 0));
                i5++;
                i4 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                qrb qrbVar = new qrb(parentActivity, resourceProvider);
                int M4 = am.M(10.0f);
                int i9 = jwb.d6;
                ShapeDrawable b0 = jwb.b0(M4, jwb.w0(i9, resourceProvider));
                dxb M5 = hxb.M(i9);
                qrbVar.setBackground(b0);
                hxb.j(qrbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i10);
                    i10++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    qrbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(qrbVar, b1f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            l61 l61Var = new l61(resourceProvider, parentActivity, true);
            l61Var.setRoundRadius(24);
            l61Var.setText(jh6.M0(2131742632, null));
            linearLayout.addView(l61Var, b1f.o(-1, 48));
            eycVar.N = scrollView;
            eycVar.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new tib(eycVar, nftitem, (byte) 20));
            linearLayout2.getChildAt(1).setOnClickListener(new sxc(parentActivity, (byte) 0));
            l61Var.setOnClickListener(new sxc(eycVar, b));
            eycVar.show();
            eycVar.G(w0);
            am.r3(eycVar, w0, false, null);
        }
    }

    public final void R0() {
        if (getParentActivity() == null || this.V0 != null || this.U0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.V0 = i79.k(this, this.U0, new ub((byte) 14), new rxc(this, (byte) 3), new nxc(this, (byte) 14));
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
            this.x0.l(false);
        }
        if (!z2 || this.r0 == f) {
            T0(f);
            this.x0.l(false);
        } else {
            this.n0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
            this.s0 = ofFloat;
            ofFloat.setDuration(250L);
            this.s0.setInterpolator(r63.h);
            this.s0.addUpdateListener(new qxc(this, (byte) 0));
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
        int round = Math.round(am.M(46.0f) * f);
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
        TL_wallet.walletStakingInfo b = s85.c(this.currentAccount).b();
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
            y1d y1dVar = this.o0;
            if (y1dVar != null) {
                y1dVar.a();
            }
            if (this.R0 <= 0.0f && v0()) {
                int top = this.a.g3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, r63.h);
                    return;
                }
                return;
            }
            this.a.G0();
            j0(true);
            nxc nxcVar = this.T0;
            am.r(nxcVar);
            if (j > 0) {
                am.g3(nxcVar, j + 260);
            }
        }
    }

    public final void X0() {
        this.N0 = false;
        y1d y1dVar = this.o0;
        if (y1dVar != null) {
            y1dVar.b(false);
        }
        this.k0 = 0;
        rs1 rs1Var = this.x0;
        if (rs1Var != null) {
            rs1Var.setPosition(0);
        }
    }

    public final void Y0() {
        this.s = false;
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        vyc vycVar = this.e;
        if (vycVar != null) {
            vycVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // thc
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        c D = c.D(this.currentAccount);
        n1();
        arrayList.add(ggc.m(this.S));
        this.h = arrayList.size();
        tyc tycVar = this.f;
        ggc ggcVar = new ggc(-4);
        ggcVar.c = tycVar;
        ggcVar.A = -1;
        ggcVar.e = true;
        arrayList.add(ggcVar);
        arrayList.add(ggc.m(this.H0));
        boolean z = this.c0 != null && V0();
        this.d0 = z;
        if (z) {
            s85 c = s85.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(ggc.m(this.c0));
        }
        boolean U0 = U0();
        this.w0 = U0;
        if (U0) {
            String M0 = jh6.M0(2131742569, null);
            String M02 = jh6.M0(2131742568, null);
            int i = zyc.b;
            ggc L = ggc.L(zyc.class);
            L.k = R.drawable.wallet_learn_instant;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = jh6.M0(2131742637, null);
            String M04 = jh6.M0(2131742636, null);
            ggc L2 = ggc.L(zyc.class);
            L2.k = R.drawable.wallet_learn_fees;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = jh6.M0(2131742752, null);
            String M06 = jh6.M0(2131742751, null);
            ggc L3 = ggc.L(zyc.class);
            L3.k = R.drawable.wallet_learn_verified;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(ggc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(ggc.k(this.i0));
            }
            arrayList.add(ggc.r(this.t0, true));
        }
        hc6 hc6Var = this.f0;
        if (hc6Var != null) {
            this.h0 = false;
            hc6Var.animate().cancel();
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
            vyc vycVar = this.e;
            vycVar.getClass();
            rzc rzcVar = new rzc(vycVar);
            this.D0 = rzcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(rzcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) tzc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) jh6.M0(2131749263, null));
        yyc yycVar = this.E0;
        if (yycVar == null) {
            yycVar = new yyc();
            yycVar.a = -9577217;
            this.E0 = yycVar;
        }
        spannableStringBuilder.setSpan(yycVar, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        io ioVar = this.C0;
        if (isEmpty) {
            ioVar.setText(K0(1));
        } else {
            ioVar.setText(q);
        }
        d1(this.F0);
        s85.c(this.currentAccount).g(false);
        l1();
        b85 b85Var = this.M0;
        if (b85Var != null && !b85Var.h && !b85Var.i && b85Var.m == null) {
            b85Var.e();
        }
        String y = D.y();
        if (TextUtils.isEmpty(y)) {
            return;
        }
        this.e.setCardNumber(o0(y.toUpperCase()));
    }

    @Override // thc
    public final CharSequence b0() {
        return jh6.M0(2131742494, null);
    }

    public final void b1() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.H;
        if (rect.isEmpty() || !this.E.isAttachedToWindow()) {
            return;
        }
        vyc vycVar = this.e;
        y2b y2bVar = this.F;
        Matrix matrix = this.I;
        if (vycVar.g(y2bVar, matrix)) {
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
            y2b y2bVar2 = this.F;
            int[] iArr = this.P;
            y2bVar2.getLocationInWindow(iArr);
            View view = this.E;
            int[] iArr2 = this.O;
            view.getLocationInWindow(iArr2);
            this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float h = kq1.h(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float U1 = am.U1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                float[] fArr3 = this.N;
                fArr3[i5] = U1;
                int i6 = i5 + 1;
                fArr3[i6] = am.U1(fArr2[i6], (fArr[i6] * 0.7826087f) + h, this.F0);
            }
            Matrix matrix2 = this.K;
            boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
            Matrix matrix3 = this.J;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.F.invalidate();
            }
            vyc vycVar2 = this.e;
            Matrix matrix4 = vycVar2.c;
            Matrix matrix5 = vycVar2.e;
            Matrix matrix6 = vycVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!vycVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    vycVar2.n = true;
                    vycVar2.O.invalidate();
                }
            }
            float U12 = am.U1(1.0f, 1.0952381f, this.F0);
            this.C0.setPivotX(0.0f);
            this.C0.setPivotY(0.0f);
            this.C0.setScaleX(U12);
            this.C0.setScaleY(U12);
        }
    }

    @Override // thc
    public final void c0(ggc ggcVar, View view) {
        b85 b85Var;
        Object obj = ggcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            N0((TL_wallet.nftItem) obj);
            return;
        }
        if (ggcVar.d == -10001 && (b85Var = this.M0) != null) {
            b85Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            M0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) ggcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void c1() {
        y2b y2bVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.A0 == null || this.E == null || (y2bVar = this.F) == null || this.simpleActionBar == null) {
            return;
        }
        y2bVar.bringToFront();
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
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + am.M(24.0f)) * this.F0 : 0.0f;
        float U1 = am.U1(1.0f, 0.8f, this.F0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(U1);
        this.e.setScaleY(U1);
        this.e.setAlpha(1.0f - Utilities.l(am.A1(i, 0.75f, 1.0f)));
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
            float M = (am.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M = xz6.d(0.9f - f4, this.e.getHeight(), 2.0f, M);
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
                    am.r(this.T0);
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
                width = am.U1(width, width2, l);
                M = am.U1(M, y, l);
                f4 = am.U1(f4, 1.0f, l);
                f3 = am.U1(f3, 1.0f, l);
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
            am.E2(this.A0);
            this.G = z3;
            if (z3) {
                this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.A0.layout(0, 0, rect.width(), rect.height());
                b1();
            } else {
                vyc vycVar = this.e;
                vycVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = vycVar.N;
                am.E2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                qzc qzcVar = vycVar.P;
                qzcVar.setScaleX(1.0f);
                qzcVar.setScaleY(1.0f);
                vycVar.F.addView(linearLayout2, vycVar.Q);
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
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-am.M(8.0f)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        k1d k1dVar = this.p0;
        return (k1dVar == null || !k1dVar.q0) && super.canBeginSlide();
    }

    @Override // thc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        Y0();
        dzc dzcVar = this.y0;
        if (dzcVar != null) {
            dzcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        whc[] whcVarArr = this.z0;
        final byte b = 0;
        whcVarArr[0] = null;
        byte b2 = 1;
        whcVarArr[1] = null;
        b85 b85Var = this.M0;
        boolean z = (b85Var == null || b85Var.a.isEmpty()) ? false : true;
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        } else if (this.N0) {
            this.k0 = 1;
        }
        k1d k1dVar = this.p0;
        if (k1dVar != null) {
            k1dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        ni6 ni6Var = new ni6(this, context);
        ni6Var.addView(createView, b1f.c(-1.0f, -1));
        this.fragmentView = ni6Var;
        hxb.h(jwb.a7, getResourceProvider(), ni6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        wta D = this.simpleActionBar.D();
        final byte b3 = 2;
        xta a = D.a(2, R.drawable.scan_qr);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: lxc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                hzc hzcVar = this.b;
                switch (b4) {
                    case 0:
                        hzcVar.R0();
                        break;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        break;
                    case 2:
                        hzcVar.D0();
                        break;
                    case 3:
                        hzcVar.E0();
                        break;
                    default:
                        hzcVar.F0();
                        break;
                }
            }
        });
        xta a2 = D.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new n15(this, context, a2, (byte) 26));
        dyc dycVar = new dyc(this, context, b2);
        this.S = dycVar;
        dycVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(4.0f));
        syc sycVar = new syc(this, context);
        this.T = sycVar;
        sycVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new nxc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(jh6.M0(2131742439, null));
        this.U = m0(this.V, new nxc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = m0(textView2, new nxc(this, b));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = m0(textView3, new nxc(this, b2));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = m0(textView4, new nxc(this, b3));
        final byte b4 = 3;
        final byte b5 = 4;
        this.c0 = new h3d(context, getResourceProvider(), new nxc(this, b4), new nxc(this, b5));
        this.S.addView(this.T, b1f.c(-2.0f, -1));
        hc6 hc6Var = new hc6(context, null);
        this.f0 = hc6Var;
        this.h0 = false;
        hc6Var.setAlpha(0.0f);
        hc6 hc6Var2 = this.f0;
        int i = jwb.z6;
        hxb.X(hc6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Z0(jh6.M0(2131742497, null), jwb.Xc, this.resourceProvider, new gh1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, b1f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        tyc tycVar = new tyc(this, context, b);
        this.g0 = tycVar;
        tycVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = jwb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = jwb.i6;
        pg0 Z = jwb.Z(themedColor, jwb.v(themedColor2, getThemedColor(i3)), 16, 16);
        dxb M = hxb.M(i2);
        dxb p = hxb.p(i2, i3);
        ewb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        hxb.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, b1f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = am.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new uyc());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.j0.addView(imageView, b1f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        hxb.X(textView5, jwb.q7, this.resourceProvider);
        ku2.q(16.0f, 1, 2131742594, textView5, null);
        this.j0.addView(textView5, b1f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.j0.setOnClickListener(new View.OnClickListener(this) { // from class: lxc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                hzc hzcVar = this.b;
                switch (b42) {
                    case 0:
                        hzcVar.R0();
                        break;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        break;
                    case 2:
                        hzcVar.D0();
                        break;
                    case 3:
                        hzcVar.E0();
                        break;
                    default:
                        hzcVar.F0();
                        break;
                }
            }
        });
        n7f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, b1f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, b1f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        y2b y2bVar = new y2b(this, context);
        this.F = y2bVar;
        y2bVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        vyc vycVar = new vyc(this, context);
        this.e = vycVar;
        vycVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: lxc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                hzc hzcVar = this.b;
                switch (b42) {
                    case 0:
                        hzcVar.R0();
                        break;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        break;
                    case 2:
                        hzcVar.D0();
                        break;
                    case 3:
                        hzcVar.E0();
                        break;
                    default:
                        hzcVar.F0();
                        break;
                }
            }
        });
        this.a.E2.b.add(this.x);
        tyc tycVar2 = new tyc(this, context, (byte) 1);
        this.f = tycVar2;
        tycVar2.setImportantForAccessibility(2);
        wyc wycVar = new wyc(this, context);
        this.n = wycVar;
        wycVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, b1f.c(-2.0f, -1));
        ni6Var.addView(this.n, b1f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(rjc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        xwb xwbVar = new xwb((byte) 22, context, this);
        this.H0 = xwbVar;
        xwbVar.setOrientation(0);
        this.H0.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(12.0f));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        l61Var.setRoundRadius(24);
        this.J0 = l61Var;
        l61Var.setText(jh6.M0(2131742774, null));
        this.H0.addView(this.J0, b1f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: lxc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                hzc hzcVar = this.b;
                switch (b42) {
                    case 0:
                        hzcVar.R0();
                        break;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        break;
                    case 2:
                        hzcVar.D0();
                        break;
                    case 3:
                        hzcVar.E0();
                        break;
                    default:
                        hzcVar.F0();
                        break;
                }
            }
        });
        l61 l61Var2 = new l61(this.resourceProvider, context, true);
        l61Var2.setRoundRadius(24);
        this.K0 = l61Var2;
        l61Var2.setText(jh6.M0(2131742572, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: lxc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                hzc hzcVar = this.b;
                switch (b42) {
                    case 0:
                        hzcVar.R0();
                        break;
                    case 1:
                        hzcVar.presentFragment(new tfc(6, null));
                        break;
                    case 2:
                        hzcVar.D0();
                        break;
                    case 3:
                        hzcVar.E0();
                        break;
                    default:
                        hzcVar.F0();
                        break;
                }
            }
        });
        this.H0.addView(this.K0, b1f.m(1.0f, 0, 48, 4, 0, 0));
        e1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        k1d k1dVar2 = new k1d(this, this.e, new qec(this, ni6Var, b5), null);
        this.p0 = k1dVar2;
        ni6Var.addView(k1dVar2, b1f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new dyc(this, context, b);
        rs1 rs1Var = new rs1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = rs1Var;
        rs1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new ko0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        brc k = this.x0.k(-2, true);
        this.m0 = k;
        k.i(i, jwb.G6, i, i3, i2);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        xm0 l = o2e.l(this.resourceProvider);
        brc brcVar = this.m0;
        rm0 c = baseSimpleGlass.c.c(brcVar, null, false);
        c.q(l);
        c.s(am.M(20.0f));
        brcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(am.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        y1d y1dVar = new y1d(context, this.m0, this.resourceProvider, new rxc(this, b), new rxc(this, (byte) 1), new rxc(this, b3));
        this.o0 = y1dVar;
        y1dVar.setClipChildren(false);
        y1d y1dVar2 = this.o0;
        rm0 c2 = baseSimpleGlass.c.c(y1dVar2, null, false);
        c2.q(l);
        c2.s(am.M(20.0f));
        y1dVar2.y = c2;
        y1dVar2.invalidate();
        this.n0.addView(this.o0, b1f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        k1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        k1d k1dVar3 = this.p0;
        viewGroup.addView(frameLayout4, k1dVar3 != null ? viewGroup.indexOfChild(k1dVar3) : viewGroup.getChildCount(), b1f.e(-1, 40, 48));
        S0(this.l0);
        b85 b85Var2 = this.M0;
        if (b85Var2 != null) {
            this.p0.a0(b85Var2);
        }
        this.a.j(new y6b(this, (byte) 13));
        rhc rhcVar = this.a.h3;
        rhcVar.r = false;
        rhcVar.O(false);
        dzc dzcVar2 = new dzc(this);
        this.y0 = dzcVar2;
        dzcVar2.b(this.a);
        a1();
        this.L0.i();
        this.simpleActionBar.post(new nxc(this, (byte) 15));
        this.a.post(new nxc(this, (byte) 16));
        return this.fragmentView;
    }

    @Override // thc
    public final boolean d0(ggc ggcVar, View view) {
        k1d k1dVar;
        if (!(view instanceof y0d) || (k1dVar = this.p0) == null) {
            return false;
        }
        k1dVar.T((y0d) view);
        return true;
    }

    public final void d1(float f) {
        int themedColor = getThemedColor(jwb.G6);
        this.B0.setTextColor(am.e2(f, -1, themedColor));
        io ioVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = vo2.f(fArr[8], z0d.p(-7868417, 0, fArr), z0d.p(-7868417, 3, fArr));
        }
        ioVar.setTextColor(am.e2(f, i, vo2.o(themedColor, ru7.Y1)));
        rzc rzcVar = this.D0;
        if (rzcVar != null) {
            rzcVar.y = am.e2(f, -1, getThemedColor(jwb.Di));
        }
        yyc yycVar = this.E0;
        if (yycVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = vo2.f(fArr2[8], z0d.p(-9577217, 0, fArr2), z0d.p(-9577217, 3, fArr2));
            }
            yycVar.a = vo2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        rhc rhcVar;
        if (i2 == this.currentAccount) {
            if (i == ru7.e4 && this.B0 != null) {
                a1();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == ru7.B3) {
                n1();
                return;
            }
            if (i == ru7.g4) {
                l1();
                return;
            }
            byte b = 0;
            if (i == ru7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        ya yaVar2 = this.a;
                        if (yaVar2 == null || (rhcVar = yaVar2.h3) == null) {
                            return;
                        }
                        rhcVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new sc(b), new p7b(this, (byte) 12));
                return;
            }
            if (i != ru7.f4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.L0;
            if (obj2 != bVar || (yaVar = this.a) == null || yaVar.h3 == null) {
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
        float f2 = z0d.j(getThemedColor(jwb.a7))[0];
        boolean z = f2 < 0.6f;
        int themedColor = getThemedColor(jwb.Di);
        float f3 = 0.0f;
        if (fArr != null && fArr.length >= 18) {
            int[] iArr = new int[2];
            for (int i = 0; i < 2; i++) {
                int i2 = i << 2;
                float f4 = fArr[i2 + 10];
                iArr[i] = f4 < 0.0f ? themedColor : z0d.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
            }
            themedColor = vo2.f(fArr[8], iArr[0], iArr[1]);
        }
        if (z) {
            f3 = f2 + 0.25f;
            f = 1.0f;
        } else {
            f = f2 - 0.2f;
        }
        float[] j = z0d.j(themedColor);
        float f5 = j[0];
        if (f5 < f3 || f5 > f) {
            themedColor = (themedColor & (-16777216)) | (z0d.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
        }
        if (themedColor != this.W0) {
            this.W0 = themedColor;
            int themedColor2 = vo2.h(themedColor) <= 0.550000011920929d ? getThemedColor(jwb.Hi) : -16777216;
            l61[] l61VarArr = {this.J0, this.K0};
            for (int i3 = 0; i3 < 2; i3++) {
                l61 l61Var = l61VarArr[i3];
                l61Var.setColor(themedColor);
                l61Var.setTextColor(themedColor2);
            }
        }
    }

    public final void f1() {
        ya yaVar = this.a;
        if (yaVar == null || this.e == null) {
            return;
        }
        float b = yaVar.E2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
    }

    public final void g1(boolean z) {
        boolean U0 = U0();
        ya yaVar = this.a;
        whc[] whcVarArr = this.z0;
        if (yaVar != null && this.w0 != U0) {
            this.w0 = U0;
            yaVar.G0();
            for (whc whcVar : whcVarArr) {
                if (whcVar != null) {
                    whcVar.G0();
                }
            }
            this.a.h3.O(false);
            this.a.g3.g1(0, 0);
            this.a.post(new nxc(this, (byte) 16));
        }
        if (U0) {
            return;
        }
        for (whc whcVar2 : whcVarArr) {
            if (whcVar2 != null) {
                h1(whcVar2, z);
            }
        }
        dyc dycVar = this.t0;
        if (dycVar != null) {
            dycVar.post(new nxc(this, (byte) 8));
            this.t0.post(new nxc(this, (byte) 9));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i1(int i) {
        whc whcVar = this.z0[i];
        if (whcVar != null) {
            ya yaVar = this.a;
            int paddingTop = (yaVar != null ? yaVar.getPaddingTop() : 0) + this.u0 + (i == 1 ? am.M(4.0f) : 0);
            ya yaVar2 = this.a;
            int paddingBottom = (yaVar2 != null ? yaVar2.getPaddingBottom() : 0) + (i == 1 ? am.M(12.0f) : 0);
            if (whcVar.getPaddingTop() == paddingTop && whcVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = whcVar.canScrollVertically(-1);
            if (i == 1) {
                whcVar.setPadding(am.M(9.0f), paddingTop, am.M(9.0f), paddingBottom);
            } else {
                whcVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            whcVar.g3.g1(0, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        am.r(this.T0);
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
        byte b = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q0, f);
        this.S0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.S0.setInterpolator(z ? new r63(0.05d, 0.7d, 0.1d, 1.0d) : new r63(0.4d, 0.0d, 0.2d, 1.0d));
        this.S0.addUpdateListener(new qxc(this, (byte) 1));
        this.S0.addListener(new ivc(this, b));
        this.S0.start();
    }

    public final void j1() {
        dyc dycVar;
        if (this.n0 != null) {
            boolean w0 = w0();
            if (this.v0 != w0 && (dycVar = this.t0) != null) {
                this.v0 = w0;
                dycVar.invalidate();
            }
            View view = u0() ? (View) this.t0.getParent() : null;
            boolean z = view != null && (this.r0 > 0.0f || this.s0 != null);
            this.n0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            qta qtaVar = this.simpleActionBar;
            int height = qtaVar != null ? qtaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + am.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + am.M(2.0f);
                float M = (am.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        qta qtaVar;
        if (this.F == null || (qtaVar = this.simpleActionBar) == null || !(qtaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.F.getParent() != this.simpleActionBar) {
            am.E2(this.F);
            this.simpleActionBar.addView(this.F, b1f.c(56.0f, -1));
        }
        this.F.bringToFront();
        this.F.post(new nxc(this, (byte) 16));
    }

    public final void k1() {
        y1d y1dVar = this.o0;
        if (y1dVar == null || this.x0 == null || y1dVar.x == 0.0f) {
            return;
        }
        y1dVar.x = 0.0f;
        y1dVar.c.setVisibility(8);
        y1dVar.invalidate();
    }

    public final void l1() {
        ya yaVar;
        rhc rhcVar;
        h3d h3dVar;
        s85 c = s85.c(this.currentAccount);
        boolean V0 = V0();
        if (V0 && (h3dVar = this.c0) != null) {
            h3dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        n1();
        if (V0 == this.d0 || (yaVar = this.a) == null || (rhcVar = yaVar.h3) == null) {
            return;
        }
        rhcVar.O(true);
    }

    public final FrameLayout m0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(am.M(16.0f), am.M(14.0f), am.M(16.0f), am.M(14.0f));
        int i = jwb.i6;
        pg0 f0 = jwb.f0(getThemedColor(i), 2, -1);
        dxb M = hxb.M(i);
        ewb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        hxb.j(frameLayout, f0, null, M, resourceProvider);
        hxb.X(textView, jwb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        textView.setGravity(19);
        frameLayout.addView(textView, b1f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        hxb.s(imageView, jwb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, b1f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new kn3(runnable, (byte) 11));
        textView.setDuplicateParentStateEnabled(true);
        n7f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, b1f.o(-1, -2));
        return frameLayout;
    }

    public final void m1() {
        s85 c;
        TL_wallet.walletStakingInfo b;
        nxc nxcVar = this.e0;
        am.r(nxcVar);
        if (this.b0 == null || (b = (c = s85.c(this.currentAccount)).b()) == null || b.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        wo2 wo2Var = new wo2(R.drawable.mini_gram_16, 0);
        wo2Var.d = false;
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
        spannableStringBuilder.setSpan(new pr4(jwb.Di, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int k = c.k();
        this.b0.setText(k > 0 ? jh6.V(null, null, 2131742507, spannableStringBuilder, s85.a(k)) : jh6.V(null, null, 2131742506, spannableStringBuilder));
        if (k > 0) {
            am.g3(nxcVar, 1000L);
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
        syc sycVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        sycVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(D.j)) ? false : true, z2);
        if (TextUtils.isEmpty(D.y())) {
            j = 0;
        } else {
            ArrayList arrayList = D.J;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                f85 f85Var = (f85) obj;
                if (!f85Var.e) {
                    long j2 = f85Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.X.setText(r0(2131742631, j));
        }
        this.T.j(this.W, z3, z2);
        long j3 = o5b.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.Z.setText(r0(2131742669, j3));
        }
        this.T.j(this.Y, z4, z2);
        TL_wallet.walletStakingInfo b = s85.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z = true;
        }
        m1();
        this.T.j(this.a0, z, z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        i79 i79Var = this.V0;
        if (i79Var != null) {
            if (z) {
                i79Var.e();
            }
            return false;
        }
        y1d y1dVar = this.o0;
        if (y1dVar == null || !y1dVar.E) {
            return super.onBackPressed(z);
        }
        if (z) {
            y1dVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        dzc dzcVar = this.y0;
        if (dzcVar != null) {
            dzcVar.c();
        }
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.G0();
        }
        whc s0 = s0();
        if (s0 != null) {
            s0.G0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (jzc.k0.compareAndSet(false, true)) {
            jzc.l0.postRunnable(new gh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, ru7.e4);
        getNotificationCenter().b(this, ru7.B3);
        getNotificationCenter().b(this, ru7.f4);
        getNotificationCenter().b(this, ru7.g4);
        getNotificationCenter().b(this, ru7.s0);
        c D = c.D(this.currentAccount);
        b85 B = D.B();
        this.M0 = B;
        nxc nxcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(nxcVar)) {
            arrayList.add(nxcVar);
        }
        t23 t23Var = this.c1;
        if (t23Var != null) {
            t23Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new t23((Object) D, i, (byte) 14);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new sc(b), new p7b(this, (byte) 12));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        i79 i79Var = this.V0;
        if (i79Var != null) {
            i79Var.g();
            am.E2(this.V0);
            this.V0 = null;
        }
        am.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        k1d k1dVar = this.p0;
        if (k1dVar != null) {
            k1dVar.p();
        }
        vyc vycVar = this.e;
        if (vycVar != null) {
            vycVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        b85 b85Var = this.M0;
        if (b85Var != null) {
            b85Var.d.remove(this.O0);
        }
        Y0();
        dzc dzcVar = this.y0;
        if (dzcVar != null) {
            dzcVar.b(null);
        }
        getNotificationCenter().n(this, ru7.e4);
        getNotificationCenter().n(this, ru7.B3);
        getNotificationCenter().n(this, ru7.f4);
        getNotificationCenter().n(this, ru7.g4);
        getNotificationCenter().n(this, ru7.s0);
        am.r(this.e0);
        am.E2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        t23 t23Var = this.c1;
        if (t23Var != null) {
            t23Var.run();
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
        hc6 hc6Var = this.f0;
        if (hc6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hc6Var.getLayoutParams();
            layoutParams.bottomMargin = am.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        i79 i79Var = this.V0;
        if (i79Var != null) {
            i79Var.g();
            am.E2(this.V0);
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
        alertDialog$Builder.a.U = am.V2(jh6.M0(2131746161, null));
        alertDialog$Builder.j(jh6.M0(2131746958, null), new oxc(this));
        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
        int i2 = jwb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, jwb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            qtaVar.post(new nxc(this, (byte) 15));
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
            vyc vycVar = this.e;
            if (vycVar != null && this.J0 != null && this.K0 != null) {
                e1(vycVar.getStickerStyle());
            }
            hc6 hc6Var = this.f0;
            if (hc6Var != null) {
                hc6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            syc sycVar = this.T;
            if (sycVar != null) {
                sycVar.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null && qtaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(am.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, b1f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        qta qtaVar2 = this.simpleActionBar;
        if (qtaVar2 != null) {
            qtaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(am.M(20.0f));
        }
        getBaseSimpleGlass().p = new ic0(this, (byte) 13);
    }

    public final CharSequence r0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        wo2 wo2Var = new wo2(R.drawable.mini_gram_16, 0);
        wo2Var.d = false;
        spannableStringBuilder.setSpan(wo2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new pr4(jwb.Di, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return jh6.V(null, null, i, spannableStringBuilder);
    }

    public final whc s0() {
        if (u0()) {
            rs1 rs1Var = this.x0;
            View currentView = rs1Var == null ? null : rs1Var.getCurrentView();
            if (currentView instanceof whc) {
                return (whc) currentView;
            }
        }
        return null;
    }

    public final boolean u0() {
        dyc dycVar;
        if (this.w0 || (dycVar = this.t0) == null || !dycVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.t0.getParent();
        ya yaVar = this.a;
        return parent == yaVar.g3.m(yaVar.h3.E.size() - 1);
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
        ya yaVar = this.a;
        return yaVar != null && (m = yaVar.g3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean w0() {
        dyc dycVar = this.t0;
        return dycVar != null && this.a != null && (dycVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(Context context, xta xtaVar, View view) {
        c D = c.D(this.currentAccount);
        final uz5 L = uz5.L(this, view);
        L.d0(0.0f, -am.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        uz5 M = L.M();
        M.b(R.drawable.ic_ab_back, jh6.M0(2131742762, null), new vo1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        p0b p0bVar = new p0b((Object) this, (Object) linearLayout, (Object) D, (Object) L, (byte) 29);
        M.r(scrollView, b1f.o(-1, ru7.U5));
        L.b(R.drawable.wallet_globe, jh6.M0(2131742718, null), new ezb(p0bVar, L, M, (byte) 26), false);
        c8 B = L.B();
        z63 z63Var = D.h;
        String i = z63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131748506, null));
            spannableStringBuilder.setSpan(new sg6(am.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final uxc uxcVar = new uxc(D, new boolean[]{z63Var.f() != null}, B, p0bVar, (byte) 0);
        this.Y0.add(uxcVar);
        p0bVar.run();
        L.b(R.drawable.wallet_lock, jh6.M0(2131747315, null), new Runnable(this) { // from class: vxc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                uz5 uz5Var = L;
                hzc hzcVar = this.b;
                hzcVar.getClass();
                switch (b3) {
                    case 0:
                        uz5Var.v();
                        hzcVar.presentFragment(PasscodeActivity.o0());
                        break;
                    case 1:
                        uz5Var.v();
                        hzcVar.presentFragment(new t1d());
                        break;
                    case 2:
                        uz5Var.v();
                        hzcVar.presentFragment(new p3d());
                        break;
                    default:
                        uz5Var.v();
                        hzc.O0(hzcVar.getParentActivity(), hzcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, jh6.M0(2131742649, null), new Runnable(this) { // from class: vxc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                uz5 uz5Var = L;
                hzc hzcVar = this.b;
                hzcVar.getClass();
                switch (b3) {
                    case 0:
                        uz5Var.v();
                        hzcVar.presentFragment(PasscodeActivity.o0());
                        break;
                    case 1:
                        uz5Var.v();
                        hzcVar.presentFragment(new t1d());
                        break;
                    case 2:
                        uz5Var.v();
                        hzcVar.presentFragment(new p3d());
                        break;
                    default:
                        uz5Var.v();
                        hzc.O0(hzcVar.getParentActivity(), hzcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, jh6.M0(2131742726, null), new Runnable(this) { // from class: vxc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                uz5 uz5Var = L;
                hzc hzcVar = this.b;
                hzcVar.getClass();
                switch (b32) {
                    case 0:
                        uz5Var.v();
                        hzcVar.presentFragment(PasscodeActivity.o0());
                        break;
                    case 1:
                        uz5Var.v();
                        hzcVar.presentFragment(new t1d());
                        break;
                    case 2:
                        uz5Var.v();
                        hzcVar.presentFragment(new p3d());
                        break;
                    default:
                        uz5Var.v();
                        hzc.O0(hzcVar.getParentActivity(), hzcVar.getResourceProvider());
                        break;
                }
            }
        }, !D.g.d.isEmpty());
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, jh6.M0(2131742437, null), new Runnable(this) { // from class: vxc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                uz5 uz5Var = L;
                hzc hzcVar = this.b;
                hzcVar.getClass();
                switch (b32) {
                    case 0:
                        uz5Var.v();
                        hzcVar.presentFragment(PasscodeActivity.o0());
                        break;
                    case 1:
                        uz5Var.v();
                        hzcVar.presentFragment(new t1d());
                        break;
                    case 2:
                        uz5Var.v();
                        hzcVar.presentFragment(new p3d());
                        break;
                    default:
                        uz5Var.v();
                        hzc.O0(hzcVar.getParentActivity(), hzcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        zta simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(am.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                qta qtaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                zta menuOverlay = qtaVar.getMenuOverlay();
                if (menuOverlay != null && xtaVar.getParent() == qtaVar.d) {
                    menuOverlay.f(qtaVar, xtaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new ky0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: txc
                        public final /* synthetic */ hzc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            uxc uxcVar2 = uxcVar;
                            hzc hzcVar = this.b;
                            switch (b5) {
                                case 0:
                                    hzcVar.Y0.remove(uxcVar2);
                                    break;
                                default:
                                    hzcVar.Y0.remove(uxcVar2);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: txc
            public final /* synthetic */ hzc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                uxc uxcVar2 = uxcVar;
                hzc hzcVar = this.b;
                switch (b5) {
                    case 0:
                        hzcVar.Y0.remove(uxcVar2);
                        break;
                    default:
                        hzcVar.Y0.remove(uxcVar2);
                        break;
                }
            }
        };
        L.c0();
    }
}
