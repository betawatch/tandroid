// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class m8f {
    public static final int[] a = {ord.la, ord.Pc, ord.Yd, ord.Rc, ord.Hd};
    public static final int[] b = {ord.lb, ord.Qc, ord.dc, ord.Sc, ord.Nb};
    public static final int[] c = {ord.ob, ord.pb, ord.qb};

    public static String a(krd krdVar, boolean z) {
        boolean a2 = krdVar != null ? krdVar.a() : ord.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = ord.s(a2 ? -16777216 : -1, b(krdVar, z));
            int u0 = ord.u0(iArr[1], krdVar);
            int u02 = ord.u0(iArr[2], krdVar);
            int u03 = ord.u0(iArr[3], krdVar);
            int u04 = ord.u0(iArr[4], krdVar);
            int u05 = ord.u0(ord.xi, krdVar);
            int u06 = ord.u0(ord.Bi, krdVar);
            int s2 = ord.s(s, ord.q1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(ord.u0(ord.j7, krdVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(ord.q1(0.12f, u0), s));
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
            mk4.g(e, true);
            return w50.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(krd krdVar, boolean z) {
        int u0 = ord.u0(z ? b[0] : a[0], krdVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((krdVar != null ? krdVar.j(i) : ord.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = krdVar != null ? krdVar.j(i3) : ord.dm.get(i3);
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
        int s = ord.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return w50.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(krd krdVar, boolean z) {
        int i = (krdVar == null ? !ord.I.o() : !krdVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + ord.u0(i2, krdVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (krdVar != null ? krdVar.j(i3) : ord.dm.get(i3));
            }
        }
        int u0 = (((ord.u0(ord.j7, krdVar) + ((ord.u0(ord.Bi, krdVar) + ((ord.u0(ord.xi, krdVar) + (i * 31)) * 31)) * 31)) * 31) + pxa.S0) * 31;
        TextPaint textPaint = ord.i2;
        return s3a.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", pxa.S0);
        TextPaint textPaint = ord.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(s3a.k0() / an.p) + "px");
        return jSONObject;
    }
}
