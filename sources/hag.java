// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class hag {
    public static final int[] a = {ave.la, ave.Pc, ave.Yd, ave.Rc, ave.Hd};
    public static final int[] b = {ave.lb, ave.Qc, ave.dc, ave.Sc, ave.Nb};
    public static final int[] c = {ave.ob, ave.pb, ave.qb};

    public static String a(wue wueVar, boolean z) {
        boolean a2 = wueVar != null ? wueVar.a() : ave.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = ave.s(a2 ? -16777216 : -1, b(wueVar, z));
            int u0 = ave.u0(iArr[1], wueVar);
            int u02 = ave.u0(iArr[2], wueVar);
            int u03 = ave.u0(iArr[3], wueVar);
            int u04 = ave.u0(iArr[4], wueVar);
            int u05 = ave.u0(ave.xi, wueVar);
            int u06 = ave.u0(ave.Bi, wueVar);
            int s2 = ave.s(s, ave.q1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(ave.u0(ave.j7, wueVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(ave.q1(0.12f, u0), s));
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
            qe4.g(e, true);
            return c50.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(wue wueVar, boolean z) {
        int u0 = ave.u0(z ? b[0] : a[0], wueVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((wueVar != null ? wueVar.j(i) : ave.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = wueVar != null ? wueVar.j(i3) : ave.dm.get(i3);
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
        int s = ave.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return c50.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(wue wueVar, boolean z) {
        int i = (wueVar == null ? !ave.I.o() : !wueVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + ave.u0(i2, wueVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (wueVar != null ? wueVar.j(i3) : ave.dm.get(i3));
            }
        }
        int u0 = (((ave.u0(ave.j7, wueVar) + ((ave.u0(ave.Bi, wueVar) + ((ave.u0(ave.xi, wueVar) + (i * 31)) * 31)) * 31)) * 31) + oia.S0) * 31;
        TextPaint textPaint = ave.i2;
        return fq9.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", oia.S0);
        TextPaint textPaint = ave.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(fq9.k0() / pm.p) + "px");
        return jSONObject;
    }
}
