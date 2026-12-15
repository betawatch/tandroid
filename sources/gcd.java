// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class gcd {
    public static final int[] a = {eyb.la, eyb.Pc, eyb.Yd, eyb.Rc, eyb.Hd};
    public static final int[] b = {eyb.lb, eyb.Qc, eyb.dc, eyb.Sc, eyb.Nb};
    public static final int[] c = {eyb.ob, eyb.pb, eyb.qb};

    public static String a(ayb aybVar, boolean z) {
        boolean a2 = aybVar != null ? aybVar.a() : eyb.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = eyb.s(a2 ? -16777216 : -1, b(aybVar, z));
            int u0 = eyb.u0(iArr[1], aybVar);
            int u02 = eyb.u0(iArr[2], aybVar);
            int u03 = eyb.u0(iArr[3], aybVar);
            int u04 = eyb.u0(iArr[4], aybVar);
            int u05 = eyb.u0(eyb.xi, aybVar);
            int u06 = eyb.u0(eyb.Bi, aybVar);
            int s2 = eyb.s(s, eyb.p1(0.1f, u04));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bg_color", c(s, s));
            jSONObject.put("text_color", c(u0, s));
            jSONObject.put("hint_color", c(u02, s));
            jSONObject.put("link_color", c(u03, s));
            jSONObject.put("button_color", c(u05, s));
            jSONObject.put("button_text_color", c(u06, u05));
            jSONObject.put("secondary_bg_color", c(s2, s));
            jSONObject.put("accent_text_color", c(u04, s));
            jSONObject.put("subtitle_text_color", c(u02, s));
            jSONObject.put("destructive_text_color", c(eyb.u0(eyb.j7, aybVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(eyb.p1(0.12f, u0), s));
            jSONObject.put("header_bg_color", c(s2, s));
            jSONObject.put("bottom_bar_bg_color", c(s2, s));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(u04, s));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("colorScheme", a2 ? "dark" : "light");
            jSONObject3.put("params", jSONObject);
            jSONObject3.put("button", jSONObject2);
            jSONObject3.put("text", f());
            return jSONObject3.toString();
        } catch (Exception e) {
            cg4.g(e, true);
            return o40.l(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(ayb aybVar, boolean z) {
        int u0 = eyb.u0(z ? b[0] : a[0], aybVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((aybVar != null ? aybVar.k(i) : eyb.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = aybVar != null ? aybVar.k(i3) : eyb.dm.get(i3);
                    if (k != 0) {
                        int red2 = Color.red(k) + red;
                        int green2 = Color.green(k) + green;
                        i2++;
                        blue = Color.blue(k) + blue;
                        green = green2;
                        red = red2;
                    }
                }
                return Color.argb(Color.alpha(u0), red / i2, green / i2, blue / i2);
            }
        }
        return u0;
    }

    public static String c(int i, int i2) {
        int s = eyb.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return o40.l(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(ayb aybVar, boolean z) {
        int i = (aybVar == null ? !eyb.I.o() : !aybVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + eyb.u0(i2, aybVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (aybVar != null ? aybVar.k(i3) : eyb.dm.get(i3));
            }
        }
        int u0 = (((eyb.u0(eyb.j7, aybVar) + ((eyb.u0(eyb.Bi, aybVar) + ((eyb.u0(eyb.xi, aybVar) + (i * 31)) * 31)) * 31)) * 31) + hoa.S0) * 31;
        TextPaint textPaint = eyb.i2;
        return kv9.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", hoa.S0);
        TextPaint textPaint = eyb.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(kv9.k0() / bm.p) + "px");
        return jSONObject;
    }
}
