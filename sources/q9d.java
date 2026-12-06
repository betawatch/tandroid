// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class q9d {
    public static final int[] a = {svb.ra, svb.Vc, svb.ee, svb.Xc, svb.Nd};
    public static final int[] b = {svb.rb, svb.Wc, svb.jc, svb.Yc, svb.Tb};
    public static final int[] c = {svb.ub, svb.vb, svb.wb};

    public static String a(nvb nvbVar, boolean z) {
        boolean b2 = nvbVar != null ? nvbVar.b() : svb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = svb.v(b2 ? -16777216 : -1, b(nvbVar, z));
            int w0 = svb.w0(iArr[1], nvbVar);
            int w02 = svb.w0(iArr[2], nvbVar);
            int w03 = svb.w0(iArr[3], nvbVar);
            int w04 = svb.w0(iArr[4], nvbVar);
            int w05 = svb.w0(svb.Di, nvbVar);
            int w06 = svb.w0(svb.Hi, nvbVar);
            int v2 = svb.v(v, svb.r1(0.1f, w04));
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
            jSONObject.put("destructive_text_color", c(svb.w0(svb.p7, nvbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(w04, v));
            jSONObject.put("section_separator_color", c(svb.r1(0.12f, w0), v));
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
            if4.g(e, true);
            return f10.k(new StringBuilder("{\"colorScheme\":\""), b2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(nvb nvbVar, boolean z) {
        int w0 = svb.w0(z ? b[0] : a[0], nvbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((nvbVar != null ? nvbVar.l(i) : svb.jm.get(i)) != 0) {
                int red = Color.red(w0);
                int green = Color.green(w0);
                int blue = Color.blue(w0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int l = nvbVar != null ? nvbVar.l(i3) : svb.jm.get(i3);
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
        int v = svb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return f10.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(nvb nvbVar, boolean z) {
        int i = (nvbVar == null ? !svb.I.o() : !nvbVar.b()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + svb.w0(i2, nvbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (nvbVar != null ? nvbVar.l(i3) : svb.jm.get(i3));
            }
        }
        int w0 = (((svb.w0(svb.p7, nvbVar) + ((svb.w0(svb.Hi, nvbVar) + ((svb.w0(svb.Di, nvbVar) + (i * 31)) * 31)) * 31)) * 31) + fma.R0) * 31;
        TextPaint textPaint = svb.o2;
        return nt9.k0() + ((w0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", fma.R0);
        TextPaint textPaint = svb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(nt9.k0() / ul.p) + "px");
        return jSONObject;
    }
}
