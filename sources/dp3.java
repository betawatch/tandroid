// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.ViewParent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dp3 implements dq3 {
    public static final k63 J0 = new k63(0.3d, 0.0d, 0.2d, 1.0d);
    public static final String[] K0 = {"tinylid: no verdict yet"};
    public ValueAnimator B0;
    public jq3 F;
    public uu1 F0;
    public eq3 G;
    public float G0;
    public bo3 H;
    public ValueAnimator H0;
    public int I;
    public String J;
    public String L;
    public boolean M;
    public int O;
    public boolean P;
    public float Q;
    public float R;
    public long S;
    public float U;
    public long V;
    public long W;
    public long X;
    public boolean Y;
    public um Z;
    public tp3 a;
    public long b;
    public pb2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public um e;
    public final d f;
    public boolean g0;
    public final Context h;
    public float[] i0;
    public float[] j0;
    public int k0;
    public String m0;
    public final stb n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public gp3 s;
    public long s0;
    public sp3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final hp3 x = new hp3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public ao3 K = bo3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final dc3 f0 = new dc3((byte) 21);
    public final b7 h0 = new b7(this, 17);
    public final wo3 l0 = new wo3(this, 6);
    public final wo3 n0 = new wo3(this, 7);
    public final p1 t0 = new p1(this, 23);
    public final wo3 u0 = new wo3(this, 8);
    public final wo3 v0 = new wo3(this, 9);
    public final wo3 w0 = new wo3(this, 10);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final xr I0 = new xr(this, 2);

    public dp3(Context context, d dVar) {
        this.h = context;
        this.f = dVar;
        this.n = dVar.a.K4;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String C(String str, String str2, Locale locale) {
        String displayName;
        int i;
        Locale build = new Locale.Builder().setLanguage(str).setScript(str2).build();
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                displayName = ULocale.forLocale(build).getDisplayName(ULocale.forLocale(locale));
            } catch (Exception unused) {
            }
            if (displayName != null) {
                int max = Math.max(displayName.lastIndexOf(40), displayName.lastIndexOf(65288));
                int max2 = Math.max(displayName.lastIndexOf(41), displayName.lastIndexOf(65289));
                if (max >= 0 && max2 > (i = max + 1)) {
                    String trim = displayName.substring(i, max2).trim();
                    if (!trim.isEmpty()) {
                        return trim;
                    }
                }
            }
            return build.getDisplayScript(locale);
        }
        displayName = null;
        if (displayName != null) {
        }
        return build.getDisplayScript(locale);
    }

    public static void K(TLRPC.TL_error tL_error) {
        c41 Y = c41.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            ve4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, qf6.M0(2131754986, null), pl.U2(qf6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        mo3 S = DictationAsr.S(language);
        return (S == null || S.d(language).length < 2) ? t(str) : R(DictationAsr.r0(S, language));
    }

    public static String R(String str) {
        String S = S(str);
        if (S == null) {
            return t(str);
        }
        return t(str) + " (" + S + ")";
    }

    public static String S(String str) {
        String str2;
        String[] split = str.split("-");
        if (split.length < 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Language");
        for (String str3 : split) {
            sb.append(g(str3));
        }
        String K02 = qf6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = qf6.D0().y;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        boolean z = true;
        for (int i = 1; i < split.length; i++) {
            if (split[i].matches("[A-Za-z]{4}")) {
                str2 = C(split[0], split[i], locale);
            } else {
                if (split[i].matches("[A-Za-z]{2}|[0-9]{3}")) {
                    str2 = new Locale.Builder().setRegion(split[i]).build().getDisplayCountry(locale);
                }
                str2 = null;
            }
            if (TextUtils.isEmpty(str2) || str2.equalsIgnoreCase(split[i])) {
                z = false;
            }
            if (i > 1) {
                sb2.append(", ");
                sb3.append(", ");
            }
            if (str2 != null && !str2.isEmpty()) {
                sb2.append(str2.substring(0, 1).toUpperCase(locale));
                sb2.append(str2.substring(1));
            }
            sb3.append(g(split[i]));
        }
        return z ? sb2.toString() : sb3.toString();
    }

    public static String g(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String substring = str.substring(0, 1);
        Locale locale = Locale.ROOT;
        sb.append(substring.toUpperCase(locale));
        sb.append(str.substring(1).toLowerCase(locale));
        return sb.toString();
    }

    public static String[] j(String[] strArr, float[] fArr, int i) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return K0;
        }
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i2 = 0; i2 < length; i2++) {
            numArr[i2] = Integer.valueOf(i2);
        }
        Arrays.sort(numArr, new ko3(fArr, (byte) 1));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = a10.k(new StringBuilder("tinylid: "), i < 1000 ? dq1.o(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i4 + 1;
            strArr2[i5] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i4].intValue()], Float.valueOf(fArr[numArr[i4].intValue()] * 100.0f));
            i4 = i5;
        }
        return strArr2;
    }

    public static String t(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = qf6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String F0 = p9c.F0(language);
            return F0 != null ? F0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int x(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && mo2.g(i5, i4) < 4.5d; i6++) {
            i5 = mo2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
        }
        return i5;
    }

    public final String A(String str) {
        if (str == null) {
            str = "";
        }
        this.N = str;
        if (this.O <= 0) {
            return str;
        }
        int length = str.length();
        int i = this.O;
        String substring = length > i ? str.substring(i) : "";
        int i2 = 0;
        while (i2 < substring.length() && Character.isWhitespace(substring.charAt(i2))) {
            i2++;
        }
        String substring2 = substring.substring(i2);
        if (substring2.isEmpty()) {
            return "";
        }
        return (this.P ? " " : "").concat(substring2);
    }

    public final String B() {
        Editable text = this.f.a.F0.getText();
        return text == null ? "" : text.subSequence(Math.min(this.I, text.length()), text.length()).toString();
    }

    public final void D(String str) {
        eq3 eq3Var;
        DictationAsr.i0(str);
        DictationAsr.t(DictationAsr.S(str), str);
        this.w.setLanguage(L(str));
        if (this.r != 1 || (eq3Var = this.G) == null) {
            return;
        }
        eq3Var.l(str);
    }

    public final void E() {
        ve4.b("Dictation: send from listening (" + z() + " chars)");
        eq3 eq3Var = this.G;
        if (eq3Var != null) {
            eq3Var.c();
        }
        this.G = null;
        pl.r(this.t0);
        this.F.a();
        this.s.setStopIsland(false);
        d dVar = this.f;
        dVar.d(null);
        G(false);
        this.Q = 0.0f;
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        H();
        F(false);
        J(0);
        this.c0 = 0.0f;
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dVar.e(0.0f);
        this.s.e();
        dVar.b();
        dVar.a.D1();
    }

    public final void F(boolean z) {
        wy1 wy1Var = this.f.a.F0;
        if (wy1Var == null || !z || wy1Var == null) {
            return;
        }
        wy1Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        pb2 pb2Var = this.b0;
        if (pb2Var != null) {
            pb2Var.invalidate();
        }
    }

    public final void H() {
        uu1 uu1Var;
        cw1 cw1Var = this.f.a.E3;
        xr1 xr1Var = cw1Var != null ? cw1Var.A0 : null;
        if (xr1Var == null || (uu1Var = this.F0) == null) {
            return;
        }
        if (uu1Var != xr1Var) {
            xr xrVar = this.I0;
            if (uu1Var != null) {
                uu1Var.t0(xrVar);
            }
            this.F0 = xr1Var;
            xr1Var.i(xrVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new uo3(this, (byte) 2));
        this.H0.addListener(new fi2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(k63.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        gp3 gp3Var = this.s;
        if (gp3Var != null && (gp3Var.a1 != f || gp3Var.Z0 != f2)) {
            gp3Var.a1 = f;
            gp3Var.Z0 = f2;
            gp3Var.invalidate();
        }
        sp3 sp3Var = this.w;
        if (sp3Var != null) {
            if (sp3Var.m0 == f && sp3Var.l0 == f2) {
                return;
            }
            sp3Var.m0 = f;
            sp3Var.l0 = f2;
            sp3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i) {
        this.r = i;
        wy1 wy1Var = this.f.a.F0;
        if (wy1Var != null) {
            wy1Var.o1 = s();
        }
    }

    public final void M(boolean z) {
        String str;
        bo3 bo3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.p0 = z;
        if (b == 4 && (bo3Var = this.H) != null) {
            bo3Var.b();
        }
        n();
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.B0 = null;
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.A1 = 0.0f;
        chatActivityEnterView.w2();
        Editable text = dVar.a.F0.getText();
        byte b2 = this.r;
        if (b2 == 3 || b2 == 4) {
            this.w.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
            H();
            jq3 jq3Var = this.F;
            if (jq3Var != null) {
                jq3Var.f(false);
            }
        }
        this.J = null;
        this.K = bo3.c;
        int length = text == null ? 0 : text.length();
        if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
            this.M = true;
            text.append(' ');
            this.M = false;
            length++;
        }
        this.I = length;
        this.N = "";
        this.O = 0;
        this.P = false;
        J(1);
        dVar.b();
        this.V = SystemClock.uptimeMillis();
        pl.r(this.l0);
        wo3 wo3Var = this.n0;
        DictationAsr.b0(wo3Var);
        DictationAsr.i(wo3Var);
        Q(true);
        if (!z) {
            b(1.0f, 220L, k63.h);
        }
        pl.r(this.u0);
        gp3 gp3Var = this.s;
        float[] fArr = this.i0;
        int i = this.o0;
        gp3Var.getClass();
        boolean z2 = fArr != null;
        gp3Var.R = z2;
        if (z2) {
            gp3Var.S = fArr[0] - gp3Var.getLeft();
            gp3Var.T = fArr[1] - gp3Var.getTop();
            gp3Var.U.setColor(i);
        }
        gp3 gp3Var2 = this.s;
        float[] fArr2 = this.j0;
        int i2 = this.k0;
        int[] iArr = gp3Var2.o0;
        boolean z3 = fArr2 != null;
        gp3Var2.A0 = z3;
        if (z3) {
            gp3Var2.getLocationInWindow(iArr);
            gp3Var2.B0 = fArr2[0] - iArr[0];
            gp3Var2.C0 = fArr2[1] - iArr[1];
            gp3Var2.D0 = fArr2[2];
            gp3Var2.E0 = i2;
            gp3Var2.F0 = 0L;
            Drawable drawable = gp3Var2.J0;
            if (drawable == null) {
                drawable = gp3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                gp3Var2.J0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.j0 == null) {
            str = "null";
        } else {
            str = ((int) this.j0[0]) + "," + ((int) this.j0[1]) + " r" + ((int) this.j0[2]);
        }
        ve4.b("Dictation: commit morph from circle ".concat(str));
        this.j0 = null;
        this.i0 = null;
        if (!z) {
            this.s.setShown(true);
            this.s.setRightMode(0);
        }
        this.x.f();
        G(true);
        F(true);
        if (!z) {
            this.s.setStopIsland(true);
        }
        String m0 = DictationAsr.m0();
        this.w.setLanguage(m0 != null ? L(m0) : null);
        this.w.setDetected(DictationAsr.I() ? K0 : null);
        this.w.setSettings(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.s0 = uptimeMillis;
        this.r0 = uptimeMillis;
        this.V = uptimeMillis;
        this.q0 = 0L;
        if (!z) {
            pl.f3(this.t0, 300L);
        }
        boolean z4 = ah7.e1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        eq3 eq3Var = new eq3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
        this.G = eq3Var;
        eq3Var.A = true;
        ve4.b("Dictation: start simulated=" + z4);
        eq3 eq3Var2 = this.G;
        eq3Var2.i();
        pl.f3(new vi3(this, eq3Var2, (byte) 17), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(bo3.c);
        arrayList.addAll(this.H.c());
        return arrayList;
    }

    public final void O() {
        Editable text = this.f.a.F0.getText();
        if (text == null || text.length() <= 0 || text.length() != this.I || !Character.isWhitespace(text.charAt(text.length() - 1))) {
            return;
        }
        this.M = true;
        text.delete(text.length() - 1, text.length());
        this.M = false;
    }

    public final void P() {
        Drawable backgroundImage;
        if (!this.g0) {
            this.g0 = true;
            ArrayList arrayList = ip3.g;
            dc3 dc3Var = this.f0;
            if (!arrayList.contains(dc3Var)) {
                arrayList.add(dc3Var);
            }
        }
        try {
            psa psaVar = this.f.a.b2;
            if ((psaVar != null) && (backgroundImage = psaVar.getBackgroundImage()) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Rect rect = new Rect(backgroundImage.getBounds());
                backgroundImage.setBounds(0, 0, 8, 8);
                backgroundImage.draw(canvas);
                backgroundImage.setBounds(rect);
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                for (int i = 0; i < 8; i++) {
                    for (int i2 = 0; i2 < 8; i2++) {
                        int pixel = createBitmap.getPixel(i2, i);
                        j += Color.red(pixel);
                        j2 += Color.green(pixel);
                        j3 += Color.blue(pixel);
                    }
                }
                createBitmap.recycle();
                this.e0 = Color.rgb((int) (j / 64), (int) (j2 / 64), (int) (j3 / 64));
            }
        } catch (Throwable unused) {
        }
        int i3 = wtb.d6;
        stb stbVar = this.n;
        int v0 = wtb.v0(i3, stbVar);
        boolean c = hp3.c(v0);
        hp3 hp3Var = this.x;
        if (hp3Var.h != c) {
            hp3Var.h = c;
        }
        int i4 = wtb.Pe;
        hp3.h(wtb.v0(i4, stbVar));
        hp3Var.g(this.e0, wtb.v0(i4, stbVar));
        int[] iArr = hp3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (n25.e != i5 || n25.f != i6) {
            n25.e = i5;
            n25.f = i6;
            Arrays.fill(n25.g[0], (Object) null);
        }
        if (this.s != null) {
            int v02 = wtb.v0(i4, stbVar) | (-16777216);
            gp3 gp3Var = this.s;
            int f = mo2.f(0.1f, v02, iArr[6]);
            int i7 = iArr[4];
            gp3Var.e1 = v02;
            gp3Var.f1 = f;
            gp3Var.g1 = i7;
            if (!gp3Var.p0) {
                gp3Var.q0 = v02;
                gp3Var.r0 = f;
                gp3Var.s0 = null;
                gp3Var.invalidate();
            }
            this.s.setDayIconBase(wtb.v0(wtb.Nl, stbVar));
        }
        this.x0 = null;
        pb2 pb2Var = this.b0;
        if (pb2Var != null) {
            pb2Var.invalidate();
        }
        gp3 gp3Var2 = this.s;
        if (gp3Var2 != null) {
            int i8 = wtb.Nl;
            int v03 = wtb.v0(i8, stbVar);
            int v04 = wtb.v0(i4, stbVar);
            gp3Var2.d.setColor(v03);
            gp3Var2.e.setColor(v04);
            gp3Var2.f.setColor(v04);
            gp3Var2.invalidate();
            gp3 gp3Var3 = this.s;
            int v05 = wtb.v0(i8, stbVar);
            Paint paint = gp3Var3.d0;
            Paint paint2 = gp3Var3.c0;
            gp3Var3.p0 = c;
            gp3Var3.q0 = c ? hp3.e(-13665281) : gp3Var3.e1;
            gp3Var3.r0 = c ? hp3.e(-7447553) : gp3Var3.f1;
            gp3Var3.s0 = null;
            gp3Var3.b0.setColor(c ? 1714435648 : -1493172225);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(pl.O(0.66f));
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(pl.O(1.0f), 0.0f, pl.O(0.33333334f), c ? 1711276032 : 855638016);
            gp3Var3.e0.setColor(v05);
            gp3Var3.invalidate();
            this.s.setSendIconColor(wtb.v0(wtb.Tf, stbVar));
        }
        jq3 jq3Var = this.F;
        if (jq3Var != null) {
            jq3Var.c(x(wtb.v0(i4, stbVar), v0, c), wtb.v0(wtb.Le, stbVar), c);
        }
        sp3 sp3Var = this.w;
        if (sp3Var != null) {
            sp3Var.f();
        }
    }

    public final void Q(boolean z) {
        String concat = !DictationAsr.Q(new long[2]) ? null : " ".concat(qf6.a0(null, null, 2131744966, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(qf6.M0(2131744951, null));
                return;
            }
            String M0 = qf6.M0(2131744965, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.V1("", true);
            wy1 wy1Var = chatActivityEnterView.F0;
            if (wy1Var != null) {
                wy1Var.r(TextUtils.concat(M0, concat));
            }
        }
    }

    @Override // dq3
    public final void a(String str, String str2) {
        if (s()) {
            byte b = 0;
            if (!TextUtils.isEmpty(str)) {
                String A = A(str);
                if (this.O <= 0 || !A.isEmpty()) {
                    this.M = true;
                    this.F.e(this.I, -1, A);
                    this.M = false;
                }
            }
            jq3 jq3Var = this.F;
            Editable editableText = jq3Var.a.getEditableText();
            if (editableText != null) {
                jq3Var.d(editableText, editableText.length());
            }
            d dVar = this.f;
            wy1 wy1Var = dVar.a.F0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && wy1Var != null) {
                inputMethodManager.restartInput(wy1Var);
            }
            this.G = null;
            if (str2 != null) {
                ve4.b("Dictation: stopped with error: ".concat(str2));
            }
            if (z() <= 0 && (this.O <= 0 || dVar.a.F0.getText().toString().trim().length() <= 0)) {
                m();
                O();
                this.w.setIsland(false);
                this.w.setSettings(false);
                this.w.setStopMode(false);
                H();
                J(0);
                dVar.b();
                return;
            }
            J(3);
            dVar.b();
            this.I = 0;
            this.s.setCancelShown(false);
            if (!this.p0) {
                k();
            }
            this.s.setHandOff(true);
            this.s.setRightMode(2);
            dVar.d(null);
            G(false);
            this.Q = 0.0f;
            pl.f3(this.u0, 460L);
            this.w.setStopMode(false);
            this.w.e(qf6.M0(2131744963, null), false);
            wy1 wy1Var2 = dVar.a.F0;
            wy1Var2.setSelection(wy1Var2.length());
            if (!this.p0) {
                wy1Var2.requestFocus();
                pl.f3(new cf3(wy1Var2, (byte) 17), 120L);
            }
            pl.f3(new wo3(this, b), 90L);
        }
    }

    public final void b(float f, long j, k63 k63Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new uo3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(k63Var);
        this.d0.start();
    }

    public final void c(ao3 ao3Var) {
        boolean z;
        if (this.r == 3) {
            if (this.I > this.f.a.F0.length()) {
                this.I = 0;
            }
            String str = this.J;
            if (str != null) {
                z = true;
            } else {
                str = B();
                this.J = str;
                z = false;
            }
            if (TextUtils.isEmpty(str.trim())) {
                if (z) {
                    return;
                }
                this.J = null;
                return;
            }
            J(4);
            this.b = 0L;
            this.W = SystemClock.uptimeMillis();
            this.w.e(ao3Var.d ? qf6.M0(2131744962, null) : qf6.a0(null, null, 2131744975, ao3Var.a()), true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            gp3 gp3Var = this.s;
            if (gp3Var != null) {
                gp3Var.R0 = SystemClock.uptimeMillis();
                gp3Var.setVisibility(0);
                gp3Var.y = true;
                gp3Var.E = false;
                gp3Var.R = false;
                gp3Var.A0 = false;
                gp3Var.L0 = false;
                gp3Var.l0 = false;
                gp3Var.l1 = false;
                gp3Var.F.e(true, 1.0f);
                gp3Var.G.e(true, 0.0f);
                gp3Var.H.e(true, 0.0f);
                gp3Var.I.e(true, 0.0f);
                gp3Var.J.e(true, 1.0f);
                gp3Var.O0.e(true, 0.0f);
                gp3Var.b1 = 0L;
                gp3Var.N0.e(true, 1.0f);
                gp3Var.L = 3;
                gp3Var.invalidate();
            }
            pb2 pb2Var = this.b0;
            if (pb2Var != null) {
                pb2Var.invalidate();
            }
            ao3 ao3Var2 = this.K;
            this.K = ao3Var;
            this.H.a(ao3Var, str, new ig((Object) this, (Object) ao3Var2, z, (Object) ao3Var, (byte) 4));
        }
    }

    @Override // dq3
    public final void d(String[] strArr, float[] fArr, int i) {
        sp3 sp3Var = this.w;
        if (sp3Var != null) {
            sp3Var.setDetected(j(strArr, fArr, i));
        }
    }

    @Override // dq3
    public final void e(float f) {
        ChatActivityEnterView chatActivityEnterView;
        ChatActivityEnterView.RecordCircle recordCircle;
        this.Q = f;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (f > 0.38f) {
            long j = this.q0;
            if (j == 0) {
                this.q0 = uptimeMillis;
                j = uptimeMillis;
            }
            if (uptimeMillis - j >= 150) {
                this.V = uptimeMillis;
            }
        } else {
            this.q0 = 0L;
        }
        gp3 gp3Var = this.s;
        if (gp3Var != null) {
            gp3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override // dq3
    public final void f(String str) {
        h(-1, str);
    }

    @Override // dq3
    public final void h(int i, String str) {
        if (s()) {
            this.r0 = SystemClock.uptimeMillis();
            if (str == null) {
                str = "";
            }
            String A = A(str);
            int max = i < 0 ? -1 : Math.max(0, Math.min(A.length(), i - (str.length() - A.length())));
            this.M = true;
            this.F.e(this.I, max, A);
            this.M = false;
        }
    }

    @Override // dq3
    public final void i(String str) {
        sp3 sp3Var = this.w;
        if (sp3Var != null) {
            sp3Var.setLanguage(str == null ? null : L(str));
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new uo3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(k63.g);
        this.B0.start();
    }

    public final void l(long j, long j2) {
        gp3 gp3Var = this.s;
        if (gp3Var == null) {
            return;
        }
        if (gp3Var.L == 3) {
            gp3Var.b1 = SystemClock.uptimeMillis() + j;
            gp3Var.c1 = Math.max(1L, j2);
            gp3Var.invalidate();
        }
        pl.f3(new wo3(this, (byte) 5), j + j2 + 60);
    }

    public final void m() {
        pl.r(this.t0);
        gp3 gp3Var = this.s;
        if (gp3Var != null) {
            gp3Var.setStopIsland(false);
        }
        pl.r(this.u0);
        pl.r(this.l0);
        wo3 wo3Var = this.v0;
        pl.r(wo3Var);
        wo3 wo3Var2 = this.w0;
        pl.r(wo3Var2);
        gp3 gp3Var2 = this.s;
        gp3Var2.L0 = true;
        gp3Var2.R = false;
        SystemClock.uptimeMillis();
        if (gp3Var2.J0 == null) {
            Drawable mutate = gp3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            gp3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        gp3Var2.invalidate();
        if (!this.p0) {
            k();
        }
        G(false);
        this.Q = 0.0f;
        pl.f3(wo3Var, 30L);
        pl.f3(wo3Var2, 310L);
    }

    public final void n() {
        hm0 hm0Var;
        zl0 zl0Var;
        d dVar = this.f;
        psa psaVar = dVar.a.b2;
        gp3 gp3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (gp3Var == null) {
            gp3 gp3Var2 = new gp3(context, this);
            this.s = gp3Var2;
            gp3Var2.setBorderColorSource(new vo3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        gp3 gp3Var3 = this.s;
        if (parent != psaVar) {
            pl.D2(gp3Var3);
            psaVar.addView(this.s, sye.e(-1, -1, 80));
        } else {
            gp3Var3.bringToFront();
        }
        gp3 gp3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        wx1 wx1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        gp3Var4.b = wx1Var;
        gp3Var4.c = aVar;
        gp3Var4.setBubbleProvider(new ap3(this, b));
        sp3 sp3Var = this.w;
        if (sp3Var == null) {
            sp3Var = new sp3(context, this.n, this);
            this.w = sp3Var;
        }
        ViewParent parent2 = sp3Var.getParent();
        sp3 sp3Var2 = this.w;
        if (parent2 != psaVar) {
            pl.D2(sp3Var2);
            psaVar.addView(this.w, sye.e(-1, -1, 80));
        } else {
            sp3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.Y7;
        pb2 F0 = chatActivityEnterView2.F0();
        pb2 pb2Var = this.b0;
        if (F0 != pb2Var) {
            if (pb2Var != null) {
                pb2Var.f = null;
            }
            this.b0 = F0;
            this.Z = F0 != null ? new um(F0, 0L, 380L, new k63(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = F0 != null ? new um(F0, 1L, 300L, k63.g) : null;
        }
        pb2 pb2Var2 = this.b0;
        if (pb2Var2 != null) {
            pb2Var2.f = new vo3(this, (byte) 1);
            jm0 jm0Var = dVar.a.K1;
            if (jm0Var != null && (hm0Var = pb2Var2.r) != null && (zl0Var = hm0Var.w) != null) {
                hm0 c = jm0Var.c(this.w, zl0Var, false);
                hm0 c2 = jm0Var.c(this.w, this.b0.r.w, false);
                sp3 sp3Var3 = this.w;
                hm0 c3 = jm0Var.c(sp3Var3, this.b0.r.w, false);
                sp3Var3.I = c;
                sp3Var3.J = c2;
                sp3Var3.K = c3;
                c.s(pl.M(18.0f));
                c2.s(pl.M(18.0f));
                c3.s(pl.M(18.0f));
                sp3 sp3Var4 = this.w;
                sp3Var4.setGearGlass(jm0Var.c(sp3Var4, this.b0.r.w, false));
                gp3 gp3Var5 = this.s;
                if (gp3Var5 != null) {
                    gp3Var5.setStopGlass(jm0Var.c(gp3Var5, new khe(), false));
                }
            }
        }
        wy1 wy1Var = dVar.a.F0;
        if (this.F == null) {
            jq3 jq3Var = new jq3(wy1Var);
            this.F = jq3Var;
            jq3Var.h = new vo3(this, (byte) 2);
            this.a = new tp3(wy1Var);
            wy1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new bo3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        eq3 eq3Var = this.G;
        if (eq3Var != null) {
            eq3Var.c();
        }
        this.G = null;
        bo3 bo3Var = this.H;
        if (bo3Var != null) {
            bo3Var.b();
        }
        if (s()) {
            m();
        }
        sp3 sp3Var = this.w;
        if (sp3Var != null) {
            sp3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        tp3 tp3Var = this.a;
        if (tp3Var != null) {
            tp3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        gp3 gp3Var = this.s;
        if (gp3Var != null && gp3Var.getRightMode() == 3) {
            this.s.e();
        }
        jq3 jq3Var = this.F;
        if (jq3Var != null) {
            jq3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        hm0 hm0Var;
        pb2 pb2Var = this.b0;
        if (pb2Var == null || (hm0Var = pb2Var.r) == null) {
            return false;
        }
        Rect rect = hm0Var.S.m;
        if (rect.isEmpty()) {
            return false;
        }
        this.b0.getLocationInWindow(this.E);
        rectF.set(rect);
        rectF.offset(r3[0], r3[1]);
        return true;
    }

    public final boolean q() {
        return this.r != 0;
    }

    public final boolean r() {
        return this.p0 && this.r != 0;
    }

    public final boolean s() {
        byte b = this.r;
        return b == 1 || b == 2;
    }

    public final boolean u(float[] fArr) {
        wy1 wy1Var = this.f.a.F0;
        if (this.b0 == null || wy1Var == null || wy1Var.getLayout() == null) {
            return false;
        }
        this.b0.getLocationInWindow(this.C0);
        wy1Var.getLocationInWindow(this.D0);
        fArr[0] = (wy1Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - wy1Var.getScrollX();
        fArr[1] = (wy1Var.getTotalPaddingTop() + (r5[1] - r3[1])) - wy1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (s()) {
            eq3 eq3Var = this.G;
            if (eq3Var != null) {
                eq3Var.c();
            }
            this.G = null;
            d dVar = this.f;
            Editable text = dVar.a.F0.getText();
            if (text != null && this.I <= text.length()) {
                this.M = true;
                this.F.a();
                text.delete(this.I, text.length());
                this.M = false;
            }
            O();
            m();
            F(false);
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            H();
            J(0);
            dVar.b();
        }
    }

    public final void w() {
        if (this.r == 1) {
            pl.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            eq3 eq3Var = this.G;
            if (eq3Var != null) {
                eq3Var.o();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(String str) {
        boolean z;
        Editable editable;
        long j;
        hm0 hm0Var;
        boolean c = hp3.c(wtb.v0(wtb.d6, this.n));
        boolean z2 = true;
        if (this.a != null && this.b0 != null) {
            float[] fArr = this.E0;
            if (u(fArr) && (hm0Var = this.b0.r) != null) {
                if (!hm0Var.S.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, hp3.e(c ? -7358721 : -15363160), c);
                    this.F.f(false);
                    d dVar = this.f;
                    if (!z) {
                        wy1 wy1Var = dVar.a.F0;
                        Editable text = wy1Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = wy1Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (wy1Var.getWidth() - wy1Var.getTotalPaddingLeft()) - wy1Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), wy1Var.getPaint(), width).setLineSpacing(wy1Var.getLineSpacingExtra(), wy1Var.getLineSpacingMultiplier()).setIncludePad(wy1Var.getIncludeFontPadding()).build().getLineCount();
                        k63 k63Var = tp3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        k63 k63Var2 = tp3.J;
                        ChatActivityEnterView chatActivityEnterView = dVar.a;
                        chatActivityEnterView.F1 = uptimeMillis + max;
                        chatActivityEnterView.G1 = k63Var2;
                        int min = Math.min(this.I, text.length());
                        this.M = true;
                        this.F.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        wy1Var.setSelection(text.length());
                        this.M = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(wy1Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        tp3 tp3Var = this.a;
                        this.a.H = new u30(this, min2, Math.min(tp3Var.h(((tp3Var.w + tp3Var.x) * 0.9f) + (tp3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (tp3Var.F * 1000.0f)), max), (byte) 3);
                        pb2 pb2Var = this.b0;
                        if (pb2Var != null) {
                            pb2Var.invalidate();
                        }
                        pl.f3(new wo3(this, (byte) 2), max + 32);
                        return;
                    }
                    l(0L, 240L);
                    wy1 wy1Var2 = dVar.a.F0;
                    Editable text2 = wy1Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.I, text2.length());
                        this.M = true;
                        this.F.a();
                        text2.replace(min3, text2.length(), str);
                        jq3 jq3Var = this.F;
                        int length = str.length() + min3;
                        Editable editableText = jq3Var.a.getEditableText();
                        if (editableText == null) {
                            editable = text2;
                            j = 45;
                        } else {
                            long uptimeMillis2 = SystemClock.uptimeMillis();
                            int i = 0;
                            loop0: while (min3 < length) {
                                while (min3 < length) {
                                    if (Character.isWhitespace(editableText.charAt(min3))) {
                                        min3++;
                                    } else {
                                        int i2 = min3;
                                        while (i2 < length && !Character.isWhitespace(editableText.charAt(i2))) {
                                            i2++;
                                        }
                                        boolean z3 = z2;
                                        long j2 = (i * 45) + uptimeMillis2;
                                        gq3 gq3Var = new gq3(j2 + 260, jq3Var.b, jq3Var.c);
                                        gq3Var.b = j2;
                                        editableText.setSpan(gq3Var, min3, i2, 33);
                                        i++;
                                        min3 = i2;
                                        z2 = z3;
                                        text2 = text2;
                                        uptimeMillis2 = uptimeMillis2;
                                    }
                                }
                                break loop0;
                            }
                            editable = text2;
                            j = 45;
                            jq3Var.g();
                        }
                        this.X = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        pb2 pb2Var2 = this.b0;
                        if (pb2Var2 != null) {
                            pb2Var2.invalidate();
                        }
                        wy1Var2.setSelection(editable.length());
                        this.M = false;
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        this.F.f(false);
        d dVar2 = this.f;
        if (!z) {
        }
    }

    public final int z() {
        Editable text = this.f.a.F0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.I, text.length()));
    }
}
