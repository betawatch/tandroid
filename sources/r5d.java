// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class r5d {
    public static final int[] a = {xrb.ra, xrb.Vc, xrb.ee, xrb.Xc, xrb.Nd};
    public static final int[] b = {xrb.rb, xrb.Wc, xrb.jc, xrb.Yc, xrb.Tb};
    public static final int[] c = {xrb.ub, xrb.vb, xrb.wb};

    public static String a(trb trbVar, boolean z) {
        boolean a2 = trbVar != null ? trbVar.a() : xrb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = xrb.v(a2 ? -16777216 : -1, b(trbVar, z));
            int v0 = xrb.v0(iArr[1], trbVar);
            int v02 = xrb.v0(iArr[2], trbVar);
            int v03 = xrb.v0(iArr[3], trbVar);
            int v04 = xrb.v0(iArr[4], trbVar);
            int v05 = xrb.v0(xrb.Fi, trbVar);
            int v06 = xrb.v0(xrb.Ji, trbVar);
            int v2 = xrb.v(v, xrb.p1(0.1f, v04));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bg_color", c(v, v));
            jSONObject.put("text_color", c(v0, v));
            jSONObject.put("hint_color", c(v02, v));
            jSONObject.put("link_color", c(v03, v));
            jSONObject.put("button_color", c(v05, v));
            jSONObject.put("button_text_color", c(v06, v05));
            jSONObject.put("secondary_bg_color", c(v2, v));
            jSONObject.put("accent_text_color", c(v04, v));
            jSONObject.put("subtitle_text_color", c(v02, v));
            jSONObject.put("destructive_text_color", c(xrb.v0(xrb.p7, trbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(v04, v));
            jSONObject.put("section_separator_color", c(xrb.p1(0.12f, v0), v));
            jSONObject.put("header_bg_color", c(v2, v));
            jSONObject.put("bottom_bar_bg_color", c(v2, v));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(v04, v));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("colorScheme", a2 ? "dark" : "light");
            jSONObject3.put("params", jSONObject);
            jSONObject3.put("button", jSONObject2);
            jSONObject3.put("text", f());
            return jSONObject3.toString();
        } catch (Exception e) {
            ed4.g(e, true);
            return b00.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(trb trbVar, boolean z) {
        int v0 = xrb.v0(z ? b[0] : a[0], trbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((trbVar != null ? trbVar.j(i) : xrb.lm.get(i)) != 0) {
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = trbVar != null ? trbVar.j(i3) : xrb.lm.get(i3);
                    if (j != 0) {
                        int red2 = Color.red(j) + red;
                        int green2 = Color.green(j) + green;
                        i2++;
                        blue = Color.blue(j) + blue;
                        green = green2;
                        red = red2;
                    }
                }
                return Color.argb(Color.alpha(v0), red / i2, green / i2, blue / i2);
            }
        }
        return v0;
    }

    public static String c(int i, int i2) {
        int v = xrb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return b00.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(trb trbVar, boolean z) {
        int i = (trbVar == null ? !xrb.I.o() : !trbVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + xrb.v0(i2, trbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (trbVar != null ? trbVar.j(i3) : xrb.lm.get(i3));
            }
        }
        int v0 = (((xrb.v0(xrb.p7, trbVar) + ((xrb.v0(xrb.Ji, trbVar) + ((xrb.v0(xrb.Fi, trbVar) + (i * 31)) * 31)) * 31)) * 31) + qia.S0) * 31;
        TextPaint textPaint = xrb.o2;
        return dq9.k0() + ((v0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", qia.S0);
        TextPaint textPaint = xrb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(dq9.k0() / hl.p) + "px");
        return jSONObject;
    }
}
