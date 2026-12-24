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
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ut3 implements wu3 {
    public static final m93 M0 = new m93(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap N0 = new HashMap();
    public static final String[] O0;
    public LinearGradient A0;
    public boolean B0;
    public float C0;
    public ValueAnimator E0;
    public cv3 I;
    public pw1 I0;
    public xu3 J;
    public float J0;
    public os3 K;
    public ValueAnimator K0;
    public int L;
    public String M;
    public String O;
    public boolean P;
    public int R;
    public boolean S;
    public float T;
    public float U;
    public long V;
    public float X;
    public long Y;
    public long Z;
    public lu3 a;
    public long a0;
    public long b;
    public boolean b0;
    public float c;
    public io c0;
    public boolean d;
    public io e;
    public ee2 e0;
    public final e f;
    public float f0;
    public ValueAnimator g0;
    public final Context h;
    public boolean j0;
    public float[] l0;
    public float[] m0;
    public final h8c n;
    public int n0;
    public String p0;
    public int r0;
    public xt3 s;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public ku3 w;
    public byte r = 0;
    public final yt3 x = new yt3();
    public final RectF y = new RectF();
    public final int[] H = new int[2];
    public ns3 N = os3.c;
    public String Q = "";
    public long W = -100000;
    public final RectF d0 = new RectF();
    public int h0 = -6440822;
    public final mf3 i0 = new mf3((byte) 26);
    public final d7 k0 = new d7(this, 17);
    public final ot3 o0 = new ot3(this, 7);
    public final ot3 q0 = new ot3(this, 8);
    public final o1 w0 = new o1(this, 23);
    public final ot3 x0 = new ot3(this, 9);
    public final ot3 y0 = new ot3(this, 10);
    public final ot3 z0 = new ot3(this, 11);
    public final Matrix D0 = new Matrix();
    public final int[] F0 = new int[2];
    public final int[] G0 = new int[2];
    public final float[] H0 = new float[2];
    public final mt L0 = new mt(this, 3);

    static {
        String[] strArr = {"en", "US", "ru", "RU", "uk", "UA", "be", "BY", "uz", "UZ", "kk", "KZ", "ky", "KG", "tg", "TJ", "tk", "TM", "az", "AZ", "hy", "AM", "ka", "GE", "ar", "SA", "fa", "IR", "he", "IL", "iw", "IL", "tr", "TR", "de", "DE", "fr", "FR", "es", "ES", "pt", "PT", "it", "IT", "nl", "NL", "pl", "PL", "cs", "CZ", "sk", "SK", "sl", "SI", "hr", "HR", "sr", "RS", "bs", "BA", "mk", "MK", "bg", "BG", "ro", "RO", "hu", "HU", "el", "GR", "sq", "AL", "da", "DK", "sv", "SE", "no", "NO", "nb", "NO", "nn", "NO", "fi", "FI", "et", "EE", "lv", "LV", "lt", "LT", "is", "IS", "ga", "IE", "cy", "GB", "ca", "ES", "eu", "ES", "gl", "ES", "mt", "MT", "lb", "LU", "zh", "CN", "yue", "HK", "wuu", "CN", "nan", "TW", "ja", "JP", "ko", "KR", "vi", "VN", "th", "TH", "id", "ID", "ms", "MY", "tl", "PH", "fil", "PH", "km", "KH", "lo", "LA", "my", "MM", "mn", "MN", "hi", "IN", "bn", "BD", "ur", "PK", "pa", "IN", "gu", "IN", "mr", "IN", "ta", "IN", "te", "IN", "kn", "IN", "ml", "IN", "or", "IN", "as", "IN", "ne", "NP", "si", "LK", "ps", "AF", "ku", "IQ", "sw", "KE", "am", "ET", "so", "SO", "ha", "NG", "yo", "NG", "ig", "NG", "zu", "ZA", "xh", "ZA", "af", "ZA", "mg", "MG", "rw", "RW", "tt", "RU", "ba", "RU", "ce", "RU", "cv", "RU"};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= 200) {
                O0 = new String[]{"tinylid: no verdict yet"};
                return;
            } else {
                N0.put(strArr[i], strArr[i2]);
                i += 2;
            }
        }
    }

    public ut3(Context context, e eVar) {
        this.h = context;
        this.f = eVar;
        this.n = eVar.a.N4;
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
        d61 Y = d61.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            tk4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, xo6.M0(2131754986, null), cn.W2(xo6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        ft3 j0 = DictationAsr.j0(language);
        return (j0 == null || j0.d(language).length < 2) ? t(str) : R(DictationAsr.M0(j0, language));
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
            sb.append(c(str3));
        }
        String K0 = xo6.K0(sb.toString());
        if (!TextUtils.isEmpty(K0)) {
            return K0;
        }
        Locale locale = xo6.D0().y;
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
            sb3.append(c(split[i]));
        }
        return z ? sb2.toString() : sb3.toString();
    }

    public static String c(String str) {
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

    public static String[] d(String[] strArr, float[] fArr, int i) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return O0;
        }
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i2 = 0; i2 < length; i2++) {
            numArr[i2] = Integer.valueOf(i2);
        }
        Arrays.sort(numArr, new ss3(fArr, (byte) 1));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = y50.k(new StringBuilder("tinylid: "), i < 1000 ? ds1.o(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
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
        Locale locale = xo6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String H0 = voc.H0(language);
            return H0 != null ? H0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int x(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && or2.g(i5, i4) < 4.5d; i6++) {
            i5 = or2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
        }
        return i5;
    }

    public final String A(String str) {
        if (str == null) {
            str = "";
        }
        this.Q = str;
        if (this.R <= 0) {
            return str;
        }
        int length = str.length();
        int i = this.R;
        String substring = length > i ? str.substring(i) : "";
        int i2 = 0;
        while (i2 < substring.length() && Character.isWhitespace(substring.charAt(i2))) {
            i2++;
        }
        String substring2 = substring.substring(i2);
        if (substring2.isEmpty()) {
            return "";
        }
        return (this.S ? " " : "").concat(substring2);
    }

    public final String B() {
        Editable text = this.f.a.I0.getText();
        return text == null ? "" : text.subSequence(Math.min(this.L, text.length()), text.length()).toString();
    }

    public final void D(String str) {
        xu3 xu3Var;
        DictationAsr.C0(str);
        DictationAsr.E(DictationAsr.j0(str), str);
        this.w.setLanguage(L(str));
        if (this.r != 1 || (xu3Var = this.J) == null) {
            return;
        }
        xu3Var.m(str);
    }

    public final void E() {
        tk4.b("Dictation: send from listening (" + z() + " chars)");
        xu3 xu3Var = this.J;
        if (xu3Var != null) {
            xu3Var.c();
        }
        this.J = null;
        cn.r(this.w0);
        this.I.a();
        this.s.setStopIsland(false);
        e eVar = this.f;
        eVar.d(null);
        G(false);
        this.T = 0.0f;
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        H();
        F(false);
        J(0);
        this.f0 = 0.0f;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        eVar.e(0.0f);
        this.s.e();
        eVar.b();
        eVar.a.K1();
    }

    public final void F(boolean z) {
        w02 w02Var = this.f.a.I0;
        if (w02Var == null || !z || w02Var == null) {
            return;
        }
        w02Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.b0 = z;
        ee2 ee2Var = this.e0;
        if (ee2Var != null) {
            ee2Var.invalidate();
        }
    }

    public final void H() {
        pw1 pw1Var;
        yx1 yx1Var = this.f.a.H3;
        vt1 vt1Var = yx1Var != null ? yx1Var.E0 : null;
        if (vt1Var == null || (pw1Var = this.I0) == null) {
            return;
        }
        if (pw1Var != vt1Var) {
            mt mtVar = this.L0;
            if (pw1Var != null) {
                pw1Var.v0(mtVar);
            }
            this.I0 = vt1Var;
            vt1Var.i(mtVar);
        }
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J0, 0.0f);
        this.K0 = ofFloat;
        ofFloat.addUpdateListener(new mt3(this, (byte) 2));
        this.K0.addListener(new zi2((Object) this, (byte) 18));
        this.K0.setDuration(300L);
        this.K0.setInterpolator(m93.h);
        this.K0.start();
    }

    public final void I(float f, float f2) {
        xt3 xt3Var = this.s;
        if (xt3Var != null && (xt3Var.d1 != f || xt3Var.c1 != f2)) {
            xt3Var.d1 = f;
            xt3Var.c1 = f2;
            xt3Var.invalidate();
        }
        ku3 ku3Var = this.w;
        if (ku3Var != null) {
            if (ku3Var.p0 == f && ku3Var.o0 == f2) {
                return;
            }
            ku3Var.p0 = f;
            ku3Var.o0 = f2;
            ku3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i) {
        this.r = i;
        w02 w02Var = this.f.a.I0;
        if (w02Var != null) {
            w02Var.r1 = s();
        }
    }

    public final void M(boolean z) {
        String str;
        os3 os3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.s0 = z;
        if (b == 4 && (os3Var = this.K) != null) {
            os3Var.b();
        }
        m();
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.E0 = null;
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.D1 = 0.0f;
        chatActivityEnterView.E2();
        Editable text = eVar.a.I0.getText();
        byte b2 = this.r;
        if (b2 == 3 || b2 == 4) {
            this.w.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
            H();
            cv3 cv3Var = this.I;
            if (cv3Var != null) {
                cv3Var.f(false);
            }
        }
        this.M = null;
        this.N = os3.c;
        int length = text == null ? 0 : text.length();
        if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
            this.P = true;
            text.append(' ');
            this.P = false;
            length++;
        }
        this.L = length;
        this.Q = "";
        this.R = 0;
        this.S = false;
        J(1);
        eVar.b();
        this.Y = SystemClock.uptimeMillis();
        cn.r(this.o0);
        ot3 ot3Var = this.q0;
        DictationAsr.t0(ot3Var);
        DictationAsr.p(ot3Var);
        Q(true);
        if (!z) {
            a(1.0f, 220L, m93.h);
        }
        cn.r(this.x0);
        xt3 xt3Var = this.s;
        float[] fArr = this.l0;
        int i = this.r0;
        xt3Var.getClass();
        boolean z2 = fArr != null;
        xt3Var.U = z2;
        if (z2) {
            xt3Var.V = fArr[0] - xt3Var.getLeft();
            xt3Var.W = fArr[1] - xt3Var.getTop();
            xt3Var.a0.setColor(i);
        }
        xt3 xt3Var2 = this.s;
        float[] fArr2 = this.m0;
        int i2 = this.n0;
        int[] iArr = xt3Var2.r0;
        boolean z3 = fArr2 != null;
        xt3Var2.D0 = z3;
        if (z3) {
            xt3Var2.getLocationInWindow(iArr);
            xt3Var2.E0 = fArr2[0] - iArr[0];
            xt3Var2.F0 = fArr2[1] - iArr[1];
            xt3Var2.G0 = fArr2[2];
            xt3Var2.H0 = i2;
            xt3Var2.I0 = 0L;
            Drawable drawable = xt3Var2.M0;
            if (drawable == null) {
                drawable = xt3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                xt3Var2.M0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.m0 == null) {
            str = "null";
        } else {
            str = ((int) this.m0[0]) + "," + ((int) this.m0[1]) + " r" + ((int) this.m0[2]);
        }
        tk4.b("Dictation: commit morph from circle ".concat(str));
        this.m0 = null;
        this.l0 = null;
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
        String G0 = DictationAsr.G0();
        this.w.setLanguage(G0 != null ? L(G0) : null);
        this.w.setDetected(DictationAsr.Y() ? O0 : null);
        this.w.setSettings(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.v0 = uptimeMillis;
        this.u0 = uptimeMillis;
        this.Y = uptimeMillis;
        this.t0 = 0L;
        if (!z) {
            cn.h3(this.w0, 300L);
        }
        boolean z4 = pq7.f1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        xu3 xu3Var = new xu3(this.h, chatActivityEnterView2.U, chatActivityEnterView2.I3, z4, this);
        this.J = xu3Var;
        xu3Var.A = true;
        tk4.b("Dictation: start simulated=" + z4);
        xu3 xu3Var2 = this.J;
        xu3Var2.i();
        cn.h3(new dk3(this, xu3Var2, (byte) 19), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList N() {
        m();
        ArrayList arrayList = new ArrayList();
        arrayList.add(os3.c);
        arrayList.addAll(this.K.c());
        return arrayList;
    }

    public final void O() {
        Editable text = this.f.a.I0.getText();
        if (text == null || text.length() <= 0 || text.length() != this.L || !Character.isWhitespace(text.charAt(text.length() - 1))) {
            return;
        }
        this.P = true;
        text.delete(text.length() - 1, text.length());
        this.P = false;
    }

    public final void P() {
        Drawable backgroundImage;
        if (!this.j0) {
            this.j0 = true;
            ArrayList arrayList = zt3.g;
            mf3 mf3Var = this.i0;
            if (!arrayList.contains(mf3Var)) {
                arrayList.add(mf3Var);
            }
        }
        try {
            i6b i6bVar = this.f.a.e2;
            if ((i6bVar != null) && (backgroundImage = i6bVar.getBackgroundImage()) != null) {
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
                this.h0 = Color.rgb((int) (j / 64), (int) (j2 / 64), (int) (j3 / 64));
            }
        } catch (Throwable unused) {
        }
        int i3 = l8c.X5;
        h8c h8cVar = this.n;
        int u0 = l8c.u0(i3, h8cVar);
        boolean c = yt3.c(u0);
        yt3 yt3Var = this.x;
        if (yt3Var.h != c) {
            yt3Var.h = c;
        }
        int i4 = l8c.Je;
        yt3.h(l8c.u0(i4, h8cVar));
        yt3Var.g(this.h0, l8c.u0(i4, h8cVar));
        int[] iArr = yt3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (sa5.e != i5 || sa5.f != i6) {
            sa5.e = i5;
            sa5.f = i6;
            Arrays.fill(sa5.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = l8c.u0(i4, h8cVar) | (-16777216);
            xt3 xt3Var = this.s;
            int f = or2.f(0.1f, u02, iArr[6]);
            int i7 = iArr[4];
            xt3Var.h1 = u02;
            xt3Var.i1 = f;
            xt3Var.j1 = i7;
            if (!xt3Var.s0) {
                xt3Var.t0 = u02;
                xt3Var.u0 = f;
                xt3Var.v0 = null;
                xt3Var.invalidate();
            }
            this.s.setDayIconBase(l8c.u0(l8c.Fl, h8cVar));
        }
        this.A0 = null;
        ee2 ee2Var = this.e0;
        if (ee2Var != null) {
            ee2Var.invalidate();
        }
        xt3 xt3Var2 = this.s;
        if (xt3Var2 != null) {
            int i8 = l8c.Fl;
            int u03 = l8c.u0(i8, h8cVar);
            int u04 = l8c.u0(i4, h8cVar);
            xt3Var2.d.setColor(u03);
            xt3Var2.e.setColor(u04);
            xt3Var2.f.setColor(u04);
            xt3Var2.invalidate();
            xt3 xt3Var3 = this.s;
            int u05 = l8c.u0(i8, h8cVar);
            Paint paint = xt3Var3.g0;
            Paint paint2 = xt3Var3.f0;
            xt3Var3.s0 = c;
            xt3Var3.t0 = c ? yt3.e(-13665281) : xt3Var3.h1;
            xt3Var3.u0 = c ? yt3.e(-7447553) : xt3Var3.i1;
            xt3Var3.v0 = null;
            xt3Var3.e0.setColor(c ? 1714435648 : -1493172225);
            ds1.r(paint2, Paint.Style.STROKE, 0.66f);
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(cn.O(1.0f), 0.0f, cn.O(0.33333334f), c ? 1711276032 : 855638016);
            xt3Var3.h0.setColor(u05);
            xt3Var3.invalidate();
            this.s.setSendIconColor(l8c.u0(l8c.Nf, h8cVar));
        }
        cv3 cv3Var = this.I;
        if (cv3Var != null) {
            cv3Var.c(x(l8c.u0(i4, h8cVar), u0, c), l8c.u0(l8c.Fe, h8cVar), c);
        }
        ku3 ku3Var = this.w;
        if (ku3Var != null) {
            ku3Var.f();
        }
    }

    public final void Q(boolean z) {
        String concat = !DictationAsr.h0(new long[2]) ? null : " ".concat(xo6.a0(null, null, 2131744778, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.p0)) {
            this.p0 = concat;
            e eVar = this.f;
            if (concat == null) {
                eVar.d(xo6.M0(2131744763, null));
                return;
            }
            String M02 = xo6.M0(2131744777, null);
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.c2("", true);
            w02 w02Var = chatActivityEnterView.I0;
            if (w02Var != null) {
                w02Var.r(TextUtils.concat(M02, concat));
            }
        }
    }

    public final void a(float f, long j, m93 m93Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new mt3(this, (byte) 1));
        this.g0.setDuration(j);
        this.g0.setInterpolator(m93Var);
        this.g0.start();
    }

    public final void b(ns3 ns3Var) {
        boolean z;
        if (this.r == 3) {
            if (this.L > this.f.a.I0.length()) {
                this.L = 0;
            }
            String str = this.M;
            if (str != null) {
                z = true;
            } else {
                str = B();
                this.M = str;
                z = false;
            }
            if (TextUtils.isEmpty(str.trim())) {
                if (z) {
                    return;
                }
                this.M = null;
                return;
            }
            J(4);
            this.b = 0L;
            this.Z = SystemClock.uptimeMillis();
            this.w.e(ns3Var.d ? xo6.M0(2131744774, null) : xo6.a0(null, null, 2131744787, ns3Var.a()), true);
            this.I.a();
            this.I.f(true);
            this.x.f();
            xt3 xt3Var = this.s;
            if (xt3Var != null) {
                xt3Var.U0 = SystemClock.uptimeMillis();
                xt3Var.setVisibility(0);
                xt3Var.y = true;
                xt3Var.H = false;
                xt3Var.U = false;
                xt3Var.D0 = false;
                xt3Var.O0 = false;
                xt3Var.o0 = false;
                xt3Var.o1 = false;
                xt3Var.I.f(true, 1.0f);
                xt3Var.J.f(true, 0.0f);
                xt3Var.K.f(true, 0.0f);
                xt3Var.L.f(true, 0.0f);
                xt3Var.M.f(true, 1.0f);
                xt3Var.R0.f(true, 0.0f);
                xt3Var.e1 = 0L;
                xt3Var.Q0.f(true, 1.0f);
                xt3Var.O = 3;
                xt3Var.invalidate();
            }
            ee2 ee2Var = this.e0;
            if (ee2Var != null) {
                ee2Var.invalidate();
            }
            ns3 ns3Var2 = this.N;
            this.N = ns3Var;
            this.K.a(ns3Var, str, new vh((Object) this, (Object) ns3Var2, z, (Object) ns3Var, (byte) 4));
        }
    }

    @Override // wu3
    public final void e(String str, String str2) {
        if (s()) {
            byte b = 0;
            if (!TextUtils.isEmpty(str)) {
                String A = A(str);
                if (this.R <= 0 || !A.isEmpty()) {
                    this.P = true;
                    this.I.e(this.L, -1, A);
                    this.P = false;
                }
            }
            cv3 cv3Var = this.I;
            Editable editableText = cv3Var.a.getEditableText();
            if (editableText != null) {
                cv3Var.d(editableText, editableText.length());
            }
            e eVar = this.f;
            w02 w02Var = eVar.a.I0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && w02Var != null) {
                inputMethodManager.restartInput(w02Var);
            }
            this.J = null;
            if (str2 != null) {
                tk4.b("Dictation: stopped with error: ".concat(str2));
            }
            if (z() <= 0 && (this.R <= 0 || eVar.a.I0.getText().toString().trim().length() <= 0)) {
                l();
                O();
                this.w.setIsland(false);
                this.w.setSettings(false);
                this.w.setStopMode(false);
                H();
                J(0);
                eVar.b();
                return;
            }
            J(3);
            eVar.b();
            this.L = 0;
            this.s.setCancelShown(false);
            if (!this.s0) {
                h();
            }
            this.s.setHandOff(true);
            this.s.setRightMode(2);
            eVar.d(null);
            G(false);
            this.T = 0.0f;
            cn.h3(this.x0, 460L);
            this.w.setStopMode(false);
            this.w.e(xo6.M0(2131744775, null), false);
            w02 w02Var2 = eVar.a.I0;
            w02Var2.setSelection(w02Var2.length());
            if (!this.s0) {
                w02Var2.requestFocus();
                cn.h3(new kg3((Object) w02Var2, (byte) 20), 120L);
            }
            cn.h3(new ot3(this, b), 90L);
        }
    }

    @Override // wu3
    public final void f(String[] strArr, float[] fArr, int i) {
        ku3 ku3Var = this.w;
        if (ku3Var != null) {
            ku3Var.setDetected(d(strArr, fArr, i));
        }
    }

    @Override // wu3
    public final void g(float f) {
        ChatActivityEnterView chatActivityEnterView;
        ChatActivityEnterView.RecordCircle recordCircle;
        this.T = f;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (f > 0.38f) {
            long j = this.t0;
            if (j == 0) {
                this.t0 = uptimeMillis;
                j = uptimeMillis;
            }
            if (uptimeMillis - j >= 150) {
                this.Y = uptimeMillis;
            }
        } else {
            this.t0 = 0L;
        }
        xt3 xt3Var = this.s;
        if (xt3Var != null) {
            xt3Var.setLevel(f);
        }
        if (this.s0 && (recordCircle = (chatActivityEnterView = this.f.a).F2) != null && chatActivityEnterView.x3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    public final void h() {
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E0 = ofFloat;
        ofFloat.addUpdateListener(new mt3(this, (byte) 0));
        this.E0.setDuration(220L);
        this.E0.setInterpolator(m93.g);
        this.E0.start();
    }

    @Override // wu3
    public final void i(String str) {
        k(-1, str);
    }

    public final void j(long j, long j2) {
        xt3 xt3Var = this.s;
        if (xt3Var == null) {
            return;
        }
        if (xt3Var.O == 3) {
            xt3Var.e1 = SystemClock.uptimeMillis() + j;
            xt3Var.f1 = Math.max(1L, j2);
            xt3Var.invalidate();
        }
        cn.h3(new ot3(this, (byte) 6), j + j2 + 60);
    }

    @Override // wu3
    public final void k(int i, String str) {
        if (s()) {
            this.u0 = SystemClock.uptimeMillis();
            if (str == null) {
                str = "";
            }
            String A = A(str);
            int max = i < 0 ? -1 : Math.max(0, Math.min(A.length(), i - (str.length() - A.length())));
            this.P = true;
            this.I.e(this.L, max, A);
            this.P = false;
        }
    }

    public final void l() {
        cn.r(this.w0);
        xt3 xt3Var = this.s;
        if (xt3Var != null) {
            xt3Var.setStopIsland(false);
        }
        cn.r(this.x0);
        cn.r(this.o0);
        ot3 ot3Var = this.y0;
        cn.r(ot3Var);
        ot3 ot3Var2 = this.z0;
        cn.r(ot3Var2);
        xt3 xt3Var2 = this.s;
        xt3Var2.O0 = true;
        xt3Var2.U = false;
        SystemClock.uptimeMillis();
        if (xt3Var2.M0 == null) {
            Drawable mutate = xt3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            xt3Var2.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        xt3Var2.invalidate();
        if (!this.s0) {
            h();
        }
        G(false);
        this.T = 0.0f;
        cn.h3(ot3Var, 30L);
        cn.h3(ot3Var2, 310L);
    }

    public final void m() {
        io0 io0Var;
        ao0 ao0Var;
        e eVar = this.f;
        i6b i6bVar = eVar.a.e2;
        xt3 xt3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (xt3Var == null) {
            xt3 xt3Var2 = new xt3(context, this);
            this.s = xt3Var2;
            xt3Var2.setBorderColorSource(new nt3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        xt3 xt3Var3 = this.s;
        if (parent != i6bVar) {
            cn.F2(xt3Var3);
            i6bVar.addView(this.s, mgf.e(-1, -1, 80));
        } else {
            xt3Var3.bringToFront();
        }
        xt3 xt3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        vz1 vz1Var = chatActivityEnterView.U0;
        a aVar = chatActivityEnterView.d1;
        xt3Var4.b = vz1Var;
        xt3Var4.c = aVar;
        xt3Var4.setBubbleProvider(new ei3(this));
        ku3 ku3Var = this.w;
        if (ku3Var == null) {
            ku3Var = new ku3(context, this.n, this);
            this.w = ku3Var;
        }
        ViewParent parent2 = ku3Var.getParent();
        ku3 ku3Var2 = this.w;
        if (parent2 != i6bVar) {
            cn.F2(ku3Var2);
            i6bVar.addView(this.w, mgf.e(-1, -1, 80));
        } else {
            ku3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        float f = ChatActivityEnterView.s9;
        ee2 I0 = chatActivityEnterView2.I0();
        ee2 ee2Var = this.e0;
        if (I0 != ee2Var) {
            if (ee2Var != null) {
                ee2Var.f = null;
            }
            this.e0 = I0;
            this.c0 = I0 != null ? new io(I0, 0L, 380L, new m93(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = I0 != null ? new io(I0, 1L, 300L, m93.g) : null;
        }
        ee2 ee2Var2 = this.e0;
        if (ee2Var2 != null) {
            ee2Var2.f = new nt3(this, (byte) 1);
            ko0 ko0Var = eVar.a.N1;
            if (ko0Var != null && (io0Var = ee2Var2.r) != null && (ao0Var = io0Var.w) != null) {
                io0 c = ko0Var.c(this.w, ao0Var, false);
                io0 c2 = ko0Var.c(this.w, this.e0.r.w, false);
                ku3 ku3Var3 = this.w;
                io0 c3 = ko0Var.c(ku3Var3, this.e0.r.w, false);
                ku3Var3.L = c;
                ku3Var3.M = c2;
                ku3Var3.N = c3;
                c.s(cn.M(18.0f));
                c2.s(cn.M(18.0f));
                c3.s(cn.M(18.0f));
                ku3 ku3Var4 = this.w;
                ku3Var4.setGearGlass(ko0Var.c(ku3Var4, this.e0.r.w, false));
                xt3 xt3Var5 = this.s;
                if (xt3Var5 != null) {
                    xt3Var5.setStopGlass(ko0Var.c(xt3Var5, new bs5(), false));
                }
            }
        }
        w02 w02Var = eVar.a.I0;
        if (this.I == null) {
            cv3 cv3Var = new cv3(w02Var);
            this.I = cv3Var;
            cv3Var.h = new nt3(this, (byte) 2);
            this.a = new lu3(w02Var);
            w02Var.addTextChangedListener(this.k0);
        }
        if (this.K == null) {
            this.K = new os3(eVar.a.U);
        }
        P();
    }

    public final void n() {
        xu3 xu3Var = this.J;
        if (xu3Var != null) {
            xu3Var.c();
        }
        this.J = null;
        os3 os3Var = this.K;
        if (os3Var != null) {
            os3Var.b();
        }
        if (s()) {
            l();
        }
        ku3 ku3Var = this.w;
        if (ku3Var != null) {
            ku3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.M = null;
        J(0);
        G(false);
        lu3 lu3Var = this.a;
        if (lu3Var != null) {
            lu3Var.c();
        }
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.I1 = 0L;
        chatActivityEnterView.J1 = null;
        xt3 xt3Var = this.s;
        if (xt3Var != null && xt3Var.getRightMode() == 3) {
            this.s.e();
        }
        cv3 cv3Var = this.I;
        if (cv3Var != null) {
            cv3Var.f(false);
        }
        F(false);
        H();
        eVar.b();
    }

    @Override // wu3
    public final void o(String str) {
        ku3 ku3Var = this.w;
        if (ku3Var != null) {
            ku3Var.setLanguage(str == null ? null : L(str));
        }
    }

    public final boolean p(RectF rectF) {
        io0 io0Var;
        ee2 ee2Var = this.e0;
        if (ee2Var == null || (io0Var = ee2Var.r) == null) {
            return false;
        }
        Rect rect = io0Var.V.m;
        if (rect.isEmpty()) {
            return false;
        }
        this.e0.getLocationInWindow(this.H);
        rectF.set(rect);
        rectF.offset(r3[0], r3[1]);
        return true;
    }

    public final boolean q() {
        return this.r != 0;
    }

    public final boolean r() {
        return this.s0 && this.r != 0;
    }

    public final boolean s() {
        byte b = this.r;
        return b == 1 || b == 2;
    }

    public final boolean u(float[] fArr) {
        w02 w02Var = this.f.a.I0;
        if (this.e0 == null || w02Var == null || w02Var.getLayout() == null) {
            return false;
        }
        this.e0.getLocationInWindow(this.F0);
        w02Var.getLocationInWindow(this.G0);
        fArr[0] = (w02Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - w02Var.getScrollX();
        fArr[1] = (w02Var.getTotalPaddingTop() + (r5[1] - r3[1])) - w02Var.getScrollY();
        return true;
    }

    public final void v() {
        if (s()) {
            xu3 xu3Var = this.J;
            if (xu3Var != null) {
                xu3Var.c();
            }
            this.J = null;
            e eVar = this.f;
            Editable text = eVar.a.I0.getText();
            if (text != null && this.L <= text.length()) {
                this.P = true;
                this.I.a();
                text.delete(this.L, text.length());
                this.P = false;
            }
            O();
            l();
            F(false);
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            H();
            J(0);
            eVar.b();
        }
    }

    public final void w() {
        if (this.r == 1) {
            cn.r(this.w0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            xu3 xu3Var = this.J;
            if (xu3Var != null) {
                xu3Var.p();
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
        io0 io0Var;
        boolean c = yt3.c(l8c.u0(l8c.X5, this.n));
        boolean z2 = true;
        if (this.a != null && this.e0 != null) {
            float[] fArr = this.H0;
            if (u(fArr) && (io0Var = this.e0.r) != null) {
                if (!io0Var.V.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, yt3.e(c ? -7358721 : -15363160), c);
                    this.I.f(false);
                    e eVar = this.f;
                    if (!z) {
                        w02 w02Var = eVar.a.I0;
                        Editable text = w02Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = w02Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (w02Var.getWidth() - w02Var.getTotalPaddingLeft()) - w02Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), w02Var.getPaint(), width).setLineSpacing(w02Var.getLineSpacingExtra(), w02Var.getLineSpacingMultiplier()).setIncludePad(w02Var.getIncludeFontPadding()).build().getLineCount();
                        m93 m93Var = lu3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        m93 m93Var2 = lu3.J;
                        ChatActivityEnterView chatActivityEnterView = eVar.a;
                        chatActivityEnterView.I1 = uptimeMillis + max;
                        chatActivityEnterView.J1 = m93Var2;
                        int min = Math.min(this.L, text.length());
                        this.P = true;
                        this.I.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        w02Var.setSelection(text.length());
                        this.P = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(w02Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        lu3 lu3Var = this.a;
                        this.a.H = new o50(this, min2, Math.min(lu3Var.h(((lu3Var.w + lu3Var.x) * 0.9f) + (lu3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (lu3Var.F * 1000.0f)), max), (byte) 3);
                        ee2 ee2Var = this.e0;
                        if (ee2Var != null) {
                            ee2Var.invalidate();
                        }
                        cn.h3(new ot3(this, (byte) 3), max + 32);
                        return;
                    }
                    j(0L, 240L);
                    w02 w02Var2 = eVar.a.I0;
                    Editable text2 = w02Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.L, text2.length());
                        this.P = true;
                        this.I.a();
                        text2.replace(min3, text2.length(), str);
                        cv3 cv3Var = this.I;
                        int length = str.length() + min3;
                        Editable editableText = cv3Var.a.getEditableText();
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
                                        zu3 zu3Var = new zu3(j2 + 260, cv3Var.b, cv3Var.c);
                                        zu3Var.b = j2;
                                        editableText.setSpan(zu3Var, min3, i2, 33);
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
                            cv3Var.g();
                        }
                        this.a0 = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        ee2 ee2Var2 = this.e0;
                        if (ee2Var2 != null) {
                            ee2Var2.invalidate();
                        }
                        w02Var2.setSelection(editable.length());
                        this.P = false;
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        this.I.f(false);
        e eVar2 = this.f;
        if (!z) {
        }
    }

    public final int z() {
        Editable text = this.f.a.I0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.L, text.length()));
    }
}
