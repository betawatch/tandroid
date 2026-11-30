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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class otc extends ecc implements ap7 {
    public static Typeface Y0;
    public float A0;
    public float B0;
    public drb C0;
    public float D0;
    public View E;
    public d51 E0;
    public isb F;
    public d51 F0;
    public boolean G;
    public b G0;
    public u35 H0;
    public boolean I0;
    public View K0;
    public float L0;
    public float M0;
    public ValueAnimator N0;
    public doa P0;
    public q19 Q0;
    public int R0;
    public msc S;
    public zsc T;
    public FrameLayout U;
    public SpannableString U0;
    public TextView V;
    public boolean V0;
    public FrameLayout W;
    public boolean W0;
    public TextView X;
    public rl3 X0;
    public FrameLayout Y;
    public TextView Z;
    public s76 a0;
    public atc b0;
    public boolean c0;
    public FrameLayout d0;
    public ctc e;
    public FrameLayout e0;
    public atc f;
    public boolean g0;
    public int h;
    public llc h0;
    public FrameLayout i0;
    public hwc j0;
    public tvc k0;
    public float m0;
    public dtc n;
    public ValueAnimator n0;
    public msc o0;
    public int p0;
    public boolean q0;
    public int r;
    public boolean r0;
    public boolean s;
    public kr1 s0;
    public ktc t0;
    public LinearLayout v0;
    public hn w0;
    public hn x0;
    public FrameLayout y;
    public ytc y0;
    public ftc z0;
    public final pxa w = new pxa((Object) this, (byte) 14);
    public final qt3 x = new qt3(this, 3);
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
    public int f0 = 0;
    public String l0 = "";
    public final hcc[] u0 = new hcc[2];
    public final wrc J0 = new wrc(this, 0);
    public final wrc O0 = new wrc(this, 1);
    public final CharSequence[] S0 = new CharSequence[2];
    public final HashSet T0 = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [mlc, psc] */
    public static void H0(Context context, int i, TL_wallet.walletTransaction wallettransaction, bfc bfcVar, zec zecVar, byte[] bArr, yk1 yk1Var, kqb kqbVar) {
        TL_wallet.nftItem nftitem;
        um7[] um7VarArr;
        View[] viewArr;
        zec zecVar2;
        LinearLayout i0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                kxa kxaVar = new kxa(context, i, 0L, kqbVar, null);
                kxaVar.d3 = wallettransaction;
                fv7 c = fv7.c(wallettransaction);
                kxaVar.a2.setStatusPill(c != null ? c.e() : null);
                kxaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                kxaVar.show();
                return;
            }
        }
        um7[] um7VarArr2 = new um7[1];
        View[] viewArr2 = new View[1];
        b G = c.C(i).G();
        ArrayList arrayList = new ArrayList(G.c);
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (arrayList.get(i2) == wallettransaction || c.w0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                break;
            } else {
                i2++;
            }
        }
        if (bfcVar == null && yk1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? pscVar = new psc(context, kqbVar, arrayList, G, i, rect, viewArr);
            pscVar.setPosition(i2);
            um7VarArr = um7VarArr2;
            pscVar.setAdapter(new qsc(arrayList, context, kqbVar, rect, i, um7VarArr2));
            zecVar2 = zecVar;
            i0 = pscVar;
        } else {
            um7VarArr = um7VarArr2;
            viewArr = viewArr2;
            zecVar2 = zecVar;
            i0 = i0(context, i, wallettransaction, bfcVar, zecVar, bArr, yk1Var, kqbVar, um7VarArr, false);
        }
        um7[] um7VarArr3 = um7VarArr;
        rsc rscVar = new rsc(context, i0, kqbVar, i0, viewArr, context);
        um7VarArr3[0] = rscVar;
        if ((i0 instanceof mlc) && zecVar2 != null) {
            rscVar.n(new fmc(zecVar2, wallettransaction, (byte) 14));
        }
        um7VarArr3[0].w0(bfcVar != null);
        um7 um7Var = um7VarArr3[0];
        um7Var.T0 = false;
        um7Var.show();
    }

    public static void J0(Context context, kqb kqbVar) {
        nx0 h = ck9.h(1, kqbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(16.0f);
        int i = pqb.h5;
        Drawable b0 = pqb.b0(M, pqb.v0(i, kqbVar));
        jrb M2 = nrb.M(i);
        frameLayout.setBackground(b0);
        nrb.j(frameLayout, b0, M2, null, kqbVar);
        frameLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, que.c(-2.0f, -1));
        linearLayout.addView(new uuc(ep7.p2, context, false), que.t(ep7.p2, ep7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131742739, null));
        nrb.X(textView, pqb.j5, kqbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = km8.m(linearLayout, textView, que.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(sc6.M0(2131742738, null));
        int i2 = pqb.z6;
        nrb.X(m, i2, kqbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(m, que.t(-1, -2, 1, 0, 0, 0, 24));
        htc htcVar = new htc(context, kqbVar);
        htcVar.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        htcVar.a(R.drawable.wallet_learn_instant, sc6.M0(2131742642, null), sc6.M0(2131742641, null));
        linearLayout.addView(htcVar, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        htc htcVar2 = new htc(context, kqbVar);
        htcVar2.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        htcVar2.a(R.drawable.wallet_learn_fees, sc6.M0(2131742710, null), sc6.M0(2131742709, null));
        linearLayout.addView(htcVar2, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        htc htcVar3 = new htc(context, kqbVar);
        htcVar3.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        htcVar3.a(R.drawable.wallet_learn_verified, sc6.M0(2131742825, null), sc6.M0(2131742824, null));
        linearLayout.addView(htcVar3, que.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        d51 i3 = mqb.i(24, kqbVar, context, true);
        i3.setText(sc6.M0(2131742743, null));
        linearLayout.addView(i3, que.t(-1, 48, 1, 0, 0, 0, 0));
        g1f.b(i3, 0.02f, 1.1f);
        s76 s76Var = new s76(context, null);
        nrb.X(s76Var, i2, kqbVar);
        s76Var.setTextSize(1, 13.0f);
        s76Var.setGravity(17);
        s76Var.setText(T0(sc6.M0(2131742629, null), pqb.Xc, kqbVar, new zf1(context, (byte) 25)));
        linearLayout.addView(s76Var, que.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.O = frameLayout;
        nx0[] nx0VarArr = {h};
        nx0VarArr[0].r0(true);
        nx0VarArr[0].J();
        i3.setOnClickListener(new g5(nx0VarArr, (byte) 9));
        nx0VarArr[0].show();
    }

    public static void K0(int i, kqb kqbVar, Context context) {
        c C = c.C(i);
        if (C.M()) {
            String x = C.x();
            if (TextUtils.isEmpty(x)) {
                return;
            }
            L0(context, i, x, true, null, kqbVar);
        }
    }

    public static void L0(Context context, final int i, String str, final boolean z, final a88 a88Var, final kqb kqbVar) {
        final nx0 nx0Var = new nx0(1, kqbVar, context, false);
        nx0Var.s0(-12207881);
        nx0Var.K(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new ntc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, que.f(-2.0f, -1, 55, gl.M(12.0f), gl.M(30.0f), gl.M(12.0f), gl.M(12.0f) + gl.n));
        mtc mtcVar = new mtc(context, str);
        if (!z) {
            mtcVar.b.setText(sc6.M0(2131746219, null));
        }
        linearLayout.addView(mtcVar, que.r(ep7.K4, ep7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131742664, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(textView, que.t(-1, -2, 1, 24, 0, 24, 20));
        final d51 d51Var = new d51(null, context, true);
        d51Var.setRoundRadius(24);
        d51Var.setColor(-1);
        d51Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new fn2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) sc6.M0(2131742823, null));
        } else {
            fn2 fn2Var = new fn2(R.drawable.mini_gram_24, 0);
            fn2Var.c(gl.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) sc6.M0(2131742640, null));
        }
        d51Var.setText(spannableStringBuilder);
        linearLayout.addView(d51Var, que.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            d51Var.setVisibility(a88Var != null ? 0 : 8);
        }
        View k = me4.k(context, R.drawable.ic_close_white);
        k.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        k.setContentDescription(sc6.M0(2131751998, null));
        g1f.a(k);
        frameLayout.addView(k, que.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        nx0Var.O = frameLayout;
        nx0Var.x = true;
        nx0Var.v0 = false;
        nx0Var.w0 = false;
        nx0Var.K(-12207881);
        k.setOnClickListener(new qg(nx0Var, (byte) 7));
        mtcVar.f = new zu2(str, b);
        nx0Var.show();
        nx0Var.y0(-12207881);
        gl.p3(nx0Var, -12207881, false, null);
        gl.j3(nx0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && nx0Var.getWindow() != null) {
            nx0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        d51Var.setOnClickListener(new View.OnClickListener() { // from class: xrc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                nx0 nx0Var2 = nx0Var;
                if (!z2) {
                    nx0Var2.dismiss();
                    a88Var.run();
                    return;
                }
                d51 d51Var2 = d51Var;
                if (d51Var2.R) {
                    return;
                }
                d51Var2.setLoading(true);
                asc ascVar = new asc(d51Var2, nx0Var2, kqbVar, (byte) 0);
                int i2 = i;
                c C = c.C(i2);
                C.A0(new gsc(i2, (Object) ascVar, (Object) C, (byte) 0));
            }
        });
    }

    public static SpannableStringBuilder T0(String str, int i, kqb kqbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new jg1(i, kqbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void b1(hcc hccVar, boolean z) {
        boolean canScrollVertically = hccVar.canScrollVertically(-1);
        hccVar.g3.O(z);
        hccVar.c0();
        if (canScrollVertically) {
            return;
        }
        hccVar.f3.g1(0, 0);
    }

    public static Uri g1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (u0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static String h1(Uri uri) {
        if (!u0(uri.getHost())) {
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

    /* JADX WARN: Removed duplicated region for block: B:109:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x054c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout i0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, bfc bfcVar, zec zecVar, byte[] bArr, yk1 yk1Var, kqb kqbVar, um7[] um7VarArr, boolean z) {
        String x;
        String str;
        ssc sscVar;
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        float f;
        int i2;
        ImageView imageView3;
        xlb xlbVar;
        SpannableString[] spannableStringArr;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        tsc tscVar;
        int i3;
        vsc vscVar;
        final um7[] um7VarArr2;
        char c;
        Object w;
        int i4;
        final FrameLayout frameLayout;
        final kqb kqbVar2 = kqbVar;
        boolean z2 = bfcVar != null;
        final LinearLayout j = ck9.j(context, 1);
        FrameLayout frameLayout2 = new FrameLayout(context);
        j.addView(frameLayout2, que.o(-1, 56));
        int i5 = pqb.G6;
        pqb.v0(i5, kqbVar2);
        int i6 = pqb.i6;
        int v0 = pqb.v0(i6, kqbVar2);
        ImageView imageView4 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView4, i5, kqbVar2, mode);
        hf0 f0 = pqb.f0(v0, 1, -1);
        jrb M = nrb.M(i6);
        imageView4.setBackground(f0);
        nrb.j(imageView4, f0, null, M, kqbVar2);
        imageView4.setContentDescription(sc6.M0(2131751998, null));
        frameLayout2.addView(imageView4, que.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView5 = new ImageView(context);
        imageView5.setScaleType(scaleType);
        imageView5.setImageResource(R.drawable.ic_ab_other);
        nrb.s(imageView5, i5, kqbVar2, mode);
        hf0 f02 = pqb.f0(v0, 1, -1);
        jrb M2 = nrb.M(i6);
        imageView5.setBackground(f02);
        nrb.j(imageView5, f02, null, M2, kqbVar2);
        imageView5.setContentDescription(sc6.M0(2131754834, null));
        imageView5.setVisibility(bfcVar != null ? 8 : 0);
        frameLayout2.addView(imageView5, que.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, que.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        View uucVar = new uuc(ep7.E1, context, z);
        uucVar.setTag(uuc.class);
        linearLayout2.addView(uucVar, que.t(ep7.E1, ep7.E1, 1, 0, 0, 0, -8));
        ssc sscVar2 = new ssc(context);
        sscVar2.setSingleLine(true);
        sscVar2.setGravity(17);
        sscVar2.setIncludeFontPadding(false);
        sscVar2.setTextSize(1, 40.0f);
        sscVar2.setTypeface(gl.o());
        linearLayout2.addView(sscVar2, que.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i7 = pqb.z6;
        nrb.X(textView2, i7, kqbVar2);
        linearLayout2.addView(textView2, que.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setBackground(pqb.L(gl.M(76.0f), -7956054, -9534569));
            ImageView imageView6 = new ImageView(context);
            imageView6.setImageResource(R.drawable.wallet_transaction_key);
            imageView6.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout3.addView(imageView6, que.e(44, 44, 17));
            linearLayout2.addView(frameLayout3, que.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(sc6.M0(2131742723, null));
            me4.w(textView3, i5, kqbVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, que.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            de0 de0Var = new de0(context);
            de0Var.setRoundRadius(gl.M(12.0f));
            de0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            nrb.x(de0Var, mutate, i7, kqbVar2, mode);
            io5 c2 = yl2.c(nftitem, false);
            if (c2 != null) {
                de0Var.n(c2, "120_120", mutate, nftitem);
            } else {
                de0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(de0Var, que.r(ep7.E1, ep7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? sc6.M0(2131742819, null) : nftitem.name);
            me4.w(textView4, i5, kqbVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, que.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (bfcVar != null) {
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            fsa fsaVar = new fsa(kqbVar2, context, false);
                            fsaVar.r = false;
                            fsaVar.setTextSize(1, 15.0f);
                            nrb.X(fsaVar, i5, kqbVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i8 = 0;
                            for (int i9 = 25; i8 < i9; i9 = 25) {
                                sb.append("a");
                                i8++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            hpb hpbVar = new hpb();
                            hpbVar.a |= 256;
                            spannableString.setSpan(new ipb(hpbVar, 0), 0, spannableString.length(), 33);
                            fsaVar.setText(spannableString);
                            y47 y47Var = new y47(0, false, false, null);
                            y47Var.x = false;
                            y47Var.w = Integer.valueOf(pqb.v0(pqb.am, kqbVar2));
                            fsaVar.setBackground(y47Var);
                            fsaVar.setPadding(gl.M(19.0f), gl.M(6.0f), gl.M(15.0f), gl.M(11.0f));
                            linearLayout2.addView(fsaVar, que.t(-2, -2, 1, 32, 15, 32, 0));
                            g1f.a(fsaVar);
                            i2 = 1;
                            textView = textView2;
                            sscVar = sscVar2;
                            imageView = imageView4;
                            imageView2 = imageView5;
                            fsaVar.setOnClickListener(new u63(new boolean[]{false}, um7VarArr, kqbVar2, fsaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            xlb xlbVar2 = new xlb(context, kqbVar2);
                            j.addView(xlbVar2, que.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            byte b = 15;
                            if (bfcVar != null) {
                                FrameLayout frameLayout4 = new FrameLayout(context);
                                int M3 = gl.M(22.0f);
                                int M4 = gl.M(22.0f);
                                int i10 = pqb.a7;
                                ShapeDrawable c0 = pqb.c0(M3, M4, pqb.v0(i10, kqbVar2));
                                jrb M5 = nrb.M(i10);
                                frameLayout4.setBackground(c0);
                                nrb.j(frameLayout4, c0, M5, null, kqbVar2);
                                final fmc fmcVar = new fmc(textViewArr2, spannableStringArr2, b);
                                final Runnable[] runnableArr = new Runnable[1];
                                ImageView imageView7 = imageView;
                                final j84 j84Var = new j84(runnableArr, textViewArr2, i, kqbVar2, wallettransaction, strArr2, zArr2, bArr);
                                xlbVar = xlbVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                tsc tscVar2 = new tsc(context, kqbVar2);
                                tscVar2.setHint(sc6.M0(2131742682, null));
                                tscVar2.setText(strArr2[0]);
                                tscVar2.setPadding(gl.M(16.0f), gl.M(f), gl.M(64.0f), gl.M(12.0f));
                                int i11 = pqb.G6;
                                nrb.X(tscVar2, i11, kqbVar2);
                                jrb K = nrb.K(0.65f, i11);
                                spannableStringArr = spannableStringArr2;
                                nrb.n(tscVar2, 1, K.a, -1, 2, K.d, kqbVar);
                                tscVar2.setMaxLines(4);
                                frameLayout4.addView(tscVar2, que.d(-1, -2.0f, ep7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                tscVar2.addTextChangedListener(new usc(strArr2, fmcVar, runnableArr, j84Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    frameLayout = frameLayout4;
                                    kqbVar2 = kqbVar;
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    linearLayout = j;
                                    tscVar = tscVar2;
                                    imageView3 = imageView7;
                                } else {
                                    FrameLayout frameLayout5 = new FrameLayout(context);
                                    g1f.a(frameLayout5);
                                    final ImageView imageView8 = new ImageView(context);
                                    frameLayout5.addView(imageView8, que.c(-1.0f, -1));
                                    imageView8.setScaleType(ImageView.ScaleType.CENTER);
                                    nrb.s(imageView8, zArr2[0] ? pqb.Fi : pqb.z6, kqbVar, PorterDuff.Mode.SRC_IN);
                                    imageView8.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i12 = pqb.i6;
                                    strArr = strArr2;
                                    hf0 f03 = pqb.f0(pqb.v0(i12, kqbVar), 1, -1);
                                    jrb M6 = nrb.M(i12);
                                    imageView8.setBackground(f03);
                                    nrb.j(imageView8, f03, null, M6, kqbVar);
                                    final jh5[] jh5VarArr = new jh5[1];
                                    frameLayout = frameLayout4;
                                    kqbVar2 = kqbVar;
                                    tscVar = tscVar2;
                                    imageView3 = imageView7;
                                    zArr = zArr2;
                                    linearLayout = j;
                                    frameLayout5.setOnClickListener(new View.OnClickListener() { // from class: fsc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new r81(imageView8, new AtomicBoolean(), zArr3, kqbVar2, (byte) 1));
                                            duration.setInterpolator(t43.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            jh5[] jh5VarArr2 = jh5VarArr;
                                            jh5 jh5Var = jh5VarArr2[0];
                                            if (jh5Var != null) {
                                                jh5Var.f(true);
                                                jh5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout6 = (FrameLayout) linearLayout3.getParent();
                                                jh5 jh5Var2 = new jh5(context, 3);
                                                jh5VarArr2[0] = jh5Var2;
                                                jh5Var2.s();
                                                jh5Var2.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
                                                jh5Var2.u(sc6.M0(zArr3[0] ? 2131742670 : 2131742665, null));
                                                jh5Var2.setTranslationY(-(gl.M(44.0f) + (linearLayout3.getHeight() - frameLayout.getBottom())));
                                                jh5Var2.p(1.0f, -gl.M(26.0f));
                                                jh5Var2.r(20.0f);
                                                jh5Var2.t(gl.M(12.0f), gl.M(4.0f), pqb.p1(0.25f, -16777216));
                                                frameLayout6.addView(jh5Var2, que.e(-1, ep7.d3, 87));
                                                jh5Var2.w();
                                                jh5Var2.r0 = new tg(jh5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            fmcVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            j84 j84Var2 = j84Var;
                                            gl.r(j84Var2);
                                            gl.e3(j84Var2, 1000L);
                                        }
                                    });
                                    frameLayout.addView(frameLayout5, que.e(44, 44, 85));
                                }
                                linearLayout.addView(frameLayout, que.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                            } else {
                                imageView3 = imageView;
                                xlbVar = xlbVar2;
                                spannableStringArr = spannableStringArr2;
                                linearLayout = j;
                                strArr = strArr2;
                                zArr = zArr2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                tscVar = null;
                            }
                            d51 i13 = mqb.i(24, kqbVar2, context, true);
                            i13.setText(sc6.M0(2131747550, null));
                            linearLayout.addView(i13, que.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            ah5 ah5Var = new ah5(linearLayout, sscVar, kqbVar2, i, textView, um7VarArr, xlbVar, bfcVar, context, textViewArr, spannableStringArr);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new fmc(ah5Var, wallettransactionArr, (byte) 16));
                            ah5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                vscVar = null;
                            } else {
                                i3 = i;
                                vsc vscVar2 = new vsc(i3, wallettransactionArr, ah5Var);
                                if (wallettransaction2.preview) {
                                    c C = c.C(i3);
                                    String str2 = wallettransaction2.id;
                                    uu7 uu7Var = new uu7((Object) wallettransaction2, (Object) ah5Var, (Object) wallettransactionArr, (byte) 13);
                                    HashMap hashMap = C.N;
                                    b bVar = C.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i14 = 0;
                                        while (i14 < size) {
                                            Object obj = arrayList.get(i14);
                                            i14++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                uu7Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        uu7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        TL_wallet.getTransactionsByIDs gettransactionsbyids = new TL_wallet.getTransactionsByIDs();
                                        gettransactionsbyids.id.add(str2);
                                        ConnectionsManager.getInstance(C.a).sendRequestTyped(gettransactionsbyids, new hc((byte) 0), new p((Object) C, (Object) uu7Var, (Object) str2, (byte) 15));
                                    }
                                }
                                vscVar = vscVar2;
                            }
                            String[] strArr3 = strArr;
                            boolean[] zArr3 = zArr;
                            linearLayout3.addOnAttachStateChangeListener(new wsc(ah5Var, wallettransactionArr, vscVar, i3, zecVar, um7VarArr, strArr3, zArr3));
                            if (bfcVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                if (nftitem2 != null) {
                                    w = TextUtils.isEmpty(nftitem2.name) ? sc6.M0(2131742819, null) : wallettransaction2.nft.name;
                                    i4 = 1;
                                    c = 0;
                                } else {
                                    long abs = Math.abs(wallettransaction2.amount);
                                    c = 0;
                                    w = c.w(abs, false);
                                    i4 = 1;
                                }
                                Object[] objArr = new Object[i4];
                                objArr[c] = w;
                                i13.setText(sc6.V(null, null, 2131742644, objArr));
                                um7VarArr2 = um7VarArr;
                                i13.setOnClickListener(new y65(i13, tscVar, bfcVar, strArr3, zArr3, um7VarArr2, kqbVar, (byte) 2));
                            } else {
                                um7VarArr2 = um7VarArr;
                                if (yk1Var != null) {
                                    i13.setText(sc6.M0(2131742683, null));
                                    i13.setOnClickListener(new slb(yk1Var, um7VarArr2, (byte) 18));
                                } else {
                                    final byte b2 = 0;
                                    i13.setOnClickListener(new View.OnClickListener() { // from class: esc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b2;
                                            um7[] um7VarArr3 = um7VarArr2;
                                            switch (b3) {
                                                case 0:
                                                    um7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    um7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b3 = 1;
                            imageView3.setOnClickListener(new View.OnClickListener() { // from class: esc
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b32 = b3;
                                    um7[] um7VarArr3 = um7VarArr2;
                                    switch (b32) {
                                        case 0:
                                            um7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            um7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView9 = imageView2;
                            imageView9.setOnClickListener(new ae(um7VarArr2, kqbVar, imageView9, i, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        fsa fsaVar2 = new fsa(context);
                        fsaVar2.setTextSize(1, 15.0f);
                        nrb.X(fsaVar2, i5, kqbVar2);
                        f = 11.0f;
                        fsaVar2.setText(yv3.m(wallettransaction.comment, fsaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        fsaVar2.setTextIsSelectable(true);
                        y47 y47Var2 = new y47(0, false, false, null);
                        y47Var2.x = false;
                        y47Var2.w = Integer.valueOf(pqb.v0(pqb.am, kqbVar2));
                        fsaVar2.setBackground(y47Var2);
                        fsaVar2.setPadding(gl.M(19.0f), gl.M(9.0f), gl.M(15.0f), gl.M(8.0f));
                        linearLayout2.addView(fsaVar2, que.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    sscVar = sscVar2;
                    textView = textView2;
                    imageView = imageView4;
                    imageView2 = imageView5;
                } else {
                    sscVar = sscVar2;
                    textView = textView2;
                    imageView = imageView4;
                    imageView2 = imageView5;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                xlb xlbVar22 = new xlb(context, kqbVar2);
                j.addView(xlbVar22, que.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                byte b4 = 15;
                if (bfcVar != null) {
                }
                d51 i132 = mqb.i(24, kqbVar2, context, true);
                i132.setText(sc6.M0(2131747550, null));
                linearLayout.addView(i132, que.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                ah5 ah5Var2 = new ah5(linearLayout, sscVar, kqbVar2, i, textView, um7VarArr, xlbVar, bfcVar, context, textViewArr, spannableStringArr);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new fmc(ah5Var2, wallettransactionArr2, (byte) 16));
                ah5Var2.a(wallettransaction2);
                if (z2) {
                }
                String[] strArr32 = strArr;
                boolean[] zArr32 = zArr;
                linearLayout32.addOnAttachStateChangeListener(new wsc(ah5Var2, wallettransactionArr2, vscVar, i3, zecVar, um7VarArr, strArr32, zArr32));
                if (bfcVar != null) {
                }
                final byte b32 = 1;
                imageView3.setOnClickListener(new View.OnClickListener() { // from class: esc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b322 = b32;
                        um7[] um7VarArr3 = um7VarArr2;
                        switch (b322) {
                            case 0:
                                um7VarArr3[0].dismiss();
                                break;
                            default:
                                um7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView92 = imageView2;
                imageView92.setOnClickListener(new ae(um7VarArr2, kqbVar, imageView92, i, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            x = walletTransactionPeer.address;
        } else {
            x = c.C(i).x();
        }
        str = x;
        if (bfcVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        xlb xlbVar222 = new xlb(context, kqbVar2);
        j.addView(xlbVar222, que.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        byte b42 = 15;
        if (bfcVar != null) {
        }
        d51 i1322 = mqb.i(24, kqbVar2, context, true);
        i1322.setText(sc6.M0(2131747550, null));
        linearLayout.addView(i1322, que.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        ah5 ah5Var22 = new ah5(linearLayout, sscVar, kqbVar2, i, textView, um7VarArr, xlbVar, bfcVar, context, textViewArr, spannableStringArr);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new fmc(ah5Var22, wallettransactionArr22, (byte) 16));
        ah5Var22.a(wallettransaction2);
        if (z2) {
        }
        String[] strArr322 = strArr;
        boolean[] zArr322 = zArr;
        linearLayout322.addOnAttachStateChangeListener(new wsc(ah5Var22, wallettransactionArr22, vscVar, i3, zecVar, um7VarArr, strArr322, zArr322));
        if (bfcVar != null) {
        }
        final byte b322 = 1;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: esc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3222 = b322;
                um7[] um7VarArr3 = um7VarArr2;
                switch (b3222) {
                    case 0:
                        um7VarArr3[0].dismiss();
                        break;
                    default:
                        um7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView922 = imageView2;
        imageView922.setOnClickListener(new ae(um7VarArr2, kqbVar, imageView922, i, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
    }

    public static String l0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static CharSequence m0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return sc6.M0(2131742596, null);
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

    public static SpannableStringBuilder n0(int i, long j, kqb kqbVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        fn2 fn2Var = new fn2(R.drawable.wallet_gram_small, 2);
        fn2Var.d = false;
        fn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence q = c.C(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new fp4(pqb.z6, kqbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface q0(Context context) {
        Typeface typeface = Y0;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface o1 = gl.o1("fonts/rmono.ttf");
            Y0 = o1;
            return o1;
        }
        fk.e();
        Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
        Y0 = build;
        return build;
    }

    public static boolean u0(String str) {
        if (str != null) {
            return "t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str);
        }
        return false;
    }

    public static boolean w0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && u0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && h1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void A0() {
        K0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void B0() {
        c C = c.C(this.currentAccount);
        d51 d51Var = this.F0;
        if (d51Var.R) {
            return;
        }
        d51Var.setLoading(true);
        boolean z = false;
        C.A0(new da1((Object) C, (Object) new tw9(this, C, (byte) 20), z, z, (byte) 3));
    }

    public final void C0(String str, c cVar, gv5 gv5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        if (currencyrate == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        a8Var.setText(currencyrate.currency);
        a8Var.setSubtext(!TextUtils.isEmpty(currencyrate.translatedTitle) ? currencyrate.translatedTitle : currencyrate.title);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        a8Var.b.setPadding(0, 0, gl.M(equals ? 42.0f : 0.0f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new ix4(cVar, currencyrate, gv5Var, (byte) 27));
        linearLayout.addView(a8Var, que.o(ep7.d3, -2));
    }

    public final void D0(LinearLayout linearLayout, c cVar, gv5 gv5Var) {
        TL_wallet.currencyRate currencyrate;
        otc otcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                pl4 pl4Var = new pl4(getParentActivity(), getResourceProvider());
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(31);
                linearLayout2.addView(pl4Var, que.o(ep7.d3, -2));
            }
            return;
        }
        b53 b53Var = cVar2.h;
        b53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = b53Var.f();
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
            currencyrate2 = b53.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(b53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    b53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            b53.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            b53.a(linkedHashSet, ce7.s1(b53Var.a).l4.Z.f);
            b53.c(linkedHashSet, sc6.D0().y);
            b53.c(linkedHashSet, sc6.D0().z);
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
                C0(g, cVar2, gv5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            otcVar = this;
        } else {
            otcVar = this;
            linearLayout2.addView(new j8(getParentActivity(), otcVar.resourceProvider), que.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                otcVar.C0(g, cVar, gv5Var, linearLayout2, currencyrate8);
            }
            i5++;
            otcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void E0(String str) {
        Uri g1 = g1(str);
        String h1 = h1(g1);
        if (h1 != null) {
            int i = this.currentAccount;
            ce7.s1(i).a2().a(h1, null, new jq0(i, (Object) new zrc(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new h76((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(g1)) {
                return;
            }
            gl.d3(new wrc(this, (byte) 9));
        }
    }

    public final void F0() {
        b bVar;
        hcc hccVar = this.u0[0];
        if (hccVar == null || !hccVar.H || (bVar = this.G0) == null || bVar.k || bVar.h || hccVar.f3.M0() < hccVar.g3.E.size() - 3) {
            return;
        }
        this.G0.h();
    }

    public final CharSequence G0(int i) {
        hn hnVar;
        float f;
        CharSequence[] charSequenceArr = this.S0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                hnVar = this.w0;
                f = 100.0f;
            } else {
                hnVar = this.x0;
                f = 50.0f;
            }
            cc6 cc6Var = new cc6(gl.M(f), hnVar);
            cc6Var.a(pqb.p1(0.45f, -1), pqb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(cc6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void I0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            kxa kxaVar = new kxa(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            kxaVar.a3 = nftitem;
            if (this.k0 != null) {
                kxaVar.b3 = new xsc(this, tL_starGiftUnique, nftitem);
                kxaVar.c3 = new ysc(this, nftitem);
            }
            kxaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(kxaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        kqb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i = pqb.a7;
            int v0 = pqb.v0(i, resourceProvider);
            int i2 = pqb.G6;
            pqb.v0(i2, resourceProvider);
            nsc nscVar = new nsc(1, resourceProvider, parentActivity, false);
            nscVar.b0 = i;
            nscVar.s0(v0);
            nscVar.K(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(gl.M(12.0f), gl.M(28.0f), gl.M(12.0f), gl.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(gl.M(12.0f));
            de0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i3 = pqb.z6;
            nrb.x(de0Var, mutate, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
            io5 c = yl2.c(nftitem, false);
            if (c != null) {
                de0Var.n(c, "120_120", mutate, nftitem);
            } else {
                de0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(de0Var, que.r(ep7.E1, ep7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? sc6.M0(2131742819, null) : nftitem.name);
            me4.w(textView, i2, resourceProvider, 1, 17.0f);
            int i4 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, que.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            nrb.X(textView2, i3, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, que.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, que.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i5 = 0;
            while (i5 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i4);
                int M = gl.M(16.0f);
                int i6 = pqb.d6;
                int v02 = pqb.v0(i6, resourceProvider);
                int i7 = pqb.i6;
                int v03 = pqb.v0(i7, resourceProvider);
                hf0 i0 = pqb.i0(M, M, M, M, v02, v03, v03);
                jrb M2 = nrb.M(i6);
                jrb M3 = nrb.M(i7);
                linearLayout3.setBackground(i0);
                nrb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = sc6.M0(i5 == 0 ? 2131742604 : 2131742646, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i5 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i8 = pqb.G6;
                nrb.s(imageView, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, que.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                me4.w(textView3, i8, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, que.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, que.m(1.0f, 0, -1, i5 == 0 ? 0 : 4, i5 == 0 ? 4 : 0, 0));
                i5++;
                i4 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                xlb xlbVar = new xlb(parentActivity, resourceProvider);
                int M4 = gl.M(10.0f);
                int i9 = pqb.d6;
                ShapeDrawable b0 = pqb.b0(M4, pqb.v0(i9, resourceProvider));
                jrb M5 = nrb.M(i9);
                xlbVar.setBackground(b0);
                nrb.j(xlbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i10);
                    i10++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    xlbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(xlbVar, que.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            d51 d51Var = new d51(resourceProvider, parentActivity, true);
            d51Var.setRoundRadius(24);
            d51Var.setText(sc6.M0(2131742705, null));
            linearLayout.addView(d51Var, que.o(-1, 48));
            nscVar.O = scrollView;
            nscVar.T0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new slb(nscVar, nftitem, (byte) 17));
            linearLayout2.getChildAt(1).setOnClickListener(new ava(parentActivity, (byte) 24));
            d51Var.setOnClickListener(new ava(nscVar, (byte) 25));
            nscVar.show();
            nscVar.K(v0);
            gl.p3(nscVar, v0, false, null);
        }
    }

    public final void M0() {
        if (getParentActivity() == null || this.Q0 != null || this.P0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.Q0 = q19.k(this, this.P0, new rb((byte) 14), new zrc(this, (byte) 3), new wrc(this, (byte) 7));
        }
    }

    public final void N0(boolean z) {
        this.g0 = z;
        if (!z) {
            this.f0 = 0;
        }
        if (this.s0 == null || this.i0 == null) {
            return;
        }
        if (!z) {
            this.j0.b(false);
            this.s0.setPosition(0);
        }
        e1();
        ValueAnimator valueAnimator = this.n0;
        if (valueAnimator != null) {
            this.n0 = null;
            valueAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        boolean z2 = this.o0.isAttachedToWindow() && this.o0.isLaidOut();
        if (z) {
            this.s0.m(false);
        }
        if (!z2 || this.m0 == f) {
            O0(f);
            this.s0.m(false);
        } else {
            this.i0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.m0, f);
            this.n0 = ofFloat;
            ofFloat.setDuration(250L);
            this.n0.setInterpolator(t43.h);
            this.n0.addUpdateListener(new yrc(this, (byte) 0));
            this.n0.addListener(new t7(this, f, (byte) 8));
            this.n0.start();
        }
        if (this.a == null || this.r0 == P0()) {
            return;
        }
        a1(false);
    }

    public final void O0(float f) {
        this.m0 = f;
        this.i0.setAlpha(f);
        d1();
        int round = Math.round(gl.M(46.0f) * f);
        if (this.p0 != round) {
            this.p0 = round;
            c1(0);
            c1(1);
        }
    }

    public final boolean P0() {
        b bVar;
        if (this.g0 || (bVar = this.G0) == null || !bVar.c.isEmpty()) {
            return false;
        }
        b bVar2 = this.G0;
        return !bVar2.k && bVar2.h;
    }

    public final void Q0(long j) {
        if (this.a != null) {
            hwc hwcVar = this.j0;
            if (hwcVar != null) {
                hwcVar.a();
            }
            if (this.M0 <= 0.0f && s0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.F0();
                if (top < 0) {
                    this.a.z0(0, top, t43.h);
                    return;
                }
                return;
            }
            this.a.F0();
            g0(true);
            wrc wrcVar = this.O0;
            gl.r(wrcVar);
            if (j > 0) {
                gl.e3(wrcVar, j + 260);
            }
        }
    }

    public final void R0() {
        this.I0 = false;
        hwc hwcVar = this.j0;
        if (hwcVar != null) {
            hwcVar.b(false);
        }
        this.f0 = 0;
        kr1 kr1Var = this.s0;
        if (kr1Var != null) {
            kr1Var.setPosition(0);
        }
    }

    public final void S0() {
        this.s = false;
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            ctcVar.setAdditionalTilt(0.0f);
        }
    }

    public final void U0() {
        c C = c.C(this.currentAccount);
        f1();
        this.F0.setEnabled(C.M() && C.e());
        if (!C.M()) {
            this.w0.setText(G0(0));
            this.x0.setText(G0(1));
            return;
        }
        long z = C.z();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.U0 == null) {
            this.U0 = new SpannableString("G");
            ctc ctcVar = this.e;
            ctcVar.getClass();
            ytc ytcVar = new ytc(ctcVar);
            this.y0 = ytcVar;
            SpannableString spannableString = this.U0;
            spannableString.setSpan(ytcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.U0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) auc.e(z));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) sc6.M0(2131749279, null));
        ftc ftcVar = this.z0;
        if (ftcVar == null) {
            ftcVar = new ftc();
            ftcVar.a = -9577217;
            this.z0 = ftcVar;
        }
        spannableStringBuilder.setSpan(ftcVar, length, spannableStringBuilder.length(), 33);
        this.w0.setText(spannableStringBuilder);
        CharSequence q = c.C(this.currentAccount).q(z, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        hn hnVar = this.x0;
        if (isEmpty) {
            hnVar.setText(G0(1));
        } else {
            hnVar.setText(q);
        }
        X0(this.A0);
        u35 u35Var = this.H0;
        if (u35Var != null && !u35Var.h && !u35Var.i && u35Var.m == null) {
            u35Var.e();
        }
        String x = C.x();
        if (TextUtils.isEmpty(x)) {
            return;
        }
        this.e.setCardNumber(l0(x.toUpperCase()));
    }

    public final void V0() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.H;
        if (rect.isEmpty() || !this.E.isAttachedToWindow()) {
            return;
        }
        ctc ctcVar = this.e;
        isb isbVar = this.F;
        Matrix matrix = this.I;
        if (ctcVar.g(isbVar, matrix)) {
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
            isb isbVar2 = this.F;
            int[] iArr = this.P;
            isbVar2.getLocationInWindow(iArr);
            View view = this.E;
            int[] iArr2 = this.O;
            view.getLocationInWindow(iArr2);
            this.e.i(this.A0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float v = dp1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float S1 = gl.S1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.A0);
                float[] fArr3 = this.N;
                fArr3[i5] = S1;
                int i6 = i5 + 1;
                fArr3[i6] = gl.S1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.A0);
            }
            Matrix matrix2 = this.K;
            boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
            Matrix matrix3 = this.J;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.F.invalidate();
            }
            ctc ctcVar2 = this.e;
            Matrix matrix4 = ctcVar2.c;
            Matrix matrix5 = ctcVar2.e;
            Matrix matrix6 = ctcVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!ctcVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    ctcVar2.n = true;
                    ctcVar2.O.invalidate();
                }
            }
            float S12 = gl.S1(1.0f, 1.0952381f, this.A0);
            this.x0.setPivotX(0.0f);
            this.x0.setPivotY(0.0f);
            this.x0.setScaleX(S12);
            this.x0.setScaleY(S12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void W0() {
        isb isbVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.v0 == null || this.E == null || (isbVar = this.F) == null || this.simpleActionBar == null) {
            return;
        }
        isbVar.bringToFront();
        View m = this.a.f3.m(this.h);
        float i = m == null ? this.a.f3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.B0 = i;
        float f2 = this.M0;
        boolean z = f2 > 0.0f || this.L0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.L0) * i;
        }
        this.A0 = i;
        Z0();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + gl.M(24.0f)) * this.A0 : 0.0f;
        float S1 = gl.S1(1.0f, 0.8f, this.A0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(S1);
        this.e.setScaleY(S1);
        this.e.setAlpha(1.0f - Utilities.l(gl.y1(i, 0.75f, 1.0f)));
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
            boolean z2 = this.M0 == 0.0f ? r16 : false;
            float f3 = this.L0;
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
            float M = (gl.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M = uv6.d(0.9f - f4, this.e.getHeight(), 2.0f, M);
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
                    gl.r(this.O0);
                    ValueAnimator valueAnimator = this.N0;
                    if (valueAnimator != null) {
                        this.N0 = null;
                        valueAnimator.cancel();
                    }
                    this.L0 = 0.0f;
                    this.M0 = 0.0f;
                    W0();
                    return;
                }
                width = gl.S1(width, width2, l);
                M = gl.S1(M, y, l);
                f4 = gl.S1(f4, 1.0f, l);
                f3 = gl.S1(f3, 1.0f, l);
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
        if (this.G != z3 && (linearLayout = this.v0) != null) {
            Rect rect = this.H;
            if (z3) {
                if (linearLayout.getWidth() != 0 && this.v0.getHeight() != 0) {
                    rect.set(this.v0.getLeft(), this.v0.getTop(), this.v0.getRight(), this.v0.getBottom());
                }
            }
            this.e.setOnFrontContentPresented(null);
            gl.C2(this.v0);
            this.G = z3;
            if (z3) {
                this.F.addView(this.v0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.v0.layout(0, 0, rect.width(), rect.height());
                V0();
            } else {
                ctc ctcVar = this.e;
                ctcVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = ctcVar.N;
                gl.C2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                xtc xtcVar = ctcVar.P;
                xtcVar.setScaleX(1.0f);
                xtcVar.setScaleY(1.0f);
                ctcVar.F.addView(linearLayout2, ctcVar.Q);
                this.v0.layout(rect.left, rect.top, rect.right, rect.bottom);
                this.e.getClass();
                V0();
            }
            this.F.invalidate();
        }
        X0(i);
        if (this.G) {
            V0();
        }
        float f5 = 1.0f - i;
        this.simpleActionBar.setTitlesAlpha(f5);
        if (this.simpleActionBar.getTitleTextView() != null) {
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-gl.M(8.0f)));
        }
    }

    @Override // ecc
    public final void X(ArrayList arrayList, ccc cccVar) {
        c C = c.C(this.currentAccount);
        f1();
        arrayList.add(tac.m(this.S));
        this.h = arrayList.size();
        atc atcVar = this.f;
        tac tacVar = new tac(-4);
        tacVar.c = atcVar;
        tacVar.A = -1;
        tacVar.e = true;
        arrayList.add(tacVar);
        arrayList.add(tac.m(this.C0));
        boolean P0 = P0();
        this.r0 = P0;
        if (P0) {
            String M0 = sc6.M0(2131742642, null);
            String M02 = sc6.M0(2131742641, null);
            int i = gtc.b;
            tac K = tac.K(gtc.class);
            K.k = R.drawable.wallet_learn_instant;
            K.m = M0;
            K.n = M02;
            arrayList.add(K);
            String M03 = sc6.M0(2131742710, null);
            String M04 = sc6.M0(2131742709, null);
            tac K2 = tac.K(gtc.class);
            K2.k = R.drawable.wallet_learn_fees;
            K2.m = M03;
            K2.n = M04;
            arrayList.add(K2);
            String M05 = sc6.M0(2131742825, null);
            String M06 = sc6.M0(2131742824, null);
            tac K3 = tac.K(gtc.class);
            K3.k = R.drawable.wallet_learn_verified;
            K3.m = M05;
            K3.n = M06;
            arrayList.add(K3);
            arrayList.add(tac.m(this.b0));
        } else if (this.o0 != null) {
            if (this.V0 && !this.W0 && C.z() > 500000000) {
                arrayList.add(tac.k(this.d0));
            }
            msc mscVar = this.o0;
            tac tacVar2 = new tac(-3);
            tacVar2.c = mscVar;
            tacVar2.A = 0;
            tacVar2.z = 1;
            arrayList.add(tacVar2);
        }
        s76 s76Var = this.a0;
        if (s76Var != null) {
            this.c0 = false;
            s76Var.animate().cancel();
            this.a0.setAlpha(0.0f);
            this.a0.setVisibility(4);
        }
    }

    public final void X0(float f) {
        int themedColor = getThemedColor(pqb.G6);
        this.w0.setTextColor(gl.c2(f, -1, themedColor));
        hn hnVar = this.x0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = en2.f(fArr[8], ivc.p(-7868417, 0, fArr), ivc.p(-7868417, 3, fArr));
        }
        hnVar.setTextColor(gl.c2(f, i, en2.o(themedColor, ep7.Y1)));
        ytc ytcVar = this.y0;
        if (ytcVar != null) {
            ytcVar.y = gl.c2(f, -1, getThemedColor(pqb.Fi));
        }
        ftc ftcVar = this.z0;
        if (ftcVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = en2.f(fArr2[8], ivc.p(-9577217, 0, fArr2), ivc.p(-9577217, 3, fArr2));
            }
            ftcVar.a = en2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.w0.invalidate();
    }

    @Override // ecc
    public final CharSequence Y() {
        return sc6.M0(2131742626, null);
    }

    public final void Y0(float[] fArr) {
        float f;
        if (this.E0 == null || this.F0 == null) {
            return;
        }
        float f2 = ivc.j(getThemedColor(pqb.a7))[0];
        boolean z = f2 < 0.6f;
        int themedColor = getThemedColor(pqb.Fi);
        float f3 = 0.0f;
        if (fArr != null && fArr.length >= 18) {
            int[] iArr = new int[2];
            for (int i = 0; i < 2; i++) {
                int i2 = i << 2;
                float f4 = fArr[i2 + 10];
                iArr[i] = f4 < 0.0f ? themedColor : ivc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
            }
            themedColor = en2.f(fArr[8], iArr[0], iArr[1]);
        }
        if (z) {
            f3 = f2 + 0.25f;
            f = 1.0f;
        } else {
            f = f2 - 0.2f;
        }
        float[] j = ivc.j(themedColor);
        float f5 = j[0];
        if (f5 < f3 || f5 > f) {
            themedColor = (themedColor & (-16777216)) | (ivc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
        }
        if (themedColor != this.R0) {
            this.R0 = themedColor;
            int themedColor2 = en2.h(themedColor) <= 0.550000011920929d ? getThemedColor(pqb.Ji) : -16777216;
            d51[] d51VarArr = {this.E0, this.F0};
            for (int i3 = 0; i3 < 2; i3++) {
                d51 d51Var = d51VarArr[i3];
                d51Var.setColor(themedColor);
                d51Var.setTextColor(themedColor2);
            }
        }
    }

    @Override // ecc
    public final void Z(tac tacVar, View view) {
        u35 u35Var;
        Object obj = tacVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            I0((TL_wallet.nftItem) obj);
            return;
        }
        if (tacVar.d == -10001 && (u35Var = this.H0) != null) {
            u35Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            H0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) tacVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void Z0() {
        va vaVar = this.a;
        if (vaVar == null || this.e == null) {
            return;
        }
        float b = vaVar.E2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.A0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.A0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.A0, 0.33000001311302185d)));
    }

    @Override // ecc
    public final boolean a0(tac tacVar, View view) {
        tvc tvcVar;
        if (!(view instanceof hvc) || (tvcVar = this.k0) == null) {
            return false;
        }
        tvcVar.T((hvc) view);
        return true;
    }

    public final void a1(boolean z) {
        boolean P0 = P0();
        va vaVar = this.a;
        hcc[] hccVarArr = this.u0;
        if (vaVar != null && this.r0 != P0) {
            this.r0 = P0;
            vaVar.F0();
            for (hcc hccVar : hccVarArr) {
                if (hccVar != null) {
                    hccVar.F0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new wrc(this, (byte) 6));
        }
        if (P0) {
            return;
        }
        for (hcc hccVar2 : hccVarArr) {
            if (hccVar2 != null) {
                b1(hccVar2, z);
            }
        }
        msc mscVar = this.o0;
        if (mscVar != null) {
            mscVar.post(new wrc(this, (byte) 2));
            this.o0.post(new wrc(this, (byte) 3));
        }
    }

    public final void c1(int i) {
        hcc hccVar = this.u0[i];
        if (hccVar != null) {
            va vaVar = this.a;
            int paddingTop = (vaVar != null ? vaVar.getPaddingTop() : 0) + this.p0 + (i == 1 ? gl.M(4.0f) : 0);
            va vaVar2 = this.a;
            int paddingBottom = (vaVar2 != null ? vaVar2.getPaddingBottom() : 0) + (i == 1 ? gl.M(12.0f) : 0);
            if (hccVar.getPaddingTop() == paddingTop && hccVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = hccVar.canScrollVertically(-1);
            if (i == 1) {
                hccVar.setPadding(gl.M(9.0f), paddingTop, gl.M(9.0f), paddingBottom);
            } else {
                hccVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            hccVar.f3.g1(0, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        tvc tvcVar = this.k0;
        return (tvcVar == null || !tvcVar.q0) && super.canBeginSlide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ecc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.n0;
        if (valueAnimator != null) {
            this.n0 = null;
            valueAnimator.cancel();
        }
        S0();
        ktc ktcVar = this.t0;
        if (ktcVar != null) {
            ktcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.o0 = null;
        this.s0 = null;
        hcc[] hccVarArr = this.u0;
        final byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        hccVarArr[0] = null;
        byte b2 = 1;
        hccVarArr[1] = null;
        u35 u35Var = this.H0;
        boolean z = (u35Var == null || u35Var.a.isEmpty()) ? false : true;
        this.g0 = z;
        if (!z) {
            this.f0 = 0;
        } else if (this.I0) {
            this.f0 = 1;
        }
        tvc tvcVar = this.k0;
        if (tvcVar != null) {
            tvcVar.p();
        }
        this.k0 = null;
        View createView = super.createView(context);
        wd6 wd6Var = new wd6(this, context);
        wd6Var.addView(createView, que.c(-1.0f, -1));
        this.fragmentView = wd6Var;
        nrb.h(pqb.a7, getResourceProvider(), wd6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        coa v = this.simpleActionBar.v();
        final byte b3 = 2;
        doa a = v.a(2, R.drawable.scan_qr);
        this.P0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: urc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                otc otcVar = this.b;
                switch (b4) {
                    case 0:
                        otcVar.M0();
                        break;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        break;
                    case 2:
                        otcVar.z0();
                        break;
                    case 3:
                        otcVar.A0();
                        break;
                    default:
                        otcVar.B0();
                        break;
                }
            }
        });
        doa a2 = v.a(1, R.drawable.ic_ab_other);
        byte b4 = 26;
        a2.setOnClickListener(new ix4(this, context, a2, b4));
        msc mscVar = new msc(this, context, b2);
        this.S = mscVar;
        mscVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(4.0f));
        zsc zscVar = new zsc(this, context);
        this.T = zscVar;
        zscVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new wrc(this, (byte) 8));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(sc6.M0(2131742585, null));
        this.U = j0(this.V, new wrc(this, (byte) 10));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = j0(textView2, new wrc(this, (byte) 11));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = j0(textView3, new wrc(this, (byte) 12));
        this.S.addView(this.T, que.c(-2.0f, -1));
        s76 s76Var = new s76(context, null);
        this.a0 = s76Var;
        this.c0 = false;
        s76Var.setAlpha(0.0f);
        s76 s76Var2 = this.a0;
        int i = pqb.z6;
        nrb.X(s76Var2, i, this.resourceProvider);
        this.a0.setTextSize(1, 13.0f);
        this.a0.setGravity(17);
        this.a0.setText(T0(sc6.M0(2131742629, null), pqb.Xc, this.resourceProvider, new zf1(context, b4)));
        final byte b5 = 4;
        this.a0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.a0, que.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        atc atcVar = new atc(this, context, objArr4 == true ? 1 : 0);
        this.b0 = atcVar;
        atcVar.setImportantForAccessibility(2);
        this.d0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e0 = frameLayout;
        int i2 = pqb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = pqb.i6;
        hf0 Z = pqb.Z(themedColor, pqb.v(themedColor2, getThemedColor(i3)), 16, 16);
        jrb M = nrb.M(i2);
        jrb p = nrb.p(i2, i3);
        kqb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        nrb.j(frameLayout, Z, M, p, resourceProvider);
        this.d0.addView(this.e0, que.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = gl.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new btc());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.e0.addView(imageView, que.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView4 = new TextView(context);
        nrb.X(textView4, pqb.q7, this.resourceProvider);
        ks2.r(16.0f, 1, 2131742667, textView4, null);
        this.e0.addView(textView4, que.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: urc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                otc otcVar = this.b;
                switch (b42) {
                    case 0:
                        otcVar.M0();
                        break;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        break;
                    case 2:
                        otcVar.z0();
                        break;
                    case 3:
                        otcVar.A0();
                        break;
                    default:
                        otcVar.B0();
                        break;
                }
            }
        });
        g1f.b(this.e0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, que.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, que.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        isb isbVar = new isb(this, context);
        this.F = isbVar;
        isbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        ctc ctcVar = new ctc(this, context);
        this.e = ctcVar;
        ctcVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: urc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                otc otcVar = this.b;
                switch (b42) {
                    case 0:
                        otcVar.M0();
                        break;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        break;
                    case 2:
                        otcVar.z0();
                        break;
                    case 3:
                        otcVar.A0();
                        break;
                    default:
                        otcVar.B0();
                        break;
                }
            }
        });
        this.a.E2.b.add(this.x);
        atc atcVar2 = new atc(this, context, (byte) 1);
        this.f = atcVar2;
        atcVar2.setImportantForAccessibility(2);
        dtc dtcVar = new dtc(this, context);
        this.n = dtcVar;
        dtcVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, que.c(-2.0f, -1));
        wd6Var.addView(this.n, que.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.v0 = this.e.getBalanceLayout();
        this.w0 = this.e.getBalanceView();
        this.x0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(cec.r(getUserConfig().f()).toUpperCase());
        this.D0 = 0.0f;
        drb drbVar = new drb((byte) 24, context, this);
        this.C0 = drbVar;
        drbVar.setOrientation(0);
        this.C0.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        d51Var.setRoundRadius(24);
        this.E0 = d51Var;
        d51Var.setText(sc6.M0(2131742847, null));
        this.C0.addView(this.E0, que.m(1.0f, 0, 48, 0, 4, 0));
        final byte b7 = 3;
        this.E0.setOnClickListener(new View.OnClickListener(this) { // from class: urc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b7;
                otc otcVar = this.b;
                switch (b42) {
                    case 0:
                        otcVar.M0();
                        break;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        break;
                    case 2:
                        otcVar.z0();
                        break;
                    case 3:
                        otcVar.A0();
                        break;
                    default:
                        otcVar.B0();
                        break;
                }
            }
        });
        d51 d51Var2 = new d51(this.resourceProvider, context, true);
        d51Var2.setRoundRadius(24);
        this.F0 = d51Var2;
        d51Var2.setText(sc6.M0(2131742645, null));
        this.F0.setEnabled(c.C(this.currentAccount).e());
        this.F0.setOnClickListener(new View.OnClickListener(this) { // from class: urc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                otc otcVar = this.b;
                switch (b42) {
                    case 0:
                        otcVar.M0();
                        break;
                    case 1:
                        otcVar.presentFragment(new gac(6, null));
                        break;
                    case 2:
                        otcVar.z0();
                        break;
                    case 3:
                        otcVar.A0();
                        break;
                    default:
                        otcVar.B0();
                        break;
                }
            }
        });
        this.C0.addView(this.F0, que.m(1.0f, 0, 48, 4, 0, 0));
        Y0(this.e.getStickerStyle());
        this.G0 = c.C(this.currentAccount).G();
        this.a.setDescendantFocusability(131072);
        tvc tvcVar2 = new tvc(this, this.e, new z9b(this, wd6Var, objArr3 == true ? 1 : 0, (byte) 7), null);
        this.k0 = tvcVar2;
        wd6Var.addView(tvcVar2, que.c(-1.0f, -1));
        this.l0 = "";
        this.o0 = new msc(this, context, objArr2 == true ? 1 : 0);
        kr1 kr1Var = new kr1(this, context, this.resourceProvider, (byte) 10);
        this.s0 = kr1Var;
        kr1Var.setAllowDisallowInterceptTouch(false);
        this.s0.setAdapter(new bn0((byte) 11, context, this));
        this.glassEngine.c(this.s0);
        llc l = this.s0.l(-2, true);
        this.h0 = l;
        l.h(i, pqb.G6, i, i3, i2);
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        ol0 l2 = awd.l(this.resourceProvider);
        llc llcVar = this.h0;
        jl0 c = baseSimpleGlass.c.c(llcVar, null, false);
        c.q(l2);
        c.s(gl.M(20.0f));
        llcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.i0 = frameLayout3;
        frameLayout3.setTranslationZ(gl.M(20.0f));
        this.i0.setClipChildren(false);
        this.i0.setClipToPadding(false);
        hwc hwcVar = new hwc(context, this.h0, this.resourceProvider, new zrc(this, objArr == true ? 1 : 0), new zrc(this, (byte) 1), new zrc(this, b3));
        this.j0 = hwcVar;
        hwcVar.setClipChildren(false);
        hwc hwcVar2 = this.j0;
        jl0 c2 = baseSimpleGlass.c.c(hwcVar2, null, false);
        c2.q(l2);
        c2.s(gl.M(20.0f));
        hwcVar2.y = c2;
        hwcVar2.invalidate();
        this.i0.addView(this.j0, que.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.s0.setPosition(this.f0);
        e1();
        this.o0.addView(this.s0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.i0;
        tvc tvcVar3 = this.k0;
        viewGroup.addView(frameLayout4, tvcVar3 != null ? viewGroup.indexOfChild(tvcVar3) : viewGroup.getChildCount(), que.e(-1, 40, 48));
        N0(this.g0);
        u35 u35Var2 = this.H0;
        if (u35Var2 != null) {
            this.k0.a0(u35Var2);
        }
        this.a.j(new v6b(this, (byte) 10));
        ccc cccVar = this.a.g3;
        cccVar.r = false;
        cccVar.O(false);
        ktc ktcVar2 = new ktc(this);
        this.t0 = ktcVar2;
        ktcVar2.b(this.a);
        U0();
        this.G0.h();
        this.simpleActionBar.post(new wrc(this, (byte) 5));
        this.a.post(new wrc(this, (byte) 6));
        return this.fragmentView;
    }

    public final void d1() {
        msc mscVar;
        if (this.i0 != null) {
            boolean t0 = t0();
            if (this.q0 != t0 && (mscVar = this.o0) != null) {
                this.q0 = t0;
                mscVar.invalidate();
            }
            View view = r0() ? (View) this.o0.getParent() : null;
            boolean z = view != null && (this.m0 > 0.0f || this.n0 != null);
            this.i0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            vna vnaVar = this.simpleActionBar;
            int height = vnaVar != null ? vnaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + gl.M(2.0f);
                this.i0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + gl.M(2.0f);
                float M = (gl.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.m0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (M * f)));
            }
            k0(this.S);
            k0(this.C0);
            k0(this.d0);
            View view3 = this.K0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.K0.getLayoutParams().height = height;
            this.K0.requestLayout();
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        ccc cccVar;
        if (i2 == this.currentAccount) {
            if (i == ep7.d4 && this.w0 != null) {
                U0();
                Iterator it = this.T0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == ep7.A3) {
                f1();
                return;
            }
            byte b = 0;
            if (i == ep7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.V0 = true;
                        this.W0 = ((TL_account.Password) obj).has_password;
                        va vaVar2 = this.a;
                        if (vaVar2 == null || (cccVar = vaVar2.g3) == null) {
                            return;
                        }
                        cccVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc(b), new bbb(this, (byte) 10));
                return;
            }
            if (i != ep7.e4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.G0;
            if (obj2 != bVar || (vaVar = this.a) == null || vaVar.g3 == null) {
                return;
            }
            if (bVar.b.isEmpty()) {
                b bVar2 = this.G0;
                if (!bVar2.h) {
                    bVar2.h();
                }
            }
            a1(true);
        }
    }

    public final void e1() {
        hwc hwcVar = this.j0;
        if (hwcVar == null || this.s0 == null || hwcVar.x == 0.0f) {
            return;
        }
        hwcVar.x = 0.0f;
        hwcVar.c.setVisibility(8);
        hwcVar.invalidate();
    }

    public final void f1() {
        if (this.T == null) {
            return;
        }
        c C = c.C(this.currentAccount);
        boolean z = this.T.isAttachedToWindow() && this.T.isLaidOut();
        zsc zscVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = C.i;
        zscVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(C.j)) ? false : true, z);
        long j = 0;
        if (!TextUtils.isEmpty(C.x())) {
            ArrayList arrayList = C.J;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y35 y35Var = (y35) obj;
                if (!y35Var.e) {
                    long j3 = y35Var.c;
                    if (j3 >= 0) {
                        j2 += j3;
                    }
                }
            }
            j = j2;
        }
        boolean z2 = j > 500000000;
        if (z2) {
            this.X.setText(o0(2131742704, j));
        }
        this.T.j(this.W, z2, z);
        long j4 = wza.v(this.currentAccount, true).m().amount;
        boolean z3 = j4 > 500000000;
        if (z3) {
            this.Z.setText(o0(2131742742, j4));
        }
        this.T.j(this.Y, z3, z);
    }

    public final void g0(boolean z) {
        gl.r(this.O0);
        float f = z ? 1.0f : 0.0f;
        if (this.M0 == f) {
            return;
        }
        this.M0 = f;
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        W0();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L0, f);
        this.N0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.N0.setInterpolator(z ? new t43(0.05d, 0.7d, 0.1d, 1.0d) : new t43(0.4d, 0.0d, 0.2d, 1.0d));
        this.N0.addUpdateListener(new yrc(this, (byte) 1));
        this.N0.addListener(new epb(this, (byte) 25));
        this.N0.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        vna vnaVar;
        if (this.F == null || (vnaVar = this.simpleActionBar) == null || !(vnaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.F.getParent() != this.simpleActionBar) {
            gl.C2(this.F);
            this.simpleActionBar.addView(this.F, que.c(56.0f, -1));
        }
        this.F.bringToFront();
        this.F.post(new wrc(this, (byte) 6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final FrameLayout j0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(16.0f), gl.M(14.0f), gl.M(16.0f), gl.M(14.0f));
        int i = pqb.i6;
        hf0 f0 = pqb.f0(getThemedColor(i), 2, -1);
        jrb M = nrb.M(i);
        kqb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        nrb.j(frameLayout, f0, null, M, resourceProvider);
        nrb.X(textView, pqb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(19);
        frameLayout.addView(textView, que.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        nrb.s(imageView, pqb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, que.e(-2, -2, 21));
        frameLayout.setOnClickListener(new ol3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        g1f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, que.o(-1, -2));
        return frameLayout;
    }

    public final void k0(ViewGroup viewGroup) {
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

    public final CharSequence o0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        fn2 fn2Var = new fn2(R.drawable.mini_gram_16, 0);
        fn2Var.d = false;
        spannableStringBuilder.setSpan(fn2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new fp4(pqb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return sc6.V(null, null, i, spannableStringBuilder);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        q19 q19Var = this.Q0;
        if (q19Var != null) {
            if (z) {
                q19Var.e();
            }
            return false;
        }
        hwc hwcVar = this.j0;
        if (hwcVar == null || !hwcVar.E) {
            return super.onBackPressed(z);
        }
        if (z) {
            hwcVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        ktc ktcVar = this.t0;
        if (ktcVar != null) {
            ktcVar.c();
        }
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.F0();
        }
        hcc p0 = p0();
        if (p0 != null) {
            p0.F0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (qtc.k0.compareAndSet(false, true)) {
            qtc.l0.postRunnable(new zf1(context, (byte) 27));
        }
        getNotificationCenter().b(this, ep7.d4);
        getNotificationCenter().b(this, ep7.A3);
        getNotificationCenter().b(this, ep7.e4);
        getNotificationCenter().b(this, ep7.q0);
        c C = c.C(this.currentAccount);
        u35 A = C.A();
        this.H0 = A;
        wrc wrcVar = this.J0;
        ArrayList arrayList = A.d;
        if (!arrayList.contains(wrcVar)) {
            arrayList.add(wrcVar);
        }
        rl3 rl3Var = this.X0;
        if (rl3Var != null) {
            rl3Var.run();
        }
        int i = C.F;
        C.F = i + 1;
        HashSet hashSet = C.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            C.a0();
        }
        this.X0 = new rl3((Object) C, i, (byte) 12);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc(b), new bbb(this, (byte) 10));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        q19 q19Var = this.Q0;
        if (q19Var != null) {
            q19Var.g();
            gl.C2(this.Q0);
            this.Q0 = null;
        }
        gl.r(this.O0);
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        tvc tvcVar = this.k0;
        if (tvcVar != null) {
            tvcVar.p();
        }
        ctc ctcVar = this.e;
        if (ctcVar != null) {
            ctcVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.n0;
        if (valueAnimator2 != null) {
            this.n0 = null;
            valueAnimator2.cancel();
        }
        u35 u35Var = this.H0;
        if (u35Var != null) {
            u35Var.d.remove(this.J0);
        }
        S0();
        ktc ktcVar = this.t0;
        if (ktcVar != null) {
            ktcVar.b(null);
        }
        getNotificationCenter().n(this, ep7.d4);
        getNotificationCenter().n(this, ep7.A3);
        getNotificationCenter().n(this, ep7.e4);
        getNotificationCenter().n(this, ep7.q0);
        gl.C2(this.F);
        b bVar = this.G0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        rl3 rl3Var = this.X0;
        if (rl3Var != null) {
            rl3Var.run();
            this.X0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.o0 != null) {
            c1(0);
            c1(1);
            this.o0.requestLayout();
        }
        s76 s76Var = this.a0;
        if (s76Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s76Var.getLayoutParams();
            layoutParams.bottomMargin = gl.M(24.0f) + i4;
            this.a0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        q19 q19Var = this.Q0;
        if (q19Var != null) {
            q19Var.g();
            gl.C2(this.Q0);
            this.Q0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            M0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = gl.T2(sc6.M0(2131746222, null));
        alertDialog$Builder.j(sc6.M0(2131747019, null), new vrc(this));
        alertDialog$Builder.g(sc6.M0(2131751729, null), null);
        int i2 = pqb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, pqb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.post(new wrc(this, (byte) 5));
        }
        c.C(this.currentAccount).J();
        if (this.H0 != null && c.C(this.currentAccount).M()) {
            this.H0.d();
        }
        U0();
        if (this.a != null) {
            a1(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.w0 != null && this.x0 != null && this.e != null) {
                X0(this.A0);
            }
            ctc ctcVar = this.e;
            if (ctcVar != null && this.E0 != null && this.F0 != null) {
                Y0(ctcVar.getStickerStyle());
            }
            s76 s76Var = this.a0;
            if (s76Var != null) {
                s76Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            zsc zscVar = this.T;
            if (zscVar != null) {
                zscVar.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null && vnaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.K0 = view2;
            view2.setOutlineProvider(null);
            this.K0.setTranslationZ(gl.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.i0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.i0));
            }
            frameLayout.addView(this.K0, indexOfChild, que.e(-1, 0, 48));
            this.K0.setBackground(getBaseSimpleGlass().a(this.K0));
            this.simpleActionBar.setBackground(null);
        }
        vna vnaVar2 = this.simpleActionBar;
        if (vnaVar2 != null) {
            vnaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(gl.M(20.0f));
        }
        getBaseSimpleGlass().o = new mr0(this, (byte) 12);
    }

    public final hcc p0() {
        if (r0()) {
            kr1 kr1Var = this.s0;
            View currentView = kr1Var == null ? null : kr1Var.getCurrentView();
            if (currentView instanceof hcc) {
                return (hcc) currentView;
            }
        }
        return null;
    }

    public final boolean r0() {
        msc mscVar;
        if (this.r0 || (mscVar = this.o0) == null || !mscVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.o0.getParent();
        va vaVar = this.a;
        return parent == vaVar.f3.m(vaVar.g3.E.size() - 1);
    }

    public final boolean s0() {
        View m;
        va vaVar = this.a;
        return vaVar != null && (m = vaVar.f3.m(this.h)) != null && this.B0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean t0() {
        msc mscVar = this.o0;
        return mscVar != null && this.a != null && (mscVar.getParent() instanceof View) && ((View) this.o0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x0(Context context, doa doaVar, View view) {
        c C = c.C(this.currentAccount);
        final gv5 L = gv5.L(this, view);
        L.d0(0.0f, -gl.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        gv5 M = L.M();
        M.b(R.drawable.ic_ab_back, sc6.M0(2131742835, null), new xn1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        csc cscVar = new csc(this, linearLayout, C, L, (byte) 0);
        M.r(scrollView, que.o(-1, ep7.U5));
        L.b(R.drawable.wallet_globe, sc6.M0(2131742791, null), new nvb((Object) cscVar, (Object) L, (Object) M, (byte) 23), false);
        a8 B = L.B();
        b53 b53Var = C.h;
        String i = b53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131748525, null));
            spannableStringBuilder.setSpan(new cc6(gl.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final csc cscVar2 = new csc(C, new boolean[]{b53Var.f() != null}, B, cscVar);
        this.T0.add(cscVar2);
        cscVar.run();
        L.b(R.drawable.wallet_lock, sc6.M0(2131747376, null), new Runnable(this) { // from class: dsc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                gv5 gv5Var = L;
                otc otcVar = this.b;
                otcVar.getClass();
                switch (b3) {
                    case 0:
                        gv5Var.v();
                        otcVar.presentFragment(PasscodeActivity.l0());
                        break;
                    case 1:
                        gv5Var.v();
                        otcVar.presentFragment(new cwc());
                        break;
                    case 2:
                        gv5Var.v();
                        otcVar.presentFragment(new rxc());
                        break;
                    default:
                        gv5Var.v();
                        otc.J0(otcVar.getParentActivity(), otcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, sc6.M0(2131742722, null), new Runnable(this) { // from class: dsc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                gv5 gv5Var = L;
                otc otcVar = this.b;
                otcVar.getClass();
                switch (b3) {
                    case 0:
                        gv5Var.v();
                        otcVar.presentFragment(PasscodeActivity.l0());
                        break;
                    case 1:
                        gv5Var.v();
                        otcVar.presentFragment(new cwc());
                        break;
                    case 2:
                        gv5Var.v();
                        otcVar.presentFragment(new rxc());
                        break;
                    default:
                        gv5Var.v();
                        otc.J0(otcVar.getParentActivity(), otcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        boolean z = !C.g.d.isEmpty();
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, sc6.M0(2131742799, null), new Runnable(this) { // from class: dsc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                gv5 gv5Var = L;
                otc otcVar = this.b;
                otcVar.getClass();
                switch (b32) {
                    case 0:
                        gv5Var.v();
                        otcVar.presentFragment(PasscodeActivity.l0());
                        break;
                    case 1:
                        gv5Var.v();
                        otcVar.presentFragment(new cwc());
                        break;
                    case 2:
                        gv5Var.v();
                        otcVar.presentFragment(new rxc());
                        break;
                    default:
                        gv5Var.v();
                        otc.J0(otcVar.getParentActivity(), otcVar.getResourceProvider());
                        break;
                }
            }
        }, z);
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, sc6.M0(2131742583, null), new Runnable(this) { // from class: dsc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                gv5 gv5Var = L;
                otc otcVar = this.b;
                otcVar.getClass();
                switch (b32) {
                    case 0:
                        gv5Var.v();
                        otcVar.presentFragment(PasscodeActivity.l0());
                        break;
                    case 1:
                        gv5Var.v();
                        otcVar.presentFragment(new cwc());
                        break;
                    case 2:
                        gv5Var.v();
                        otcVar.presentFragment(new rxc());
                        break;
                    default:
                        gv5Var.v();
                        otc.J0(otcVar.getParentActivity(), otcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        foa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(gl.M(20.0f));
            ViewGroup viewGroup = L.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                vna vnaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                foa menuOverlay = vnaVar.getMenuOverlay();
                if (menuOverlay != null && doaVar.getParent() == vnaVar.d) {
                    menuOverlay.e(vnaVar, doaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new cx0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: bsc
                        public final /* synthetic */ otc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            csc cscVar3 = cscVar2;
                            otc otcVar = this.b;
                            switch (b5) {
                                case 0:
                                    otcVar.T0.remove(cscVar3);
                                    break;
                                default:
                                    otcVar.T0.remove(cscVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: bsc
            public final /* synthetic */ otc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                csc cscVar3 = cscVar2;
                otc otcVar = this.b;
                switch (b5) {
                    case 0:
                        otcVar.T0.remove(cscVar3);
                        break;
                    default:
                        otcVar.T0.remove(cscVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void y0() {
        n01.u(getParentActivity(), c.C(this.currentAccount).j);
    }

    public final void z0() {
        K0(this.currentAccount, getResourceProvider(), getParentActivity());
    }
}
