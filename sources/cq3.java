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
import org.telegram.ui.Components.d;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cq3 implements er3 {
    public static final a73 J0 = new a73(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap K0 = new HashMap();
    public static final String[] L0;
    public ValueAnimator B0;
    public kr3 F;
    public ru1 F0;
    public fr3 G;
    public float G0;
    public wo3 H;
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
    public gn Z;
    public tq3 a;
    public long b;
    public zb2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public gn e;
    public final d f;
    public boolean g0;
    public final Context h;
    public float[] i0;
    public float[] j0;
    public int k0;
    public String m0;
    public final k0c n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public fq3 s;
    public long s0;
    public sq3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final gq3 x = new gq3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public vo3 K = wo3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final tc3 f0 = new tc3((byte) 21);
    public final d7 h0 = new d7(this, 16);
    public final wp3 l0 = new wp3(this, 7);
    public final wp3 n0 = new wp3(this, 8);
    public final p1 t0 = new p1(this, 23);
    public final wp3 u0 = new wp3(this, 9);
    public final wp3 v0 = new wp3(this, 10);
    public final wp3 w0 = new wp3(this, 11);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final ks I0 = new ks(this, 3);

    static {
        String[] strArr = {"en", "US", "ru", "RU", "uk", "UA", "be", "BY", "uz", "UZ", "kk", "KZ", "ky", "KG", "tg", "TJ", "tk", "TM", "az", "AZ", "hy", "AM", "ka", "GE", "ar", "SA", "fa", "IR", "he", "IL", "iw", "IL", "tr", "TR", "de", "DE", "fr", "FR", "es", "ES", "pt", "PT", "it", "IT", "nl", "NL", "pl", "PL", "cs", "CZ", "sk", "SK", "sl", "SI", "hr", "HR", "sr", "RS", "bs", "BA", "mk", "MK", "bg", "BG", "ro", "RO", "hu", "HU", "el", "GR", "sq", "AL", "da", "DK", "sv", "SE", "no", "NO", "nb", "NO", "nn", "NO", "fi", "FI", "et", "EE", "lv", "LV", "lt", "LT", "is", "IS", "ga", "IE", "cy", "GB", "ca", "ES", "eu", "ES", "gl", "ES", "mt", "MT", "lb", "LU", "zh", "CN", "yue", "HK", "wuu", "CN", "nan", "TW", "ja", "JP", "ko", "KR", "vi", "VN", "th", "TH", "id", "ID", "ms", "MY", "tl", "PH", "fil", "PH", "km", "KH", "lo", "LA", "my", "MM", "mn", "MN", "hi", "IN", "bn", "BD", "ur", "PK", "pa", "IN", "gu", "IN", "mr", "IN", "ta", "IN", "te", "IN", "kn", "IN", "ml", "IN", "or", "IN", "as", "IN", "ne", "NP", "si", "LK", "ps", "AF", "ku", "IQ", "sw", "KE", "am", "ET", "so", "SO", "ha", "NG", "yo", "NG", "ig", "NG", "zu", "ZA", "xh", "ZA", "af", "ZA", "mg", "MG", "rw", "RW", "tt", "RU", "ba", "RU", "ce", "RU", "cv", "RU"};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= 200) {
                L0 = new String[]{"tinylid: no verdict yet"};
                return;
            } else {
                K0.put(strArr[i], strArr[i2]);
                i += 2;
            }
        }
    }

    public cq3(Context context, d dVar) {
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
        j41 Y = j41.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            zf4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, wi6.M0(2131754986, null), bm.W2(wi6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        np3 j0 = DictationAsr.j0(language);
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
            sb.append(g(str3));
        }
        String K02 = wi6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = wi6.D0().y;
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
            return L0;
        }
        int length = fArr.length;
        Integer[] numArr = new Integer[length];
        for (int i2 = 0; i2 < length; i2++) {
            numArr[i2] = Integer.valueOf(i2);
        }
        Arrays.sort(numArr, new ap3(fArr, (byte) 1));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = o40.l(new StringBuilder("tinylid: "), i < 1000 ? xr1.q(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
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
        Locale locale = wi6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String H0 = qgc.H0(language);
            return H0 != null ? H0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int x(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && fp2.g(i5, i4) < 4.5d; i6++) {
            i5 = fp2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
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
        fr3 fr3Var;
        DictationAsr.C0(str);
        DictationAsr.E(DictationAsr.j0(str), str);
        this.w.setLanguage(L(str));
        if (this.r != 1 || (fr3Var = this.G) == null) {
            return;
        }
        fr3Var.m(str);
    }

    public final void E() {
        zf4.b("Dictation: send from listening (" + z() + " chars)");
        fr3 fr3Var = this.G;
        if (fr3Var != null) {
            fr3Var.c();
        }
        this.G = null;
        bm.r(this.t0);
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
        dVar.a.E1();
    }

    public final void F(boolean z) {
        ty1 ty1Var = this.f.a.F0;
        if (ty1Var == null || !z || ty1Var == null) {
            return;
        }
        ty1Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        zb2 zb2Var = this.b0;
        if (zb2Var != null) {
            zb2Var.invalidate();
        }
    }

    public final void H() {
        ru1 ru1Var;
        zv1 zv1Var = this.f.a.E3;
        yr1 yr1Var = zv1Var != null ? zv1Var.B0 : null;
        if (yr1Var == null || (ru1Var = this.F0) == null) {
            return;
        }
        if (ru1Var != yr1Var) {
            ks ksVar = this.I0;
            if (ru1Var != null) {
                ru1Var.v0(ksVar);
            }
            this.F0 = yr1Var;
            yr1Var.i(ksVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new up3(this, (byte) 2));
        this.H0.addListener(new zi2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(a73.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        fq3 fq3Var = this.s;
        if (fq3Var != null && (fq3Var.a1 != f || fq3Var.Z0 != f2)) {
            fq3Var.a1 = f;
            fq3Var.Z0 = f2;
            fq3Var.invalidate();
        }
        sq3 sq3Var = this.w;
        if (sq3Var != null) {
            if (sq3Var.m0 == f && sq3Var.l0 == f2) {
                return;
            }
            sq3Var.m0 = f;
            sq3Var.l0 = f2;
            sq3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i) {
        this.r = i;
        ty1 ty1Var = this.f.a.F0;
        if (ty1Var != null) {
            ty1Var.o1 = s();
        }
    }

    public final void M(boolean z) {
        String str;
        wo3 wo3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.p0 = z;
        if (b == 4 && (wo3Var = this.H) != null) {
            wo3Var.b();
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
            kr3 kr3Var = this.F;
            if (kr3Var != null) {
                kr3Var.f(false);
            }
        }
        this.J = null;
        this.K = wo3.c;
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
        bm.r(this.l0);
        wp3 wp3Var = this.n0;
        DictationAsr.t0(wp3Var);
        DictationAsr.p(wp3Var);
        Q(true);
        if (!z) {
            b(1.0f, 220L, a73.h);
        }
        bm.r(this.u0);
        fq3 fq3Var = this.s;
        float[] fArr = this.i0;
        int i = this.o0;
        fq3Var.getClass();
        boolean z2 = fArr != null;
        fq3Var.R = z2;
        if (z2) {
            fq3Var.S = fArr[0] - fq3Var.getLeft();
            fq3Var.T = fArr[1] - fq3Var.getTop();
            fq3Var.U.setColor(i);
        }
        fq3 fq3Var2 = this.s;
        float[] fArr2 = this.j0;
        int i2 = this.k0;
        int[] iArr = fq3Var2.o0;
        boolean z3 = fArr2 != null;
        fq3Var2.A0 = z3;
        if (z3) {
            fq3Var2.getLocationInWindow(iArr);
            fq3Var2.B0 = fArr2[0] - iArr[0];
            fq3Var2.C0 = fArr2[1] - iArr[1];
            fq3Var2.D0 = fArr2[2];
            fq3Var2.E0 = i2;
            fq3Var2.F0 = 0L;
            Drawable drawable = fq3Var2.J0;
            if (drawable == null) {
                drawable = fq3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                fq3Var2.J0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.j0 == null) {
            str = "null";
        } else {
            str = ((int) this.j0[0]) + "," + ((int) this.j0[1]) + " r" + ((int) this.j0[2]);
        }
        zf4.b("Dictation: commit morph from circle ".concat(str));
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
        String G0 = DictationAsr.G0();
        this.w.setLanguage(G0 != null ? L(G0) : null);
        this.w.setDetected(DictationAsr.Y() ? L0 : null);
        this.w.setSettings(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.s0 = uptimeMillis;
        this.r0 = uptimeMillis;
        this.V = uptimeMillis;
        this.q0 = 0L;
        if (!z) {
            bm.h3(this.t0, 300L);
        }
        boolean z4 = pk7.e1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        fr3 fr3Var = new fr3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
        this.G = fr3Var;
        fr3Var.A = true;
        zf4.b("Dictation: start simulated=" + z4);
        fr3 fr3Var2 = this.G;
        fr3Var2.i();
        bm.h3(new uj3(this, fr3Var2, (byte) 16), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(wo3.c);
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
            ArrayList arrayList = hq3.g;
            tc3 tc3Var = this.f0;
            if (!arrayList.contains(tc3Var)) {
                arrayList.add(tc3Var);
            }
        }
        try {
            oya oyaVar = this.f.a.b2;
            if ((oyaVar != null) && (backgroundImage = oyaVar.getBackgroundImage()) != null) {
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
        int i3 = p0c.X5;
        k0c k0cVar = this.n;
        int u0 = p0c.u0(i3, k0cVar);
        boolean c = gq3.c(u0);
        gq3 gq3Var = this.x;
        if (gq3Var.h != c) {
            gq3Var.h = c;
        }
        int i4 = p0c.Je;
        gq3.h(p0c.u0(i4, k0cVar));
        gq3Var.g(this.e0, p0c.u0(i4, k0cVar));
        int[] iArr = gq3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (f55.e != i5 || f55.f != i6) {
            f55.e = i5;
            f55.f = i6;
            Arrays.fill(f55.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = p0c.u0(i4, k0cVar) | (-16777216);
            fq3 fq3Var = this.s;
            int f = fp2.f(0.1f, u02, iArr[6]);
            int i7 = iArr[4];
            fq3Var.e1 = u02;
            fq3Var.f1 = f;
            fq3Var.g1 = i7;
            if (!fq3Var.p0) {
                fq3Var.q0 = u02;
                fq3Var.r0 = f;
                fq3Var.s0 = null;
                fq3Var.invalidate();
            }
            this.s.setDayIconBase(p0c.u0(p0c.Fl, k0cVar));
        }
        this.x0 = null;
        zb2 zb2Var = this.b0;
        if (zb2Var != null) {
            zb2Var.invalidate();
        }
        fq3 fq3Var2 = this.s;
        if (fq3Var2 != null) {
            int i8 = p0c.Fl;
            int u03 = p0c.u0(i8, k0cVar);
            int u04 = p0c.u0(i4, k0cVar);
            fq3Var2.d.setColor(u03);
            fq3Var2.e.setColor(u04);
            fq3Var2.f.setColor(u04);
            fq3Var2.invalidate();
            fq3 fq3Var3 = this.s;
            int u05 = p0c.u0(i8, k0cVar);
            Paint paint = fq3Var3.d0;
            Paint paint2 = fq3Var3.c0;
            fq3Var3.p0 = c;
            fq3Var3.q0 = c ? gq3.e(-13665281) : fq3Var3.e1;
            fq3Var3.r0 = c ? gq3.e(-7447553) : fq3Var3.f1;
            fq3Var3.s0 = null;
            fq3Var3.b0.setColor(c ? 1714435648 : -1493172225);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(bm.O(0.66f));
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(bm.O(1.0f), 0.0f, bm.O(0.33333334f), c ? 1711276032 : 855638016);
            fq3Var3.e0.setColor(u05);
            fq3Var3.invalidate();
            this.s.setSendIconColor(p0c.u0(p0c.Nf, k0cVar));
        }
        kr3 kr3Var = this.F;
        if (kr3Var != null) {
            kr3Var.c(x(p0c.u0(i4, k0cVar), u0, c), p0c.u0(p0c.Fe, k0cVar), c);
        }
        sq3 sq3Var = this.w;
        if (sq3Var != null) {
            sq3Var.f();
        }
    }

    public final void Q(boolean z) {
        String concat = !DictationAsr.h0(new long[2]) ? null : " ".concat(wi6.a0(null, null, 2131744809, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(wi6.M0(2131744794, null));
                return;
            }
            String M0 = wi6.M0(2131744808, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.W1("", true);
            ty1 ty1Var = chatActivityEnterView.F0;
            if (ty1Var != null) {
                ty1Var.r(TextUtils.concat(M0, concat));
            }
        }
    }

    @Override // er3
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
            kr3 kr3Var = this.F;
            Editable editableText = kr3Var.a.getEditableText();
            if (editableText != null) {
                kr3Var.d(editableText, editableText.length());
            }
            d dVar = this.f;
            ty1 ty1Var = dVar.a.F0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && ty1Var != null) {
                inputMethodManager.restartInput(ty1Var);
            }
            this.G = null;
            if (str2 != null) {
                zf4.b("Dictation: stopped with error: ".concat(str2));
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
            bm.h3(this.u0, 460L);
            this.w.setStopMode(false);
            this.w.e(wi6.M0(2131744806, null), false);
            ty1 ty1Var2 = dVar.a.F0;
            ty1Var2.setSelection(ty1Var2.length());
            if (!this.p0) {
                ty1Var2.requestFocus();
                bm.h3(new uf3(ty1Var2, (byte) 15), 120L);
            }
            bm.h3(new wp3(this, b), 90L);
        }
    }

    public final void b(float f, long j, a73 a73Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new up3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(a73Var);
        this.d0.start();
    }

    public final void c(vo3 vo3Var) {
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
            this.w.e(vo3Var.d ? wi6.M0(2131744805, null) : wi6.a0(null, null, 2131744818, vo3Var.a()), true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            fq3 fq3Var = this.s;
            if (fq3Var != null) {
                fq3Var.R0 = SystemClock.uptimeMillis();
                fq3Var.setVisibility(0);
                fq3Var.y = true;
                fq3Var.E = false;
                fq3Var.R = false;
                fq3Var.A0 = false;
                fq3Var.L0 = false;
                fq3Var.l0 = false;
                fq3Var.l1 = false;
                fq3Var.F.f(true, 1.0f);
                fq3Var.G.f(true, 0.0f);
                fq3Var.H.f(true, 0.0f);
                fq3Var.I.f(true, 0.0f);
                fq3Var.J.f(true, 1.0f);
                fq3Var.O0.f(true, 0.0f);
                fq3Var.b1 = 0L;
                fq3Var.N0.f(true, 1.0f);
                fq3Var.L = 3;
                fq3Var.invalidate();
            }
            zb2 zb2Var = this.b0;
            if (zb2Var != null) {
                zb2Var.invalidate();
            }
            vo3 vo3Var2 = this.K;
            this.K = vo3Var;
            this.H.a(vo3Var, str, new ug((Object) this, (Object) vo3Var2, z, (Object) vo3Var, (byte) 4));
        }
    }

    @Override // er3
    public final void d(String[] strArr, float[] fArr, int i) {
        sq3 sq3Var = this.w;
        if (sq3Var != null) {
            sq3Var.setDetected(j(strArr, fArr, i));
        }
    }

    @Override // er3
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
        fq3 fq3Var = this.s;
        if (fq3Var != null) {
            fq3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override // er3
    public final void f(String str) {
        h(-1, str);
    }

    @Override // er3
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

    @Override // er3
    public final void i(String str) {
        sq3 sq3Var = this.w;
        if (sq3Var != null) {
            sq3Var.setLanguage(str == null ? null : L(str));
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new up3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(a73.g);
        this.B0.start();
    }

    public final void l(long j, long j2) {
        fq3 fq3Var = this.s;
        if (fq3Var == null) {
            return;
        }
        if (fq3Var.L == 3) {
            fq3Var.b1 = SystemClock.uptimeMillis() + j;
            fq3Var.c1 = Math.max(1L, j2);
            fq3Var.invalidate();
        }
        bm.h3(new wp3(this, (byte) 6), j + j2 + 60);
    }

    public final void m() {
        bm.r(this.t0);
        fq3 fq3Var = this.s;
        if (fq3Var != null) {
            fq3Var.setStopIsland(false);
        }
        bm.r(this.u0);
        bm.r(this.l0);
        wp3 wp3Var = this.v0;
        bm.r(wp3Var);
        wp3 wp3Var2 = this.w0;
        bm.r(wp3Var2);
        fq3 fq3Var2 = this.s;
        fq3Var2.L0 = true;
        fq3Var2.R = false;
        SystemClock.uptimeMillis();
        if (fq3Var2.J0 == null) {
            Drawable mutate = fq3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            fq3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        fq3Var2.invalidate();
        if (!this.p0) {
            k();
        }
        G(false);
        this.Q = 0.0f;
        bm.h3(wp3Var, 30L);
        bm.h3(wp3Var2, 310L);
    }

    public final void n() {
        qm0 qm0Var;
        im0 im0Var;
        d dVar = this.f;
        oya oyaVar = dVar.a.b2;
        fq3 fq3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (fq3Var == null) {
            fq3 fq3Var2 = new fq3(context, this);
            this.s = fq3Var2;
            fq3Var2.setBorderColorSource(new vp3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        fq3 fq3Var3 = this.s;
        if (parent != oyaVar) {
            bm.F2(fq3Var3);
            oyaVar.addView(this.s, n6f.e(-1, -1, 80));
        } else {
            fq3Var3.bringToFront();
        }
        fq3 fq3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        ux1 ux1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        fq3Var4.b = ux1Var;
        fq3Var4.c = aVar;
        fq3Var4.setBubbleProvider(new d65(this));
        sq3 sq3Var = this.w;
        if (sq3Var == null) {
            sq3Var = new sq3(context, this.n, this);
            this.w = sq3Var;
        }
        ViewParent parent2 = sq3Var.getParent();
        sq3 sq3Var2 = this.w;
        if (parent2 != oyaVar) {
            bm.F2(sq3Var2);
            oyaVar.addView(this.w, n6f.e(-1, -1, 80));
        } else {
            sq3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.V7;
        zb2 G0 = chatActivityEnterView2.G0();
        zb2 zb2Var = this.b0;
        if (G0 != zb2Var) {
            if (zb2Var != null) {
                zb2Var.f = null;
            }
            this.b0 = G0;
            this.Z = G0 != null ? new gn(G0, 0L, 380L, new a73(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = G0 != null ? new gn(G0, 1L, 300L, a73.g) : null;
        }
        zb2 zb2Var2 = this.b0;
        if (zb2Var2 != null) {
            zb2Var2.f = new vp3(this, (byte) 1);
            sm0 sm0Var = dVar.a.K1;
            if (sm0Var != null && (qm0Var = zb2Var2.r) != null && (im0Var = qm0Var.w) != null) {
                qm0 c = sm0Var.c(this.w, im0Var, false);
                qm0 c2 = sm0Var.c(this.w, this.b0.r.w, false);
                sq3 sq3Var3 = this.w;
                qm0 c3 = sm0Var.c(sq3Var3, this.b0.r.w, false);
                sq3Var3.I = c;
                sq3Var3.J = c2;
                sq3Var3.K = c3;
                c.s(bm.M(18.0f));
                c2.s(bm.M(18.0f));
                c3.s(bm.M(18.0f));
                sq3 sq3Var4 = this.w;
                sq3Var4.setGearGlass(sm0Var.c(sq3Var4, this.b0.r.w, false));
                fq3 fq3Var5 = this.s;
                if (fq3Var5 != null) {
                    fq3Var5.setStopGlass(sm0Var.c(fq3Var5, new gpe(), false));
                }
            }
        }
        ty1 ty1Var = dVar.a.F0;
        if (this.F == null) {
            kr3 kr3Var = new kr3(ty1Var);
            this.F = kr3Var;
            kr3Var.h = new vp3(this, (byte) 2);
            this.a = new tq3(ty1Var);
            ty1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new wo3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        fr3 fr3Var = this.G;
        if (fr3Var != null) {
            fr3Var.c();
        }
        this.G = null;
        wo3 wo3Var = this.H;
        if (wo3Var != null) {
            wo3Var.b();
        }
        if (s()) {
            m();
        }
        sq3 sq3Var = this.w;
        if (sq3Var != null) {
            sq3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        tq3 tq3Var = this.a;
        if (tq3Var != null) {
            tq3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        fq3 fq3Var = this.s;
        if (fq3Var != null && fq3Var.getRightMode() == 3) {
            this.s.e();
        }
        kr3 kr3Var = this.F;
        if (kr3Var != null) {
            kr3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        qm0 qm0Var;
        zb2 zb2Var = this.b0;
        if (zb2Var == null || (qm0Var = zb2Var.r) == null) {
            return false;
        }
        Rect rect = qm0Var.S.m;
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
        ty1 ty1Var = this.f.a.F0;
        if (this.b0 == null || ty1Var == null || ty1Var.getLayout() == null) {
            return false;
        }
        this.b0.getLocationInWindow(this.C0);
        ty1Var.getLocationInWindow(this.D0);
        fArr[0] = (ty1Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - ty1Var.getScrollX();
        fArr[1] = (ty1Var.getTotalPaddingTop() + (r5[1] - r3[1])) - ty1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (s()) {
            fr3 fr3Var = this.G;
            if (fr3Var != null) {
                fr3Var.c();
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
            bm.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            fr3 fr3Var = this.G;
            if (fr3Var != null) {
                fr3Var.p();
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
        qm0 qm0Var;
        boolean c = gq3.c(p0c.u0(p0c.X5, this.n));
        boolean z2 = true;
        if (this.a != null && this.b0 != null) {
            float[] fArr = this.E0;
            if (u(fArr) && (qm0Var = this.b0.r) != null) {
                if (!qm0Var.S.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, gq3.e(c ? -7358721 : -15363160), c);
                    this.F.f(false);
                    d dVar = this.f;
                    if (!z) {
                        ty1 ty1Var = dVar.a.F0;
                        Editable text = ty1Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = ty1Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (ty1Var.getWidth() - ty1Var.getTotalPaddingLeft()) - ty1Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), ty1Var.getPaint(), width).setLineSpacing(ty1Var.getLineSpacingExtra(), ty1Var.getLineSpacingMultiplier()).setIncludePad(ty1Var.getIncludeFontPadding()).build().getLineCount();
                        a73 a73Var = tq3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        a73 a73Var2 = tq3.J;
                        ChatActivityEnterView chatActivityEnterView = dVar.a;
                        chatActivityEnterView.F1 = uptimeMillis + max;
                        chatActivityEnterView.G1 = a73Var2;
                        int min = Math.min(this.I, text.length());
                        this.M = true;
                        this.F.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        ty1Var.setSelection(text.length());
                        this.M = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(ty1Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        tq3 tq3Var = this.a;
                        this.a.H = new e40(this, min2, Math.min(tq3Var.h(((tq3Var.w + tq3Var.x) * 0.9f) + (tq3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (tq3Var.F * 1000.0f)), max), (byte) 3);
                        zb2 zb2Var = this.b0;
                        if (zb2Var != null) {
                            zb2Var.invalidate();
                        }
                        bm.h3(new wp3(this, (byte) 3), max + 32);
                        return;
                    }
                    l(0L, 240L);
                    ty1 ty1Var2 = dVar.a.F0;
                    Editable text2 = ty1Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.I, text2.length());
                        this.M = true;
                        this.F.a();
                        text2.replace(min3, text2.length(), str);
                        kr3 kr3Var = this.F;
                        int length = str.length() + min3;
                        Editable editableText = kr3Var.a.getEditableText();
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
                                        hr3 hr3Var = new hr3(j2 + 260, kr3Var.b, kr3Var.c);
                                        hr3Var.b = j2;
                                        editableText.setSpan(hr3Var, min3, i2, 33);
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
                            kr3Var.g();
                        }
                        this.X = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        zb2 zb2Var2 = this.b0;
                        if (zb2Var2 != null) {
                            zb2Var2.invalidate();
                        }
                        ty1Var2.setSelection(editable.length());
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
