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
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class pxe extends yde implements a38 {
    public static Typeface h1;
    public zt1 A0;
    public kxe B0;
    public LinearLayout D0;
    public ip E0;
    public ip F0;
    public aye G0;
    public View H;
    public fxe H0;
    public mtd I;
    public float I0;
    public boolean J;
    public float J0;
    public csd K0;
    public float L0;
    public z71 M0;
    public z71 N0;
    public b O0;
    public me5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public lwe V;
    public ValueAnimator V0;
    public zwe W;
    public FrameLayout X;
    public u4b X0;
    public TextView Y;
    public zg9 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public cxe e;
    public TextView e0;
    public boolean e1;
    public axe f;
    public s1f f0;
    public f53 f1;
    public boolean g0;
    public a5b g1;
    public int h;
    public pj6 i0;
    public axe j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public dxe n;
    public boolean o0;
    public epe p0;
    public FrameLayout q0;
    public int r;
    public k0f r0;
    public boolean s;
    public uze s0;
    public float u0;
    public ValueAnimator v0;
    public lwe w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final d3b w = new d3b((Object) this, (byte) 17);
    public final wz3 x = new wz3(this, 3);
    public final Rect K = new Rect();
    public final Matrix L = new Matrix();
    public final Matrix M = new Matrix();
    public final Matrix N = new Matrix();
    public final float[] O = new float[8];
    public final float[] P = new float[8];
    public final float[] Q = new float[8];
    public final int[] R = new int[2];
    public final int[] S = new int[2];
    public final int[] T = new int[2];
    public final int[] U = new int[2];
    public final xve h0 = new xve(this, 5);
    public int n0 = 0;
    public String t0 = "";
    public final cee[] C0 = new cee[2];
    public final xve R0 = new xve(this, 6);
    public final xve W0 = new xve(this, 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = h1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface r1 = an.r1("fonts/rmono.ttf");
            h1 = r1;
            return r1;
        }
        zl.e();
        Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
        h1 = build;
        return build;
    }

    public static boolean E0(String str) {
        if (str != null) {
            return "t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str);
        }
        return false;
    }

    public static boolean F0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && E0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && z1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [fpe, owe] */
    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, lhe lheVar, jhe jheVar, byte[] bArr, ik2 ik2Var, krd krdVar) {
        TL_wallet.nftItem nftitem;
        lz7[] lz7VarArr;
        View[] viewArr;
        jhe jheVar2;
        LinearLayout s0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                geb gebVar = new geb(context, i, 0L, krdVar, null);
                gebVar.j3 = wallettransaction;
                v98 c = v98.c(wallettransaction);
                gebVar.Z1.setStatusPill(c != null ? c.e() : null);
                gebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                gebVar.show();
                return;
            }
        }
        lz7[] lz7VarArr2 = new lz7[1];
        View[] viewArr2 = new View[1];
        b J = c.F(i).J();
        ArrayList arrayList = new ArrayList(J.c);
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (arrayList.get(i2) == wallettransaction || c.D0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                break;
            } else {
                i2++;
            }
        }
        if (lheVar == null && ik2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? oweVar = new owe(context, krdVar, arrayList, J, i, rect, viewArr);
            oweVar.setPosition(i2);
            lz7VarArr = lz7VarArr2;
            oweVar.setAdapter(new pwe(arrayList, context, krdVar, rect, i, lz7VarArr2));
            jheVar2 = jheVar;
            s0 = oweVar;
        } else {
            lz7VarArr = lz7VarArr2;
            viewArr = viewArr2;
            jheVar2 = jheVar;
            s0 = s0(context, i, wallettransaction, lheVar, jheVar, bArr, ik2Var, krdVar, lz7VarArr, false);
        }
        lz7[] lz7VarArr3 = lz7VarArr;
        qwe qweVar = new qwe(context, s0, krdVar, s0, viewArr, context);
        lz7VarArr3[0] = qweVar;
        if ((s0 instanceof fpe) && jheVar2 != null) {
            qweVar.m(new lse(jheVar2, wallettransaction, (byte) 9));
        }
        lz7VarArr3[0].s0(lheVar != null);
        lz7 lz7Var = lz7VarArr3[0];
        lz7Var.U0 = false;
        lz7Var.show();
    }

    public static void X0(Context context, krd krdVar) {
        d01 h = de9.h(1, krdVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(16.0f);
        int i = ord.b5;
        Drawable Z = ord.Z(M, ord.u0(i, krdVar));
        msd M2 = qsd.M(i);
        frameLayout.setBackground(Z);
        qsd.j(frameLayout, Z, M2, null, krdVar);
        frameLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, tzg.c(-2.0f, -1));
        linearLayout.addView(new vye(e38.p2, context, false), tzg.t(e38.p2, e38.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131742539, null));
        qsd.X(textView, ord.d5, krdVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(an.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(qo6.M0(2131742538, null));
        int i2 = ord.t6;
        qsd.X(l, i2, krdVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(an.M(1.0f), 1.0f);
        linearLayout.addView(l, tzg.t(-1, -2, 1, 0, 0, 0, 24));
        hxe hxeVar = new hxe(context, krdVar);
        hxeVar.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
        hxeVar.a(R.drawable.wallet_learn_instant, qo6.M0(2131742441, null), qo6.M0(2131742440, null));
        linearLayout.addView(hxeVar, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        hxe hxeVar2 = new hxe(context, krdVar);
        hxeVar2.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
        hxeVar2.a(R.drawable.wallet_learn_fees, qo6.M0(2131742510, null), qo6.M0(2131742509, null));
        linearLayout.addView(hxeVar2, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        hxe hxeVar3 = new hxe(context, krdVar);
        hxeVar3.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
        hxeVar3.a(R.drawable.wallet_learn_verified, qo6.M0(2131742626, null), qo6.M0(2131742625, null));
        linearLayout.addView(hxeVar3, tzg.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        z71 g = ayb.g(24, krdVar, context, true);
        g.setText(qo6.M0(2131742543, null));
        linearLayout.addView(g, tzg.t(-1, 48, 1, 0, 0, 0, 0));
        m6h.b(g, 0.02f, 1.1f);
        pj6 pj6Var = new pj6(context, null);
        qsd.X(pj6Var, i2, krdVar);
        pj6Var.setTextSize(1, 13.0f);
        pj6Var.setGravity(17);
        pj6Var.setText(j1(qo6.M0(2131742366, null), ord.Rc, krdVar, new cj1(context, (byte) 26)));
        linearLayout.addView(pj6Var, tzg.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.Q = frameLayout;
        d01[] d01VarArr = {h};
        d01VarArr[0].o0(true);
        d01VarArr[0].D();
        g.setOnClickListener(new g5(d01VarArr, (byte) 8));
        d01VarArr[0].show();
    }

    public static void Y0(int i, krd krdVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, krdVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final zc9 zc9Var, final krd krdVar) {
        final d01 d01Var = new d01(1, krdVar, context, false);
        d01Var.p0(-12207881);
        d01Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new oxe());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, tzg.f(-2.0f, -1, 55, an.M(12.0f), an.M(30.0f), an.M(12.0f), an.M(12.0f) + an.n));
        nxe nxeVar = new nxe(context, str);
        if (!z) {
            nxeVar.b.setText(qo6.M0(2131746064, null));
        }
        linearLayout.addView(nxeVar, tzg.r(e38.K4, e38.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131742463, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(an.M(1.0f), 1.0f);
        linearLayout.addView(textView, tzg.t(-1, -2, 1, 24, 0, 24, 20));
        final z71 z71Var = new z71(null, context, true);
        z71Var.setRoundRadius(24);
        z71Var.setColor(-1);
        z71Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new hr2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131742624, null));
        } else {
            hr2 hr2Var = new hr2(R.drawable.mini_gram_24, 0);
            hr2Var.c(an.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(hr2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qo6.M0(2131742439, null));
        }
        z71Var.setText(spannableStringBuilder);
        linearLayout.addView(z71Var, tzg.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            z71Var.setVisibility(zc9Var != null ? 0 : 8);
        }
        View l = kl4.l(context, R.drawable.ic_close_white);
        l.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        l.setContentDescription(qo6.M0(2131751964, null));
        m6h.a(l);
        frameLayout.addView(l, tzg.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        d01Var.Q = frameLayout;
        d01Var.w = true;
        d01Var.w0 = false;
        d01Var.x0 = false;
        d01Var.E(-12207881);
        l.setOnClickListener(new li(d01Var, (byte) 7));
        nxeVar.f = new hz2(str, b);
        d01Var.show();
        d01Var.u0(-12207881);
        an.t3(d01Var, -12207881, false, null);
        an.n3(d01Var, false);
        if (Build.VERSION.SDK_INT >= 29 && d01Var.getWindow() != null) {
            d01Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        z71Var.setOnClickListener(new View.OnClickListener() { // from class: zve
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                d01 d01Var2 = d01Var;
                if (!z2) {
                    d01Var2.dismiss();
                    zc9Var.run();
                    return;
                }
                z71 z71Var2 = z71Var;
                if (z71Var2.U) {
                    return;
                }
                z71Var2.setLoading(true);
                ewe eweVar = new ewe(z71Var2, d01Var2, krdVar, (byte) 0);
                int i2 = i;
                c F = c.F(i2);
                F.H0(new uud(i2, eweVar, F, (byte) 7));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, krd krdVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new fj1(i, krdVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void r1(cee ceeVar, boolean z) {
        boolean canScrollVertically = ceeVar.canScrollVertically(-1);
        ceeVar.j3.O(z);
        ceeVar.e0();
        if (canScrollVertically) {
            return;
        }
        ceeVar.i3.g1(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0548  */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout s0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, lhe lheVar, jhe jheVar, byte[] bArr, ik2 ik2Var, krd krdVar, lz7[] lz7VarArr, boolean z) {
        String A;
        String str;
        rwe rweVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        SpannableString[] spannableStringArr;
        wmd wmdVar;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        ImageView imageView2;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        swe sweVar;
        int i3;
        uwe uweVar;
        final lz7[] lz7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        final krd krdVar2 = krdVar;
        boolean z2 = lheVar != null;
        final ?? j = de9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        j.addView(frameLayout, tzg.o(-1, 56));
        int i4 = ord.A6;
        ord.u0(i4, krdVar2);
        int i5 = ord.c6;
        int u0 = ord.u0(i5, krdVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView3, i4, krdVar2, mode);
        e4a d0 = ord.d0(u0, 1, -1);
        msd M = qsd.M(i5);
        imageView3.setBackground(d0);
        qsd.j(imageView3, d0, null, M, krdVar2);
        imageView3.setContentDescription(qo6.M0(2131751964, null));
        frameLayout.addView(imageView3, tzg.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        qsd.s(imageView4, i4, krdVar2, mode);
        e4a d02 = ord.d0(u0, 1, -1);
        msd M2 = qsd.M(i5);
        imageView4.setBackground(d02);
        qsd.j(imageView4, d02, null, M2, krdVar2);
        imageView4.setContentDescription(qo6.M0(2131754834, null));
        imageView4.setVisibility(lheVar != null ? 8 : 0);
        frameLayout.addView(imageView4, tzg.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, tzg.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        vye vyeVar = new vye(e38.E1, context, z);
        vyeVar.setTag(vye.class);
        linearLayout2.addView(vyeVar, tzg.t(e38.E1, e38.E1, 1, 0, 0, 0, -8));
        rwe rweVar2 = new rwe(context);
        rweVar2.setSingleLine(true);
        rweVar2.setGravity(17);
        rweVar2.setIncludeFontPadding(false);
        rweVar2.setTextSize(1, 40.0f);
        rweVar2.setTypeface(an.o());
        linearLayout2.addView(rweVar2, tzg.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i6 = ord.t6;
        qsd.X(textView2, i6, krdVar2);
        linearLayout2.addView(textView2, tzg.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(ord.J(an.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, tzg.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, tzg.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(qo6.M0(2131742523, null));
            kl4.w(textView3, i4, krdVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, tzg.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            vg0 vg0Var = new vg0(context);
            vg0Var.setRoundRadius(an.M(12.0f));
            vg0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            qsd.x(vg0Var, mutate, i6, krdVar2, mode);
            oz5 c = yp2.c(nftitem, false);
            if (c != null) {
                vg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                vg0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(vg0Var, tzg.r(e38.E1, e38.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? qo6.M0(2131742619, null) : nftitem.name);
            kl4.w(textView4, i4, krdVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, tzg.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (lheVar != null) {
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            x8b x8bVar = new x8b(krdVar2, context, false);
                            x8bVar.r = false;
                            x8bVar.setTextSize(1, 15.0f);
                            qsd.X(x8bVar, i4, krdVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i7 = 0;
                            for (int i8 = 25; i7 < i8; i8 = 25) {
                                sb.append("a");
                                i7++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            gqd gqdVar = new gqd();
                            gqdVar.a |= 256;
                            spannableString.setSpan(new hqd(gqdVar, 0), 0, spannableString.length(), 33);
                            x8bVar.setText(spannableString);
                            vg7 vg7Var = new vg7(0, false, false, null);
                            vg7Var.x = false;
                            vg7Var.w = Integer.valueOf(ord.u0(ord.Sl, krdVar2));
                            x8bVar.setBackground(vg7Var);
                            x8bVar.setPadding(an.M(19.0f), an.M(6.0f), an.M(15.0f), an.M(11.0f));
                            linearLayout2.addView(x8bVar, tzg.t(-2, -2, 1, 32, 15, 32, 0));
                            m6h.a(x8bVar);
                            i2 = 1;
                            rweVar = rweVar2;
                            textView = textView2;
                            imageView = imageView4;
                            krdVar2 = krdVar;
                            x8bVar.setOnClickListener(new ib3(new boolean[]{false}, lz7VarArr, krdVar, x8bVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            wmd wmdVar2 = new wmd(context, krdVar2);
                            j.addView(wmdVar2, tzg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (lheVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = an.M(22.0f);
                                int M4 = an.M(22.0f);
                                int i9 = ord.U6;
                                ShapeDrawable a0 = ord.a0(M3, M4, ord.u0(i9, krdVar2));
                                msd M5 = qsd.M(i9);
                                frameLayout3.setBackground(a0);
                                qsd.j(frameLayout3, a0, M5, null, krdVar2);
                                final lse lseVar = new lse(textViewArr2, spannableStringArr2, (byte) 10);
                                final Runnable[] runnableArr = new Runnable[1];
                                krd krdVar3 = krdVar2;
                                spannableStringArr = spannableStringArr2;
                                final wm0 wm0Var = new wm0(runnableArr, textViewArr2, i, krdVar3, wallettransaction, strArr2, zArr2, bArr);
                                wmdVar = wmdVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                swe sweVar2 = new swe(context, krdVar3);
                                sweVar2.setHint(qo6.M0(2131742482, null));
                                sweVar2.setText(strArr2[0]);
                                sweVar2.setPadding(an.M(16.0f), an.M(f), an.M(64.0f), an.M(12.0f));
                                int i10 = ord.A6;
                                qsd.X(sweVar2, i10, krdVar3);
                                msd K = qsd.K(0.65f, i10);
                                qsd.n(sweVar2, 1, K.a, -1, 2, K.d, krdVar);
                                krdVar2 = krdVar;
                                sweVar2.setMaxLines(4);
                                frameLayout3.addView(sweVar2, tzg.d(-1, -2.0f, e38.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                sweVar2.addTextChangedListener(new twe(strArr2, lseVar, runnableArr, wm0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = j;
                                    sweVar = sweVar2;
                                    imageView2 = imageView3;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    m6h.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, tzg.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    qsd.s(imageView6, zArr2[0] ? ord.xi : ord.t6, krdVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = ord.c6;
                                    strArr = strArr2;
                                    e4a d03 = ord.d0(ord.u0(i11, krdVar2), 1, -1);
                                    msd M6 = qsd.M(i11);
                                    imageView6.setBackground(d03);
                                    qsd.j(imageView6, d03, null, M6, krdVar2);
                                    final ns5[] ns5VarArr = new ns5[1];
                                    sweVar = sweVar2;
                                    imageView2 = imageView3;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: gwe
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new ob1(imageView6, new AtomicBoolean(), zArr3, krdVar2, (byte) 1));
                                            duration.setInterpolator(d93.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            ns5[] ns5VarArr2 = ns5VarArr;
                                            ns5 ns5Var = ns5VarArr2[0];
                                            if (ns5Var != null) {
                                                ns5Var.f(true);
                                                ns5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                ns5 ns5Var2 = new ns5(context, 3);
                                                ns5VarArr2[0] = ns5Var2;
                                                ns5Var2.t();
                                                ns5Var2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                                                ns5Var2.v(qo6.M0(zArr3[0] ? 2131742470 : 2131742464, null));
                                                ns5Var2.setTranslationY(-(an.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                ns5Var2.q(1.0f, -an.M(26.0f));
                                                ns5Var2.s(20.0f);
                                                ns5Var2.u(an.M(12.0f), an.M(4.0f), ord.q1(0.25f, -16777216));
                                                frameLayout5.addView(ns5Var2, tzg.e(-1, e38.d3, 87));
                                                ns5Var2.y();
                                                ns5Var2.u0 = new oi(ns5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            lseVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            wm0 wm0Var2 = wm0Var;
                                            an.r(wm0Var2);
                                            an.i3(wm0Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = j;
                                    viewGroup = frameLayout3;
                                    krdVar2 = krdVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, tzg.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, tzg.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                spannableStringArr = spannableStringArr2;
                                wmdVar = wmdVar2;
                                linearLayout = j;
                                strArr = strArr2;
                                zArr = zArr2;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                sweVar = null;
                            }
                            z71 g = ayb.g(24, krdVar2, context, true);
                            g.setText(qo6.M0(2131747396, null));
                            linearLayout.addView(g, tzg.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            es5 es5Var = new es5(linearLayout, rweVar, textView, lz7VarArr, krdVar2, i, wmdVar, lheVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new lse(es5Var, wallettransactionArr, (byte) 11));
                            es5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                uweVar = null;
                            } else {
                                i3 = i;
                                uwe uweVar2 = new uwe(i3, wallettransactionArr, es5Var);
                                if (wallettransaction2.preview) {
                                    c F = c.F(i3);
                                    String str2 = wallettransaction2.id;
                                    mn7 mn7Var = new mn7((Object) wallettransaction2, (Object) es5Var, (Object) wallettransactionArr, (byte) 18);
                                    HashMap hashMap = F.O;
                                    b bVar = F.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i12 = 0;
                                        while (i12 < size) {
                                            Object obj = arrayList.get(i12);
                                            i12++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                mn7Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        mn7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        hkd hkdVar = new hkd();
                                        hkdVar.id = new ArrayList<>();
                                        hkdVar.id.add(str2);
                                        ConnectionsManager.getInstance(F.a).sendRequestTyped(hkdVar, new oc(b), new o((Object) F, (Object) mn7Var, (Object) str2, (byte) 15));
                                    }
                                }
                                uweVar = uweVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new vwe(es5Var, wallettransactionArr, uweVar, i3, jheVar, lz7VarArr, strArr3, zArr3));
                            if (lheVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                g.setText(qo6.V(null, null, 2131742443, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? qo6.M0(2131742619, null) : wallettransaction2.nft.name : c.y(Math.abs(wallettransaction2.amount), false)));
                                lz7VarArr2 = lz7VarArr;
                                g.setOnClickListener(new gi5(g, sweVar, lheVar, strArr3, zArr3, lz7VarArr2, krdVar, (byte) 2));
                            } else {
                                lz7VarArr2 = lz7VarArr;
                                if (ik2Var != null) {
                                    g.setText(qo6.M0(2131742483, null));
                                    g.setOnClickListener(new tld(ik2Var, lz7VarArr2, (byte) 20));
                                } else {
                                    g.setOnClickListener(new View.OnClickListener() { // from class: fwe
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b2 = b;
                                            lz7[] lz7VarArr3 = lz7VarArr2;
                                            switch (b2) {
                                                case 0:
                                                    lz7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    lz7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b2 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: fwe
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b22 = b2;
                                    lz7[] lz7VarArr3 = lz7VarArr2;
                                    switch (b22) {
                                        case 0:
                                            lz7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            lz7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new wf(lz7VarArr2, krdVar, i, imageView7, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        x8b x8bVar2 = new x8b(context);
                        x8bVar2.setTextSize(1, 15.0f);
                        qsd.X(x8bVar2, i4, krdVar2);
                        f = 11.0f;
                        x8bVar2.setText(p24.m(wallettransaction.comment, x8bVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        x8bVar2.setTextIsSelectable(true);
                        vg7 vg7Var2 = new vg7(0, false, false, null);
                        vg7Var2.x = false;
                        vg7Var2.w = Integer.valueOf(ord.u0(ord.Sl, krdVar2));
                        x8bVar2.setBackground(vg7Var2);
                        x8bVar2.setPadding(an.M(19.0f), an.M(9.0f), an.M(15.0f), an.M(8.0f));
                        linearLayout2.addView(x8bVar2, tzg.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    rweVar = rweVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    rweVar = rweVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                wmd wmdVar22 = new wmd(context, krdVar2);
                j.addView(wmdVar22, tzg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (lheVar != null) {
                }
                z71 g2 = ayb.g(24, krdVar2, context, true);
                g2.setText(qo6.M0(2131747396, null));
                linearLayout.addView(g2, tzg.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b3 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                es5 es5Var2 = new es5(linearLayout, rweVar, textView, lz7VarArr, krdVar2, i, wmdVar, lheVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new lse(es5Var2, wallettransactionArr2, (byte) 11));
                es5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new vwe(es5Var2, wallettransactionArr2, uweVar, i3, jheVar, lz7VarArr, strArr32, zArr32));
                if (lheVar != null) {
                }
                final byte b22 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: fwe
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b222 = b22;
                        lz7[] lz7VarArr3 = lz7VarArr2;
                        switch (b222) {
                            case 0:
                                lz7VarArr3[0].dismiss();
                                break;
                            default:
                                lz7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new wf(lz7VarArr2, krdVar, i, imageView72, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            A = walletTransactionPeer.address;
        } else {
            A = c.F(i).A();
        }
        str = A;
        if (lheVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        wmd wmdVar222 = new wmd(context, krdVar2);
        j.addView(wmdVar222, tzg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (lheVar != null) {
        }
        z71 g22 = ayb.g(24, krdVar2, context, true);
        g22.setText(qo6.M0(2131747396, null));
        linearLayout.addView(g22, tzg.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b32 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        es5 es5Var22 = new es5(linearLayout, rweVar, textView, lz7VarArr, krdVar2, i, wmdVar, lheVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new lse(es5Var22, wallettransactionArr22, (byte) 11));
        es5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new vwe(es5Var22, wallettransactionArr22, uweVar, i3, jheVar, lz7VarArr, strArr322, zArr322));
        if (lheVar != null) {
        }
        final byte b222 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: fwe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2222 = b222;
                lz7[] lz7VarArr3 = lz7VarArr2;
                switch (b2222) {
                    case 0:
                        lz7VarArr3[0].dismiss();
                        break;
                    default:
                        lz7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new wf(lz7VarArr2, krdVar, i, imageView722, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
    }

    public static String v0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static CharSequence w0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return qo6.M0(2131742333, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        while (true) {
            char c = '\n';
            if (i >= str.length()) {
                spannableStringBuilder.setSpan(new q1((Object) str, runnable, (byte) c), 0, spannableStringBuilder.length(), 33);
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

    public static SpannableStringBuilder x0(int i, long j, krd krdVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        hr2 hr2Var = new hr2(R.drawable.wallet_gram_small, 2);
        hr2Var.d = false;
        hr2Var.c(an.M(16.0f));
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence s = c.F(i).s(j, true);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(s);
            spannableStringBuilder.setSpan(new zw4(ord.t6, krdVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Uri y1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (E0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static String z1(Uri uri) {
        if (!E0(uri.getHost())) {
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

    public final boolean B0() {
        lwe lweVar;
        if (this.z0 || (lweVar = this.w0) == null || !lweVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.w0.getParent();
        za zaVar = this.a;
        return parent == zaVar.i3.m(zaVar.j3.H.size() - 1);
    }

    public final boolean C0() {
        View m;
        za zaVar = this.a;
        return zaVar != null && (m = zaVar.i3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean D0() {
        lwe lweVar = this.w0;
        return lweVar != null && this.a != null && (lweVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(Context context, u4b u4bVar, View view) {
        c F = c.F(this.currentAccount);
        final y66 L = y66.L(this, view);
        L.d0(0.0f, -an.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        y66 M = L.M();
        M.b(R.drawable.ic_ab_back, qo6.M0(2131742636, null), new sq1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        ose oseVar = new ose(this, linearLayout, F, L, (byte) 2);
        M.r(scrollView, tzg.o(-1, e38.U5));
        L.b(R.drawable.wallet_globe, qo6.M0(2131742591, null), new yle(oseVar, L, M, (byte) 9), false);
        c8 B = L.B();
        l93 l93Var = F.h;
        String i = l93Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new zn6(an.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final ose oseVar2 = new ose(F, new boolean[]{l93Var.f() != null}, B, oseVar, (byte) 3);
        this.b1.add(oseVar2);
        oseVar.run();
        L.b(R.drawable.wallet_lock, qo6.M0(2131747222, null), new Runnable(this) { // from class: dwe
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                y66 y66Var = L;
                pxe pxeVar = this.b;
                pxeVar.getClass();
                switch (b3) {
                    case 0:
                        y66Var.v();
                        pxeVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        y66Var.v();
                        pxeVar.presentFragment(new f0f());
                        break;
                    case 2:
                        y66Var.v();
                        pxeVar.presentFragment(new a2f());
                        break;
                    default:
                        y66Var.v();
                        pxe.X0(pxeVar.getParentActivity(), pxeVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, qo6.M0(2131742522, null), new Runnable(this) { // from class: dwe
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                y66 y66Var = L;
                pxe pxeVar = this.b;
                pxeVar.getClass();
                switch (b3) {
                    case 0:
                        y66Var.v();
                        pxeVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        y66Var.v();
                        pxeVar.presentFragment(new f0f());
                        break;
                    case 2:
                        y66Var.v();
                        pxeVar.presentFragment(new a2f());
                        break;
                    default:
                        y66Var.v();
                        pxe.X0(pxeVar.getParentActivity(), pxeVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, qo6.M0(2131742599, null), new Runnable(this) { // from class: dwe
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                y66 y66Var = L;
                pxe pxeVar = this.b;
                pxeVar.getClass();
                switch (b32) {
                    case 0:
                        y66Var.v();
                        pxeVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        y66Var.v();
                        pxeVar.presentFragment(new f0f());
                        break;
                    case 2:
                        y66Var.v();
                        pxeVar.presentFragment(new a2f());
                        break;
                    default:
                        y66Var.v();
                        pxe.X0(pxeVar.getParentActivity(), pxeVar.getResourceProvider());
                        break;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, qo6.M0(2131742306, null), new Runnable(this) { // from class: dwe
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                y66 y66Var = L;
                pxe pxeVar = this.b;
                pxeVar.getClass();
                switch (b32) {
                    case 0:
                        y66Var.v();
                        pxeVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        y66Var.v();
                        pxeVar.presentFragment(new f0f());
                        break;
                    case 2:
                        y66Var.v();
                        pxeVar.presentFragment(new a2f());
                        break;
                    default:
                        y66Var.v();
                        pxe.X0(pxeVar.getParentActivity(), pxeVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        w4b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(an.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                n4b n4bVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                w4b menuOverlay = n4bVar.getMenuOverlay();
                if (menuOverlay != null && u4bVar.getParent() == n4bVar.d) {
                    menuOverlay.h(n4bVar, u4bVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new sz0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: cwe
                        public final /* synthetic */ pxe b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            ose oseVar3 = oseVar2;
                            pxe pxeVar = this.b;
                            switch (b5) {
                                case 0:
                                    pxeVar.b1.remove(oseVar3);
                                    break;
                                default:
                                    pxeVar.b1.remove(oseVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: cwe
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                ose oseVar3 = oseVar2;
                pxe pxeVar = this.b;
                switch (b5) {
                    case 0:
                        pxeVar.b1.remove(oseVar3);
                        break;
                    default:
                        pxeVar.b1.remove(oseVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        g31.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = df5.e(this.currentAccount).d();
        if (d == null || d.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            cf5 cf5Var = new cf5();
            cf5Var.action = pgc.b;
            wallettransaction.peer = cf5Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = d.pending_ton;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            V0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        String str;
        int i;
        TL_wallet.walletStakingInfo d = df5.e(this.currentAccount).d();
        if (d == null || d.staked <= 0) {
            u1f.i(getParentActivity(), this.currentAccount, getResourceProvider(), new xve(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        krd resourceProvider = getResourceProvider();
        xve xveVar = new xve(this, (byte) 10);
        xve xveVar2 = new xve(this, (byte) 11);
        TL_wallet.walletStakingInfo d2 = df5.e(i2).d();
        if (d2 == null) {
            return;
        }
        d01 j = g19.j(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout h = u1f.h(2131742369, resourceProvider, parentActivity);
        frameLayout.addView(h, tzg.c(-2.0f, -1));
        wmd wmdVar = new wmd(parentActivity, resourceProvider);
        wmdVar.g(qo6.M0(2131742386, null), u1f.j(i2, u1f.f(u1f.d(d2.staked), false), d2.staked, false, resourceProvider), null, null);
        if (d2.hasEarnedTotal()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u1f.f(u1f.e(d2.earned_total, true), false));
            if (d2.earned_total > 0) {
                spannableStringBuilder.setSpan(new zw4(ord.dk, resourceProvider), 1, spannableStringBuilder.length(), 33);
            }
            wmdVar.g(qo6.M0(2131742392, null), u1f.j(i2, spannableStringBuilder, d2.earned_total, false, resourceProvider), null, null);
        }
        wmdVar.g(qo6.M0(2131742389, null), qo6.a0(null, null, 2131742398, u1f.b(d2.apr)), null, null);
        if (d2.hasDailyProfit() && d2.daily_profit > 0) {
            String M0 = qo6.M0(2131742391, null);
            long j2 = d2.daily_profit;
            wmdVar.g(M0, u1f.j(i2, u1f.f(u1f.e(j2, false), false), j2, true, resourceProvider), null, null);
        }
        if (d2.hasMonthlyProfit() && d2.monthly_profit > 0) {
            String M02 = qo6.M0(2131742390, null);
            long j3 = d2.monthly_profit;
            wmdVar.g(M02, u1f.j(i2, u1f.f(u1f.e(j3, false), false), j3, true, resourceProvider), null, null);
        }
        h.addView(wmdVar, tzg.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (d2.halted) {
            i = 2131742405;
        } else {
            if (!d2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    qsd.X(textView, ord.t6, resourceProvider);
                    textView.setText(str);
                    h.addView(textView, tzg.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (d2.halted) {
                    LinearLayout m = kl4.m(parentActivity, 0);
                    h.addView(m, tzg.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    z71 z71Var = new z71(resourceProvider, parentActivity, true);
                    byte b = 24;
                    z71Var.setRoundRadius(24);
                    int i3 = ord.fk;
                    z71Var.setColor(ord.u0(i3, resourceProvider));
                    z71Var.i(u1f.k(ord.u0(i3, resourceProvider), qo6.M0(2131742374, null), false), false, true);
                    z71Var.setOnClickListener(new tld(j, xveVar, (byte) 23));
                    m.addView(z71Var, tzg.m(1.0f, 0, 48, 0, d2.deposits_closed ? 0 : 5, 0));
                    if (!d2.deposits_closed) {
                        z71 z71Var2 = new z71(resourceProvider, parentActivity, true);
                        z71Var2.setRoundRadius(24);
                        z71Var2.i(u1f.k(ord.u0(ord.xi, resourceProvider), qo6.M0(2131742381, null), true), false, true);
                        z71Var2.setOnClickListener(new tld(j, xveVar2, b));
                        m.addView(z71Var2, tzg.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    h.setPadding(h.getPaddingLeft(), h.getPaddingTop(), h.getPaddingRight(), an.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                qsd.s(imageView, ord.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i4 = ord.c6;
                e4a d0 = ord.d0(ord.u0(i4, resourceProvider), 1, -1);
                msd M = qsd.M(i4);
                imageView.setBackground(d0);
                qsd.j(imageView, d0, null, M, resourceProvider);
                imageView.setContentDescription(qo6.M0(2131751964, null));
                imageView.setOnClickListener(new li(j, (byte) 9));
                frameLayout.addView(imageView, tzg.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                j.Q = frameLayout;
                j.show();
            }
            i = 2131742416;
        }
        str = qo6.M0(i, null);
        if (str != null) {
        }
        if (d2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        qsd.s(imageView2, ord.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i42 = ord.c6;
        e4a d02 = ord.d0(ord.u0(i42, resourceProvider), 1, -1);
        msd M2 = qsd.M(i42);
        imageView2.setBackground(d02);
        qsd.j(imageView2, d02, null, M2, resourceProvider);
        imageView2.setContentDescription(qo6.M0(2131751964, null));
        imageView2.setOnClickListener(new li(j, (byte) 9));
        frameLayout.addView(imageView2, tzg.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
        j.Q = frameLayout;
        j.show();
    }

    public final void K0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void L0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void M0() {
        c F = c.F(this.currentAccount);
        z71 z71Var = this.N0;
        if (z71Var.U) {
            return;
        }
        z71Var.setLoading(true);
        boolean z = false;
        F.H0(new zc1((Object) F, (Object) new pu9(this, F, (byte) 29), z, z, (byte) 3));
    }

    public final void N0(String str, c cVar, y66 y66Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c8Var.setText(currencyrate.currency);
        c8Var.setSubtext(!TextUtils.isEmpty(currencyrate.translatedTitle) ? currencyrate.translatedTitle : currencyrate.title);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        c8Var.b.setPadding(0, 0, an.M(equals ? 42.0f : 0.0f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new l75(cVar, currencyrate, y66Var, (byte) 27));
        linearLayout.addView(c8Var, tzg.o(e38.d3, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, y66 y66Var) {
        TL_wallet.currencyRate currencyrate;
        pxe pxeVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        coc f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                it4 it4Var = new it4(getParentActivity(), getResourceProvider());
                it4Var.setIsSingleCell(true);
                it4Var.setViewType(31);
                linearLayout2.addView(it4Var, tzg.o(e38.d3, -2));
            }
            return;
        }
        l93 l93Var = cVar2.h;
        l93Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        coc f2 = l93Var.f();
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
            currencyrate2 = l93.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(l93Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    l93.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            l93.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
            l93.a(linkedHashSet, kq7.w1(l93Var.a).r4.g0.f);
            l93.c(linkedHashSet, qo6.D0().y);
            l93.c(linkedHashSet, qo6.D0().z);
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
                N0(g, cVar2, y66Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            pxeVar = this;
        } else {
            pxeVar = this;
            linearLayout2.addView(new l8(getParentActivity(), pxeVar.resourceProvider), tzg.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                pxeVar.N0(g, cVar, y66Var, linearLayout2, currencyrate8);
            }
            i5++;
            pxeVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            kq7.w1(i).e2().a(z1, null, new dt0(i, (Object) new bwe(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new ej6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
                return;
            }
            an.h3(new xve(this, (byte) 18));
        }
    }

    public final /* synthetic */ Integer Q0() {
        int bottom = this.simpleActionBar.getBottom();
        FrameLayout frameLayout = this.q0;
        if (frameLayout != null) {
            bottom = Math.max(bottom, (int) (frameLayout.getY() + this.q0.getHeight()));
        }
        return Integer.valueOf(bottom);
    }

    public final void R0(String str) {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        krd resourceProvider = getResourceProvider();
        Pattern pattern = tge.a;
        nge ngeVar = new nge(parentActivity, str, resourceProvider, true, i);
        o2d o2dVar = new o2d();
        g4c g4cVar = new g4c();
        g4cVar.username = str;
        o2dVar.collectible = g4cVar;
        ConnectionsManager.getInstance(i).sendRequest(o2dVar, new ed5(ngeVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        cee ceeVar = this.C0[0];
        if (ceeVar == null || !ceeVar.K || (bVar = this.O0) == null || bVar.l || bVar.i || ceeVar.i3.M0() < ceeVar.j3.H.size() - 3) {
            return;
        }
        this.O0.i();
    }

    public final CharSequence T0(int i) {
        ip ipVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                ipVar = this.E0;
                f = 100.0f;
            } else {
                ipVar = this.F0;
                f = 50.0f;
            }
            zn6 zn6Var = new zn6(an.M(f), ipVar);
            zn6Var.a(ord.q1(0.45f, -1), ord.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(zn6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (df5.e(this.currentAccount).j()) {
            sw2.v(null, 2131742373, x51.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new r1f(z));
        }
    }

    public final void W0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        String str = null;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            geb gebVar = new geb(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            gebVar.g3 = nftitem;
            if (this.s0 != null) {
                gebVar.h3 = new xwe(this, tL_starGiftUnique, nftitem);
                gebVar.i3 = new ywe(this, nftitem);
            }
            gebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(gebVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        krd resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = tge.l(mfe.w0, nftitem);
            byte b = 2;
            boolean z = false;
            if (l != null) {
                int i = mfe.w0;
                nge ngeVar = new nge(parentActivity, l, resourceProvider, z, i);
                o2d o2dVar = new o2d();
                g4c g4cVar = new g4c();
                g4cVar.username = l;
                o2dVar.collectible = g4cVar;
                ConnectionsManager.getInstance(i).sendRequest(o2dVar, new ed5(ngeVar, b));
                return;
            }
            int i2 = ord.U6;
            int u0 = ord.u0(i2, resourceProvider);
            int i3 = ord.A6;
            ord.u0(i3, resourceProvider);
            mwe mweVar = new mwe(1, resourceProvider, parentActivity, false);
            mweVar.d0 = i2;
            mweVar.p0(u0);
            mweVar.E(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(an.M(12.0f), an.M(28.0f), an.M(12.0f), an.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            vg0 vg0Var = new vg0(parentActivity);
            vg0Var.setRoundRadius(an.M(12.0f));
            vg0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i4 = ord.t6;
            qsd.x(vg0Var, mutate, i4, resourceProvider, PorterDuff.Mode.SRC_IN);
            oz5 c = yp2.c(nftitem, false);
            if (c != null) {
                vg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                vg0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(vg0Var, tzg.r(e38.E1, e38.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? qo6.M0(2131742619, null) : nftitem.name);
            kl4.w(textView, i3, resourceProvider, 1, 17.0f);
            int i5 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, tzg.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            qsd.X(textView2, i4, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, tzg.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, tzg.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i6 = 0;
            while (i6 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i5);
                int M = an.M(16.0f);
                int i7 = ord.X5;
                int u02 = ord.u0(i7, resourceProvider);
                int i8 = ord.c6;
                int u03 = ord.u0(i8, resourceProvider);
                e4a h0 = ord.h0(M, M, M, M, u02, u03, u03);
                msd M2 = qsd.M(i7);
                msd M3 = qsd.M(i8);
                linearLayout3.setBackground(h0);
                qsd.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = qo6.M0(i6 == 0 ? 2131742341 : 2131742445, str);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i6 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i9 = ord.A6;
                qsd.s(imageView, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, tzg.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                kl4.w(textView3, i9, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, tzg.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, tzg.m(1.0f, 0, -1, i6 == 0 ? 0 : 4, i6 == 0 ? 4 : 0, 0));
                i6++;
                f = f2;
                i5 = 17;
                str = null;
            }
            ArrayList<uqc> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                wmd wmdVar = new wmd(parentActivity, resourceProvider);
                int M4 = an.M(10.0f);
                int i10 = ord.X5;
                ShapeDrawable Z = ord.Z(M4, ord.u0(i10, resourceProvider));
                msd M5 = qsd.M(i10);
                wmdVar.setBackground(Z);
                qsd.j(wmdVar, Z, M5, null, resourceProvider);
                ArrayList<uqc> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    uqc uqcVar = arrayList2.get(i11);
                    i11++;
                    uqc uqcVar2 = uqcVar;
                    wmdVar.g(uqcVar2.trait_type, uqcVar2.value, null, null);
                }
                linearLayout.addView(wmdVar, tzg.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            z71 z71Var = new z71(resourceProvider, parentActivity, true);
            z71Var.setRoundRadius(24);
            z71Var.setText(qo6.M0(2131742505, null));
            linearLayout.addView(z71Var, tzg.o(-1, 48));
            mweVar.Q = scrollView;
            mweVar.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new tld(mweVar, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new i7e(parentActivity, (byte) 3));
            z71Var.setOnClickListener(new i7e(mweVar, (byte) 4));
            mweVar.show();
            mweVar.E(u0);
            an.t3(mweVar, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() == null || this.Y0 != null || this.X0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.Y0 = zg9.k(this, this.X0, new vb((byte) 14), new bwe(this, (byte) 3), new xve(this, (byte) 14));
        }
    }

    public final void b1(boolean z) {
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        }
        if (this.A0 == null || this.q0 == null) {
            return;
        }
        if (!z) {
            this.r0.b(false);
            this.A0.setPosition(0);
        }
        u1();
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        boolean z2 = this.w0.isAttachedToWindow() && this.w0.isLaidOut();
        if (z) {
            this.A0.m(false);
        }
        if (!z2 || this.u0 == f) {
            c1(f);
            this.A0.m(false);
        } else {
            this.q0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
            this.v0 = ofFloat;
            ofFloat.setDuration(250L);
            this.v0.setInterpolator(d93.h);
            this.v0.addUpdateListener(new awe(this, (byte) 0));
            this.v0.addListener(new v7(this, f, (byte) 8));
            this.v0.start();
        }
        if (this.a == null || this.z0 == d1()) {
            return;
        }
        q1(false);
    }

    public final void c1(float f) {
        this.u0 = f;
        this.q0.setAlpha(f);
        t1();
        int round = Math.round(an.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        uze uzeVar = this.s0;
        return (uzeVar == null || !uzeVar.t0) && super.canBeginSlide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        i1();
        kxe kxeVar = this.B0;
        if (kxeVar != null) {
            kxeVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        cee[] ceeVarArr = this.C0;
        final byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        ceeVarArr[0] = null;
        byte b2 = 1;
        ceeVarArr[1] = null;
        me5 me5Var = this.P0;
        boolean z = (me5Var == null || me5Var.a.isEmpty()) ? false : true;
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        } else if (this.Q0) {
            this.n0 = 1;
        }
        uze uzeVar = this.s0;
        if (uzeVar != null) {
            uzeVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        lxe lxeVar = new lxe(this, context);
        lxeVar.addView(createView, tzg.c(-1.0f, -1));
        this.fragmentView = lxeVar;
        qsd.h(ord.U6, getResourceProvider(), lxeVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        t4b E = this.simpleActionBar.E();
        final byte b3 = 2;
        u4b a = E.a(2, R.drawable.scan_qr);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: uve
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                pxe pxeVar = this.b;
                switch (b4) {
                    case 0:
                        pxeVar.a1();
                        break;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        break;
                    case 2:
                        pxeVar.K0();
                        break;
                    case 3:
                        pxeVar.L0();
                        break;
                    default:
                        pxeVar.M0();
                        break;
                }
            }
        });
        u4b a2 = E.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new l75(this, context, a2, (byte) 26));
        lwe lweVar = new lwe(this, context, b2);
        this.V = lweVar;
        lweVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(4.0f));
        zwe zweVar = new zwe(this, context);
        this.W = zweVar;
        zweVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new xve(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(qo6.M0(2131742308, null));
        this.X = t0(this.Y, new xve(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = t0(textView2, new xve(this, objArr5 == true ? 1 : 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = t0(textView3, new xve(this, b2));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = t0(textView4, new xve(this, b3));
        final byte b4 = 3;
        final byte b5 = 4;
        this.f0 = new s1f(context, getResourceProvider(), new xve(this, b4), new xve(this, b5));
        this.V.addView(this.W, tzg.c(-2.0f, -1));
        pj6 pj6Var = new pj6(context, null);
        this.i0 = pj6Var;
        this.k0 = false;
        pj6Var.setAlpha(0.0f);
        pj6 pj6Var2 = this.i0;
        int i = ord.t6;
        qsd.X(pj6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(qo6.M0(2131742366, null), ord.Rc, this.resourceProvider, new cj1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, tzg.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        axe axeVar = new axe(this, context, objArr4 == true ? 1 : 0);
        this.j0 = axeVar;
        axeVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = ord.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = ord.c6;
        e4a X = ord.X(themedColor, ord.s(themedColor2, getThemedColor(i3)), 16, 16);
        msd M = qsd.M(i2);
        msd p = qsd.p(i2, i3);
        krd resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        qsd.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, tzg.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = an.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new bxe());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.m0.addView(imageView, tzg.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        qsd.X(textView5, ord.k7, this.resourceProvider);
        sw2.q(16.0f, 1, 2131742466, textView5, null);
        this.m0.addView(textView5, tzg.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.m0.setOnClickListener(new View.OnClickListener(this) { // from class: uve
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                pxe pxeVar = this.b;
                switch (b42) {
                    case 0:
                        pxeVar.a1();
                        break;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        break;
                    case 2:
                        pxeVar.K0();
                        break;
                    case 3:
                        pxeVar.L0();
                        break;
                    default:
                        pxeVar.M0();
                        break;
                }
            }
        });
        m6h.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, tzg.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, tzg.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        mtd mtdVar = new mtd(this, context);
        this.I = mtdVar;
        mtdVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        cxe cxeVar = new cxe(this, context);
        this.e = cxeVar;
        cxeVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: uve
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                pxe pxeVar = this.b;
                switch (b42) {
                    case 0:
                        pxeVar.a1();
                        break;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        break;
                    case 2:
                        pxeVar.K0();
                        break;
                    case 3:
                        pxeVar.L0();
                        break;
                    default:
                        pxeVar.M0();
                        break;
                }
            }
        });
        this.a.H2.b.add(this.x);
        axe axeVar2 = new axe(this, context, (byte) 1);
        this.f = axeVar2;
        axeVar2.setImportantForAccessibility(2);
        dxe dxeVar = new dxe(this, context);
        this.n = dxeVar;
        dxeVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, tzg.c(-2.0f, -1));
        lxeVar.addView(this.n, tzg.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(zfe.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        csd csdVar = new csd((byte) 23, context, this);
        this.K0 = csdVar;
        csdVar.setOrientation(0);
        this.K0.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(12.0f));
        z71 z71Var = new z71(this.resourceProvider, context, true);
        z71Var.setRoundRadius(24);
        this.M0 = z71Var;
        z71Var.setText(qo6.M0(2131742648, null));
        this.K0.addView(this.M0, tzg.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: uve
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                pxe pxeVar = this.b;
                switch (b42) {
                    case 0:
                        pxeVar.a1();
                        break;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        break;
                    case 2:
                        pxeVar.K0();
                        break;
                    case 3:
                        pxeVar.L0();
                        break;
                    default:
                        pxeVar.M0();
                        break;
                }
            }
        });
        z71 z71Var2 = new z71(this.resourceProvider, context, true);
        z71Var2.setRoundRadius(24);
        this.N0 = z71Var2;
        z71Var2.setText(qo6.M0(2131742444, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: uve
            public final /* synthetic */ pxe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                pxe pxeVar = this.b;
                switch (b42) {
                    case 0:
                        pxeVar.a1();
                        break;
                    case 1:
                        pxeVar.presentFragment(new ybe(6, null));
                        break;
                    case 2:
                        pxeVar.K0();
                        break;
                    case 3:
                        pxeVar.L0();
                        break;
                    default:
                        pxeVar.M0();
                        break;
                }
            }
        });
        this.K0.addView(this.N0, tzg.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        uze uzeVar2 = new uze(this, this.e, new l8b(this, lxeVar, objArr3 == true ? 1 : 0, (byte) 8), null);
        this.s0 = uzeVar2;
        lxeVar.addView(uzeVar2, tzg.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new lwe(this, context, objArr2 == true ? 1 : 0);
        zt1 zt1Var = new zt1(this, context, this.resourceProvider, (byte) 10);
        this.A0 = zt1Var;
        zt1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new wp0((byte) 11, context, this));
        this.glassEngine.c(this.A0);
        epe k = this.A0.k(-2, true);
        this.p0 = k;
        k.i(i, ord.A6, i, i3, i2);
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        jo0 m = r1g.m(this.resourceProvider);
        epe epeVar = this.p0;
        eo0 c = baseSimpleGlass.c.c(epeVar, null, false);
        c.q(m);
        c.s(an.M(20.0f));
        epeVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(an.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        k0f k0fVar = new k0f(context, this.p0, this.resourceProvider, new bwe(this, objArr == true ? 1 : 0), new bwe(this, (byte) 1), new bwe(this, b3));
        this.r0 = k0fVar;
        k0fVar.setClipChildren(false);
        k0f k0fVar2 = this.r0;
        eo0 c2 = baseSimpleGlass.c.c(k0fVar2, null, false);
        c2.q(m);
        c2.s(an.M(20.0f));
        k0fVar2.y = c2;
        k0fVar2.invalidate();
        this.q0.addView(this.r0, tzg.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        uze uzeVar3 = this.s0;
        viewGroup.addView(frameLayout4, uzeVar3 != null ? viewGroup.indexOfChild(uzeVar3) : viewGroup.getChildCount(), tzg.e(-1, 40, 48));
        b1(this.o0);
        me5 me5Var2 = this.P0;
        if (me5Var2 != null) {
            this.s0.a0(me5Var2);
        }
        this.a.l(new ncb(this, (byte) 16));
        wde wdeVar = this.a.j3;
        wdeVar.r = false;
        wdeVar.O(false);
        kxe kxeVar2 = new kxe(this);
        this.B0 = kxeVar2;
        kxeVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new xve(this, (byte) 15));
        this.a.post(new xve(this, (byte) 16));
        return this.fragmentView;
    }

    public final boolean d1() {
        b bVar;
        if (this.o0 || (bVar = this.O0) == null || !bVar.c.isEmpty()) {
            return false;
        }
        b bVar2 = this.O0;
        return !bVar2.l && bVar2.i;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        wde wdeVar;
        if (i2 == this.currentAccount) {
            if (i == e38.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == e38.E3) {
                x1();
                return;
            }
            if (i == e38.k4) {
                v1();
                return;
            }
            byte b = 0;
            if (i == e38.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.d1 = true;
                        this.e1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 == null || (wdeVar = zaVar2.j3) == null) {
                            return;
                        }
                        wdeVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new psc(), new oc(b), new sib(this, (byte) 15));
                return;
            }
            if (i != e38.j4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.O0;
            if (obj2 != bVar || (zaVar = this.a) == null || zaVar.j3 == null) {
                return;
            }
            if (bVar.b.isEmpty()) {
                b bVar2 = this.O0;
                if (!bVar2.i) {
                    bVar2.i();
                }
            }
            q1(true);
        }
    }

    public final boolean e1() {
        TL_wallet.walletStakingInfo d = df5.e(this.currentAccount).d();
        if (d == null) {
            return false;
        }
        if (d.staked <= 0) {
            return (d.halted || d.deposits_closed) ? false : true;
        }
        return true;
    }

    public final void f1(long j) {
        if (this.a != null) {
            k0f k0fVar = this.r0;
            if (k0fVar != null) {
                k0fVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, d93.h);
                    return;
                }
                return;
            }
            this.a.I0();
            q0(true);
            xve xveVar = this.W0;
            an.r(xveVar);
            if (j > 0) {
                an.i3(xveVar, j + 260);
            }
        }
    }

    public final void g1(y66 y66Var, View view) {
        w4b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null) {
            y66Var.c0();
            return;
        }
        simpleMenuOverlay.setOutlineProvider(null);
        simpleMenuOverlay.setTranslationZ(an.M(20.0f));
        a5b a5bVar = this.g1;
        if (a5bVar == null || a5bVar.H != simpleMenuOverlay) {
            a5bVar = new a5b(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new pi0(this, (byte) 7));
            float O = an.O(3.33f);
            float M = an.M(4.0f);
            float M2 = an.M(11.0f);
            a5bVar.J = O;
            a5bVar.K = M;
            a5bVar.L = M2;
            this.g1 = a5bVar;
        }
        w4b w4bVar = a5bVar.H;
        if (!w4bVar.L) {
            if (w4bVar.g(a5bVar)) {
                w4bVar.a(false);
            }
            a5bVar.M = view;
            if (!a5bVar.f) {
                a5bVar.e = view;
            }
            ViewGroup viewGroup = y66Var.H;
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), TLObject.FLAG_31), 0);
            int M3 = an.M(6.0f) + viewGroup.getMeasuredHeight();
            w4bVar.c(((View) w4bVar.getParent()).getHeight());
            w4bVar.b(view);
            float f = w4bVar.r0;
            float[] fArr = w4bVar.t0;
            float height = f - (fArr[1] + view.getHeight());
            a5bVar.N = height < ((float) M3) && fArr[1] - ((float) w4bVar.q0) > height;
            y66Var.G0 = w4bVar;
            y66Var.H0 = a5bVar;
            y66Var.c0();
        }
        View view2 = this.fragmentView;
        if (view2 instanceof lxe) {
            lxe lxeVar = (lxe) view2;
            lxeVar.R();
            lxeVar.c0 = y66Var;
            lxeVar.d0 = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(lce.m(this.V));
        this.h = arrayList.size();
        axe axeVar = this.f;
        lce lceVar = new lce(-4);
        lceVar.c = axeVar;
        lceVar.A = -1;
        lceVar.e = true;
        arrayList.add(lceVar);
        arrayList.add(lce.m(this.K0));
        boolean z = this.f0 != null && e1();
        this.g0 = z;
        if (z) {
            df5 e = df5.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.j());
            arrayList.add(lce.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = qo6.M0(2131742441, null);
            String M02 = qo6.M0(2131742440, null);
            int i = gxe.b;
            lce M = lce.M(gxe.class);
            M.k = R.drawable.wallet_learn_instant;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = qo6.M0(2131742510, null);
            String M04 = qo6.M0(2131742509, null);
            lce M2 = lce.M(gxe.class);
            M2.k = R.drawable.wallet_learn_fees;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = qo6.M0(2131742626, null);
            String M06 = qo6.M0(2131742625, null);
            lce M3 = lce.M(gxe.class);
            M3.k = R.drawable.wallet_learn_verified;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(lce.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(lce.k(this.l0));
            }
            arrayList.add(lce.r(this.w0, true));
        }
        pj6 pj6Var = this.i0;
        if (pj6Var != null) {
            this.k0 = false;
            pj6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final void h1() {
        this.Q0 = false;
        k0f k0fVar = this.r0;
        if (k0fVar != null) {
            k0fVar.b(false);
        }
        this.n0 = 0;
        zt1 zt1Var = this.A0;
        if (zt1Var != null) {
            zt1Var.setPosition(0);
        }
    }

    @Override // yde
    public final CharSequence i0() {
        return qo6.M0(2131742363, null);
    }

    public final void i1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        cxe cxeVar = this.e;
        if (cxeVar != null) {
            cxeVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // yde
    public final void j0(lce lceVar, View view) {
        me5 me5Var;
        Object obj = lceVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            W0((TL_wallet.nftItem) obj);
            return;
        }
        if (lceVar.d == -10001 && (me5Var = this.P0) != null) {
            me5Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) lceVar.H, null, null, null, null, getResourceProvider());
        }
    }

    @Override // yde
    public final boolean k0(lce lceVar, View view) {
        TL_wallet.nftItem nftitem;
        final String l;
        uze uzeVar;
        final byte b = 1;
        if ((view instanceof ize) && (uzeVar = this.s0) != null) {
            uzeVar.T((ize) view);
            return true;
        }
        final byte b2 = 0;
        if (view instanceof yp2) {
            Object obj = lceVar.H;
            if ((obj instanceof TL_wallet.nftItem) && (l = tge.l(this.currentAccount, (nftitem = (TL_wallet.nftItem) obj))) != null) {
                final String p = qz6.p(kq7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                y66 K = y66.K(this, view);
                K.b(R.drawable.msg_mention, qo6.M0(2131750432, null), new Runnable(this) { // from class: hwe
                    public final /* synthetic */ pxe b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        String str = l;
                        pxe pxeVar = this.b;
                        switch (b3) {
                            case 0:
                                pxeVar.R0(str);
                                break;
                            case 1:
                                an.g(str);
                                x51.b0(pxeVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = pxeVar.getParentActivity();
                                krd resourceProvider = pxeVar.getResourceProvider();
                                String str2 = l;
                                pxeVar.showDialog(new bxa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_link, qo6.M0(2131751685, null), new Runnable(this) { // from class: hwe
                    public final /* synthetic */ pxe b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        String str = p;
                        pxe pxeVar = this.b;
                        switch (b3) {
                            case 0:
                                pxeVar.R0(str);
                                break;
                            case 1:
                                an.g(str);
                                x51.b0(pxeVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = pxeVar.getParentActivity();
                                krd resourceProvider = pxeVar.getResourceProvider();
                                String str2 = p;
                                pxeVar.showDialog(new bxa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                final byte b3 = 2;
                K.b(R.drawable.msg_share, qo6.M0(2131745015, null), new Runnable(this) { // from class: hwe
                    public final /* synthetic */ pxe b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        String str = p;
                        pxe pxeVar = this.b;
                        switch (b32) {
                            case 0:
                                pxeVar.R0(str);
                                break;
                            case 1:
                                an.g(str);
                                x51.b0(pxeVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = pxeVar.getParentActivity();
                                krd resourceProvider = pxeVar.getResourceProvider();
                                String str2 = p;
                                pxeVar.showDialog(new bxa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.menu_transfer, qo6.M0(2131742341, null), new lse(this, nftitem, (byte) 12), false);
                g1(K, view);
                return true;
            }
        }
        return false;
    }

    public final void k1() {
        c F = c.F(this.currentAccount);
        x1();
        this.N0.setEnabled(F.R() && F.e());
        if (!F.R()) {
            this.E0.setText(T0(0));
            this.F0.setText(T0(1));
            this.e.k(0L, 0L);
            return;
        }
        df5.e(this.currentAccount).k(false);
        v1();
        me5 me5Var = this.P0;
        if (me5Var != null && !me5Var.h && !me5Var.i && me5Var.m == null) {
            me5Var.f();
        }
        String A = F.A();
        if (TextUtils.isEmpty(A)) {
            return;
        }
        this.e.setCardNumber(v0(A.toUpperCase()));
    }

    public final void l1() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.K;
        if (rect.isEmpty() || !this.H.isAttachedToWindow()) {
            return;
        }
        cxe cxeVar = this.e;
        mtd mtdVar = this.I;
        Matrix matrix = this.L;
        if (cxeVar.g(mtdVar, matrix)) {
            float width = rect.width();
            float height = rect.height();
            int i = 0;
            while (true) {
                fArr = this.O;
                fArr2 = this.P;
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
            mtd mtdVar2 = this.I;
            int[] iArr = this.S;
            mtdVar2.getLocationInWindow(iArr);
            View view = this.H;
            int[] iArr2 = this.R;
            view.getLocationInWindow(iArr2);
            this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float f4 = xr1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float V1 = an.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                float[] fArr3 = this.Q;
                fArr3[i5] = V1;
                int i6 = i5 + 1;
                fArr3[i6] = an.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
            }
            Matrix matrix2 = this.N;
            boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
            Matrix matrix3 = this.M;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.I.invalidate();
            }
            cxe cxeVar2 = this.e;
            Matrix matrix4 = cxeVar2.c;
            Matrix matrix5 = cxeVar2.e;
            Matrix matrix6 = cxeVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!cxeVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    cxeVar2.n = true;
                    cxeVar2.R.invalidate();
                }
            }
            float V12 = an.V1(1.0f, 1.0952381f, this.I0);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(0.0f);
            this.F0.setScaleX(V12);
            this.F0.setScaleY(V12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void m1() {
        mtd mtdVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.D0 == null || this.H == null || (mtdVar = this.I) == null || this.simpleActionBar == null) {
            return;
        }
        mtdVar.bringToFront();
        View m = this.a.i3.m(this.h);
        float i = m == null ? this.a.i3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.J0 = i;
        float f2 = this.U0;
        boolean z = f2 > 0.0f || this.T0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.T0) * i;
        }
        float M = an.M(z ? 15.0f : 20.0f);
        FrameLayout frameLayout = this.q0;
        if (frameLayout != null) {
            frameLayout.setTranslationZ(M);
        }
        View view = this.S0;
        if (view != null) {
            view.setTranslationZ(M);
        }
        this.I0 = i;
        p1();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + an.M(24.0f)) * this.I0 : 0.0f;
        float V1 = an.V1(1.0f, 0.8f, this.I0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(V1);
        this.e.setScaleY(V1);
        this.e.setAlpha(1.0f - Utilities.l(an.B1(i, 0.75f, 1.0f)));
        this.e.setVisibility((z || (m != null && i < 1.0f && m.getBottom() > this.a.getPaddingTop() && m.getTop() < this.a.getHeight() - this.a.getPaddingBottom())) ? 0 : 4);
        int[] iArr = this.U;
        int[] iArr2 = this.T;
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
            boolean z2 = this.U0 == 0.0f ? r16 : false;
            float f3 = this.T0;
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
            float M2 = (an.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M2 = qz6.c(0.9f - f4, this.e.getHeight(), 2.0f, M2);
            }
            float width = (this.n.getWidth() - this.e.getWidth()) / 2.0f;
            if (!z2) {
                f3 = Math.min(1.0f, f3 * 2.0f);
            }
            if (m != null) {
                this.a.getLocationInWindow(iArr2);
                float width2 = ((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]);
                float y = this.f.getY() + m.getY() + (iArr2[r16] - iArr[r16]);
                float l = Utilities.l(1.0f - ((M2 - y) / (this.e.getHeight() * 0.5f)));
                if (l >= 1.0f) {
                    an.r(this.W0);
                    ValueAnimator valueAnimator = this.V0;
                    if (valueAnimator != null) {
                        this.V0 = null;
                        valueAnimator.cancel();
                    }
                    this.T0 = 0.0f;
                    this.U0 = 0.0f;
                    m1();
                    return;
                }
                width = an.V1(width, width2, l);
                M2 = an.V1(M2, y, l);
                f4 = an.V1(f4, 1.0f, l);
                f3 = an.V1(f3, 1.0f, l);
            }
            this.e.setPivotX(r1.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(f4);
            this.e.setScaleY(f4);
            this.e.setTranslationX(width);
            this.e.setTranslationY(M2);
            this.e.setAlpha(f3);
        }
        boolean z3 = i > 0.0f ? r16 : false;
        if (this.J != z3 && (linearLayout = this.D0) != null) {
            Rect rect = this.K;
            if (z3) {
                if (linearLayout.getWidth() != 0 && this.D0.getHeight() != 0) {
                    rect.set(this.D0.getLeft(), this.D0.getTop(), this.D0.getRight(), this.D0.getBottom());
                }
            }
            this.e.setOnFrontContentPresented(null);
            an.F2(this.D0);
            this.J = z3;
            if (z3) {
                this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.D0.layout(0, 0, rect.width(), rect.height());
                l1();
            } else {
                cxe cxeVar = this.e;
                cxeVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = cxeVar.Q;
                an.F2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                zxe zxeVar = cxeVar.S;
                zxeVar.setScaleX(1.0f);
                zxeVar.setScaleY(1.0f);
                cxeVar.I.addView(linearLayout2, cxeVar.U);
                this.D0.layout(rect.left, rect.top, rect.right, rect.bottom);
                this.e.getClass();
                l1();
            }
            this.I.invalidate();
        }
        n1(i);
        if (this.J) {
            l1();
        }
        float f5 = 1.0f - i;
        this.simpleActionBar.setTitlesAlpha(f5);
        if (this.simpleActionBar.getTitleTextView() != null) {
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-an.M(8.0f)));
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(ord.A6);
        this.E0.setTextColor(an.f2(f, -1, themedColor));
        ip ipVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = gr2.f(fArr[8], jze.q(-7868417, 0, fArr), jze.q(-7868417, 3, fArr));
        }
        ipVar.setTextColor(an.f2(f, i, gr2.p(themedColor, e38.Y1)));
        aye ayeVar = this.G0;
        if (ayeVar != null) {
            ayeVar.y = an.f2(f, -1, getThemedColor(ord.xi));
        }
        fxe fxeVar = this.H0;
        if (fxeVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = gr2.f(fArr2[8], jze.q(-9577217, 0, fArr2), jze.q(-9577217, 3, fArr2));
            }
            fxeVar.a = gr2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        float f;
        float f2;
        if (this.M0 == null || this.N0 == null) {
            return;
        }
        float f3 = jze.k(getThemedColor(ord.U6))[0];
        boolean z = f3 < 0.6f;
        int c = jze.c(getThemedColor(ord.xi), fArr);
        if (z) {
            f2 = f3 + 0.25f;
            f = 1.0f;
        } else {
            f = f3 - 0.2f;
            f2 = 0.0f;
        }
        float[] k = jze.k(c);
        float f4 = k[0];
        if (f4 < f2 || f4 > f) {
            c = (c & (-16777216)) | (jze.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
        }
        if (c != this.Z0) {
            this.Z0 = c;
            int themedColor = gr2.h(c) <= 0.550000011920929d ? getThemedColor(ord.Bi) : -16777216;
            z71[] z71VarArr = {this.M0, this.N0};
            for (int i = 0; i < 2; i++) {
                z71 z71Var = z71VarArr[i];
                z71Var.setColor(c);
                z71Var.setTextColor(themedColor);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        zg9 zg9Var = this.Y0;
        if (zg9Var != null) {
            if (z) {
                zg9Var.e();
            }
            return false;
        }
        k0f k0fVar = this.r0;
        if (k0fVar == null || !k0fVar.H) {
            return super.onBackPressed(z);
        }
        if (z) {
            k0fVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        kxe kxeVar = this.B0;
        if (kxeVar != null) {
            kxeVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        cee z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (rxe.k0.compareAndSet(false, true)) {
            rxe.l0.postRunnable(new cj1(context, (byte) 27));
        }
        getNotificationCenter().b(this, e38.i4);
        getNotificationCenter().b(this, e38.E3);
        getNotificationCenter().b(this, e38.j4);
        getNotificationCenter().b(this, e38.k4);
        getNotificationCenter().b(this, e38.s0);
        c F = c.F(this.currentAccount);
        me5 D = F.D();
        this.P0 = D;
        xve xveVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(xveVar)) {
            arrayList.add(xveVar);
        }
        f53 f53Var = this.f1;
        if (f53Var != null) {
            f53Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new f53((Object) F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new psc(), new oc(b), new sib(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        zg9 zg9Var = this.Y0;
        if (zg9Var != null) {
            zg9Var.g();
            an.F2(this.Y0);
            this.Y0 = null;
        }
        an.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        uze uzeVar = this.s0;
        if (uzeVar != null) {
            uzeVar.p();
        }
        cxe cxeVar = this.e;
        if (cxeVar != null) {
            cxeVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        me5 me5Var = this.P0;
        if (me5Var != null) {
            me5Var.d.remove(this.R0);
        }
        i1();
        kxe kxeVar = this.B0;
        if (kxeVar != null) {
            kxeVar.b(null);
        }
        getNotificationCenter().n(this, e38.i4);
        getNotificationCenter().n(this, e38.E3);
        getNotificationCenter().n(this, e38.j4);
        getNotificationCenter().n(this, e38.k4);
        getNotificationCenter().n(this, e38.s0);
        an.r(this.h0);
        an.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        f53 f53Var = this.f1;
        if (f53Var != null) {
            f53Var.run();
            this.f1 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.w0 != null) {
            s1(0);
            s1(1);
            this.w0.requestLayout();
        }
        pj6 pj6Var = this.i0;
        if (pj6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pj6Var.getLayoutParams();
            layoutParams.bottomMargin = an.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        zg9 zg9Var = this.Y0;
        if (zg9Var != null) {
            zg9Var.g();
            an.F2(this.Y0);
            this.Y0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            a1();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = an.X2(qo6.M0(2131746067, null));
        alertDialog$Builder.j(qo6.M0(2131746865, null), new yve(this));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        int i2 = ord.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ord.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.post(new xve(this, (byte) 15));
        }
        c.F(this.currentAccount).O();
        if (this.P0 != null && c.F(this.currentAccount).R()) {
            this.P0.d();
        }
        k1();
        if (this.a != null) {
            q1(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.E0 != null && this.F0 != null && this.e != null) {
                n1(this.I0);
            }
            cxe cxeVar = this.e;
            if (cxeVar != null && this.M0 != null && this.N0 != null) {
                o1(cxeVar.getStickerStyle());
            }
            pj6 pj6Var = this.i0;
            if (pj6Var != null) {
                pj6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            zwe zweVar = this.W;
            if (zweVar != null) {
                zweVar.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null && n4bVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(an.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, tzg.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        n4b n4bVar2 = this.simpleActionBar;
        if (n4bVar2 != null) {
            n4bVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(an.M(20.0f));
        }
        getBaseSimpleGlass().p = new sd0(this, (byte) 13);
    }

    public final void p1() {
        za zaVar = this.a;
        if (zaVar == null || this.e == null) {
            return;
        }
        float b = zaVar.H2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.I0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.I0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.H2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.I0, 0.33000001311302185d)));
    }

    public final void q0(boolean z) {
        an.r(this.W0);
        float f = z ? 1.0f : 0.0f;
        if (this.U0 == f) {
            return;
        }
        this.U0 = f;
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        m1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T0, f);
        this.V0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.V0.setInterpolator(z ? new d93(0.05d, 0.7d, 0.1d, 1.0d) : new d93(0.4d, 0.0d, 0.2d, 1.0d));
        this.V0.addUpdateListener(new awe(this, (byte) 1));
        this.V0.addListener(new dqe(this, (byte) 7));
        this.V0.start();
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        za zaVar = this.a;
        cee[] ceeVarArr = this.C0;
        if (zaVar != null && this.z0 != d1) {
            this.z0 = d1;
            zaVar.I0();
            for (cee ceeVar : ceeVarArr) {
                if (ceeVar != null) {
                    ceeVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new xve(this, (byte) 16));
        }
        if (d1) {
            return;
        }
        for (cee ceeVar2 : ceeVarArr) {
            if (ceeVar2 != null) {
                r1(ceeVar2, z);
            }
        }
        lwe lweVar = this.w0;
        if (lweVar != null) {
            lweVar.post(new xve(this, (byte) 8));
            this.w0.post(new xve(this, (byte) 9));
        }
    }

    public final void r0() {
        n4b n4bVar;
        if (this.I == null || (n4bVar = this.simpleActionBar) == null || !(n4bVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.I.getParent() != this.simpleActionBar) {
            an.F2(this.I);
            this.simpleActionBar.addView(this.I, tzg.c(56.0f, -1));
        }
        this.I.bringToFront();
        this.I.post(new xve(this, (byte) 16));
    }

    public final void s1(int i) {
        cee ceeVar = this.C0[i];
        if (ceeVar != null) {
            za zaVar = this.a;
            int paddingTop = (zaVar != null ? zaVar.getPaddingTop() : 0) + this.x0 + (i == 1 ? an.M(4.0f) : 0);
            za zaVar2 = this.a;
            int paddingBottom = (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + (i == 1 ? an.M(12.0f) : 0);
            if (ceeVar.getPaddingTop() == paddingTop && ceeVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = ceeVar.canScrollVertically(-1);
            if (i == 1) {
                ceeVar.setPadding(an.M(9.0f), paddingTop, an.M(9.0f), paddingBottom);
            } else {
                ceeVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            ceeVar.i3.g1(0, 0);
        }
    }

    public final FrameLayout t0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(an.M(16.0f), an.M(14.0f), an.M(16.0f), an.M(14.0f));
        int i = ord.c6;
        e4a d0 = ord.d0(getThemedColor(i), 2, -1);
        msd M = qsd.M(i);
        krd resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        qsd.j(frameLayout, d0, null, M, resourceProvider);
        qsd.X(textView, ord.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setGravity(19);
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        qsd.s(imageView, ord.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, tzg.e(-2, -2, 21));
        frameLayout.setOnClickListener(new jr3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        m6h.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, tzg.o(-1, -2));
        return frameLayout;
    }

    public final void t1() {
        lwe lweVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (lweVar = this.w0) != null) {
                this.y0 = D0;
                lweVar.invalidate();
            }
            View view = B0() ? (View) this.w0.getParent() : null;
            boolean z = view != null && (this.u0 > 0.0f || this.v0 != null);
            this.q0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            n4b n4bVar = this.simpleActionBar;
            int height = n4bVar != null ? n4bVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + an.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + an.M(2.0f);
                float M = (an.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.u0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (M * f)));
            }
            u0(this.V);
            u0(this.K0);
            u0(this.l0);
            View view3 = this.S0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.S0.getLayoutParams().height = height;
            this.S0.requestLayout();
        }
    }

    public final void u0(ViewGroup viewGroup) {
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

    public final void u1() {
        k0f k0fVar = this.r0;
        if (k0fVar == null || this.A0 == null || k0fVar.x == 0.0f) {
            return;
        }
        k0fVar.x = 0.0f;
        k0fVar.c.setVisibility(8);
        k0fVar.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v1() {
        za zaVar;
        wde wdeVar;
        TL_wallet.walletStakingInfo d;
        s1f s1fVar;
        df5 e = df5.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (s1fVar = this.f0) != null) {
            s1fVar.a(e.d(), c.F(this.currentAccount).C(), e.j());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            df5 e2 = df5.e(this.currentAccount);
            TL_wallet.walletStakingInfo d2 = e2.d();
            long j = 0;
            long max = d2 == null ? 0L : Math.max(0L, d2.staked);
            long f = e2.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.c1 == null) {
                this.c1 = new SpannableString("G");
                cxe cxeVar = this.e;
                cxeVar.getClass();
                aye ayeVar = new aye(cxeVar);
                this.G0 = ayeVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(ayeVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) cye.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) qo6.M0(2131749175, null));
            fxe fxeVar = this.H0;
            if (fxeVar == null) {
                fxeVar = new fxe();
                fxeVar.a = -9577217;
                this.H0 = fxeVar;
            }
            spannableStringBuilder.setSpan(fxeVar, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            ip ipVar = this.F0;
            if (isEmpty) {
                ipVar.setText(T0(1));
            } else {
                ipVar.setText(s);
            }
            n1(this.I0);
            cxe cxeVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            cxeVar2.k(max, j);
        }
        x1();
        if (e1 == this.g0 || (zaVar = this.a) == null || (wdeVar = zaVar.j3) == null) {
            return;
        }
        wdeVar.O(true);
    }

    public final void w1() {
        df5 e;
        TL_wallet.walletStakingInfo d;
        xve xveVar = this.h0;
        an.r(xveVar);
        if (this.e0 == null || (d = (e = df5.e(this.currentAccount)).d()) == null || d.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        hr2 hr2Var = new hr2(R.drawable.mini_gram_16, 0);
        hr2Var.d = false;
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
        spannableStringBuilder.setSpan(new zw4(ord.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int o = e.o();
        this.e0.setText(o > 0 ? qo6.V(null, null, 2131742376, spannableStringBuilder, df5.c(o)) : qo6.V(null, null, 2131742375, spannableStringBuilder));
        if (o > 0) {
            an.i3(xveVar, 1000L);
        }
    }

    public final void x1() {
        long j;
        if (this.W == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        boolean z = false;
        boolean z2 = this.W.isAttachedToWindow() && this.W.isLaidOut();
        zwe zweVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        zweVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(F.j)) ? false : true, z2);
        if (TextUtils.isEmpty(F.A())) {
            j = 0;
        } else {
            ArrayList arrayList = F.K;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qe5 qe5Var = (qe5) obj;
                if (!qe5Var.e) {
                    long j2 = qe5Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.a0.setText(y0(2131742504, j));
        }
        this.W.j(this.Z, z3, z2);
        long j3 = sgb.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.c0.setText(y0(2131742542, j3));
        }
        this.W.j(this.b0, z4, z2);
        TL_wallet.walletStakingInfo d = df5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            z = true;
        }
        w1();
        this.W.j(this.d0, z, z2);
    }

    public final CharSequence y0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        hr2 hr2Var = new hr2(R.drawable.mini_gram_16, 0);
        hr2Var.d = false;
        spannableStringBuilder.setSpan(hr2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new zw4(ord.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return qo6.V(null, null, i, spannableStringBuilder);
    }

    public final cee z0() {
        if (B0()) {
            zt1 zt1Var = this.A0;
            View currentView = zt1Var == null ? null : zt1Var.getCurrentView();
            if (currentView instanceof cee) {
                return (cee) currentView;
            }
        }
        return null;
    }
}
