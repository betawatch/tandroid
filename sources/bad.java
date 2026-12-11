// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class bad {
    public static final int[] a = {jwb.ra, jwb.Vc, jwb.ee, jwb.Xc, jwb.Nd};
    public static final int[] b = {jwb.rb, jwb.Wc, jwb.jc, jwb.Yc, jwb.Tb};
    public static final int[] c = {jwb.ub, jwb.vb, jwb.wb};

    public static String a(ewb ewbVar, boolean z) {
        boolean b2 = ewbVar != null ? ewbVar.b() : jwb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = jwb.v(b2 ? -16777216 : -1, b(ewbVar, z));
            int w0 = jwb.w0(iArr[1], ewbVar);
            int w02 = jwb.w0(iArr[2], ewbVar);
            int w03 = jwb.w0(iArr[3], ewbVar);
            int w04 = jwb.w0(iArr[4], ewbVar);
            int w05 = jwb.w0(jwb.Di, ewbVar);
            int w06 = jwb.w0(jwb.Hi, ewbVar);
            int v2 = jwb.v(v, jwb.r1(0.1f, w04));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bg_color", c(v, v));
            jSONObject.put("text_color", c(w0, v));
            jSONObject.put("hint_color", c(w02, v));
            jSONObject.put("link_color", c(w03, v));
            jSONObject.put("button_color", c(w05, v));
            jSONObject.put("button_text_color", c(w06, w05));
            jSONObject.put("secondary_bg_color", c(v2, v));
            jSONObject.put("accent_text_color", c(w04, v));
            jSONObject.put("subtitle_text_color", c(w02, v));
            jSONObject.put("destructive_text_color", c(jwb.w0(jwb.p7, ewbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(w04, v));
            jSONObject.put("section_separator_color", c(jwb.r1(0.12f, w0), v));
            jSONObject.put("header_bg_color", c(v2, v));
            jSONObject.put("bottom_bar_bg_color", c(v2, v));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(w04, v));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("colorScheme", b2 ? "dark" : "light");
            jSONObject3.put("params", jSONObject);
            jSONObject3.put("button", jSONObject2);
            jSONObject3.put("text", f());
            return jSONObject3.toString();
        } catch (Exception e) {
            lf4.g(e, true);
            return j10.k(new StringBuilder("{\"colorScheme\":\""), b2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(ewb ewbVar, boolean z) {
        int w0 = jwb.w0(z ? b[0] : a[0], ewbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((ewbVar != null ? ewbVar.l(i) : jwb.jm.get(i)) != 0) {
                int red = Color.red(w0);
                int green = Color.green(w0);
                int blue = Color.blue(w0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int l = ewbVar != null ? ewbVar.l(i3) : jwb.jm.get(i3);
                    if (l != 0) {
                        int red2 = Color.red(l) + red;
                        int green2 = Color.green(l) + green;
                        i2++;
                        blue = Color.blue(l) + blue;
                        green = green2;
                        red = red2;
                    }
                }
                return Color.argb(Color.alpha(w0), red / i2, green / i2, blue / i2);
            }
        }
        return w0;
    }

    public static String c(int i, int i2) {
        int v = jwb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return j10.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(ewb ewbVar, boolean z) {
        int i = (ewbVar == null ? !jwb.I.o() : !ewbVar.b()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + jwb.w0(i2, ewbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (ewbVar != null ? ewbVar.l(i3) : jwb.jm.get(i3));
            }
        }
        int w0 = (((jwb.w0(jwb.p7, ewbVar) + ((jwb.w0(jwb.Hi, ewbVar) + ((jwb.w0(jwb.Di, ewbVar) + (i * 31)) * 31)) * 31)) * 31) + uma.R0) * 31;
        TextPaint textPaint = jwb.o2;
        return au9.k0() + ((w0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", uma.R0);
        TextPaint textPaint = jwb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(au9.k0() / am.p) + "px");
        return jSONObject;
    }
}
