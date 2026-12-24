// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class rfd {
    public static final int[] a = {p0c.la, p0c.Pc, p0c.Yd, p0c.Rc, p0c.Hd};
    public static final int[] b = {p0c.lb, p0c.Qc, p0c.dc, p0c.Sc, p0c.Nb};
    public static final int[] c = {p0c.ob, p0c.pb, p0c.qb};

    public static String a(k0c k0cVar, boolean z) {
        boolean a2 = k0cVar != null ? k0cVar.a() : p0c.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = p0c.s(a2 ? -16777216 : -1, b(k0cVar, z));
            int u0 = p0c.u0(iArr[1], k0cVar);
            int u02 = p0c.u0(iArr[2], k0cVar);
            int u03 = p0c.u0(iArr[3], k0cVar);
            int u04 = p0c.u0(iArr[4], k0cVar);
            int u05 = p0c.u0(p0c.xi, k0cVar);
            int u06 = p0c.u0(p0c.Bi, k0cVar);
            int s2 = p0c.s(s, p0c.p1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(p0c.u0(p0c.j7, k0cVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(p0c.p1(0.12f, u0), s));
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
            zf4.g(e, true);
            return o40.l(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(k0c k0cVar, boolean z) {
        int u0 = p0c.u0(z ? b[0] : a[0], k0cVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((k0cVar != null ? k0cVar.j(i) : p0c.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = k0cVar != null ? k0cVar.j(i3) : p0c.dm.get(i3);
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
        int s = p0c.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return o40.l(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(k0c k0cVar, boolean z) {
        int i = (k0cVar == null ? !p0c.I.o() : !k0cVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + p0c.u0(i2, k0cVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (k0cVar != null ? k0cVar.j(i3) : p0c.dm.get(i3));
            }
        }
        int u0 = (((p0c.u0(p0c.j7, k0cVar) + ((p0c.u0(p0c.Bi, k0cVar) + ((p0c.u0(p0c.xi, k0cVar) + (i * 31)) * 31)) * 31)) * 31) + hqa.T0) * 31;
        TextPaint textPaint = p0c.i2;
        return hx9.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", hqa.T0);
        TextPaint textPaint = p0c.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(hx9.k0() / bm.p) + "px");
        return jSONObject;
    }
}
