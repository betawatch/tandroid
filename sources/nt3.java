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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nt3 implements qu3 {
    public static final d93 M0 = new d93(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap N0 = new HashMap();
    public static final String[] O0;
    public LinearGradient A0;
    public boolean B0;
    public float C0;
    public ValueAnimator E0;
    public wu3 I;
    public iw1 I0;
    public ru3 J;
    public float J0;
    public is3 K;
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
    public fu3 a;
    public long a0;
    public long b;
    public boolean b0;
    public float c;
    public go c0;
    public boolean d;
    public go e;
    public wd2 e0;
    public final e f;
    public float f0;
    public ValueAnimator g0;
    public final Context h;
    public boolean j0;
    public float[] l0;
    public float[] m0;
    public final krd n;
    public int n0;
    public String p0;
    public int r0;
    public qt3 s;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public eu3 w;
    public byte r = 0;
    public final rt3 x = new rt3();
    public final RectF y = new RectF();
    public final int[] H = new int[2];
    public hs3 N = is3.c;
    public String Q = "";
    public long W = -100000;
    public final RectF d0 = new RectF();
    public int h0 = -6440822;
    public final ef3 i0 = new ef3((byte) 26);
    public final d7 k0 = new d7(this, 17);
    public final ht3 o0 = new ht3(this, 7);
    public final ht3 q0 = new ht3(this, 8);
    public final o1 w0 = new o1(this, 23);
    public final ht3 x0 = new ht3(this, 9);
    public final ht3 y0 = new ht3(this, 10);
    public final ht3 z0 = new ht3(this, 11);
    public final Matrix D0 = new Matrix();
    public final int[] F0 = new int[2];
    public final int[] G0 = new int[2];
    public final float[] H0 = new float[2];
    public final kt L0 = new kt(this, 4);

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

    public nt3(Context context, e eVar) {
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
        x51 Y = x51.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            mk4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, qo6.M0(2131754986, null), an.X2(qo6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        ys3 j0 = DictationAsr.j0(language);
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
        String K0 = qo6.K0(sb.toString());
        if (!TextUtils.isEmpty(K0)) {
            return K0;
        }
        Locale locale = qo6.D0().y;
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
        Arrays.sort(numArr, new ms3(fArr, (byte) 1));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = w50.k(new StringBuilder("tinylid: "), i < 1000 ? xr1.o(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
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
        Locale locale = qo6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String H0 = a8e.H0(language);
            return H0 != null ? H0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int x(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && gr2.g(i5, i4) < 4.5d; i6++) {
            i5 = gr2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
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
        ru3 ru3Var;
        DictationAsr.C0(str);
        DictationAsr.E(DictationAsr.j0(str), str);
        this.w.setLanguage(L(str));
        if (this.r != 1 || (ru3Var = this.J) == null) {
            return;
        }
        ru3Var.m(str);
    }

    public final void E() {
        mk4.b("Dictation: send from listening (" + z() + " chars)");
        ru3 ru3Var = this.J;
        if (ru3Var != null) {
            ru3Var.c();
        }
        this.J = null;
        an.r(this.w0);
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
        p02 p02Var = this.f.a.I0;
        if (p02Var == null || !z || p02Var == null) {
            return;
        }
        p02Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.b0 = z;
        wd2 wd2Var = this.e0;
        if (wd2Var != null) {
            wd2Var.invalidate();
        }
    }

    public final void H() {
        iw1 iw1Var;
        rx1 rx1Var = this.f.a.H3;
        pt1 pt1Var = rx1Var != null ? rx1Var.E0 : null;
        if (pt1Var == null || (iw1Var = this.I0) == null) {
            return;
        }
        if (iw1Var != pt1Var) {
            kt ktVar = this.L0;
            if (iw1Var != null) {
                iw1Var.v0(ktVar);
            }
            this.I0 = pt1Var;
            pt1Var.i(ktVar);
        }
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J0, 0.0f);
        this.K0 = ofFloat;
        ofFloat.addUpdateListener(new ft3(this, (byte) 2));
        this.K0.addListener(new qi2((Object) this, (byte) 18));
        this.K0.setDuration(300L);
        this.K0.setInterpolator(d93.h);
        this.K0.start();
    }

    public final void I(float f, float f2) {
        qt3 qt3Var = this.s;
        if (qt3Var != null && (qt3Var.d1 != f || qt3Var.c1 != f2)) {
            qt3Var.d1 = f;
            qt3Var.c1 = f2;
            qt3Var.invalidate();
        }
        eu3 eu3Var = this.w;
        if (eu3Var != null) {
            if (eu3Var.p0 == f && eu3Var.o0 == f2) {
                return;
            }
            eu3Var.p0 = f;
            eu3Var.o0 = f2;
            eu3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i) {
        this.r = i;
        p02 p02Var = this.f.a.I0;
        if (p02Var != null) {
            p02Var.r1 = s();
        }
    }

    public final void M(boolean z) {
        String str;
        is3 is3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.s0 = z;
        if (b == 4 && (is3Var = this.K) != null) {
            is3Var.b();
        }
        n();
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
            wu3 wu3Var = this.I;
            if (wu3Var != null) {
                wu3Var.f(false);
            }
        }
        this.M = null;
        this.N = is3.c;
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
        an.r(this.o0);
        ht3 ht3Var = this.q0;
        DictationAsr.t0(ht3Var);
        DictationAsr.p(ht3Var);
        Q(true);
        if (!z) {
            a(1.0f, 220L, d93.h);
        }
        an.r(this.x0);
        qt3 qt3Var = this.s;
        float[] fArr = this.l0;
        int i = this.r0;
        qt3Var.getClass();
        boolean z2 = fArr != null;
        qt3Var.U = z2;
        if (z2) {
            qt3Var.V = fArr[0] - qt3Var.getLeft();
            qt3Var.W = fArr[1] - qt3Var.getTop();
            qt3Var.a0.setColor(i);
        }
        qt3 qt3Var2 = this.s;
        float[] fArr2 = this.m0;
        int i2 = this.n0;
        int[] iArr = qt3Var2.r0;
        boolean z3 = fArr2 != null;
        qt3Var2.D0 = z3;
        if (z3) {
            qt3Var2.getLocationInWindow(iArr);
            qt3Var2.E0 = fArr2[0] - iArr[0];
            qt3Var2.F0 = fArr2[1] - iArr[1];
            qt3Var2.G0 = fArr2[2];
            qt3Var2.H0 = i2;
            qt3Var2.I0 = 0L;
            Drawable drawable = qt3Var2.M0;
            if (drawable == null) {
                drawable = qt3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                qt3Var2.M0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.m0 == null) {
            str = "null";
        } else {
            str = ((int) this.m0[0]) + "," + ((int) this.m0[1]) + " r" + ((int) this.m0[2]);
        }
        mk4.b("Dictation: commit morph from circle ".concat(str));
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
            an.i3(this.w0, 300L);
        }
        boolean z4 = kq7.g1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        ru3 ru3Var = new ru3(this.h, chatActivityEnterView2.U, chatActivityEnterView2.I3, z4, this);
        this.J = ru3Var;
        ru3Var.A = true;
        mk4.b("Dictation: start simulated=" + z4);
        ru3 ru3Var2 = this.J;
        ru3Var2.i();
        an.i3(new uj3(this, ru3Var2, (byte) 19), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(is3.c);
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
            ArrayList arrayList = st3.g;
            ef3 ef3Var = this.i0;
            if (!arrayList.contains(ef3Var)) {
                arrayList.add(ef3Var);
            }
        }
        try {
            b6b b6bVar = this.f.a.e2;
            if ((b6bVar != null) && (backgroundImage = b6bVar.getBackgroundImage()) != null) {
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
        int i3 = ord.X5;
        krd krdVar = this.n;
        int u0 = ord.u0(i3, krdVar);
        boolean c = rt3.c(u0);
        rt3 rt3Var = this.x;
        if (rt3Var.h != c) {
            rt3Var.h = c;
        }
        int i4 = ord.Je;
        rt3.h(ord.u0(i4, krdVar));
        rt3Var.g(this.h0, ord.u0(i4, krdVar));
        int[] iArr = rt3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (ma5.e != i5 || ma5.f != i6) {
            ma5.e = i5;
            ma5.f = i6;
            Arrays.fill(ma5.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = ord.u0(i4, krdVar) | (-16777216);
            qt3 qt3Var = this.s;
            int f = gr2.f(0.1f, u02, iArr[6]);
            int i7 = iArr[4];
            qt3Var.h1 = u02;
            qt3Var.i1 = f;
            qt3Var.j1 = i7;
            if (!qt3Var.s0) {
                qt3Var.t0 = u02;
                qt3Var.u0 = f;
                qt3Var.v0 = null;
                qt3Var.invalidate();
            }
            this.s.setDayIconBase(ord.u0(ord.Fl, krdVar));
        }
        this.A0 = null;
        wd2 wd2Var = this.e0;
        if (wd2Var != null) {
            wd2Var.invalidate();
        }
        qt3 qt3Var2 = this.s;
        if (qt3Var2 != null) {
            int i8 = ord.Fl;
            int u03 = ord.u0(i8, krdVar);
            int u04 = ord.u0(i4, krdVar);
            qt3Var2.d.setColor(u03);
            qt3Var2.e.setColor(u04);
            qt3Var2.f.setColor(u04);
            qt3Var2.invalidate();
            qt3 qt3Var3 = this.s;
            int u05 = ord.u0(i8, krdVar);
            Paint paint = qt3Var3.g0;
            Paint paint2 = qt3Var3.f0;
            qt3Var3.s0 = c;
            qt3Var3.t0 = c ? rt3.e(-13665281) : qt3Var3.h1;
            qt3Var3.u0 = c ? rt3.e(-7447553) : qt3Var3.i1;
            qt3Var3.v0 = null;
            qt3Var3.e0.setColor(c ? 1714435648 : -1493172225);
            xr1.r(paint2, Paint.Style.STROKE, 0.66f);
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(an.O(1.0f), 0.0f, an.O(0.33333334f), c ? 1711276032 : 855638016);
            qt3Var3.h0.setColor(u05);
            qt3Var3.invalidate();
            this.s.setSendIconColor(ord.u0(ord.Nf, krdVar));
        }
        wu3 wu3Var = this.I;
        if (wu3Var != null) {
            wu3Var.c(x(ord.u0(i4, krdVar), u0, c), ord.u0(ord.Fe, krdVar), c);
        }
        eu3 eu3Var = this.w;
        if (eu3Var != null) {
            eu3Var.f();
        }
    }

    public final void Q(boolean z) {
        String concat = !DictationAsr.h0(new long[2]) ? null : " ".concat(qo6.a0(null, null, 2131744781, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.p0)) {
            this.p0 = concat;
            e eVar = this.f;
            if (concat == null) {
                eVar.d(qo6.M0(2131744766, null));
                return;
            }
            String M02 = qo6.M0(2131744780, null);
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.c2("", true);
            p02 p02Var = chatActivityEnterView.I0;
            if (p02Var != null) {
                p02Var.r(TextUtils.concat(M02, concat));
            }
        }
    }

    public final void a(float f, long j, d93 d93Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new ft3(this, (byte) 1));
        this.g0.setDuration(j);
        this.g0.setInterpolator(d93Var);
        this.g0.start();
    }

    public final void b(hs3 hs3Var) {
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
            this.w.e(hs3Var.d ? qo6.M0(2131744777, null) : qo6.a0(null, null, 2131744790, hs3Var.a()), true);
            this.I.a();
            this.I.f(true);
            this.x.f();
            qt3 qt3Var = this.s;
            if (qt3Var != null) {
                qt3Var.U0 = SystemClock.uptimeMillis();
                qt3Var.setVisibility(0);
                qt3Var.y = true;
                qt3Var.H = false;
                qt3Var.U = false;
                qt3Var.D0 = false;
                qt3Var.O0 = false;
                qt3Var.o0 = false;
                qt3Var.o1 = false;
                qt3Var.I.f(true, 1.0f);
                qt3Var.J.f(true, 0.0f);
                qt3Var.K.f(true, 0.0f);
                qt3Var.L.f(true, 0.0f);
                qt3Var.M.f(true, 1.0f);
                qt3Var.R0.f(true, 0.0f);
                qt3Var.e1 = 0L;
                qt3Var.Q0.f(true, 1.0f);
                qt3Var.O = 3;
                qt3Var.invalidate();
            }
            wd2 wd2Var = this.e0;
            if (wd2Var != null) {
                wd2Var.invalidate();
            }
            hs3 hs3Var2 = this.N;
            this.N = hs3Var;
            this.K.a(hs3Var, str, new uh((Object) this, (Object) hs3Var2, z, (Object) hs3Var, (byte) 4));
        }
    }

    @Override // qu3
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
            wu3 wu3Var = this.I;
            Editable editableText = wu3Var.a.getEditableText();
            if (editableText != null) {
                wu3Var.d(editableText, editableText.length());
            }
            e eVar = this.f;
            p02 p02Var = eVar.a.I0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && p02Var != null) {
                inputMethodManager.restartInput(p02Var);
            }
            this.J = null;
            if (str2 != null) {
                mk4.b("Dictation: stopped with error: ".concat(str2));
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
            an.i3(this.x0, 460L);
            this.w.setStopMode(false);
            this.w.e(qo6.M0(2131744778, null), false);
            p02 p02Var2 = eVar.a.I0;
            p02Var2.setSelection(p02Var2.length());
            if (!this.s0) {
                p02Var2.requestFocus();
                an.i3(new bg3((Object) p02Var2, (byte) 19), 120L);
            }
            an.i3(new ht3(this, b), 90L);
        }
    }

    @Override // qu3
    public final void f(String[] strArr, float[] fArr, int i) {
        eu3 eu3Var = this.w;
        if (eu3Var != null) {
            eu3Var.setDetected(d(strArr, fArr, i));
        }
    }

    @Override // qu3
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
        qt3 qt3Var = this.s;
        if (qt3Var != null) {
            qt3Var.setLevel(f);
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
        ofFloat.addUpdateListener(new ft3(this, (byte) 0));
        this.E0.setDuration(220L);
        this.E0.setInterpolator(d93.g);
        this.E0.start();
    }

    @Override // qu3
    public final void i(String str) {
        j(-1, str);
    }

    @Override // qu3
    public final void j(int i, String str) {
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

    public final void k(long j, long j2) {
        qt3 qt3Var = this.s;
        if (qt3Var == null) {
            return;
        }
        if (qt3Var.O == 3) {
            qt3Var.e1 = SystemClock.uptimeMillis() + j;
            qt3Var.f1 = Math.max(1L, j2);
            qt3Var.invalidate();
        }
        an.i3(new ht3(this, (byte) 6), j + j2 + 60);
    }

    public final void l() {
        an.r(this.w0);
        qt3 qt3Var = this.s;
        if (qt3Var != null) {
            qt3Var.setStopIsland(false);
        }
        an.r(this.x0);
        an.r(this.o0);
        ht3 ht3Var = this.y0;
        an.r(ht3Var);
        ht3 ht3Var2 = this.z0;
        an.r(ht3Var2);
        qt3 qt3Var2 = this.s;
        qt3Var2.O0 = true;
        qt3Var2.U = false;
        SystemClock.uptimeMillis();
        if (qt3Var2.M0 == null) {
            Drawable mutate = qt3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            qt3Var2.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        qt3Var2.invalidate();
        if (!this.s0) {
            h();
        }
        G(false);
        this.T = 0.0f;
        an.i3(ht3Var, 30L);
        an.i3(ht3Var2, 310L);
    }

    @Override // qu3
    public final void m(String str) {
        eu3 eu3Var = this.w;
        if (eu3Var != null) {
            eu3Var.setLanguage(str == null ? null : L(str));
        }
    }

    public final void n() {
        eo0 eo0Var;
        wn0 wn0Var;
        e eVar = this.f;
        b6b b6bVar = eVar.a.e2;
        qt3 qt3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (qt3Var == null) {
            qt3 qt3Var2 = new qt3(context, this);
            this.s = qt3Var2;
            qt3Var2.setBorderColorSource(new gt3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        qt3 qt3Var3 = this.s;
        if (parent != b6bVar) {
            an.F2(qt3Var3);
            b6bVar.addView(this.s, tzg.e(-1, -1, 80));
        } else {
            qt3Var3.bringToFront();
        }
        qt3 qt3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        oz1 oz1Var = chatActivityEnterView.U0;
        a aVar = chatActivityEnterView.d1;
        qt3Var4.b = oz1Var;
        qt3Var4.c = aVar;
        qt3Var4.setBubbleProvider(new kb5(this));
        eu3 eu3Var = this.w;
        if (eu3Var == null) {
            eu3Var = new eu3(context, this.n, this);
            this.w = eu3Var;
        }
        ViewParent parent2 = eu3Var.getParent();
        eu3 eu3Var2 = this.w;
        if (parent2 != b6bVar) {
            an.F2(eu3Var2);
            b6bVar.addView(this.w, tzg.e(-1, -1, 80));
        } else {
            eu3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        float f = ChatActivityEnterView.s9;
        wd2 I0 = chatActivityEnterView2.I0();
        wd2 wd2Var = this.e0;
        if (I0 != wd2Var) {
            if (wd2Var != null) {
                wd2Var.f = null;
            }
            this.e0 = I0;
            this.c0 = I0 != null ? new go(I0, 0L, 380L, new d93(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = I0 != null ? new go(I0, 1L, 300L, d93.g) : null;
        }
        wd2 wd2Var2 = this.e0;
        if (wd2Var2 != null) {
            wd2Var2.f = new gt3(this, (byte) 1);
            go0 go0Var = eVar.a.N1;
            if (go0Var != null && (eo0Var = wd2Var2.r) != null && (wn0Var = eo0Var.w) != null) {
                eo0 c = go0Var.c(this.w, wn0Var, false);
                eo0 c2 = go0Var.c(this.w, this.e0.r.w, false);
                eu3 eu3Var3 = this.w;
                eo0 c3 = go0Var.c(eu3Var3, this.e0.r.w, false);
                eu3Var3.L = c;
                eu3Var3.M = c2;
                eu3Var3.N = c3;
                c.s(an.M(18.0f));
                c2.s(an.M(18.0f));
                c3.s(an.M(18.0f));
                eu3 eu3Var4 = this.w;
                eu3Var4.setGearGlass(go0Var.c(eu3Var4, this.e0.r.w, false));
                qt3 qt3Var5 = this.s;
                if (qt3Var5 != null) {
                    qt3Var5.setStopGlass(go0Var.c(qt3Var5, new sr5(), false));
                }
            }
        }
        p02 p02Var = eVar.a.I0;
        if (this.I == null) {
            wu3 wu3Var = new wu3(p02Var);
            this.I = wu3Var;
            wu3Var.h = new gt3(this, (byte) 2);
            this.a = new fu3(p02Var);
            p02Var.addTextChangedListener(this.k0);
        }
        if (this.K == null) {
            this.K = new is3(eVar.a.U);
        }
        P();
    }

    public final void o() {
        ru3 ru3Var = this.J;
        if (ru3Var != null) {
            ru3Var.c();
        }
        this.J = null;
        is3 is3Var = this.K;
        if (is3Var != null) {
            is3Var.b();
        }
        if (s()) {
            l();
        }
        eu3 eu3Var = this.w;
        if (eu3Var != null) {
            eu3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.M = null;
        J(0);
        G(false);
        fu3 fu3Var = this.a;
        if (fu3Var != null) {
            fu3Var.c();
        }
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.I1 = 0L;
        chatActivityEnterView.J1 = null;
        qt3 qt3Var = this.s;
        if (qt3Var != null && qt3Var.getRightMode() == 3) {
            this.s.e();
        }
        wu3 wu3Var = this.I;
        if (wu3Var != null) {
            wu3Var.f(false);
        }
        F(false);
        H();
        eVar.b();
    }

    public final boolean p(RectF rectF) {
        eo0 eo0Var;
        wd2 wd2Var = this.e0;
        if (wd2Var == null || (eo0Var = wd2Var.r) == null) {
            return false;
        }
        Rect rect = eo0Var.V.m;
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
        p02 p02Var = this.f.a.I0;
        if (this.e0 == null || p02Var == null || p02Var.getLayout() == null) {
            return false;
        }
        this.e0.getLocationInWindow(this.F0);
        p02Var.getLocationInWindow(this.G0);
        fArr[0] = (p02Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - p02Var.getScrollX();
        fArr[1] = (p02Var.getTotalPaddingTop() + (r5[1] - r3[1])) - p02Var.getScrollY();
        return true;
    }

    public final void v() {
        if (s()) {
            ru3 ru3Var = this.J;
            if (ru3Var != null) {
                ru3Var.c();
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
            an.r(this.w0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            ru3 ru3Var = this.J;
            if (ru3Var != null) {
                ru3Var.p();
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
        eo0 eo0Var;
        boolean c = rt3.c(ord.u0(ord.X5, this.n));
        boolean z2 = true;
        if (this.a != null && this.e0 != null) {
            float[] fArr = this.H0;
            if (u(fArr) && (eo0Var = this.e0.r) != null) {
                if (!eo0Var.V.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, rt3.e(c ? -7358721 : -15363160), c);
                    this.I.f(false);
                    e eVar = this.f;
                    if (!z) {
                        p02 p02Var = eVar.a.I0;
                        Editable text = p02Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = p02Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (p02Var.getWidth() - p02Var.getTotalPaddingLeft()) - p02Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), p02Var.getPaint(), width).setLineSpacing(p02Var.getLineSpacingExtra(), p02Var.getLineSpacingMultiplier()).setIncludePad(p02Var.getIncludeFontPadding()).build().getLineCount();
                        d93 d93Var = fu3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        d93 d93Var2 = fu3.J;
                        ChatActivityEnterView chatActivityEnterView = eVar.a;
                        chatActivityEnterView.I1 = uptimeMillis + max;
                        chatActivityEnterView.J1 = d93Var2;
                        int min = Math.min(this.L, text.length());
                        this.P = true;
                        this.I.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        p02Var.setSelection(text.length());
                        this.P = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(p02Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        fu3 fu3Var = this.a;
                        this.a.H = new m50(this, min2, Math.min(fu3Var.h(((fu3Var.w + fu3Var.x) * 0.9f) + (fu3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (fu3Var.F * 1000.0f)), max), (byte) 3);
                        wd2 wd2Var = this.e0;
                        if (wd2Var != null) {
                            wd2Var.invalidate();
                        }
                        an.i3(new ht3(this, (byte) 3), max + 32);
                        return;
                    }
                    k(0L, 240L);
                    p02 p02Var2 = eVar.a.I0;
                    Editable text2 = p02Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.L, text2.length());
                        this.P = true;
                        this.I.a();
                        text2.replace(min3, text2.length(), str);
                        wu3 wu3Var = this.I;
                        int length = str.length() + min3;
                        Editable editableText = wu3Var.a.getEditableText();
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
                                        tu3 tu3Var = new tu3(j2 + 260, wu3Var.b, wu3Var.c);
                                        tu3Var.b = j2;
                                        editableText.setSpan(tu3Var, min3, i2, 33);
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
                            wu3Var.g();
                        }
                        this.a0 = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        wd2 wd2Var2 = this.e0;
                        if (wd2Var2 != null) {
                            wd2Var2.invalidate();
                        }
                        p02Var2.setSelection(editable.length());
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
