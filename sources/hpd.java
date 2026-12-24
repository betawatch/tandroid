// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class hpd {
    public static final int[] a = {l8c.la, l8c.Pc, l8c.Yd, l8c.Rc, l8c.Hd};
    public static final int[] b = {l8c.lb, l8c.Qc, l8c.dc, l8c.Sc, l8c.Nb};
    public static final int[] c = {l8c.ob, l8c.pb, l8c.qb};

    public static String a(h8c h8cVar, boolean z) {
        boolean a2 = h8cVar != null ? h8cVar.a() : l8c.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = l8c.s(a2 ? -16777216 : -1, b(h8cVar, z));
            int u0 = l8c.u0(iArr[1], h8cVar);
            int u02 = l8c.u0(iArr[2], h8cVar);
            int u03 = l8c.u0(iArr[3], h8cVar);
            int u04 = l8c.u0(iArr[4], h8cVar);
            int u05 = l8c.u0(l8c.xi, h8cVar);
            int u06 = l8c.u0(l8c.Bi, h8cVar);
            int s2 = l8c.s(s, l8c.q1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(l8c.u0(l8c.j7, h8cVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(l8c.q1(0.12f, u0), s));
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
            tk4.g(e, true);
            return y50.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(h8c h8cVar, boolean z) {
        int u0 = l8c.u0(z ? b[0] : a[0], h8cVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((h8cVar != null ? h8cVar.j(i) : l8c.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = h8cVar != null ? h8cVar.j(i3) : l8c.dm.get(i3);
                    if (j != 0) {
                        int red2 = Color.red(j) + red;
                        int green2 = Color.green(j) + green;
                        i2++;
                        blue = Color.blue(j) + blue;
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
        int s = l8c.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return y50.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(h8c h8cVar, boolean z) {
        int i = (h8cVar == null ? !l8c.I.o() : !h8cVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + l8c.u0(i2, h8cVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (h8cVar != null ? h8cVar.j(i3) : l8c.dm.get(i3));
            }
        }
        int u0 = (((l8c.u0(l8c.j7, h8cVar) + ((l8c.u0(l8c.Bi, h8cVar) + ((l8c.u0(l8c.xi, h8cVar) + (i * 31)) * 31)) * 31)) * 31) + yxa.S0) * 31;
        TextPaint textPaint = l8c.i2;
        return z3a.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", yxa.S0);
        TextPaint textPaint = l8c.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(z3a.k0() / cn.p) + "px");
        return jSONObject;
    }
}
