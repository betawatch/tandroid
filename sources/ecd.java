// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class ecd {
    public static final int[] a = {cyb.la, cyb.Pc, cyb.Yd, cyb.Rc, cyb.Hd};
    public static final int[] b = {cyb.lb, cyb.Qc, cyb.dc, cyb.Sc, cyb.Nb};
    public static final int[] c = {cyb.ob, cyb.pb, cyb.qb};

    public static String a(yxb yxbVar, boolean z) {
        boolean a2 = yxbVar != null ? yxbVar.a() : cyb.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = cyb.s(a2 ? -16777216 : -1, b(yxbVar, z));
            int u0 = cyb.u0(iArr[1], yxbVar);
            int u02 = cyb.u0(iArr[2], yxbVar);
            int u03 = cyb.u0(iArr[3], yxbVar);
            int u04 = cyb.u0(iArr[4], yxbVar);
            int u05 = cyb.u0(cyb.xi, yxbVar);
            int u06 = cyb.u0(cyb.Bi, yxbVar);
            int s2 = cyb.s(s, cyb.p1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(cyb.u0(cyb.j7, yxbVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(cyb.p1(0.12f, u0), s));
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
            bg4.g(e, true);
            return o40.l(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(yxb yxbVar, boolean z) {
        int u0 = cyb.u0(z ? b[0] : a[0], yxbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((yxbVar != null ? yxbVar.k(i) : cyb.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = yxbVar != null ? yxbVar.k(i3) : cyb.dm.get(i3);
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
        int s = cyb.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return o40.l(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(yxb yxbVar, boolean z) {
        int i = (yxbVar == null ? !cyb.I.o() : !yxbVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + cyb.u0(i2, yxbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (yxbVar != null ? yxbVar.k(i3) : cyb.dm.get(i3));
            }
        }
        int u0 = (((cyb.u0(cyb.j7, yxbVar) + ((cyb.u0(cyb.Bi, yxbVar) + ((cyb.u0(cyb.xi, yxbVar) + (i * 31)) * 31)) * 31)) * 31) + goa.S0) * 31;
        TextPaint textPaint = cyb.i2;
        return jv9.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", goa.S0);
        TextPaint textPaint = cyb.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(jv9.k0() / bm.p) + "px");
        return jSONObject;
    }
}
