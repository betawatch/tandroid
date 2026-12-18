// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class smd {
    public static final int[] a = {j6c.la, j6c.Pc, j6c.Yd, j6c.Rc, j6c.Hd};
    public static final int[] b = {j6c.lb, j6c.Qc, j6c.dc, j6c.Sc, j6c.Nb};
    public static final int[] c = {j6c.ob, j6c.pb, j6c.qb};

    public static String a(f6c f6cVar, boolean z) {
        boolean a2 = f6cVar != null ? f6cVar.a() : j6c.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = j6c.s(a2 ? -16777216 : -1, b(f6cVar, z));
            int u0 = j6c.u0(iArr[1], f6cVar);
            int u02 = j6c.u0(iArr[2], f6cVar);
            int u03 = j6c.u0(iArr[3], f6cVar);
            int u04 = j6c.u0(iArr[4], f6cVar);
            int u05 = j6c.u0(j6c.xi, f6cVar);
            int u06 = j6c.u0(j6c.Bi, f6cVar);
            int s2 = j6c.s(s, j6c.p1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(j6c.u0(j6c.j7, f6cVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(j6c.p1(0.12f, u0), s));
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
            pj4.g(e, true);
            return y40.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(f6c f6cVar, boolean z) {
        int u0 = j6c.u0(z ? b[0] : a[0], f6cVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((f6cVar != null ? f6cVar.k(i) : j6c.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = f6cVar != null ? f6cVar.k(i3) : j6c.dm.get(i3);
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
        int s = j6c.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return y40.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(f6c f6cVar, boolean z) {
        int i = (f6cVar == null ? !j6c.I.o() : !f6cVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + j6c.u0(i2, f6cVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (f6cVar != null ? f6cVar.k(i3) : j6c.dm.get(i3));
            }
        }
        int u0 = (((j6c.u0(j6c.j7, f6cVar) + ((j6c.u0(j6c.Bi, f6cVar) + ((j6c.u0(j6c.xi, f6cVar) + (i * 31)) * 31)) * 31)) * 31) + hwa.S0) * 31;
        TextPaint textPaint = j6c.i2;
        return j2a.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", hwa.S0);
        TextPaint textPaint = j6c.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(j2a.k0() / cm.p) + "px");
        return jSONObject;
    }
}
