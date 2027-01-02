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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class szf extends lgf implements fq7 {
    public static Typeface h1;
    public lr1 A0;
    public nzf B0;
    public LinearLayout D0;
    public xo E0;
    public xo F0;
    public c0g G0;
    public View H;
    public izf H0;
    public sz9 I;
    public float I0;
    public boolean J;
    public float J0;
    public rve K0;
    public float L0;
    public e61 M0;
    public e61 N0;
    public b O0;
    public u55 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public ryf V;
    public ValueAnimator V0;
    public czf W;
    public FrameLayout X;
    public zja X0;
    public TextView Y;
    public a19 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public fzf e;
    public TextView e0;
    public boolean e1;
    public dzf f;
    public m6b f0;
    public wz2 f1;
    public boolean g0;
    public fka g1;
    public int h;
    public x76 i0;
    public dzf j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public gzf n;
    public boolean o0;
    public rrf p0;
    public FrameLayout q0;
    public int r;
    public l2g r0;
    public boolean s;
    public u1g s0;
    public float u0;
    public ValueAnimator v0;
    public ryf w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final wq9 w = new wq9(this, 26);
    public final wt3 x = new wt3(this, 3);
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
    public final eyf h0 = new eyf(this, 5);
    public int n0 = 0;
    public String t0 = "";
    public final ogf[] C0 = new ogf[2];
    public final eyf R0 = new eyf(this, 6);
    public final eyf W0 = new eyf(this, 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = h1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface r1 = pm.r1("fonts/rmono.ttf");
            h1 = r1;
            return r1;
        }
        ol.e();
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
    /* JADX WARN: Type inference failed for: r4v4, types: [srf, tyf] */
    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, sjf sjfVar, qjf qjfVar, byte[] bArr, of2 of2Var, ave aveVar) {
        bvd bvdVar;
        qm7[] qm7VarArr;
        View[] viewArr;
        qjf qjfVar2;
        LinearLayout s0;
        if (context == null) {
            return;
        }
        hcd hcdVar = wallettransaction.peer;
        if (((hcdVar instanceof ncd) || (hcdVar instanceof kcd)) && (bvdVar = wallettransaction.nft) != null) {
            cwc cwcVar = bvdVar.gift;
            if (cwcVar instanceof kxc) {
                kxc kxcVar = (kxc) cwcVar;
                bta btaVar = new bta(context, i, 0L, aveVar, null);
                btaVar.j3 = wallettransaction;
                xw7 c = xw7.c(wallettransaction);
                btaVar.Z1.setStatusPill(c != null ? c.e() : null);
                btaVar.p2(kxcVar.slug, kxcVar, null);
                btaVar.show();
                return;
            }
        }
        qm7[] qm7VarArr2 = new qm7[1];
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
        if (sjfVar == null && of2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? tyfVar = new tyf(context, aveVar, arrayList, J, i, rect, viewArr);
            tyfVar.setPosition(i2);
            qm7VarArr = qm7VarArr2;
            tyfVar.setAdapter(new uyf(arrayList, context, aveVar, rect, i, qm7VarArr2));
            qjfVar2 = qjfVar;
            s0 = tyfVar;
        } else {
            qm7VarArr = qm7VarArr2;
            viewArr = viewArr2;
            qjfVar2 = qjfVar;
            s0 = s0(context, i, wallettransaction, sjfVar, qjfVar, bArr, of2Var, aveVar, qm7VarArr, false);
        }
        qm7[] qm7VarArr3 = qm7VarArr;
        vyf vyfVar = new vyf(context, s0, aveVar, s0, viewArr, context);
        qm7VarArr3[0] = vyfVar;
        if ((s0 instanceof srf) && qjfVar2 != null) {
            vyfVar.m(new nsf(qjfVar2, wallettransaction, (byte) 13));
        }
        qm7VarArr3[0].s0(sjfVar != null);
        qm7 qm7Var = qm7VarArr3[0];
        qm7Var.U0 = false;
        qm7Var.show();
    }

    public static void X0(Context context, ave aveVar) {
        ny0 g = s98.g(1, aveVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(16.0f);
        int i = eve.b5;
        Drawable Z = eve.Z(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        frameLayout.setBackground(Z);
        fwe.j(frameLayout, Z, M2, null, aveVar);
        frameLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, f2i.c(-2.0f, -1));
        linearLayout.addView(new x0g(jq7.p2, context, false), f2i.t(jq7.p2, jq7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131742440, null));
        fwe.X(textView, eve.d5, aveVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView i2 = dja.i(linearLayout, textView, f2i.t(-1, -2, 1, 0, 0, 0, 6), context);
        i2.setText(md6.M0(2131742439, null));
        int i3 = eve.t6;
        fwe.X(i2, i3, aveVar);
        i2.setTextSize(1, 14.0f);
        i2.setGravity(17);
        i2.setLineSpacing(pm.M(1.0f), 1.0f);
        linearLayout.addView(i2, f2i.t(-1, -2, 1, 0, 0, 0, 24));
        kzf kzfVar = new kzf(context, aveVar);
        kzfVar.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
        kzfVar.a(R.drawable.wallet_learn_instant, md6.M0(2131742342, null), md6.M0(2131742341, null));
        linearLayout.addView(kzfVar, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        kzf kzfVar2 = new kzf(context, aveVar);
        kzfVar2.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
        kzfVar2.a(R.drawable.wallet_learn_fees, md6.M0(2131742411, null), md6.M0(2131742410, null));
        linearLayout.addView(kzfVar2, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        kzf kzfVar3 = new kzf(context, aveVar);
        kzfVar3.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
        kzfVar3.a(R.drawable.wallet_learn_verified, md6.M0(2131742527, null), md6.M0(2131742526, null));
        linearLayout.addView(kzfVar3, f2i.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        e61 g2 = dja.g(24, aveVar, context, true);
        g2.setText(md6.M0(2131742444, null));
        linearLayout.addView(g2, f2i.t(-1, 48, 1, 0, 0, 0, 0));
        bai.b(g2, 0.02f, 1.1f);
        x76 x76Var = new x76(context, null);
        fwe.X(x76Var, i3, aveVar);
        x76Var.setTextSize(1, 13.0f);
        x76Var.setGravity(17);
        x76Var.setText(j1(md6.M0(2131742267, null), eve.Rc, aveVar, new wg1(context, (byte) 26)));
        linearLayout.addView(x76Var, f2i.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        g.Q = frameLayout;
        ny0[] ny0VarArr = {g};
        ny0VarArr[0].o0(true);
        ny0VarArr[0].D();
        g2.setOnClickListener(new i5(ny0VarArr, (byte) 8));
        ny0VarArr[0].show();
    }

    public static void Y0(int i, ave aveVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, aveVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final qv8 qv8Var, final ave aveVar) {
        final ny0 ny0Var = new ny0(1, aveVar, context, false);
        ny0Var.p0(-12207881);
        ny0Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new rzf());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, f2i.f(-2.0f, -1, 55, pm.M(12.0f), pm.M(30.0f), pm.M(12.0f), pm.M(12.0f) + pm.n));
        qzf qzfVar = new qzf(context, str);
        if (!z) {
            qzfVar.b.setText(md6.M0(2131746031, null));
        }
        linearLayout.addView(qzfVar, f2i.r(jq7.K4, jq7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131742364, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(1.0f), 1.0f);
        linearLayout.addView(textView, f2i.t(-1, -2, 1, 24, 0, 24, 20));
        final e61 e61Var = new e61(null, context, true);
        e61Var.setRoundRadius(24);
        e61Var.setColor(-1);
        e61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new jm2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.M0(2131742525, null));
        } else {
            jm2 jm2Var = new jm2(R.drawable.mini_gram_24, 0);
            jm2Var.c(pm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(jm2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) md6.M0(2131742340, null));
        }
        e61Var.setText(spannableStringBuilder);
        linearLayout.addView(e61Var, f2i.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            e61Var.setVisibility(qv8Var != null ? 0 : 8);
        }
        View m = vd4.m(context, R.drawable.ic_close_white);
        m.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        m.setContentDescription(md6.M0(2131751964, null));
        bai.a(m);
        frameLayout.addView(m, f2i.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        ny0Var.Q = frameLayout;
        ny0Var.w = true;
        ny0Var.w0 = false;
        ny0Var.x0 = false;
        ny0Var.E(-12207881);
        m.setOnClickListener(new ni(ny0Var, (byte) 6));
        qzfVar.f = new cu2(str, (byte) 10);
        ny0Var.show();
        ny0Var.u0(-12207881);
        pm.t3(ny0Var, -12207881, false, null);
        pm.n3(ny0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && ny0Var.getWindow() != null) {
            ny0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        e61Var.setOnClickListener(new View.OnClickListener() { // from class: gyf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                ny0 ny0Var2 = ny0Var;
                if (!z2) {
                    ny0Var2.dismiss();
                    qv8Var.run();
                    return;
                }
                e61 e61Var2 = e61Var;
                if (e61Var2.U) {
                    return;
                }
                e61Var2.setLoading(true);
                lyf lyfVar = new lyf(e61Var2, ny0Var2, aveVar, (byte) 0);
                int i2 = i;
                c F = c.F(i2);
                F.H0(new m0f(i2, lyfVar, F, (byte) 6));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, ave aveVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new ah1(i, aveVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void r1(ogf ogfVar, boolean z) {
        boolean canScrollVertically = ogfVar.canScrollVertically(-1);
        ogfVar.j3.O(z);
        ogfVar.e0();
        if (canScrollVertically) {
            return;
        }
        ogfVar.i3.g1(0, 0);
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
    public static LinearLayout s0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, sjf sjfVar, qjf qjfVar, byte[] bArr, of2 of2Var, ave aveVar, qm7[] qm7VarArr, boolean z) {
        String A;
        String str;
        wyf wyfVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        SpannableString[] spannableStringArr;
        rqe rqeVar;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        ImageView imageView2;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        xyf xyfVar;
        int i3;
        zyf zyfVar;
        final qm7[] qm7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        final ave aveVar2 = aveVar;
        boolean z2 = sjfVar != null;
        final ?? j = s98.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        j.addView(frameLayout, f2i.o(-1, 56));
        int i4 = eve.A6;
        eve.u0(i4, aveVar2);
        int i5 = eve.c6;
        int u0 = eve.u0(i5, aveVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        fwe.s(imageView3, i4, aveVar2, mode);
        km9 d0 = eve.d0(u0, 1, -1);
        bwe M = fwe.M(i5);
        imageView3.setBackground(d0);
        fwe.j(imageView3, d0, null, M, aveVar2);
        imageView3.setContentDescription(md6.M0(2131751964, null));
        frameLayout.addView(imageView3, f2i.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        fwe.s(imageView4, i4, aveVar2, mode);
        km9 d02 = eve.d0(u0, 1, -1);
        bwe M2 = fwe.M(i5);
        imageView4.setBackground(d02);
        fwe.j(imageView4, d02, null, M2, aveVar2);
        imageView4.setContentDescription(md6.M0(2131754834, null));
        imageView4.setVisibility(sjfVar != null ? 8 : 0);
        frameLayout.addView(imageView4, f2i.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, f2i.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        x0g x0gVar = new x0g(jq7.E1, context, z);
        x0gVar.setTag(x0g.class);
        linearLayout2.addView(x0gVar, f2i.t(jq7.E1, jq7.E1, 1, 0, 0, 0, -8));
        wyf wyfVar2 = new wyf(context);
        wyfVar2.setSingleLine(true);
        wyfVar2.setGravity(17);
        wyfVar2.setIncludeFontPadding(false);
        wyfVar2.setTextSize(1, 40.0f);
        wyfVar2.setTypeface(pm.o());
        linearLayout2.addView(wyfVar2, f2i.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i6 = eve.t6;
        fwe.X(textView2, i6, aveVar2);
        linearLayout2.addView(textView2, f2i.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(eve.J(pm.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, f2i.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, f2i.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(md6.M0(2131742424, null));
            vd4.x(textView3, i4, aveVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, f2i.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            bvd bvdVar = wallettransaction.nft;
            vf0 vf0Var = new vf0(context);
            vf0Var.setRoundRadius(pm.M(12.0f));
            vf0Var.setContentDescription(bvdVar.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            fwe.x(vf0Var, mutate, i6, aveVar2, mode);
            vo5 c = al2.c(bvdVar, false);
            if (c != null) {
                vf0Var.m(c, "120_120", mutate, bvdVar);
            } else {
                vf0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(vf0Var, f2i.r(jq7.E1, jq7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(bvdVar.name) ? md6.M0(2131742520, null) : bvdVar.name);
            vd4.x(textView4, i4, aveVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, f2i.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            hcd hcdVar = wallettransaction.peer;
            if (hcdVar == null) {
                str = null;
                if (sjfVar != null) {
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            coa coaVar = new coa(aveVar2, context, false);
                            coaVar.r = false;
                            coaVar.setTextSize(1, 15.0f);
                            fwe.X(coaVar, i4, aveVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i7 = 0;
                            for (int i8 = 25; i7 < i8; i8 = 25) {
                                sb.append("a");
                                i7++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            ute uteVar = new ute();
                            uteVar.a |= 256;
                            spannableString.setSpan(new vte(uteVar, 0), 0, spannableString.length(), 33);
                            coaVar.setText(spannableString);
                            q47 q47Var = new q47(0, false, false, null);
                            q47Var.x = false;
                            q47Var.w = Integer.valueOf(eve.u0(eve.Sl, aveVar2));
                            coaVar.setBackground(q47Var);
                            coaVar.setPadding(pm.M(19.0f), pm.M(6.0f), pm.M(15.0f), pm.M(11.0f));
                            linearLayout2.addView(coaVar, f2i.t(-2, -2, 1, 32, 15, 32, 0));
                            bai.a(coaVar);
                            i2 = 1;
                            wyfVar = wyfVar2;
                            textView = textView2;
                            imageView = imageView4;
                            aveVar2 = aveVar;
                            coaVar.setOnClickListener(new t53(new boolean[]{false}, qm7VarArr, aveVar, coaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            rqe rqeVar2 = new rqe(context, aveVar2);
                            j.addView(rqeVar2, f2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (sjfVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = pm.M(22.0f);
                                int M4 = pm.M(22.0f);
                                int i9 = eve.U6;
                                ShapeDrawable a0 = eve.a0(M3, M4, eve.u0(i9, aveVar2));
                                bwe M5 = fwe.M(i9);
                                frameLayout3.setBackground(a0);
                                fwe.j(frameLayout3, a0, M5, null, aveVar2);
                                final nsf nsfVar = new nsf(textViewArr2, spannableStringArr2, (byte) 14);
                                final Runnable[] runnableArr = new Runnable[1];
                                ave aveVar3 = aveVar2;
                                spannableStringArr = spannableStringArr2;
                                final rl0 rl0Var = new rl0(runnableArr, textViewArr2, i, aveVar3, wallettransaction, strArr2, zArr2, bArr);
                                rqeVar = rqeVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                xyf xyfVar2 = new xyf(context, aveVar3);
                                xyfVar2.setHint(md6.M0(2131742383, null));
                                xyfVar2.setText(strArr2[0]);
                                xyfVar2.setPadding(pm.M(16.0f), pm.M(f), pm.M(64.0f), pm.M(12.0f));
                                int i10 = eve.A6;
                                fwe.X(xyfVar2, i10, aveVar3);
                                bwe K = fwe.K(0.65f, i10);
                                fwe.n(xyfVar2, 1, K.a, -1, 2, K.d, aveVar);
                                aveVar2 = aveVar;
                                xyfVar2.setMaxLines(4);
                                frameLayout3.addView(xyfVar2, f2i.d(-1, -2.0f, jq7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                xyfVar2.addTextChangedListener(new yyf(strArr2, nsfVar, runnableArr, rl0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = j;
                                    xyfVar = xyfVar2;
                                    imageView2 = imageView3;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    bai.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, f2i.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    fwe.s(imageView6, zArr2[0] ? eve.xi : eve.t6, aveVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = eve.c6;
                                    strArr = strArr2;
                                    km9 d03 = eve.d0(eve.u0(i11, aveVar2), 1, -1);
                                    bwe M6 = fwe.M(i11);
                                    imageView6.setBackground(d03);
                                    fwe.j(imageView6, d03, null, M6, aveVar2);
                                    final yh5[] yh5VarArr = new yh5[1];
                                    xyfVar = xyfVar2;
                                    imageView2 = imageView3;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: nyf
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new q91(imageView6, new AtomicBoolean(), zArr3, aveVar2, (byte) 1));
                                            duration.setInterpolator(q33.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            yh5[] yh5VarArr2 = yh5VarArr;
                                            yh5 yh5Var = yh5VarArr2[0];
                                            if (yh5Var != null) {
                                                yh5Var.f(true);
                                                yh5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                yh5 yh5Var2 = new yh5(context, 3);
                                                yh5VarArr2[0] = yh5Var2;
                                                yh5Var2.t();
                                                yh5Var2.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
                                                yh5Var2.v(md6.M0(zArr3[0] ? 2131742371 : 2131742365, null));
                                                yh5Var2.setTranslationY(-(pm.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                yh5Var2.q(1.0f, -pm.M(26.0f));
                                                yh5Var2.s(20.0f);
                                                yh5Var2.u(pm.M(12.0f), pm.M(4.0f), eve.q1(0.25f, -16777216));
                                                frameLayout5.addView(yh5Var2, f2i.e(-1, jq7.d3, 87));
                                                yh5Var2.y();
                                                yh5Var2.u0 = new qi(yh5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            nsfVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            rl0 rl0Var2 = rl0Var;
                                            pm.r(rl0Var2);
                                            pm.i3(rl0Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = j;
                                    viewGroup = frameLayout3;
                                    aveVar2 = aveVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, f2i.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, f2i.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                spannableStringArr = spannableStringArr2;
                                rqeVar = rqeVar2;
                                linearLayout = j;
                                strArr = strArr2;
                                zArr = zArr2;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                xyfVar = null;
                            }
                            e61 g = dja.g(24, aveVar2, context, true);
                            g.setText(md6.M0(2131747363, null));
                            linearLayout.addView(g, f2i.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            rh5 rh5Var = new rh5(linearLayout, wyfVar, textView, qm7VarArr, aveVar2, i, rqeVar, sjfVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new nsf(rh5Var, wallettransactionArr, (byte) 15));
                            rh5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                zyfVar = null;
                            } else {
                                i3 = i;
                                zyf zyfVar2 = new zyf(i3, wallettransactionArr, rh5Var);
                                if (wallettransaction2.preview) {
                                    c F = c.F(i3);
                                    String str2 = wallettransaction2.id;
                                    rq6 rq6Var = new rq6((Object) wallettransaction2, (Object) rh5Var, (Object) wallettransactionArr, (byte) 21);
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
                                                rq6Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        rq6Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        foe foeVar = new foe();
                                        foeVar.id = new ArrayList<>();
                                        foeVar.id.add(str2);
                                        ConnectionsManager.getInstance(F.a).sendRequestTyped(foeVar, new mc(b), new p((Object) F, (Object) rq6Var, (Object) str2, (byte) 15));
                                    }
                                }
                                zyfVar = zyfVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new azf(rh5Var, wallettransactionArr, zyfVar, i3, qjfVar, qm7VarArr, strArr3, zArr3));
                            if (sjfVar != null) {
                                bvd bvdVar2 = wallettransaction2.nft;
                                g.setText(md6.V(null, null, 2131742344, bvdVar2 != null ? TextUtils.isEmpty(bvdVar2.name) ? md6.M0(2131742520, null) : wallettransaction2.nft.name : c.y(Math.abs(wallettransaction2.amount), false)));
                                qm7VarArr2 = qm7VarArr;
                                g.setOnClickListener(new p95(g, xyfVar, sjfVar, strArr3, zArr3, qm7VarArr2, aveVar, (byte) 2));
                            } else {
                                qm7VarArr2 = qm7VarArr;
                                if (of2Var != null) {
                                    g.setText(md6.M0(2131742384, null));
                                    g.setOnClickListener(new ppe(of2Var, qm7VarArr2, (byte) 20));
                                } else {
                                    g.setOnClickListener(new View.OnClickListener() { // from class: myf
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b2 = b;
                                            qm7[] qm7VarArr3 = qm7VarArr2;
                                            switch (b2) {
                                                case 0:
                                                    qm7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    qm7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b2 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: myf
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b22 = b2;
                                    qm7[] qm7VarArr3 = qm7VarArr2;
                                    switch (b22) {
                                        case 0:
                                            qm7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            qm7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new bg(qm7VarArr2, aveVar, i, imageView7, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        coa coaVar2 = new coa(context);
                        coaVar2.setTextSize(1, 15.0f);
                        fwe.X(coaVar2, i4, aveVar2);
                        f = 11.0f;
                        coaVar2.setText(lw3.m(wallettransaction.comment, coaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        coaVar2.setTextIsSelectable(true);
                        q47 q47Var2 = new q47(0, false, false, null);
                        q47Var2.x = false;
                        q47Var2.w = Integer.valueOf(eve.u0(eve.Sl, aveVar2));
                        coaVar2.setBackground(q47Var2);
                        coaVar2.setPadding(pm.M(19.0f), pm.M(9.0f), pm.M(15.0f), pm.M(8.0f));
                        linearLayout2.addView(coaVar2, f2i.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    wyfVar = wyfVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    wyfVar = wyfVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                rqe rqeVar22 = new rqe(context, aveVar2);
                j.addView(rqeVar22, f2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (sjfVar != null) {
                }
                e61 g2 = dja.g(24, aveVar2, context, true);
                g2.setText(md6.M0(2131747363, null));
                linearLayout.addView(g2, f2i.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b3 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                rh5 rh5Var2 = new rh5(linearLayout, wyfVar, textView, qm7VarArr, aveVar2, i, rqeVar, sjfVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new nsf(rh5Var2, wallettransactionArr2, (byte) 15));
                rh5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new azf(rh5Var2, wallettransactionArr2, zyfVar, i3, qjfVar, qm7VarArr, strArr32, zArr32));
                if (sjfVar != null) {
                }
                final byte b22 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: myf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b222 = b22;
                        qm7[] qm7VarArr3 = qm7VarArr2;
                        switch (b222) {
                            case 0:
                                qm7VarArr3[0].dismiss();
                                break;
                            default:
                                qm7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new bg(qm7VarArr2, aveVar, i, imageView72, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            A = hcdVar.address;
        } else {
            A = c.F(i).A();
        }
        str = A;
        if (sjfVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        rqe rqeVar222 = new rqe(context, aveVar2);
        j.addView(rqeVar222, f2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (sjfVar != null) {
        }
        e61 g22 = dja.g(24, aveVar2, context, true);
        g22.setText(md6.M0(2131747363, null));
        linearLayout.addView(g22, f2i.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b32 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        rh5 rh5Var22 = new rh5(linearLayout, wyfVar, textView, qm7VarArr, aveVar2, i, rqeVar, sjfVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new nsf(rh5Var22, wallettransactionArr22, (byte) 15));
        rh5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new azf(rh5Var22, wallettransactionArr22, zyfVar, i3, qjfVar, qm7VarArr, strArr322, zArr322));
        if (sjfVar != null) {
        }
        final byte b222 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: myf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2222 = b222;
                qm7[] qm7VarArr3 = qm7VarArr2;
                switch (b2222) {
                    case 0:
                        qm7VarArr3[0].dismiss();
                        break;
                    default:
                        qm7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new bg(qm7VarArr2, aveVar, i, imageView722, wallettransactionArr22, context, (byte) 5));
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
            return md6.M0(2131742234, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                spannableStringBuilder.append(i % 16 == 0 ? '\n' : ' ');
                spannableStringBuilder.length();
            }
            spannableStringBuilder.append(str.charAt(i));
            if (i % 4 == 3) {
                spannableStringBuilder.length();
            }
        }
        spannableStringBuilder.setSpan(new q1((Object) str, runnable, (byte) 9), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder x0(int i, long j, ave aveVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        jm2 jm2Var = new jm2(R.drawable.wallet_gram_small, 2);
        jm2Var.d = false;
        jm2Var.c(pm.M(16.0f));
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence s = c.F(i).s(j, true);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(s);
            spannableStringBuilder.setSpan(new to4(eve.t6, aveVar), length, spannableStringBuilder.length(), 33);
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
        ryf ryfVar;
        if (this.z0 || (ryfVar = this.w0) == null || !ryfVar.isAttachedToWindow()) {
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
        ryf ryfVar = this.w0;
        return ryfVar != null && this.a != null && (ryfVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(Context context, zja zjaVar, View view) {
        c F = c.F(this.currentAccount);
        final uv5 L = uv5.L(this, view);
        L.d0(0.0f, -pm.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        uv5 M = L.M();
        M.b(R.drawable.ic_ab_back, md6.M0(2131742537, null), new io1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        muf mufVar = new muf((Object) this, (Object) linearLayout, (Object) F, (Object) L, (byte) 4);
        M.r(scrollView, f2i.o(-1, jq7.U5));
        L.b(R.drawable.wallet_globe, md6.M0(2131742492, null), new gmf(mufVar, L, M, (byte) 10), false);
        c8 B = L.B();
        y33 y33Var = F.h;
        String i = y33Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new hc6(pm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final muf mufVar2 = new muf((Object) F, (Object) new boolean[]{y33Var.f() != null}, (Object) B, (Object) mufVar, (byte) 5);
        this.b1.add(mufVar2);
        mufVar.run();
        L.b(R.drawable.wallet_lock, md6.M0(2131747189, null), new Runnable(this) { // from class: kyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                uv5 uv5Var = L;
                szf szfVar = this.b;
                szfVar.getClass();
                switch (b3) {
                    case 0:
                        uv5Var.v();
                        szfVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        uv5Var.v();
                        szfVar.presentFragment(new f2g());
                        break;
                    case 2:
                        uv5Var.v();
                        szfVar.presentFragment(new n51((byte) 1));
                        break;
                    default:
                        uv5Var.v();
                        szf.X0(szfVar.getParentActivity(), szfVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, md6.M0(2131742423, null), new Runnable(this) { // from class: kyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                uv5 uv5Var = L;
                szf szfVar = this.b;
                szfVar.getClass();
                switch (b3) {
                    case 0:
                        uv5Var.v();
                        szfVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        uv5Var.v();
                        szfVar.presentFragment(new f2g());
                        break;
                    case 2:
                        uv5Var.v();
                        szfVar.presentFragment(new n51((byte) 1));
                        break;
                    default:
                        uv5Var.v();
                        szf.X0(szfVar.getParentActivity(), szfVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, md6.M0(2131742500, null), new Runnable(this) { // from class: kyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                uv5 uv5Var = L;
                szf szfVar = this.b;
                szfVar.getClass();
                switch (b32) {
                    case 0:
                        uv5Var.v();
                        szfVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        uv5Var.v();
                        szfVar.presentFragment(new f2g());
                        break;
                    case 2:
                        uv5Var.v();
                        szfVar.presentFragment(new n51((byte) 1));
                        break;
                    default:
                        uv5Var.v();
                        szf.X0(szfVar.getParentActivity(), szfVar.getResourceProvider());
                        break;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, md6.M0(2131742207, null), new Runnable(this) { // from class: kyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                uv5 uv5Var = L;
                szf szfVar = this.b;
                szfVar.getClass();
                switch (b32) {
                    case 0:
                        uv5Var.v();
                        szfVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        uv5Var.v();
                        szfVar.presentFragment(new f2g());
                        break;
                    case 2:
                        uv5Var.v();
                        szfVar.presentFragment(new n51((byte) 1));
                        break;
                    default:
                        uv5Var.v();
                        szf.X0(szfVar.getParentActivity(), szfVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        bka simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(pm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                sja sjaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                bka menuOverlay = sjaVar.getMenuOverlay();
                if (menuOverlay != null && zjaVar.getParent() == sjaVar.d) {
                    menuOverlay.h(sjaVar, zjaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new cy0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: jyf
                        public final /* synthetic */ szf b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            muf mufVar3 = mufVar2;
                            szf szfVar = this.b;
                            switch (b5) {
                                case 0:
                                    szfVar.b1.remove(mufVar3);
                                    break;
                                default:
                                    szfVar.b1.remove(mufVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: jyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                muf mufVar3 = mufVar2;
                szf szfVar = this.b;
                switch (b5) {
                    case 0:
                        szfVar.b1.remove(mufVar3);
                        break;
                    default:
                        szfVar.b1.remove(mufVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        i4h.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        fvd d = l65.e(this.currentAccount).d();
        if (d == null || d.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            k65 k65Var = new k65();
            k65Var.action = dcd.b;
            wallettransaction.peer = k65Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = d.pending_ton;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            V0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        String str;
        int i;
        fvd d = l65.e(this.currentAccount).d();
        if (d == null || d.staked <= 0) {
            mfi.i(getParentActivity(), this.currentAccount, getResourceProvider(), new eyf(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        ave resourceProvider = getResourceProvider();
        eyf eyfVar = new eyf(this, (byte) 10);
        eyf eyfVar2 = new eyf(this, (byte) 11);
        fvd d2 = l65.e(i2).d();
        if (d2 == null) {
            return;
        }
        ny0 j = qm8.j(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout h = mfi.h(2131742270, resourceProvider, parentActivity);
        frameLayout.addView(h, f2i.c(-2.0f, -1));
        rqe rqeVar = new rqe(parentActivity, resourceProvider);
        rqeVar.g(md6.M0(2131742287, null), mfi.j(i2, mfi.f(mfi.d(d2.staked), false), d2.staked, false, resourceProvider), null, null);
        if (TLObject.hasFlag(d2.flags, 16)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mfi.f(mfi.e(d2.earned_total, true), false));
            if (d2.earned_total > 0) {
                spannableStringBuilder.setSpan(new to4(eve.dk, resourceProvider), 1, spannableStringBuilder.length(), 33);
            }
            rqeVar.g(md6.M0(2131742293, null), mfi.j(i2, spannableStringBuilder, d2.earned_total, false, resourceProvider), null, null);
        }
        rqeVar.g(md6.M0(2131742290, null), md6.a0(null, null, 2131742299, mfi.b(d2.apr)), null, null);
        if (TLObject.hasFlag(d2.flags, 4) && d2.daily_profit > 0) {
            String M0 = md6.M0(2131742292, null);
            long j2 = d2.daily_profit;
            rqeVar.g(M0, mfi.j(i2, mfi.f(mfi.e(j2, false), false), j2, true, resourceProvider), null, null);
        }
        if (TLObject.hasFlag(d2.flags, 8) && d2.monthly_profit > 0) {
            String M02 = md6.M0(2131742291, null);
            long j3 = d2.monthly_profit;
            rqeVar.g(M02, mfi.j(i2, mfi.f(mfi.e(j3, false), false), j3, true, resourceProvider), null, null);
        }
        h.addView(rqeVar, f2i.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (d2.halted) {
            i = 2131742306;
        } else {
            if (!d2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    fwe.X(textView, eve.t6, resourceProvider);
                    textView.setText(str);
                    h.addView(textView, f2i.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (d2.halted) {
                    LinearLayout n = vd4.n(parentActivity, 0);
                    h.addView(n, f2i.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    e61 e61Var = new e61(resourceProvider, parentActivity, true);
                    byte b = 24;
                    e61Var.setRoundRadius(24);
                    int i3 = eve.fk;
                    e61Var.setColor(eve.u0(i3, resourceProvider));
                    e61Var.i(mfi.k(eve.u0(i3, resourceProvider), md6.M0(2131742275, null), false), false, true);
                    e61Var.setOnClickListener(new ppe(j, eyfVar, (byte) 23));
                    n.addView(e61Var, f2i.m(1.0f, 0, 48, 0, d2.deposits_closed ? 0 : 5, 0));
                    if (!d2.deposits_closed) {
                        e61 e61Var2 = new e61(resourceProvider, parentActivity, true);
                        e61Var2.setRoundRadius(24);
                        e61Var2.i(mfi.k(eve.u0(eve.xi, resourceProvider), md6.M0(2131742282, null), true), false, true);
                        e61Var2.setOnClickListener(new ppe(j, eyfVar2, b));
                        n.addView(e61Var2, f2i.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    h.setPadding(h.getPaddingLeft(), h.getPaddingTop(), h.getPaddingRight(), pm.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                fwe.s(imageView, eve.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i4 = eve.c6;
                km9 d0 = eve.d0(eve.u0(i4, resourceProvider), 1, -1);
                bwe M = fwe.M(i4);
                imageView.setBackground(d0);
                fwe.j(imageView, d0, null, M, resourceProvider);
                imageView.setContentDescription(md6.M0(2131751964, null));
                imageView.setOnClickListener(new ni(j, (byte) 8));
                frameLayout.addView(imageView, f2i.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                j.Q = frameLayout;
                j.show();
            }
            i = 2131742317;
        }
        str = md6.M0(i, null);
        if (str != null) {
        }
        if (d2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        fwe.s(imageView2, eve.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i42 = eve.c6;
        km9 d02 = eve.d0(eve.u0(i42, resourceProvider), 1, -1);
        bwe M2 = fwe.M(i42);
        imageView2.setBackground(d02);
        fwe.j(imageView2, d02, null, M2, resourceProvider);
        imageView2.setContentDescription(md6.M0(2131751964, null));
        imageView2.setOnClickListener(new ni(j, (byte) 8));
        frameLayout.addView(imageView2, f2i.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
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
        e61 e61Var = this.N0;
        if (e61Var.U) {
            return;
        }
        e61Var.setLoading(true);
        boolean z = false;
        F.H0(new xa1((Object) F, (Object) new qe9(this, F, (byte) 29), z, z, (byte) 3));
    }

    public final void N0(String str, c cVar, uv5 uv5Var, LinearLayout linearLayout, upb upbVar) {
        if (upbVar == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setText(upbVar.currency);
        c8Var.setSubtext(!TextUtils.isEmpty(upbVar.translatedTitle) ? upbVar.translatedTitle : upbVar.title);
        boolean equals = TextUtils.equals(str, upbVar.currency);
        c8Var.b.setPadding(0, 0, pm.M(equals ? 42.0f : 0.0f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new zy4(cVar, upbVar, uv5Var, (byte) 25));
        linearLayout.addView(c8Var, f2i.o(jq7.d3, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, uv5 uv5Var) {
        upb upbVar;
        szf szfVar;
        ArrayList<upb> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        iqd f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                fl4 fl4Var = new fl4(getParentActivity(), getResourceProvider());
                fl4Var.setIsSingleCell(true);
                fl4Var.setViewType(31);
                linearLayout2.addView(fl4Var, f2i.o(jq7.d3, -2));
            }
            return;
        }
        y33 y33Var = cVar2.h;
        y33Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        iqd f2 = y33Var.f();
        upb upbVar2 = null;
        if (f2 == null || (arrayList = f2.rates) == null) {
            upbVar = null;
        } else {
            int size = arrayList.size();
            upbVar = null;
            int i2 = 0;
            while (i2 < size) {
                upb upbVar3 = arrayList.get(i2);
                i2++;
                upb upbVar4 = upbVar3;
                if (upbVar4 != null) {
                    if (TextUtils.equals(upbVar4.currency, "USD")) {
                        upbVar2 = upbVar4;
                    } else if (TextUtils.equals(upbVar4.currency, "EUR")) {
                        upbVar = upbVar4;
                    }
                }
            }
        }
        if (upbVar2 == null) {
            upbVar2 = y33.e();
        }
        arrayList2.add(upbVar2);
        if (upbVar != null) {
            arrayList2.add(upbVar);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(y33Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    y33.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            y33.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
            y33.a(linkedHashSet, (String) rd7.w1(y33Var.a).r4.g0.g);
            y33.c(linkedHashSet, md6.D0().y);
            y33.c(linkedHashSet, md6.D0().z);
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<upb> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            upb upbVar5 = arrayList3.get(i3);
                            i3++;
                            upb upbVar6 = upbVar5;
                            if (upbVar6 != null && TextUtils.equals(upbVar6.currency, str)) {
                                arrayList2.add(upbVar6);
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
            upb upbVar7 = (upb) arrayList2.get(i4);
            if (upbVar7 != null && hashSet.add(upbVar7.currency)) {
                N0(g, cVar2, uv5Var, linearLayout2, upbVar7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            szfVar = this;
        } else {
            szfVar = this;
            linearLayout2.addView(new l8(getParentActivity(), szfVar.resourceProvider), f2i.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            upb upbVar8 = f.rates.get(i5);
            if (upbVar8 != null && !hashSet.contains(upbVar8.currency)) {
                szfVar.N0(g, cVar, uv5Var, linearLayout2, upbVar8);
            }
            i5++;
            szfVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            rd7.w1(i).e2().Q(z1, null, new ur0(i, (Object) new iyf(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new m76((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
                return;
            }
            pm.h3(new eyf(this, (byte) 18));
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
        ave resourceProvider = getResourceProvider();
        Pattern pattern = ajf.a;
        vif vifVar = new vif(parentActivity, str, resourceProvider, true, i);
        t6e t6eVar = new t6e();
        bzb bzbVar = new bzb();
        bzbVar.username = str;
        t6eVar.collectible = bzbVar;
        ConnectionsManager.getInstance(i).sendRequest(t6eVar, new l45(vifVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        ogf ogfVar = this.C0[0];
        if (ogfVar == null || !ogfVar.K || (bVar = this.O0) == null || bVar.l || bVar.i || ogfVar.i3.M0() < ogfVar.j3.H.size() - 3) {
            return;
        }
        this.O0.i();
    }

    public final CharSequence T0(int i) {
        xo xoVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                xoVar = this.E0;
                f = 100.0f;
            } else {
                xoVar = this.F0;
                f = 50.0f;
            }
            hc6 hc6Var = new hc6(pm.M(f), xoVar);
            hc6Var.a(eve.q1(0.45f, -1), eve.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(hc6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (l65.e(this.currentAccount).j()) {
            sr2.u(null, 2131742274, d41.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new q3g(z));
        }
    }

    public final void W0(bvd bvdVar) {
        cwc cwcVar = bvdVar.gift;
        byte b = 4;
        String str = null;
        if (cwcVar instanceof kxc) {
            kxc kxcVar = (kxc) cwcVar;
            bta btaVar = new bta(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            btaVar.g3 = bvdVar;
            if (this.s0 != null) {
                btaVar.h3 = new mlf(this, kxcVar, bvdVar, b);
                btaVar.i3 = new u38(this, bvdVar, (byte) 28);
            }
            btaVar.p2(kxcVar.slug, kxcVar, null);
            showDialog(btaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        ave resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = ajf.l(yhf.w0, bvdVar);
            byte b2 = 2;
            boolean z = false;
            if (l != null) {
                int i = yhf.w0;
                vif vifVar = new vif(parentActivity, l, resourceProvider, z, i);
                t6e t6eVar = new t6e();
                bzb bzbVar = new bzb();
                bzbVar.username = l;
                t6eVar.collectible = bzbVar;
                ConnectionsManager.getInstance(i).sendRequest(t6eVar, new l45(vifVar, b2));
                return;
            }
            int i2 = eve.U6;
            int u0 = eve.u0(i2, resourceProvider);
            int i3 = eve.A6;
            eve.u0(i3, resourceProvider);
            r71 r71Var = new r71(parentActivity, z, 1, resourceProvider, (byte) 3);
            r71Var.d0 = i2;
            r71Var.p0(u0);
            r71Var.E(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(pm.M(12.0f), pm.M(28.0f), pm.M(12.0f), pm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            vf0 vf0Var = new vf0(parentActivity);
            vf0Var.setRoundRadius(pm.M(12.0f));
            vf0Var.setContentDescription(bvdVar.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i4 = eve.t6;
            fwe.x(vf0Var, mutate, i4, resourceProvider, PorterDuff.Mode.SRC_IN);
            vo5 c = al2.c(bvdVar, false);
            if (c != null) {
                vf0Var.m(c, "120_120", mutate, bvdVar);
            } else {
                vf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(vf0Var, f2i.r(jq7.E1, jq7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(bvdVar.name) ? md6.M0(2131742520, null) : bvdVar.name);
            vd4.x(textView, i3, resourceProvider, 1, 17.0f);
            int i5 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, f2i.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(bvdVar.description);
            fwe.X(textView2, i4, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(bvdVar.description) ? 8 : 0);
            linearLayout.addView(textView2, f2i.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, f2i.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i6 = 0;
            while (i6 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i5);
                int M = pm.M(16.0f);
                int i7 = eve.X5;
                int u02 = eve.u0(i7, resourceProvider);
                int i8 = eve.c6;
                int u03 = eve.u0(i8, resourceProvider);
                km9 h0 = eve.h0(M, M, M, M, u02, u03, u03);
                bwe M2 = fwe.M(i7);
                bwe M3 = fwe.M(i8);
                linearLayout3.setBackground(h0);
                fwe.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = md6.M0(i6 == 0 ? 2131742242 : 2131742346, str);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i6 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i9 = eve.A6;
                fwe.s(imageView, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, f2i.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                vd4.x(textView3, i9, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, f2i.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, f2i.m(1.0f, 0, -1, i6 == 0 ? 0 : 4, i6 == 0 ? 4 : 0, 0));
                i6++;
                f = f2;
                i5 = 17;
                str = null;
            }
            ArrayList<avd> arrayList = bvdVar.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                rqe rqeVar = new rqe(parentActivity, resourceProvider);
                int M4 = pm.M(10.0f);
                int i10 = eve.X5;
                ShapeDrawable Z = eve.Z(M4, eve.u0(i10, resourceProvider));
                bwe M5 = fwe.M(i10);
                rqeVar.setBackground(Z);
                fwe.j(rqeVar, Z, M5, null, resourceProvider);
                ArrayList<avd> arrayList2 = bvdVar.attributes;
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    avd avdVar = arrayList2.get(i11);
                    i11++;
                    avd avdVar2 = avdVar;
                    rqeVar.g(avdVar2.trait_type, avdVar2.value, null, null);
                }
                linearLayout.addView(rqeVar, f2i.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            e61 e61Var = new e61(resourceProvider, parentActivity, true);
            e61Var.setRoundRadius(24);
            e61Var.setText(md6.M0(2131742406, null));
            linearLayout.addView(e61Var, f2i.o(-1, 48));
            r71Var.Q = scrollView;
            r71Var.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new ppe(r71Var, bvdVar, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new t4f(parentActivity, (byte) 5));
            e61Var.setOnClickListener(new t4f(r71Var, (byte) 6));
            r71Var.show();
            r71Var.E(u0);
            pm.t3(r71Var, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() == null || this.Y0 != null || this.X0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.Y0 = a19.k(this, this.X0, new vb((byte) 14), new iyf(this, (byte) 3), new eyf(this, (byte) 14));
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
            this.A0.n(false);
        }
        if (!z2 || this.u0 == f) {
            c1(f);
            this.A0.n(false);
        } else {
            this.q0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
            this.v0 = ofFloat;
            ofFloat.setDuration(250L);
            this.v0.setInterpolator(q33.h);
            this.v0.addUpdateListener(new hyf(this, (byte) 0));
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
        int round = Math.round(pm.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        u1g u1gVar = this.s0;
        return (u1gVar == null || !u1gVar.t0) && super.canBeginSlide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        i1();
        nzf nzfVar = this.B0;
        if (nzfVar != null) {
            nzfVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        ogf[] ogfVarArr = this.C0;
        final byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        ogfVarArr[0] = null;
        byte b2 = 1;
        ogfVarArr[1] = null;
        u55 u55Var = this.P0;
        boolean z = (u55Var == null || u55Var.a.isEmpty()) ? false : true;
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        } else if (this.Q0) {
            this.n0 = 1;
        }
        u1g u1gVar = this.s0;
        if (u1gVar != null) {
            u1gVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        ozf ozfVar = new ozf(this, context);
        ozfVar.addView(createView, f2i.c(-1.0f, -1));
        this.fragmentView = ozfVar;
        fwe.h(eve.U6, getResourceProvider(), ozfVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        yja E = this.simpleActionBar.E();
        final byte b3 = 2;
        zja a = E.a(2, R.drawable.scan_qr);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: cyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                szf szfVar = this.b;
                switch (b4) {
                    case 0:
                        szfVar.a1();
                        break;
                    case 1:
                        szfVar.presentFragment(new mef(6, null));
                        break;
                    case 2:
                        szfVar.K0();
                        break;
                    case 3:
                        szfVar.L0();
                        break;
                    default:
                        szfVar.M0();
                        break;
                }
            }
        });
        zja a2 = E.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new zy4(this, context, a2, (byte) 26));
        ryf ryfVar = new ryf(this, context, b2);
        this.V = ryfVar;
        ryfVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(4.0f));
        czf czfVar = new czf(this, context);
        this.W = czfVar;
        czfVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new eyf(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(md6.M0(2131742209, null));
        this.X = t0(this.Y, new eyf(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = t0(textView2, new eyf(this, objArr5 == true ? 1 : 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = t0(textView3, new eyf(this, b2));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = t0(textView4, new eyf(this, b3));
        final byte b4 = 3;
        final byte b5 = 4;
        this.f0 = new m6b(context, getResourceProvider(), new eyf(this, b4), new eyf(this, b5));
        this.V.addView(this.W, f2i.c(-2.0f, -1));
        x76 x76Var = new x76(context, null);
        this.i0 = x76Var;
        this.k0 = false;
        x76Var.setAlpha(0.0f);
        x76 x76Var2 = this.i0;
        int i = eve.t6;
        fwe.X(x76Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(md6.M0(2131742267, null), eve.Rc, this.resourceProvider, new wg1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, f2i.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        dzf dzfVar = new dzf(this, context, objArr4 == true ? 1 : 0);
        this.j0 = dzfVar;
        dzfVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = eve.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = eve.c6;
        km9 X = eve.X(themedColor, eve.s(themedColor2, getThemedColor(i3)), 16, 16);
        bwe M = fwe.M(i2);
        bwe p = fwe.p(i2, i3);
        ave resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        fwe.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, f2i.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = pm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new ezf());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.m0.addView(imageView, f2i.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        fwe.X(textView5, eve.k7, this.resourceProvider);
        s98.l(16.0f, 1, 2131742367, textView5, null);
        this.m0.addView(textView5, f2i.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.m0.setOnClickListener(new View.OnClickListener(this) { // from class: cyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                szf szfVar = this.b;
                switch (b42) {
                    case 0:
                        szfVar.a1();
                        break;
                    case 1:
                        szfVar.presentFragment(new mef(6, null));
                        break;
                    case 2:
                        szfVar.K0();
                        break;
                    case 3:
                        szfVar.L0();
                        break;
                    default:
                        szfVar.M0();
                        break;
                }
            }
        });
        bai.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, f2i.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, f2i.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        sz9 sz9Var = new sz9(this, context);
        this.I = sz9Var;
        sz9Var.setClipChildren(false);
        this.I.setClipToPadding(false);
        fzf fzfVar = new fzf(this, context);
        this.e = fzfVar;
        fzfVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: cyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                szf szfVar = this.b;
                switch (b42) {
                    case 0:
                        szfVar.a1();
                        break;
                    case 1:
                        szfVar.presentFragment(new mef(6, null));
                        break;
                    case 2:
                        szfVar.K0();
                        break;
                    case 3:
                        szfVar.L0();
                        break;
                    default:
                        szfVar.M0();
                        break;
                }
            }
        });
        this.a.H2.b.add(this.x);
        dzf dzfVar2 = new dzf(this, context, (byte) 1);
        this.f = dzfVar2;
        dzfVar2.setImportantForAccessibility(2);
        gzf gzfVar = new gzf(this, context);
        this.n = gzfVar;
        gzfVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, f2i.c(-2.0f, -1));
        ozfVar.addView(this.n, f2i.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(hif.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        byte b7 = 23;
        rve rveVar = new rve(b7, context, this);
        this.K0 = rveVar;
        rveVar.setOrientation(0);
        this.K0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        e61 e61Var = new e61(this.resourceProvider, context, true);
        e61Var.setRoundRadius(24);
        this.M0 = e61Var;
        e61Var.setText(md6.M0(2131742549, null));
        this.K0.addView(this.M0, f2i.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: cyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                szf szfVar = this.b;
                switch (b42) {
                    case 0:
                        szfVar.a1();
                        break;
                    case 1:
                        szfVar.presentFragment(new mef(6, null));
                        break;
                    case 2:
                        szfVar.K0();
                        break;
                    case 3:
                        szfVar.L0();
                        break;
                    default:
                        szfVar.M0();
                        break;
                }
            }
        });
        e61 e61Var2 = new e61(this.resourceProvider, context, true);
        e61Var2.setRoundRadius(24);
        this.N0 = e61Var2;
        e61Var2.setText(md6.M0(2131742345, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: cyf
            public final /* synthetic */ szf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                szf szfVar = this.b;
                switch (b42) {
                    case 0:
                        szfVar.a1();
                        break;
                    case 1:
                        szfVar.presentFragment(new mef(6, null));
                        break;
                    case 2:
                        szfVar.K0();
                        break;
                    case 3:
                        szfVar.L0();
                        break;
                    default:
                        szfVar.M0();
                        break;
                }
            }
        });
        this.K0.addView(this.N0, f2i.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        u1g u1gVar2 = new u1g(this, this.e, new lq8(this, ozfVar, objArr3 == true ? 1 : 0, (byte) 22), null);
        this.s0 = u1gVar2;
        ozfVar.addView(u1gVar2, f2i.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new ryf(this, context, objArr2 == true ? 1 : 0);
        byte b8 = 12;
        lr1 lr1Var = new lr1(this, context, this.resourceProvider, b8);
        this.A0 = lr1Var;
        lr1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new qo0(b8, context, this));
        this.glassEngine.c(this.A0);
        rrf m = this.A0.m(-2, true);
        this.p0 = m;
        m.i(i, eve.A6, i, i3, i2);
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        en0 m2 = n3h.m(this.resourceProvider);
        rrf rrfVar = this.p0;
        zm0 c = baseSimpleGlass.c.c(rrfVar, null, false);
        c.q(m2);
        c.s(pm.M(20.0f));
        rrfVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(pm.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        l2g l2gVar = new l2g(context, this.p0, this.resourceProvider, new iyf(this, objArr == true ? 1 : 0), new iyf(this, (byte) 1), new iyf(this, b3));
        this.r0 = l2gVar;
        l2gVar.setClipChildren(false);
        l2g l2gVar2 = this.r0;
        zm0 c2 = baseSimpleGlass.c.c(l2gVar2, null, false);
        c2.q(m2);
        c2.s(pm.M(20.0f));
        l2gVar2.y = c2;
        l2gVar2.invalidate();
        this.q0.addView(this.r0, f2i.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        u1g u1gVar3 = this.s0;
        viewGroup.addView(frameLayout4, u1gVar3 != null ? viewGroup.indexOfChild(u1gVar3) : viewGroup.getChildCount(), f2i.e(-1, 40, 48));
        b1(this.o0);
        u55 u55Var2 = this.P0;
        if (u55Var2 != null) {
            this.s0.a0(u55Var2);
        }
        this.a.l(new uha(this, b7));
        jgf jgfVar = this.a.j3;
        jgfVar.r = false;
        jgfVar.O(false);
        nzf nzfVar2 = new nzf(this);
        this.B0 = nzfVar2;
        nzfVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new eyf(this, (byte) 15));
        this.a.post(new eyf(this, (byte) 16));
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        jgf jgfVar;
        if (i2 == this.currentAccount) {
            if (i == jq7.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == jq7.E3) {
                x1();
                return;
            }
            if (i == jq7.k4) {
                v1();
                return;
            }
            byte b = 0;
            if (i == jq7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof oed) {
                        this.d1 = true;
                        this.e1 = ((oed) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 == null || (jgfVar = zaVar2.j3) == null) {
                            return;
                        }
                        jgfVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new ywd(), new mc(b), new kxa(this, (byte) 15));
                return;
            }
            if (i != jq7.j4 || objArr.length <= 0) {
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

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(zef.m(this.V));
        this.h = arrayList.size();
        dzf dzfVar = this.f;
        zef zefVar = new zef(-4);
        zefVar.c = dzfVar;
        zefVar.A = -1;
        zefVar.e = true;
        arrayList.add(zefVar);
        arrayList.add(zef.m(this.K0));
        boolean z = this.f0 != null && e1();
        this.g0 = z;
        if (z) {
            l65 e = l65.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.j());
            arrayList.add(zef.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = md6.M0(2131742342, null);
            String M02 = md6.M0(2131742341, null);
            int i = jzf.b;
            zef M = zef.M(jzf.class);
            M.k = R.drawable.wallet_learn_instant;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = md6.M0(2131742411, null);
            String M04 = md6.M0(2131742410, null);
            zef M2 = zef.M(jzf.class);
            M2.k = R.drawable.wallet_learn_fees;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = md6.M0(2131742527, null);
            String M06 = md6.M0(2131742526, null);
            zef M3 = zef.M(jzf.class);
            M3.k = R.drawable.wallet_learn_verified;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(zef.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(zef.k(this.l0));
            }
            arrayList.add(zef.r(this.w0, true));
        }
        x76 x76Var = this.i0;
        if (x76Var != null) {
            this.k0 = false;
            x76Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final boolean e1() {
        fvd d = l65.e(this.currentAccount).d();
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
            l2g l2gVar = this.r0;
            if (l2gVar != null) {
                l2gVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, q33.h);
                    return;
                }
                return;
            }
            this.a.I0();
            p0(true);
            eyf eyfVar = this.W0;
            pm.r(eyfVar);
            if (j > 0) {
                pm.i3(eyfVar, j + 260);
            }
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131742264, null);
    }

    public final void g1(uv5 uv5Var, View view) {
        bka simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null) {
            uv5Var.c0();
            return;
        }
        simpleMenuOverlay.setOutlineProvider(null);
        simpleMenuOverlay.setTranslationZ(pm.M(20.0f));
        fka fkaVar = this.g1;
        if (fkaVar == null || fkaVar.H != simpleMenuOverlay) {
            fkaVar = new fka(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new ph0(this, (byte) 7));
            float O = pm.O(3.33f);
            float M = pm.M(4.0f);
            float M2 = pm.M(11.0f);
            fkaVar.J = O;
            fkaVar.K = M;
            fkaVar.L = M2;
            this.g1 = fkaVar;
        }
        bka bkaVar = fkaVar.H;
        if (!bkaVar.L) {
            if (bkaVar.g(fkaVar)) {
                bkaVar.a(false);
            }
            fkaVar.M = view;
            if (!fkaVar.f) {
                fkaVar.e = view;
            }
            ViewGroup viewGroup = uv5Var.H;
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), TLObject.FLAG_31), 0);
            int M3 = pm.M(6.0f) + viewGroup.getMeasuredHeight();
            bkaVar.c(((View) bkaVar.getParent()).getHeight());
            bkaVar.b(view);
            float f = bkaVar.r0;
            float[] fArr = bkaVar.t0;
            float height = f - (fArr[1] + view.getHeight());
            fkaVar.N = height < ((float) M3) && fArr[1] - ((float) bkaVar.q0) > height;
            uv5Var.G0 = bkaVar;
            uv5Var.H0 = fkaVar;
            uv5Var.c0();
        }
        View view2 = this.fragmentView;
        if (view2 instanceof ozf) {
            ozf ozfVar = (ozf) view2;
            ozfVar.Q();
            ozfVar.c0 = uv5Var;
            ozfVar.d0 = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
        u55 u55Var;
        Object obj = zefVar.H;
        if (obj instanceof bvd) {
            W0((bvd) obj);
            return;
        }
        if (zefVar.d == -10001 && (u55Var = this.P0) != null) {
            u55Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) zefVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void h1() {
        this.Q0 = false;
        l2g l2gVar = this.r0;
        if (l2gVar != null) {
            l2gVar.b(false);
        }
        this.n0 = 0;
        lr1 lr1Var = this.A0;
        if (lr1Var != null) {
            lr1Var.setPosition(0);
        }
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        bvd bvdVar;
        final String l;
        u1g u1gVar;
        final byte b = 1;
        if ((view instanceof k1g) && (u1gVar = this.s0) != null) {
            u1gVar.T((k1g) view);
            return true;
        }
        final byte b2 = 0;
        if (view instanceof al2) {
            Object obj = zefVar.H;
            if ((obj instanceof bvd) && (l = ajf.l(this.currentAccount, (bvdVar = (bvd) obj))) != null) {
                final String r = tm6.r(rd7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                uv5 K = uv5.K(this, view);
                K.b(R.drawable.msg_mention, md6.M0(2131750432, null), new Runnable(this) { // from class: oyf
                    public final /* synthetic */ szf b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        String str = l;
                        szf szfVar = this.b;
                        switch (b3) {
                            case 0:
                                szfVar.R0(str);
                                break;
                            case 1:
                                pm.g(str);
                                d41.b0(szfVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = szfVar.getParentActivity();
                                ave resourceProvider = szfVar.getResourceProvider();
                                String str2 = l;
                                szfVar.showDialog(new lda(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_link, md6.M0(2131751685, null), new Runnable(this) { // from class: oyf
                    public final /* synthetic */ szf b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        String str = r;
                        szf szfVar = this.b;
                        switch (b3) {
                            case 0:
                                szfVar.R0(str);
                                break;
                            case 1:
                                pm.g(str);
                                d41.b0(szfVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = szfVar.getParentActivity();
                                ave resourceProvider = szfVar.getResourceProvider();
                                String str2 = r;
                                szfVar.showDialog(new lda(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                final byte b3 = 2;
                K.b(R.drawable.msg_share, md6.M0(2131744982, null), new Runnable(this) { // from class: oyf
                    public final /* synthetic */ szf b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        String str = r;
                        szf szfVar = this.b;
                        switch (b32) {
                            case 0:
                                szfVar.R0(str);
                                break;
                            case 1:
                                pm.g(str);
                                d41.b0(szfVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = szfVar.getParentActivity();
                                ave resourceProvider = szfVar.getResourceProvider();
                                String str2 = r;
                                szfVar.showDialog(new lda(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.menu_transfer, md6.M0(2131742242, null), new nsf(this, bvdVar, (byte) 16), false);
                g1(K, view);
                return true;
            }
        }
        return false;
    }

    public final void i1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        fzf fzfVar = this.e;
        if (fzfVar != null) {
            fzfVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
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
        l65.e(this.currentAccount).k(false);
        v1();
        u55 u55Var = this.P0;
        if (u55Var != null && !u55Var.h && !u55Var.i && u55Var.m == null) {
            u55Var.f();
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
        fzf fzfVar = this.e;
        sz9 sz9Var = this.I;
        Matrix matrix = this.L;
        if (fzfVar.g(sz9Var, matrix)) {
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
            sz9 sz9Var2 = this.I;
            int[] iArr = this.S;
            sz9Var2.getLocationInWindow(iArr);
            View view = this.H;
            int[] iArr2 = this.R;
            view.getLocationInWindow(iArr2);
            this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float f4 = op1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float V1 = pm.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                float[] fArr3 = this.Q;
                fArr3[i5] = V1;
                int i6 = i5 + 1;
                fArr3[i6] = pm.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
            }
            Matrix matrix2 = this.N;
            boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
            Matrix matrix3 = this.M;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.I.invalidate();
            }
            fzf fzfVar2 = this.e;
            Matrix matrix4 = fzfVar2.c;
            Matrix matrix5 = fzfVar2.e;
            Matrix matrix6 = fzfVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!fzfVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    fzfVar2.n = true;
                    fzfVar2.R.invalidate();
                }
            }
            float V12 = pm.V1(1.0f, 1.0952381f, this.I0);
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
        sz9 sz9Var;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.D0 == null || this.H == null || (sz9Var = this.I) == null || this.simpleActionBar == null) {
            return;
        }
        sz9Var.bringToFront();
        View m = this.a.i3.m(this.h);
        float i = m == null ? this.a.i3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.J0 = i;
        float f2 = this.U0;
        boolean z = f2 > 0.0f || this.T0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.T0) * i;
        }
        float M = pm.M(z ? 15.0f : 20.0f);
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
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + pm.M(24.0f)) * this.I0 : 0.0f;
        float V1 = pm.V1(1.0f, 0.8f, this.I0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(V1);
        this.e.setScaleY(V1);
        this.e.setAlpha(1.0f - Utilities.l(pm.B1(i, 0.75f, 1.0f)));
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
            float M2 = (pm.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M2 = tm6.f(0.9f - f4, this.e.getHeight(), 2.0f, M2);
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
                    pm.r(this.W0);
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
                width = pm.V1(width, width2, l);
                M2 = pm.V1(M2, y, l);
                f4 = pm.V1(f4, 1.0f, l);
                f3 = pm.V1(f3, 1.0f, l);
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
            pm.F2(this.D0);
            this.J = z3;
            if (z3) {
                this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.D0.layout(0, 0, rect.width(), rect.height());
                l1();
            } else {
                fzf fzfVar = this.e;
                fzfVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = fzfVar.Q;
                pm.F2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                b0g b0gVar = fzfVar.S;
                b0gVar.setScaleX(1.0f);
                b0gVar.setScaleY(1.0f);
                fzfVar.I.addView(linearLayout2, fzfVar.U);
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
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-pm.M(8.0f)));
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(eve.A6);
        this.E0.setTextColor(pm.f2(f, -1, themedColor));
        xo xoVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = im2.f(fArr[8], l1g.q(-7868417, 0, fArr), l1g.q(-7868417, 3, fArr));
        }
        xoVar.setTextColor(pm.f2(f, i, im2.p(themedColor, jq7.Y1)));
        c0g c0gVar = this.G0;
        if (c0gVar != null) {
            c0gVar.y = pm.f2(f, -1, getThemedColor(eve.xi));
        }
        izf izfVar = this.H0;
        if (izfVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = im2.f(fArr2[8], l1g.q(-9577217, 0, fArr2), l1g.q(-9577217, 3, fArr2));
            }
            izfVar.a = im2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        float f;
        float f2;
        if (this.M0 == null || this.N0 == null) {
            return;
        }
        float f3 = l1g.k(getThemedColor(eve.U6))[0];
        boolean z = f3 < 0.6f;
        int c = l1g.c(getThemedColor(eve.xi), fArr);
        if (z) {
            f2 = f3 + 0.25f;
            f = 1.0f;
        } else {
            f = f3 - 0.2f;
            f2 = 0.0f;
        }
        float[] k = l1g.k(c);
        float f4 = k[0];
        if (f4 < f2 || f4 > f) {
            c = (c & (-16777216)) | (l1g.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
        }
        if (c != this.Z0) {
            this.Z0 = c;
            int themedColor = im2.h(c) <= 0.550000011920929d ? getThemedColor(eve.Bi) : -16777216;
            e61[] e61VarArr = {this.M0, this.N0};
            for (int i = 0; i < 2; i++) {
                e61 e61Var = e61VarArr[i];
                e61Var.setColor(c);
                e61Var.setTextColor(themedColor);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        a19 a19Var = this.Y0;
        if (a19Var != null) {
            if (z) {
                a19Var.e();
            }
            return false;
        }
        l2g l2gVar = this.r0;
        if (l2gVar == null || !l2gVar.H) {
            return super.onBackPressed(z);
        }
        if (z) {
            l2gVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        nzf nzfVar = this.B0;
        if (nzfVar != null) {
            nzfVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        ogf z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (uzf.k0.compareAndSet(false, true)) {
            uzf.l0.postRunnable(new wg1(context, (byte) 27));
        }
        getNotificationCenter().b(this, jq7.i4);
        getNotificationCenter().b(this, jq7.E3);
        getNotificationCenter().b(this, jq7.j4);
        getNotificationCenter().b(this, jq7.k4);
        getNotificationCenter().b(this, jq7.s0);
        c F = c.F(this.currentAccount);
        u55 D = F.D();
        this.P0 = D;
        eyf eyfVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(eyfVar)) {
            arrayList.add(eyfVar);
        }
        wz2 wz2Var = this.f1;
        if (wz2Var != null) {
            wz2Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new wz2((Object) F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new ywd(), new mc(b), new kxa(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        a19 a19Var = this.Y0;
        if (a19Var != null) {
            a19Var.g();
            pm.F2(this.Y0);
            this.Y0 = null;
        }
        pm.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        u1g u1gVar = this.s0;
        if (u1gVar != null) {
            u1gVar.p();
        }
        fzf fzfVar = this.e;
        if (fzfVar != null) {
            fzfVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        u55 u55Var = this.P0;
        if (u55Var != null) {
            u55Var.d.remove(this.R0);
        }
        i1();
        nzf nzfVar = this.B0;
        if (nzfVar != null) {
            nzfVar.b(null);
        }
        getNotificationCenter().n(this, jq7.i4);
        getNotificationCenter().n(this, jq7.E3);
        getNotificationCenter().n(this, jq7.j4);
        getNotificationCenter().n(this, jq7.k4);
        getNotificationCenter().n(this, jq7.s0);
        pm.r(this.h0);
        pm.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        wz2 wz2Var = this.f1;
        if (wz2Var != null) {
            wz2Var.run();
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
        x76 x76Var = this.i0;
        if (x76Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x76Var.getLayoutParams();
            layoutParams.bottomMargin = pm.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        a19 a19Var = this.Y0;
        if (a19Var != null) {
            a19Var.g();
            pm.F2(this.Y0);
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
        alertDialog$Builder.a.X = pm.X2(md6.M0(2131746034, null));
        alertDialog$Builder.j(md6.M0(2131746832, null), new fyf(this));
        alertDialog$Builder.g(md6.M0(2131751695, null), null);
        int i2 = eve.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eve.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.post(new eyf(this, (byte) 15));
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
            fzf fzfVar = this.e;
            if (fzfVar != null && this.M0 != null && this.N0 != null) {
                o1(fzfVar.getStickerStyle());
            }
            x76 x76Var = this.i0;
            if (x76Var != null) {
                x76Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            czf czfVar = this.W;
            if (czfVar != null) {
                czfVar.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null && sjaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(pm.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, f2i.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        sja sjaVar2 = this.simpleActionBar;
        if (sjaVar2 != null) {
            sjaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(pm.M(20.0f));
        }
        getBaseSimpleGlass().p = new wc0(this, (byte) 13);
    }

    public final void p0(boolean z) {
        pm.r(this.W0);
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
        this.V0.setInterpolator(z ? new q33(0.05d, 0.7d, 0.1d, 1.0d) : new q33(0.4d, 0.0d, 0.2d, 1.0d));
        this.V0.addUpdateListener(new hyf(this, (byte) 1));
        this.V0.addListener(new hsf(this, (byte) 9));
        this.V0.start();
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

    public final void q1(boolean z) {
        boolean d1 = d1();
        za zaVar = this.a;
        ogf[] ogfVarArr = this.C0;
        if (zaVar != null && this.z0 != d1) {
            this.z0 = d1;
            zaVar.I0();
            for (ogf ogfVar : ogfVarArr) {
                if (ogfVar != null) {
                    ogfVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new eyf(this, (byte) 16));
        }
        if (d1) {
            return;
        }
        for (ogf ogfVar2 : ogfVarArr) {
            if (ogfVar2 != null) {
                r1(ogfVar2, z);
            }
        }
        ryf ryfVar = this.w0;
        if (ryfVar != null) {
            ryfVar.post(new eyf(this, (byte) 8));
            this.w0.post(new eyf(this, (byte) 9));
        }
    }

    public final void r0() {
        sja sjaVar;
        if (this.I == null || (sjaVar = this.simpleActionBar) == null || !(sjaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.I.getParent() != this.simpleActionBar) {
            pm.F2(this.I);
            this.simpleActionBar.addView(this.I, f2i.c(56.0f, -1));
        }
        this.I.bringToFront();
        this.I.post(new eyf(this, (byte) 16));
    }

    public final void s1(int i) {
        ogf ogfVar = this.C0[i];
        if (ogfVar != null) {
            za zaVar = this.a;
            int paddingTop = (zaVar != null ? zaVar.getPaddingTop() : 0) + this.x0 + (i == 1 ? pm.M(4.0f) : 0);
            za zaVar2 = this.a;
            int paddingBottom = (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + (i == 1 ? pm.M(12.0f) : 0);
            if (ogfVar.getPaddingTop() == paddingTop && ogfVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = ogfVar.canScrollVertically(-1);
            if (i == 1) {
                ogfVar.setPadding(pm.M(9.0f), paddingTop, pm.M(9.0f), paddingBottom);
            } else {
                ogfVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            ogfVar.i3.g1(0, 0);
        }
    }

    public final FrameLayout t0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pm.M(16.0f), pm.M(14.0f), pm.M(16.0f), pm.M(14.0f));
        int i = eve.c6;
        km9 d0 = eve.d0(getThemedColor(i), 2, -1);
        bwe M = fwe.M(i);
        ave resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        fwe.j(frameLayout, d0, null, M, resourceProvider);
        fwe.X(textView, eve.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, f2i.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        fwe.s(imageView, eve.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, f2i.e(-2, -2, 21));
        frameLayout.setOnClickListener(new ll3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        bai.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, f2i.o(-1, -2));
        return frameLayout;
    }

    public final void t1() {
        ryf ryfVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (ryfVar = this.w0) != null) {
                this.y0 = D0;
                ryfVar.invalidate();
            }
            View view = B0() ? (View) this.w0.getParent() : null;
            boolean z = view != null && (this.u0 > 0.0f || this.v0 != null);
            this.q0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            sja sjaVar = this.simpleActionBar;
            int height = sjaVar != null ? sjaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + pm.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + pm.M(2.0f);
                float M = (pm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        l2g l2gVar = this.r0;
        if (l2gVar == null || this.A0 == null || l2gVar.x == 0.0f) {
            return;
        }
        l2gVar.x = 0.0f;
        l2gVar.c.setVisibility(8);
        l2gVar.invalidate();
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
        jgf jgfVar;
        fvd d;
        m6b m6bVar;
        l65 e = l65.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (m6bVar = this.f0) != null) {
            m6bVar.a(e.d(), c.F(this.currentAccount).C(), e.j());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            l65 e2 = l65.e(this.currentAccount);
            fvd d2 = e2.d();
            long j = 0;
            long max = d2 == null ? 0L : Math.max(0L, d2.staked);
            long f = e2.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.c1 == null) {
                this.c1 = new SpannableString("G");
                fzf fzfVar = this.e;
                fzfVar.getClass();
                c0g c0gVar = new c0g(fzfVar);
                this.G0 = c0gVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(c0gVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) e0g.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) md6.M0(2131749175, null));
            izf izfVar = this.H0;
            if (izfVar == null) {
                izfVar = new izf();
                izfVar.a = -9577217;
                this.H0 = izfVar;
            }
            spannableStringBuilder.setSpan(izfVar, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            xo xoVar = this.F0;
            if (isEmpty) {
                xoVar.setText(T0(1));
            } else {
                xoVar.setText(s);
            }
            n1(this.I0);
            fzf fzfVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && TLObject.hasFlag(d.flags, 8)) {
                j = Math.max(0L, d.monthly_profit);
            }
            fzfVar2.k(max, j);
        }
        x1();
        if (e1 == this.g0 || (zaVar = this.a) == null || (jgfVar = zaVar.j3) == null) {
            return;
        }
        jgfVar.O(true);
    }

    public final void w1() {
        l65 e;
        fvd d;
        eyf eyfVar = this.h0;
        pm.r(eyfVar);
        if (this.e0 == null || (d = (e = l65.e(this.currentAccount)).d()) == null || d.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        jm2 jm2Var = new jm2(R.drawable.mini_gram_16, 0);
        jm2Var.d = false;
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
        spannableStringBuilder.setSpan(new to4(eve.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int o = e.o();
        this.e0.setText(o > 0 ? md6.V(null, null, 2131742277, spannableStringBuilder, l65.c(o)) : md6.V(null, null, 2131742276, spannableStringBuilder));
        if (o > 0) {
            pm.i3(eyfVar, 1000L);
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
        czf czfVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        czfVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(F.j)) ? false : true, z2);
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
                y55 y55Var = (y55) obj;
                if (!y55Var.e) {
                    long j2 = y55Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.a0.setText(y0(2131742405, j));
        }
        this.W.j(this.Z, z3, z2);
        long j3 = nva.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.c0.setText(y0(2131742443, j3));
        }
        this.W.j(this.b0, z4, z2);
        fvd d = l65.e(this.currentAccount).d();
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
        jm2 jm2Var = new jm2(R.drawable.mini_gram_16, 0);
        jm2Var.d = false;
        spannableStringBuilder.setSpan(jm2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new to4(eve.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return md6.V(null, null, i, spannableStringBuilder);
    }

    public final ogf z0() {
        if (B0()) {
            lr1 lr1Var = this.A0;
            View currentView = lr1Var == null ? null : lr1Var.getCurrentView();
            if (currentView instanceof ogf) {
                return (ogf) currentView;
            }
        }
        return null;
    }
}
