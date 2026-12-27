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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mt3 implements pu3 {
    public static final c93 M0 = new c93(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap N0 = new HashMap();
    public static final String[] O0;
    public LinearGradient A0;
    public boolean B0;
    public float C0;
    public ValueAnimator E0;
    public vu3 I;
    public hw1 I0;
    public qu3 J;
    public float J0;
    public hs3 K;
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
    public eu3 a;
    public long a0;
    public long b;
    public boolean b0;
    public float c;
    public go c0;
    public boolean d;
    public go e;
    public vd2 e0;
    public final e f;
    public float f0;
    public ValueAnimator g0;
    public final Context h;
    public boolean j0;
    public float[] l0;
    public float[] m0;
    public final bqd n;
    public int n0;
    public String p0;
    public int r0;
    public pt3 s;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public du3 w;
    public byte r = 0;
    public final qt3 x = new qt3();
    public final RectF y = new RectF();
    public final int[] H = new int[2];
    public gs3 N = hs3.c;
    public String Q = "";
    public long W = -100000;
    public final RectF d0 = new RectF();
    public int h0 = -6440822;
    public final df3 i0 = new df3((byte) 26);
    public final d7 k0 = new d7(this, 17);
    public final gt3 o0 = new gt3(this, 7);
    public final gt3 q0 = new gt3(this, 8);
    public final o1 w0 = new o1(this, 23);
    public final gt3 x0 = new gt3(this, 9);
    public final gt3 y0 = new gt3(this, 10);
    public final gt3 z0 = new gt3(this, 11);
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

    public mt3(Context context, e eVar) {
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
        w51 Y = w51.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            lk4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, oo6.M0(2131754986, null), an.X2(oo6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        xs3 j0 = DictationAsr.j0(language);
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
        String K0 = oo6.K0(sb.toString());
        if (!TextUtils.isEmpty(K0)) {
            return K0;
        }
        Locale locale = oo6.D0().y;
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
        Arrays.sort(numArr, new ls3(fArr, (byte) 1));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = w50.k(new StringBuilder("tinylid: "), i < 1000 ? wr1.o(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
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
        Locale locale = oo6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String H0 = o6e.H0(language);
            return H0 != null ? H0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int x(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && fr2.g(i5, i4) < 4.5d; i6++) {
            i5 = fr2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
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
        qu3 qu3Var;
        DictationAsr.C0(str);
        DictationAsr.E(DictationAsr.j0(str), str);
        this.w.setLanguage(L(str));
        if (this.r != 1 || (qu3Var = this.J) == null) {
            return;
        }
        qu3Var.m(str);
    }

    public final void E() {
        lk4.b("Dictation: send from listening (" + z() + " chars)");
        qu3 qu3Var = this.J;
        if (qu3Var != null) {
            qu3Var.c();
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
        o02 o02Var = this.f.a.I0;
        if (o02Var == null || !z || o02Var == null) {
            return;
        }
        o02Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.b0 = z;
        vd2 vd2Var = this.e0;
        if (vd2Var != null) {
            vd2Var.invalidate();
        }
    }

    public final void H() {
        hw1 hw1Var;
        qx1 qx1Var = this.f.a.H3;
        ot1 ot1Var = qx1Var != null ? qx1Var.E0 : null;
        if (ot1Var == null || (hw1Var = this.I0) == null) {
            return;
        }
        if (hw1Var != ot1Var) {
            kt ktVar = this.L0;
            if (hw1Var != null) {
                hw1Var.v0(ktVar);
            }
            this.I0 = ot1Var;
            ot1Var.i(ktVar);
        }
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J0, 0.0f);
        this.K0 = ofFloat;
        ofFloat.addUpdateListener(new et3(this, (byte) 2));
        this.K0.addListener(new pi2((Object) this, (byte) 18));
        this.K0.setDuration(300L);
        this.K0.setInterpolator(c93.h);
        this.K0.start();
    }

    public final void I(float f, float f2) {
        pt3 pt3Var = this.s;
        if (pt3Var != null && (pt3Var.d1 != f || pt3Var.c1 != f2)) {
            pt3Var.d1 = f;
            pt3Var.c1 = f2;
            pt3Var.invalidate();
        }
        du3 du3Var = this.w;
        if (du3Var != null) {
            if (du3Var.p0 == f && du3Var.o0 == f2) {
                return;
            }
            du3Var.p0 = f;
            du3Var.o0 = f2;
            du3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i) {
        this.r = i;
        o02 o02Var = this.f.a.I0;
        if (o02Var != null) {
            o02Var.r1 = s();
        }
    }

    public final void M(boolean z) {
        String str;
        hs3 hs3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.s0 = z;
        if (b == 4 && (hs3Var = this.K) != null) {
            hs3Var.b();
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
            vu3 vu3Var = this.I;
            if (vu3Var != null) {
                vu3Var.f(false);
            }
        }
        this.M = null;
        this.N = hs3.c;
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
        gt3 gt3Var = this.q0;
        DictationAsr.t0(gt3Var);
        DictationAsr.p(gt3Var);
        Q(true);
        if (!z) {
            a(1.0f, 220L, c93.h);
        }
        an.r(this.x0);
        pt3 pt3Var = this.s;
        float[] fArr = this.l0;
        int i = this.r0;
        pt3Var.getClass();
        boolean z2 = fArr != null;
        pt3Var.U = z2;
        if (z2) {
            pt3Var.V = fArr[0] - pt3Var.getLeft();
            pt3Var.W = fArr[1] - pt3Var.getTop();
            pt3Var.a0.setColor(i);
        }
        pt3 pt3Var2 = this.s;
        float[] fArr2 = this.m0;
        int i2 = this.n0;
        int[] iArr = pt3Var2.r0;
        boolean z3 = fArr2 != null;
        pt3Var2.D0 = z3;
        if (z3) {
            pt3Var2.getLocationInWindow(iArr);
            pt3Var2.E0 = fArr2[0] - iArr[0];
            pt3Var2.F0 = fArr2[1] - iArr[1];
            pt3Var2.G0 = fArr2[2];
            pt3Var2.H0 = i2;
            pt3Var2.I0 = 0L;
            Drawable drawable = pt3Var2.M0;
            if (drawable == null) {
                drawable = pt3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                pt3Var2.M0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.m0 == null) {
            str = "null";
        } else {
            str = ((int) this.m0[0]) + "," + ((int) this.m0[1]) + " r" + ((int) this.m0[2]);
        }
        lk4.b("Dictation: commit morph from circle ".concat(str));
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
        boolean z4 = wp7.g1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        qu3 qu3Var = new qu3(this.h, chatActivityEnterView2.U, chatActivityEnterView2.I3, z4, this);
        this.J = qu3Var;
        qu3Var.A = true;
        lk4.b("Dictation: start simulated=" + z4);
        qu3 qu3Var2 = this.J;
        qu3Var2.i();
        an.i3(new tj3(this, qu3Var2, (byte) 19), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(hs3.c);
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
            ArrayList arrayList = rt3.g;
            df3 df3Var = this.i0;
            if (!arrayList.contains(df3Var)) {
                arrayList.add(df3Var);
            }
        }
        try {
            c5b c5bVar = this.f.a.e2;
            if ((c5bVar != null) && (backgroundImage = c5bVar.getBackgroundImage()) != null) {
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
        int i3 = fqd.X5;
        bqd bqdVar = this.n;
        int u0 = fqd.u0(i3, bqdVar);
        boolean c = qt3.c(u0);
        qt3 qt3Var = this.x;
        if (qt3Var.h != c) {
            qt3Var.h = c;
        }
        int i4 = fqd.Je;
        qt3.h(fqd.u0(i4, bqdVar));
        qt3Var.g(this.h0, fqd.u0(i4, bqdVar));
        int[] iArr = qt3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (la5.e != i5 || la5.f != i6) {
            la5.e = i5;
            la5.f = i6;
            Arrays.fill(la5.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = fqd.u0(i4, bqdVar) | (-16777216);
            pt3 pt3Var = this.s;
            int f = fr2.f(0.1f, u02, iArr[6]);
            int i7 = iArr[4];
            pt3Var.h1 = u02;
            pt3Var.i1 = f;
            pt3Var.j1 = i7;
            if (!pt3Var.s0) {
                pt3Var.t0 = u02;
                pt3Var.u0 = f;
                pt3Var.v0 = null;
                pt3Var.invalidate();
            }
            this.s.setDayIconBase(fqd.u0(fqd.Fl, bqdVar));
        }
        this.A0 = null;
        vd2 vd2Var = this.e0;
        if (vd2Var != null) {
            vd2Var.invalidate();
        }
        pt3 pt3Var2 = this.s;
        if (pt3Var2 != null) {
            int i8 = fqd.Fl;
            int u03 = fqd.u0(i8, bqdVar);
            int u04 = fqd.u0(i4, bqdVar);
            pt3Var2.d.setColor(u03);
            pt3Var2.e.setColor(u04);
            pt3Var2.f.setColor(u04);
            pt3Var2.invalidate();
            pt3 pt3Var3 = this.s;
            int u05 = fqd.u0(i8, bqdVar);
            Paint paint = pt3Var3.g0;
            Paint paint2 = pt3Var3.f0;
            pt3Var3.s0 = c;
            pt3Var3.t0 = c ? qt3.e(-13665281) : pt3Var3.h1;
            pt3Var3.u0 = c ? qt3.e(-7447553) : pt3Var3.i1;
            pt3Var3.v0 = null;
            pt3Var3.e0.setColor(c ? 1714435648 : -1493172225);
            wr1.r(paint2, Paint.Style.STROKE, 0.66f);
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(an.O(1.0f), 0.0f, an.O(0.33333334f), c ? 1711276032 : 855638016);
            pt3Var3.h0.setColor(u05);
            pt3Var3.invalidate();
            this.s.setSendIconColor(fqd.u0(fqd.Nf, bqdVar));
        }
        vu3 vu3Var = this.I;
        if (vu3Var != null) {
            vu3Var.c(x(fqd.u0(i4, bqdVar), u0, c), fqd.u0(fqd.Fe, bqdVar), c);
        }
        du3 du3Var = this.w;
        if (du3Var != null) {
            du3Var.f();
        }
    }

    public final void Q(boolean z) {
        String concat = !DictationAsr.h0(new long[2]) ? null : " ".concat(oo6.a0(null, null, 2131744781, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.p0)) {
            this.p0 = concat;
            e eVar = this.f;
            if (concat == null) {
                eVar.d(oo6.M0(2131744766, null));
                return;
            }
            String M02 = oo6.M0(2131744780, null);
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.c2("", true);
            o02 o02Var = chatActivityEnterView.I0;
            if (o02Var != null) {
                o02Var.r(TextUtils.concat(M02, concat));
            }
        }
    }

    public final void a(float f, long j, c93 c93Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new et3(this, (byte) 1));
        this.g0.setDuration(j);
        this.g0.setInterpolator(c93Var);
        this.g0.start();
    }

    public final void b(gs3 gs3Var) {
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
            this.w.e(gs3Var.d ? oo6.M0(2131744777, null) : oo6.a0(null, null, 2131744790, gs3Var.a()), true);
            this.I.a();
            this.I.f(true);
            this.x.f();
            pt3 pt3Var = this.s;
            if (pt3Var != null) {
                pt3Var.U0 = SystemClock.uptimeMillis();
                pt3Var.setVisibility(0);
                pt3Var.y = true;
                pt3Var.H = false;
                pt3Var.U = false;
                pt3Var.D0 = false;
                pt3Var.O0 = false;
                pt3Var.o0 = false;
                pt3Var.o1 = false;
                pt3Var.I.f(true, 1.0f);
                pt3Var.J.f(true, 0.0f);
                pt3Var.K.f(true, 0.0f);
                pt3Var.L.f(true, 0.0f);
                pt3Var.M.f(true, 1.0f);
                pt3Var.R0.f(true, 0.0f);
                pt3Var.e1 = 0L;
                pt3Var.Q0.f(true, 1.0f);
                pt3Var.O = 3;
                pt3Var.invalidate();
            }
            vd2 vd2Var = this.e0;
            if (vd2Var != null) {
                vd2Var.invalidate();
            }
            gs3 gs3Var2 = this.N;
            this.N = gs3Var;
            this.K.a(gs3Var, str, new uh((Object) this, (Object) gs3Var2, z, (Object) gs3Var, (byte) 4));
        }
    }

    @Override // pu3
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
            vu3 vu3Var = this.I;
            Editable editableText = vu3Var.a.getEditableText();
            if (editableText != null) {
                vu3Var.d(editableText, editableText.length());
            }
            e eVar = this.f;
            o02 o02Var = eVar.a.I0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && o02Var != null) {
                inputMethodManager.restartInput(o02Var);
            }
            this.J = null;
            if (str2 != null) {
                lk4.b("Dictation: stopped with error: ".concat(str2));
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
            this.w.e(oo6.M0(2131744778, null), false);
            o02 o02Var2 = eVar.a.I0;
            o02Var2.setSelection(o02Var2.length());
            if (!this.s0) {
                o02Var2.requestFocus();
                an.i3(new ag3((Object) o02Var2, (byte) 19), 120L);
            }
            an.i3(new gt3(this, b), 90L);
        }
    }

    @Override // pu3
    public final void f(String[] strArr, float[] fArr, int i) {
        du3 du3Var = this.w;
        if (du3Var != null) {
            du3Var.setDetected(d(strArr, fArr, i));
        }
    }

    @Override // pu3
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
        pt3 pt3Var = this.s;
        if (pt3Var != null) {
            pt3Var.setLevel(f);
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
        ofFloat.addUpdateListener(new et3(this, (byte) 0));
        this.E0.setDuration(220L);
        this.E0.setInterpolator(c93.g);
        this.E0.start();
    }

    @Override // pu3
    public final void i(String str) {
        j(-1, str);
    }

    @Override // pu3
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
        pt3 pt3Var = this.s;
        if (pt3Var == null) {
            return;
        }
        if (pt3Var.O == 3) {
            pt3Var.e1 = SystemClock.uptimeMillis() + j;
            pt3Var.f1 = Math.max(1L, j2);
            pt3Var.invalidate();
        }
        an.i3(new gt3(this, (byte) 6), j + j2 + 60);
    }

    public final void l() {
        an.r(this.w0);
        pt3 pt3Var = this.s;
        if (pt3Var != null) {
            pt3Var.setStopIsland(false);
        }
        an.r(this.x0);
        an.r(this.o0);
        gt3 gt3Var = this.y0;
        an.r(gt3Var);
        gt3 gt3Var2 = this.z0;
        an.r(gt3Var2);
        pt3 pt3Var2 = this.s;
        pt3Var2.O0 = true;
        pt3Var2.U = false;
        SystemClock.uptimeMillis();
        if (pt3Var2.M0 == null) {
            Drawable mutate = pt3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            pt3Var2.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        pt3Var2.invalidate();
        if (!this.s0) {
            h();
        }
        G(false);
        this.T = 0.0f;
        an.i3(gt3Var, 30L);
        an.i3(gt3Var2, 310L);
    }

    @Override // pu3
    public final void m(String str) {
        du3 du3Var = this.w;
        if (du3Var != null) {
            du3Var.setLanguage(str == null ? null : L(str));
        }
    }

    public final void n() {
        eo0 eo0Var;
        wn0 wn0Var;
        e eVar = this.f;
        c5b c5bVar = eVar.a.e2;
        pt3 pt3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (pt3Var == null) {
            pt3 pt3Var2 = new pt3(context, this);
            this.s = pt3Var2;
            pt3Var2.setBorderColorSource(new ft3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        pt3 pt3Var3 = this.s;
        if (parent != c5bVar) {
            an.F2(pt3Var3);
            c5bVar.addView(this.s, hyg.e(-1, -1, 80));
        } else {
            pt3Var3.bringToFront();
        }
        pt3 pt3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        nz1 nz1Var = chatActivityEnterView.U0;
        a aVar = chatActivityEnterView.d1;
        pt3Var4.b = nz1Var;
        pt3Var4.c = aVar;
        pt3Var4.setBubbleProvider(new jb5(this));
        du3 du3Var = this.w;
        if (du3Var == null) {
            du3Var = new du3(context, this.n, this);
            this.w = du3Var;
        }
        ViewParent parent2 = du3Var.getParent();
        du3 du3Var2 = this.w;
        if (parent2 != c5bVar) {
            an.F2(du3Var2);
            c5bVar.addView(this.w, hyg.e(-1, -1, 80));
        } else {
            du3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        float f = ChatActivityEnterView.s9;
        vd2 I0 = chatActivityEnterView2.I0();
        vd2 vd2Var = this.e0;
        if (I0 != vd2Var) {
            if (vd2Var != null) {
                vd2Var.f = null;
            }
            this.e0 = I0;
            this.c0 = I0 != null ? new go(I0, 0L, 380L, new c93(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = I0 != null ? new go(I0, 1L, 300L, c93.g) : null;
        }
        vd2 vd2Var2 = this.e0;
        if (vd2Var2 != null) {
            vd2Var2.f = new ft3(this, (byte) 1);
            go0 go0Var = eVar.a.N1;
            if (go0Var != null && (eo0Var = vd2Var2.r) != null && (wn0Var = eo0Var.w) != null) {
                eo0 c = go0Var.c(this.w, wn0Var, false);
                eo0 c2 = go0Var.c(this.w, this.e0.r.w, false);
                du3 du3Var3 = this.w;
                eo0 c3 = go0Var.c(du3Var3, this.e0.r.w, false);
                du3Var3.L = c;
                du3Var3.M = c2;
                du3Var3.N = c3;
                c.s(an.M(18.0f));
                c2.s(an.M(18.0f));
                c3.s(an.M(18.0f));
                du3 du3Var4 = this.w;
                du3Var4.setGearGlass(go0Var.c(du3Var4, this.e0.r.w, false));
                pt3 pt3Var5 = this.s;
                if (pt3Var5 != null) {
                    pt3Var5.setStopGlass(go0Var.c(pt3Var5, new qr5(), false));
                }
            }
        }
        o02 o02Var = eVar.a.I0;
        if (this.I == null) {
            vu3 vu3Var = new vu3(o02Var);
            this.I = vu3Var;
            vu3Var.h = new ft3(this, (byte) 2);
            this.a = new eu3(o02Var);
            o02Var.addTextChangedListener(this.k0);
        }
        if (this.K == null) {
            this.K = new hs3(eVar.a.U);
        }
        P();
    }

    public final void o() {
        qu3 qu3Var = this.J;
        if (qu3Var != null) {
            qu3Var.c();
        }
        this.J = null;
        hs3 hs3Var = this.K;
        if (hs3Var != null) {
            hs3Var.b();
        }
        if (s()) {
            l();
        }
        du3 du3Var = this.w;
        if (du3Var != null) {
            du3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.M = null;
        J(0);
        G(false);
        eu3 eu3Var = this.a;
        if (eu3Var != null) {
            eu3Var.c();
        }
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.I1 = 0L;
        chatActivityEnterView.J1 = null;
        pt3 pt3Var = this.s;
        if (pt3Var != null && pt3Var.getRightMode() == 3) {
            this.s.e();
        }
        vu3 vu3Var = this.I;
        if (vu3Var != null) {
            vu3Var.f(false);
        }
        F(false);
        H();
        eVar.b();
    }

    public final boolean p(RectF rectF) {
        eo0 eo0Var;
        vd2 vd2Var = this.e0;
        if (vd2Var == null || (eo0Var = vd2Var.r) == null) {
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
        o02 o02Var = this.f.a.I0;
        if (this.e0 == null || o02Var == null || o02Var.getLayout() == null) {
            return false;
        }
        this.e0.getLocationInWindow(this.F0);
        o02Var.getLocationInWindow(this.G0);
        fArr[0] = (o02Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - o02Var.getScrollX();
        fArr[1] = (o02Var.getTotalPaddingTop() + (r5[1] - r3[1])) - o02Var.getScrollY();
        return true;
    }

    public final void v() {
        if (s()) {
            qu3 qu3Var = this.J;
            if (qu3Var != null) {
                qu3Var.c();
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
            qu3 qu3Var = this.J;
            if (qu3Var != null) {
                qu3Var.p();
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
        boolean c = qt3.c(fqd.u0(fqd.X5, this.n));
        boolean z2 = true;
        if (this.a != null && this.e0 != null) {
            float[] fArr = this.H0;
            if (u(fArr) && (eo0Var = this.e0.r) != null) {
                if (!eo0Var.V.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, qt3.e(c ? -7358721 : -15363160), c);
                    this.I.f(false);
                    e eVar = this.f;
                    if (!z) {
                        o02 o02Var = eVar.a.I0;
                        Editable text = o02Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = o02Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (o02Var.getWidth() - o02Var.getTotalPaddingLeft()) - o02Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), o02Var.getPaint(), width).setLineSpacing(o02Var.getLineSpacingExtra(), o02Var.getLineSpacingMultiplier()).setIncludePad(o02Var.getIncludeFontPadding()).build().getLineCount();
                        c93 c93Var = eu3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        c93 c93Var2 = eu3.J;
                        ChatActivityEnterView chatActivityEnterView = eVar.a;
                        chatActivityEnterView.I1 = uptimeMillis + max;
                        chatActivityEnterView.J1 = c93Var2;
                        int min = Math.min(this.L, text.length());
                        this.P = true;
                        this.I.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        o02Var.setSelection(text.length());
                        this.P = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(o02Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        eu3 eu3Var = this.a;
                        this.a.H = new m50(this, min2, Math.min(eu3Var.h(((eu3Var.w + eu3Var.x) * 0.9f) + (eu3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (eu3Var.F * 1000.0f)), max), (byte) 3);
                        vd2 vd2Var = this.e0;
                        if (vd2Var != null) {
                            vd2Var.invalidate();
                        }
                        an.i3(new gt3(this, (byte) 3), max + 32);
                        return;
                    }
                    k(0L, 240L);
                    o02 o02Var2 = eVar.a.I0;
                    Editable text2 = o02Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.L, text2.length());
                        this.P = true;
                        this.I.a();
                        text2.replace(min3, text2.length(), str);
                        vu3 vu3Var = this.I;
                        int length = str.length() + min3;
                        Editable editableText = vu3Var.a.getEditableText();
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
                                        su3 su3Var = new su3(j2 + 260, vu3Var.b, vu3Var.c);
                                        su3Var.b = j2;
                                        editableText.setSpan(su3Var, min3, i2, 33);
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
                            vu3Var.g();
                        }
                        this.a0 = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        vd2 vd2Var2 = this.e0;
                        if (vd2Var2 != null) {
                            vd2Var2.invalidate();
                        }
                        o02Var2.setSelection(editable.length());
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
