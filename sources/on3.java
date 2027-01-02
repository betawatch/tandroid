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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.a;
import org.telegram.ui.Components.e;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class on3 implements ro3 {
    public static final q33 M0 = new q33(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap N0 = new HashMap();
    public static final String[] O0;
    public LinearGradient A0;
    public boolean B0;
    public float C0;
    public ValueAnimator E0;
    public xo3 I;
    public cr1 I0;
    public so3 J;
    public float J0;
    public a29 K;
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
    public go3 a;
    public long a0;
    public long b;
    public boolean b0;
    public float c;
    public un c0;
    public boolean d;
    public un e;
    public r92 e0;
    public final e f;
    public float f0;
    public ValueAnimator g0;
    public final Context h;
    public boolean j0;
    public float[] l0;
    public float[] m0;
    public final ave n;
    public int n0;
    public String p0;
    public int r0;
    public rn3 s;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public fo3 w;
    public byte r = 0;
    public final sn3 x = new sn3();
    public final RectF y = new RectF();
    public final int[] H = new int[2];
    public jm3 N = a29.e;
    public String Q = "";
    public long W = -100000;
    public final RectF d0 = new RectF();
    public int h0 = -6440822;
    public final o93 i0 = new o93((byte) 26);
    public final u k0 = new u(this, 22);
    public final hn3 o0 = new hn3(this, 7);
    public final hn3 q0 = new hn3(this, 8);
    public final o1 w0 = new o1(this, 26);
    public final hn3 x0 = new hn3(this, 9);
    public final hn3 y0 = new hn3(this, 10);
    public final hn3 z0 = new hn3(this, 11);
    public final Matrix D0 = new Matrix();
    public final int[] F0 = new int[2];
    public final int[] G0 = new int[2];
    public final float[] H0 = new float[2];
    public final ys L0 = new ys(this, 5);

    static {
        int i = 0;
        String[] strArr = {"en", "US", "ru", "RU", "uk", "UA", "be", "BY", "uz", "UZ", "kk", "KZ", "ky", "KG", "tg", "TJ", "tk", "TM", "az", "AZ", "hy", "AM", "ka", "GE", "ar", "SA", "fa", "IR", "he", "IL", "iw", "IL", "tr", "TR", "de", "DE", "fr", "FR", "es", "ES", "pt", "PT", "it", "IT", "nl", "NL", "pl", "PL", "cs", "CZ", "sk", "SK", "sl", "SI", "hr", "HR", "sr", "RS", "bs", "BA", "mk", "MK", "bg", "BG", "ro", "RO", "hu", "HU", "el", "GR", "sq", "AL", "da", "DK", "sv", "SE", "no", "NO", "nb", "NO", "nn", "NO", "fi", "FI", "et", "EE", "lv", "LV", "lt", "LT", "is", "IS", "ga", "IE", "cy", "GB", "ca", "ES", "eu", "ES", "gl", "ES", "mt", "MT", "lb", "LU", "zh", "CN", "yue", "HK", "wuu", "CN", "nan", "TW", "ja", "JP", "ko", "KR", "vi", "VN", "th", "TH", "id", "ID", "ms", "MY", "tl", "PH", "fil", "PH", "km", "KH", "lo", "LA", "my", "MM", "mn", "MN", "hi", "IN", "bn", "BD", "ur", "PK", "pa", "IN", "gu", "IN", "mr", "IN", "ta", "IN", "te", "IN", "kn", "IN", "ml", "IN", "or", "IN", "as", "IN", "ne", "NP", "si", "LK", "ps", "AF", "ku", "IQ", "sw", "KE", "am", "ET", "so", "SO", "ha", "NG", "yo", "NG", "ig", "NG", "zu", "ZA", "xh", "ZA", "af", "ZA", "mg", "MG", "rw", "RW", "tt", "RU", "ba", "RU", "ce", "RU", "cv", "RU", "jv", "ID"};
        while (true) {
            int i2 = i + 1;
            if (i2 >= 202) {
                O0 = new String[]{"tinylid: no verdict yet"};
                return;
            } else {
                N0.put(strArr[i], strArr[i2]);
                i += 2;
            }
        }
    }

    public on3(Context context, e eVar) {
        this.h = context;
        this.f = eVar;
        this.n = eVar.a.N4;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String D(String str, String str2, Locale locale) {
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

    public static void L(bvb bvbVar) {
        d41 Y = d41.Y();
        if (Y == null) {
            return;
        }
        if (bvbVar == null) {
            xc4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(bvbVar.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(bvbVar.text)) {
            Y.I(R.raw.star_premium_2, md6.M0(2131754986, null), pm.X2(md6.M0(2131754987, null))).j();
        } else {
            Y.f0(bvbVar, false);
        }
    }

    public static String M(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        ym3 j0 = DictationAsr.j0(language);
        if (j0 == null || j0.c(language).length < 2) {
            return u(str);
        }
        String K0 = DictationAsr.K0(j0, language);
        if (!"en".equals(language) || !K0.matches("[A-Za-z]{2}-[A-Za-z]{2}")) {
            return S(K0);
        }
        String upperCase = K0.substring(3).toUpperCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        sb.append(u(K0));
        sb.append(" (");
        if ("GB".equals(upperCase)) {
            upperCase = "UK";
        }
        return b50.k(sb, upperCase, ")");
    }

    public static String S(String str) {
        String T = T(str);
        if (T == null) {
            return u(str);
        }
        return u(str) + " (" + T + ")";
    }

    public static String T(String str) {
        String str2;
        String[] split = str.split("-");
        if (split.length < 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Language");
        for (String str3 : split) {
            sb.append(d(str3));
        }
        String K0 = md6.K0(sb.toString());
        if (!TextUtils.isEmpty(K0)) {
            return K0;
        }
        Locale locale = md6.D0().y;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        boolean z = true;
        for (int i = 1; i < split.length; i++) {
            if (split[i].matches("[A-Za-z]{4}")) {
                str2 = D(split[0], split[i], locale);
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
            sb3.append(d(split[i]));
        }
        return z ? sb2.toString() : sb3.toString();
    }

    public static String d(String str) {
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

    public static String[] e(String[] strArr, float[] fArr, int i) {
        if (strArr == null || fArr == null || strArr.length != fArr.length) {
            return O0;
        }
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i2 = 0; i2 < length; i2++) {
            numArr[i2] = Integer.valueOf(i2);
        }
        Arrays.sort(numArr, new kn3(fArr, (byte) 0));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = b50.k(new StringBuilder("tinylid: "), i < 1000 ? op1.o(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i4 + 1;
            strArr2[i5] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i4].intValue()], Float.valueOf(fArr[numArr[i4].intValue()] * 100.0f));
            i4 = i5;
        }
        return strArr2;
    }

    public static String t(String str) {
        if (str == null) {
            return null;
        }
        String[] split = str.replace('_', '-').split("-");
        String str2 = null;
        for (int i = 1; i < split.length && str2 == null; i++) {
            String str3 = split[i];
            if (str3.length() == 2 && Character.isLetter(str3.charAt(0)) && Character.isLetter(str3.charAt(1))) {
                str2 = str3.toUpperCase(Locale.ROOT);
            } else if ("gulf".equalsIgnoreCase(str3)) {
                str2 = "AE";
            } else if ("levantine".equalsIgnoreCase(str3)) {
                str2 = "LB";
            }
        }
        if (str2 == null) {
            str2 = (String) N0.get(split[0].toLowerCase(Locale.ROOT));
        }
        if (str2 != null) {
            return md6.E0(str2);
        }
        return null;
    }

    public static String u(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = md6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String I0 = qaf.I0(language);
            return I0 != null ? I0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int y(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && im2.g(i5, i4) < 4.5d; i6++) {
            i5 = im2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
        }
        return i5;
    }

    public final int A() {
        Editable text = this.f.a.I0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.L, text.length()));
    }

    public final String B(String str) {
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

    public final String C() {
        Editable text = this.f.a.I0.getText();
        return text == null ? "" : text.subSequence(Math.min(this.L, text.length()), text.length()).toString();
    }

    public final void E(String str) {
        so3 so3Var;
        DictationAsr.B0(str);
        DictationAsr.E(DictationAsr.j0(str), str);
        this.w.setLanguage(M(str));
        if (this.r != 1 || (so3Var = this.J) == null) {
            return;
        }
        so3Var.m(str);
    }

    public final void F() {
        xc4.b("Dictation: send from listening (" + A() + " chars)");
        so3 so3Var = this.J;
        if (so3Var != null) {
            so3Var.c();
        }
        this.J = null;
        pm.r(this.w0);
        this.I.a();
        this.s.setStopIsland(false);
        e eVar = this.f;
        eVar.d(null);
        H(false);
        this.T = 0.0f;
        this.w.setIsland(false);
        this.w.setSettings(false);
        this.w.setStopMode(false);
        I();
        G(false);
        K(0);
        this.f0 = 0.0f;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        eVar.e(0.0f);
        this.s.e();
        eVar.b();
        eVar.a.L1();
    }

    public final void G(boolean z) {
        hx1 hx1Var = this.f.a.I0;
        if (hx1Var == null || !z || hx1Var == null) {
            return;
        }
        hx1Var.invalidate();
    }

    public final void H(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.b0 = z;
        r92 r92Var = this.e0;
        if (r92Var != null) {
            r92Var.invalidate();
        }
    }

    public final void I() {
        cr1 cr1Var;
        ku1 ku1Var = this.f.a.H3;
        cr1 cr1Var2 = ku1Var != null ? ku1Var.E0 : null;
        if (cr1Var2 == null || (cr1Var = this.I0) == null) {
            return;
        }
        if (cr1Var != cr1Var2) {
            ys ysVar = this.L0;
            if (cr1Var != null) {
                cr1Var.v0(ysVar);
            }
            this.I0 = cr1Var2;
            cr1Var2.i(ysVar);
        }
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J0, 0.0f);
        this.K0 = ofFloat;
        ofFloat.addUpdateListener(new fn3(this, (byte) 2));
        this.K0.addListener(new ve2((Object) this, (byte) 17));
        this.K0.setDuration(300L);
        this.K0.setInterpolator(q33.h);
        this.K0.start();
    }

    public final void J(float f, float f2) {
        rn3 rn3Var = this.s;
        if (rn3Var != null && (rn3Var.d1 != f || rn3Var.c1 != f2)) {
            rn3Var.d1 = f;
            rn3Var.c1 = f2;
            rn3Var.invalidate();
        }
        fo3 fo3Var = this.w;
        if (fo3Var != null) {
            if (fo3Var.p0 == f && fo3Var.o0 == f2) {
                return;
            }
            fo3Var.p0 = f;
            fo3Var.o0 = f2;
            fo3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(int i) {
        this.r = i;
        hx1 hx1Var = this.f.a.I0;
        if (hx1Var != null) {
            hx1Var.r1 = s();
        }
    }

    public final void N(boolean z) {
        String str;
        a29 a29Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.s0 = z;
        if (b == 4 && (a29Var = this.K) != null) {
            a29Var.b();
        }
        k();
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.E0 = null;
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.D1 = 0.0f;
        chatActivityEnterView.F2();
        Editable text = eVar.a.I0.getText();
        byte b2 = this.r;
        if (b2 == 3 || b2 == 4) {
            this.w.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
            I();
            xo3 xo3Var = this.I;
            if (xo3Var != null) {
                xo3Var.f(false);
            }
        }
        this.M = null;
        this.N = a29.e;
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
        K(1);
        eVar.b();
        this.Y = SystemClock.uptimeMillis();
        pm.r(this.o0);
        hn3 hn3Var = this.q0;
        DictationAsr.t0(hn3Var);
        DictationAsr.p(hn3Var);
        R(true);
        if (!z) {
            a(1.0f, 220L, q33.h);
        }
        pm.r(this.x0);
        rn3 rn3Var = this.s;
        float[] fArr = this.l0;
        int i = this.r0;
        rn3Var.getClass();
        boolean z2 = fArr != null;
        rn3Var.U = z2;
        if (z2) {
            rn3Var.V = fArr[0] - rn3Var.getLeft();
            rn3Var.W = fArr[1] - rn3Var.getTop();
            rn3Var.a0.setColor(i);
        }
        rn3 rn3Var2 = this.s;
        float[] fArr2 = this.m0;
        int i2 = this.n0;
        int[] iArr = rn3Var2.r0;
        boolean z3 = fArr2 != null;
        rn3Var2.D0 = z3;
        if (z3) {
            rn3Var2.getLocationInWindow(iArr);
            rn3Var2.E0 = fArr2[0] - iArr[0];
            rn3Var2.F0 = fArr2[1] - iArr[1];
            rn3Var2.G0 = fArr2[2];
            rn3Var2.H0 = i2;
            rn3Var2.I0 = 0L;
            Drawable drawable = rn3Var2.M0;
            if (drawable == null) {
                drawable = rn3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                rn3Var2.M0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.m0 == null) {
            str = "null";
        } else {
            str = ((int) this.m0[0]) + "," + ((int) this.m0[1]) + " r" + ((int) this.m0[2]);
        }
        xc4.b("Dictation: commit morph from circle ".concat(str));
        this.m0 = null;
        this.l0 = null;
        if (!z) {
            this.s.setShown(true);
            this.s.setRightMode(0);
        }
        this.x.f();
        H(true);
        G(true);
        if (!z) {
            this.s.setStopIsland(true);
        }
        String E0 = DictationAsr.E0();
        this.w.setLanguage(E0 != null ? M(E0) : null);
        this.w.setDetected(DictationAsr.X() ? O0 : null);
        this.w.setSettings(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.v0 = uptimeMillis;
        this.u0 = uptimeMillis;
        this.Y = uptimeMillis;
        this.t0 = 0L;
        if (!z) {
            pm.i3(this.w0, 300L);
        }
        boolean z4 = rd7.g1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        so3 so3Var = new so3(this.h, chatActivityEnterView2.U, chatActivityEnterView2.I3, z4, this);
        this.J = so3Var;
        so3Var.A = true;
        xc4.b("Dictation: start simulated=" + z4);
        so3 so3Var2 = this.J;
        so3Var2.i();
        pm.i3(new fe3(this, so3Var2, (byte) 19), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList O() {
        k();
        ArrayList arrayList = new ArrayList();
        arrayList.add(a29.e);
        arrayList.addAll(this.K.e());
        return arrayList;
    }

    public final void P() {
        Editable text = this.f.a.I0.getText();
        if (text == null || text.length() <= 0 || text.length() != this.L || !Character.isWhitespace(text.charAt(text.length() - 1))) {
            return;
        }
        this.P = true;
        text.delete(text.length() - 1, text.length());
        this.P = false;
    }

    public final void Q() {
        Drawable backgroundImage;
        if (!this.j0) {
            this.j0 = true;
            ArrayList arrayList = tn3.g;
            o93 o93Var = this.i0;
            if (!arrayList.contains(o93Var)) {
                arrayList.add(o93Var);
            }
        }
        try {
            gla glaVar = this.f.a.e2;
            if ((glaVar != null) && (backgroundImage = glaVar.getBackgroundImage()) != null) {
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
        int i3 = eve.X5;
        ave aveVar = this.n;
        int u0 = eve.u0(i3, aveVar);
        boolean c = sn3.c(u0);
        sn3 sn3Var = this.x;
        if (sn3Var.h != c) {
            sn3Var.h = c;
        }
        int i4 = eve.Je;
        sn3.h(eve.u0(i4, aveVar));
        sn3Var.g(this.h0, eve.u0(i4, aveVar));
        int[] iArr = sn3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (v15.e != i5 || v15.f != i6) {
            v15.e = i5;
            v15.f = i6;
            Arrays.fill(v15.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = eve.u0(i4, aveVar) | (-16777216);
            rn3 rn3Var = this.s;
            int f = im2.f(0.1f, u02, iArr[6]);
            int i7 = iArr[4];
            rn3Var.h1 = u02;
            rn3Var.i1 = f;
            rn3Var.j1 = i7;
            if (!rn3Var.s0) {
                rn3Var.t0 = u02;
                rn3Var.u0 = f;
                rn3Var.v0 = null;
                rn3Var.invalidate();
            }
            this.s.setDayIconBase(eve.u0(eve.Fl, aveVar));
        }
        this.A0 = null;
        r92 r92Var = this.e0;
        if (r92Var != null) {
            r92Var.invalidate();
        }
        rn3 rn3Var2 = this.s;
        if (rn3Var2 != null) {
            int i8 = eve.Fl;
            int u03 = eve.u0(i8, aveVar);
            int u04 = eve.u0(i4, aveVar);
            rn3Var2.d.setColor(u03);
            rn3Var2.e.setColor(u04);
            rn3Var2.f.setColor(u04);
            rn3Var2.invalidate();
            rn3 rn3Var3 = this.s;
            int u05 = eve.u0(i8, aveVar);
            Paint paint = rn3Var3.g0;
            Paint paint2 = rn3Var3.f0;
            rn3Var3.s0 = c;
            rn3Var3.t0 = c ? sn3.e(-13665281) : rn3Var3.h1;
            rn3Var3.u0 = c ? sn3.e(-7447553) : rn3Var3.i1;
            rn3Var3.v0 = null;
            rn3Var3.e0.setColor(c ? 1714435648 : -1493172225);
            op1.r(paint2, Paint.Style.STROKE, 0.66f);
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(pm.O(1.0f), 0.0f, pm.O(0.33333334f), c ? 1711276032 : 855638016);
            rn3Var3.h0.setColor(u05);
            rn3Var3.invalidate();
            this.s.setSendIconColor(eve.u0(eve.Nf, aveVar));
        }
        xo3 xo3Var = this.I;
        if (xo3Var != null) {
            xo3Var.c(y(eve.u0(i4, aveVar), u0, c), eve.u0(eve.Fe, aveVar), c);
        }
        fo3 fo3Var = this.w;
        if (fo3Var != null) {
            fo3Var.f();
        }
    }

    public final void R(boolean z) {
        String concat = !DictationAsr.g0(new long[2]) ? null : " ".concat(md6.a0(null, null, 2131744745, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.p0)) {
            this.p0 = concat;
            e eVar = this.f;
            if (concat == null) {
                eVar.d(md6.M0(2131744730, null));
                return;
            }
            String M02 = md6.M0(2131744744, null);
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.d2("", true);
            hx1 hx1Var = chatActivityEnterView.I0;
            if (hx1Var != null) {
                hx1Var.r(TextUtils.concat(M02, concat));
            }
        }
    }

    public final void a(float f, long j, q33 q33Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new fn3(this, (byte) 1));
        this.g0.setDuration(j);
        this.g0.setInterpolator(q33Var);
        this.g0.start();
    }

    @Override // ro3
    public final void b(String str, String str2) {
        if (s()) {
            byte b = 0;
            if (!TextUtils.isEmpty(str)) {
                String B = B(str);
                if (this.R <= 0 || !B.isEmpty()) {
                    this.P = true;
                    this.I.e(this.L, -1, B);
                    this.P = false;
                }
            }
            xo3 xo3Var = this.I;
            Editable editableText = xo3Var.a.getEditableText();
            if (editableText != null) {
                xo3Var.d(editableText, editableText.length());
            }
            e eVar = this.f;
            hx1 hx1Var = eVar.a.I0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && hx1Var != null) {
                inputMethodManager.restartInput(hx1Var);
            }
            this.J = null;
            if (str2 != null) {
                xc4.b("Dictation: stopped with error: ".concat(str2));
            }
            if (A() <= 0 && (this.R <= 0 || eVar.a.I0.getText().toString().trim().length() <= 0)) {
                j();
                P();
                this.w.setIsland(false);
                this.w.setSettings(false);
                this.w.setStopMode(false);
                I();
                K(0);
                eVar.b();
                return;
            }
            K(3);
            eVar.b();
            this.L = 0;
            this.s.setCancelShown(false);
            if (!this.s0) {
                f();
            }
            this.s.setHandOff(true);
            byte b2 = 2;
            this.s.setRightMode(2);
            eVar.d(null);
            H(false);
            this.T = 0.0f;
            pm.i3(this.x0, 460L);
            this.w.setStopMode(false);
            this.w.e(md6.M0(2131744742, null), false);
            hx1 hx1Var2 = eVar.a.I0;
            hx1Var2.setSelection(hx1Var2.length());
            if (!this.s0) {
                hx1Var2.requestFocus();
                pm.i3(new fy1(hx1Var2, b2), 120L);
            }
            pm.i3(new hn3(this, b), 90L);
        }
    }

    public final void c(jm3 jm3Var) {
        boolean z;
        if (this.r == 3) {
            if (this.L > this.f.a.I0.length()) {
                this.L = 0;
            }
            String str = this.M;
            if (str != null) {
                z = true;
            } else {
                str = C();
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
            K(4);
            this.b = 0L;
            this.Z = SystemClock.uptimeMillis();
            this.w.e(jm3Var.d ? md6.M0(2131744741, null) : md6.a0(null, null, 2131744754, jm3Var.a()), true);
            this.I.a();
            this.I.f(true);
            this.x.f();
            rn3 rn3Var = this.s;
            if (rn3Var != null) {
                rn3Var.U0 = SystemClock.uptimeMillis();
                rn3Var.setVisibility(0);
                rn3Var.y = true;
                rn3Var.H = false;
                rn3Var.U = false;
                rn3Var.D0 = false;
                rn3Var.O0 = false;
                rn3Var.o0 = false;
                rn3Var.o1 = false;
                rn3Var.I.f(true, 1.0f);
                rn3Var.J.f(true, 0.0f);
                rn3Var.K.f(true, 0.0f);
                rn3Var.L.f(true, 0.0f);
                rn3Var.M.f(true, 1.0f);
                rn3Var.R0.f(true, 0.0f);
                rn3Var.e1 = 0L;
                rn3Var.Q0.f(true, 1.0f);
                rn3Var.O = 3;
                rn3Var.invalidate();
            }
            r92 r92Var = this.e0;
            if (r92Var != null) {
                r92Var.invalidate();
            }
            jm3 jm3Var2 = this.N;
            this.N = jm3Var;
            this.K.a(jm3Var, str, new vh((Object) this, (Object) jm3Var2, z, (Object) jm3Var, (byte) 4));
        }
    }

    public final void f() {
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E0 = ofFloat;
        ofFloat.addUpdateListener(new fn3(this, (byte) 0));
        this.E0.setDuration(220L);
        this.E0.setInterpolator(q33.g);
        this.E0.start();
    }

    @Override // ro3
    public final void g(String[] strArr, float[] fArr, int i) {
        fo3 fo3Var = this.w;
        if (fo3Var != null) {
            fo3Var.setDetected(e(strArr, fArr, i));
        }
    }

    @Override // ro3
    public final void h(float f) {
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
        rn3 rn3Var = this.s;
        if (rn3Var != null) {
            rn3Var.setLevel(f);
        }
        if (this.s0 && (recordCircle = (chatActivityEnterView = this.f.a).F2) != null && chatActivityEnterView.x3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    public final void i(long j, long j2) {
        rn3 rn3Var = this.s;
        if (rn3Var == null) {
            return;
        }
        if (rn3Var.O == 3) {
            rn3Var.e1 = SystemClock.uptimeMillis() + j;
            rn3Var.f1 = Math.max(1L, j2);
            rn3Var.invalidate();
        }
        pm.i3(new hn3(this, (byte) 6), j + j2 + 60);
    }

    public final void j() {
        pm.r(this.w0);
        rn3 rn3Var = this.s;
        if (rn3Var != null) {
            rn3Var.setStopIsland(false);
        }
        pm.r(this.x0);
        pm.r(this.o0);
        hn3 hn3Var = this.y0;
        pm.r(hn3Var);
        hn3 hn3Var2 = this.z0;
        pm.r(hn3Var2);
        rn3 rn3Var2 = this.s;
        rn3Var2.O0 = true;
        rn3Var2.U = false;
        SystemClock.uptimeMillis();
        if (rn3Var2.M0 == null) {
            Drawable mutate = rn3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            rn3Var2.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        rn3Var2.invalidate();
        if (!this.s0) {
            f();
        }
        H(false);
        this.T = 0.0f;
        pm.i3(hn3Var, 30L);
        pm.i3(hn3Var2, 310L);
    }

    public final void k() {
        zm0 zm0Var;
        rm0 rm0Var;
        e eVar = this.f;
        gla glaVar = eVar.a.e2;
        rn3 rn3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (rn3Var == null) {
            rn3 rn3Var2 = new rn3(context, this);
            this.s = rn3Var2;
            rn3Var2.setBorderColorSource(new gn3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        rn3 rn3Var3 = this.s;
        if (parent != glaVar) {
            pm.F2(rn3Var3);
            glaVar.addView(this.s, f2i.e(-1, -1, 80));
        } else {
            rn3Var3.bringToFront();
        }
        rn3 rn3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        hw1 hw1Var = chatActivityEnterView.U0;
        a aVar = chatActivityEnterView.d1;
        rn3Var4.b = hw1Var;
        rn3Var4.c = aVar;
        rn3Var4.setBubbleProvider(new o53((Object) this, (byte) 4));
        fo3 fo3Var = this.w;
        if (fo3Var == null) {
            fo3Var = new fo3(context, this.n, this);
            this.w = fo3Var;
        }
        ViewParent parent2 = fo3Var.getParent();
        fo3 fo3Var2 = this.w;
        if (parent2 != glaVar) {
            pm.F2(fo3Var2);
            glaVar.addView(this.w, f2i.e(-1, -1, 80));
        } else {
            fo3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        float f = ChatActivityEnterView.s9;
        r92 I0 = chatActivityEnterView2.I0();
        r92 r92Var = this.e0;
        if (I0 != r92Var) {
            if (r92Var != null) {
                r92Var.f = null;
            }
            this.e0 = I0;
            this.c0 = I0 != null ? new un(I0, 0L, 380L, new q33(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = I0 != null ? new un(I0, 1L, 300L, q33.g) : null;
        }
        r92 r92Var2 = this.e0;
        if (r92Var2 != null) {
            r92Var2.f = new gn3(this, (byte) 1);
            bn0 bn0Var = eVar.a.N1;
            if (bn0Var != null && (zm0Var = r92Var2.r) != null && (rm0Var = zm0Var.w) != null) {
                zm0 c = bn0Var.c(this.w, rm0Var, false);
                zm0 c2 = bn0Var.c(this.w, this.e0.r.w, false);
                fo3 fo3Var3 = this.w;
                zm0 c3 = bn0Var.c(fo3Var3, this.e0.r.w, false);
                fo3Var3.L = c;
                fo3Var3.M = c2;
                fo3Var3.N = c3;
                c.s(pm.M(18.0f));
                c2.s(pm.M(18.0f));
                c3.s(pm.M(18.0f));
                fo3 fo3Var4 = this.w;
                fo3Var4.setGearGlass(bn0Var.c(fo3Var4, this.e0.r.w, false));
                rn3 rn3Var5 = this.s;
                if (rn3Var5 != null) {
                    rn3Var5.setStopGlass(bn0Var.c(rn3Var5, new hjh((byte) 19), false));
                }
            }
        }
        hx1 hx1Var = eVar.a.I0;
        if (this.I == null) {
            xo3 xo3Var = new xo3(hx1Var);
            this.I = xo3Var;
            xo3Var.h = new gn3(this, (byte) 2);
            this.a = new go3(hx1Var);
            hx1Var.addTextChangedListener(this.k0);
        }
        if (this.K == null) {
            this.K = new a29(eVar.a.U);
        }
        Q();
    }

    @Override // ro3
    public final void l(String str) {
        m(-1, str);
    }

    @Override // ro3
    public final void m(int i, String str) {
        if (s()) {
            this.u0 = SystemClock.uptimeMillis();
            if (str == null) {
                str = "";
            }
            String B = B(str);
            int max = i < 0 ? -1 : Math.max(0, Math.min(B.length(), i - (str.length() - B.length())));
            this.P = true;
            this.I.e(this.L, max, B);
            this.P = false;
        }
    }

    public final void n() {
        so3 so3Var = this.J;
        if (so3Var != null) {
            so3Var.c();
        }
        this.J = null;
        a29 a29Var = this.K;
        if (a29Var != null) {
            a29Var.b();
        }
        if (s()) {
            j();
        }
        fo3 fo3Var = this.w;
        if (fo3Var != null) {
            fo3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.M = null;
        K(0);
        H(false);
        go3 go3Var = this.a;
        if (go3Var != null) {
            go3Var.c();
        }
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.I1 = 0L;
        chatActivityEnterView.J1 = null;
        rn3 rn3Var = this.s;
        if (rn3Var != null && rn3Var.getRightMode() == 3) {
            this.s.e();
        }
        xo3 xo3Var = this.I;
        if (xo3Var != null) {
            xo3Var.f(false);
        }
        G(false);
        I();
        eVar.b();
    }

    public final boolean o(RectF rectF) {
        zm0 zm0Var;
        r92 r92Var = this.e0;
        if (r92Var == null || (zm0Var = r92Var.r) == null) {
            return false;
        }
        Rect rect = zm0Var.V.m;
        if (rect.isEmpty()) {
            return false;
        }
        this.e0.getLocationInWindow(this.H);
        rectF.set(rect);
        rectF.offset(r3[0], r3[1]);
        return true;
    }

    @Override // ro3
    public final void p(String str) {
        fo3 fo3Var = this.w;
        if (fo3Var != null) {
            fo3Var.setLanguage(str == null ? null : M(str));
        }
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

    public final boolean v(float[] fArr) {
        hx1 hx1Var = this.f.a.I0;
        if (this.e0 == null || hx1Var == null || hx1Var.getLayout() == null) {
            return false;
        }
        this.e0.getLocationInWindow(this.F0);
        hx1Var.getLocationInWindow(this.G0);
        fArr[0] = (hx1Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - hx1Var.getScrollX();
        fArr[1] = (hx1Var.getTotalPaddingTop() + (r5[1] - r3[1])) - hx1Var.getScrollY();
        return true;
    }

    public final void w() {
        if (s()) {
            so3 so3Var = this.J;
            if (so3Var != null) {
                so3Var.c();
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
            P();
            j();
            G(false);
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            I();
            K(0);
            eVar.b();
        }
    }

    public final void x() {
        if (this.r == 1) {
            pm.r(this.w0);
            K(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            so3 so3Var = this.J;
            if (so3Var != null) {
                so3Var.p();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(String str) {
        boolean z;
        Editable editable;
        long j;
        zm0 zm0Var;
        boolean c = sn3.c(eve.u0(eve.X5, this.n));
        boolean z2 = true;
        if (this.a != null && this.e0 != null) {
            float[] fArr = this.H0;
            if (v(fArr) && (zm0Var = this.e0.r) != null) {
                if (!zm0Var.V.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, sn3.e(c ? -7358721 : -15363160), c);
                    this.I.f(false);
                    e eVar = this.f;
                    if (!z) {
                        hx1 hx1Var = eVar.a.I0;
                        Editable text = hx1Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = hx1Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (hx1Var.getWidth() - hx1Var.getTotalPaddingLeft()) - hx1Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), hx1Var.getPaint(), width).setLineSpacing(hx1Var.getLineSpacingExtra(), hx1Var.getLineSpacingMultiplier()).setIncludePad(hx1Var.getIncludeFontPadding()).build().getLineCount();
                        q33 q33Var = go3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        q33 q33Var2 = go3.J;
                        ChatActivityEnterView chatActivityEnterView = eVar.a;
                        chatActivityEnterView.I1 = uptimeMillis + max;
                        chatActivityEnterView.J1 = q33Var2;
                        int min = Math.min(this.L, text.length());
                        this.P = true;
                        this.I.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        hx1Var.setSelection(text.length());
                        this.P = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(hx1Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        go3 go3Var = this.a;
                        this.a.H = new r40(this, min2, Math.min(go3Var.h(((go3Var.w + go3Var.x) * 0.9f) + (go3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (go3Var.F * 1000.0f)), max), (byte) 3);
                        r92 r92Var = this.e0;
                        if (r92Var != null) {
                            r92Var.invalidate();
                        }
                        pm.i3(new hn3(this, (byte) 3), max + 32);
                        return;
                    }
                    i(0L, 240L);
                    hx1 hx1Var2 = eVar.a.I0;
                    Editable text2 = hx1Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.L, text2.length());
                        this.P = true;
                        this.I.a();
                        text2.replace(min3, text2.length(), str);
                        xo3 xo3Var = this.I;
                        int length = str.length() + min3;
                        Editable editableText = xo3Var.a.getEditableText();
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
                                        uo3 uo3Var = new uo3(j2 + 260, xo3Var.b, xo3Var.c);
                                        uo3Var.b = j2;
                                        editableText.setSpan(uo3Var, min3, i2, 33);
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
                            xo3Var.g();
                        }
                        this.a0 = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        r92 r92Var2 = this.e0;
                        if (r92Var2 != null) {
                            r92Var2.invalidate();
                        }
                        hx1Var2.setSelection(editable.length());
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
}
