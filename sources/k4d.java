// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class k4d {
    public static final int[] a = {brb.ra, brb.Vc, brb.ee, brb.Xc, brb.Nd};
    public static final int[] b = {brb.rb, brb.Wc, brb.jc, brb.Yc, brb.Tb};
    public static final int[] c = {brb.ub, brb.vb, brb.wb};

    public static String a(wqb wqbVar, boolean z) {
        boolean a2 = wqbVar != null ? wqbVar.a() : brb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = brb.v(a2 ? -16777216 : -1, b(wqbVar, z));
            int v0 = brb.v0(iArr[1], wqbVar);
            int v02 = brb.v0(iArr[2], wqbVar);
            int v03 = brb.v0(iArr[3], wqbVar);
            int v04 = brb.v0(iArr[4], wqbVar);
            int v05 = brb.v0(brb.Fi, wqbVar);
            int v06 = brb.v0(brb.Ji, wqbVar);
            int v2 = brb.v(v, brb.p1(0.1f, v04));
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
            jSONObject.put("destructive_text_color", c(brb.v0(brb.p7, wqbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(v04, v));
            jSONObject.put("section_separator_color", c(brb.p1(0.12f, v0), v));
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
            fd4.g(e, true);
            return b10.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(wqb wqbVar, boolean z) {
        int v0 = brb.v0(z ? b[0] : a[0], wqbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((wqbVar != null ? wqbVar.j(i) : brb.lm.get(i)) != 0) {
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = wqbVar != null ? wqbVar.j(i3) : brb.lm.get(i3);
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
        int v = brb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return b10.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(wqb wqbVar, boolean z) {
        int i = (wqbVar == null ? !brb.I.o() : !wqbVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + brb.v0(i2, wqbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (wqbVar != null ? wqbVar.j(i3) : brb.lm.get(i3));
            }
        }
        int v0 = (((brb.v0(brb.p7, wqbVar) + ((brb.v0(brb.Ji, wqbVar) + ((brb.v0(brb.Fi, wqbVar) + (i * 31)) * 31)) * 31)) * 31) + rha.S0) * 31;
        TextPaint textPaint = brb.o2;
        return fp9.i0() + ((v0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", rha.S0);
        TextPaint textPaint = brb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(fp9.i0() / hm.p) + "px");
        return jSONObject;
    }
}
