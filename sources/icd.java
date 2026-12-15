// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class icd {
    public static final int[] a = {gyb.la, gyb.Pc, gyb.Yd, gyb.Rc, gyb.Hd};
    public static final int[] b = {gyb.lb, gyb.Qc, gyb.dc, gyb.Sc, gyb.Nb};
    public static final int[] c = {gyb.ob, gyb.pb, gyb.qb};

    public static String a(cyb cybVar, boolean z) {
        boolean a2 = cybVar != null ? cybVar.a() : gyb.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = gyb.s(a2 ? -16777216 : -1, b(cybVar, z));
            int u0 = gyb.u0(iArr[1], cybVar);
            int u02 = gyb.u0(iArr[2], cybVar);
            int u03 = gyb.u0(iArr[3], cybVar);
            int u04 = gyb.u0(iArr[4], cybVar);
            int u05 = gyb.u0(gyb.xi, cybVar);
            int u06 = gyb.u0(gyb.Bi, cybVar);
            int s2 = gyb.s(s, gyb.p1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(gyb.u0(gyb.j7, cybVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(gyb.p1(0.12f, u0), s));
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

    public static int b(cyb cybVar, boolean z) {
        int u0 = gyb.u0(z ? b[0] : a[0], cybVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((cybVar != null ? cybVar.k(i) : gyb.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = cybVar != null ? cybVar.k(i3) : gyb.dm.get(i3);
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
        int s = gyb.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return o40.l(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(cyb cybVar, boolean z) {
        int i = (cybVar == null ? !gyb.I.o() : !cybVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + gyb.u0(i2, cybVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (cybVar != null ? cybVar.k(i3) : gyb.dm.get(i3));
            }
        }
        int u0 = (((gyb.u0(gyb.j7, cybVar) + ((gyb.u0(gyb.Bi, cybVar) + ((gyb.u0(gyb.xi, cybVar) + (i * 31)) * 31)) * 31)) * 31) + joa.S0) * 31;
        TextPaint textPaint = gyb.i2;
        return mv9.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", joa.S0);
        TextPaint textPaint = gyb.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(mv9.k0() / bm.p) + "px");
        return jSONObject;
    }
}
