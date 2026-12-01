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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class cwc extends qec implements jr7 {
    public static Typeface d1;
    public LinearLayout A0;
    public hn B0;
    public hn C0;
    public mwc D0;
    public View E;
    public tvc E0;
    public vub F;
    public float F0;
    public boolean G;
    public float G0;
    public qtb H0;
    public float I0;
    public o51 J0;
    public o51 K0;
    public b L0;
    public n55 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public zuc S;
    public ValueAnimator S0;
    public nvc T;
    public FrameLayout U;
    public rqa U0;
    public TextView V;
    public a49 V0;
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
    public e0d c0;
    public lm3 c1;
    public boolean d0;
    public qvc e;
    public ovc f;
    public t96 f0;
    public ovc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public wnc m0;
    public rvc n;
    public FrameLayout n0;
    public wyc o0;
    public hyc p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public zuc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public vr1 x0;
    public FrameLayout y;
    public yvc y0;
    public final zoa w = new zoa((Object) this, (byte) 17);
    public final pu3 x = new pu3(this, 3);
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
    public final juc e0 = new juc(this, 5);
    public int k0 = 0;
    public String q0 = "";
    public final tec[] z0 = new tec[2];
    public final juc O0 = new juc(this, 6);
    public final juc T0 = new juc(this, 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [cvc, xnc] */
    public static void K0(Context context, int i, TL_wallet.walletTransaction wallettransaction, nhc nhcVar, lhc lhcVar, byte[] bArr, kl1 kl1Var, ysb ysbVar) {
        TL_wallet.nftItem nftitem;
        wo7[] wo7VarArr;
        View[] viewArr;
        lhc lhcVar2;
        LinearLayout j0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                wza wzaVar = new wza(context, i, 0L, ysbVar, null);
                wzaVar.Z2 = wallettransaction;
                qx7 c = qx7.c(wallettransaction);
                wzaVar.W1.setStatusPill(c != null ? c.e() : null);
                wzaVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                wzaVar.show();
                return;
            }
        }
        wo7[] wo7VarArr2 = new wo7[1];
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
        if (nhcVar == null && kl1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? cvcVar = new cvc(context, ysbVar, arrayList, H, i, rect, viewArr);
            cvcVar.setPosition(i2);
            wo7VarArr = wo7VarArr2;
            cvcVar.setAdapter(new dvc(arrayList, context, ysbVar, rect, i, wo7VarArr2));
            lhcVar2 = lhcVar;
            j0 = cvcVar;
        } else {
            wo7VarArr = wo7VarArr2;
            viewArr = viewArr2;
            lhcVar2 = lhcVar;
            j0 = j0(context, i, wallettransaction, nhcVar, lhcVar, bArr, kl1Var, ysbVar, wo7VarArr, false);
        }
        wo7[] wo7VarArr3 = wo7VarArr;
        evc evcVar = new evc(context, j0, ysbVar, j0, viewArr, context);
        wo7VarArr3[0] = evcVar;
        if ((j0 instanceof xnc) && lhcVar2 != null) {
            evcVar.n(new roc(lhcVar2, wallettransaction, (byte) 15));
        }
        wo7VarArr3[0].r0(nhcVar != null);
        wo7 wo7Var = wo7VarArr3[0];
        wo7Var.R0 = false;
        wo7Var.show();
    }

    public static void M0(Context context, ysb ysbVar) {
        yx0 h = mm9.h(1, ysbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(16.0f);
        int i = ctb.h5;
        Drawable b0 = ctb.b0(M, ctb.v0(i, ysbVar));
        wtb M2 = aub.M(i);
        frameLayout.setBackground(b0);
        aub.j(frameLayout, b0, M2, null, ysbVar);
        frameLayout.setPadding(gl.M(36.0f), 0, gl.M(36.0f), gl.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, uxe.c(-2.0f, -1));
        linearLayout.addView(new ixc(nr7.p2, context, false), uxe.t(nr7.p2, nr7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131742739, null));
        aub.X(textView, ctb.j5, ysbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(gl.o1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = yo8.m(linearLayout, textView, uxe.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(ve6.M0(2131742738, null));
        int i2 = ctb.z6;
        aub.X(m, i2, ysbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(m, uxe.t(-1, -2, 1, 0, 0, 0, 24));
        vvc vvcVar = new vvc(context, ysbVar);
        vvcVar.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        vvcVar.a(R.drawable.wallet_learn_instant, ve6.M0(2131742642, null), ve6.M0(2131742641, null));
        linearLayout.addView(vvcVar, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        vvc vvcVar2 = new vvc(context, ysbVar);
        vvcVar2.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        vvcVar2.a(R.drawable.wallet_learn_fees, ve6.M0(2131742710, null), ve6.M0(2131742709, null));
        linearLayout.addView(vvcVar2, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        vvc vvcVar3 = new vvc(context, ysbVar);
        vvcVar3.setPadding(gl.M(0.0f), gl.M(8.0f), gl.M(0.0f), gl.M(8.0f));
        vvcVar3.a(R.drawable.wallet_learn_verified, ve6.M0(2131742825, null), ve6.M0(2131742824, null));
        linearLayout.addView(vvcVar3, uxe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        o51 i3 = nsb.i(24, ysbVar, context, true);
        i3.setText(ve6.M0(2131742743, null));
        linearLayout.addView(i3, uxe.t(-1, 48, 1, 0, 0, 0, 0));
        f4f.b(i3, 0.02f, 1.1f);
        t96 t96Var = new t96(context, null);
        aub.X(t96Var, i2, ysbVar);
        t96Var.setTextSize(1, 13.0f);
        t96Var.setGravity(17);
        t96Var.setText(X0(ve6.M0(2131742570, null), ctb.Xc, ysbVar, new lg1(context, (byte) 26)));
        linearLayout.addView(t96Var, uxe.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        yx0[] yx0VarArr = {h};
        yx0VarArr[0].n0(true);
        yx0VarArr[0].G();
        i3.setOnClickListener(new g5(yx0VarArr, (byte) 9));
        yx0VarArr[0].show();
    }

    public static void N0(int i, ysb ysbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            O0(context, i, y, true, null, ysbVar);
        }
    }

    public static void O0(Context context, final int i, String str, final boolean z, final pa8 pa8Var, final ysb ysbVar) {
        final yx0 yx0Var = new yx0(1, ysbVar, context, false);
        yx0Var.o0(-12207881);
        yx0Var.H(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new bwc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, uxe.f(-2.0f, -1, 55, gl.M(12.0f), gl.M(30.0f), gl.M(12.0f), gl.M(12.0f) + gl.n));
        awc awcVar = new awc(context, str);
        if (!z) {
            awcVar.b.setText(ve6.M0(2131746219, null));
        }
        linearLayout.addView(awcVar, uxe.r(nr7.K4, nr7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(ve6.M0(2131742664, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(gl.M(1.0f), 1.0f);
        linearLayout.addView(textView, uxe.t(-1, -2, 1, 24, 0, 24, 20));
        final o51 o51Var = new o51(null, context, true);
        o51Var.setRoundRadius(24);
        o51Var.setColor(-1);
        o51Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new zn2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ve6.M0(2131742823, null));
        } else {
            zn2 zn2Var = new zn2(R.drawable.mini_gram_24, 0);
            zn2Var.c(gl.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) ve6.M0(2131742640, null));
        }
        o51Var.setText(spannableStringBuilder);
        linearLayout.addView(o51Var, uxe.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            o51Var.setVisibility(pa8Var != null ? 0 : 8);
        }
        View k = of4.k(context, R.drawable.ic_close_white);
        k.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        k.setContentDescription(ve6.M0(2131751998, null));
        f4f.a(k);
        frameLayout.addView(k, uxe.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        yx0Var.N = frameLayout;
        yx0Var.w = true;
        yx0Var.t0 = false;
        yx0Var.u0 = false;
        yx0Var.H(-12207881);
        k.setOnClickListener(new qg(yx0Var, (byte) 7));
        awcVar.f = new uv2(str, b);
        yx0Var.show();
        yx0Var.t0(-12207881);
        gl.p3(yx0Var, -12207881, false, null);
        gl.j3(yx0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && yx0Var.getWindow() != null) {
            yx0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        o51Var.setOnClickListener(new View.OnClickListener() { // from class: luc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                yx0 yx0Var2 = yx0Var;
                if (!z2) {
                    yx0Var2.dismiss();
                    pa8Var.run();
                    return;
                }
                o51 o51Var2 = o51Var;
                if (o51Var2.R) {
                    return;
                }
                o51Var2.setLoading(true);
                ruc rucVar = new ruc(o51Var2, yx0Var2, ysbVar, (byte) 0);
                int i2 = i;
                c D = c.D(i2);
                D.D0(new uuc(i2, (Object) rucVar, (Object) D, (byte) 0));
            }
        });
    }

    public static SpannableStringBuilder X0(String str, int i, ysb ysbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new vg1(i, ysbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void f1(tec tecVar, boolean z) {
        boolean canScrollVertically = tecVar.canScrollVertically(-1);
        tecVar.g3.O(z);
        tecVar.c0();
        if (canScrollVertically) {
            return;
        }
        tecVar.f3.g1(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0542  */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout j0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, nhc nhcVar, lhc lhcVar, byte[] bArr, kl1 kl1Var, ysb ysbVar, wo7[] wo7VarArr, boolean z) {
        String y;
        String str;
        fvc fvcVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        kob kobVar;
        SpannableString[] spannableStringArr;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        ImageView imageView2;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        gvc gvcVar;
        int i3;
        ivc ivcVar;
        final wo7[] wo7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        float f2;
        final ysb ysbVar2 = ysbVar;
        boolean z2 = nhcVar != null;
        final ?? i4 = mm9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        i4.addView(frameLayout, uxe.o(-1, 56));
        int i5 = ctb.G6;
        ctb.v0(i5, ysbVar2);
        int i6 = ctb.i6;
        int v0 = ctb.v0(i6, ysbVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView3, i5, ysbVar2, mode);
        rf0 f0 = ctb.f0(v0, 1, -1);
        wtb M = aub.M(i6);
        imageView3.setBackground(f0);
        aub.j(imageView3, f0, null, M, ysbVar2);
        imageView3.setContentDescription(ve6.M0(2131751998, null));
        frameLayout.addView(imageView3, uxe.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        aub.s(imageView4, i5, ysbVar2, mode);
        rf0 f02 = ctb.f0(v0, 1, -1);
        wtb M2 = aub.M(i6);
        imageView4.setBackground(f02);
        aub.j(imageView4, f02, null, M2, ysbVar2);
        imageView4.setContentDescription(ve6.M0(2131754834, null));
        imageView4.setVisibility(nhcVar != null ? 8 : 0);
        frameLayout.addView(imageView4, uxe.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        i4.addView(linearLayout2, uxe.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        ixc ixcVar = new ixc(nr7.E1, context, z);
        ixcVar.setTag(ixc.class);
        linearLayout2.addView(ixcVar, uxe.t(nr7.E1, nr7.E1, 1, 0, 0, 0, -8));
        fvc fvcVar2 = new fvc(context);
        fvcVar2.setSingleLine(true);
        fvcVar2.setGravity(17);
        fvcVar2.setIncludeFontPadding(false);
        fvcVar2.setTextSize(1, 40.0f);
        fvcVar2.setTypeface(gl.o());
        linearLayout2.addView(fvcVar2, uxe.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i7 = ctb.z6;
        aub.X(textView2, i7, ysbVar2);
        linearLayout2.addView(textView2, uxe.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(ctb.L(gl.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, uxe.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, uxe.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(ve6.M0(2131742723, null));
            of4.x(textView3, i5, ysbVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, uxe.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            ne0 ne0Var = new ne0(context);
            ne0Var.setRoundRadius(gl.M(12.0f));
            ne0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            aub.x(ne0Var, mutate, i7, ysbVar2, mode);
            jq5 c = sm2.c(nftitem, false);
            if (c != null) {
                ne0Var.n(c, "120_120", mutate, nftitem);
            } else {
                ne0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(ne0Var, uxe.r(nr7.E1, nr7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? ve6.M0(2131742819, null) : nftitem.name);
            of4.x(textView4, i5, ysbVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, uxe.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (nhcVar != null) {
                    float f3 = 15.0f;
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            rua ruaVar = new rua(ysbVar2, context, false);
                            ruaVar.r = false;
                            ruaVar.setTextSize(1, 15.0f);
                            aub.X(ruaVar, i5, ysbVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i8 = 0;
                            while (true) {
                                f2 = f3;
                                if (i8 >= 25) {
                                    break;
                                }
                                sb.append("a");
                                i8++;
                                f3 = f2;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            urb urbVar = new urb();
                            urbVar.a |= 256;
                            spannableString.setSpan(new vrb(urbVar, 0), 0, spannableString.length(), 33);
                            ruaVar.setText(spannableString);
                            z67 z67Var = new z67(0, false, false, null);
                            z67Var.x = false;
                            z67Var.w = Integer.valueOf(ctb.v0(ctb.am, ysbVar2));
                            ruaVar.setBackground(z67Var);
                            ruaVar.setPadding(gl.M(19.0f), gl.M(6.0f), gl.M(f2), gl.M(11.0f));
                            linearLayout2.addView(ruaVar, uxe.t(-2, -2, 1, 32, 15, 32, 0));
                            f4f.a(ruaVar);
                            i2 = 1;
                            fvcVar = fvcVar2;
                            textView = textView2;
                            imageView = imageView4;
                            ysbVar2 = ysbVar;
                            ruaVar.setOnClickListener(new r73(new boolean[]{false}, wo7VarArr, ysbVar, ruaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            kob kobVar2 = new kob(context, ysbVar2);
                            i4.addView(kobVar2, uxe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (nhcVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = gl.M(22.0f);
                                int M4 = gl.M(22.0f);
                                int i9 = ctb.a7;
                                ShapeDrawable c0 = ctb.c0(M3, M4, ctb.v0(i9, ysbVar2));
                                wtb M5 = aub.M(i9);
                                frameLayout3.setBackground(c0);
                                aub.j(frameLayout3, c0, M5, null, ysbVar2);
                                final roc rocVar = new roc(textViewArr2, spannableStringArr2, (byte) 16);
                                final Runnable[] runnableArr = new Runnable[1];
                                imageView2 = imageView3;
                                final h94 h94Var = new h94(runnableArr, textViewArr2, i, ysbVar, wallettransaction, strArr2, zArr2, bArr);
                                kobVar = kobVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                gvc gvcVar2 = new gvc(context, ysbVar);
                                gvcVar2.setHint(ve6.M0(2131742682, null));
                                gvcVar2.setText(strArr2[0]);
                                gvcVar2.setPadding(gl.M(16.0f), gl.M(f), gl.M(64.0f), gl.M(12.0f));
                                int i10 = ctb.G6;
                                aub.X(gvcVar2, i10, ysbVar);
                                wtb K = aub.K(0.65f, i10);
                                spannableStringArr = spannableStringArr2;
                                aub.n(gvcVar2, 1, K.a, -1, 2, K.d, ysbVar);
                                ysbVar2 = ysbVar;
                                gvcVar2.setMaxLines(4);
                                frameLayout3.addView(gvcVar2, uxe.d(-1, -2.0f, nr7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                gvcVar2.addTextChangedListener(new hvc(strArr2, rocVar, runnableArr, h94Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = i4;
                                    gvcVar = gvcVar2;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    f4f.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, uxe.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    aub.s(imageView6, zArr2[0] ? ctb.Fi : ctb.z6, ysbVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = ctb.i6;
                                    strArr = strArr2;
                                    rf0 f03 = ctb.f0(ctb.v0(i11, ysbVar2), 1, -1);
                                    wtb M6 = aub.M(i11);
                                    imageView6.setBackground(f03);
                                    aub.j(imageView6, f03, null, M6, ysbVar2);
                                    final lj5[] lj5VarArr = new lj5[1];
                                    gvcVar = gvcVar2;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: tuc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new d91(imageView6, new AtomicBoolean(), zArr3, ysbVar2, (byte) 1));
                                            duration.setInterpolator(q53.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            lj5[] lj5VarArr2 = lj5VarArr;
                                            lj5 lj5Var = lj5VarArr2[0];
                                            if (lj5Var != null) {
                                                lj5Var.f(true);
                                                lj5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = i4;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                lj5 lj5Var2 = new lj5(context, 3);
                                                lj5VarArr2[0] = lj5Var2;
                                                lj5Var2.s();
                                                lj5Var2.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
                                                lj5Var2.u(ve6.M0(zArr3[0] ? 2131742670 : 2131742665, null));
                                                lj5Var2.setTranslationY(-(gl.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                lj5Var2.p(1.0f, -gl.M(26.0f));
                                                lj5Var2.r(20.0f);
                                                lj5Var2.t(gl.M(12.0f), gl.M(4.0f), ctb.p1(0.25f, -16777216));
                                                frameLayout5.addView(lj5Var2, uxe.e(-1, nr7.d3, 87));
                                                lj5Var2.w();
                                                lj5Var2.r0 = new tg(lj5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            rocVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            h94 h94Var2 = h94Var;
                                            gl.r(h94Var2);
                                            gl.e3(h94Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = i4;
                                    viewGroup = frameLayout3;
                                    ysbVar2 = ysbVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, uxe.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, uxe.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                kobVar = kobVar2;
                                spannableStringArr = spannableStringArr2;
                                linearLayout = i4;
                                strArr = strArr2;
                                zArr = zArr2;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                gvcVar = null;
                            }
                            o51 i12 = nsb.i(24, ysbVar2, context, true);
                            i12.setText(ve6.M0(2131747550, null));
                            linearLayout.addView(i12, uxe.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            cj5 cj5Var = new cj5(linearLayout, fvcVar, textView, wo7VarArr, ysbVar2, i, kobVar, nhcVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new roc(cj5Var, wallettransactionArr, (byte) 17));
                            cj5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                ivcVar = null;
                            } else {
                                i3 = i;
                                ivc ivcVar2 = new ivc(i3, wallettransactionArr, cj5Var);
                                if (wallettransaction2.preview) {
                                    c D = c.D(i3);
                                    String str2 = wallettransaction2.id;
                                    lq7 lq7Var = new lq7((Object) wallettransaction2, (Object) cj5Var, (Object) wallettransactionArr, (byte) 14);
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
                                                lq7Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        lq7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        TL_wallet.getTransactionsByIDs gettransactionsbyids = new TL_wallet.getTransactionsByIDs();
                                        gettransactionsbyids.id.add(str2);
                                        ConnectionsManager.getInstance(D.a).sendRequestTyped(gettransactionsbyids, new hc(b), new p((Object) D, (Object) lq7Var, (Object) str2, (byte) 15));
                                    }
                                }
                                ivcVar = ivcVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new jvc(cj5Var, wallettransactionArr, ivcVar, i3, lhcVar, wo7VarArr, strArr3, zArr3));
                            if (nhcVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                i12.setText(ve6.V(null, null, 2131742644, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? ve6.M0(2131742819, null) : wallettransaction2.nft.name : c.w(Math.abs(wallettransaction2.amount), false)));
                                wo7VarArr2 = wo7VarArr;
                                i12.setOnClickListener(new z85(i12, gvcVar, nhcVar, strArr3, zArr3, wo7VarArr2, ysbVar, (byte) 2));
                            } else {
                                wo7VarArr2 = wo7VarArr;
                                if (kl1Var != null) {
                                    i12.setText(ve6.M0(2131742683, null));
                                    i12.setOnClickListener(new gnb(kl1Var, wo7VarArr2, (byte) 19));
                                } else {
                                    i12.setOnClickListener(new View.OnClickListener() { // from class: suc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b2 = b;
                                            wo7[] wo7VarArr3 = wo7VarArr2;
                                            switch (b2) {
                                                case 0:
                                                    wo7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    wo7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b2 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: suc
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b22 = b2;
                                    wo7[] wo7VarArr3 = wo7VarArr2;
                                    switch (b22) {
                                        case 0:
                                            wo7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            wo7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new ae(wo7VarArr2, ysbVar, imageView7, i, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        rua ruaVar2 = new rua(context);
                        ruaVar2.setTextSize(1, 15.0f);
                        aub.X(ruaVar2, i5, ysbVar2);
                        f = 11.0f;
                        ruaVar2.setText(zw3.m(wallettransaction.comment, ruaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        ruaVar2.setTextIsSelectable(true);
                        z67 z67Var2 = new z67(0, false, false, null);
                        z67Var2.x = false;
                        z67Var2.w = Integer.valueOf(ctb.v0(ctb.am, ysbVar2));
                        ruaVar2.setBackground(z67Var2);
                        ruaVar2.setPadding(gl.M(19.0f), gl.M(9.0f), gl.M(15.0f), gl.M(8.0f));
                        linearLayout2.addView(ruaVar2, uxe.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    fvcVar = fvcVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    fvcVar = fvcVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                kob kobVar22 = new kob(context, ysbVar2);
                i4.addView(kobVar22, uxe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (nhcVar != null) {
                }
                o51 i122 = nsb.i(24, ysbVar2, context, true);
                i122.setText(ve6.M0(2131747550, null));
                linearLayout.addView(i122, uxe.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b3 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                cj5 cj5Var2 = new cj5(linearLayout, fvcVar, textView, wo7VarArr, ysbVar2, i, kobVar, nhcVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new roc(cj5Var2, wallettransactionArr2, (byte) 17));
                cj5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new jvc(cj5Var2, wallettransactionArr2, ivcVar, i3, lhcVar, wo7VarArr, strArr32, zArr32));
                if (nhcVar != null) {
                }
                final byte b22 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: suc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b222 = b22;
                        wo7[] wo7VarArr3 = wo7VarArr2;
                        switch (b222) {
                            case 0:
                                wo7VarArr3[0].dismiss();
                                break;
                            default:
                                wo7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new ae(wo7VarArr2, ysbVar, imageView72, i, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            y = walletTransactionPeer.address;
        } else {
            y = c.D(i).y();
        }
        str = y;
        if (nhcVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        kob kobVar222 = new kob(context, ysbVar2);
        i4.addView(kobVar222, uxe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (nhcVar != null) {
        }
        o51 i1222 = nsb.i(24, ysbVar2, context, true);
        i1222.setText(ve6.M0(2131747550, null));
        linearLayout.addView(i1222, uxe.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b32 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        cj5 cj5Var22 = new cj5(linearLayout, fvcVar, textView, wo7VarArr, ysbVar2, i, kobVar, nhcVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new roc(cj5Var22, wallettransactionArr22, (byte) 17));
        cj5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new jvc(cj5Var22, wallettransactionArr22, ivcVar, i3, lhcVar, wo7VarArr, strArr322, zArr322));
        if (nhcVar != null) {
        }
        final byte b222 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: suc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2222 = b222;
                wo7[] wo7VarArr3 = wo7VarArr2;
                switch (b2222) {
                    case 0:
                        wo7VarArr3[0].dismiss();
                        break;
                    default:
                        wo7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new ae(wo7VarArr2, ysbVar, imageView722, i, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
    }

    public static String m0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static Uri m1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (v0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static CharSequence n0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return ve6.M0(2131742537, null);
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

    public static String n1(Uri uri) {
        if (!v0(uri.getHost())) {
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

    public static SpannableStringBuilder o0(int i, long j, ysb ysbVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        zn2 zn2Var = new zn2(R.drawable.wallet_gram_small, 2);
        zn2Var.d = false;
        zn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence q = c.D(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new hq4(ctb.z6, ysbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface r0(Context context) {
        Typeface typeface = d1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface o1 = gl.o1("fonts/rmono.ttf");
            d1 = o1;
            return o1;
        }
        fk.e();
        Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
        d1 = build;
        return build;
    }

    public static boolean v0(String str) {
        if (str != null) {
            return "t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str);
        }
        return false;
    }

    public static boolean w0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && v0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && n1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0() {
        String str;
        int i;
        TL_wallet.walletStakingInfo b = f65.c(this.currentAccount).b();
        if (b == null || b.staked <= 0) {
            g0d.h(getParentActivity(), this.currentAccount, getResourceProvider(), new juc(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        ysb resourceProvider = getResourceProvider();
        juc jucVar = new juc(this, (byte) 10);
        juc jucVar2 = new juc(this, (byte) 11);
        TL_wallet.walletStakingInfo b2 = f65.c(i2).b();
        if (b2 == null) {
            return;
        }
        yx0 i3 = yo8.i(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout g = g0d.g(2131742573, resourceProvider, parentActivity);
        frameLayout.addView(g, uxe.c(-2.0f, -1));
        kob kobVar = new kob(parentActivity, resourceProvider);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(g0d.e(g0d.d(b2.staked), false));
        CharSequence q = c.D(i2).q(b2.staked, false);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) " ≈").append(q);
            spannableStringBuilder.setSpan(new hq4(ctb.z6, resourceProvider), length, spannableStringBuilder.length(), 33);
        }
        kobVar.g(ve6.M0(2131742590, null), spannableStringBuilder, null, null);
        kobVar.g(ve6.M0(2131742593, null), ve6.a0(null, null, 2131742599, g0d.b(b2.apr)), null, null);
        g.addView(kobVar, uxe.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (b2.halted) {
            i = 2131742606;
        } else {
            if (!b2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    aub.X(textView, ctb.z6, resourceProvider);
                    textView.setText(str);
                    g.addView(textView, uxe.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (b2.halted) {
                    LinearLayout l = of4.l(parentActivity, 0);
                    g.addView(l, uxe.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    o51 o51Var = new o51(resourceProvider, parentActivity, true);
                    o51Var.setRoundRadius(24);
                    int i4 = ctb.nk;
                    o51Var.setColor(ctb.v0(i4, resourceProvider));
                    o51Var.i(g0d.i(ctb.v0(i4, resourceProvider), ve6.M0(2131742578, null), false), false, true);
                    o51Var.setOnClickListener(new gnb(i3, jucVar, (byte) 22));
                    l.addView(o51Var, uxe.m(1.0f, 0, 48, 0, b2.deposits_closed ? 0 : 5, 0));
                    if (!b2.deposits_closed) {
                        o51 o51Var2 = new o51(resourceProvider, parentActivity, true);
                        o51Var2.setRoundRadius(24);
                        o51Var2.i(g0d.i(ctb.v0(ctb.Fi, resourceProvider), ve6.M0(2131742585, null), true), false, true);
                        o51Var2.setOnClickListener(new gnb(i3, jucVar2, (byte) 23));
                        l.addView(o51Var2, uxe.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    g.setPadding(g.getPaddingLeft(), g.getPaddingTop(), g.getPaddingRight(), gl.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                aub.s(imageView, ctb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i5 = ctb.i6;
                rf0 f0 = ctb.f0(ctb.v0(i5, resourceProvider), 1, -1);
                wtb M = aub.M(i5);
                imageView.setBackground(f0);
                aub.j(imageView, f0, null, M, resourceProvider);
                imageView.setContentDescription(ve6.M0(2131751998, null));
                imageView.setOnClickListener(new qg(i3, (byte) 9));
                frameLayout.addView(imageView, uxe.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                i3.N = frameLayout;
                i3.show();
            }
            i = 2131742617;
        }
        str = ve6.M0(i, null);
        if (str != null) {
        }
        if (b2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        aub.s(imageView2, ctb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i52 = ctb.i6;
        rf0 f02 = ctb.f0(ctb.v0(i52, resourceProvider), 1, -1);
        wtb M2 = aub.M(i52);
        imageView2.setBackground(f02);
        aub.j(imageView2, f02, null, M2, resourceProvider);
        imageView2.setContentDescription(ve6.M0(2131751998, null));
        imageView2.setOnClickListener(new qg(i3, (byte) 9));
        frameLayout.addView(imageView2, uxe.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
        i3.N = frameLayout;
        i3.show();
    }

    public final void B0() {
        N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void C0() {
        N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        c D = c.D(this.currentAccount);
        o51 o51Var = this.K0;
        if (o51Var.R) {
            return;
        }
        o51Var.setLoading(true);
        boolean z = false;
        D.D0(new pa1((Object) D, (Object) new yv9(this, D, (byte) 21), z, z, (byte) 3));
    }

    public final void E0(String str, c cVar, ix5 ix5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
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
        a8Var.setOnClickListener(new az4(cVar, currencyrate, ix5Var, (byte) 27));
        linearLayout.addView(a8Var, uxe.o(nr7.d3, -2));
    }

    public final void F0(LinearLayout linearLayout, c cVar, ix5 ix5Var) {
        TL_wallet.currencyRate currencyrate;
        cwc cwcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                sm4 sm4Var = new sm4(getParentActivity(), getResourceProvider());
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(31);
                linearLayout2.addView(sm4Var, uxe.o(nr7.d3, -2));
            }
            return;
        }
        y53 y53Var = cVar2.h;
        y53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = y53Var.f();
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
            currencyrate2 = y53.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(y53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    y53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            y53.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
            y53.a(linkedHashSet, fg7.s1(y53Var.a).l4.Z.f);
            y53.c(linkedHashSet, ve6.D0().y);
            y53.c(linkedHashSet, ve6.D0().z);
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
                E0(g, cVar2, ix5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            cwcVar = this;
        } else {
            cwcVar = this;
            linearLayout2.addView(new j8(getParentActivity(), cwcVar.resourceProvider), uxe.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                cwcVar.E0(g, cVar, ix5Var, linearLayout2, currencyrate8);
            }
            i5++;
            cwcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void G0(String str) {
        Uri m1 = m1(str);
        String n1 = n1(m1);
        if (n1 != null) {
            int i = this.currentAccount;
            fg7.s1(i).a2().a(n1, null, new uq0(i, (Object) new nuc(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new i96((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(m1)) {
                return;
            }
            gl.d3(new juc(this, (byte) 17));
        }
    }

    public final void H0() {
        b bVar;
        tec tecVar = this.z0[0];
        if (tecVar == null || !tecVar.H || (bVar = this.L0) == null || bVar.l || bVar.i || tecVar.f3.M0() < tecVar.g3.E.size() - 3) {
            return;
        }
        this.L0.i();
    }

    public final CharSequence I0(int i) {
        hn hnVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                hnVar = this.B0;
                f = 100.0f;
            } else {
                hnVar = this.C0;
                f = 50.0f;
            }
            ee6 ee6Var = new ee6(gl.M(f), hnVar);
            ee6Var.a(ctb.p1(0.45f, -1), ctb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(ee6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void J0(boolean z) {
        if (f65.c(this.currentAccount).f()) {
            et2.u(null, 2131742577, p31.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new d0d(z));
        }
    }

    public final void L0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            wza wzaVar = new wza(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            wzaVar.W2 = nftitem;
            if (this.p0 != null) {
                wzaVar.X2 = new lvc(this, tL_starGiftUnique, nftitem);
                wzaVar.Y2 = new mvc(this, nftitem);
            }
            wzaVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(wzaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        ysb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i = ctb.a7;
            int v0 = ctb.v0(i, resourceProvider);
            int i2 = ctb.G6;
            ctb.v0(i2, resourceProvider);
            avc avcVar = new avc(1, resourceProvider, parentActivity, false);
            avcVar.a0 = i;
            avcVar.o0(v0);
            avcVar.H(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(gl.M(12.0f), gl.M(28.0f), gl.M(12.0f), gl.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            ne0 ne0Var = new ne0(parentActivity);
            ne0Var.setRoundRadius(gl.M(12.0f));
            ne0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i3 = ctb.z6;
            aub.x(ne0Var, mutate, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
            jq5 c = sm2.c(nftitem, false);
            if (c != null) {
                ne0Var.n(c, "120_120", mutate, nftitem);
            } else {
                ne0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(ne0Var, uxe.r(nr7.E1, nr7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? ve6.M0(2131742819, null) : nftitem.name);
            of4.x(textView, i2, resourceProvider, 1, 17.0f);
            int i4 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, uxe.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            aub.X(textView2, i3, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, uxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, uxe.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i5 = 0;
            while (i5 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i4);
                int M = gl.M(16.0f);
                int i6 = ctb.d6;
                int v02 = ctb.v0(i6, resourceProvider);
                int i7 = ctb.i6;
                int v03 = ctb.v0(i7, resourceProvider);
                rf0 i0 = ctb.i0(M, M, M, M, v02, v03, v03);
                wtb M2 = aub.M(i6);
                wtb M3 = aub.M(i7);
                linearLayout3.setBackground(i0);
                aub.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = ve6.M0(i5 == 0 ? 2131742545 : 2131742646, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i5 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i8 = ctb.G6;
                aub.s(imageView, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, uxe.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                of4.x(textView3, i8, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, uxe.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, uxe.m(1.0f, 0, -1, i5 == 0 ? 0 : 4, i5 == 0 ? 4 : 0, 0));
                i5++;
                i4 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                kob kobVar = new kob(parentActivity, resourceProvider);
                int M4 = gl.M(10.0f);
                int i9 = ctb.d6;
                ShapeDrawable b0 = ctb.b0(M4, ctb.v0(i9, resourceProvider));
                wtb M5 = aub.M(i9);
                kobVar.setBackground(b0);
                aub.j(kobVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i10);
                    i10++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    kobVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(kobVar, uxe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            o51 o51Var = new o51(resourceProvider, parentActivity, true);
            o51Var.setRoundRadius(24);
            o51Var.setText(ve6.M0(2131742705, null));
            linearLayout.addView(o51Var, uxe.o(-1, 48));
            avcVar.N = scrollView;
            avcVar.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new gnb(avcVar, nftitem, (byte) 18));
            linearLayout2.getChildAt(1).setOnClickListener(new mxa(parentActivity, (byte) 24));
            o51Var.setOnClickListener(new mxa(avcVar, (byte) 25));
            avcVar.show();
            avcVar.H(v0);
            gl.p3(avcVar, v0, false, null);
        }
    }

    public final void P0() {
        if (getParentActivity() == null || this.V0 != null || this.U0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.V0 = a49.k(this, this.U0, new rb((byte) 14), new nuc(this, (byte) 3), new juc(this, (byte) 14));
        }
    }

    public final void Q0(boolean z) {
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
        i1();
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
            R0(f);
            this.x0.l(false);
        } else {
            this.n0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
            this.s0 = ofFloat;
            ofFloat.setDuration(250L);
            this.s0.setInterpolator(q53.h);
            this.s0.addUpdateListener(new muc(this, (byte) 0));
            this.s0.addListener(new t7(this, f, (byte) 8));
            this.s0.start();
        }
        if (this.a == null || this.w0 == S0()) {
            return;
        }
        e1(false);
    }

    public final void R0(float f) {
        this.r0 = f;
        this.n0.setAlpha(f);
        h1();
        int round = Math.round(gl.M(46.0f) * f);
        if (this.u0 != round) {
            this.u0 = round;
            g1(0);
            g1(1);
        }
    }

    public final boolean S0() {
        b bVar;
        if (this.l0 || (bVar = this.L0) == null || !bVar.c.isEmpty()) {
            return false;
        }
        b bVar2 = this.L0;
        return !bVar2.l && bVar2.i;
    }

    public final boolean T0() {
        TL_wallet.walletStakingInfo b = f65.c(this.currentAccount).b();
        if (b == null) {
            return false;
        }
        if (b.staked <= 0) {
            return (b.halted || b.deposits_closed) ? false : true;
        }
        return true;
    }

    public final void U0(long j) {
        if (this.a != null) {
            wyc wycVar = this.o0;
            if (wycVar != null) {
                wycVar.a();
            }
            if (this.R0 <= 0.0f && t0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, q53.h);
                    return;
                }
                return;
            }
            this.a.G0();
            h0(true);
            juc jucVar = this.T0;
            gl.r(jucVar);
            if (j > 0) {
                gl.e3(jucVar, j + 260);
            }
        }
    }

    public final void V0() {
        this.N0 = false;
        wyc wycVar = this.o0;
        if (wycVar != null) {
            wycVar.b(false);
        }
        this.k0 = 0;
        vr1 vr1Var = this.x0;
        if (vr1Var != null) {
            vr1Var.setPosition(0);
        }
    }

    public final void W0() {
        this.s = false;
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        qvc qvcVar = this.e;
        if (qvcVar != null) {
            qvcVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // qec
    public final void Y(ArrayList arrayList, oec oecVar) {
        c D = c.D(this.currentAccount);
        l1();
        arrayList.add(fdc.m(this.S));
        this.h = arrayList.size();
        ovc ovcVar = this.f;
        fdc fdcVar = new fdc(-4);
        fdcVar.c = ovcVar;
        fdcVar.A = -1;
        fdcVar.e = true;
        arrayList.add(fdcVar);
        arrayList.add(fdc.m(this.H0));
        boolean z = this.c0 != null && T0();
        this.d0 = z;
        if (z) {
            f65 c = f65.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(fdc.m(this.c0));
        }
        boolean S0 = S0();
        this.w0 = S0;
        if (S0) {
            String M0 = ve6.M0(2131742642, null);
            String M02 = ve6.M0(2131742641, null);
            int i = uvc.b;
            fdc L = fdc.L(uvc.class);
            L.k = R.drawable.wallet_learn_instant;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = ve6.M0(2131742710, null);
            String M04 = ve6.M0(2131742709, null);
            fdc L2 = fdc.L(uvc.class);
            L2.k = R.drawable.wallet_learn_fees;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = ve6.M0(2131742825, null);
            String M06 = ve6.M0(2131742824, null);
            fdc L3 = fdc.L(uvc.class);
            L3.k = R.drawable.wallet_learn_verified;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(fdc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(fdc.k(this.i0));
            }
            arrayList.add(fdc.r(this.t0, true));
        }
        t96 t96Var = this.f0;
        if (t96Var != null) {
            this.h0 = false;
            t96Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Y0() {
        c D = c.D(this.currentAccount);
        l1();
        this.K0.setEnabled(D.P() && D.e());
        if (!D.P()) {
            this.B0.setText(I0(0));
            this.C0.setText(I0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            qvc qvcVar = this.e;
            qvcVar.getClass();
            mwc mwcVar = new mwc(qvcVar);
            this.D0 = mwcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(mwcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) owc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ve6.M0(2131749279, null));
        tvc tvcVar = this.E0;
        if (tvcVar == null) {
            tvcVar = new tvc();
            tvcVar.a = -9577217;
            this.E0 = tvcVar;
        }
        spannableStringBuilder.setSpan(tvcVar, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        hn hnVar = this.C0;
        if (isEmpty) {
            hnVar.setText(I0(1));
        } else {
            hnVar.setText(q);
        }
        b1(this.F0);
        f65.c(this.currentAccount).g(false);
        j1();
        n55 n55Var = this.M0;
        if (n55Var != null && !n55Var.h && !n55Var.i && n55Var.m == null) {
            n55Var.e();
        }
        String y = D.y();
        if (TextUtils.isEmpty(y)) {
            return;
        }
        this.e.setCardNumber(m0(y.toUpperCase()));
    }

    @Override // qec
    public final CharSequence Z() {
        return ve6.M0(2131742567, null);
    }

    public final void Z0() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.H;
        if (rect.isEmpty() || !this.E.isAttachedToWindow()) {
            return;
        }
        qvc qvcVar = this.e;
        vub vubVar = this.F;
        Matrix matrix = this.I;
        if (qvcVar.g(vubVar, matrix)) {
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
            vub vubVar2 = this.F;
            int[] iArr = this.P;
            vubVar2.getLocationInWindow(iArr);
            View view = this.E;
            int[] iArr2 = this.O;
            view.getLocationInWindow(iArr2);
            this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float v = pp1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float S1 = gl.S1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                float[] fArr3 = this.N;
                fArr3[i5] = S1;
                int i6 = i5 + 1;
                fArr3[i6] = gl.S1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.F0);
            }
            Matrix matrix2 = this.K;
            boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
            Matrix matrix3 = this.J;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.F.invalidate();
            }
            qvc qvcVar2 = this.e;
            Matrix matrix4 = qvcVar2.c;
            Matrix matrix5 = qvcVar2.e;
            Matrix matrix6 = qvcVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!qvcVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    qvcVar2.n = true;
                    qvcVar2.O.invalidate();
                }
            }
            float S12 = gl.S1(1.0f, 1.0952381f, this.F0);
            this.C0.setPivotX(0.0f);
            this.C0.setPivotY(0.0f);
            this.C0.setScaleX(S12);
            this.C0.setScaleY(S12);
        }
    }

    @Override // qec
    public final void a0(fdc fdcVar, View view) {
        n55 n55Var;
        Object obj = fdcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            L0((TL_wallet.nftItem) obj);
            return;
        }
        if (fdcVar.d == -10001 && (n55Var = this.M0) != null) {
            n55Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            K0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) fdcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void a1() {
        vub vubVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.A0 == null || this.E == null || (vubVar = this.F) == null || this.simpleActionBar == null) {
            return;
        }
        vubVar.bringToFront();
        View m = this.a.f3.m(this.h);
        float i = m == null ? this.a.f3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.G0 = i;
        float f2 = this.R0;
        boolean z = f2 > 0.0f || this.Q0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.Q0) * i;
        }
        this.F0 = i;
        d1();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + gl.M(24.0f)) * this.F0 : 0.0f;
        float S1 = gl.S1(1.0f, 0.8f, this.F0);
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
            float M = (gl.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M = sw6.d(0.9f - f4, this.e.getHeight(), 2.0f, M);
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
                    gl.r(this.T0);
                    ValueAnimator valueAnimator = this.S0;
                    if (valueAnimator != null) {
                        this.S0 = null;
                        valueAnimator.cancel();
                    }
                    this.Q0 = 0.0f;
                    this.R0 = 0.0f;
                    a1();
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
        if (this.G != z3 && (linearLayout = this.A0) != null) {
            Rect rect = this.H;
            if (z3) {
                if (linearLayout.getWidth() != 0 && this.A0.getHeight() != 0) {
                    rect.set(this.A0.getLeft(), this.A0.getTop(), this.A0.getRight(), this.A0.getBottom());
                }
            }
            this.e.setOnFrontContentPresented(null);
            gl.C2(this.A0);
            this.G = z3;
            if (z3) {
                this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.A0.layout(0, 0, rect.width(), rect.height());
                Z0();
            } else {
                qvc qvcVar = this.e;
                qvcVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = qvcVar.N;
                gl.C2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                lwc lwcVar = qvcVar.P;
                lwcVar.setScaleX(1.0f);
                lwcVar.setScaleY(1.0f);
                qvcVar.F.addView(linearLayout2, qvcVar.Q);
                this.A0.layout(rect.left, rect.top, rect.right, rect.bottom);
                this.e.getClass();
                Z0();
            }
            this.F.invalidate();
        }
        b1(i);
        if (this.G) {
            Z0();
        }
        float f5 = 1.0f - i;
        this.simpleActionBar.setTitlesAlpha(f5);
        if (this.simpleActionBar.getTitleTextView() != null) {
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-gl.M(8.0f)));
        }
    }

    @Override // qec
    public final boolean b0(fdc fdcVar, View view) {
        hyc hycVar;
        if (!(view instanceof vxc) || (hycVar = this.p0) == null) {
            return false;
        }
        hycVar.T((vxc) view);
        return true;
    }

    public final void b1(float f) {
        int themedColor = getThemedColor(ctb.G6);
        this.B0.setTextColor(gl.c2(f, -1, themedColor));
        hn hnVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = yn2.f(fArr[8], wxc.p(-7868417, 0, fArr), wxc.p(-7868417, 3, fArr));
        }
        hnVar.setTextColor(gl.c2(f, i, yn2.o(themedColor, nr7.Y1)));
        mwc mwcVar = this.D0;
        if (mwcVar != null) {
            mwcVar.y = gl.c2(f, -1, getThemedColor(ctb.Fi));
        }
        tvc tvcVar = this.E0;
        if (tvcVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = yn2.f(fArr2[8], wxc.p(-9577217, 0, fArr2), wxc.p(-9577217, 3, fArr2));
            }
            tvcVar.a = yn2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    public final void c1(float[] fArr) {
        float f;
        if (this.J0 == null || this.K0 == null) {
            return;
        }
        float f2 = wxc.j(getThemedColor(ctb.a7))[0];
        boolean z = f2 < 0.6f;
        int themedColor = getThemedColor(ctb.Fi);
        float f3 = 0.0f;
        if (fArr != null && fArr.length >= 18) {
            int[] iArr = new int[2];
            for (int i = 0; i < 2; i++) {
                int i2 = i << 2;
                float f4 = fArr[i2 + 10];
                iArr[i] = f4 < 0.0f ? themedColor : wxc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
            }
            themedColor = yn2.f(fArr[8], iArr[0], iArr[1]);
        }
        if (z) {
            f3 = f2 + 0.25f;
            f = 1.0f;
        } else {
            f = f2 - 0.2f;
        }
        float[] j = wxc.j(themedColor);
        float f5 = j[0];
        if (f5 < f3 || f5 > f) {
            themedColor = (themedColor & (-16777216)) | (wxc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
        }
        if (themedColor != this.W0) {
            this.W0 = themedColor;
            int themedColor2 = yn2.h(themedColor) <= 0.550000011920929d ? getThemedColor(ctb.Ji) : -16777216;
            o51[] o51VarArr = {this.J0, this.K0};
            for (int i3 = 0; i3 < 2; i3++) {
                o51 o51Var = o51VarArr[i3];
                o51Var.setColor(themedColor);
                o51Var.setTextColor(themedColor2);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        hyc hycVar = this.p0;
        return (hycVar == null || !hycVar.q0) && super.canBeginSlide();
    }

    @Override // qec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        W0();
        yvc yvcVar = this.y0;
        if (yvcVar != null) {
            yvcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        tec[] tecVarArr = this.z0;
        final byte b = 0;
        tecVarArr[0] = null;
        byte b2 = 1;
        tecVarArr[1] = null;
        n55 n55Var = this.M0;
        boolean z = (n55Var == null || n55Var.a.isEmpty()) ? false : true;
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        } else if (this.N0) {
            this.k0 = 1;
        }
        hyc hycVar = this.p0;
        if (hycVar != null) {
            hycVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        zf6 zf6Var = new zf6(this, context);
        zf6Var.addView(createView, uxe.c(-1.0f, -1));
        this.fragmentView = zf6Var;
        aub.h(ctb.a7, getResourceProvider(), zf6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        qqa F = this.simpleActionBar.F();
        final byte b3 = 2;
        rqa a = F.a(2, R.drawable.scan_qr);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: huc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                cwc cwcVar = this.b;
                switch (b4) {
                    case 0:
                        cwcVar.P0();
                        break;
                    case 1:
                        cwcVar.presentFragment(new scc(6, null));
                        break;
                    case 2:
                        cwcVar.B0();
                        break;
                    case 3:
                        cwcVar.C0();
                        break;
                    default:
                        cwcVar.D0();
                        break;
                }
            }
        });
        rqa a2 = F.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new az4(this, context, a2, (byte) 26));
        zuc zucVar = new zuc(this, context, b2);
        this.S = zucVar;
        zucVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(4.0f));
        nvc nvcVar = new nvc(this, context);
        this.T = nvcVar;
        nvcVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new juc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(ve6.M0(2131742512, null));
        this.U = k0(this.V, new juc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = k0(textView2, new juc(this, b));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = k0(textView3, new juc(this, b2));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = k0(textView4, new juc(this, b3));
        final byte b4 = 3;
        this.c0 = new e0d(context, getResourceProvider(), new juc(this, b4), new juc(this, (byte) 4));
        this.S.addView(this.T, uxe.c(-2.0f, -1));
        t96 t96Var = new t96(context, null);
        this.f0 = t96Var;
        this.h0 = false;
        t96Var.setAlpha(0.0f);
        t96 t96Var2 = this.f0;
        int i = ctb.z6;
        aub.X(t96Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(X0(ve6.M0(2131742570, null), ctb.Xc, this.resourceProvider, new lg1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, uxe.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        ovc ovcVar = new ovc(this, context, b);
        this.g0 = ovcVar;
        ovcVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = ctb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = ctb.i6;
        rf0 Z = ctb.Z(themedColor, ctb.v(themedColor2, getThemedColor(i3)), 16, 16);
        wtb M = aub.M(i2);
        wtb p = aub.p(i2, i3);
        ysb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        aub.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, uxe.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = gl.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new pvc());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.j0.addView(imageView, uxe.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        aub.X(textView5, ctb.q7, this.resourceProvider);
        et2.q(16.0f, 1, 2131742667, textView5, null);
        this.j0.addView(textView5, uxe.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b5 = 1;
        this.j0.setOnClickListener(new View.OnClickListener(this) { // from class: huc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b5;
                cwc cwcVar = this.b;
                switch (b42) {
                    case 0:
                        cwcVar.P0();
                        break;
                    case 1:
                        cwcVar.presentFragment(new scc(6, null));
                        break;
                    case 2:
                        cwcVar.B0();
                        break;
                    case 3:
                        cwcVar.C0();
                        break;
                    default:
                        cwcVar.D0();
                        break;
                }
            }
        });
        f4f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, uxe.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, uxe.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        vub vubVar = new vub(this, context);
        this.F = vubVar;
        vubVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        qvc qvcVar = new qvc(this, context);
        this.e = qvcVar;
        qvcVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: huc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                cwc cwcVar = this.b;
                switch (b42) {
                    case 0:
                        cwcVar.P0();
                        break;
                    case 1:
                        cwcVar.presentFragment(new scc(6, null));
                        break;
                    case 2:
                        cwcVar.B0();
                        break;
                    case 3:
                        cwcVar.C0();
                        break;
                    default:
                        cwcVar.D0();
                        break;
                }
            }
        });
        this.a.E2.b.add(this.x);
        ovc ovcVar2 = new ovc(this, context, (byte) 1);
        this.f = ovcVar2;
        ovcVar2.setImportantForAccessibility(2);
        rvc rvcVar = new rvc(this, context);
        this.n = rvcVar;
        rvcVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, uxe.c(-2.0f, -1));
        zf6Var.addView(this.n, uxe.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(ogc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        qtb qtbVar = new qtb((byte) 24, context, this);
        this.H0 = qtbVar;
        qtbVar.setOrientation(0);
        this.H0.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        o51 o51Var = new o51(this.resourceProvider, context, true);
        o51Var.setRoundRadius(24);
        this.J0 = o51Var;
        o51Var.setText(ve6.M0(2131742847, null));
        this.H0.addView(this.J0, uxe.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: huc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                cwc cwcVar = this.b;
                switch (b42) {
                    case 0:
                        cwcVar.P0();
                        break;
                    case 1:
                        cwcVar.presentFragment(new scc(6, null));
                        break;
                    case 2:
                        cwcVar.B0();
                        break;
                    case 3:
                        cwcVar.C0();
                        break;
                    default:
                        cwcVar.D0();
                        break;
                }
            }
        });
        o51 o51Var2 = new o51(this.resourceProvider, context, true);
        o51Var2.setRoundRadius(24);
        this.K0 = o51Var2;
        o51Var2.setText(ve6.M0(2131742645, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        final byte b6 = 4;
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: huc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b6;
                cwc cwcVar = this.b;
                switch (b42) {
                    case 0:
                        cwcVar.P0();
                        break;
                    case 1:
                        cwcVar.presentFragment(new scc(6, null));
                        break;
                    case 2:
                        cwcVar.B0();
                        break;
                    case 3:
                        cwcVar.C0();
                        break;
                    default:
                        cwcVar.D0();
                        break;
                }
            }
        });
        this.H0.addView(this.K0, uxe.m(1.0f, 0, 48, 4, 0, 0));
        c1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        hyc hycVar2 = new hyc(this, this.e, new whb(this, zf6Var, (byte) 6), null);
        this.p0 = hycVar2;
        zf6Var.addView(hycVar2, uxe.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new zuc(this, context, b);
        vr1 vr1Var = new vr1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = vr1Var;
        vr1Var.setAllowDisallowInterceptTouch(false);
        byte b7 = 11;
        this.x0.setAdapter(new mn0(b7, context, this));
        this.glassEngine.c(this.x0);
        wnc k = this.x0.k(-2, true);
        this.m0 = k;
        k.h(i, ctb.G6, i, i3, i2);
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        zl0 l = hzd.l(this.resourceProvider);
        wnc wncVar = this.m0;
        ul0 c = baseSimpleGlass.c.c(wncVar, null, false);
        c.q(l);
        c.s(gl.M(20.0f));
        wncVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(gl.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        wyc wycVar = new wyc(context, this.m0, this.resourceProvider, new nuc(this, b), new nuc(this, (byte) 1), new nuc(this, b3));
        this.o0 = wycVar;
        wycVar.setClipChildren(false);
        wyc wycVar2 = this.o0;
        ul0 c2 = baseSimpleGlass.c.c(wycVar2, null, false);
        c2.q(l);
        c2.s(gl.M(20.0f));
        wycVar2.y = c2;
        wycVar2.invalidate();
        this.n0.addView(this.o0, uxe.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        i1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        hyc hycVar3 = this.p0;
        viewGroup.addView(frameLayout4, hycVar3 != null ? viewGroup.indexOfChild(hycVar3) : viewGroup.getChildCount(), uxe.e(-1, 40, 48));
        Q0(this.l0);
        n55 n55Var2 = this.M0;
        if (n55Var2 != null) {
            this.p0.a0(n55Var2);
        }
        this.a.j(new w5b(this, b7));
        oec oecVar = this.a.g3;
        oecVar.r = false;
        oecVar.O(false);
        yvc yvcVar2 = new yvc(this);
        this.y0 = yvcVar2;
        yvcVar2.b(this.a);
        Y0();
        this.L0.i();
        this.simpleActionBar.post(new juc(this, (byte) 15));
        this.a.post(new juc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1() {
        va vaVar = this.a;
        if (vaVar == null || this.e == null) {
            return;
        }
        float b = vaVar.E2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        va vaVar;
        oec oecVar;
        if (i2 == this.currentAccount) {
            if (i == nr7.c4 && this.B0 != null) {
                Y0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == nr7.z3) {
                l1();
                return;
            }
            if (i == nr7.e4) {
                j1();
                return;
            }
            byte b = 0;
            if (i == nr7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        va vaVar2 = this.a;
                        if (vaVar2 == null || (oecVar = vaVar2.g3) == null) {
                            return;
                        }
                        oecVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc(b), new g9b(this, (byte) 11));
                return;
            }
            if (i != nr7.d4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.L0;
            if (obj2 != bVar || (vaVar = this.a) == null || vaVar.g3 == null) {
                return;
            }
            if (bVar.b.isEmpty()) {
                b bVar2 = this.L0;
                if (!bVar2.i) {
                    bVar2.i();
                }
            }
            e1(true);
        }
    }

    public final void e1(boolean z) {
        boolean S0 = S0();
        va vaVar = this.a;
        tec[] tecVarArr = this.z0;
        if (vaVar != null && this.w0 != S0) {
            this.w0 = S0;
            vaVar.G0();
            for (tec tecVar : tecVarArr) {
                if (tecVar != null) {
                    tecVar.G0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new juc(this, (byte) 16));
        }
        if (S0) {
            return;
        }
        for (tec tecVar2 : tecVarArr) {
            if (tecVar2 != null) {
                f1(tecVar2, z);
            }
        }
        zuc zucVar = this.t0;
        if (zucVar != null) {
            zucVar.post(new juc(this, (byte) 8));
            this.t0.post(new juc(this, (byte) 9));
        }
    }

    public final void g1(int i) {
        tec tecVar = this.z0[i];
        if (tecVar != null) {
            va vaVar = this.a;
            int paddingTop = (vaVar != null ? vaVar.getPaddingTop() : 0) + this.u0 + (i == 1 ? gl.M(4.0f) : 0);
            va vaVar2 = this.a;
            int paddingBottom = (vaVar2 != null ? vaVar2.getPaddingBottom() : 0) + (i == 1 ? gl.M(12.0f) : 0);
            if (tecVar.getPaddingTop() == paddingTop && tecVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = tecVar.canScrollVertically(-1);
            if (i == 1) {
                tecVar.setPadding(gl.M(9.0f), paddingTop, gl.M(9.0f), paddingBottom);
            } else {
                tecVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            tecVar.f3.g1(0, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        gl.r(this.T0);
        float f = z ? 1.0f : 0.0f;
        if (this.R0 == f) {
            return;
        }
        this.R0 = f;
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        a1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q0, f);
        this.S0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.S0.setInterpolator(z ? new q53(0.05d, 0.7d, 0.1d, 1.0d) : new q53(0.4d, 0.0d, 0.2d, 1.0d));
        this.S0.addUpdateListener(new muc(this, (byte) 1));
        this.S0.addListener(new qeb(this, (byte) 27));
        this.S0.start();
    }

    public final void h1() {
        zuc zucVar;
        if (this.n0 != null) {
            boolean u0 = u0();
            if (this.v0 != u0 && (zucVar = this.t0) != null) {
                this.v0 = u0;
                zucVar.invalidate();
            }
            View view = s0() ? (View) this.t0.getParent() : null;
            boolean z = view != null && (this.r0 > 0.0f || this.s0 != null);
            this.n0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            kqa kqaVar = this.simpleActionBar;
            int height = kqaVar != null ? kqaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + gl.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + gl.M(2.0f);
                float M = (gl.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.r0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (M * f)));
            }
            l0(this.S);
            l0(this.H0);
            l0(this.i0);
            View view3 = this.P0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.P0.getLayoutParams().height = height;
            this.P0.requestLayout();
        }
    }

    public final void i0() {
        kqa kqaVar;
        if (this.F == null || (kqaVar = this.simpleActionBar) == null || !(kqaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.F.getParent() != this.simpleActionBar) {
            gl.C2(this.F);
            this.simpleActionBar.addView(this.F, uxe.c(56.0f, -1));
        }
        this.F.bringToFront();
        this.F.post(new juc(this, (byte) 16));
    }

    public final void i1() {
        wyc wycVar = this.o0;
        if (wycVar == null || this.x0 == null || wycVar.x == 0.0f) {
            return;
        }
        wycVar.x = 0.0f;
        wycVar.c.setVisibility(8);
        wycVar.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j1() {
        va vaVar;
        oec oecVar;
        e0d e0dVar;
        f65 c = f65.c(this.currentAccount);
        boolean T0 = T0();
        if (T0 && (e0dVar = this.c0) != null) {
            e0dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        l1();
        if (T0 == this.d0 || (vaVar = this.a) == null || (oecVar = vaVar.g3) == null) {
            return;
        }
        oecVar.O(true);
    }

    public final FrameLayout k0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(16.0f), gl.M(14.0f), gl.M(16.0f), gl.M(14.0f));
        int i = ctb.i6;
        rf0 f0 = ctb.f0(getThemedColor(i), 2, -1);
        wtb M = aub.M(i);
        ysb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        aub.j(frameLayout, f0, null, M, resourceProvider);
        aub.X(textView, ctb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(19);
        frameLayout.addView(textView, uxe.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        aub.s(imageView, ctb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, uxe.e(-2, -2, 21));
        frameLayout.setOnClickListener(new im3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        f4f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, uxe.o(-1, -2));
        return frameLayout;
    }

    public final void k1() {
        f65 c;
        TL_wallet.walletStakingInfo b;
        juc jucVar = this.e0;
        gl.r(jucVar);
        if (this.b0 == null || (b = (c = f65.c(this.currentAccount)).b()) == null || b.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        zn2 zn2Var = new zn2(R.drawable.mini_gram_16, 0);
        zn2Var.d = false;
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
        spannableStringBuilder.setSpan(new hq4(ctb.Fi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int k = c.k();
        this.b0.setText(k > 0 ? ve6.V(null, null, 2131742580, spannableStringBuilder, f65.a(k)) : ve6.V(null, null, 2131742579, spannableStringBuilder));
        if (k > 0) {
            gl.e3(jucVar, 1000L);
        }
    }

    public final void l0(ViewGroup viewGroup) {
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

    public final void l1() {
        long j;
        if (this.T == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        boolean z = false;
        boolean z2 = this.T.isAttachedToWindow() && this.T.isLaidOut();
        nvc nvcVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        nvcVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(D.j)) ? false : true, z2);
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
                r55 r55Var = (r55) obj;
                if (!r55Var.e) {
                    long j2 = r55Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.X.setText(p0(2131742704, j));
        }
        this.T.j(this.W, z3, z2);
        long j3 = i2b.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.Z.setText(p0(2131742742, j3));
        }
        this.T.j(this.Y, z4, z2);
        TL_wallet.walletStakingInfo b = f65.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z = true;
        }
        k1();
        this.T.j(this.a0, z, z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        a49 a49Var = this.V0;
        if (a49Var != null) {
            if (z) {
                a49Var.e();
            }
            return false;
        }
        wyc wycVar = this.o0;
        if (wycVar == null || !wycVar.E) {
            return super.onBackPressed(z);
        }
        if (z) {
            wycVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        yvc yvcVar = this.y0;
        if (yvcVar != null) {
            yvcVar.c();
        }
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.G0();
        }
        tec q0 = q0();
        if (q0 != null) {
            q0.G0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (ewc.k0.compareAndSet(false, true)) {
            ewc.l0.postRunnable(new lg1(context, (byte) 27));
        }
        getNotificationCenter().b(this, nr7.c4);
        getNotificationCenter().b(this, nr7.z3);
        getNotificationCenter().b(this, nr7.d4);
        getNotificationCenter().b(this, nr7.e4);
        getNotificationCenter().b(this, nr7.q0);
        c D = c.D(this.currentAccount);
        n55 B = D.B();
        this.M0 = B;
        juc jucVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(jucVar)) {
            arrayList.add(jucVar);
        }
        lm3 lm3Var = this.c1;
        if (lm3Var != null) {
            lm3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new lm3((Object) D, i, (byte) 12);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new hc(b), new g9b(this, (byte) 11));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        a49 a49Var = this.V0;
        if (a49Var != null) {
            a49Var.g();
            gl.C2(this.V0);
            this.V0 = null;
        }
        gl.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hyc hycVar = this.p0;
        if (hycVar != null) {
            hycVar.p();
        }
        qvc qvcVar = this.e;
        if (qvcVar != null) {
            qvcVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        n55 n55Var = this.M0;
        if (n55Var != null) {
            n55Var.d.remove(this.O0);
        }
        W0();
        yvc yvcVar = this.y0;
        if (yvcVar != null) {
            yvcVar.b(null);
        }
        getNotificationCenter().n(this, nr7.c4);
        getNotificationCenter().n(this, nr7.z3);
        getNotificationCenter().n(this, nr7.d4);
        getNotificationCenter().n(this, nr7.e4);
        getNotificationCenter().n(this, nr7.q0);
        gl.r(this.e0);
        gl.C2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        lm3 lm3Var = this.c1;
        if (lm3Var != null) {
            lm3Var.run();
            this.c1 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.t0 != null) {
            g1(0);
            g1(1);
            this.t0.requestLayout();
        }
        t96 t96Var = this.f0;
        if (t96Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t96Var.getLayoutParams();
            layoutParams.bottomMargin = gl.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        a49 a49Var = this.V0;
        if (a49Var != null) {
            a49Var.g();
            gl.C2(this.V0);
            this.V0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            P0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = gl.T2(ve6.M0(2131746222, null));
        alertDialog$Builder.j(ve6.M0(2131747019, null), new kuc(this));
        alertDialog$Builder.g(ve6.M0(2131751729, null), null);
        int i2 = ctb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ctb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            kqaVar.post(new juc(this, (byte) 15));
        }
        c.D(this.currentAccount).M();
        if (this.M0 != null && c.D(this.currentAccount).P()) {
            this.M0.d();
        }
        Y0();
        if (this.a != null) {
            e1(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.B0 != null && this.C0 != null && this.e != null) {
                b1(this.F0);
            }
            qvc qvcVar = this.e;
            if (qvcVar != null && this.J0 != null && this.K0 != null) {
                c1(qvcVar.getStickerStyle());
            }
            t96 t96Var = this.f0;
            if (t96Var != null) {
                t96Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            nvc nvcVar = this.T;
            if (nvcVar != null) {
                nvcVar.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null && kqaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(gl.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, uxe.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        kqa kqaVar2 = this.simpleActionBar;
        if (kqaVar2 != null) {
            kqaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(gl.M(20.0f));
        }
        getBaseSimpleGlass().o = new xr0(this, (byte) 12);
    }

    public final CharSequence p0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        zn2 zn2Var = new zn2(R.drawable.mini_gram_16, 0);
        zn2Var.d = false;
        spannableStringBuilder.setSpan(zn2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new hq4(ctb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return ve6.V(null, null, i, spannableStringBuilder);
    }

    public final tec q0() {
        if (s0()) {
            vr1 vr1Var = this.x0;
            View currentView = vr1Var == null ? null : vr1Var.getCurrentView();
            if (currentView instanceof tec) {
                return (tec) currentView;
            }
        }
        return null;
    }

    public final boolean s0() {
        zuc zucVar;
        if (this.w0 || (zucVar = this.t0) == null || !zucVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.t0.getParent();
        va vaVar = this.a;
        return parent == vaVar.f3.m(vaVar.g3.E.size() - 1);
    }

    public final boolean t0() {
        View m;
        va vaVar = this.a;
        return vaVar != null && (m = vaVar.f3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean u0() {
        zuc zucVar = this.t0;
        return zucVar != null && this.a != null && (zucVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop();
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
    public final void x0(Context context, rqa rqaVar, View view) {
        c D = c.D(this.currentAccount);
        final ix5 L = ix5.L(this, view);
        L.d0(0.0f, -gl.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        ix5 M = L.M();
        M.b(R.drawable.ic_ab_back, ve6.M0(2131742835, null), new jo1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        puc pucVar = new puc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, uxe.o(-1, nr7.U5));
        L.b(R.drawable.wallet_globe, ve6.M0(2131742791, null), new jyb(pucVar, L, M, (byte) 22), false);
        a8 B = L.B();
        y53 y53Var = D.h;
        String i = y53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131748525, null));
            spannableStringBuilder.setSpan(new ee6(gl.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final puc pucVar2 = new puc(D, new boolean[]{y53Var.f() != null}, B, pucVar);
        this.Y0.add(pucVar2);
        pucVar.run();
        L.b(R.drawable.wallet_lock, ve6.M0(2131747376, null), new Runnable(this) { // from class: quc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                ix5 ix5Var = L;
                cwc cwcVar = this.b;
                cwcVar.getClass();
                switch (b3) {
                    case 0:
                        ix5Var.v();
                        cwcVar.presentFragment(PasscodeActivity.m0());
                        break;
                    case 1:
                        ix5Var.v();
                        cwcVar.presentFragment(new ryc());
                        break;
                    case 2:
                        ix5Var.v();
                        cwcVar.presentFragment(new m0d());
                        break;
                    default:
                        ix5Var.v();
                        cwc.M0(cwcVar.getParentActivity(), cwcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, ve6.M0(2131742722, null), new Runnable(this) { // from class: quc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                ix5 ix5Var = L;
                cwc cwcVar = this.b;
                cwcVar.getClass();
                switch (b3) {
                    case 0:
                        ix5Var.v();
                        cwcVar.presentFragment(PasscodeActivity.m0());
                        break;
                    case 1:
                        ix5Var.v();
                        cwcVar.presentFragment(new ryc());
                        break;
                    case 2:
                        ix5Var.v();
                        cwcVar.presentFragment(new m0d());
                        break;
                    default:
                        ix5Var.v();
                        cwc.M0(cwcVar.getParentActivity(), cwcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        boolean z = !D.g.d.isEmpty();
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, ve6.M0(2131742799, null), new Runnable(this) { // from class: quc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                ix5 ix5Var = L;
                cwc cwcVar = this.b;
                cwcVar.getClass();
                switch (b32) {
                    case 0:
                        ix5Var.v();
                        cwcVar.presentFragment(PasscodeActivity.m0());
                        break;
                    case 1:
                        ix5Var.v();
                        cwcVar.presentFragment(new ryc());
                        break;
                    case 2:
                        ix5Var.v();
                        cwcVar.presentFragment(new m0d());
                        break;
                    default:
                        ix5Var.v();
                        cwc.M0(cwcVar.getParentActivity(), cwcVar.getResourceProvider());
                        break;
                }
            }
        }, z);
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, ve6.M0(2131742510, null), new Runnable(this) { // from class: quc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                ix5 ix5Var = L;
                cwc cwcVar = this.b;
                cwcVar.getClass();
                switch (b32) {
                    case 0:
                        ix5Var.v();
                        cwcVar.presentFragment(PasscodeActivity.m0());
                        break;
                    case 1:
                        ix5Var.v();
                        cwcVar.presentFragment(new ryc());
                        break;
                    case 2:
                        ix5Var.v();
                        cwcVar.presentFragment(new m0d());
                        break;
                    default:
                        ix5Var.v();
                        cwc.M0(cwcVar.getParentActivity(), cwcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        tqa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(gl.M(20.0f));
            ViewGroup viewGroup = L.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                kqa kqaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                tqa menuOverlay = kqaVar.getMenuOverlay();
                if (menuOverlay != null && rqaVar.getParent() == kqaVar.d) {
                    menuOverlay.f(kqaVar, rqaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new nx0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: ouc
                        public final /* synthetic */ cwc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            puc pucVar3 = pucVar2;
                            cwc cwcVar = this.b;
                            switch (b5) {
                                case 0:
                                    cwcVar.Y0.remove(pucVar3);
                                    break;
                                default:
                                    cwcVar.Y0.remove(pucVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: ouc
            public final /* synthetic */ cwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                puc pucVar3 = pucVar2;
                cwc cwcVar = this.b;
                switch (b5) {
                    case 0:
                        cwcVar.Y0.remove(pucVar3);
                        break;
                    default:
                        cwcVar.Y0.remove(pucVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void y0() {
        y01.u(getParentActivity(), c.D(this.currentAccount).j);
    }

    public final void z0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = f65.c(this.currentAccount).b();
        if (b == null || b.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            e65 e65Var = new e65();
            e65Var.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = e65Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = b.pending_ton;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            K0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }
}
