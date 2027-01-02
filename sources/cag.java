// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class cag {
    public static final int[] a = {eve.la, eve.Pc, eve.Yd, eve.Rc, eve.Hd};
    public static final int[] b = {eve.lb, eve.Qc, eve.dc, eve.Sc, eve.Nb};
    public static final int[] c = {eve.ob, eve.pb, eve.qb};

    public static String a(ave aveVar, boolean z) {
        boolean a2 = aveVar != null ? aveVar.a() : eve.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = eve.s(a2 ? -16777216 : -1, b(aveVar, z));
            int u0 = eve.u0(iArr[1], aveVar);
            int u02 = eve.u0(iArr[2], aveVar);
            int u03 = eve.u0(iArr[3], aveVar);
            int u04 = eve.u0(iArr[4], aveVar);
            int u05 = eve.u0(eve.xi, aveVar);
            int u06 = eve.u0(eve.Bi, aveVar);
            int s2 = eve.s(s, eve.q1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(eve.u0(eve.j7, aveVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(eve.q1(0.12f, u0), s));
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
            xc4.g(e, true);
            return b50.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(ave aveVar, boolean z) {
        int u0 = eve.u0(z ? b[0] : a[0], aveVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((aveVar != null ? aveVar.j(i) : eve.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = aveVar != null ? aveVar.j(i3) : eve.dm.get(i3);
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
        int s = eve.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return b50.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(ave aveVar, boolean z) {
        int i = (aveVar == null ? !eve.I.o() : !aveVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + eve.u0(i2, aveVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (aveVar != null ? aveVar.j(i3) : eve.dm.get(i3));
            }
        }
        int u0 = (((eve.u0(eve.j7, aveVar) + ((eve.u0(eve.Bi, aveVar) + ((eve.u0(eve.xi, aveVar) + (i * 31)) * 31)) * 31)) * 31) + yda.S0) * 31;
        TextPaint textPaint = eve.i2;
        return yl9.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", yda.S0);
        TextPaint textPaint = eve.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(yl9.k0() / pm.p) + "px");
        return jSONObject;
    }
}
