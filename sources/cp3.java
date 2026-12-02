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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class cp3 implements cq3 {
    public static final j63 J0 = new j63(0.3d, 0.0d, 0.2d, 1.0d);
    public static final String[] K0 = {"tinylid: no verdict yet"};
    public ValueAnimator B0;
    public iq3 F;
    public tu1 F0;
    public dq3 G;
    public float G0;
    public ao3 H;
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
    public tm Z;
    public sp3 a;
    public long b;
    public ob2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public tm e;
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
    public fp3 s;
    public long s0;
    public rp3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final gp3 x = new gp3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public zn3 K = ao3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final cc3 f0 = new cc3((byte) 21);
    public final b7 h0 = new b7(this, 17);
    public final vo3 l0 = new vo3(this, 6);
    public final vo3 n0 = new vo3(this, 7);
    public final p1 t0 = new p1(this, 23);
    public final vo3 u0 = new vo3(this, 8);
    public final vo3 v0 = new vo3(this, 9);
    public final vo3 w0 = new vo3(this, 10);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final wr I0 = new wr(this, 2);

    public cp3(Context context, d dVar) {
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
        b41 Y = b41.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            ve4.b("Dictation: style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, pf6.M0(2131754986, null), ol.T2(pf6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        lo3 R = DictationAsr.R(language);
        return (R == null || R.d(language).length < 2) ? t(str) : R(DictationAsr.q0(R, language));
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
        String K02 = pf6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = pf6.D0().y;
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
        Arrays.sort(numArr, new jo3(fArr, (byte) 1));
        int i3 = 0;
        while (i3 < 5 && i3 < length && fArr[numArr[i3].intValue()] > 0.0f) {
            i3++;
        }
        String[] strArr2 = new String[i3 + 1];
        strArr2[0] = z00.k(new StringBuilder("tinylid: "), i < 1000 ? cq1.n(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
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
        Locale locale = pf6.D0().y;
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
        for (int i6 = 1; i6 <= 20 && lo2.g(i5, i4) < 4.5d; i6++) {
            i5 = lo2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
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
        dq3 dq3Var;
        DictationAsr.h0(str);
        DictationAsr.t(DictationAsr.R(str), str);
        this.w.setLanguage(L(str));
        if (this.r != 1 || (dq3Var = this.G) == null) {
            return;
        }
        dq3Var.l(str);
    }

    public final void E() {
        ve4.b("Dictation: send from listening (" + z() + " chars)");
        dq3 dq3Var = this.G;
        if (dq3Var != null) {
            dq3Var.c();
        }
        this.G = null;
        ol.r(this.t0);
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
        vy1 vy1Var = this.f.a.F0;
        if (vy1Var == null || !z || vy1Var == null) {
            return;
        }
        vy1Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        ob2 ob2Var = this.b0;
        if (ob2Var != null) {
            ob2Var.invalidate();
        }
    }

    public final void H() {
        tu1 tu1Var;
        bw1 bw1Var = this.f.a.E3;
        wr1 wr1Var = bw1Var != null ? bw1Var.A0 : null;
        if (wr1Var == null || (tu1Var = this.F0) == null) {
            return;
        }
        if (tu1Var != wr1Var) {
            wr wrVar = this.I0;
            if (tu1Var != null) {
                tu1Var.t0(wrVar);
            }
            this.F0 = wr1Var;
            wr1Var.i(wrVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new to3(this, (byte) 2));
        this.H0.addListener(new ei2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(j63.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        fp3 fp3Var = this.s;
        if (fp3Var != null && (fp3Var.a1 != f || fp3Var.Z0 != f2)) {
            fp3Var.a1 = f;
            fp3Var.Z0 = f2;
            fp3Var.invalidate();
        }
        rp3 rp3Var = this.w;
        if (rp3Var != null) {
            if (rp3Var.m0 == f && rp3Var.l0 == f2) {
                return;
            }
            rp3Var.m0 = f;
            rp3Var.l0 = f2;
            rp3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i) {
        this.r = i;
        vy1 vy1Var = this.f.a.F0;
        if (vy1Var != null) {
            vy1Var.o1 = s();
        }
    }

    public final void M(boolean z) {
        String str;
        ao3 ao3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.p0 = z;
        if (b == 4 && (ao3Var = this.H) != null) {
            ao3Var.b();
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
        chatActivityEnterView.x2();
        Editable text = dVar.a.F0.getText();
        byte b2 = this.r;
        if (b2 == 3 || b2 == 4) {
            this.w.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
            H();
            iq3 iq3Var = this.F;
            if (iq3Var != null) {
                iq3Var.f(false);
            }
        }
        this.J = null;
        this.K = ao3.c;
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
        ol.r(this.l0);
        vo3 vo3Var = this.n0;
        DictationAsr.a0(vo3Var);
        DictationAsr.i(vo3Var);
        Q(true);
        if (!z) {
            b(1.0f, 220L, j63.h);
        }
        ol.r(this.u0);
        fp3 fp3Var = this.s;
        float[] fArr = this.i0;
        int i = this.o0;
        fp3Var.getClass();
        boolean z2 = fArr != null;
        fp3Var.R = z2;
        if (z2) {
            fp3Var.S = fArr[0] - fp3Var.getLeft();
            fp3Var.T = fArr[1] - fp3Var.getTop();
            fp3Var.U.setColor(i);
        }
        fp3 fp3Var2 = this.s;
        float[] fArr2 = this.j0;
        int i2 = this.k0;
        int[] iArr = fp3Var2.o0;
        boolean z3 = fArr2 != null;
        fp3Var2.A0 = z3;
        if (z3) {
            fp3Var2.getLocationInWindow(iArr);
            fp3Var2.B0 = fArr2[0] - iArr[0];
            fp3Var2.C0 = fArr2[1] - iArr[1];
            fp3Var2.D0 = fArr2[2];
            fp3Var2.E0 = i2;
            fp3Var2.F0 = 0L;
            Drawable drawable = fp3Var2.J0;
            if (drawable == null) {
                drawable = fp3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                fp3Var2.J0 = drawable;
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
        String l0 = DictationAsr.l0();
        this.w.setLanguage(l0 != null ? L(l0) : null);
        this.w.setDetected(DictationAsr.H() ? K0 : null);
        this.w.setSettings(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.s0 = uptimeMillis;
        this.r0 = uptimeMillis;
        this.V = uptimeMillis;
        this.q0 = 0L;
        if (!z) {
            ol.e3(this.t0, 300L);
        }
        boolean z4 = zg7.e1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        dq3 dq3Var = new dq3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
        this.G = dq3Var;
        dq3Var.z = true;
        ve4.b("Dictation: start simulated=" + z4);
        dq3 dq3Var2 = this.G;
        dq3Var2.i();
        ol.e3(new ui3(this, dq3Var2, (byte) 17), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ao3.c);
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
            ArrayList arrayList = hp3.g;
            cc3 cc3Var = this.f0;
            if (!arrayList.contains(cc3Var)) {
                arrayList.add(cc3Var);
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
        int i3 = xtb.d6;
        stb stbVar = this.n;
        int v0 = xtb.v0(i3, stbVar);
        boolean c = gp3.c(v0);
        gp3 gp3Var = this.x;
        if (gp3Var.h != c) {
            gp3Var.h = c;
        }
        int i4 = xtb.Pe;
        gp3.h(xtb.v0(i4, stbVar));
        gp3Var.g(this.e0, xtb.v0(i4, stbVar));
        int[] iArr = gp3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (m25.e != i5 || m25.f != i6) {
            m25.e = i5;
            m25.f = i6;
            Arrays.fill(m25.g[0], (Object) null);
        }
        if (this.s != null) {
            int v02 = xtb.v0(i4, stbVar) | (-16777216);
            fp3 fp3Var = this.s;
            int f = lo2.f(0.1f, v02, iArr[6]);
            int i7 = iArr[4];
            fp3Var.e1 = v02;
            fp3Var.f1 = f;
            fp3Var.g1 = i7;
            if (!fp3Var.p0) {
                fp3Var.q0 = v02;
                fp3Var.r0 = f;
                fp3Var.s0 = null;
                fp3Var.invalidate();
            }
            this.s.setDayIconBase(xtb.v0(xtb.Nl, stbVar));
        }
        this.x0 = null;
        ob2 ob2Var = this.b0;
        if (ob2Var != null) {
            ob2Var.invalidate();
        }
        fp3 fp3Var2 = this.s;
        if (fp3Var2 != null) {
            int i8 = xtb.Nl;
            int v03 = xtb.v0(i8, stbVar);
            int v04 = xtb.v0(i4, stbVar);
            fp3Var2.d.setColor(v03);
            fp3Var2.e.setColor(v04);
            fp3Var2.f.setColor(v04);
            fp3Var2.invalidate();
            fp3 fp3Var3 = this.s;
            int v05 = xtb.v0(i8, stbVar);
            Paint paint = fp3Var3.d0;
            Paint paint2 = fp3Var3.c0;
            fp3Var3.p0 = c;
            fp3Var3.q0 = c ? gp3.e(-13665281) : fp3Var3.e1;
            fp3Var3.r0 = c ? gp3.e(-7447553) : fp3Var3.f1;
            fp3Var3.s0 = null;
            fp3Var3.b0.setColor(c ? 1714435648 : -1493172225);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(ol.O(0.66f));
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(ol.O(1.0f), 0.0f, ol.O(0.33333334f), c ? 1711276032 : 855638016);
            fp3Var3.e0.setColor(v05);
            fp3Var3.invalidate();
            this.s.setSendIconColor(xtb.v0(xtb.Tf, stbVar));
        }
        iq3 iq3Var = this.F;
        if (iq3Var != null) {
            iq3Var.c(x(xtb.v0(i4, stbVar), v0, c), xtb.v0(xtb.Le, stbVar), c);
        }
        rp3 rp3Var = this.w;
        if (rp3Var != null) {
            rp3Var.f();
        }
    }

    public final void Q(boolean z) {
        String concat = !DictationAsr.P(new long[2]) ? null : " ".concat(pf6.a0(null, null, 2131744969, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(pf6.M0(2131744954, null));
                return;
            }
            String M0 = pf6.M0(2131744968, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.W1("", true);
            vy1 vy1Var = chatActivityEnterView.F0;
            if (vy1Var != null) {
                vy1Var.r(TextUtils.concat(M0, concat));
            }
        }
    }

    @Override // cq3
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
            iq3 iq3Var = this.F;
            Editable editableText = iq3Var.a.getEditableText();
            if (editableText != null) {
                iq3Var.d(editableText, editableText.length());
            }
            d dVar = this.f;
            vy1 vy1Var = dVar.a.F0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && vy1Var != null) {
                inputMethodManager.restartInput(vy1Var);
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
            ol.e3(this.u0, 460L);
            this.w.setStopMode(false);
            this.w.e(pf6.M0(2131744966, null), false);
            vy1 vy1Var2 = dVar.a.F0;
            vy1Var2.setSelection(vy1Var2.length());
            if (!this.p0) {
                vy1Var2.requestFocus();
                ol.e3(new bf3(vy1Var2, (byte) 17), 120L);
            }
            ol.e3(new vo3(this, b), 90L);
        }
    }

    public final void b(float f, long j, j63 j63Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new to3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(j63Var);
        this.d0.start();
    }

    public final void c(zn3 zn3Var) {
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
            this.w.e(zn3Var.d ? pf6.M0(2131744965, null) : pf6.a0(null, null, 2131744978, zn3Var.a()), true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            fp3 fp3Var = this.s;
            if (fp3Var != null) {
                fp3Var.R0 = SystemClock.uptimeMillis();
                fp3Var.setVisibility(0);
                fp3Var.y = true;
                fp3Var.E = false;
                fp3Var.R = false;
                fp3Var.A0 = false;
                fp3Var.L0 = false;
                fp3Var.l0 = false;
                fp3Var.l1 = false;
                fp3Var.F.e(true, 1.0f);
                fp3Var.G.e(true, 0.0f);
                fp3Var.H.e(true, 0.0f);
                fp3Var.I.e(true, 0.0f);
                fp3Var.J.e(true, 1.0f);
                fp3Var.O0.e(true, 0.0f);
                fp3Var.b1 = 0L;
                fp3Var.N0.e(true, 1.0f);
                fp3Var.L = 3;
                fp3Var.invalidate();
            }
            ob2 ob2Var = this.b0;
            if (ob2Var != null) {
                ob2Var.invalidate();
            }
            zn3 zn3Var2 = this.K;
            this.K = zn3Var;
            this.H.a(zn3Var, str, new hg((Object) this, (Object) zn3Var2, z, (Object) zn3Var, (byte) 4));
        }
    }

    @Override // cq3
    public final void d(String[] strArr, float[] fArr, int i) {
        rp3 rp3Var = this.w;
        if (rp3Var != null) {
            rp3Var.setDetected(j(strArr, fArr, i));
        }
    }

    @Override // cq3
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
        fp3 fp3Var = this.s;
        if (fp3Var != null) {
            fp3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override // cq3
    public final void f(String str) {
        h(-1, str);
    }

    @Override // cq3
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

    @Override // cq3
    public final void i(String str) {
        rp3 rp3Var = this.w;
        if (rp3Var != null) {
            rp3Var.setLanguage(str == null ? null : L(str));
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new to3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(j63.g);
        this.B0.start();
    }

    public final void l(long j, long j2) {
        fp3 fp3Var = this.s;
        if (fp3Var == null) {
            return;
        }
        if (fp3Var.L == 3) {
            fp3Var.b1 = SystemClock.uptimeMillis() + j;
            fp3Var.c1 = Math.max(1L, j2);
            fp3Var.invalidate();
        }
        ol.e3(new vo3(this, (byte) 5), j + j2 + 60);
    }

    public final void m() {
        ol.r(this.t0);
        fp3 fp3Var = this.s;
        if (fp3Var != null) {
            fp3Var.setStopIsland(false);
        }
        ol.r(this.u0);
        ol.r(this.l0);
        vo3 vo3Var = this.v0;
        ol.r(vo3Var);
        vo3 vo3Var2 = this.w0;
        ol.r(vo3Var2);
        fp3 fp3Var2 = this.s;
        fp3Var2.L0 = true;
        fp3Var2.R = false;
        SystemClock.uptimeMillis();
        if (fp3Var2.J0 == null) {
            Drawable mutate = fp3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            fp3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        fp3Var2.invalidate();
        if (!this.p0) {
            k();
        }
        G(false);
        this.Q = 0.0f;
        ol.e3(vo3Var, 30L);
        ol.e3(vo3Var2, 310L);
    }

    public final void n() {
        gm0 gm0Var;
        yl0 yl0Var;
        d dVar = this.f;
        psa psaVar = dVar.a.b2;
        fp3 fp3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (fp3Var == null) {
            fp3 fp3Var2 = new fp3(context, this);
            this.s = fp3Var2;
            fp3Var2.setBorderColorSource(new uo3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        fp3 fp3Var3 = this.s;
        if (parent != psaVar) {
            ol.C2(fp3Var3);
            psaVar.addView(this.s, tye.e(-1, -1, 80));
        } else {
            fp3Var3.bringToFront();
        }
        fp3 fp3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        vx1 vx1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        fp3Var4.b = vx1Var;
        fp3Var4.c = aVar;
        fp3Var4.setBubbleProvider(new zo3(this, b));
        rp3 rp3Var = this.w;
        if (rp3Var == null) {
            rp3Var = new rp3(context, this.n, this);
            this.w = rp3Var;
        }
        ViewParent parent2 = rp3Var.getParent();
        rp3 rp3Var2 = this.w;
        if (parent2 != psaVar) {
            ol.C2(rp3Var2);
            psaVar.addView(this.w, tye.e(-1, -1, 80));
        } else {
            rp3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.Y7;
        ob2 G0 = chatActivityEnterView2.G0();
        ob2 ob2Var = this.b0;
        if (G0 != ob2Var) {
            if (ob2Var != null) {
                ob2Var.f = null;
            }
            this.b0 = G0;
            this.Z = G0 != null ? new tm(G0, 0L, 380L, new j63(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = G0 != null ? new tm(G0, 1L, 300L, j63.g) : null;
        }
        ob2 ob2Var2 = this.b0;
        if (ob2Var2 != null) {
            ob2Var2.f = new uo3(this, (byte) 1);
            im0 im0Var = dVar.a.K1;
            if (im0Var != null && (gm0Var = ob2Var2.r) != null && (yl0Var = gm0Var.w) != null) {
                gm0 c = im0Var.c(this.w, yl0Var, false);
                gm0 c2 = im0Var.c(this.w, this.b0.r.w, false);
                rp3 rp3Var3 = this.w;
                gm0 c3 = im0Var.c(rp3Var3, this.b0.r.w, false);
                rp3Var3.I = c;
                rp3Var3.J = c2;
                rp3Var3.K = c3;
                c.s(ol.M(18.0f));
                c2.s(ol.M(18.0f));
                c3.s(ol.M(18.0f));
                rp3 rp3Var4 = this.w;
                rp3Var4.setGearGlass(im0Var.c(rp3Var4, this.b0.r.w, false));
                fp3 fp3Var5 = this.s;
                if (fp3Var5 != null) {
                    fp3Var5.setStopGlass(im0Var.c(fp3Var5, new lhe(), false));
                }
            }
        }
        vy1 vy1Var = dVar.a.F0;
        if (this.F == null) {
            iq3 iq3Var = new iq3(vy1Var);
            this.F = iq3Var;
            iq3Var.h = new uo3(this, (byte) 2);
            this.a = new sp3(vy1Var);
            vy1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new ao3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        dq3 dq3Var = this.G;
        if (dq3Var != null) {
            dq3Var.c();
        }
        this.G = null;
        ao3 ao3Var = this.H;
        if (ao3Var != null) {
            ao3Var.b();
        }
        if (s()) {
            m();
        }
        rp3 rp3Var = this.w;
        if (rp3Var != null) {
            rp3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        sp3 sp3Var = this.a;
        if (sp3Var != null) {
            sp3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        fp3 fp3Var = this.s;
        if (fp3Var != null && fp3Var.getRightMode() == 3) {
            this.s.e();
        }
        iq3 iq3Var = this.F;
        if (iq3Var != null) {
            iq3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        gm0 gm0Var;
        ob2 ob2Var = this.b0;
        if (ob2Var == null || (gm0Var = ob2Var.r) == null) {
            return false;
        }
        Rect rect = gm0Var.S.m;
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
        vy1 vy1Var = this.f.a.F0;
        if (this.b0 == null || vy1Var == null || vy1Var.getLayout() == null) {
            return false;
        }
        this.b0.getLocationInWindow(this.C0);
        vy1Var.getLocationInWindow(this.D0);
        fArr[0] = (vy1Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - vy1Var.getScrollX();
        fArr[1] = (vy1Var.getTotalPaddingTop() + (r5[1] - r3[1])) - vy1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (s()) {
            dq3 dq3Var = this.G;
            if (dq3Var != null) {
                dq3Var.c();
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
            ol.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            dq3 dq3Var = this.G;
            if (dq3Var != null) {
                dq3Var.o();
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
        gm0 gm0Var;
        boolean c = gp3.c(xtb.v0(xtb.d6, this.n));
        boolean z2 = true;
        if (this.a != null && this.b0 != null) {
            float[] fArr = this.E0;
            if (u(fArr) && (gm0Var = this.b0.r) != null) {
                if (!gm0Var.S.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, gp3.e(c ? -7358721 : -15363160), c);
                    this.F.f(false);
                    d dVar = this.f;
                    if (!z) {
                        vy1 vy1Var = dVar.a.F0;
                        Editable text = vy1Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = vy1Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (vy1Var.getWidth() - vy1Var.getTotalPaddingLeft()) - vy1Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), vy1Var.getPaint(), width).setLineSpacing(vy1Var.getLineSpacingExtra(), vy1Var.getLineSpacingMultiplier()).setIncludePad(vy1Var.getIncludeFontPadding()).build().getLineCount();
                        j63 j63Var = sp3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        j63 j63Var2 = sp3.J;
                        ChatActivityEnterView chatActivityEnterView = dVar.a;
                        chatActivityEnterView.F1 = uptimeMillis + max;
                        chatActivityEnterView.G1 = j63Var2;
                        int min = Math.min(this.I, text.length());
                        this.M = true;
                        this.F.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        vy1Var.setSelection(text.length());
                        this.M = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(vy1Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        sp3 sp3Var = this.a;
                        this.a.H = new t30(this, min2, Math.min(sp3Var.h(((sp3Var.w + sp3Var.x) * 0.9f) + (sp3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (sp3Var.F * 1000.0f)), max), (byte) 3);
                        ob2 ob2Var = this.b0;
                        if (ob2Var != null) {
                            ob2Var.invalidate();
                        }
                        ol.e3(new vo3(this, (byte) 2), max + 32);
                        return;
                    }
                    l(0L, 240L);
                    vy1 vy1Var2 = dVar.a.F0;
                    Editable text2 = vy1Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.I, text2.length());
                        this.M = true;
                        this.F.a();
                        text2.replace(min3, text2.length(), str);
                        iq3 iq3Var = this.F;
                        int length = str.length() + min3;
                        Editable editableText = iq3Var.a.getEditableText();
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
                                        fq3 fq3Var = new fq3(j2 + 260, iq3Var.b, iq3Var.c);
                                        fq3Var.b = j2;
                                        editableText.setSpan(fq3Var, min3, i2, 33);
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
                            iq3Var.g();
                        }
                        this.X = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        ob2 ob2Var2 = this.b0;
                        if (ob2Var2 != null) {
                            ob2Var2.invalidate();
                        }
                        vy1Var2.setSelection(editable.length());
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
