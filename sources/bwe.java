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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bwe extends mce implements m28 {
    public static Typeface h1;
    public yt1 A0;
    public wve B0;
    public LinearLayout D0;
    public ip E0;
    public ip F0;
    public lwe G0;
    public View H;
    public rve H0;
    public dsd I;
    public float I0;
    public boolean J;
    public float J0;
    public tqd K0;
    public float L0;
    public y71 M0;
    public y71 N0;
    public b O0;
    public le5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public xue V;
    public ValueAnimator V0;
    public lve W;
    public FrameLayout X;
    public v3b X0;
    public TextView Y;
    public yf9 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public ove e;
    public TextView e0;
    public boolean e1;
    public mve f;
    public d0f f0;
    public e53 f1;
    public boolean g0;
    public b4b g1;
    public int h;
    public nj6 i0;
    public mve j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public pve n;
    public boolean o0;
    public pne p0;
    public FrameLayout q0;
    public int r;
    public wye r0;
    public boolean s;
    public gye s0;
    public float u0;
    public ValueAnimator v0;
    public xue w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final e2b w = new e2b((Object) this, (byte) 17);
    public final vz3 x = new vz3(this, 3);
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
    public final jue h0 = new jue(this, 5);
    public int n0 = 0;
    public String t0 = "";
    public final qce[] C0 = new qce[2];
    public final jue R0 = new jue(this, 6);
    public final jue W0 = new jue(this, 7);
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
    /* JADX WARN: Type inference failed for: r4v4, types: [ave, qne] */
    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, zfe zfeVar, xfe xfeVar, byte[] bArr, hk2 hk2Var, bqd bqdVar) {
        TL_wallet.nftItem nftitem;
        xy7[] xy7VarArr;
        View[] viewArr;
        xfe xfeVar2;
        LinearLayout s0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                hdb hdbVar = new hdb(context, i, 0L, bqdVar, null);
                hdbVar.j3 = wallettransaction;
                x88 c = x88.c(wallettransaction);
                hdbVar.Z1.setStatusPill(c != null ? c.e() : null);
                hdbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                hdbVar.show();
                return;
            }
        }
        xy7[] xy7VarArr2 = new xy7[1];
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
        if (zfeVar == null && hk2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? aveVar = new ave(context, bqdVar, arrayList, J, i, rect, viewArr);
            aveVar.setPosition(i2);
            xy7VarArr = xy7VarArr2;
            aveVar.setAdapter(new bve(arrayList, context, bqdVar, rect, i, xy7VarArr2));
            xfeVar2 = xfeVar;
            s0 = aveVar;
        } else {
            xy7VarArr = xy7VarArr2;
            viewArr = viewArr2;
            xfeVar2 = xfeVar;
            s0 = s0(context, i, wallettransaction, zfeVar, xfeVar, bArr, hk2Var, bqdVar, xy7VarArr, false);
        }
        xy7[] xy7VarArr3 = xy7VarArr;
        cve cveVar = new cve(context, s0, bqdVar, s0, viewArr, context);
        xy7VarArr3[0] = cveVar;
        if ((s0 instanceof qne) && xfeVar2 != null) {
            cveVar.m(new pse(xfeVar2, wallettransaction, (byte) 6));
        }
        xy7VarArr3[0].s0(zfeVar != null);
        xy7 xy7Var = xy7VarArr3[0];
        xy7Var.U0 = false;
        xy7Var.show();
    }

    public static void X0(Context context, bqd bqdVar) {
        d01 h = dd9.h(1, bqdVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(16.0f);
        int i = fqd.b5;
        Drawable Z = fqd.Z(M, fqd.u0(i, bqdVar));
        drd M2 = hrd.M(i);
        frameLayout.setBackground(Z);
        hrd.j(frameLayout, Z, M2, null, bqdVar);
        frameLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, hyg.c(-2.0f, -1));
        linearLayout.addView(new gxe(q28.p2, context, false), hyg.t(q28.p2, q28.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131742539, null));
        hrd.X(textView, fqd.d5, bqdVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(an.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = dd9.l(linearLayout, textView, hyg.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(oo6.M0(2131742538, null));
        int i2 = fqd.t6;
        hrd.X(l, i2, bqdVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(an.M(1.0f), 1.0f);
        linearLayout.addView(l, hyg.t(-1, -2, 1, 0, 0, 0, 24));
        tve tveVar = new tve(context, bqdVar);
        tveVar.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
        tveVar.a(R.drawable.wallet_learn_instant, oo6.M0(2131742441, null), oo6.M0(2131742440, null));
        linearLayout.addView(tveVar, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        tve tveVar2 = new tve(context, bqdVar);
        tveVar2.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
        tveVar2.a(R.drawable.wallet_learn_fees, oo6.M0(2131742510, null), oo6.M0(2131742509, null));
        linearLayout.addView(tveVar2, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        tve tveVar3 = new tve(context, bqdVar);
        tveVar3.setPadding(an.M(0.0f), an.M(8.0f), an.M(0.0f), an.M(8.0f));
        tveVar3.a(R.drawable.wallet_learn_verified, oo6.M0(2131742626, null), oo6.M0(2131742625, null));
        linearLayout.addView(tveVar3, hyg.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        y71 g = uwb.g(24, bqdVar, context, true);
        g.setText(oo6.M0(2131742543, null));
        linearLayout.addView(g, hyg.t(-1, 48, 1, 0, 0, 0, 0));
        y4h.b(g, 0.02f, 1.1f);
        nj6 nj6Var = new nj6(context, null);
        hrd.X(nj6Var, i2, bqdVar);
        nj6Var.setTextSize(1, 13.0f);
        nj6Var.setGravity(17);
        nj6Var.setText(j1(oo6.M0(2131742366, null), fqd.Rc, bqdVar, new bj1(context, (byte) 26)));
        linearLayout.addView(nj6Var, hyg.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.Q = frameLayout;
        d01[] d01VarArr = {h};
        d01VarArr[0].o0(true);
        d01VarArr[0].D();
        g.setOnClickListener(new g5(d01VarArr, (byte) 8));
        d01VarArr[0].show();
    }

    public static void Y0(int i, bqd bqdVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, bqdVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final h98 h98Var, final bqd bqdVar) {
        final d01 d01Var = new d01(1, bqdVar, context, false);
        d01Var.p0(-12207881);
        d01Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new awe());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, hyg.f(-2.0f, -1, 55, an.M(12.0f), an.M(30.0f), an.M(12.0f), an.M(12.0f) + an.n));
        zve zveVar = new zve(context, str);
        if (!z) {
            zveVar.b.setText(oo6.M0(2131746064, null));
        }
        linearLayout.addView(zveVar, hyg.r(q28.K4, q28.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131742463, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(an.M(1.0f), 1.0f);
        linearLayout.addView(textView, hyg.t(-1, -2, 1, 24, 0, 24, 20));
        final y71 y71Var = new y71(null, context, true);
        y71Var.setRoundRadius(24);
        y71Var.setColor(-1);
        y71Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new gr2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) oo6.M0(2131742624, null));
        } else {
            gr2 gr2Var = new gr2(R.drawable.mini_gram_24, 0);
            gr2Var.c(an.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(gr2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) oo6.M0(2131742439, null));
        }
        y71Var.setText(spannableStringBuilder);
        linearLayout.addView(y71Var, hyg.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            y71Var.setVisibility(h98Var != null ? 0 : 8);
        }
        View l = jl4.l(context, R.drawable.ic_close_white);
        l.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        l.setContentDescription(oo6.M0(2131751964, null));
        y4h.a(l);
        frameLayout.addView(l, hyg.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        d01Var.Q = frameLayout;
        d01Var.w = true;
        d01Var.w0 = false;
        d01Var.x0 = false;
        d01Var.E(-12207881);
        l.setOnClickListener(new li(d01Var, (byte) 7));
        zveVar.f = new gz2(str, b);
        d01Var.show();
        d01Var.u0(-12207881);
        an.t3(d01Var, -12207881, false, null);
        an.n3(d01Var, false);
        if (Build.VERSION.SDK_INT >= 29 && d01Var.getWindow() != null) {
            d01Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        y71Var.setOnClickListener(new View.OnClickListener() { // from class: lue
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                d01 d01Var2 = d01Var;
                if (!z2) {
                    d01Var2.dismiss();
                    h98Var.run();
                    return;
                }
                y71 y71Var2 = y71Var;
                if (y71Var2.U) {
                    return;
                }
                y71Var2.setLoading(true);
                que queVar = new que(y71Var2, d01Var2, bqdVar, (byte) 0);
                int i2 = i;
                c F = c.F(i2);
                F.H0(new ktd(i2, queVar, F, (byte) 7));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, bqd bqdVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new ej1(i, bqdVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void r1(qce qceVar, boolean z) {
        boolean canScrollVertically = qceVar.canScrollVertically(-1);
        qceVar.j3.O(z);
        qceVar.e0();
        if (canScrollVertically) {
            return;
        }
        qceVar.i3.g1(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x054a  */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout s0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, zfe zfeVar, xfe xfeVar, byte[] bArr, hk2 hk2Var, bqd bqdVar, xy7[] xy7VarArr, boolean z) {
        String A;
        String str;
        dve dveVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        nld nldVar;
        SpannableString[] spannableStringArr;
        final boolean[] zArr;
        LinearLayout linearLayout;
        String[] strArr;
        TL_wallet.walletTransaction wallettransaction2;
        ImageView imageView2;
        TextView[] textViewArr;
        eve eveVar;
        int i3;
        gve gveVar;
        final xy7[] xy7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        final bqd bqdVar2 = bqdVar;
        boolean z2 = zfeVar != null;
        final ?? j = dd9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        j.addView(frameLayout, hyg.o(-1, 56));
        int i4 = fqd.A6;
        fqd.u0(i4, bqdVar2);
        int i5 = fqd.c6;
        int u0 = fqd.u0(i5, bqdVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hrd.s(imageView3, i4, bqdVar2, mode);
        f3a d0 = fqd.d0(u0, 1, -1);
        drd M = hrd.M(i5);
        imageView3.setBackground(d0);
        hrd.j(imageView3, d0, null, M, bqdVar2);
        imageView3.setContentDescription(oo6.M0(2131751964, null));
        frameLayout.addView(imageView3, hyg.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        hrd.s(imageView4, i4, bqdVar2, mode);
        f3a d02 = fqd.d0(u0, 1, -1);
        drd M2 = hrd.M(i5);
        imageView4.setBackground(d02);
        hrd.j(imageView4, d02, null, M2, bqdVar2);
        imageView4.setContentDescription(oo6.M0(2131754834, null));
        imageView4.setVisibility(zfeVar != null ? 8 : 0);
        frameLayout.addView(imageView4, hyg.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, hyg.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        gxe gxeVar = new gxe(q28.E1, context, z);
        gxeVar.setTag(gxe.class);
        linearLayout2.addView(gxeVar, hyg.t(q28.E1, q28.E1, 1, 0, 0, 0, -8));
        dve dveVar2 = new dve(context);
        dveVar2.setSingleLine(true);
        dveVar2.setGravity(17);
        dveVar2.setIncludeFontPadding(false);
        dveVar2.setTextSize(1, 40.0f);
        dveVar2.setTypeface(an.o());
        linearLayout2.addView(dveVar2, hyg.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i6 = fqd.t6;
        hrd.X(textView2, i6, bqdVar2);
        linearLayout2.addView(textView2, hyg.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(fqd.J(an.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, hyg.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, hyg.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(oo6.M0(2131742523, null));
            jl4.w(textView3, i4, bqdVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, hyg.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            vg0 vg0Var = new vg0(context);
            vg0Var.setRoundRadius(an.M(12.0f));
            vg0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            hrd.x(vg0Var, mutate, i6, bqdVar2, mode);
            mz5 c = xp2.c(nftitem, false);
            if (c != null) {
                vg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                vg0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(vg0Var, hyg.r(q28.E1, q28.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? oo6.M0(2131742619, null) : nftitem.name);
            jl4.w(textView4, i4, bqdVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, hyg.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (zfeVar != null) {
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            y7b y7bVar = new y7b(bqdVar2, context, false);
                            y7bVar.r = false;
                            y7bVar.setTextSize(1, 15.0f);
                            hrd.X(y7bVar, i4, bqdVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i7 = 0;
                            for (int i8 = 25; i7 < i8; i8 = 25) {
                                sb.append("a");
                                i7++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            xod xodVar = new xod();
                            xodVar.a |= 256;
                            spannableString.setSpan(new yod(xodVar, 0), 0, spannableString.length(), 33);
                            y7bVar.setText(spannableString);
                            hg7 hg7Var = new hg7(0, false, false, null);
                            hg7Var.x = false;
                            hg7Var.w = Integer.valueOf(fqd.u0(fqd.Sl, bqdVar2));
                            y7bVar.setBackground(hg7Var);
                            y7bVar.setPadding(an.M(19.0f), an.M(6.0f), an.M(15.0f), an.M(11.0f));
                            linearLayout2.addView(y7bVar, hyg.t(-2, -2, 1, 32, 15, 32, 0));
                            y4h.a(y7bVar);
                            i2 = 1;
                            dveVar = dveVar2;
                            textView = textView2;
                            imageView = imageView4;
                            bqdVar2 = bqdVar;
                            y7bVar.setOnClickListener(new hb3(new boolean[]{false}, xy7VarArr, bqdVar, y7bVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            nld nldVar2 = new nld(context, bqdVar2);
                            j.addView(nldVar2, hyg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            final String[] strArr2 = {wallettransaction.comment};
                            boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (zfeVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = an.M(22.0f);
                                int M4 = an.M(22.0f);
                                int i9 = fqd.U6;
                                ShapeDrawable a0 = fqd.a0(M3, M4, fqd.u0(i9, bqdVar2));
                                drd M5 = hrd.M(i9);
                                frameLayout3.setBackground(a0);
                                hrd.j(frameLayout3, a0, M5, null, bqdVar2);
                                final pse pseVar = new pse(textViewArr2, spannableStringArr2, (byte) 7);
                                final Runnable[] runnableArr = new Runnable[1];
                                bqd bqdVar3 = bqdVar2;
                                nldVar = nldVar2;
                                final wm0 wm0Var = new wm0(runnableArr, textViewArr2, i, bqdVar3, wallettransaction, strArr2, zArr2, bArr);
                                textViewArr = textViewArr2;
                                zArr = zArr2;
                                wallettransaction2 = wallettransaction;
                                eve eveVar2 = new eve(context, bqdVar3);
                                eveVar2.setHint(oo6.M0(2131742482, null));
                                eveVar2.setText(strArr2[0]);
                                spannableStringArr = spannableStringArr2;
                                eveVar2.setPadding(an.M(16.0f), an.M(f), an.M(64.0f), an.M(12.0f));
                                int i10 = fqd.A6;
                                hrd.X(eveVar2, i10, bqdVar3);
                                drd K = hrd.K(0.65f, i10);
                                hrd.n(eveVar2, 1, K.a, -1, 2, K.d, bqdVar);
                                bqdVar2 = bqdVar;
                                eveVar2.setMaxLines(4);
                                frameLayout3.addView(eveVar2, hyg.d(-1, -2.0f, q28.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                eveVar2.addTextChangedListener(new fve(strArr2, pseVar, runnableArr, wm0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    imageView2 = imageView3;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = j;
                                    eveVar = eveVar2;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    y4h.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, hyg.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    hrd.s(imageView6, zArr[0] ? fqd.xi : fqd.t6, bqdVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = fqd.c6;
                                    f3a d03 = fqd.d0(fqd.u0(i11, bqdVar2), 1, -1);
                                    drd M6 = hrd.M(i11);
                                    imageView6.setBackground(d03);
                                    hrd.j(imageView6, d03, null, M6, bqdVar2);
                                    final ls5[] ls5VarArr = new ls5[1];
                                    imageView2 = imageView3;
                                    eveVar = eveVar2;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: sue
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new nb1(imageView6, new AtomicBoolean(), zArr3, bqdVar2, (byte) 1));
                                            duration.setInterpolator(c93.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            ls5[] ls5VarArr2 = ls5VarArr;
                                            ls5 ls5Var = ls5VarArr2[0];
                                            if (ls5Var != null) {
                                                ls5Var.f(true);
                                                ls5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                ls5 ls5Var2 = new ls5(context, 3);
                                                ls5VarArr2[0] = ls5Var2;
                                                ls5Var2.t();
                                                ls5Var2.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                                                ls5Var2.v(oo6.M0(zArr3[0] ? 2131742470 : 2131742464, null));
                                                ls5Var2.setTranslationY(-(an.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                ls5Var2.q(1.0f, -an.M(26.0f));
                                                ls5Var2.s(20.0f);
                                                ls5Var2.u(an.M(12.0f), an.M(4.0f), fqd.q1(0.25f, -16777216));
                                                frameLayout5.addView(ls5Var2, hyg.e(-1, q28.d3, 87));
                                                ls5Var2.y();
                                                ls5Var2.u0 = new oi(ls5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr2[0])) {
                                                return;
                                            }
                                            pseVar.run();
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
                                    r1 = j;
                                    viewGroup = frameLayout3;
                                    strArr = strArr2;
                                    bqdVar2 = bqdVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, hyg.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, hyg.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                nldVar = nldVar2;
                                spannableStringArr = spannableStringArr2;
                                zArr = zArr2;
                                linearLayout = j;
                                strArr = strArr2;
                                wallettransaction2 = wallettransaction;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                eveVar = null;
                            }
                            y71 g = uwb.g(24, bqdVar2, context, true);
                            g.setText(oo6.M0(2131747396, null));
                            linearLayout.addView(g, hyg.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            cs5 cs5Var = new cs5(linearLayout, dveVar, textView, xy7VarArr, bqdVar2, i, nldVar, zfeVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new pse(cs5Var, wallettransactionArr, (byte) 8));
                            cs5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                gveVar = null;
                            } else {
                                i3 = i;
                                gve gveVar2 = new gve(i3, wallettransactionArr, cs5Var);
                                if (wallettransaction2.preview) {
                                    c F = c.F(i3);
                                    String str2 = wallettransaction2.id;
                                    xm7 xm7Var = new xm7((Object) wallettransaction2, (Object) cs5Var, (Object) wallettransactionArr, (byte) 18);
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
                                                xm7Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        xm7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        xid xidVar = new xid();
                                        xidVar.id = new ArrayList<>();
                                        xidVar.id.add(str2);
                                        ConnectionsManager.getInstance(F.a).sendRequestTyped(xidVar, new oc(b), new o((Object) F, (Object) xm7Var, (Object) str2, (byte) 15));
                                    }
                                }
                                gveVar = gveVar2;
                            }
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new hve(cs5Var, wallettransactionArr, gveVar, i3, xfeVar, xy7VarArr, strArr3, zArr));
                            if (zfeVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                g.setText(oo6.V(null, null, 2131742443, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? oo6.M0(2131742619, null) : wallettransaction2.nft.name : c.y(Math.abs(wallettransaction2.amount), false)));
                                xy7VarArr2 = xy7VarArr;
                                g.setOnClickListener(new ei5(g, eveVar, zfeVar, strArr3, zArr, xy7VarArr2, bqdVar, (byte) 2));
                            } else {
                                xy7VarArr2 = xy7VarArr;
                                if (hk2Var != null) {
                                    g.setText(oo6.M0(2131742483, null));
                                    g.setOnClickListener(new kkd(hk2Var, xy7VarArr2, (byte) 20));
                                } else {
                                    g.setOnClickListener(new View.OnClickListener() { // from class: rue
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b2 = b;
                                            xy7[] xy7VarArr3 = xy7VarArr2;
                                            switch (b2) {
                                                case 0:
                                                    xy7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    xy7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b2 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: rue
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b22 = b2;
                                    xy7[] xy7VarArr3 = xy7VarArr2;
                                    switch (b22) {
                                        case 0:
                                            xy7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            xy7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new wf(xy7VarArr2, bqdVar, i, imageView7, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        y7b y7bVar2 = new y7b(context);
                        y7bVar2.setTextSize(1, 15.0f);
                        hrd.X(y7bVar2, i4, bqdVar2);
                        f = 11.0f;
                        y7bVar2.setText(o24.m(wallettransaction.comment, y7bVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        y7bVar2.setTextIsSelectable(true);
                        hg7 hg7Var2 = new hg7(0, false, false, null);
                        hg7Var2.x = false;
                        hg7Var2.w = Integer.valueOf(fqd.u0(fqd.Sl, bqdVar2));
                        y7bVar2.setBackground(hg7Var2);
                        y7bVar2.setPadding(an.M(19.0f), an.M(9.0f), an.M(15.0f), an.M(8.0f));
                        linearLayout2.addView(y7bVar2, hyg.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    dveVar = dveVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    dveVar = dveVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                nld nldVar22 = new nld(context, bqdVar2);
                j.addView(nldVar22, hyg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                final String[] strArr22 = {wallettransaction.comment};
                boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (zfeVar != null) {
                }
                y71 g2 = uwb.g(24, bqdVar2, context, true);
                g2.setText(oo6.M0(2131747396, null));
                linearLayout.addView(g2, hyg.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b3 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                cs5 cs5Var2 = new cs5(linearLayout, dveVar, textView, xy7VarArr, bqdVar2, i, nldVar, zfeVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new pse(cs5Var2, wallettransactionArr2, (byte) 8));
                cs5Var2.a(wallettransaction2);
                if (z2) {
                }
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new hve(cs5Var2, wallettransactionArr2, gveVar, i3, xfeVar, xy7VarArr, strArr32, zArr));
                if (zfeVar != null) {
                }
                final byte b22 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: rue
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b222 = b22;
                        xy7[] xy7VarArr3 = xy7VarArr2;
                        switch (b222) {
                            case 0:
                                xy7VarArr3[0].dismiss();
                                break;
                            default:
                                xy7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new wf(xy7VarArr2, bqdVar, i, imageView72, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            A = walletTransactionPeer.address;
        } else {
            A = c.F(i).A();
        }
        str = A;
        if (zfeVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        nld nldVar222 = new nld(context, bqdVar2);
        j.addView(nldVar222, hyg.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        final String[] strArr222 = {wallettransaction.comment};
        boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (zfeVar != null) {
        }
        y71 g22 = uwb.g(24, bqdVar2, context, true);
        g22.setText(oo6.M0(2131747396, null));
        linearLayout.addView(g22, hyg.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b32 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        cs5 cs5Var22 = new cs5(linearLayout, dveVar, textView, xy7VarArr, bqdVar2, i, nldVar, zfeVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new pse(cs5Var22, wallettransactionArr22, (byte) 8));
        cs5Var22.a(wallettransaction2);
        if (z2) {
        }
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new hve(cs5Var22, wallettransactionArr22, gveVar, i3, xfeVar, xy7VarArr, strArr322, zArr));
        if (zfeVar != null) {
        }
        final byte b222 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: rue
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2222 = b222;
                xy7[] xy7VarArr3 = xy7VarArr2;
                switch (b2222) {
                    case 0:
                        xy7VarArr3[0].dismiss();
                        break;
                    default:
                        xy7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new wf(xy7VarArr2, bqdVar, i, imageView722, wallettransactionArr22, context, (byte) 5));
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
            return oo6.M0(2131742333, null);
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

    public static SpannableStringBuilder x0(int i, long j, bqd bqdVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        gr2 gr2Var = new gr2(R.drawable.wallet_gram_small, 2);
        gr2Var.d = false;
        gr2Var.c(an.M(16.0f));
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence s = c.F(i).s(j, true);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(s);
            spannableStringBuilder.setSpan(new yw4(fqd.t6, bqdVar), length, spannableStringBuilder.length(), 33);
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
        xue xueVar;
        if (this.z0 || (xueVar = this.w0) == null || !xueVar.isAttachedToWindow()) {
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
        xue xueVar = this.w0;
        return xueVar != null && this.a != null && (xueVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(Context context, v3b v3bVar, View view) {
        c F = c.F(this.currentAccount);
        final w66 L = w66.L(this, view);
        L.d0(0.0f, -an.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        w66 M = L.M();
        M.b(R.drawable.ic_ab_back, oo6.M0(2131742636, null), new rq1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        zqe zqeVar = new zqe(this, linearLayout, F, L, (byte) 2);
        M.r(scrollView, hyg.o(-1, q28.U5));
        L.b(R.drawable.wallet_globe, oo6.M0(2131742591, null), new nke(zqeVar, L, M, (byte) 8), false);
        c8 B = L.B();
        k93 k93Var = F.h;
        String i = k93Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new xn6(an.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final zqe zqeVar2 = new zqe(F, new boolean[]{k93Var.f() != null}, B, zqeVar, (byte) 3);
        this.b1.add(zqeVar2);
        zqeVar.run();
        L.b(R.drawable.wallet_lock, oo6.M0(2131747222, null), new Runnable(this) { // from class: pue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                w66 w66Var = L;
                bwe bweVar = this.b;
                bweVar.getClass();
                switch (b3) {
                    case 0:
                        w66Var.v();
                        bweVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        w66Var.v();
                        bweVar.presentFragment(new rye());
                        break;
                    case 2:
                        w66Var.v();
                        bweVar.presentFragment(new l0f());
                        break;
                    default:
                        w66Var.v();
                        bwe.X0(bweVar.getParentActivity(), bweVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, oo6.M0(2131742522, null), new Runnable(this) { // from class: pue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                w66 w66Var = L;
                bwe bweVar = this.b;
                bweVar.getClass();
                switch (b3) {
                    case 0:
                        w66Var.v();
                        bweVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        w66Var.v();
                        bweVar.presentFragment(new rye());
                        break;
                    case 2:
                        w66Var.v();
                        bweVar.presentFragment(new l0f());
                        break;
                    default:
                        w66Var.v();
                        bwe.X0(bweVar.getParentActivity(), bweVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, oo6.M0(2131742599, null), new Runnable(this) { // from class: pue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                w66 w66Var = L;
                bwe bweVar = this.b;
                bweVar.getClass();
                switch (b32) {
                    case 0:
                        w66Var.v();
                        bweVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        w66Var.v();
                        bweVar.presentFragment(new rye());
                        break;
                    case 2:
                        w66Var.v();
                        bweVar.presentFragment(new l0f());
                        break;
                    default:
                        w66Var.v();
                        bwe.X0(bweVar.getParentActivity(), bweVar.getResourceProvider());
                        break;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, oo6.M0(2131742306, null), new Runnable(this) { // from class: pue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                w66 w66Var = L;
                bwe bweVar = this.b;
                bweVar.getClass();
                switch (b32) {
                    case 0:
                        w66Var.v();
                        bweVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        w66Var.v();
                        bweVar.presentFragment(new rye());
                        break;
                    case 2:
                        w66Var.v();
                        bweVar.presentFragment(new l0f());
                        break;
                    default:
                        w66Var.v();
                        bwe.X0(bweVar.getParentActivity(), bweVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        x3b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(an.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                o3b o3bVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                x3b menuOverlay = o3bVar.getMenuOverlay();
                if (menuOverlay != null && v3bVar.getParent() == o3bVar.d) {
                    menuOverlay.h(o3bVar, v3bVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new sz0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: oue
                        public final /* synthetic */ bwe b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            zqe zqeVar3 = zqeVar2;
                            bwe bweVar = this.b;
                            switch (b5) {
                                case 0:
                                    bweVar.b1.remove(zqeVar3);
                                    break;
                                default:
                                    bweVar.b1.remove(zqeVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: oue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                zqe zqeVar3 = zqeVar2;
                bwe bweVar = this.b;
                switch (b5) {
                    case 0:
                        bweVar.b1.remove(zqeVar3);
                        break;
                    default:
                        bweVar.b1.remove(zqeVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        f31.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = bf5.e(this.currentAccount).d();
        if (d == null || d.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            af5 af5Var = new af5();
            af5Var.action = hfc.b;
            wallettransaction.peer = af5Var;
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
        TL_wallet.walletStakingInfo d = bf5.e(this.currentAccount).d();
        if (d == null || d.staked <= 0) {
            f0f.i(getParentActivity(), this.currentAccount, getResourceProvider(), new jue(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        bqd resourceProvider = getResourceProvider();
        jue jueVar = new jue(this, (byte) 10);
        jue jueVar2 = new jue(this, (byte) 11);
        TL_wallet.walletStakingInfo d2 = bf5.e(i2).d();
        if (d2 == null) {
            return;
        }
        d01 j = g09.j(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout h = f0f.h(2131742369, resourceProvider, parentActivity);
        frameLayout.addView(h, hyg.c(-2.0f, -1));
        nld nldVar = new nld(parentActivity, resourceProvider);
        nldVar.g(oo6.M0(2131742386, null), f0f.j(i2, f0f.f(f0f.d(d2.staked), false), d2.staked, false, resourceProvider), null, null);
        if (d2.hasEarnedTotal()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f0f.f(f0f.e(d2.earned_total, true), false));
            if (d2.earned_total > 0) {
                spannableStringBuilder.setSpan(new yw4(fqd.dk, resourceProvider), 1, spannableStringBuilder.length(), 33);
            }
            nldVar.g(oo6.M0(2131742392, null), f0f.j(i2, spannableStringBuilder, d2.earned_total, false, resourceProvider), null, null);
        }
        nldVar.g(oo6.M0(2131742389, null), oo6.a0(null, null, 2131742398, f0f.b(d2.apr)), null, null);
        if (d2.hasDailyProfit() && d2.daily_profit > 0) {
            String M0 = oo6.M0(2131742391, null);
            long j2 = d2.daily_profit;
            nldVar.g(M0, f0f.j(i2, f0f.f(f0f.e(j2, false), false), j2, true, resourceProvider), null, null);
        }
        if (d2.hasMonthlyProfit() && d2.monthly_profit > 0) {
            String M02 = oo6.M0(2131742390, null);
            long j3 = d2.monthly_profit;
            nldVar.g(M02, f0f.j(i2, f0f.f(f0f.e(j3, false), false), j3, true, resourceProvider), null, null);
        }
        h.addView(nldVar, hyg.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (d2.halted) {
            i = 2131742405;
        } else {
            if (!d2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    hrd.X(textView, fqd.t6, resourceProvider);
                    textView.setText(str);
                    h.addView(textView, hyg.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (d2.halted) {
                    LinearLayout m = jl4.m(parentActivity, 0);
                    h.addView(m, hyg.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    y71 y71Var = new y71(resourceProvider, parentActivity, true);
                    byte b = 24;
                    y71Var.setRoundRadius(24);
                    int i3 = fqd.fk;
                    y71Var.setColor(fqd.u0(i3, resourceProvider));
                    y71Var.i(f0f.k(fqd.u0(i3, resourceProvider), oo6.M0(2131742374, null), false), false, true);
                    y71Var.setOnClickListener(new kkd(j, jueVar, (byte) 23));
                    m.addView(y71Var, hyg.m(1.0f, 0, 48, 0, d2.deposits_closed ? 0 : 5, 0));
                    if (!d2.deposits_closed) {
                        y71 y71Var2 = new y71(resourceProvider, parentActivity, true);
                        y71Var2.setRoundRadius(24);
                        y71Var2.i(f0f.k(fqd.u0(fqd.xi, resourceProvider), oo6.M0(2131742381, null), true), false, true);
                        y71Var2.setOnClickListener(new kkd(j, jueVar2, b));
                        m.addView(y71Var2, hyg.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    h.setPadding(h.getPaddingLeft(), h.getPaddingTop(), h.getPaddingRight(), an.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                hrd.s(imageView, fqd.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i4 = fqd.c6;
                f3a d0 = fqd.d0(fqd.u0(i4, resourceProvider), 1, -1);
                drd M = hrd.M(i4);
                imageView.setBackground(d0);
                hrd.j(imageView, d0, null, M, resourceProvider);
                imageView.setContentDescription(oo6.M0(2131751964, null));
                imageView.setOnClickListener(new li(j, (byte) 9));
                frameLayout.addView(imageView, hyg.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                j.Q = frameLayout;
                j.show();
            }
            i = 2131742416;
        }
        str = oo6.M0(i, null);
        if (str != null) {
        }
        if (d2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        hrd.s(imageView2, fqd.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i42 = fqd.c6;
        f3a d02 = fqd.d0(fqd.u0(i42, resourceProvider), 1, -1);
        drd M2 = hrd.M(i42);
        imageView2.setBackground(d02);
        hrd.j(imageView2, d02, null, M2, resourceProvider);
        imageView2.setContentDescription(oo6.M0(2131751964, null));
        imageView2.setOnClickListener(new li(j, (byte) 9));
        frameLayout.addView(imageView2, hyg.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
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
        y71 y71Var = this.N0;
        if (y71Var.U) {
            return;
        }
        y71Var.setLoading(true);
        boolean z = false;
        F.H0(new yc1((Object) F, (Object) new qt9(this, F, (byte) 29), z, z, (byte) 3));
    }

    public final void N0(String str, c cVar, w66 w66Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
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
        c8Var.setOnClickListener(new k75(cVar, currencyrate, w66Var, (byte) 27));
        linearLayout.addView(c8Var, hyg.o(q28.d3, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, w66 w66Var) {
        TL_wallet.currencyRate currencyrate;
        bwe bweVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        umc f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                ht4 ht4Var = new ht4(getParentActivity(), getResourceProvider());
                ht4Var.setIsSingleCell(true);
                ht4Var.setViewType(31);
                linearLayout2.addView(ht4Var, hyg.o(q28.d3, -2));
            }
            return;
        }
        k93 k93Var = cVar2.h;
        k93Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        umc f2 = k93Var.f();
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
            currencyrate2 = k93.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(k93Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    k93.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            k93.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
            k93.a(linkedHashSet, wp7.w1(k93Var.a).r4.f0.f);
            k93.c(linkedHashSet, oo6.D0().y);
            k93.c(linkedHashSet, oo6.D0().z);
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
                N0(g, cVar2, w66Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            bweVar = this;
        } else {
            bweVar = this;
            linearLayout2.addView(new l8(getParentActivity(), bweVar.resourceProvider), hyg.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                bweVar.N0(g, cVar, w66Var, linearLayout2, currencyrate8);
            }
            i5++;
            bweVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            wp7.w1(i).e2().a(z1, null, new dt0(i, (Object) new nue(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new cj6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
                return;
            }
            an.h3(new jue(this, (byte) 18));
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
        bqd resourceProvider = getResourceProvider();
        Pattern pattern = gfe.a;
        afe afeVar = new afe(parentActivity, str, resourceProvider, true, i);
        g1d g1dVar = new g1d();
        z2c z2cVar = new z2c();
        z2cVar.username = str;
        g1dVar.collectible = z2cVar;
        ConnectionsManager.getInstance(i).sendRequest(g1dVar, new dd5(afeVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        qce qceVar = this.C0[0];
        if (qceVar == null || !qceVar.K || (bVar = this.O0) == null || bVar.l || bVar.i || qceVar.i3.M0() < qceVar.j3.H.size() - 3) {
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
            xn6 xn6Var = new xn6(an.M(f), ipVar);
            xn6Var.a(fqd.q1(0.45f, -1), fqd.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(xn6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (bf5.e(this.currentAccount).j()) {
            rw2.v(null, 2131742373, w51.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new c0f(z));
        }
    }

    public final void W0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        String str = null;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            hdb hdbVar = new hdb(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            hdbVar.g3 = nftitem;
            if (this.s0 != null) {
                hdbVar.h3 = new jve(this, tL_starGiftUnique, nftitem);
                hdbVar.i3 = new kve(this, nftitem);
            }
            hdbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(hdbVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        bqd resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = gfe.l(aee.w0, nftitem);
            byte b = 2;
            boolean z = false;
            if (l != null) {
                int i = aee.w0;
                afe afeVar = new afe(parentActivity, l, resourceProvider, z, i);
                g1d g1dVar = new g1d();
                z2c z2cVar = new z2c();
                z2cVar.username = l;
                g1dVar.collectible = z2cVar;
                ConnectionsManager.getInstance(i).sendRequest(g1dVar, new dd5(afeVar, b));
                return;
            }
            int i2 = fqd.U6;
            int u0 = fqd.u0(i2, resourceProvider);
            int i3 = fqd.A6;
            fqd.u0(i3, resourceProvider);
            yue yueVar = new yue(1, resourceProvider, parentActivity, false);
            yueVar.d0 = i2;
            yueVar.p0(u0);
            yueVar.E(u0);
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
            int i4 = fqd.t6;
            hrd.x(vg0Var, mutate, i4, resourceProvider, PorterDuff.Mode.SRC_IN);
            mz5 c = xp2.c(nftitem, false);
            if (c != null) {
                vg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                vg0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(vg0Var, hyg.r(q28.E1, q28.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? oo6.M0(2131742619, null) : nftitem.name);
            jl4.w(textView, i3, resourceProvider, 1, 17.0f);
            int i5 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, hyg.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            hrd.X(textView2, i4, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, hyg.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, hyg.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i6 = 0;
            while (i6 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i5);
                int M = an.M(16.0f);
                int i7 = fqd.X5;
                int u02 = fqd.u0(i7, resourceProvider);
                int i8 = fqd.c6;
                int u03 = fqd.u0(i8, resourceProvider);
                f3a h0 = fqd.h0(M, M, M, M, u02, u03, u03);
                drd M2 = hrd.M(i7);
                drd M3 = hrd.M(i8);
                linearLayout3.setBackground(h0);
                hrd.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = oo6.M0(i6 == 0 ? 2131742341 : 2131742445, str);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i6 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i9 = fqd.A6;
                hrd.s(imageView, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, hyg.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                jl4.w(textView3, i9, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, hyg.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, hyg.m(1.0f, 0, -1, i6 == 0 ? 0 : 4, i6 == 0 ? 4 : 0, 0));
                i6++;
                f = f2;
                i5 = 17;
                str = null;
            }
            ArrayList<mpc> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                nld nldVar = new nld(parentActivity, resourceProvider);
                int M4 = an.M(10.0f);
                int i10 = fqd.X5;
                ShapeDrawable Z = fqd.Z(M4, fqd.u0(i10, resourceProvider));
                drd M5 = hrd.M(i10);
                nldVar.setBackground(Z);
                hrd.j(nldVar, Z, M5, null, resourceProvider);
                ArrayList<mpc> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    mpc mpcVar = arrayList2.get(i11);
                    i11++;
                    mpc mpcVar2 = mpcVar;
                    nldVar.g(mpcVar2.trait_type, mpcVar2.value, null, null);
                }
                linearLayout.addView(nldVar, hyg.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            y71 y71Var = new y71(resourceProvider, parentActivity, true);
            y71Var.setRoundRadius(24);
            y71Var.setText(oo6.M0(2131742505, null));
            linearLayout.addView(y71Var, hyg.o(-1, 48));
            yueVar.Q = scrollView;
            yueVar.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new kkd(yueVar, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new w5e(parentActivity, (byte) 3));
            y71Var.setOnClickListener(new w5e(yueVar, (byte) 4));
            yueVar.show();
            yueVar.E(u0);
            an.t3(yueVar, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() == null || this.Y0 != null || this.X0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.Y0 = yf9.k(this, this.X0, new vb((byte) 14), new nue(this, (byte) 3), new jue(this, (byte) 14));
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
            this.v0.setInterpolator(c93.h);
            this.v0.addUpdateListener(new mue(this, (byte) 0));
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
        gye gyeVar = this.s0;
        return (gyeVar == null || !gyeVar.t0) && super.canBeginSlide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        i1();
        wve wveVar = this.B0;
        if (wveVar != null) {
            wveVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        qce[] qceVarArr = this.C0;
        final byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        qceVarArr[0] = null;
        byte b2 = 1;
        qceVarArr[1] = null;
        le5 le5Var = this.P0;
        boolean z = (le5Var == null || le5Var.a.isEmpty()) ? false : true;
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        } else if (this.Q0) {
            this.n0 = 1;
        }
        gye gyeVar = this.s0;
        if (gyeVar != null) {
            gyeVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        xve xveVar = new xve(this, context);
        xveVar.addView(createView, hyg.c(-1.0f, -1));
        this.fragmentView = xveVar;
        hrd.h(fqd.U6, getResourceProvider(), xveVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        u3b E = this.simpleActionBar.E();
        final byte b3 = 2;
        v3b a = E.a(2, R.drawable.scan_qr);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: gue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                bwe bweVar = this.b;
                switch (b4) {
                    case 0:
                        bweVar.a1();
                        break;
                    case 1:
                        bweVar.presentFragment(new mae(6, null));
                        break;
                    case 2:
                        bweVar.K0();
                        break;
                    case 3:
                        bweVar.L0();
                        break;
                    default:
                        bweVar.M0();
                        break;
                }
            }
        });
        v3b a2 = E.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new k75(this, context, a2, (byte) 26));
        xue xueVar = new xue(this, context, b2);
        this.V = xueVar;
        xueVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(4.0f));
        lve lveVar = new lve(this, context);
        this.W = lveVar;
        lveVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new jue(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(oo6.M0(2131742308, null));
        this.X = t0(this.Y, new jue(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = t0(textView2, new jue(this, objArr5 == true ? 1 : 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = t0(textView3, new jue(this, b2));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = t0(textView4, new jue(this, b3));
        final byte b4 = 3;
        final byte b5 = 4;
        this.f0 = new d0f(context, getResourceProvider(), new jue(this, b4), new jue(this, b5));
        this.V.addView(this.W, hyg.c(-2.0f, -1));
        nj6 nj6Var = new nj6(context, null);
        this.i0 = nj6Var;
        this.k0 = false;
        nj6Var.setAlpha(0.0f);
        nj6 nj6Var2 = this.i0;
        int i = fqd.t6;
        hrd.X(nj6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(oo6.M0(2131742366, null), fqd.Rc, this.resourceProvider, new bj1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, hyg.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        mve mveVar = new mve(this, context, objArr4 == true ? 1 : 0);
        this.j0 = mveVar;
        mveVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = fqd.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = fqd.c6;
        f3a X = fqd.X(themedColor, fqd.s(themedColor2, getThemedColor(i3)), 16, 16);
        drd M = hrd.M(i2);
        drd p = hrd.p(i2, i3);
        bqd resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        hrd.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, hyg.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = an.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new nve());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.m0.addView(imageView, hyg.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        hrd.X(textView5, fqd.k7, this.resourceProvider);
        rw2.q(16.0f, 1, 2131742466, textView5, null);
        this.m0.addView(textView5, hyg.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.m0.setOnClickListener(new View.OnClickListener(this) { // from class: gue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                bwe bweVar = this.b;
                switch (b42) {
                    case 0:
                        bweVar.a1();
                        break;
                    case 1:
                        bweVar.presentFragment(new mae(6, null));
                        break;
                    case 2:
                        bweVar.K0();
                        break;
                    case 3:
                        bweVar.L0();
                        break;
                    default:
                        bweVar.M0();
                        break;
                }
            }
        });
        y4h.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, hyg.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, hyg.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        dsd dsdVar = new dsd(this, context);
        this.I = dsdVar;
        dsdVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        ove oveVar = new ove(this, context);
        this.e = oveVar;
        oveVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: gue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                bwe bweVar = this.b;
                switch (b42) {
                    case 0:
                        bweVar.a1();
                        break;
                    case 1:
                        bweVar.presentFragment(new mae(6, null));
                        break;
                    case 2:
                        bweVar.K0();
                        break;
                    case 3:
                        bweVar.L0();
                        break;
                    default:
                        bweVar.M0();
                        break;
                }
            }
        });
        this.a.H2.b.add(this.x);
        mve mveVar2 = new mve(this, context, (byte) 1);
        this.f = mveVar2;
        mveVar2.setImportantForAccessibility(2);
        pve pveVar = new pve(this, context);
        this.n = pveVar;
        pveVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, hyg.c(-2.0f, -1));
        xveVar.addView(this.n, hyg.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(nee.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        tqd tqdVar = new tqd((byte) 23, context, this);
        this.K0 = tqdVar;
        tqdVar.setOrientation(0);
        this.K0.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(12.0f));
        y71 y71Var = new y71(this.resourceProvider, context, true);
        y71Var.setRoundRadius(24);
        this.M0 = y71Var;
        y71Var.setText(oo6.M0(2131742648, null));
        this.K0.addView(this.M0, hyg.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: gue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                bwe bweVar = this.b;
                switch (b42) {
                    case 0:
                        bweVar.a1();
                        break;
                    case 1:
                        bweVar.presentFragment(new mae(6, null));
                        break;
                    case 2:
                        bweVar.K0();
                        break;
                    case 3:
                        bweVar.L0();
                        break;
                    default:
                        bweVar.M0();
                        break;
                }
            }
        });
        y71 y71Var2 = new y71(this.resourceProvider, context, true);
        y71Var2.setRoundRadius(24);
        this.N0 = y71Var2;
        y71Var2.setText(oo6.M0(2131742444, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: gue
            public final /* synthetic */ bwe b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                bwe bweVar = this.b;
                switch (b42) {
                    case 0:
                        bweVar.a1();
                        break;
                    case 1:
                        bweVar.presentFragment(new mae(6, null));
                        break;
                    case 2:
                        bweVar.K0();
                        break;
                    case 3:
                        bweVar.L0();
                        break;
                    default:
                        bweVar.M0();
                        break;
                }
            }
        });
        this.K0.addView(this.N0, hyg.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        gye gyeVar2 = new gye(this, this.e, new m7b(this, xveVar, objArr3 == true ? 1 : 0, (byte) 8), null);
        this.s0 = gyeVar2;
        xveVar.addView(gyeVar2, hyg.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new xue(this, context, objArr2 == true ? 1 : 0);
        yt1 yt1Var = new yt1(this, context, this.resourceProvider, (byte) 10);
        this.A0 = yt1Var;
        yt1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new wp0((byte) 11, context, this));
        this.glassEngine.c(this.A0);
        pne k = this.A0.k(-2, true);
        this.p0 = k;
        k.i(i, fqd.A6, i, i3, i2);
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        jo0 m = d0g.m(this.resourceProvider);
        pne pneVar = this.p0;
        eo0 c = baseSimpleGlass.c.c(pneVar, null, false);
        c.q(m);
        c.s(an.M(20.0f));
        pneVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(an.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        wye wyeVar = new wye(context, this.p0, this.resourceProvider, new nue(this, objArr == true ? 1 : 0), new nue(this, (byte) 1), new nue(this, b3));
        this.r0 = wyeVar;
        wyeVar.setClipChildren(false);
        wye wyeVar2 = this.r0;
        eo0 c2 = baseSimpleGlass.c.c(wyeVar2, null, false);
        c2.q(m);
        c2.s(an.M(20.0f));
        wyeVar2.y = c2;
        wyeVar2.invalidate();
        this.q0.addView(this.r0, hyg.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        gye gyeVar3 = this.s0;
        viewGroup.addView(frameLayout4, gyeVar3 != null ? viewGroup.indexOfChild(gyeVar3) : viewGroup.getChildCount(), hyg.e(-1, 40, 48));
        b1(this.o0);
        le5 le5Var2 = this.P0;
        if (le5Var2 != null) {
            this.s0.a0(le5Var2);
        }
        this.a.l(new obb(this, (byte) 16));
        kce kceVar = this.a.j3;
        kceVar.r = false;
        kceVar.O(false);
        wve wveVar2 = new wve(this);
        this.B0 = wveVar2;
        wveVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new jue(this, (byte) 15));
        this.a.post(new jue(this, (byte) 16));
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        kce kceVar;
        if (i2 == this.currentAccount) {
            if (i == q28.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == q28.E3) {
                x1();
                return;
            }
            if (i == q28.k4) {
                v1();
                return;
            }
            byte b = 0;
            if (i == q28.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.d1 = true;
                        this.e1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 == null || (kceVar = zaVar2.j3) == null) {
                            return;
                        }
                        kceVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new hrc(), new oc(b), new thb(this, (byte) 15));
                return;
            }
            if (i != q28.j4 || objArr.length <= 0) {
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
        TL_wallet.walletStakingInfo d = bf5.e(this.currentAccount).d();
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
            wye wyeVar = this.r0;
            if (wyeVar != null) {
                wyeVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, c93.h);
                    return;
                }
                return;
            }
            this.a.I0();
            q0(true);
            jue jueVar = this.W0;
            an.r(jueVar);
            if (j > 0) {
                an.i3(jueVar, j + 260);
            }
        }
    }

    public final void g1(w66 w66Var, View view) {
        x3b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null) {
            w66Var.c0();
            return;
        }
        simpleMenuOverlay.setOutlineProvider(null);
        simpleMenuOverlay.setTranslationZ(an.M(20.0f));
        b4b b4bVar = this.g1;
        if (b4bVar == null || b4bVar.H != simpleMenuOverlay) {
            b4bVar = new b4b(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new pi0(this, (byte) 7));
            float O = an.O(3.33f);
            float M = an.M(4.0f);
            float M2 = an.M(11.0f);
            b4bVar.J = O;
            b4bVar.K = M;
            b4bVar.L = M2;
            this.g1 = b4bVar;
        }
        x3b x3bVar = b4bVar.H;
        if (!x3bVar.L) {
            if (x3bVar.g(b4bVar)) {
                x3bVar.a(false);
            }
            b4bVar.M = view;
            if (!b4bVar.f) {
                b4bVar.e = view;
            }
            ViewGroup viewGroup = w66Var.H;
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), TLObject.FLAG_31), 0);
            int M3 = an.M(6.0f) + viewGroup.getMeasuredHeight();
            x3bVar.c(((View) x3bVar.getParent()).getHeight());
            x3bVar.b(view);
            float f = x3bVar.r0;
            float[] fArr = x3bVar.t0;
            float height = f - (fArr[1] + view.getHeight());
            b4bVar.N = height < ((float) M3) && fArr[1] - ((float) x3bVar.q0) > height;
            w66Var.G0 = x3bVar;
            w66Var.H0 = b4bVar;
            w66Var.c0();
        }
        View view2 = this.fragmentView;
        if (view2 instanceof xve) {
            xve xveVar = (xve) view2;
            xveVar.R();
            xveVar.c0 = w66Var;
            xveVar.d0 = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(zae.m(this.V));
        this.h = arrayList.size();
        mve mveVar = this.f;
        zae zaeVar = new zae(-4);
        zaeVar.c = mveVar;
        zaeVar.A = -1;
        zaeVar.e = true;
        arrayList.add(zaeVar);
        arrayList.add(zae.m(this.K0));
        boolean z = this.f0 != null && e1();
        this.g0 = z;
        if (z) {
            bf5 e = bf5.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.j());
            arrayList.add(zae.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = oo6.M0(2131742441, null);
            String M02 = oo6.M0(2131742440, null);
            int i = sve.b;
            zae M = zae.M(sve.class);
            M.k = R.drawable.wallet_learn_instant;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = oo6.M0(2131742510, null);
            String M04 = oo6.M0(2131742509, null);
            zae M2 = zae.M(sve.class);
            M2.k = R.drawable.wallet_learn_fees;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = oo6.M0(2131742626, null);
            String M06 = oo6.M0(2131742625, null);
            zae M3 = zae.M(sve.class);
            M3.k = R.drawable.wallet_learn_verified;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(zae.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(zae.k(this.l0));
            }
            arrayList.add(zae.r(this.w0, true));
        }
        nj6 nj6Var = this.i0;
        if (nj6Var != null) {
            this.k0 = false;
            nj6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final void h1() {
        this.Q0 = false;
        wye wyeVar = this.r0;
        if (wyeVar != null) {
            wyeVar.b(false);
        }
        this.n0 = 0;
        yt1 yt1Var = this.A0;
        if (yt1Var != null) {
            yt1Var.setPosition(0);
        }
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131742363, null);
    }

    public final void i1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        ove oveVar = this.e;
        if (oveVar != null) {
            oveVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
        le5 le5Var;
        Object obj = zaeVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            W0((TL_wallet.nftItem) obj);
            return;
        }
        if (zaeVar.d == -10001 && (le5Var = this.P0) != null) {
            le5Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) zaeVar.H, null, null, null, null, getResourceProvider());
        }
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        TL_wallet.nftItem nftitem;
        final String l;
        gye gyeVar;
        final byte b = 1;
        if ((view instanceof txe) && (gyeVar = this.s0) != null) {
            gyeVar.T((txe) view);
            return true;
        }
        final byte b2 = 0;
        if (view instanceof xp2) {
            Object obj = zaeVar.H;
            if ((obj instanceof TL_wallet.nftItem) && (l = gfe.l(this.currentAccount, (nftitem = (TL_wallet.nftItem) obj))) != null) {
                final String p = cz6.p(wp7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                w66 K = w66.K(this, view);
                K.b(R.drawable.msg_mention, oo6.M0(2131750432, null), new Runnable(this) { // from class: tue
                    public final /* synthetic */ bwe b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        String str = l;
                        bwe bweVar = this.b;
                        switch (b3) {
                            case 0:
                                bweVar.R0(str);
                                break;
                            case 1:
                                an.g(str);
                                w51.b0(bweVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = bweVar.getParentActivity();
                                bqd resourceProvider = bweVar.getResourceProvider();
                                String str2 = l;
                                bweVar.showDialog(new bwa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_link, oo6.M0(2131751685, null), new Runnable(this) { // from class: tue
                    public final /* synthetic */ bwe b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        String str = p;
                        bwe bweVar = this.b;
                        switch (b3) {
                            case 0:
                                bweVar.R0(str);
                                break;
                            case 1:
                                an.g(str);
                                w51.b0(bweVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = bweVar.getParentActivity();
                                bqd resourceProvider = bweVar.getResourceProvider();
                                String str2 = p;
                                bweVar.showDialog(new bwa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                final byte b3 = 2;
                K.b(R.drawable.msg_share, oo6.M0(2131745015, null), new Runnable(this) { // from class: tue
                    public final /* synthetic */ bwe b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        String str = p;
                        bwe bweVar = this.b;
                        switch (b32) {
                            case 0:
                                bweVar.R0(str);
                                break;
                            case 1:
                                an.g(str);
                                w51.b0(bweVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = bweVar.getParentActivity();
                                bqd resourceProvider = bweVar.getResourceProvider();
                                String str2 = p;
                                bweVar.showDialog(new bwa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.menu_transfer, oo6.M0(2131742341, null), new pse(this, nftitem, (byte) 9), false);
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
        bf5.e(this.currentAccount).k(false);
        v1();
        le5 le5Var = this.P0;
        if (le5Var != null && !le5Var.h && !le5Var.i && le5Var.m == null) {
            le5Var.f();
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
        ove oveVar = this.e;
        dsd dsdVar = this.I;
        Matrix matrix = this.L;
        if (oveVar.g(dsdVar, matrix)) {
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
            dsd dsdVar2 = this.I;
            int[] iArr = this.S;
            dsdVar2.getLocationInWindow(iArr);
            View view = this.H;
            int[] iArr2 = this.R;
            view.getLocationInWindow(iArr2);
            this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float f4 = wr1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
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
            ove oveVar2 = this.e;
            Matrix matrix4 = oveVar2.c;
            Matrix matrix5 = oveVar2.e;
            Matrix matrix6 = oveVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!oveVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    oveVar2.n = true;
                    oveVar2.R.invalidate();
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
        dsd dsdVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.D0 == null || this.H == null || (dsdVar = this.I) == null || this.simpleActionBar == null) {
            return;
        }
        dsdVar.bringToFront();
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
                M2 = cz6.c(0.9f - f4, this.e.getHeight(), 2.0f, M2);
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
                ove oveVar = this.e;
                oveVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = oveVar.Q;
                an.F2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                kwe kweVar = oveVar.S;
                kweVar.setScaleX(1.0f);
                kweVar.setScaleY(1.0f);
                oveVar.I.addView(linearLayout2, oveVar.U);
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
        int themedColor = getThemedColor(fqd.A6);
        this.E0.setTextColor(an.f2(f, -1, themedColor));
        ip ipVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = fr2.f(fArr[8], uxe.q(-7868417, 0, fArr), uxe.q(-7868417, 3, fArr));
        }
        ipVar.setTextColor(an.f2(f, i, fr2.p(themedColor, q28.Y1)));
        lwe lweVar = this.G0;
        if (lweVar != null) {
            lweVar.y = an.f2(f, -1, getThemedColor(fqd.xi));
        }
        rve rveVar = this.H0;
        if (rveVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = fr2.f(fArr2[8], uxe.q(-9577217, 0, fArr2), uxe.q(-9577217, 3, fArr2));
            }
            rveVar.a = fr2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        float f;
        float f2;
        if (this.M0 == null || this.N0 == null) {
            return;
        }
        float f3 = uxe.k(getThemedColor(fqd.U6))[0];
        boolean z = f3 < 0.6f;
        int c = uxe.c(getThemedColor(fqd.xi), fArr);
        if (z) {
            f2 = f3 + 0.25f;
            f = 1.0f;
        } else {
            f = f3 - 0.2f;
            f2 = 0.0f;
        }
        float[] k = uxe.k(c);
        float f4 = k[0];
        if (f4 < f2 || f4 > f) {
            c = (c & (-16777216)) | (uxe.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
        }
        if (c != this.Z0) {
            this.Z0 = c;
            int themedColor = fr2.h(c) <= 0.550000011920929d ? getThemedColor(fqd.Bi) : -16777216;
            y71[] y71VarArr = {this.M0, this.N0};
            for (int i = 0; i < 2; i++) {
                y71 y71Var = y71VarArr[i];
                y71Var.setColor(c);
                y71Var.setTextColor(themedColor);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        yf9 yf9Var = this.Y0;
        if (yf9Var != null) {
            if (z) {
                yf9Var.e();
            }
            return false;
        }
        wye wyeVar = this.r0;
        if (wyeVar == null || !wyeVar.H) {
            return super.onBackPressed(z);
        }
        if (z) {
            wyeVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        wve wveVar = this.B0;
        if (wveVar != null) {
            wveVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        qce z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (dwe.k0.compareAndSet(false, true)) {
            dwe.l0.postRunnable(new bj1(context, (byte) 27));
        }
        getNotificationCenter().b(this, q28.i4);
        getNotificationCenter().b(this, q28.E3);
        getNotificationCenter().b(this, q28.j4);
        getNotificationCenter().b(this, q28.k4);
        getNotificationCenter().b(this, q28.s0);
        c F = c.F(this.currentAccount);
        le5 D = F.D();
        this.P0 = D;
        jue jueVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(jueVar)) {
            arrayList.add(jueVar);
        }
        e53 e53Var = this.f1;
        if (e53Var != null) {
            e53Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new e53((Object) F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new hrc(), new oc(b), new thb(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        yf9 yf9Var = this.Y0;
        if (yf9Var != null) {
            yf9Var.g();
            an.F2(this.Y0);
            this.Y0 = null;
        }
        an.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        gye gyeVar = this.s0;
        if (gyeVar != null) {
            gyeVar.p();
        }
        ove oveVar = this.e;
        if (oveVar != null) {
            oveVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        le5 le5Var = this.P0;
        if (le5Var != null) {
            le5Var.d.remove(this.R0);
        }
        i1();
        wve wveVar = this.B0;
        if (wveVar != null) {
            wveVar.b(null);
        }
        getNotificationCenter().n(this, q28.i4);
        getNotificationCenter().n(this, q28.E3);
        getNotificationCenter().n(this, q28.j4);
        getNotificationCenter().n(this, q28.k4);
        getNotificationCenter().n(this, q28.s0);
        an.r(this.h0);
        an.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        e53 e53Var = this.f1;
        if (e53Var != null) {
            e53Var.run();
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
        nj6 nj6Var = this.i0;
        if (nj6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nj6Var.getLayoutParams();
            layoutParams.bottomMargin = an.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        yf9 yf9Var = this.Y0;
        if (yf9Var != null) {
            yf9Var.g();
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
        alertDialog$Builder.a.X = an.X2(oo6.M0(2131746067, null));
        alertDialog$Builder.j(oo6.M0(2131746865, null), new kue(this));
        alertDialog$Builder.g(oo6.M0(2131751695, null), null);
        int i2 = fqd.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, fqd.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null) {
            o3bVar.post(new jue(this, (byte) 15));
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
            ove oveVar = this.e;
            if (oveVar != null && this.M0 != null && this.N0 != null) {
                o1(oveVar.getStickerStyle());
            }
            nj6 nj6Var = this.i0;
            if (nj6Var != null) {
                nj6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            lve lveVar = this.W;
            if (lveVar != null) {
                lveVar.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null && o3bVar.getParent() == view) {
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
            frameLayout.addView(this.S0, indexOfChild, hyg.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        o3b o3bVar2 = this.simpleActionBar;
        if (o3bVar2 != null) {
            o3bVar2.setOutlineProvider(null);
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
        this.V0.setInterpolator(z ? new c93(0.05d, 0.7d, 0.1d, 1.0d) : new c93(0.4d, 0.0d, 0.2d, 1.0d));
        this.V0.addUpdateListener(new mue(this, (byte) 1));
        this.V0.addListener(new ooe(this, (byte) 7));
        this.V0.start();
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        za zaVar = this.a;
        qce[] qceVarArr = this.C0;
        if (zaVar != null && this.z0 != d1) {
            this.z0 = d1;
            zaVar.I0();
            for (qce qceVar : qceVarArr) {
                if (qceVar != null) {
                    qceVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new jue(this, (byte) 16));
        }
        if (d1) {
            return;
        }
        for (qce qceVar2 : qceVarArr) {
            if (qceVar2 != null) {
                r1(qceVar2, z);
            }
        }
        xue xueVar = this.w0;
        if (xueVar != null) {
            xueVar.post(new jue(this, (byte) 8));
            this.w0.post(new jue(this, (byte) 9));
        }
    }

    public final void r0() {
        o3b o3bVar;
        if (this.I == null || (o3bVar = this.simpleActionBar) == null || !(o3bVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.I.getParent() != this.simpleActionBar) {
            an.F2(this.I);
            this.simpleActionBar.addView(this.I, hyg.c(56.0f, -1));
        }
        this.I.bringToFront();
        this.I.post(new jue(this, (byte) 16));
    }

    public final void s1(int i) {
        qce qceVar = this.C0[i];
        if (qceVar != null) {
            za zaVar = this.a;
            int paddingTop = (zaVar != null ? zaVar.getPaddingTop() : 0) + this.x0 + (i == 1 ? an.M(4.0f) : 0);
            za zaVar2 = this.a;
            int paddingBottom = (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + (i == 1 ? an.M(12.0f) : 0);
            if (qceVar.getPaddingTop() == paddingTop && qceVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = qceVar.canScrollVertically(-1);
            if (i == 1) {
                qceVar.setPadding(an.M(9.0f), paddingTop, an.M(9.0f), paddingBottom);
            } else {
                qceVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            qceVar.i3.g1(0, 0);
        }
    }

    public final FrameLayout t0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(an.M(16.0f), an.M(14.0f), an.M(16.0f), an.M(14.0f));
        int i = fqd.c6;
        f3a d0 = fqd.d0(getThemedColor(i), 2, -1);
        drd M = hrd.M(i);
        bqd resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        hrd.j(frameLayout, d0, null, M, resourceProvider);
        hrd.X(textView, fqd.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setGravity(19);
        frameLayout.addView(textView, hyg.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        hrd.s(imageView, fqd.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, hyg.e(-2, -2, 21));
        frameLayout.setOnClickListener(new ir3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        y4h.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, hyg.o(-1, -2));
        return frameLayout;
    }

    public final void t1() {
        xue xueVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (xueVar = this.w0) != null) {
                this.y0 = D0;
                xueVar.invalidate();
            }
            View view = B0() ? (View) this.w0.getParent() : null;
            boolean z = view != null && (this.u0 > 0.0f || this.v0 != null);
            this.q0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            o3b o3bVar = this.simpleActionBar;
            int height = o3bVar != null ? o3bVar.getHeight() : 0;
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
        wye wyeVar = this.r0;
        if (wyeVar == null || this.A0 == null || wyeVar.x == 0.0f) {
            return;
        }
        wyeVar.x = 0.0f;
        wyeVar.c.setVisibility(8);
        wyeVar.invalidate();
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
        kce kceVar;
        TL_wallet.walletStakingInfo d;
        d0f d0fVar;
        bf5 e = bf5.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (d0fVar = this.f0) != null) {
            d0fVar.a(e.d(), c.F(this.currentAccount).C(), e.j());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            bf5 e2 = bf5.e(this.currentAccount);
            TL_wallet.walletStakingInfo d2 = e2.d();
            long j = 0;
            long max = d2 == null ? 0L : Math.max(0L, d2.staked);
            long f = e2.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.c1 == null) {
                this.c1 = new SpannableString("G");
                ove oveVar = this.e;
                oveVar.getClass();
                lwe lweVar = new lwe(oveVar);
                this.G0 = lweVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(lweVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) nwe.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) oo6.M0(2131749175, null));
            rve rveVar = this.H0;
            if (rveVar == null) {
                rveVar = new rve();
                rveVar.a = -9577217;
                this.H0 = rveVar;
            }
            spannableStringBuilder.setSpan(rveVar, length, spannableStringBuilder.length(), 33);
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
            ove oveVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            oveVar2.k(max, j);
        }
        x1();
        if (e1 == this.g0 || (zaVar = this.a) == null || (kceVar = zaVar.j3) == null) {
            return;
        }
        kceVar.O(true);
    }

    public final void w1() {
        bf5 e;
        TL_wallet.walletStakingInfo d;
        jue jueVar = this.h0;
        an.r(jueVar);
        if (this.e0 == null || (d = (e = bf5.e(this.currentAccount)).d()) == null || d.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        gr2 gr2Var = new gr2(R.drawable.mini_gram_16, 0);
        gr2Var.d = false;
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
        spannableStringBuilder.setSpan(new yw4(fqd.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int o = e.o();
        this.e0.setText(o > 0 ? oo6.V(null, null, 2131742376, spannableStringBuilder, bf5.c(o)) : oo6.V(null, null, 2131742375, spannableStringBuilder));
        if (o > 0) {
            an.i3(jueVar, 1000L);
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
        lve lveVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        lveVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(F.j)) ? false : true, z2);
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
                pe5 pe5Var = (pe5) obj;
                if (!pe5Var.e) {
                    long j2 = pe5Var.c;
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
        long j3 = tfb.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.c0.setText(y0(2131742542, j3));
        }
        this.W.j(this.b0, z4, z2);
        TL_wallet.walletStakingInfo d = bf5.e(this.currentAccount).d();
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
        gr2 gr2Var = new gr2(R.drawable.mini_gram_16, 0);
        gr2Var.d = false;
        spannableStringBuilder.setSpan(gr2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new yw4(fqd.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return oo6.V(null, null, i, spannableStringBuilder);
    }

    public final qce z0() {
        if (B0()) {
            yt1 yt1Var = this.A0;
            View currentView = yt1Var == null ? null : yt1Var.getCurrentView();
            if (currentView instanceof qce) {
                return (qce) currentView;
            }
        }
        return null;
    }
}
