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
import android.util.Log;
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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ho3 implements hp3 {
    public static final q53 J0 = new q53(0.3d, 0.0d, 0.2d, 1.0d);
    public static final String[] K0 = {"tinylid: no verdict yet"};
    public ValueAnimator B0;
    public np3 F;
    public gu1 F0;
    public ip3 G;
    public float G0;
    public hn3 H;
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
    public lm Z;
    public yo3 a;
    public long b;
    public bb2 b0;
    public float c;
    public float c0;
    public boolean d;
    public ValueAnimator d0;
    public lm e;
    public final d f;
    public boolean g0;
    public final Context h;
    public float[] i0;
    public float[] j0;
    public int k0;
    public String m0;
    public final atb n;
    public int o0;
    public boolean p0;
    public long q0;
    public long r0;
    public ko3 s;
    public long s0;
    public xo3 w;
    public LinearGradient x0;
    public boolean y0;
    public float z0;
    public byte r = 0;
    public final mo3 x = new mo3();
    public final RectF y = new RectF();
    public final int[] E = new int[2];
    public gn3 K = hn3.c;
    public String N = "";
    public long T = -100000;
    public final RectF a0 = new RectF();
    public int e0 = -6440822;
    public final jb3 f0 = new jb3((byte) 21);
    public final b7 h0 = new b7(this, 17);
    public final ao3 l0 = new ao3(this, 6);
    public final ao3 n0 = new ao3(this, 7);
    public final p1 t0 = new p1(this, 23);
    public final ao3 u0 = new ao3(this, 8);
    public final ao3 v0 = new ao3(this, 9);
    public final ao3 w0 = new ao3(this, 10);
    public final Matrix A0 = new Matrix();
    public final int[] C0 = new int[2];
    public final int[] D0 = new int[2];
    public final float[] E0 = new float[2];
    public final jr I0 = new jr(this, 2);

    public ho3(Context context, d dVar) {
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
        p31 Y = p31.Y();
        if (Y == null) {
            return;
        }
        if (tL_error == null) {
            Log.d("Dictation", "style request failed (no error from the server)");
        } else if ("AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) || "SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
            Y.I(R.raw.star_premium_2, ue6.M0(2131754986, null), gl.T2(ue6.M0(2131754987, null))).j();
        } else {
            Y.g0(tL_error, false);
        }
    }

    public static String L(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        sn3 N = DictationAsr.N(language);
        return (N == null || N.d(language).length < 2) ? t(str) : R(DictationAsr.j0(N, language));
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
            sb.append(i(str3));
        }
        String K02 = ue6.K0(sb.toString());
        if (!TextUtils.isEmpty(K02)) {
            return K02;
        }
        Locale locale = ue6.D0().y;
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
            sb3.append(i(split[i]));
        }
        return z ? sb2.toString() : sb3.toString();
    }

    public static String i(String str) {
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
        Arrays.sort(numArr, new qn3(fArr, (byte) 1));
        int min = Math.min(5, length);
        String[] strArr2 = new String[min + 1];
        strArr2[0] = m00.k(new StringBuilder("tinylid: "), i < 1000 ? pp1.n(i, " ms") : String.format(Locale.US, "%.1f s", Float.valueOf(i / 1000.0f)), " of speech");
        int i3 = 0;
        while (i3 < min) {
            int i4 = i3 + 1;
            strArr2[i4] = String.format(Locale.US, "%-6s %5.1f%%", strArr[numArr[i3].intValue()], Float.valueOf(fArr[numArr[i3].intValue()] * 100.0f));
            i3 = i4;
        }
        return strArr2;
    }

    public static String t(String str) {
        String language = Locale.forLanguageTag(str.replace('_', '-')).getLanguage();
        Locale locale = ue6.D0().y;
        String displayLanguage = locale != null ? new Locale(language).getDisplayLanguage(locale) : null;
        if (displayLanguage == null || displayLanguage.isEmpty() || displayLanguage.equalsIgnoreCase(language)) {
            String F0 = w8c.F0(language);
            return F0 != null ? F0 : language;
        }
        return displayLanguage.substring(0, 1).toUpperCase(locale) + displayLanguage.substring(1);
    }

    public static int x(int i, int i2, boolean z) {
        int i3 = i | (-16777216);
        int i4 = i2 | (-16777216);
        int i5 = i3;
        for (int i6 = 1; i6 <= 20 && yn2.g(i5, i4) < 4.5d; i6++) {
            i5 = yn2.f(i6 * 0.04f, i3, z ? -1 : -16777216);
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
        ip3 ip3Var;
        DictationAsr.c0(str);
        DictationAsr.t(DictationAsr.N(str));
        this.w.setLanguage(L(str));
        if (this.r != 1 || (ip3Var = this.G) == null) {
            return;
        }
        ip3Var.j(str);
    }

    public final void E() {
        Log.d("Dictation", "send from listening (" + z() + " chars)");
        ip3 ip3Var = this.G;
        if (ip3Var != null) {
            ip3Var.c();
        }
        this.G = null;
        gl.r(this.t0);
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
        iy1 iy1Var = this.f.a.F0;
        if (iy1Var == null || !z || iy1Var == null) {
            return;
        }
        iy1Var.invalidate();
    }

    public final void G(boolean z) {
        if (z) {
            this.b = 0L;
        }
        this.Y = z;
        bb2 bb2Var = this.b0;
        if (bb2Var != null) {
            bb2Var.invalidate();
        }
    }

    public final void H() {
        gu1 gu1Var;
        ov1 ov1Var = this.f.a.E3;
        jr1 jr1Var = ov1Var != null ? ov1Var.A0 : null;
        if (jr1Var == null || (gu1Var = this.F0) == null) {
            return;
        }
        if (gu1Var != jr1Var) {
            jr jrVar = this.I0;
            if (gu1Var != null) {
                gu1Var.t0(jrVar);
            }
            this.F0 = jr1Var;
            jr1Var.i(jrVar);
        }
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G0, 0.0f);
        this.H0 = ofFloat;
        ofFloat.addUpdateListener(new yn3(this, (byte) 2));
        this.H0.addListener(new rh2(this, (byte) 15));
        this.H0.setDuration(300L);
        this.H0.setInterpolator(q53.h);
        this.H0.start();
    }

    public final void I(float f, float f2) {
        ko3 ko3Var = this.s;
        if (ko3Var != null && (ko3Var.a1 != f || ko3Var.Z0 != f2)) {
            ko3Var.a1 = f;
            ko3Var.Z0 = f2;
            ko3Var.invalidate();
        }
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            if (xo3Var.m0 == f && xo3Var.l0 == f2) {
                return;
            }
            xo3Var.m0 = f;
            xo3Var.l0 = f2;
            xo3Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int i) {
        this.r = i;
        iy1 iy1Var = this.f.a.F0;
        if (iy1Var != null) {
            iy1Var.o1 = s();
        }
    }

    public final void M(boolean z) {
        String str;
        hn3 hn3Var;
        byte b = this.r;
        if (b == 1 || b == 2) {
            return;
        }
        this.p0 = z;
        if (b == 4 && (hn3Var = this.H) != null) {
            hn3Var.b();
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
        chatActivityEnterView.y2();
        Editable text = dVar.a.F0.getText();
        byte b2 = this.r;
        if (b2 == 3 || b2 == 4) {
            this.w.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
            H();
            np3 np3Var = this.F;
            if (np3Var != null) {
                np3Var.f(false);
            }
        }
        this.J = null;
        this.K = hn3.c;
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
        gl.r(this.l0);
        ao3 ao3Var = this.n0;
        DictationAsr.W(ao3Var);
        DictationAsr.i(ao3Var);
        Q(true);
        if (!z) {
            b(1.0f, 220L, q53.h);
        }
        gl.r(this.u0);
        ko3 ko3Var = this.s;
        float[] fArr = this.i0;
        int i = this.o0;
        ko3Var.getClass();
        boolean z2 = fArr != null;
        ko3Var.R = z2;
        if (z2) {
            ko3Var.S = fArr[0] - ko3Var.getLeft();
            ko3Var.T = fArr[1] - ko3Var.getTop();
            ko3Var.U.setColor(i);
        }
        ko3 ko3Var2 = this.s;
        float[] fArr2 = this.j0;
        int i2 = this.k0;
        int[] iArr = ko3Var2.o0;
        boolean z3 = fArr2 != null;
        ko3Var2.A0 = z3;
        if (z3) {
            ko3Var2.getLocationInWindow(iArr);
            ko3Var2.B0 = fArr2[0] - iArr[0];
            ko3Var2.C0 = fArr2[1] - iArr[1];
            ko3Var2.D0 = fArr2[2];
            ko3Var2.E0 = i2;
            ko3Var2.F0 = 0L;
            Drawable drawable = ko3Var2.J0;
            if (drawable == null) {
                drawable = ko3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
                ko3Var2.J0 = drawable;
            }
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        if (this.j0 == null) {
            str = "null";
        } else {
            str = ((int) this.j0[0]) + "," + ((int) this.j0[1]) + " r" + ((int) this.j0[2]);
        }
        Log.d("Dictation", "commit morph from circle ".concat(str));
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
        String f0 = DictationAsr.f0();
        this.w.setLanguage(f0 != null ? L(f0) : null);
        this.w.setDetected(DictationAsr.E() ? K0 : null);
        this.w.setSettings(true);
        long uptimeMillis = SystemClock.uptimeMillis();
        this.s0 = uptimeMillis;
        this.r0 = uptimeMillis;
        this.V = uptimeMillis;
        this.q0 = 0L;
        if (!z) {
            gl.e3(this.t0, 300L);
        }
        boolean z4 = fg7.e1().getInt("design_dictation_mode", 1) == 2;
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        this.G = new ip3(this.h, chatActivityEnterView2.R, chatActivityEnterView2.F3, z4, this);
        Log.d("Dictation", "start simulated=" + z4);
        ip3 ip3Var = this.G;
        ip3Var.h();
        gl.e3(new bi3(this, ip3Var, (byte) 17), (z4 || z) ? 120L : 420L);
    }

    public final ArrayList N() {
        n();
        ArrayList arrayList = new ArrayList();
        arrayList.add(hn3.c);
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
            ArrayList arrayList = no3.g;
            jb3 jb3Var = this.f0;
            if (!arrayList.contains(jb3Var)) {
                arrayList.add(jb3Var);
            }
        }
        try {
            wra wraVar = this.f.a.b2;
            if ((wraVar != null) && (backgroundImage = wraVar.getBackgroundImage()) != null) {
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
        int i3 = etb.d6;
        atb atbVar = this.n;
        int v0 = etb.v0(i3, atbVar);
        boolean c = mo3.c(v0);
        mo3 mo3Var = this.x;
        if (mo3Var.h != c) {
            mo3Var.h = c;
        }
        int i4 = etb.Pe;
        mo3.h(etb.v0(i4, atbVar));
        mo3Var.g(this.e0, etb.v0(i4, atbVar));
        int[] iArr = mo3Var.B;
        int i5 = iArr[0];
        int i6 = iArr[1];
        if (r15.e != i5 || r15.f != i6) {
            r15.e = i5;
            r15.f = i6;
            Arrays.fill(r15.g[0], (Object) null);
        }
        if (this.s != null) {
            int v02 = etb.v0(i4, atbVar) | (-16777216);
            ko3 ko3Var = this.s;
            int f = yn2.f(0.1f, v02, iArr[6]);
            int i7 = iArr[4];
            ko3Var.e1 = v02;
            ko3Var.f1 = f;
            ko3Var.g1 = i7;
            if (!ko3Var.p0) {
                ko3Var.q0 = v02;
                ko3Var.r0 = f;
                ko3Var.s0 = null;
                ko3Var.invalidate();
            }
            this.s.setDayIconBase(etb.v0(etb.Nl, atbVar));
        }
        this.x0 = null;
        bb2 bb2Var = this.b0;
        if (bb2Var != null) {
            bb2Var.invalidate();
        }
        ko3 ko3Var2 = this.s;
        if (ko3Var2 != null) {
            int i8 = etb.Nl;
            int v03 = etb.v0(i8, atbVar);
            int v04 = etb.v0(i4, atbVar);
            ko3Var2.d.setColor(v03);
            ko3Var2.e.setColor(v04);
            ko3Var2.f.setColor(v04);
            ko3Var2.invalidate();
            ko3 ko3Var3 = this.s;
            int v05 = etb.v0(i8, atbVar);
            Paint paint = ko3Var3.d0;
            Paint paint2 = ko3Var3.c0;
            ko3Var3.p0 = c;
            ko3Var3.q0 = c ? mo3.e(-13665281) : ko3Var3.e1;
            ko3Var3.r0 = c ? mo3.e(-7447553) : ko3Var3.f1;
            ko3Var3.s0 = null;
            ko3Var3.b0.setColor(c ? 1714435648 : -1493172225);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(gl.O(0.66f));
            paint2.setColor(c ? 654311423 : 436207616);
            paint.setColor(16777216);
            paint.setShadowLayer(gl.O(1.0f), 0.0f, gl.O(0.33333334f), c ? 1711276032 : 855638016);
            ko3Var3.e0.setColor(v05);
            ko3Var3.invalidate();
            this.s.setSendIconColor(etb.v0(etb.Tf, atbVar));
        }
        np3 np3Var = this.F;
        if (np3Var != null) {
            np3Var.c(x(etb.v0(i4, atbVar), v0, c), etb.v0(etb.Le, atbVar), c);
        }
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            xo3Var.f();
        }
    }

    public final void Q(boolean z) {
        String concat = !DictationAsr.L(new long[2]) ? null : " ".concat(ue6.a0(null, null, 2131744969, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))));
        if (z || !TextUtils.equals(concat, this.m0)) {
            this.m0 = concat;
            d dVar = this.f;
            if (concat == null) {
                dVar.d(ue6.M0(2131744954, null));
                return;
            }
            String M0 = ue6.M0(2131744968, null);
            ChatActivityEnterView chatActivityEnterView = dVar.a;
            chatActivityEnterView.W1("", true);
            iy1 iy1Var = chatActivityEnterView.F0;
            if (iy1Var != null) {
                CharSequence concat2 = TextUtils.concat(M0, concat);
                px pxVar = iy1Var.n1;
                if (pxVar == null) {
                    if (TextUtils.isEmpty(concat2)) {
                        return;
                    }
                    pxVar = new px(iy1Var);
                    iy1Var.n1 = pxVar;
                }
                pxVar.i(concat2, true);
            }
        }
    }

    @Override // hp3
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
            np3 np3Var = this.F;
            Editable editableText = np3Var.a.getEditableText();
            if (editableText != null) {
                np3Var.d(editableText, editableText.length());
            }
            d dVar = this.f;
            iy1 iy1Var = dVar.a.F0;
            InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
            if (inputMethodManager != null && iy1Var != null) {
                inputMethodManager.restartInput(iy1Var);
            }
            this.G = null;
            if (str2 != null) {
                Log.d("Dictation", "stopped with error: ".concat(str2));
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
            gl.e3(this.u0, 460L);
            this.w.setStopMode(false);
            this.w.e(ue6.M0(2131744966, null), false);
            iy1 iy1Var2 = dVar.a.F0;
            iy1Var2.setSelection(iy1Var2.length());
            if (!this.p0) {
                iy1Var2.requestFocus();
                gl.e3(new ie3(iy1Var2, (byte) 18), 120L);
            }
            gl.e3(new ao3(this, b), 90L);
        }
    }

    public final void b(float f, long j, q53 q53Var) {
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new yn3(this, (byte) 1));
        this.d0.setDuration(j);
        this.d0.setInterpolator(q53Var);
        this.d0.start();
    }

    public final void c(gn3 gn3Var) {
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
            this.w.e(gn3Var.d ? ue6.M0(2131744965, null) : ue6.a0(null, null, 2131744978, gn3Var.a()), true);
            this.F.a();
            this.F.f(true);
            this.x.f();
            ko3 ko3Var = this.s;
            if (ko3Var != null) {
                ko3Var.R0 = SystemClock.uptimeMillis();
                ko3Var.setVisibility(0);
                ko3Var.y = true;
                ko3Var.E = false;
                ko3Var.R = false;
                ko3Var.A0 = false;
                ko3Var.L0 = false;
                ko3Var.l0 = false;
                ko3Var.l1 = false;
                ko3Var.F.e(true, 1.0f);
                ko3Var.G.e(true, 0.0f);
                ko3Var.H.e(true, 0.0f);
                ko3Var.I.e(true, 0.0f);
                ko3Var.J.e(true, 1.0f);
                ko3Var.O0.e(true, 0.0f);
                ko3Var.b1 = 0L;
                ko3Var.N0.e(true, 1.0f);
                ko3Var.L = 3;
                ko3Var.invalidate();
            }
            bb2 bb2Var = this.b0;
            if (bb2Var != null) {
                bb2Var.invalidate();
            }
            gn3 gn3Var2 = this.K;
            this.K = gn3Var;
            this.H.a(gn3Var, str, new zf((Object) this, (Object) gn3Var2, z, (Object) gn3Var, (byte) 4));
        }
    }

    @Override // hp3
    public final void d(String[] strArr, float[] fArr, int i) {
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            xo3Var.setDetected(j(strArr, fArr, i));
        }
    }

    @Override // hp3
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
        ko3 ko3Var = this.s;
        if (ko3Var != null) {
            ko3Var.setLevel(f);
        }
        if (this.p0 && (recordCircle = (chatActivityEnterView = this.f.a).C2) != null && chatActivityEnterView.u3) {
            recordCircle.setAmplitude(f * 1800.0f);
        }
    }

    @Override // hp3
    public final void f(String str) {
        g(-1, str);
    }

    @Override // hp3
    public final void g(int i, String str) {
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

    @Override // hp3
    public final void h(String str) {
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            xo3Var.setLanguage(str == null ? null : L(str));
        }
    }

    public final void k() {
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B0 = ofFloat;
        ofFloat.addUpdateListener(new yn3(this, (byte) 0));
        this.B0.setDuration(220L);
        this.B0.setInterpolator(q53.g);
        this.B0.start();
    }

    public final void l(long j, long j2) {
        ko3 ko3Var = this.s;
        if (ko3Var == null) {
            return;
        }
        if (ko3Var.L == 3) {
            ko3Var.b1 = SystemClock.uptimeMillis() + j;
            ko3Var.c1 = Math.max(1L, j2);
            ko3Var.invalidate();
        }
        gl.e3(new ao3(this, (byte) 5), j + j2 + 60);
    }

    public final void m() {
        gl.r(this.t0);
        ko3 ko3Var = this.s;
        if (ko3Var != null) {
            ko3Var.setStopIsland(false);
        }
        gl.r(this.u0);
        gl.r(this.l0);
        ao3 ao3Var = this.v0;
        gl.r(ao3Var);
        ao3 ao3Var2 = this.w0;
        gl.r(ao3Var2);
        ko3 ko3Var2 = this.s;
        ko3Var2.L0 = true;
        ko3Var2.R = false;
        SystemClock.uptimeMillis();
        if (ko3Var2.J0 == null) {
            Drawable mutate = ko3Var2.getResources().getDrawable(R.drawable.input_mic_pressed).mutate();
            ko3Var2.J0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        ko3Var2.invalidate();
        if (!this.p0) {
            k();
        }
        G(false);
        this.Q = 0.0f;
        gl.e3(ao3Var, 30L);
        gl.e3(ao3Var2, 310L);
    }

    public final void n() {
        ul0 ul0Var;
        ml0 ml0Var;
        d dVar = this.f;
        wra wraVar = dVar.a.b2;
        ko3 ko3Var = this.s;
        Context context = this.h;
        byte b = 0;
        if (ko3Var == null) {
            ko3 ko3Var2 = new ko3(context, this);
            this.s = ko3Var2;
            ko3Var2.setBorderColorSource(new zn3(this, b));
            this.s.setVisibility(8);
        }
        ViewParent parent = this.s.getParent();
        ko3 ko3Var3 = this.s;
        if (parent != wraVar) {
            gl.C2(ko3Var3);
            wraVar.addView(this.s, vxe.e(-1, -1, 80));
        } else {
            ko3Var3.bringToFront();
        }
        ko3 ko3Var4 = this.s;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        ix1 ix1Var = chatActivityEnterView.R0;
        a aVar = chatActivityEnterView.a1;
        ko3Var4.b = ix1Var;
        ko3Var4.c = aVar;
        ko3Var4.setBubbleProvider(new eo3(this, b));
        xo3 xo3Var = this.w;
        if (xo3Var == null) {
            xo3Var = new xo3(context, this.n, this);
            this.w = xo3Var;
        }
        ViewParent parent2 = xo3Var.getParent();
        xo3 xo3Var2 = this.w;
        if (parent2 != wraVar) {
            gl.C2(xo3Var2);
            wraVar.addView(this.w, vxe.e(-1, -1, 80));
        } else {
            xo3Var2.bringToFront();
        }
        ChatActivityEnterView chatActivityEnterView2 = dVar.a;
        int i = ChatActivityEnterView.X7;
        bb2 G0 = chatActivityEnterView2.G0();
        bb2 bb2Var = this.b0;
        if (G0 != bb2Var) {
            if (bb2Var != null) {
                bb2Var.f = null;
            }
            this.b0 = G0;
            this.Z = G0 != null ? new lm(G0, 0L, 380L, new q53(0.22d, 0.61d, 0.36d, 1.0d)) : null;
            this.e = G0 != null ? new lm(G0, 1L, 300L, q53.g) : null;
        }
        bb2 bb2Var2 = this.b0;
        if (bb2Var2 != null) {
            bb2Var2.f = new zn3(this, (byte) 1);
            wl0 wl0Var = dVar.a.K1;
            if (wl0Var != null && (ul0Var = bb2Var2.r) != null && (ml0Var = ul0Var.w) != null) {
                ul0 c = wl0Var.c(this.w, ml0Var, false);
                ul0 c2 = wl0Var.c(this.w, this.b0.r.w, false);
                xo3 xo3Var3 = this.w;
                ul0 c3 = wl0Var.c(xo3Var3, this.b0.r.w, false);
                xo3Var3.I = c;
                xo3Var3.J = c2;
                xo3Var3.K = c3;
                c.s(gl.M(18.0f));
                c2.s(gl.M(18.0f));
                c3.s(gl.M(18.0f));
                xo3 xo3Var4 = this.w;
                xo3Var4.setGearGlass(wl0Var.c(xo3Var4, this.b0.r.w, false));
                ko3 ko3Var5 = this.s;
                if (ko3Var5 != null) {
                    ko3Var5.setStopGlass(wl0Var.c(ko3Var5, new nge(), false));
                }
            }
        }
        iy1 iy1Var = dVar.a.F0;
        if (this.F == null) {
            np3 np3Var = new np3(iy1Var);
            this.F = np3Var;
            np3Var.h = new zn3(this, (byte) 2);
            this.a = new yo3(iy1Var);
            iy1Var.addTextChangedListener(this.h0);
        }
        if (this.H == null) {
            this.H = new hn3(dVar.a.R);
        }
        P();
    }

    public final void o() {
        ip3 ip3Var = this.G;
        if (ip3Var != null) {
            ip3Var.c();
        }
        this.G = null;
        hn3 hn3Var = this.H;
        if (hn3Var != null) {
            hn3Var.b();
        }
        if (s()) {
            m();
        }
        xo3 xo3Var = this.w;
        if (xo3Var != null) {
            xo3Var.a();
            this.w.setIsland(false);
            this.w.setRevert(false);
            this.w.setSettings(false);
        }
        this.J = null;
        J(0);
        G(false);
        yo3 yo3Var = this.a;
        if (yo3Var != null) {
            yo3Var.c();
        }
        d dVar = this.f;
        ChatActivityEnterView chatActivityEnterView = dVar.a;
        chatActivityEnterView.F1 = 0L;
        chatActivityEnterView.G1 = null;
        ko3 ko3Var = this.s;
        if (ko3Var != null && ko3Var.getRightMode() == 3) {
            this.s.e();
        }
        np3 np3Var = this.F;
        if (np3Var != null) {
            np3Var.f(false);
        }
        F(false);
        H();
        dVar.b();
    }

    public final boolean p(RectF rectF) {
        ul0 ul0Var;
        bb2 bb2Var = this.b0;
        if (bb2Var == null || (ul0Var = bb2Var.r) == null) {
            return false;
        }
        Rect rect = ul0Var.S.m;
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
        iy1 iy1Var = this.f.a.F0;
        if (this.b0 == null || iy1Var == null || iy1Var.getLayout() == null) {
            return false;
        }
        this.b0.getLocationInWindow(this.C0);
        iy1Var.getLocationInWindow(this.D0);
        fArr[0] = (iy1Var.getTotalPaddingLeft() + (r5[0] - r3[0])) - iy1Var.getScrollX();
        fArr[1] = (iy1Var.getTotalPaddingTop() + (r5[1] - r3[1])) - iy1Var.getScrollY();
        return true;
    }

    public final void v() {
        if (s()) {
            ip3 ip3Var = this.G;
            if (ip3Var != null) {
                ip3Var.c();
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
            gl.r(this.t0);
            J(2);
            this.s.setStopIsland(false);
            this.s.setRightMode(1);
            this.s.setCancelShown(false);
            ip3 ip3Var = this.G;
            if (ip3Var != null) {
                ip3Var.m();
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
        ul0 ul0Var;
        boolean c = mo3.c(etb.v0(etb.d6, this.n));
        boolean z2 = true;
        if (this.a != null && this.b0 != null) {
            float[] fArr = this.E0;
            if (u(fArr) && (ul0Var = this.b0.r) != null) {
                if (!ul0Var.S.m.isEmpty()) {
                    float centerY = (r7.centerY() - fArr[1]) * 0.9f;
                    z = this.a.b((((r7.width() * (-0.35f)) + r7.left) - fArr[0]) + centerY, (((r7.width() * 1.35f) + r7.left) - fArr[0]) + centerY, mo3.e(c ? -7358721 : -15363160), c);
                    this.F.f(false);
                    d dVar = this.f;
                    if (!z) {
                        iy1 iy1Var = dVar.a.F0;
                        Editable text = iy1Var.getText();
                        if (text == null) {
                            return;
                        }
                        Layout layout = iy1Var.getLayout();
                        int lineCount = layout != null ? layout.getLineCount() : 1;
                        int width = (iy1Var.getWidth() - iy1Var.getTotalPaddingLeft()) - iy1Var.getTotalPaddingRight();
                        int lineCount2 = width <= 0 ? 1 : StaticLayout.Builder.obtain(str, 0, str.length(), iy1Var.getPaint(), width).setLineSpacing(iy1Var.getLineSpacingExtra(), iy1Var.getLineSpacingMultiplier()).setIncludePad(iy1Var.getIncludeFontPadding()).build().getLineCount();
                        q53 q53Var = yo3.J;
                        long max = Math.max(800L, Math.min(1200L, (Math.max(lineCount, lineCount2) * 70) + 700));
                        long uptimeMillis = SystemClock.uptimeMillis();
                        q53 q53Var2 = yo3.J;
                        ChatActivityEnterView chatActivityEnterView = dVar.a;
                        chatActivityEnterView.F1 = uptimeMillis + max;
                        chatActivityEnterView.G1 = q53Var2;
                        int min = Math.min(this.I, text.length());
                        this.M = true;
                        this.F.a();
                        BaseInputConnection.removeComposingSpans(text);
                        text.replace(min, text.length(), str);
                        iy1Var.setSelection(text.length());
                        this.M = false;
                        InputMethodManager inputMethodManager = (InputMethodManager) this.h.getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.restartInput(iy1Var);
                        }
                        this.a.a(max);
                        this.b = uptimeMillis + ((long) (max * 0.87f));
                        long min2 = Math.min(this.a.h(r0.w * 0.9f), max);
                        yo3 yo3Var = this.a;
                        this.a.H = new g30(this, min2, Math.min(yo3Var.h(((yo3Var.w + yo3Var.x) * 0.9f) + (yo3Var.b.getLayout() != null ? r5.getWidth() : 0.0f)) + ((long) (yo3Var.F * 1000.0f)), max), (byte) 3);
                        bb2 bb2Var = this.b0;
                        if (bb2Var != null) {
                            bb2Var.invalidate();
                        }
                        gl.e3(new ao3(this, (byte) 2), max + 32);
                        return;
                    }
                    l(0L, 240L);
                    iy1 iy1Var2 = dVar.a.F0;
                    Editable text2 = iy1Var2.getText();
                    if (text2 != null) {
                        int min3 = Math.min(this.I, text2.length());
                        this.M = true;
                        this.F.a();
                        text2.replace(min3, text2.length(), str);
                        np3 np3Var = this.F;
                        int length = str.length() + min3;
                        Editable editableText = np3Var.a.getEditableText();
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
                                        kp3 kp3Var = new kp3(j2 + 260, np3Var.b, np3Var.c);
                                        kp3Var.b = j2;
                                        editableText.setSpan(kp3Var, min3, i2, 33);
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
                            np3Var.g();
                        }
                        this.X = (j * str.split("\\s+").length) + SystemClock.uptimeMillis() + 375;
                        bb2 bb2Var2 = this.b0;
                        if (bb2Var2 != null) {
                            bb2Var2.invalidate();
                        }
                        iy1Var2.setSelection(editable.length());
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
