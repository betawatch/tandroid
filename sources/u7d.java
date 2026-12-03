// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class u7d {
    public static final int[] a = {wtb.ra, wtb.Vc, wtb.ee, wtb.Xc, wtb.Nd};
    public static final int[] b = {wtb.rb, wtb.Wc, wtb.jc, wtb.Yc, wtb.Tb};
    public static final int[] c = {wtb.ub, wtb.vb, wtb.wb};

    public static String a(rtb rtbVar, boolean z) {
        boolean b2 = rtbVar != null ? rtbVar.b() : wtb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = wtb.v(b2 ? -16777216 : -1, b(rtbVar, z));
            int v0 = wtb.v0(iArr[1], rtbVar);
            int v02 = wtb.v0(iArr[2], rtbVar);
            int v03 = wtb.v0(iArr[3], rtbVar);
            int v04 = wtb.v0(iArr[4], rtbVar);
            int v05 = wtb.v0(wtb.Fi, rtbVar);
            int v06 = wtb.v0(wtb.Ji, rtbVar);
            int v2 = wtb.v(v, wtb.p1(0.1f, v04));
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
            jSONObject.put("destructive_text_color", c(wtb.v0(wtb.p7, rtbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(v04, v));
            jSONObject.put("section_separator_color", c(wtb.p1(0.12f, v0), v));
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
            ue4.g(e, true);
            return z00.k(new StringBuilder("{\"colorScheme\":\""), b2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(rtb rtbVar, boolean z) {
        int v0 = wtb.v0(z ? b[0] : a[0], rtbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((rtbVar != null ? rtbVar.k(i) : wtb.lm.get(i)) != 0) {
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = rtbVar != null ? rtbVar.k(i3) : wtb.lm.get(i3);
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
        int v = wtb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return z00.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(rtb rtbVar, boolean z) {
        int i = (rtbVar == null ? !wtb.I.o() : !rtbVar.b()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + wtb.v0(i2, rtbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (rtbVar != null ? rtbVar.k(i3) : wtb.lm.get(i3));
            }
        }
        int v0 = (((wtb.v0(wtb.p7, rtbVar) + ((wtb.v0(wtb.Ji, rtbVar) + ((wtb.v0(wtb.Fi, rtbVar) + (i * 31)) * 31)) * 31)) * 31) + lka.R0) * 31;
        TextPaint textPaint = wtb.o2;
        return wr9.k0() + ((v0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", lka.R0);
        TextPaint textPaint = wtb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(wr9.k0() / ol.p) + "px");
        return jSONObject;
    }
}
