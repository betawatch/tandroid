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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nq3 implements qr3 {
    public static final i63 M0 = new i63(0.3d, 0.0d, 0.2d, 1.0d);
    public static final HashMap N0 = new HashMap();
    public static final String[] O0;
    public LinearGradient A0;
    public boolean B0;
    public float C0;
    public ValueAnimator E0;
    public wr3 I;
    public uu1 I0;
    public rr3 J;
    public float J0;
    public ip3 K;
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
    public fr3 a;
    public long a0;
    public long b;
    public boolean b0;
    public float c;
    public sn c0;
    public boolean d;
    public sn e;
    public ub2 e0;
    public final e f;
    public float f0;
    public ValueAnimator g0;
    public final Context h;
    public boolean j0;
    public float[] l0;
    public float[] m0;
    public final ule n;
    public int n0;
    public String p0;
    public int r0;
    public qq3 s;
    public boolean s0;
    public long t0;
    public long u0;
    public long v0;
    public er3 w;
    public byte r = 0;
    public final rq3 x = new rq3();
    public final RectF y = new RectF();
    public final int[] H = new int[2];
    public hp3 N = ip3.c;
    public String Q = "";
    public long W = -100000;
    public final RectF d0 = new RectF();
    public int h0 = -6440822;
    public final ic3 i0 = new ic3((byte) 26);
    public final u k0 = new u(this, 21);
    public final hq3 o0 = new hq3(this, 7);
    public final hq3 q0 = new hq3(this, 8);
    public final o1 w0 = new o1(this, 25);
    public final hq3 x0 = new hq3(this, 9);
    public final hq3 y0 = new hq3(this, 10);
    public final hq3 z0 = new hq3(this, 11);
    public final Matrix D0 = new Matrix();
    public final int[] F0 = new int[2];
    public final int[] G0 = new int[2];
    public final float[] H0 = new float[2];
    public final ws L0 = new ws(this, 4);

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

    public nq3(Context context, e eVar) {
        this.h = context;
        this.f = eVar;
        this.n = eVar.a.N4;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String B(String str, String str2, Locale locale) {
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

    public static void L(TLRPC.TL_error tL_error) {
        v41 Y = v41.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            ug4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, fj6.M0(2131754986, null), nm.X2(fj6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String M(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        yp3 j0 = DictationAsr.j0(language);
        return (j0 == null || j0.d(language).length < 2) ? s(str) : S(DictationAsr.M0(j0, language));
    }

    public static String S(String str) {
        String T = T(str);
        if (T == null) {
            return s(str);
        }
        return s(str) + " (" + T + ")";
    }

    public static String T(String str) {
        String str2;
        String[] split = str.split("-");
        if (split.length < 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Language");
        for (String str3 : split) {
            sb.append(c(str3));
        }
        String K0 = fj6.K0(sb.toString());
        if (!TextUtils.isEmpty(K0)) {
            return K0;
        }
        Locale locale = fj6.D0().y;
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        boolean z = true;
        for (int i = 1; i < split.length; i++) {
            if (split[i].matches("[A-Za-z]{4}")) {
                str2 = B(split[0], split[i], locale);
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
        Arrays.sort(numArr, new mp3(fArr, (byte) 1));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = h50.k(new StringBuilder("tinylid: "), i < 1000 ? oq1.o(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i4 + 1;
            strArr2[i5] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i4].intValue()], Float.valueOf(fArr[numArr[i4].intValue()] * 100.0f));
            i4 = i5;
        }
        return strArr2;
    }

    public static String r(String str) {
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
            return fj6.E0(str2);
        }
        return null;
    }

    public static String s(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = fj6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String I0 = h2f.I0(language);
            return I0 != null ? I0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int w(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && so2.g(i5, i4) < 4.5d; i6++) {
            i5 = so2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
        }
        return i5;
    }

    public final String A() {
        Editable text = this.f.a.I0.getText();
        return text == null ? "" : text.subSequence(Math.min(this.L, text.length()), text.length()).toString();
    }

    @Override // qr3
    public final void C(int i, String str) {
        if (q()) {
            this.u0 = SystemClock.uptimeMillis();
            if (str == null) {
                str = "";
            }
            String z = z(str);
            int max = i < 0 ? -1 : Math.max(0, Math.min(z.length(), i - (str.length() - z.length())));
            this.P = true;
            this.I.e(this.L, max, z);
            this.P = false;
        }
    }

    public final void D(String str) {
        rr3 rr3Var;
        DictationAsr.C0(str);
        DictationAsr.E(DictationAsr.j0(str), str);
        this.w.setLanguage(M(str));
        if (this.r != 1 || (rr3Var = this.J) == null) {
            return;
        }
        rr3Var.m(str);
    }

    public final void E() {
        ug4.b("Dictation: send from listening (" + y() + " chars)");
        rr3 rr3Var = this.J;
        if (rr3Var != null) {
            rr3Var.c();
        }
        this.J = null;
        nm.r(this.w0);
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
        K(0);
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
        vy1 vy1Var = this.f.a.I0;
        if (vy1Var == null || !z || vy1Var == null) {
            return;
        }
        vy1Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.b0 = z;
        ub2 ub2Var = this.e0;
        if (ub2Var != null) {
            ub2Var.invalidate();
        }
    }

    public final void H() {
        uu1 uu1Var;
        yv1 yv1Var = this.f.a.H3;
        es1 es1Var = yv1Var != null ? yv1Var.E0 : null;
        if (es1Var == null || (uu1Var = this.I0) == null) {
            return;
        }
        if (uu1Var != es1Var) {
            ws wsVar = this.L0;
            if (uu1Var != null) {
                uu1Var.v0(wsVar);
            }
            this.I0 = es1Var;
            es1Var.i(wsVar);
        }
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J0, 0.0f);
        this.K0 = ofFloat;
        ofFloat.addUpdateListener(new fq3(this, (byte) 2));
        this.K0.addListener(new dh2((Object) this, (byte) 17));
        this.K0.setDuration(300L);
        this.K0.setInterpolator(i63.h);
        this.K0.start();
    }

    @Override // qr3
    public final void I(String str) {
        er3 er3Var = this.w;
        if (er3Var != null) {
            er3Var.setLanguage(str == null ? null : M(str));
        }
    }

    public final void J(float f, float f2) {
        qq3 qq3Var = this.s;
        if (qq3Var != null && (qq3Var.d1 != f || qq3Var.c1 != f2)) {
            qq3Var.d1 = f;
            qq3Var.c1 = f2;
            qq3Var.invalidate();
        }
        er3 er3Var = this.w;
        if (er3Var != null) {
            if (er3Var.p0 == f && er3Var.o0 == f2) {
                return;
            }
            er3Var.p0 = f;
            er3Var.o0 = f2;
            er3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K(int i) {
        this.r = i;
        vy1 vy1Var = this.f.a.I0;
        if (vy1Var != null) {
            vy1Var.r1 = q();
        }
    }

    public final void N(boolean z) {
        String str;
        ip3 ip3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.s0 = z;
        if (b == 4 && (ip3Var = this.K) != null) {
            ip3Var.b();
        }
        j();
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
            wr3 wr3Var = this.I;
            if (wr3Var != null) {
                wr3Var.f(false);
            }
        }
        this.M = null;
        this.N = ip3.c;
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
        nm.r(this.o0);
        hq3 hq3Var = this.q0;
        DictationAsr.t0(hq3Var);
        DictationAsr.p(hq3Var);
        R(true);
        if (!z) {
            a(1.0f, 220L, i63.h);
        }
        nm.r(this.x0);
        qq3 qq3Var = this.s;
        float[] fArr = this.l0;
        int i = this.r0;
        qq3Var.getClass();
        boolean z2 = fArr != null;
        qq3Var.U = z2;
        if (z2) {
            qq3Var.V = fArr[0] - qq3Var.getLeft();
            qq3Var.W = fArr[1] - qq3Var.getTop();
            qq3Var.a0.setColor(i);
        }
        qq3 qq3Var2 = this.s;
        float[] fArr2 = this.m0;
        int i2 = this.n0;
        int[] iArr = qq3Var2.r0;
        boolean z3 = fArr2 != null;
        qq3Var2.D0 = z3;
        if (z3) {
            qq3Var2.getLocationInWindow(iArr);
            qq3Var2.E0 = fArr2[0] - iArr[0];
            qq3Var2.F0 = fArr2[1] - iArr[1];
            qq3Var2.G0 = fArr2[2];
            qq3Var2.H0 = i2;
            qq3Var2.I0 = 0L;
            Drawable drawable = qq3Var2.M0;
            if (drawable == null) {
                drawable = qq3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                qq3Var2.M0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.m0 == null) {
            str = "null";
        } else {
            str = ((int) this.m0[0]) + "," + ((int) this.m0[1]) + " r" + ((int) this.m0[2]);
        }
        ug4.b("Dictation: commit morph from circle ".concat(str));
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
        this.w.setLanguage(G0 != null ? M(G0) : null);
        this.w.setDetected(DictationAsr.Y() ? O0 : null);
        this.w.setSettings(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.v0 = uptimeMillis;
        this.u0 = uptimeMillis;
        this.Y = uptimeMillis;
        this.t0 = 0L;
        if (!z) {
            nm.i3(this.w0, 300L);
        }
        boolean z4 = mk7.g1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        rr3 rr3Var = new rr3(this.h, chatActivityEnterView2.U, chatActivityEnterView2.I3, z4, this);
        this.J = rr3Var;
        rr3Var.A = true;
        ug4.b("Dictation: start simulated=" + z4);
        rr3 rr3Var2 = this.J;
        rr3Var2.i();
        nm.i3(new ah3(this, rr3Var2, (byte) 19), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList O() {
        j();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ip3.c);
        arrayList.addAll(this.K.c());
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
            ArrayList arrayList = sq3.g;
            ic3 ic3Var = this.i0;
            if (!arrayList.contains(ic3Var)) {
                arrayList.add(ic3Var);
            }
        }
        try {
            uwa uwaVar = this.f.a.e2;
            if ((uwaVar != null) && (backgroundImage = uwaVar.getBackgroundImage()) != null) {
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
        int i3 = yle.X5;
        ule uleVar = this.n;
        int u0 = yle.u0(i3, uleVar);
        boolean c = rq3.c(u0);
        rq3 rq3Var = this.x;
        if (rq3Var.h != c) {
            rq3Var.h = c;
        }
        int i4 = yle.Je;
        rq3.h(yle.u0(i4, uleVar));
        rq3Var.g(this.h0, yle.u0(i4, uleVar));
        int[] iArr = rq3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (l65.e != i5 || l65.f != i6) {
            l65.e = i5;
            l65.f = i6;
            Arrays.fill(l65.g[0], (Object) null);
        }
        if (this.s != null) {
            int u02 = yle.u0(i4, uleVar) | (-16777216);
            qq3 qq3Var = this.s;
            int f = so2.f(0.1f, u02, iArr[6]);
            int i7 = iArr[4];
            qq3Var.h1 = u02;
            qq3Var.i1 = f;
            qq3Var.j1 = i7;
            if (!qq3Var.s0) {
                qq3Var.t0 = u02;
                qq3Var.u0 = f;
                qq3Var.v0 = null;
                qq3Var.invalidate();
            }
            this.s.setDayIconBase(yle.u0(yle.Fl, uleVar));
        }
        this.A0 = null;
        ub2 ub2Var = this.e0;
        if (ub2Var != null) {
            ub2Var.invalidate();
        }
        qq3 qq3Var2 = this.s;
        if (qq3Var2 != null) {
            int i8 = yle.Fl;
            int u03 = yle.u0(i8, uleVar);
            int u04 = yle.u0(i4, uleVar);
            qq3Var2.d.setColor(u03);
            qq3Var2.e.setColor(u04);
            qq3Var2.f.setColor(u04);
            qq3Var2.invalidate();
            qq3 qq3Var3 = this.s;
            int u05 = yle.u0(i8, uleVar);
            Paint paint = qq3Var3.g0;
            Paint paint2 = qq3Var3.f0;
            qq3Var3.s0 = c;
            qq3Var3.t0 = c ? rq3.e(-13665281) : qq3Var3.h1;
            qq3Var3.u0 = c ? rq3.e(-7447553) : qq3Var3.i1;
            qq3Var3.v0 = null;
            qq3Var3.e0.setColor(c ? 1714435648 : -1493172225);
            oq1.r(paint2, Paint.Style.STROKE, 0.66f);
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(nm.O(1.0f), 0.0f, nm.O(0.33333334f), c ? 1711276032 : 855638016);
            qq3Var3.h0.setColor(u05);
            qq3Var3.invalidate();
            this.s.setSendIconColor(yle.u0(yle.Nf, uleVar));
        }
        wr3 wr3Var = this.I;
        if (wr3Var != null) {
            wr3Var.c(w(yle.u0(i4, uleVar), u0, c), yle.u0(yle.Fe, uleVar), c);
        }
        er3 er3Var = this.w;
        if (er3Var != null) {
            er3Var.f();
        }
    }

    public final void R(boolean z) {
        String concat = !DictationAsr.h0(new long[2]) ? null : " ".concat(fj6.a0(null, null, 2131744748, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.p0)) {
            this.p0 = concat;
            e eVar = this.f;
            if (concat == null) {
                eVar.d(fj6.M0(2131744733, null));
                return;
            }
            String M02 = fj6.M0(2131744747, null);
            ChatActivityEnterView chatActivityEnterView = eVar.a;
            chatActivityEnterView.c2("", true);
            vy1 vy1Var = chatActivityEnterView.I0;
            if (vy1Var != null) {
                vy1Var.r(TextUtils.concat(M02, concat));
            }
        }
    }

    public final void a(float f, long j, i63 i63Var) {
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f0, f);
        this.g0 = ofFloat;
        ofFloat.addUpdateListener(new fq3(this, (byte) 1));
        this.g0.setDuration(j);
        this.g0.setInterpolator(i63Var);
        this.g0.start();
    }

    public final void b(hp3 hp3Var) {
        boolean z;
        if (this.r == 3) {
            if (this.L > this.f.a.I0.length()) {
                this.L = 0;
            }
            String str = this.M;
            if (str != null) {
                z = true;
            } else {
                str = A();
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
            this.w.e(hp3Var.d ? fj6.M0(2131744744, null) : fj6.a0(null, null, 2131744757, hp3Var.a()), true);
            this.I.a();
            this.I.f(true);
            this.x.f();
            qq3 qq3Var = this.s;
            if (qq3Var != null) {
                qq3Var.U0 = SystemClock.uptimeMillis();
                qq3Var.setVisibility(0);
                qq3Var.y = true;
                qq3Var.H = false;
                qq3Var.U = false;
                qq3Var.D0 = false;
                qq3Var.O0 = false;
                qq3Var.o0 = false;
                qq3Var.o1 = false;
                qq3Var.I.f(true, 1.0f);
                qq3Var.J.f(true, 0.0f);
                qq3Var.K.f(true, 0.0f);
                qq3Var.L.f(true, 0.0f);
                qq3Var.M.f(true, 1.0f);
                qq3Var.R0.f(true, 0.0f);
                qq3Var.e1 = 0L;
                qq3Var.Q0.f(true, 1.0f);
                qq3Var.O = 3;
                qq3Var.invalidate();
            }
            ub2 ub2Var = this.e0;
            if (ub2Var != null) {
                ub2Var.invalidate();
            }
            hp3 hp3Var2 = this.N;
            this.N = hp3Var;
            this.K.a(hp3Var, str, new rh((Object) this, (Object) hp3Var2, z, (Object) hp3Var, (byte) 4));
        }
    }

    public final void e() {
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.E0 = ofFloat;
        ofFloat.addUpdateListener(new fq3(this, (byte) 0));
        this.E0.setDuration(220L);
        this.E0.setInterpolator(i63.g);
        this.E0.start();
    }

    public final void f(long j, long j2) {
        qq3 qq3Var = this.s;
        if (qq3Var == null) {
            return;
        }
        if (qq3Var.O == 3) {
            qq3Var.e1 = SystemClock.uptimeMillis() + j;
            qq3Var.f1 = Math.max(1L, j2);
            qq3Var.invalidate();
        }
        nm.i3(new hq3(this, (byte) 6), j + j2 + 60);
    }

    @Override // qr3
    public final void g(String str, String str2) {
        if (q()) {
            byte b = 0;
            if (!TextUtils.isEmpty(str)) {
                String z = z(str);
                if (this.R <= 0 || !z.isEmpty()) {
                    this.P = true;
                    this.I.e(this.L, -1, z);
                    this.P = false;
                }
            }
            wr3 wr3Var = this.I;
            Editable editableText = wr3Var.a.getEditableText();
            if (editableText != null) {
                wr3Var.d(editableText, editableText.length());
            }
            e eVar = this.f;
            vy1 vy1Var = eVar.a.I0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && vy1Var != null) {
                inputMethodManager.restartInput(vy1Var);
            }
            this.J = null;
            if (str2 != null) {
                ug4.b("Dictation: stopped with error: ".concat(str2));
            }
            if (y() <= 0 && (this.R <= 0 || eVar.a.I0.getText().toString().trim().length() <= 0)) {
                h();
                P();
                this.w.setIsland(false);
                this.w.setSettings(false);
                this.w.setStopMode(false);
                H();
                K(0);
                eVar.b();
                return;
            }
            K(3);
            eVar.b();
            this.L = 0;
            this.s.setCancelShown(false);
            if (!this.s0) {
                e();
            }
            this.s.setHandOff(true);
            this.s.setRightMode(2);
            eVar.d(null);
            G(false);
            this.T = 0.0f;
            nm.i3(this.x0, 460L);
            this.w.setStopMode(false);
            this.w.e(fj6.M0(2131744745, null), false);
            vy1 vy1Var2 = eVar.a.I0;
            vy1Var2.setSelection(vy1Var2.length());
            if (!this.s0) {
                vy1Var2.requestFocus();
                nm.i3(new fd3((Object) vy1Var2, (byte) 21), 120L);
            }
            nm.i3(new hq3(this, b), 90L);
        }
    }

    public final void h() {
        nm.r(this.w0);
        qq3 qq3Var = this.s;
        if (qq3Var != null) {
            qq3Var.setStopIsland(false);
        }
        nm.r(this.x0);
        nm.r(this.o0);
        hq3 hq3Var = this.y0;
        nm.r(hq3Var);
        hq3 hq3Var2 = this.z0;
        nm.r(hq3Var2);
        qq3 qq3Var2 = this.s;
        qq3Var2.O0 = true;
        qq3Var2.U = false;
        SystemClock.uptimeMillis();
        if (qq3Var2.M0 == null) {
            Drawable mutate = qq3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            qq3Var2.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        qq3Var2.invalidate();
        if (!this.s0) {
            e();
        }
        G(false);
        this.T = 0.0f;
        nm.i3(hq3Var, 30L);
        nm.i3(hq3Var2, 310L);
    }

    @Override // qr3
    public final void i(String[] strArr, float[] fArr, int i) {
        er3 er3Var = this.w;
        if (er3Var != null) {
            er3Var.setDetected(d(strArr, fArr, i));
        }
    }

    public final void j() {
        in0 in0Var;
        an0 an0Var;
        e eVar = this.f;
        uwa uwaVar = eVar.a.e2;
        qq3 qq3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (qq3Var == null) {
            qq3 qq3Var2 = new qq3(context, this);
            this.s = qq3Var2;
            qq3Var2.setBorderColorSource(new gq3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        qq3 qq3Var3 = this.s;
        if (parent != uwaVar) {
            nm.F2(qq3Var3);
            uwaVar.addView(this.s, euh.e(-1, -1, 80));
        } else {
            qq3Var3.bringToFront();
        }
        qq3 qq3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        vx1 vx1Var = chatActivityEnterView.U0;
        a aVar = chatActivityEnterView.d1;
        qq3Var4.b = vx1Var;
        qq3Var4.c = aVar;
        qq3Var4.setBubbleProvider(new zd3((Object) this, (byte) 3));
        er3 er3Var = this.w;
        if (er3Var == null) {
            er3Var = new er3(context, this.n, this);
            this.w = er3Var;
        }
        ViewParent parent2 = er3Var.getParent();
        er3 er3Var2 = this.w;
        if (parent2 != uwaVar) {
            nm.F2(er3Var2);
            uwaVar.addView(this.w, euh.e(-1, -1, 80));
        } else {
            er3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = eVar.a;
        float f = ChatActivityEnterView.s9;
        ub2 I0 = chatActivityEnterView2.I0();
        ub2 ub2Var = this.e0;
        if (I0 != ub2Var) {
            if (ub2Var != null) {
                ub2Var.f = null;
            }
            this.e0 = I0;
            this.c0 = I0 != null ? new sn(I0, 0L, 380L, new i63(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = I0 != null ? new sn(I0, 1L, 300L, i63.g) : null;
        }
        ub2 ub2Var2 = this.e0;
        if (ub2Var2 != null) {
            ub2Var2.f = new gq3(this, (byte) 1);
            kn0 kn0Var = eVar.a.N1;
            if (kn0Var != null && (in0Var = ub2Var2.r) != null && (an0Var = in0Var.w) != null) {
                in0 c = kn0Var.c(this.w, an0Var, false);
                in0 c2 = kn0Var.c(this.w, this.e0.r.w, false);
                er3 er3Var3 = this.w;
                in0 c3 = kn0Var.c(er3Var3, this.e0.r.w, false);
                er3Var3.L = c;
                er3Var3.M = c2;
                er3Var3.N = c3;
                c.s(nm.M(18.0f));
                c2.s(nm.M(18.0f));
                c3.s(nm.M(18.0f));
                er3 er3Var4 = this.w;
                er3Var4.setGearGlass(kn0Var.c(er3Var4, this.e0.r.w, false));
                qq3 qq3Var5 = this.s;
                if (qq3Var5 != null) {
                    qq3Var5.setStopGlass(kn0Var.c(qq3Var5, new ach(), false));
                }
            }
        }
        vy1 vy1Var = eVar.a.I0;
        if (this.I == null) {
            wr3 wr3Var = new wr3(vy1Var);
            this.I = wr3Var;
            wr3Var.h = new gq3(this, (byte) 2);
            this.a = new fr3(vy1Var);
            vy1Var.addTextChangedListener(this.k0);
        }
        if (this.K == null) {
            this.K = new ip3(eVar.a.U);
        }
        Q();
    }

    @Override // qr3
    public final void k(float f) {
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
        qq3 qq3Var = this.s;
        if (qq3Var != null) {
            qq3Var.setLevel(f);
        }
        if (this.s0 && (recordCircle = (chatActivityEnterView = this.f.a).F2) != null && chatActivityEnterView.x3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override // qr3
    public final void l(String str) {
        C(-1, str);
    }

    public final void m() {
        rr3 rr3Var = this.J;
        if (rr3Var != null) {
            rr3Var.c();
        }
        this.J = null;
        ip3 ip3Var = this.K;
        if (ip3Var != null) {
            ip3Var.b();
        }
        if (q()) {
            h();
        }
        er3 er3Var = this.w;
        if (er3Var != null) {
            er3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.M = null;
        K(0);
        G(false);
        fr3 fr3Var = this.a;
        if (fr3Var != null) {
            fr3Var.c();
        }
        e eVar = this.f;
        ChatActivityEnterView chatActivityEnterView = eVar.a;
        chatActivityEnterView.I1 = 0L;
        chatActivityEnterView.J1 = null;
        qq3 qq3Var = this.s;
        if (qq3Var != null && qq3Var.getRightMode() == 3) {
            this.s.e();
        }
        wr3 wr3Var = this.I;
        if (wr3Var != null) {
            wr3Var.f(false);
        }
        F(false);
        H();
        eVar.b();
    }

    public final boolean n(RectF rectF) {
        in0 in0Var;
        ub2 ub2Var = this.e0;
        if (ub2Var == null || (in0Var = ub2Var.r) == null) {
            return false;
        }
        Rect rect = in0Var.V.m;
        if (rect.isEmpty()) {
            return false;
        }
        this.e0.getLocationInWindow(this.H);
        rectF.set(rect);
        rectF.offset(r3[0], r3[1]);
        return true;
    }

    public final boolean o() {
        return this.r != 0;
    }

    public final boolean p() {
        return this.s0 && this.r != 0;
    }

    public final boolean q() {
        byte b = this.r;
        return b == 1 || b == 2;
    }

    public final boolean t(float[] fArr) {
        vy1 vy1Var = this.f.a.I0;
        if (this.e0 == null || vy1Var == null || vy1Var.getLayout() == null) {
            return false;
        }
        this.e0.getLocationInWindow(this.F0);
        vy1Var.getLocationInWindow(this.G0);
        fArr[0] = (vy1Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - vy1Var.getScrollX();
        fArr[1] = (vy1Var.getTotalPaddingTop() + (r5[1] - r3[1])) - vy1Var.getScrollY();
        return true;
    }

    public final void u() {
        if (q()) {
            rr3 rr3Var = this.J;
            if (rr3Var != null) {
                rr3Var.c();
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
            h();
            F(false);
            this.w.setIsland(false);
            this.w.setSettings(false);
            this.w.setStopMode(false);
            H();
            K(0);
            eVar.b();
        }
    }

    public final void v() {
        if (this.r == 1) {
            nm.r(this.w0);
            K(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            rr3 rr3Var = this.J;
            if (rr3Var != null) {
                rr3Var.p();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(String str) {
        boolean z;
        Editable editable;
        long j;
        in0 in0Var;
        boolean c = rq3.c(yle.u0(yle.X5, this.n));
        boolean z2 = true;
        if (this.a != null && this.e0 != null) {
            float[] fArr = this.H0;
            if (t(fArr) && (in0Var = this.e0.r) != null) {
                if (!in0Var.V.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, rq3.e(c ? -7358721 : -15363160), c);
                    this.I.f(false);
                    e eVar = this.f;
                    if (!z) {
                        vy1 vy1Var = eVar.a.I0;
                        Editable text = vy1Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = vy1Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (vy1Var.getWidth() - vy1Var.getTotalPaddingLeft()) - vy1Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), vy1Var.getPaint(), width).setLineSpacing(vy1Var.getLineSpacingExtra(), vy1Var.getLineSpacingMultiplier()).setIncludePad(vy1Var.getIncludeFontPadding()).build().getLineCount();
                        i63 i63Var = fr3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        i63 i63Var2 = fr3.J;
                        ChatActivityEnterView chatActivityEnterView = eVar.a;
                        chatActivityEnterView.I1 = uptimeMillis + max;
                        chatActivityEnterView.J1 = i63Var2;
                        int min = Math.min(this.L, text.length());
                        this.P = true;
                        this.I.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        vy1Var.setSelection(text.length());
                        this.P = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(vy1Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        fr3 fr3Var = this.a;
                        this.a.H = new x40(this, min2, Math.min(fr3Var.h(((fr3Var.w + fr3Var.x) * 0.9f) + (fr3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (fr3Var.F * 1000.0f)), max), (byte) 3);
                        ub2 ub2Var = this.e0;
                        if (ub2Var != null) {
                            ub2Var.invalidate();
                        }
                        nm.i3(new hq3(this, (byte) 3), max + 32);
                        return;
                    }
                    f(0L, 240L);
                    vy1 vy1Var2 = eVar.a.I0;
                    Editable text2 = vy1Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.L, text2.length());
                        this.P = true;
                        this.I.a();
                        text2.replace(min3, text2.length(), str);
                        wr3 wr3Var = this.I;
                        int length = str.length() + min3;
                        Editable editableText = wr3Var.a.getEditableText();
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
                                        tr3 tr3Var = new tr3(j2 + 260, wr3Var.b, wr3Var.c);
                                        tr3Var.b = j2;
                                        editableText.setSpan(tr3Var, min3, i2, 33);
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
                            wr3Var.g();
                        }
                        this.a0 = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        ub2 ub2Var2 = this.e0;
                        if (ub2Var2 != null) {
                            ub2Var2.invalidate();
                        }
                        vy1Var2.setSelection(editable.length());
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

    public final int y() {
        Editable text = this.f.a.I0.getText();
        if (text == null) {
            return 0;
        }
        return Math.max(0, text.length() - Math.min(this.L, text.length()));
    }

    public final String z(String str) {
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
}
