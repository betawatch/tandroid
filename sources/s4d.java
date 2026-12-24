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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.tlgen.TLMethod_wallet_getTransactionsByIDs;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class s4d extends lmc implements tw7 {
    public static Typeface d1;
    public LinearLayout A0;
    public jo B0;
    public jo C0;
    public d5d D0;
    public View E;
    public j4d E0;
    public n2c F;
    public float F0;
    public boolean G;
    public float G0;
    public d1c H0;
    public float I0;
    public l61 J0;
    public l61 K0;
    public b L0;
    public e95 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public p3d S;
    public ValueAnimator S0;
    public d4d T;
    public FrameLayout U;
    public kxa U0;
    public TextView V;
    public ka9 V0;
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
    public v8d c0;
    public d33 c1;
    public boolean d0;
    public g4d e;
    public e4d f;
    public ud6 f0;
    public e4d g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public nwc m0;
    public h4d n;
    public FrameLayout n0;
    public m7d o0;
    public x6d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public p3d t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public ks1 x0;
    public FrameLayout y;
    public o4d y0;
    public final uva w = new uva((Object) this, (byte) 17);
    public final iw3 x = new iw3(this, 3);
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
    public final a3d e0 = new a3d(this, 5);
    public int k0 = 0;
    public String q0 = "";
    public final pmc[] z0 = new pmc[2];
    public final a3d O0 = new a3d(this, 6);
    public final a3d T0 = new a3d(this, 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [owc, s3d] */
    public static void M0(Context context, int i, TL_wallet.walletTransaction wallettransaction, xpc xpcVar, vpc vpcVar, byte[] bArr, ki2 ki2Var, k0c k0cVar) {
        TL_wallet.nftItem nftitem;
        ct7[] ct7VarArr;
        View[] viewArr;
        vpc vpcVar2;
        LinearLayout k0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                o6b o6bVar = new o6b(context, i, 0L, k0cVar, null);
                o6bVar.g3 = wallettransaction;
                m38 c = m38.c(wallettransaction);
                o6bVar.W1.setStatusPill(c != null ? c.e() : null);
                o6bVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                o6bVar.show();
                return;
            }
        }
        ct7[] ct7VarArr2 = new ct7[1];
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
        if (xpcVar == null && ki2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? s3dVar = new s3d(context, k0cVar, arrayList, J, i, rect, viewArr);
            s3dVar.setPosition(i2);
            ct7VarArr = ct7VarArr2;
            s3dVar.setAdapter(new t3d(arrayList, context, k0cVar, rect, i, ct7VarArr2));
            vpcVar2 = vpcVar;
            k0 = s3dVar;
        } else {
            ct7VarArr = ct7VarArr2;
            viewArr = viewArr2;
            vpcVar2 = vpcVar;
            k0 = k0(context, i, wallettransaction, xpcVar, vpcVar, bArr, ki2Var, k0cVar, ct7VarArr, false);
        }
        ct7[] ct7VarArr3 = ct7VarArr;
        u3d u3dVar = new u3d(context, k0, k0cVar, k0, viewArr, context);
        ct7VarArr3[0] = u3dVar;
        if ((k0 instanceof owc) && vpcVar2 != null) {
            u3dVar.n(new dtc(vpcVar2, wallettransaction, (byte) 24));
        }
        ct7VarArr3[0].s0(xpcVar != null);
        ct7 ct7Var = ct7VarArr3[0];
        ct7Var.R0 = false;
        ct7Var.show();
    }

    public static void O0(Context context, k0c k0cVar) {
        ry0 g = nu9.g(1, k0cVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(16.0f);
        int i = p0c.b5;
        Drawable Z = p0c.Z(M, p0c.u0(i, k0cVar));
        n1c M2 = r1c.M(i);
        frameLayout.setBackground(Z);
        r1c.j(frameLayout, Z, M2, null, k0cVar);
        frameLayout.setPadding(bm.M(36.0f), 0, bm.M(36.0f), bm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, o6f.c(-2.0f, -1));
        linearLayout.addView(new y5d(xw7.p2, context, false), o6f.t(xw7.p2, xw7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131742567, null));
        r1c.X(textView, p0c.d5, k0cVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(bm.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView j = nu9.j(linearLayout, textView, o6f.t(-1, -2, 1, 0, 0, 0, 6), context);
        j.setText(wi6.M0(2131742566, null));
        int i2 = p0c.t6;
        r1c.X(j, i2, k0cVar);
        j.setTextSize(1, 14.0f);
        j.setGravity(17);
        j.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(j, o6f.t(-1, -2, 1, 0, 0, 0, 24));
        l4d l4dVar = new l4d(context, k0cVar);
        l4dVar.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        l4dVar.a(R.drawable.wallet_learn_instant, wi6.M0(2131742469, null), wi6.M0(2131742468, null));
        linearLayout.addView(l4dVar, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        l4d l4dVar2 = new l4d(context, k0cVar);
        l4dVar2.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        l4dVar2.a(R.drawable.wallet_learn_fees, wi6.M0(2131742538, null), wi6.M0(2131742537, null));
        linearLayout.addView(l4dVar2, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        l4d l4dVar3 = new l4d(context, k0cVar);
        l4dVar3.setPadding(bm.M(0.0f), bm.M(8.0f), bm.M(0.0f), bm.M(8.0f));
        l4dVar3.a(R.drawable.wallet_learn_verified, wi6.M0(2131742654, null), wi6.M0(2131742653, null));
        linearLayout.addView(l4dVar3, o6f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        l61 i3 = m0c.i(24, k0cVar, context, true);
        i3.setText(wi6.M0(2131742571, null));
        linearLayout.addView(i3, o6f.t(-1, 48, 1, 0, 0, 0, 0));
        cdf.b(i3, 0.02f, 1.1f);
        ud6 ud6Var = new ud6(context, null);
        r1c.X(ud6Var, i2, k0cVar);
        ud6Var.setTextSize(1, 13.0f);
        ud6Var.setGravity(17);
        ud6Var.setText(Z0(wi6.M0(2131742394, null), p0c.Rc, k0cVar, new gh1(context, (byte) 26)));
        linearLayout.addView(ud6Var, o6f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        g.N = frameLayout;
        ry0[] ry0VarArr = {g};
        ry0VarArr[0].n0(true);
        ry0VarArr[0].F();
        i3.setOnClickListener(new g5(ry0VarArr, (byte) 8));
        ry0VarArr[0].show();
    }

    public static void P0(int i, k0c k0cVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Q0(context, i, A, true, null, k0cVar);
        }
    }

    public static void Q0(Context context, final int i, String str, final boolean z, final w38 w38Var, final k0c k0cVar) {
        final ry0 ry0Var = new ry0(1, k0cVar, context, false);
        ry0Var.p0(-12207881);
        ry0Var.G(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new r4d());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, o6f.f(-2.0f, -1, 55, bm.M(12.0f), bm.M(30.0f), bm.M(12.0f), bm.M(12.0f) + bm.n));
        q4d q4dVar = new q4d(context, str);
        if (!z) {
            q4dVar.b.setText(wi6.M0(2131746092, null));
        }
        linearLayout.addView(q4dVar, o6f.r(xw7.K4, xw7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131742491, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(1.0f), 1.0f);
        linearLayout.addView(textView, o6f.t(-1, -2, 1, 24, 0, 24, 20));
        final l61 l61Var = new l61(null, context, true);
        l61Var.setRoundRadius(24);
        l61Var.setColor(-1);
        l61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new gp2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131742652, null));
        } else {
            gp2 gp2Var = new gp2(R.drawable.mini_gram_24, 0);
            gp2Var.c(bm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(gp2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) wi6.M0(2131742467, null));
        }
        l61Var.setText(spannableStringBuilder);
        linearLayout.addView(l61Var, o6f.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            l61Var.setVisibility(w38Var != null ? 0 : 8);
        }
        View k = ho4.k(context, R.drawable.ic_close_white);
        k.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        k.setContentDescription(wi6.M0(2131751997, null));
        cdf.a(k);
        frameLayout.addView(k, o6f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        ry0Var.N = frameLayout;
        ry0Var.w = true;
        ry0Var.t0 = false;
        ry0Var.u0 = false;
        ry0Var.G(-12207881);
        k.setOnClickListener(new lh(ry0Var, (byte) 7));
        q4dVar.f = new fx2(str, b);
        ry0Var.show();
        ry0Var.u0(-12207881);
        bm.s3(ry0Var, -12207881, false, null);
        bm.m3(ry0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && ry0Var.getWindow() != null) {
            ry0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        l61Var.setOnClickListener(new View.OnClickListener() { // from class: c3d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                ry0 ry0Var2 = ry0Var;
                if (!z2) {
                    ry0Var2.dismiss();
                    w38Var.run();
                    return;
                }
                l61 l61Var2 = l61Var;
                if (l61Var2.R) {
                    return;
                }
                l61Var2.setLoading(true);
                h3d h3dVar = new h3d(l61Var2, ry0Var2, k0cVar, (byte) 0);
                int i2 = i;
                c F = c.F(i2);
                F.H0(new h6c(i2, h3dVar, F, (byte) 4));
            }
        });
    }

    public static SpannableStringBuilder Z0(String str, int i, k0c k0cVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new qh1(i, k0cVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void h1(pmc pmcVar, boolean z) {
        boolean canScrollVertically = pmcVar.canScrollVertically(-1);
        pmcVar.g3.O(z);
        pmcVar.e0();
        if (canScrollVertically) {
            return;
        }
        pmcVar.f3.g1(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0542  */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout k0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, xpc xpcVar, vpc vpcVar, byte[] bArr, ki2 ki2Var, k0c k0cVar, ct7[] ct7VarArr, boolean z) {
        String A;
        String str;
        v3d v3dVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        SpannableString[] spannableStringArr;
        vvb vvbVar;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        ImageView imageView2;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        w3d w3dVar;
        int i3;
        y3d y3dVar;
        final ct7[] ct7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        final k0c k0cVar2 = k0cVar;
        boolean z2 = xpcVar != null;
        final ?? i4 = nu9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        i4.addView(frameLayout, o6f.o(-1, 56));
        int i5 = p0c.A6;
        p0c.u0(i5, k0cVar2);
        int i6 = p0c.c6;
        int u0 = p0c.u0(i6, k0cVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView3, i5, k0cVar2, mode);
        tx9 d0 = p0c.d0(u0, 1, -1);
        n1c M = r1c.M(i6);
        imageView3.setBackground(d0);
        r1c.j(imageView3, d0, null, M, k0cVar2);
        imageView3.setContentDescription(wi6.M0(2131751997, null));
        frameLayout.addView(imageView3, o6f.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        r1c.s(imageView4, i5, k0cVar2, mode);
        tx9 d02 = p0c.d0(u0, 1, -1);
        n1c M2 = r1c.M(i6);
        imageView4.setBackground(d02);
        r1c.j(imageView4, d02, null, M2, k0cVar2);
        imageView4.setContentDescription(wi6.M0(2131754834, null));
        imageView4.setVisibility(xpcVar != null ? 8 : 0);
        frameLayout.addView(imageView4, o6f.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        i4.addView(linearLayout2, o6f.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        y5d y5dVar = new y5d(xw7.E1, context, z);
        y5dVar.setTag(y5d.class);
        linearLayout2.addView(y5dVar, o6f.t(xw7.E1, xw7.E1, 1, 0, 0, 0, -8));
        v3d v3dVar2 = new v3d(context);
        v3dVar2.setSingleLine(true);
        v3dVar2.setGravity(17);
        v3dVar2.setIncludeFontPadding(false);
        v3dVar2.setTextSize(1, 40.0f);
        v3dVar2.setTypeface(bm.o());
        linearLayout2.addView(v3dVar2, o6f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i7 = p0c.t6;
        r1c.X(textView2, i7, k0cVar2);
        linearLayout2.addView(textView2, o6f.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(p0c.J(bm.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, o6f.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, o6f.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(wi6.M0(2131742551, null));
            xu2.s(textView3, i5, k0cVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, o6f.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            mf0 mf0Var = new mf0(context);
            mf0Var.setRoundRadius(bm.M(12.0f));
            mf0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            r1c.x(mf0Var, mutate, i7, k0cVar2, mode);
            gu5 c = zn2.c(nftitem, false);
            if (c != null) {
                mf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                mf0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(mf0Var, o6f.r(xw7.E1, xw7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? wi6.M0(2131742647, null) : nftitem.name);
            xu2.s(textView4, i5, k0cVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, o6f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (xpcVar != null) {
                    f = 11.0f;
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            j1b j1bVar = new j1b(k0cVar2, context, false);
                            j1bVar.r = false;
                            j1bVar.setTextSize(1, 15.0f);
                            r1c.X(j1bVar, i5, k0cVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i8 = 0;
                            for (int i9 = 25; i8 < i9; i9 = 25) {
                                sb.append("a");
                                i8++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            gzb gzbVar = new gzb();
                            gzbVar.a |= 256;
                            spannableString.setSpan(new hzb(gzbVar, 0), 0, spannableString.length(), 33);
                            j1bVar.setText(spannableString);
                            eb7 eb7Var = new eb7(0, false, false, null);
                            eb7Var.x = false;
                            eb7Var.w = Integer.valueOf(p0c.u0(p0c.Sl, k0cVar2));
                            j1bVar.setBackground(eb7Var);
                            j1bVar.setPadding(bm.M(19.0f), bm.M(6.0f), bm.M(15.0f), bm.M(11.0f));
                            linearLayout2.addView(j1bVar, o6f.t(-2, -2, 1, 32, 15, 32, 0));
                            cdf.a(j1bVar);
                            i2 = 1;
                            v3dVar = v3dVar2;
                            textView = textView2;
                            imageView = imageView4;
                            k0cVar2 = k0cVar;
                            j1bVar.setOnClickListener(new b93(new boolean[]{false}, ct7VarArr, k0cVar, j1bVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            vvb vvbVar2 = new vvb(context, k0cVar2);
                            i4.addView(vvbVar2, o6f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (xpcVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = bm.M(22.0f);
                                int M4 = bm.M(22.0f);
                                int i10 = p0c.U6;
                                ShapeDrawable a0 = p0c.a0(M3, M4, p0c.u0(i10, k0cVar2));
                                n1c M5 = r1c.M(i10);
                                frameLayout3.setBackground(a0);
                                r1c.j(frameLayout3, a0, M5, null, k0cVar2);
                                final dtc dtcVar = new dtc(textViewArr2, spannableStringArr2, (byte) 25);
                                final Runnable[] runnableArr = new Runnable[1];
                                k0c k0cVar3 = k0cVar2;
                                spannableStringArr = spannableStringArr2;
                                final jl0 jl0Var = new jl0(runnableArr, textViewArr2, i, k0cVar3, wallettransaction, strArr2, zArr2, bArr);
                                vvbVar = vvbVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                w3d w3dVar2 = new w3d(context, k0cVar3);
                                w3dVar2.setHint(wi6.M0(2131742510, null));
                                w3dVar2.setText(strArr2[0]);
                                w3dVar2.setPadding(bm.M(16.0f), bm.M(f), bm.M(64.0f), bm.M(12.0f));
                                int i11 = p0c.A6;
                                r1c.X(w3dVar2, i11, k0cVar3);
                                n1c K = r1c.K(0.65f, i11);
                                r1c.n(w3dVar2, 1, K.a, -1, 2, K.d, k0cVar);
                                k0cVar2 = k0cVar;
                                w3dVar2.setMaxLines(4);
                                frameLayout3.addView(w3dVar2, o6f.d(-1, -2.0f, xw7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                w3dVar2.addTextChangedListener(new x3d(strArr2, dtcVar, runnableArr, jl0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = i4;
                                    w3dVar = w3dVar2;
                                    imageView2 = imageView3;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    cdf.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, o6f.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    r1c.s(imageView6, zArr2[0] ? p0c.xi : p0c.t6, k0cVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i12 = p0c.c6;
                                    strArr = strArr2;
                                    tx9 d03 = p0c.d0(p0c.u0(i12, k0cVar2), 1, -1);
                                    n1c M6 = r1c.M(i12);
                                    imageView6.setBackground(d03);
                                    r1c.j(imageView6, d03, null, M6, k0cVar2);
                                    final in5[] in5VarArr = new in5[1];
                                    w3dVar = w3dVar2;
                                    imageView2 = imageView3;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: j3d
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new ba1(imageView6, new AtomicBoolean(), zArr3, k0cVar2, (byte) 1));
                                            duration.setInterpolator(a73.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            in5[] in5VarArr2 = in5VarArr;
                                            in5 in5Var = in5VarArr2[0];
                                            if (in5Var != null) {
                                                in5Var.f(true);
                                                in5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = i4;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                in5 in5Var2 = new in5(context, 3);
                                                in5VarArr2[0] = in5Var2;
                                                in5Var2.s();
                                                in5Var2.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                                                in5Var2.u(wi6.M0(zArr3[0] ? 2131742498 : 2131742492, null));
                                                in5Var2.setTranslationY(-(bm.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                in5Var2.p(1.0f, -bm.M(26.0f));
                                                in5Var2.r(20.0f);
                                                in5Var2.t(bm.M(12.0f), bm.M(4.0f), p0c.p1(0.25f, -16777216));
                                                frameLayout5.addView(in5Var2, o6f.e(-1, xw7.d3, 87));
                                                in5Var2.x();
                                                in5Var2.r0 = new oh(in5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            dtcVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            jl0 jl0Var2 = jl0Var;
                                            bm.r(jl0Var2);
                                            bm.h3(jl0Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = i4;
                                    viewGroup = frameLayout3;
                                    k0cVar2 = k0cVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, o6f.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, o6f.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                spannableStringArr = spannableStringArr2;
                                vvbVar = vvbVar2;
                                linearLayout = i4;
                                strArr = strArr2;
                                zArr = zArr2;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                w3dVar = null;
                            }
                            l61 i13 = m0c.i(24, k0cVar2, context, true);
                            i13.setText(wi6.M0(2131747424, null));
                            linearLayout.addView(i13, o6f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            zm5 zm5Var = new zm5(linearLayout, v3dVar, textView, ct7VarArr, k0cVar2, i, vvbVar, xpcVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new dtc(zm5Var, wallettransactionArr, (byte) 26));
                            zm5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                y3dVar = null;
                            } else {
                                i3 = i;
                                y3d y3dVar2 = new y3d(i3, wallettransactionArr, zm5Var);
                                if (wallettransaction2.preview) {
                                    c F = c.F(i3);
                                    String str2 = wallettransaction2.id;
                                    dv7 dv7Var = new dv7((Object) wallettransaction2, (Object) zm5Var, (Object) wallettransactionArr, (byte) 18);
                                    HashMap hashMap = F.O;
                                    b bVar = F.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i14 = 0;
                                        while (i14 < size) {
                                            Object obj = arrayList.get(i14);
                                            i14++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                dv7Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        dv7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        TLMethod_wallet_getTransactionsByIDs tLMethod_wallet_getTransactionsByIDs = new TLMethod_wallet_getTransactionsByIDs();
                                        tLMethod_wallet_getTransactionsByIDs.id.add(str2);
                                        ConnectionsManager.getInstance(F.a).sendRequestTyped(tLMethod_wallet_getTransactionsByIDs, new tc(b), new p((Object) F, (Object) dv7Var, (Object) str2, (byte) 15));
                                    }
                                }
                                y3dVar = y3dVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new z3d(zm5Var, wallettransactionArr, y3dVar, i3, vpcVar, ct7VarArr, strArr3, zArr3));
                            if (xpcVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                i13.setText(wi6.V(null, null, 2131742471, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? wi6.M0(2131742647, null) : wallettransaction2.nft.name : c.y(Math.abs(wallettransaction2.amount), false)));
                                ct7VarArr2 = ct7VarArr;
                                i13.setOnClickListener(new yc5(i13, w3dVar, xpcVar, strArr3, zArr3, ct7VarArr2, k0cVar, (byte) 2));
                            } else {
                                ct7VarArr2 = ct7VarArr;
                                if (ki2Var != null) {
                                    i13.setText(wi6.M0(2131742511, null));
                                    i13.setOnClickListener(new sub(ki2Var, ct7VarArr2, (byte) 20));
                                } else {
                                    i13.setOnClickListener(new View.OnClickListener() { // from class: i3d
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b2 = b;
                                            ct7[] ct7VarArr3 = ct7VarArr2;
                                            switch (b2) {
                                                case 0:
                                                    ct7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    ct7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b2 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: i3d
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b22 = b2;
                                    ct7[] ct7VarArr3 = ct7VarArr2;
                                    switch (b22) {
                                        case 0:
                                            ct7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            ct7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new ve(ct7VarArr2, k0cVar, i, imageView7, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (!TextUtils.isEmpty(wallettransaction.comment)) {
                        j1b j1bVar2 = new j1b(context);
                        j1bVar2.setTextSize(1, 15.0f);
                        r1c.X(j1bVar2, i5, k0cVar2);
                        j1bVar2.setText(sy3.m(wallettransaction.comment, j1bVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        j1bVar2.setTextIsSelectable(true);
                        eb7 eb7Var2 = new eb7(0, false, false, null);
                        eb7Var2.x = false;
                        eb7Var2.w = Integer.valueOf(p0c.u0(p0c.Sl, k0cVar2));
                        j1bVar2.setBackground(eb7Var2);
                        j1bVar2.setPadding(bm.M(19.0f), bm.M(9.0f), bm.M(15.0f), bm.M(8.0f));
                        linearLayout2.addView(j1bVar2, o6f.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    v3dVar = v3dVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    v3dVar = v3dVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                vvb vvbVar22 = new vvb(context, k0cVar2);
                i4.addView(vvbVar22, o6f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (xpcVar != null) {
                }
                l61 i132 = m0c.i(24, k0cVar2, context, true);
                i132.setText(wi6.M0(2131747424, null));
                linearLayout.addView(i132, o6f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b3 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                zm5 zm5Var2 = new zm5(linearLayout, v3dVar, textView, ct7VarArr, k0cVar2, i, vvbVar, xpcVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new dtc(zm5Var2, wallettransactionArr2, (byte) 26));
                zm5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new z3d(zm5Var2, wallettransactionArr2, y3dVar, i3, vpcVar, ct7VarArr, strArr32, zArr32));
                if (xpcVar != null) {
                }
                final byte b22 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: i3d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b222 = b22;
                        ct7[] ct7VarArr3 = ct7VarArr2;
                        switch (b222) {
                            case 0:
                                ct7VarArr3[0].dismiss();
                                break;
                            default:
                                ct7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new ve(ct7VarArr2, k0cVar, i, imageView72, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            A = walletTransactionPeer.address;
        } else {
            A = c.F(i).A();
        }
        str = A;
        if (xpcVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        vvb vvbVar222 = new vvb(context, k0cVar2);
        i4.addView(vvbVar222, o6f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (xpcVar != null) {
        }
        l61 i1322 = m0c.i(24, k0cVar2, context, true);
        i1322.setText(wi6.M0(2131747424, null));
        linearLayout.addView(i1322, o6f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b32 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        zm5 zm5Var22 = new zm5(linearLayout, v3dVar, textView, ct7VarArr, k0cVar2, i, vvbVar, xpcVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new dtc(zm5Var22, wallettransactionArr22, (byte) 26));
        zm5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new z3d(zm5Var22, wallettransactionArr22, y3dVar, i3, vpcVar, ct7VarArr, strArr322, zArr322));
        if (xpcVar != null) {
        }
        final byte b222 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: i3d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2222 = b222;
                ct7[] ct7VarArr3 = ct7VarArr2;
                switch (b2222) {
                    case 0:
                        ct7VarArr3[0].dismiss();
                        break;
                    default:
                        ct7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new ve(ct7VarArr2, k0cVar, i, imageView722, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
    }

    public static String n0(String str) {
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
            return wi6.M0(2131742361, null);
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

    public static SpannableStringBuilder q0(int i, long j, k0c k0cVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        gp2 gp2Var = new gp2(R.drawable.wallet_gram_small, 2);
        gp2Var.d = false;
        gp2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence s = c.F(i).s(j, true);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(s);
            spannableStringBuilder.setSpan(new fs4(p0c.t6, k0cVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface t0(Context context) {
        Typeface typeface = d1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface r1 = bm.r1("fonts/rmono.ttf");
            d1 = r1;
            return r1;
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
        s11.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void B0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = u95.e(this.currentAccount).d();
        if (d == null || d.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            t95 t95Var = new t95();
            t95Var.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = t95Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = d.pending_ton;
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
        TL_wallet.walletStakingInfo d = u95.e(this.currentAccount).d();
        if (d == null || d.staked <= 0) {
            x8d.i(getParentActivity(), this.currentAccount, getResourceProvider(), new a3d(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        k0c resourceProvider = getResourceProvider();
        a3d a3dVar = new a3d(this, (byte) 10);
        a3d a3dVar2 = new a3d(this, (byte) 11);
        TL_wallet.walletStakingInfo d2 = u95.e(i2).d();
        if (d2 == null) {
            return;
        }
        ry0 j = vu8.j(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout h = x8d.h(2131742397, resourceProvider, parentActivity);
        frameLayout.addView(h, o6f.c(-2.0f, -1));
        vvb vvbVar = new vvb(parentActivity, resourceProvider);
        vvbVar.g(wi6.M0(2131742414, null), x8d.j(i2, x8d.f(x8d.d(d2.staked), false), d2.staked, false, resourceProvider), null, null);
        if (d2.hasEarnedTotal()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(x8d.f(x8d.e(d2.earned_total, true), false));
            if (d2.earned_total > 0) {
                spannableStringBuilder.setSpan(new fs4(p0c.dk, resourceProvider), 1, spannableStringBuilder.length(), 33);
            }
            vvbVar.g(wi6.M0(2131742420, null), x8d.j(i2, spannableStringBuilder, d2.earned_total, false, resourceProvider), null, null);
        }
        vvbVar.g(wi6.M0(2131742417, null), wi6.a0(null, null, 2131742426, x8d.b(d2.apr)), null, null);
        if (d2.hasDailyProfit() && d2.daily_profit > 0) {
            String M0 = wi6.M0(2131742419, null);
            long j2 = d2.daily_profit;
            vvbVar.g(M0, x8d.j(i2, x8d.f(x8d.e(j2, false), false), j2, true, resourceProvider), null, null);
        }
        if (d2.hasMonthlyProfit() && d2.monthly_profit > 0) {
            String M02 = wi6.M0(2131742418, null);
            long j3 = d2.monthly_profit;
            vvbVar.g(M02, x8d.j(i2, x8d.f(x8d.e(j3, false), false), j3, true, resourceProvider), null, null);
        }
        h.addView(vvbVar, o6f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (d2.halted) {
            i = 2131742433;
        } else {
            if (!d2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    r1c.X(textView, p0c.t6, resourceProvider);
                    textView.setText(str);
                    h.addView(textView, o6f.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (d2.halted) {
                    LinearLayout k = xu2.k(parentActivity, 0);
                    h.addView(k, o6f.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    l61 l61Var = new l61(resourceProvider, parentActivity, true);
                    byte b = 24;
                    l61Var.setRoundRadius(24);
                    int i3 = p0c.fk;
                    l61Var.setColor(p0c.u0(i3, resourceProvider));
                    l61Var.i(x8d.k(p0c.u0(i3, resourceProvider), wi6.M0(2131742402, null), false), false, true);
                    l61Var.setOnClickListener(new sub(j, a3dVar, (byte) 23));
                    k.addView(l61Var, o6f.m(1.0f, 0, 48, 0, d2.deposits_closed ? 0 : 5, 0));
                    if (!d2.deposits_closed) {
                        l61 l61Var2 = new l61(resourceProvider, parentActivity, true);
                        l61Var2.setRoundRadius(24);
                        l61Var2.i(x8d.k(p0c.u0(p0c.xi, resourceProvider), wi6.M0(2131742409, null), true), false, true);
                        l61Var2.setOnClickListener(new sub(j, a3dVar2, b));
                        k.addView(l61Var2, o6f.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    h.setPadding(h.getPaddingLeft(), h.getPaddingTop(), h.getPaddingRight(), bm.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                r1c.s(imageView, p0c.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i4 = p0c.c6;
                tx9 d0 = p0c.d0(p0c.u0(i4, resourceProvider), 1, -1);
                n1c M = r1c.M(i4);
                imageView.setBackground(d0);
                r1c.j(imageView, d0, null, M, resourceProvider);
                imageView.setContentDescription(wi6.M0(2131751997, null));
                imageView.setOnClickListener(new lh(j, (byte) 9));
                frameLayout.addView(imageView, o6f.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                j.N = frameLayout;
                j.show();
            }
            i = 2131742444;
        }
        str = wi6.M0(i, null);
        if (str != null) {
        }
        if (d2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        r1c.s(imageView2, p0c.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i42 = p0c.c6;
        tx9 d02 = p0c.d0(p0c.u0(i42, resourceProvider), 1, -1);
        n1c M2 = r1c.M(i42);
        imageView2.setBackground(d02);
        r1c.j(imageView2, d02, null, M2, resourceProvider);
        imageView2.setContentDescription(wi6.M0(2131751997, null));
        imageView2.setOnClickListener(new lh(j, (byte) 9));
        frameLayout.addView(imageView2, o6f.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
        j.N = frameLayout;
        j.show();
    }

    public final void D0() {
        P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        P0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void F0() {
        c F = c.F(this.currentAccount);
        l61 l61Var = this.K0;
        if (l61Var.R) {
            return;
        }
        l61Var.setLoading(true);
        boolean z = false;
        F.H0(new mb1((Object) F, (Object) new co9(this, F, (byte) 29), z, z, (byte) 3));
    }

    public final void G0(String str, c cVar, g16 g16Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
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
        c8Var.setOnClickListener(new p25(cVar, currencyrate, g16Var, (byte) 27));
        linearLayout.addView(c8Var, o6f.o(xw7.d3, -2));
    }

    public final void H0(LinearLayout linearLayout, c cVar, g16 g16Var) {
        TL_wallet.currencyRate currencyrate;
        s4d s4dVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                po4 po4Var = new po4(getParentActivity(), getResourceProvider());
                po4Var.setIsSingleCell(true);
                po4Var.setViewType(31);
                linearLayout2.addView(po4Var, o6f.o(xw7.d3, -2));
            }
            return;
        }
        i73 i73Var = cVar2.h;
        i73Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = i73Var.f();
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
            currencyrate2 = i73.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(i73Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    i73.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            i73.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            i73.a(linkedHashSet, pk7.u1(i73Var.a).n4.g0.f);
            i73.c(linkedHashSet, wi6.D0().y);
            i73.c(linkedHashSet, wi6.D0().z);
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
                G0(g, cVar2, g16Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            s4dVar = this;
        } else {
            s4dVar = this;
            linearLayout2.addView(new l8(getParentActivity(), s4dVar.resourceProvider), o6f.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                s4dVar.G0(g, cVar, g16Var, linearLayout2, currencyrate8);
            }
            i5++;
            s4dVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void I0(String str) {
        Uri o1 = o1(str);
        String p1 = p1(o1);
        if (p1 != null) {
            int i = this.currentAccount;
            pk7.u1(i).c2().a(p1, null, new qr0(i, (Object) new e3d(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new jd6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(o1)) {
                return;
            }
            bm.g3(new a3d(this, (byte) 17));
        }
    }

    public final void J0() {
        b bVar;
        pmc pmcVar = this.z0[0];
        if (pmcVar == null || !pmcVar.H || (bVar = this.L0) == null || bVar.l || bVar.i || pmcVar.f3.M0() < pmcVar.g3.E.size() - 3) {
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
            fi6 fi6Var = new fi6(bm.M(f), joVar);
            fi6Var.a(p0c.p1(0.45f, -1), p0c.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(fi6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void L0(boolean z) {
        if (u95.e(this.currentAccount).i()) {
            xu2.u(null, 2131742401, j41.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new u8d(z));
        }
    }

    public final void N0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            o6b o6bVar = new o6b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            o6bVar.d3 = nftitem;
            if (this.p0 != null) {
                o6bVar.e3 = new b4d(this, tL_starGiftUnique, nftitem);
                o6bVar.f3 = new c4d(this, nftitem);
            }
            o6bVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(o6bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        k0c resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = epc.l(znc.t0, nftitem);
            byte b = 1;
            if (l != null) {
                int i = znc.t0;
                p pVar = new p((Object) parentActivity, (Object) l, (Object) resourceProvider, (byte) 29);
                TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                tL_inputCollectibleUsername.username = l;
                tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new v75(pVar, b));
                return;
            }
            int i2 = p0c.U6;
            int u0 = p0c.u0(i2, resourceProvider);
            int i3 = p0c.A6;
            p0c.u0(i3, resourceProvider);
            q3d q3dVar = new q3d(1, resourceProvider, parentActivity, false);
            q3dVar.a0 = i2;
            q3dVar.p0(u0);
            q3dVar.G(u0);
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
            int i4 = p0c.t6;
            r1c.x(mf0Var, mutate, i4, resourceProvider, PorterDuff.Mode.SRC_IN);
            gu5 c = zn2.c(nftitem, false);
            if (c != null) {
                mf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                mf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(mf0Var, o6f.r(xw7.E1, xw7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? wi6.M0(2131742647, null) : nftitem.name);
            xu2.s(textView, i3, resourceProvider, 1, 17.0f);
            int i5 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, o6f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            r1c.X(textView2, i4, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, o6f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, o6f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i6 = 0;
            while (i6 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i5);
                int M = bm.M(16.0f);
                int i7 = p0c.X5;
                int u02 = p0c.u0(i7, resourceProvider);
                int i8 = p0c.c6;
                int u03 = p0c.u0(i8, resourceProvider);
                tx9 h0 = p0c.h0(M, M, M, M, u02, u03, u03);
                n1c M2 = r1c.M(i7);
                n1c M3 = r1c.M(i8);
                linearLayout3.setBackground(h0);
                r1c.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = wi6.M0(i6 == 0 ? 2131742369 : 2131742473, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i6 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i9 = p0c.A6;
                r1c.s(imageView, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, o6f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                xu2.s(textView3, i9, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, o6f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, o6f.m(1.0f, 0, -1, i6 == 0 ? 0 : 4, i6 == 0 ? 4 : 0, 0));
                i6++;
                i5 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                vvb vvbVar = new vvb(parentActivity, resourceProvider);
                int M4 = bm.M(10.0f);
                int i10 = p0c.X5;
                ShapeDrawable Z = p0c.Z(M4, p0c.u0(i10, resourceProvider));
                n1c M5 = r1c.M(i10);
                vvbVar.setBackground(Z);
                r1c.j(vvbVar, Z, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i11);
                    i11++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    vvbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(vvbVar, o6f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            l61 l61Var = new l61(resourceProvider, parentActivity, true);
            l61Var.setRoundRadius(24);
            l61Var.setText(wi6.M0(2131742533, null));
            linearLayout.addView(l61Var, o6f.o(-1, 48));
            q3dVar.N = scrollView;
            q3dVar.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new sub(q3dVar, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new umc(parentActivity, b));
            l61Var.setOnClickListener(new umc(q3dVar, (byte) 2));
            q3dVar.show();
            q3dVar.G(u0);
            bm.s3(q3dVar, u0, false, null);
        }
    }

    public final void R0() {
        if (getParentActivity() == null || this.V0 != null || this.U0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.V0 = ka9.k(this, this.U0, new vb((byte) 14), new e3d(this, (byte) 3), new a3d(this, (byte) 14));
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
            this.x0.o(false);
        }
        if (!z2 || this.r0 == f) {
            T0(f);
            this.x0.o(false);
        } else {
            this.n0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
            this.s0 = ofFloat;
            ofFloat.setDuration(250L);
            this.s0.setInterpolator(a73.h);
            this.s0.addUpdateListener(new d3d(this, (byte) 0));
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
        TL_wallet.walletStakingInfo d = u95.e(this.currentAccount).d();
        if (d == null) {
            return false;
        }
        if (d.staked <= 0) {
            return (d.halted || d.deposits_closed) ? false : true;
        }
        return true;
    }

    public final void W0(long j) {
        if (this.a != null) {
            m7d m7dVar = this.o0;
            if (m7dVar != null) {
                m7dVar.a();
            }
            if (this.R0 <= 0.0f && v0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, a73.h);
                    return;
                }
                return;
            }
            this.a.I0();
            i0(true);
            a3d a3dVar = this.T0;
            bm.r(a3dVar);
            if (j > 0) {
                bm.h3(a3dVar, j + 260);
            }
        }
    }

    public final void X0() {
        this.N0 = false;
        m7d m7dVar = this.o0;
        if (m7dVar != null) {
            m7dVar.b(false);
        }
        this.k0 = 0;
        ks1 ks1Var = this.x0;
        if (ks1Var != null) {
            ks1Var.setPosition(0);
        }
    }

    public final void Y0() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        g4d g4dVar = this.e;
        if (g4dVar != null) {
            g4dVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // lmc
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        c F = c.F(this.currentAccount);
        n1();
        arrayList.add(ykc.m(this.S));
        this.h = arrayList.size();
        e4d e4dVar = this.f;
        ykc ykcVar = new ykc(-4);
        ykcVar.c = e4dVar;
        ykcVar.A = -1;
        ykcVar.e = true;
        arrayList.add(ykcVar);
        arrayList.add(ykc.m(this.H0));
        boolean z = this.c0 != null && V0();
        this.d0 = z;
        if (z) {
            u95 e = u95.e(this.currentAccount);
            this.c0.a(e.d(), F.C(), e.i());
            arrayList.add(ykc.m(this.c0));
        }
        boolean U0 = U0();
        this.w0 = U0;
        if (U0) {
            String M0 = wi6.M0(2131742469, null);
            String M02 = wi6.M0(2131742468, null);
            int i = k4d.b;
            ykc M = ykc.M(k4d.class);
            M.k = R.drawable.wallet_learn_instant;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = wi6.M0(2131742538, null);
            String M04 = wi6.M0(2131742537, null);
            ykc M2 = ykc.M(k4d.class);
            M2.k = R.drawable.wallet_learn_fees;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = wi6.M0(2131742654, null);
            String M06 = wi6.M0(2131742653, null);
            ykc M3 = ykc.M(k4d.class);
            M3.k = R.drawable.wallet_learn_verified;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(ykc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && F.C() > 500000000) {
                arrayList.add(ykc.k(this.i0));
            }
            arrayList.add(ykc.r(this.t0, true));
        }
        ud6 ud6Var = this.f0;
        if (ud6Var != null) {
            this.h0 = false;
            ud6Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    @Override // lmc
    public final CharSequence a0() {
        return wi6.M0(2131742391, null);
    }

    public final void a1() {
        c F = c.F(this.currentAccount);
        n1();
        this.K0.setEnabled(F.R() && F.e());
        if (!F.R()) {
            this.B0.setText(K0(0));
            this.C0.setText(K0(1));
            this.e.k(0L, 0L);
            return;
        }
        u95.e(this.currentAccount).j(false);
        l1();
        e95 e95Var = this.M0;
        if (e95Var != null && !e95Var.h && !e95Var.i && e95Var.m == null) {
            e95Var.f();
        }
        String A = F.A();
        if (TextUtils.isEmpty(A)) {
            return;
        }
        this.e.setCardNumber(n0(A.toUpperCase()));
    }

    @Override // lmc
    public final void b0(ykc ykcVar, View view) {
        e95 e95Var;
        Object obj = ykcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            N0((TL_wallet.nftItem) obj);
            return;
        }
        if (ykcVar.d == -10001 && (e95Var = this.M0) != null) {
            e95Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            M0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) ykcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void b1() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.H;
        if (rect.isEmpty() || !this.E.isAttachedToWindow()) {
            return;
        }
        g4d g4dVar = this.e;
        n2c n2cVar = this.F;
        Matrix matrix = this.I;
        if (g4dVar.g(n2cVar, matrix)) {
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
            n2c n2cVar2 = this.F;
            int[] iArr = this.P;
            n2cVar2.getLocationInWindow(iArr);
            View view = this.E;
            int[] iArr2 = this.O;
            view.getLocationInWindow(iArr2);
            this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float i4 = xr1.i(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i5 = 0; i5 < 4; i5++) {
                int i6 = i5 << 1;
                float V1 = bm.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f3, this.F0);
                float[] fArr3 = this.N;
                fArr3[i6] = V1;
                int i7 = i6 + 1;
                fArr3[i7] = bm.V1(fArr2[i7], (fArr[i7] * 0.7826087f) + i4, this.F0);
            }
            Matrix matrix2 = this.K;
            boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
            Matrix matrix3 = this.J;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.F.invalidate();
            }
            g4d g4dVar2 = this.e;
            Matrix matrix4 = g4dVar2.c;
            Matrix matrix5 = g4dVar2.e;
            Matrix matrix6 = g4dVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!g4dVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    g4dVar2.n = true;
                    g4dVar2.O.invalidate();
                }
            }
            float V12 = bm.V1(1.0f, 1.0952381f, this.F0);
            this.C0.setPivotX(0.0f);
            this.C0.setPivotY(0.0f);
            this.C0.setScaleX(V12);
            this.C0.setScaleY(V12);
        }
    }

    @Override // lmc
    public final boolean c0(ykc ykcVar, View view) {
        x6d x6dVar;
        if (!(view instanceof l6d) || (x6dVar = this.p0) == null) {
            return false;
        }
        x6dVar.T((l6d) view);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void c1() {
        n2c n2cVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.A0 == null || this.E == null || (n2cVar = this.F) == null || this.simpleActionBar == null) {
            return;
        }
        n2cVar.bringToFront();
        View m = this.a.f3.m(this.h);
        float i = m == null ? this.a.f3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.G0 = i;
        float f2 = this.R0;
        boolean z = f2 > 0.0f || this.Q0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.Q0) * i;
        }
        float M = bm.M(z ? 15.0f : 20.0f);
        FrameLayout frameLayout = this.n0;
        if (frameLayout != null) {
            frameLayout.setTranslationZ(M);
        }
        View view = this.P0;
        if (view != null) {
            view.setTranslationZ(M);
        }
        this.F0 = i;
        f1();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + bm.M(24.0f)) * this.F0 : 0.0f;
        float V1 = bm.V1(1.0f, 0.8f, this.F0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(V1);
        this.e.setScaleY(V1);
        this.e.setAlpha(1.0f - Utilities.l(bm.B1(i, 0.75f, 1.0f)));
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
            float M2 = (bm.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M2 = ho4.A(0.9f - f4, this.e.getHeight(), 2.0f, M2);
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
                width = bm.V1(width, width2, l);
                M2 = bm.V1(M2, y, l);
                f4 = bm.V1(f4, 1.0f, l);
                f3 = bm.V1(f3, 1.0f, l);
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
        if (this.G != z3 && (linearLayout = this.A0) != null) {
            Rect rect = this.H;
            if (z3) {
                if (linearLayout.getWidth() != 0 && this.A0.getHeight() != 0) {
                    rect.set(this.A0.getLeft(), this.A0.getTop(), this.A0.getRight(), this.A0.getBottom());
                }
            }
            this.e.setOnFrontContentPresented(null);
            bm.F2(this.A0);
            this.G = z3;
            if (z3) {
                this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.A0.layout(0, 0, rect.width(), rect.height());
                b1();
            } else {
                g4d g4dVar = this.e;
                g4dVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = g4dVar.N;
                bm.F2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                b5d b5dVar = g4dVar.P;
                b5dVar.setScaleX(1.0f);
                b5dVar.setScaleY(1.0f);
                g4dVar.F.addView(linearLayout2, g4dVar.R);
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
        x6d x6dVar = this.p0;
        return (x6dVar == null || !x6dVar.q0) && super.canBeginSlide();
    }

    @Override // lmc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        Y0();
        o4d o4dVar = this.y0;
        if (o4dVar != null) {
            o4dVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        pmc[] pmcVarArr = this.z0;
        final byte b = 0;
        pmcVarArr[0] = null;
        byte b2 = 1;
        pmcVarArr[1] = null;
        e95 e95Var = this.M0;
        boolean z = (e95Var == null || e95Var.a.isEmpty()) ? false : true;
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        } else if (this.N0) {
            this.k0 = 1;
        }
        x6d x6dVar = this.p0;
        if (x6dVar != null) {
            x6dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        ak6 ak6Var = new ak6(this, context);
        ak6Var.addView(createView, o6f.c(-1.0f, -1));
        this.fragmentView = ak6Var;
        r1c.h(p0c.U6, getResourceProvider(), ak6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        jxa D = this.simpleActionBar.D();
        final byte b3 = 2;
        kxa a = D.a(2, R.drawable.scan_qr);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: y2d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                s4d s4dVar = this.b;
                switch (b4) {
                    case 0:
                        s4dVar.R0();
                        break;
                    case 1:
                        s4dVar.presentFragment(new lkc(6, null));
                        break;
                    case 2:
                        s4dVar.D0();
                        break;
                    case 3:
                        s4dVar.E0();
                        break;
                    default:
                        s4dVar.F0();
                        break;
                }
            }
        });
        kxa a2 = D.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new p25(this, context, a2, (byte) 26));
        p3d p3dVar = new p3d(this, context, b2);
        this.S = p3dVar;
        p3dVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(4.0f));
        d4d d4dVar = new d4d(this, context);
        this.T = d4dVar;
        d4dVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new a3d(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(wi6.M0(2131742336, null));
        this.U = l0(this.V, new a3d(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = l0(textView2, new a3d(this, b));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = l0(textView3, new a3d(this, b2));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = l0(textView4, new a3d(this, b3));
        final byte b4 = 3;
        this.c0 = new v8d(context, getResourceProvider(), new a3d(this, b4), new a3d(this, (byte) 4));
        this.S.addView(this.T, o6f.c(-2.0f, -1));
        ud6 ud6Var = new ud6(context, null);
        this.f0 = ud6Var;
        this.h0 = false;
        ud6Var.setAlpha(0.0f);
        ud6 ud6Var2 = this.f0;
        int i = p0c.t6;
        r1c.X(ud6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Z0(wi6.M0(2131742394, null), p0c.Rc, this.resourceProvider, new gh1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, o6f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        e4d e4dVar = new e4d(this, context, b);
        this.g0 = e4dVar;
        e4dVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = p0c.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = p0c.c6;
        tx9 X = p0c.X(themedColor, p0c.s(themedColor2, getThemedColor(i3)), 16, 16);
        n1c M = r1c.M(i2);
        n1c p = r1c.p(i2, i3);
        k0c resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        r1c.j(frameLayout, X, M, p, resourceProvider);
        this.i0.addView(this.j0, o6f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = bm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new f4d());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.j0.addView(imageView, o6f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        r1c.X(textView5, p0c.k7, this.resourceProvider);
        xu2.p(16.0f, 1, 2131742494, textView5, null);
        this.j0.addView(textView5, o6f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b5 = 1;
        this.j0.setOnClickListener(new View.OnClickListener(this) { // from class: y2d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b5;
                s4d s4dVar = this.b;
                switch (b42) {
                    case 0:
                        s4dVar.R0();
                        break;
                    case 1:
                        s4dVar.presentFragment(new lkc(6, null));
                        break;
                    case 2:
                        s4dVar.D0();
                        break;
                    case 3:
                        s4dVar.E0();
                        break;
                    default:
                        s4dVar.F0();
                        break;
                }
            }
        });
        cdf.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, o6f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, o6f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        n2c n2cVar = new n2c(this, context);
        this.F = n2cVar;
        n2cVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        g4d g4dVar = new g4d(this, context);
        this.e = g4dVar;
        g4dVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: y2d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                s4d s4dVar = this.b;
                switch (b42) {
                    case 0:
                        s4dVar.R0();
                        break;
                    case 1:
                        s4dVar.presentFragment(new lkc(6, null));
                        break;
                    case 2:
                        s4dVar.D0();
                        break;
                    case 3:
                        s4dVar.E0();
                        break;
                    default:
                        s4dVar.F0();
                        break;
                }
            }
        });
        this.a.E2.b.add(this.x);
        e4d e4dVar2 = new e4d(this, context, (byte) 1);
        this.f = e4dVar2;
        e4dVar2.setImportantForAccessibility(2);
        h4d h4dVar = new h4d(this, context);
        this.n = h4dVar;
        h4dVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, o6f.c(-2.0f, -1));
        ak6Var.addView(this.n, o6f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(moc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        d1c d1cVar = new d1c((byte) 22, context, this);
        this.H0 = d1cVar;
        d1cVar.setOrientation(0);
        this.H0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        l61 l61Var = new l61(this.resourceProvider, context, true);
        l61Var.setRoundRadius(24);
        this.J0 = l61Var;
        l61Var.setText(wi6.M0(2131742676, null));
        this.H0.addView(this.J0, o6f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: y2d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                s4d s4dVar = this.b;
                switch (b42) {
                    case 0:
                        s4dVar.R0();
                        break;
                    case 1:
                        s4dVar.presentFragment(new lkc(6, null));
                        break;
                    case 2:
                        s4dVar.D0();
                        break;
                    case 3:
                        s4dVar.E0();
                        break;
                    default:
                        s4dVar.F0();
                        break;
                }
            }
        });
        l61 l61Var2 = new l61(this.resourceProvider, context, true);
        l61Var2.setRoundRadius(24);
        this.K0 = l61Var2;
        l61Var2.setText(wi6.M0(2131742472, null));
        this.K0.setEnabled(c.F(this.currentAccount).e());
        final byte b6 = 4;
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: y2d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b6;
                s4d s4dVar = this.b;
                switch (b42) {
                    case 0:
                        s4dVar.R0();
                        break;
                    case 1:
                        s4dVar.presentFragment(new lkc(6, null));
                        break;
                    case 2:
                        s4dVar.D0();
                        break;
                    case 3:
                        s4dVar.E0();
                        break;
                    default:
                        s4dVar.F0();
                        break;
                }
            }
        });
        this.H0.addView(this.K0, o6f.m(1.0f, 0, 48, 4, 0, 0));
        e1(this.e.getStickerStyle());
        this.L0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        x6d x6dVar2 = new x6d(this, this.e, new zob(this, ak6Var, (byte) 6), null);
        this.p0 = x6dVar2;
        ak6Var.addView(x6dVar2, o6f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new p3d(this, context, b);
        ks1 ks1Var = new ks1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = ks1Var;
        ks1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new io0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        nwc n = this.x0.n(-2, true);
        this.m0 = n;
        n.i(i, p0c.A6, i, i3, i2);
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        vm0 m = v7e.m(this.resourceProvider);
        nwc nwcVar = this.m0;
        qm0 c = baseSimpleGlass.c.c(nwcVar, null, false);
        c.q(m);
        c.s(bm.M(20.0f));
        nwcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(bm.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        m7d m7dVar = new m7d(context, this.m0, this.resourceProvider, new e3d(this, b), new e3d(this, (byte) 1), new e3d(this, b3));
        this.o0 = m7dVar;
        m7dVar.setClipChildren(false);
        m7d m7dVar2 = this.o0;
        qm0 c2 = baseSimpleGlass.c.c(m7dVar2, null, false);
        c2.q(m);
        c2.s(bm.M(20.0f));
        m7dVar2.y = c2;
        m7dVar2.invalidate();
        this.n0.addView(this.o0, o6f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        k1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        x6d x6dVar3 = this.p0;
        viewGroup.addView(frameLayout4, x6dVar3 != null ? viewGroup.indexOfChild(x6dVar3) : viewGroup.getChildCount(), o6f.e(-1, 40, 48));
        S0(this.l0);
        e95 e95Var2 = this.M0;
        if (e95Var2 != null) {
            this.p0.a0(e95Var2);
        }
        byte b7 = 15;
        this.a.l(new kab(this, b7));
        jmc jmcVar = this.a.g3;
        jmcVar.r = false;
        jmcVar.O(false);
        o4d o4dVar2 = new o4d(this);
        this.y0 = o4dVar2;
        o4dVar2.b(this.a);
        a1();
        this.L0.i();
        this.simpleActionBar.post(new a3d(this, b7));
        this.a.post(new a3d(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(float f) {
        int themedColor = getThemedColor(p0c.A6);
        this.B0.setTextColor(bm.f2(f, -1, themedColor));
        jo joVar = this.C0;
        float[] fArr = this.e.c0;
        int i = -7868417;
        if (fArr != null) {
            i = fp2.f(fArr[8], m6d.q(-7868417, 0, fArr), m6d.q(-7868417, 3, fArr));
        }
        joVar.setTextColor(bm.f2(f, i, fp2.p(themedColor, xw7.Y1)));
        d5d d5dVar = this.D0;
        if (d5dVar != null) {
            d5dVar.y = bm.f2(f, -1, getThemedColor(p0c.xi));
        }
        j4d j4dVar = this.E0;
        if (j4dVar != null) {
            float[] fArr2 = this.e.c0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = fp2.f(fArr2[8], m6d.q(-9577217, 0, fArr2), m6d.q(-9577217, 3, fArr2));
            }
            j4dVar.a = fp2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        jmc jmcVar;
        if (i2 == this.currentAccount) {
            if (i == xw7.h4 && this.B0 != null) {
                a1();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == xw7.E3) {
                n1();
                return;
            }
            if (i == xw7.j4) {
                l1();
                return;
            }
            byte b = 0;
            if (i == xw7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 == null || (jmcVar = zaVar2.g3) == null) {
                            return;
                        }
                        jmcVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TLMethod_account_getPassword(), new tc(b), new bbb(this, (byte) 14));
                return;
            }
            if (i != xw7.i4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.L0;
            if (obj2 != bVar || (zaVar = this.a) == null || zaVar.g3 == null) {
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
        float f2;
        if (this.J0 == null || this.K0 == null) {
            return;
        }
        float f3 = m6d.k(getThemedColor(p0c.U6))[0];
        boolean z = f3 < 0.6f;
        int c = m6d.c(getThemedColor(p0c.xi), fArr);
        if (z) {
            f2 = f3 + 0.25f;
            f = 1.0f;
        } else {
            f = f3 - 0.2f;
            f2 = 0.0f;
        }
        float[] k = m6d.k(c);
        float f4 = k[0];
        if (f4 < f2 || f4 > f) {
            c = (c & (-16777216)) | (m6d.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
        }
        if (c != this.W0) {
            this.W0 = c;
            int themedColor = fp2.h(c) <= 0.550000011920929d ? getThemedColor(p0c.Bi) : -16777216;
            l61[] l61VarArr = {this.J0, this.K0};
            for (int i = 0; i < 2; i++) {
                l61 l61Var = l61VarArr[i];
                l61Var.setColor(c);
                l61Var.setTextColor(themedColor);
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
        pmc[] pmcVarArr = this.z0;
        if (zaVar != null && this.w0 != U0) {
            this.w0 = U0;
            zaVar.I0();
            for (pmc pmcVar : pmcVarArr) {
                if (pmcVar != null) {
                    pmcVar.I0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new a3d(this, (byte) 16));
        }
        if (U0) {
            return;
        }
        for (pmc pmcVar2 : pmcVarArr) {
            if (pmcVar2 != null) {
                h1(pmcVar2, z);
            }
        }
        p3d p3dVar = this.t0;
        if (p3dVar != null) {
            p3dVar.post(new a3d(this, (byte) 8));
            this.t0.post(new a3d(this, (byte) 9));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(boolean z) {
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
        this.S0.setInterpolator(z ? new a73(0.05d, 0.7d, 0.1d, 1.0d) : new a73(0.4d, 0.0d, 0.2d, 1.0d));
        this.S0.addUpdateListener(new d3d(this, (byte) 1));
        this.S0.addListener(new l0d(this, (byte) 4));
        this.S0.start();
    }

    public final void i1(int i) {
        pmc pmcVar = this.z0[i];
        if (pmcVar != null) {
            za zaVar = this.a;
            int paddingTop = (zaVar != null ? zaVar.getPaddingTop() : 0) + this.u0 + (i == 1 ? bm.M(4.0f) : 0);
            za zaVar2 = this.a;
            int paddingBottom = (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + (i == 1 ? bm.M(12.0f) : 0);
            if (pmcVar.getPaddingTop() == paddingTop && pmcVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = pmcVar.canScrollVertically(-1);
            if (i == 1) {
                pmcVar.setPadding(bm.M(9.0f), paddingTop, bm.M(9.0f), paddingBottom);
            } else {
                pmcVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            pmcVar.f3.g1(0, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        dxa dxaVar;
        if (this.F == null || (dxaVar = this.simpleActionBar) == null || !(dxaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.F.getParent() != this.simpleActionBar) {
            bm.F2(this.F);
            this.simpleActionBar.addView(this.F, o6f.c(56.0f, -1));
        }
        this.F.bringToFront();
        this.F.post(new a3d(this, (byte) 16));
    }

    public final void j1() {
        p3d p3dVar;
        if (this.n0 != null) {
            boolean w0 = w0();
            if (this.v0 != w0 && (p3dVar = this.t0) != null) {
                this.v0 = w0;
                p3dVar.invalidate();
            }
            View view = u0() ? (View) this.t0.getParent() : null;
            boolean z = view != null && (this.r0 > 0.0f || this.s0 != null);
            this.n0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            dxa dxaVar = this.simpleActionBar;
            int height = dxaVar != null ? dxaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + bm.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + bm.M(2.0f);
                float M = (bm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.r0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (M * f)));
            }
            m0(this.S);
            m0(this.H0);
            m0(this.i0);
            View view3 = this.P0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.P0.getLayoutParams().height = height;
            this.P0.requestLayout();
        }
    }

    public final void k1() {
        m7d m7dVar = this.o0;
        if (m7dVar == null || this.x0 == null || m7dVar.x == 0.0f) {
            return;
        }
        m7dVar.x = 0.0f;
        m7dVar.c.setVisibility(8);
        m7dVar.invalidate();
    }

    public final FrameLayout l0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(16.0f), bm.M(14.0f), bm.M(16.0f), bm.M(14.0f));
        int i = p0c.c6;
        tx9 d0 = p0c.d0(getThemedColor(i), 2, -1);
        n1c M = r1c.M(i);
        k0c resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        r1c.j(frameLayout, d0, null, M, resourceProvider);
        r1c.X(textView, p0c.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, o6f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        r1c.s(imageView, p0c.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, o6f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new xn3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        cdf.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, o6f.o(-1, -2));
        return frameLayout;
    }

    public final void l1() {
        za zaVar;
        jmc jmcVar;
        TL_wallet.walletStakingInfo d;
        v8d v8dVar;
        u95 e = u95.e(this.currentAccount);
        boolean V0 = V0();
        if (V0 && (v8dVar = this.c0) != null) {
            v8dVar.a(e.d(), c.F(this.currentAccount).C(), e.i());
        }
        if (c.F(this.currentAccount).R() && this.B0 != null && this.e != null) {
            u95 e2 = u95.e(this.currentAccount);
            TL_wallet.walletStakingInfo d2 = e2.d();
            long j = 0;
            long max = d2 == null ? 0L : Math.max(0L, d2.staked);
            long f = e2.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.Z0 == null) {
                this.Z0 = new SpannableString("G");
                g4d g4dVar = this.e;
                g4dVar.getClass();
                d5d d5dVar = new d5d(g4dVar);
                this.D0 = d5dVar;
                SpannableString spannableString = this.Z0;
                spannableString.setSpan(d5dVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.Z0);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) f5d.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) wi6.M0(2131749205, null));
            j4d j4dVar = this.E0;
            if (j4dVar == null) {
                j4dVar = new j4d();
                j4dVar.a = -9577217;
                this.E0 = j4dVar;
            }
            spannableStringBuilder.setSpan(j4dVar, length, spannableStringBuilder.length(), 33);
            this.B0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            jo joVar = this.C0;
            if (isEmpty) {
                joVar.setText(K0(1));
            } else {
                joVar.setText(s);
            }
            d1(this.F0);
            g4d g4dVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            g4dVar2.k(max, j);
        }
        n1();
        if (V0 == this.d0 || (zaVar = this.a) == null || (jmcVar = zaVar.g3) == null) {
            return;
        }
        jmcVar.O(true);
    }

    public final void m0(ViewGroup viewGroup) {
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

    public final void m1() {
        u95 e;
        TL_wallet.walletStakingInfo d;
        a3d a3dVar = this.e0;
        bm.r(a3dVar);
        if (this.b0 == null || (d = (e = u95.e(this.currentAccount)).d()) == null || d.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        gp2 gp2Var = new gp2(R.drawable.mini_gram_16, 0);
        gp2Var.d = false;
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
        spannableStringBuilder.setSpan(new fs4(p0c.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int n = e.n();
        this.b0.setText(n > 0 ? wi6.V(null, null, 2131742404, spannableStringBuilder, u95.c(n)) : wi6.V(null, null, 2131742403, spannableStringBuilder));
        if (n > 0) {
            bm.h3(a3dVar, 1000L);
        }
    }

    public final void n1() {
        long j;
        if (this.T == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        boolean z = false;
        boolean z2 = this.T.isAttachedToWindow() && this.T.isLaidOut();
        d4d d4dVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = F.i;
        d4dVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(F.j)) ? false : true, z2);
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
                i95 i95Var = (i95) obj;
                if (!i95Var.e) {
                    long j2 = i95Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.X.setText(r0(2131742532, j));
        }
        this.T.j(this.W, z3, z2);
        long j3 = a9b.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.Z.setText(r0(2131742570, j3));
        }
        this.T.j(this.Y, z4, z2);
        TL_wallet.walletStakingInfo d = u95.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            z = true;
        }
        m1();
        this.T.j(this.a0, z, z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ka9 ka9Var = this.V0;
        if (ka9Var != null) {
            if (z) {
                ka9Var.e();
            }
            return false;
        }
        m7d m7dVar = this.o0;
        if (m7dVar == null || !m7dVar.E) {
            return super.onBackPressed(z);
        }
        if (z) {
            m7dVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        o4d o4dVar = this.y0;
        if (o4dVar != null) {
            o4dVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        pmc s0 = s0();
        if (s0 != null) {
            s0.I0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (u4d.k0.compareAndSet(false, true)) {
            u4d.l0.postRunnable(new gh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, xw7.h4);
        getNotificationCenter().b(this, xw7.E3);
        getNotificationCenter().b(this, xw7.i4);
        getNotificationCenter().b(this, xw7.j4);
        getNotificationCenter().b(this, xw7.s0);
        c F = c.F(this.currentAccount);
        e95 D = F.D();
        this.M0 = D;
        a3d a3dVar = this.O0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(a3dVar)) {
            arrayList.add(a3dVar);
        }
        d33 d33Var = this.c1;
        if (d33Var != null) {
            d33Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.c1 = new d33((Object) F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TLMethod_account_getPassword(), new tc(b), new bbb(this, (byte) 14));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ka9 ka9Var = this.V0;
        if (ka9Var != null) {
            ka9Var.g();
            bm.F2(this.V0);
            this.V0 = null;
        }
        bm.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        x6d x6dVar = this.p0;
        if (x6dVar != null) {
            x6dVar.p();
        }
        g4d g4dVar = this.e;
        if (g4dVar != null) {
            g4dVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        e95 e95Var = this.M0;
        if (e95Var != null) {
            e95Var.d.remove(this.O0);
        }
        Y0();
        o4d o4dVar = this.y0;
        if (o4dVar != null) {
            o4dVar.b(null);
        }
        getNotificationCenter().n(this, xw7.h4);
        getNotificationCenter().n(this, xw7.E3);
        getNotificationCenter().n(this, xw7.i4);
        getNotificationCenter().n(this, xw7.j4);
        getNotificationCenter().n(this, xw7.s0);
        bm.r(this.e0);
        bm.F2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        d33 d33Var = this.c1;
        if (d33Var != null) {
            d33Var.run();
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
        ud6 ud6Var = this.f0;
        if (ud6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ud6Var.getLayoutParams();
            layoutParams.bottomMargin = bm.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ka9 ka9Var = this.V0;
        if (ka9Var != null) {
            ka9Var.g();
            bm.F2(this.V0);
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
        alertDialog$Builder.a.U = bm.W2(wi6.M0(2131746095, null));
        alertDialog$Builder.j(wi6.M0(2131746893, null), new b3d(this));
        alertDialog$Builder.g(wi6.M0(2131751728, null), null);
        int i2 = p0c.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, p0c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.post(new a3d(this, (byte) 15));
        }
        c.F(this.currentAccount).O();
        if (this.M0 != null && c.F(this.currentAccount).R()) {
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
            g4d g4dVar = this.e;
            if (g4dVar != null && this.J0 != null && this.K0 != null) {
                e1(g4dVar.getStickerStyle());
            }
            ud6 ud6Var = this.f0;
            if (ud6Var != null) {
                ud6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            d4d d4dVar = this.T;
            if (d4dVar != null) {
                d4dVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null && dxaVar.getParent() == view) {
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
            frameLayout.addView(this.P0, indexOfChild, o6f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        dxa dxaVar2 = this.simpleActionBar;
        if (dxaVar2 != null) {
            dxaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(bm.M(20.0f));
        }
        getBaseSimpleGlass().p = new jc0(this, (byte) 13);
    }

    public final CharSequence r0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        gp2 gp2Var = new gp2(R.drawable.mini_gram_16, 0);
        gp2Var.d = false;
        spannableStringBuilder.setSpan(gp2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new fs4(p0c.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return wi6.V(null, null, i, spannableStringBuilder);
    }

    public final pmc s0() {
        if (u0()) {
            ks1 ks1Var = this.x0;
            View currentView = ks1Var == null ? null : ks1Var.getCurrentView();
            if (currentView instanceof pmc) {
                return (pmc) currentView;
            }
        }
        return null;
    }

    public final boolean u0() {
        p3d p3dVar;
        if (this.w0 || (p3dVar = this.t0) == null || !p3dVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.t0.getParent();
        za zaVar = this.a;
        return parent == zaVar.f3.m(zaVar.g3.E.size() - 1);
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
        return zaVar != null && (m = zaVar.f3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean w0() {
        p3d p3dVar = this.t0;
        return p3dVar != null && this.a != null && (p3dVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(Context context, kxa kxaVar, View view) {
        c F = c.F(this.currentAccount);
        final g16 L = g16.L(this, view);
        L.d0(0.0f, -bm.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        g16 M = L.M();
        M.b(R.drawable.ic_ab_back, wi6.M0(2131742664, null), new mo1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        wzc wzcVar = new wzc(this, linearLayout, F, L, (byte) 1);
        M.r(scrollView, o6f.o(-1, xw7.U5));
        L.b(R.drawable.wallet_globe, wi6.M0(2131742619, null), new ptc(wzcVar, L, M, (byte) 8), false);
        c8 B = L.B();
        i73 i73Var = F.h;
        String i = i73Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131748448, null));
            spannableStringBuilder.setSpan(new fi6(bm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final wzc wzcVar2 = new wzc(F, new boolean[]{i73Var.f() != null}, B, wzcVar, (byte) 2);
        this.Y0.add(wzcVar2);
        wzcVar.run();
        L.b(R.drawable.wallet_lock, wi6.M0(2131747250, null), new Runnable(this) { // from class: g3d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                g16 g16Var = L;
                s4d s4dVar = this.b;
                s4dVar.getClass();
                switch (b3) {
                    case 0:
                        g16Var.v();
                        s4dVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        g16Var.v();
                        s4dVar.presentFragment(new h7d());
                        break;
                    case 2:
                        g16Var.v();
                        s4dVar.presentFragment(new d9d());
                        break;
                    default:
                        g16Var.v();
                        s4d.O0(s4dVar.getParentActivity(), s4dVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, wi6.M0(2131742550, null), new Runnable(this) { // from class: g3d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                g16 g16Var = L;
                s4d s4dVar = this.b;
                s4dVar.getClass();
                switch (b3) {
                    case 0:
                        g16Var.v();
                        s4dVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        g16Var.v();
                        s4dVar.presentFragment(new h7d());
                        break;
                    case 2:
                        g16Var.v();
                        s4dVar.presentFragment(new d9d());
                        break;
                    default:
                        g16Var.v();
                        s4d.O0(s4dVar.getParentActivity(), s4dVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, wi6.M0(2131742627, null), new Runnable(this) { // from class: g3d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                g16 g16Var = L;
                s4d s4dVar = this.b;
                s4dVar.getClass();
                switch (b32) {
                    case 0:
                        g16Var.v();
                        s4dVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        g16Var.v();
                        s4dVar.presentFragment(new h7d());
                        break;
                    case 2:
                        g16Var.v();
                        s4dVar.presentFragment(new d9d());
                        break;
                    default:
                        g16Var.v();
                        s4d.O0(s4dVar.getParentActivity(), s4dVar.getResourceProvider());
                        break;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, wi6.M0(2131742334, null), new Runnable(this) { // from class: g3d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                g16 g16Var = L;
                s4d s4dVar = this.b;
                s4dVar.getClass();
                switch (b32) {
                    case 0:
                        g16Var.v();
                        s4dVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        g16Var.v();
                        s4dVar.presentFragment(new h7d());
                        break;
                    case 2:
                        g16Var.v();
                        s4dVar.presentFragment(new d9d());
                        break;
                    default:
                        g16Var.v();
                        s4d.O0(s4dVar.getParentActivity(), s4dVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        mxa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(bm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                dxa dxaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                mxa menuOverlay = dxaVar.getMenuOverlay();
                if (menuOverlay != null && kxaVar.getParent() == dxaVar.d) {
                    menuOverlay.f(dxaVar, kxaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new gy0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: f3d
                        public final /* synthetic */ s4d b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            wzc wzcVar3 = wzcVar2;
                            s4d s4dVar = this.b;
                            switch (b5) {
                                case 0:
                                    s4dVar.Y0.remove(wzcVar3);
                                    break;
                                default:
                                    s4dVar.Y0.remove(wzcVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: f3d
            public final /* synthetic */ s4d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                wzc wzcVar3 = wzcVar2;
                s4d s4dVar = this.b;
                switch (b5) {
                    case 0:
                        s4dVar.Y0.remove(wzcVar3);
                        break;
                    default:
                        s4dVar.Y0.remove(wzcVar3);
                        break;
                }
            }
        };
        L.c0();
    }
}
