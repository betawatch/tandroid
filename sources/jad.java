// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class jad {
    public static final int[] a = {nwb.ra, nwb.Vc, nwb.ee, nwb.Xc, nwb.Nd};
    public static final int[] b = {nwb.rb, nwb.Wc, nwb.jc, nwb.Yc, nwb.Tb};
    public static final int[] c = {nwb.ub, nwb.vb, nwb.wb};

    public static String a(iwb iwbVar, boolean z) {
        boolean b2 = iwbVar != null ? iwbVar.b() : nwb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = nwb.v(b2 ? -16777216 : -1, b(iwbVar, z));
            int w0 = nwb.w0(iArr[1], iwbVar);
            int w02 = nwb.w0(iArr[2], iwbVar);
            int w03 = nwb.w0(iArr[3], iwbVar);
            int w04 = nwb.w0(iArr[4], iwbVar);
            int w05 = nwb.w0(nwb.Di, iwbVar);
            int w06 = nwb.w0(nwb.Hi, iwbVar);
            int v2 = nwb.v(v, nwb.r1(0.1f, w04));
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
            jSONObject.put("destructive_text_color", c(nwb.w0(nwb.p7, iwbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(w04, v));
            jSONObject.put("section_separator_color", c(nwb.r1(0.12f, w0), v));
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
            mf4.g(e, true);
            return k10.k(new StringBuilder("{\"colorScheme\":\""), b2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(iwb iwbVar, boolean z) {
        int w0 = nwb.w0(z ? b[0] : a[0], iwbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((iwbVar != null ? iwbVar.l(i) : nwb.jm.get(i)) != 0) {
                int red = Color.red(w0);
                int green = Color.green(w0);
                int blue = Color.blue(w0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int l = iwbVar != null ? iwbVar.l(i3) : nwb.jm.get(i3);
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
        int v = nwb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return k10.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(iwb iwbVar, boolean z) {
        int i = (iwbVar == null ? !nwb.I.o() : !iwbVar.b()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + nwb.w0(i2, iwbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (iwbVar != null ? iwbVar.l(i3) : nwb.jm.get(i3));
            }
        }
        int w0 = (((nwb.w0(nwb.p7, iwbVar) + ((nwb.w0(nwb.Hi, iwbVar) + ((nwb.w0(nwb.Di, iwbVar) + (i * 31)) * 31)) * 31)) * 31) + bna.R0) * 31;
        TextPaint textPaint = nwb.o2;
        return iu9.k0() + ((w0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", bna.R0);
        TextPaint textPaint = nwb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(iu9.k0() / bm.p) + "px");
        return jSONObject;
    }
}
