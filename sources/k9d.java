// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class k9d {
    public static final int[] a = {lvb.ra, lvb.Vc, lvb.ee, lvb.Xc, lvb.Nd};
    public static final int[] b = {lvb.rb, lvb.Wc, lvb.jc, lvb.Yc, lvb.Tb};
    public static final int[] c = {lvb.ub, lvb.vb, lvb.wb};

    public static String a(hvb hvbVar, boolean z) {
        boolean b2 = hvbVar != null ? hvbVar.b() : lvb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = lvb.v(b2 ? -16777216 : -1, b(hvbVar, z));
            int v0 = lvb.v0(iArr[1], hvbVar);
            int v02 = lvb.v0(iArr[2], hvbVar);
            int v03 = lvb.v0(iArr[3], hvbVar);
            int v04 = lvb.v0(iArr[4], hvbVar);
            int v05 = lvb.v0(lvb.Fi, hvbVar);
            int v06 = lvb.v0(lvb.Ji, hvbVar);
            int v2 = lvb.v(v, lvb.p1(0.1f, v04));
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
            jSONObject.put("destructive_text_color", c(lvb.v0(lvb.p7, hvbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(v04, v));
            jSONObject.put("section_separator_color", c(lvb.p1(0.12f, v0), v));
            jSONObject.put("header_bg_color", c(v2, v));
            jSONObject.put("bottom_bar_bg_color", c(v2, v));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(v04, v));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("colorScheme", b2 ? "dark" : "light");
            jSONObject3.put("params", jSONObject);
            jSONObject3.put("button", jSONObject2);
            jSONObject3.put("text", f());
            return jSONObject3.toString();
        } catch (Exception e) {
            ef4.g(e, true);
            return a10.k(new StringBuilder("{\"colorScheme\":\""), b2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(hvb hvbVar, boolean z) {
        int v0 = lvb.v0(z ? b[0] : a[0], hvbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((hvbVar != null ? hvbVar.k(i) : lvb.lm.get(i)) != 0) {
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = hvbVar != null ? hvbVar.k(i3) : lvb.lm.get(i3);
                    if (k != 0) {
                        int red2 = Color.red(k) + red;
                        int green2 = Color.green(k) + green;
                        i2++;
                        blue = Color.blue(k) + blue;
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
        int v = lvb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return a10.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(hvb hvbVar, boolean z) {
        int i = (hvbVar == null ? !lvb.I.o() : !hvbVar.b()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + lvb.v0(i2, hvbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (hvbVar != null ? hvbVar.k(i3) : lvb.lm.get(i3));
            }
        }
        int v0 = (((lvb.v0(lvb.p7, hvbVar) + ((lvb.v0(lvb.Ji, hvbVar) + ((lvb.v0(lvb.Fi, hvbVar) + (i * 31)) * 31)) * 31)) * 31) + tla.R0) * 31;
        TextPaint textPaint = lvb.o2;
        return ct9.k0() + ((v0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", tla.R0);
        TextPaint textPaint = lvb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(ct9.k0() / pl.p) + "px");
        return jSONObject;
    }
}
