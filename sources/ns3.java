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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ns3 implements pt3 {
    public static final i83 M0 = new i83(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap N0 = new HashMap();
    public static final String[] O0;
    public LinearGradient A0;
    public boolean B0;
    public float C0;
    public ValueAnimator E0;
    public vt3 I;
    public rv1 I0;
    public qt3 J;
    public float J0;
    public kr3 K;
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
    public et3 a;
    public long a0;
    public long b;
    public boolean b0;
    public float c;
    public hn c0;
    public boolean d;
    public hn e;
    public dd2 e0;
    public final e f;
    public float f0;
    public ValueAnimator g0;
    public final Context h;
    public boolean j0;
    public float[] l0;
    public float[] m0;
    public final f6c n;
    public int n0;
    public String p0;
    public int r0;
    public qs3 s;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public dt3 w;
    public byte r = 0;
    public final rs3 x = new rs3();
    public final RectF y = new RectF();
    public final int[] H = new int[2];
    public jr3 N = kr3.c;
    public String Q = "";
    public long W = -100000;
    public final RectF d0 = new RectF();
    public int h0 = -6440822;
    public final ie3 i0 = new ie3((byte) 26);
    public final d7 k0 = new d7(this, 16);
    public final hs3 o0 = new hs3(this, 7);
    public final hs3 q0 = new hs3(this, 8);
    public final o1 w0 = new o1(this, 23);
    public final hs3 x0 = new hs3(this, 9);
    public final hs3 y0 = new hs3(this, 10);
    public final hs3 z0 = new hs3(this, 11);
    public final Matrix D0 = new Matrix();
    public final int[] F0 = new int[2];
    public final int[] G0 = new int[2];
    public final float[] H0 = new float[2];
    public final ls L0 = new ls(this, 3);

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

    public ns3(Context context, e eVar) {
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
        d51 Y = d51.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            pj4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, on6.M0(2131754986, null), cm.V2(on6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        yr3 Z = DictationAsr.Z(language);
        return (Z == null || Z.d(language).length < 2) ? t(str) : R(DictationAsr.A0(Z, language));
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
        String K0 = on6.K0(sb.toString());
        if (!TextUtils.isEmpty(K0)) {
            return K0;
        }
        Locale locale = on6.D0().y;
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
        Arrays.sort(numArr, new nr3(fArr, (byte) 1));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = y40.k(new StringBuilder("tinylid: "), i < 1000 ? fr1.o(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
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
        Locale locale = on6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String G0 = rmc.G0(language);
            return G0 != null ? G0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int x(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && lq2.g(i5, i4) < 4.5d; i6++) {
            i5 = lq2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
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
        qt3 qt3Var;
        DictationAsr.r0(str);
        DictationAsr.v(DictationAsr.Z(str), str);
        this.w.setLanguage(L(str));
        if (this.r != 1 || (qt3Var = this.J) == null) {
            return;
        }
        qt3Var.m(str);
    }

    public final void E() {
        pj4.b("Dictation: send from listening (" + z() + " chars)");
        qt3 qt3Var = this.J;
        if (qt3Var != null) {
            qt3Var.c();
        }
        this.J = null;
        cm.r(this.w0);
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
        eVar.a.G1();
    }

    public final void F(boolean z) {
        yz1 yz1Var = this.f.a.I0;
        if (yz1Var == null || !z || yz1Var == null) {
            return;
        }
        yz1Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.b0 = z;
        dd2 dd2Var = this.e0;
        if (dd2Var != null) {
            dd2Var.invalidate();
        }
    }

    public final void H() {
        rv1 rv1Var;
        zw1 zw1Var = this.f.a.H3;
        xs1 xs1Var = zw1Var != null ? zw1Var.D0 : null;
        if (xs1Var == null || (rv1Var = this.I0) == null) {
            return;
        }
        if (rv1Var != xs1Var) {
            ls lsVar = this.L0;
            if (rv1Var != null) {
                rv1Var.v0(lsVar);
            }
            this.I0 = xs1Var;
            xs1Var.i(lsVar);
        }
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J0, 0.0f);
        this.K0 = ofFloat;
        ofFloat.addUpdateListener(new fs3(this, (byte) 2));
        this.K0.addListener(new bk2(this, (byte) 16));
        this.K0.setDuration(300L);
        this.K0.setInterpolator(i83.h);
        this.K0.start();
    }

    public final void I(float f, float f2) {
        qs3 qs3Var = this.s;
        if (qs3Var != null && (qs3Var.d1 != f || qs3Var.c1 != f2)) {
            qs3Var.d1 = f;
            qs3Var.c1 = f2;
            qs3Var.invalidate();
        }
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            if (dt3Var.p0 == f && dt3Var.o0 == f2) {
                return;
            }
            dt3Var.p0 = f;
            dt3Var.o0 = f2;
            dt3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i) {
        this.r = i;
        yz1 yz1Var = this.f.a.I0;
        if (yz1Var != null) {
            yz1Var.r1 = s();
        }
    }

    public final void M(boolean z) {
        String str;
        kr3 kr3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.s0 = z;
        if (b == 4 && (kr3Var = this.K) != null) {
            kr3Var.b();
        }
        l();
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.E0 = null;
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.D1 = 0.0f;
        chatActivityEnterView.y2();
        Editable text = eVar.a.I0.getText();
        byte b2 = this.r;
        if (b2 == 3 || b2 == 4) {
            this.w.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
            H();
            vt3 vt3Var = this.I;
            if (vt3Var != null) {
                vt3Var.f(false);
            }
        }
        this.M = null;
        this.N = kr3.c;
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
        cm.r(this.o0);
        hs3 hs3Var = this.q0;
        DictationAsr.i0(hs3Var);
        DictationAsr.j(hs3Var);
        Q(true);
        if (!z) {
            a(1.0f, 220L, i83.h);
        }
        cm.r(this.x0);
        qs3 qs3Var = this.s;
        float[] fArr = this.l0;
        int i = this.r0;
        qs3Var.getClass();
        boolean z2 = fArr != null;
        qs3Var.U = z2;
        if (z2) {
            qs3Var.V = fArr[0] - qs3Var.getLeft();
            qs3Var.W = fArr[1] - qs3Var.getTop();
            qs3Var.a0.setColor(i);
        }
        qs3 qs3Var2 = this.s;
        float[] fArr2 = this.m0;
        int i2 = this.n0;
        int[] iArr = qs3Var2.r0;
        boolean z3 = fArr2 != null;
        qs3Var2.D0 = z3;
        if (z3) {
            qs3Var2.getLocationInWindow(iArr);
            qs3Var2.E0 = fArr2[0] - iArr[0];
            qs3Var2.F0 = fArr2[1] - iArr[1];
            qs3Var2.G0 = fArr2[2];
            qs3Var2.H0 = i2;
            qs3Var2.I0 = 0L;
            Drawable drawable = qs3Var2.M0;
            if (drawable == null) {
                drawable = qs3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                qs3Var2.M0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.m0 == null) {
            str = "null";
        } else {
            str = ((int) this.m0[0]) + "," + ((int) this.m0[1]) + " r" + ((int) this.m0[2]);
        }
        pj4.b("Dictation: commit morph from circle ".concat(str));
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
        String v0 = DictationAsr.v0();
        this.w.setLanguage(v0 != null ? L(v0) : null);
        this.w.setDetected(DictationAsr.O() ? O0 : null);
        this.w.setSettings(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.v0 = uptimeMillis;
        this.u0 = uptimeMillis;
        this.Y = uptimeMillis;
        this.t0 = 0L;
        if (!z) {
            cm.g3(this.w0, 300L);
        }
        boolean z4 = ep7.e1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        qt3 qt3Var = new qt3(this.h, chatActivityEnterView2.U, chatActivityEnterView2.I3, z4, this);
        this.J = qt3Var;
        qt3Var.A = true;
        pj4.b("Dictation: start simulated=" + z4);
        qt3 qt3Var2 = this.J;
        qt3Var2.i();
        cm.g3(new gj3(this, qt3Var2, (byte) 18), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList N() {
        l();
        ArrayList arrayList = new ArrayList();
        arrayList.add(kr3.c);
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
            ArrayList arrayList = ss3.g;
            ie3 ie3Var = this.i0;
            if (!arrayList.contains(ie3Var)) {
                arrayList.add(ie3Var);
            }
        }
        try {
            l4b l4bVar = this.f.a.e2;
            if ((l4bVar != null) && (backgroundImage = l4bVar.getBackgroundImage()) != null) {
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
        int i3 = j6c.X5;
        f6c f6cVar = this.n;
        int u0 = j6c.u0(i3, f6cVar);
        boolean c = rs3.c(u0);
        rs3 rs3Var = this.x;
        if (rs3Var.h != c) {
            rs3Var.h = c;
        }
        int i4 = j6c.Je;
        rs3.h(j6c.u0(i4, f6cVar));
        rs3Var.g(this.h0, j6c.u0(i4, f6cVar));
        int[] iArr = rs3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (j95.e != i5 || j95.f != i6) {
            j95.e = i5;
            j95.f = i6;
            Arrays.fill(j95.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = j6c.u0(i4, f6cVar) | (-16777216);
            qs3 qs3Var = this.s;
            int f = lq2.f(0.1f, u02, iArr[6]);
            int i7 = iArr[4];
            qs3Var.h1 = u02;
            qs3Var.i1 = f;
            qs3Var.j1 = i7;
            if (!qs3Var.s0) {
                qs3Var.t0 = u02;
                qs3Var.u0 = f;
                qs3Var.v0 = null;
                qs3Var.invalidate();
            }
            this.s.setDayIconBase(j6c.u0(j6c.Fl, f6cVar));
        }
        this.A0 = null;
        dd2 dd2Var = this.e0;
        if (dd2Var != null) {
            dd2Var.invalidate();
        }
        qs3 qs3Var2 = this.s;
        if (qs3Var2 != null) {
            int i8 = j6c.Fl;
            int u03 = j6c.u0(i8, f6cVar);
            int u04 = j6c.u0(i4, f6cVar);
            qs3Var2.d.setColor(u03);
            qs3Var2.e.setColor(u04);
            qs3Var2.f.setColor(u04);
            qs3Var2.invalidate();
            qs3 qs3Var3 = this.s;
            int u05 = j6c.u0(i8, f6cVar);
            Paint paint = qs3Var3.g0;
            Paint paint2 = qs3Var3.f0;
            qs3Var3.s0 = c;
            qs3Var3.t0 = c ? rs3.e(-13665281) : qs3Var3.h1;
            qs3Var3.u0 = c ? rs3.e(-7447553) : qs3Var3.i1;
            qs3Var3.v0 = null;
            qs3Var3.e0.setColor(c ? 1714435648 : -1493172225);
            fr1.r(paint2, Paint.Style.STROKE, 0.66f);
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(cm.O(1.0f), 0.0f, cm.O(0.33333334f), c ? 1711276032 : 855638016);
            qs3Var3.h0.setColor(u05);
            qs3Var3.invalidate();
            this.s.setSendIconColor(j6c.u0(j6c.Nf, f6cVar));
        }
        vt3 vt3Var = this.I;
        if (vt3Var != null) {
            vt3Var.c(x(j6c.u0(i4, f6cVar), u0, c), j6c.u0(j6c.Fe, f6cVar), c);
        }
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            dt3Var.f();
        }
    }

    public final void Q(boolean z) {
        String concat = !DictationAsr.X(new long[2]) ? null : " ".concat(on6.a0(null, null, 2131744852, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.p0)) {
            this.p0 = concat;
            e eVar = this.f;
            if (concat == null) {
                eVar.d(on6.M0(2131744837, null));
                return;
            }
            String M02 = on6.M0(2131744851, null);
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.Y1("", true);
            yz1 yz1Var = chatActivityEnterView.I0;
            if (yz1Var != null) {
                yz1Var.r(TextUtils.concat(M02, concat));
            }
        }
    }

    public final void a(float f, long j, i83 i83Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new fs3(this, (byte) 1));
        this.g0.setDuration(j);
        this.g0.setInterpolator(i83Var);
        this.g0.start();
    }

    public final void b(jr3 jr3Var) {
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
            this.w.e(jr3Var.d ? on6.M0(2131744848, null) : on6.a0(null, null, 2131744861, jr3Var.a()), true);
            this.I.a();
            this.I.f(true);
            this.x.f();
            qs3 qs3Var = this.s;
            if (qs3Var != null) {
                qs3Var.U0 = SystemClock.uptimeMillis();
                qs3Var.setVisibility(0);
                qs3Var.y = true;
                qs3Var.H = false;
                qs3Var.U = false;
                qs3Var.D0 = false;
                qs3Var.O0 = false;
                qs3Var.o0 = false;
                qs3Var.o1 = false;
                qs3Var.I.e(true, 1.0f);
                qs3Var.J.e(true, 0.0f);
                qs3Var.K.e(true, 0.0f);
                qs3Var.L.e(true, 0.0f);
                qs3Var.M.e(true, 1.0f);
                qs3Var.R0.e(true, 0.0f);
                qs3Var.e1 = 0L;
                qs3Var.Q0.e(true, 1.0f);
                qs3Var.O = 3;
                qs3Var.invalidate();
            }
            dd2 dd2Var = this.e0;
            if (dd2Var != null) {
                dd2Var.invalidate();
            }
            jr3 jr3Var2 = this.N;
            this.N = jr3Var;
            this.K.a(jr3Var, str, new vg((Object) this, (Object) jr3Var2, z, (Object) jr3Var, (byte) 4));
        }
    }

    @Override // pt3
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
            vt3 vt3Var = this.I;
            Editable editableText = vt3Var.a.getEditableText();
            if (editableText != null) {
                vt3Var.d(editableText, editableText.length());
            }
            e eVar = this.f;
            yz1 yz1Var = eVar.a.I0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && yz1Var != null) {
                inputMethodManager.restartInput(yz1Var);
            }
            this.J = null;
            if (str2 != null) {
                pj4.b("Dictation: stopped with error: ".concat(str2));
            }
            if (z() <= 0 && (this.R <= 0 || eVar.a.I0.getText().toString().trim().length() <= 0)) {
                k();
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
            cm.g3(this.x0, 460L);
            this.w.setStopMode(false);
            this.w.e(on6.M0(2131744849, null), false);
            yz1 yz1Var2 = eVar.a.I0;
            yz1Var2.setSelection(yz1Var2.length());
            if (!this.s0) {
                yz1Var2.requestFocus();
                cm.g3(new pi3((Object) yz1Var2, (byte) 16), 120L);
            }
            cm.g3(new hs3(this, b), 90L);
        }
    }

    @Override // pt3
    public final void f(String[] strArr, float[] fArr, int i) {
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            dt3Var.setDetected(d(strArr, fArr, i));
        }
    }

    @Override // pt3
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
        qs3 qs3Var = this.s;
        if (qs3Var != null) {
            qs3Var.setLevel(f);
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
        ofFloat.addUpdateListener(new fs3(this, (byte) 0));
        this.E0.setDuration(220L);
        this.E0.setInterpolator(i83.g);
        this.E0.start();
    }

    @Override // pt3
    public final void i(String str) {
        m(-1, str);
    }

    public final void j(long j, long j2) {
        qs3 qs3Var = this.s;
        if (qs3Var == null) {
            return;
        }
        if (qs3Var.O == 3) {
            qs3Var.e1 = SystemClock.uptimeMillis() + j;
            qs3Var.f1 = Math.max(1L, j2);
            qs3Var.invalidate();
        }
        cm.g3(new hs3(this, (byte) 6), j + j2 + 60);
    }

    public final void k() {
        cm.r(this.w0);
        qs3 qs3Var = this.s;
        if (qs3Var != null) {
            qs3Var.setStopIsland(false);
        }
        cm.r(this.x0);
        cm.r(this.o0);
        hs3 hs3Var = this.y0;
        cm.r(hs3Var);
        hs3 hs3Var2 = this.z0;
        cm.r(hs3Var2);
        qs3 qs3Var2 = this.s;
        qs3Var2.O0 = true;
        qs3Var2.U = false;
        SystemClock.uptimeMillis();
        if (qs3Var2.M0 == null) {
            Drawable mutate = qs3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            qs3Var2.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        qs3Var2.invalidate();
        if (!this.s0) {
            h();
        }
        G(false);
        this.T = 0.0f;
        cm.g3(hs3Var, 30L);
        cm.g3(hs3Var2, 310L);
    }

    public final void l() {
        hn0 hn0Var;
        zm0 zm0Var;
        e eVar = this.f;
        l4b l4bVar = eVar.a.e2;
        qs3 qs3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (qs3Var == null) {
            qs3 qs3Var2 = new qs3(context, this);
            this.s = qs3Var2;
            qs3Var2.setBorderColorSource(new gs3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        qs3 qs3Var3 = this.s;
        if (parent != l4bVar) {
            cm.E2(qs3Var3);
            l4bVar.addView(this.s, zdf.e(-1, -1, 80));
        } else {
            qs3Var3.bringToFront();
        }
        qs3 qs3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        xy1 xy1Var = chatActivityEnterView.U0;
        a aVar = chatActivityEnterView.d1;
        qs3Var4.b = xy1Var;
        qs3Var4.c = aVar;
        qs3Var4.setBubbleProvider(new ah3(this));
        dt3 dt3Var = this.w;
        if (dt3Var == null) {
            dt3Var = new dt3(context, this.n, this);
            this.w = dt3Var;
        }
        ViewParent parent2 = dt3Var.getParent();
        dt3 dt3Var2 = this.w;
        if (parent2 != l4bVar) {
            cm.E2(dt3Var2);
            l4bVar.addView(this.w, zdf.e(-1, -1, 80));
        } else {
            dt3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        float f = ChatActivityEnterView.j9;
        dd2 H0 = chatActivityEnterView2.H0();
        dd2 dd2Var = this.e0;
        if (H0 != dd2Var) {
            if (dd2Var != null) {
                dd2Var.f = null;
            }
            this.e0 = H0;
            this.c0 = H0 != null ? new hn(H0, 0L, 380L, new i83(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = H0 != null ? new hn(H0, 1L, 300L, i83.g) : null;
        }
        dd2 dd2Var2 = this.e0;
        if (dd2Var2 != null) {
            dd2Var2.f = new gs3(this, (byte) 1);
            jn0 jn0Var = eVar.a.N1;
            if (jn0Var != null && (hn0Var = dd2Var2.r) != null && (zm0Var = hn0Var.w) != null) {
                hn0 c = jn0Var.c(this.w, zm0Var, false);
                hn0 c2 = jn0Var.c(this.w, this.e0.r.w, false);
                dt3 dt3Var3 = this.w;
                hn0 c3 = jn0Var.c(dt3Var3, this.e0.r.w, false);
                dt3Var3.L = c;
                dt3Var3.M = c2;
                dt3Var3.N = c3;
                c.s(cm.M(18.0f));
                c2.s(cm.M(18.0f));
                c3.s(cm.M(18.0f));
                dt3 dt3Var4 = this.w;
                dt3Var4.setGearGlass(jn0Var.c(dt3Var4, this.e0.r.w, false));
                qs3 qs3Var5 = this.s;
                if (qs3Var5 != null) {
                    qs3Var5.setStopGlass(jn0Var.c(qs3Var5, new uq5(), false));
                }
            }
        }
        yz1 yz1Var = eVar.a.I0;
        if (this.I == null) {
            vt3 vt3Var = new vt3(yz1Var);
            this.I = vt3Var;
            vt3Var.h = new gs3(this, (byte) 2);
            this.a = new et3(yz1Var);
            yz1Var.addTextChangedListener(this.k0);
        }
        if (this.K == null) {
            this.K = new kr3(eVar.a.U);
        }
        P();
    }

    @Override // pt3
    public final void m(int i, String str) {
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

    @Override // pt3
    public final void n(String str) {
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            dt3Var.setLanguage(str == null ? null : L(str));
        }
    }

    public final void o() {
        qt3 qt3Var = this.J;
        if (qt3Var != null) {
            qt3Var.c();
        }
        this.J = null;
        kr3 kr3Var = this.K;
        if (kr3Var != null) {
            kr3Var.b();
        }
        if (s()) {
            k();
        }
        dt3 dt3Var = this.w;
        if (dt3Var != null) {
            dt3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.M = null;
        J(0);
        G(false);
        et3 et3Var = this.a;
        if (et3Var != null) {
            et3Var.c();
        }
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.I1 = 0L;
        chatActivityEnterView.J1 = null;
        qs3 qs3Var = this.s;
        if (qs3Var != null && qs3Var.getRightMode() == 3) {
            this.s.e();
        }
        vt3 vt3Var = this.I;
        if (vt3Var != null) {
            vt3Var.f(false);
        }
        F(false);
        H();
        eVar.b();
    }

    public final boolean p(RectF rectF) {
        hn0 hn0Var;
        dd2 dd2Var = this.e0;
        if (dd2Var == null || (hn0Var = dd2Var.r) == null) {
            return false;
        }
        Rect rect = hn0Var.W.m;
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
        yz1 yz1Var = this.f.a.I0;
        if (this.e0 == null || yz1Var == null || yz1Var.getLayout() == null) {
            return false;
        }
        this.e0.getLocationInWindow(this.F0);
        yz1Var.getLocationInWindow(this.G0);
        fArr[0] = (yz1Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - yz1Var.getScrollX();
        fArr[1] = (yz1Var.getTotalPaddingTop() + (r5[1] - r3[1])) - yz1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (s()) {
            qt3 qt3Var = this.J;
            if (qt3Var != null) {
                qt3Var.c();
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
            k();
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
            cm.r(this.w0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            qt3 qt3Var = this.J;
            if (qt3Var != null) {
                qt3Var.p();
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
        hn0 hn0Var;
        boolean c = rs3.c(j6c.u0(j6c.X5, this.n));
        boolean z2 = true;
        if (this.a != null && this.e0 != null) {
            float[] fArr = this.H0;
            if (u(fArr) && (hn0Var = this.e0.r) != null) {
                if (!hn0Var.W.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, rs3.e(c ? -7358721 : -15363160), c);
                    this.I.f(false);
                    e eVar = this.f;
                    if (!z) {
                        yz1 yz1Var = eVar.a.I0;
                        Editable text = yz1Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = yz1Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (yz1Var.getWidth() - yz1Var.getTotalPaddingLeft()) - yz1Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), yz1Var.getPaint(), width).setLineSpacing(yz1Var.getLineSpacingExtra(), yz1Var.getLineSpacingMultiplier()).setIncludePad(yz1Var.getIncludeFontPadding()).build().getLineCount();
                        i83 i83Var = et3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        i83 i83Var2 = et3.J;
                        ChatActivityEnterView chatActivityEnterView = eVar.a;
                        chatActivityEnterView.I1 = uptimeMillis + max;
                        chatActivityEnterView.J1 = i83Var2;
                        int min = Math.min(this.L, text.length());
                        this.P = true;
                        this.I.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        yz1Var.setSelection(text.length());
                        this.P = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(yz1Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        et3 et3Var = this.a;
                        this.a.H = new o40(this, min2, Math.min(et3Var.h(((et3Var.w + et3Var.x) * 0.9f) + (et3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (et3Var.F * 1000.0f)), max), (byte) 3);
                        dd2 dd2Var = this.e0;
                        if (dd2Var != null) {
                            dd2Var.invalidate();
                        }
                        cm.g3(new hs3(this, (byte) 3), max + 32);
                        return;
                    }
                    j(0L, 240L);
                    yz1 yz1Var2 = eVar.a.I0;
                    Editable text2 = yz1Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.L, text2.length());
                        this.P = true;
                        this.I.a();
                        text2.replace(min3, text2.length(), str);
                        vt3 vt3Var = this.I;
                        int length = str.length() + min3;
                        Editable editableText = vt3Var.a.getEditableText();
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
                                        st3 st3Var = new st3(j2 + 260, vt3Var.b, vt3Var.c);
                                        st3Var.b = j2;
                                        editableText.setSpan(st3Var, min3, i2, 33);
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
                            vt3Var.g();
                        }
                        this.a0 = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        dd2 dd2Var2 = this.e0;
                        if (dd2Var2 != null) {
                            dd2Var2.invalidate();
                        }
                        yz1Var2.setSelection(editable.length());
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
