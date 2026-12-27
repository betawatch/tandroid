// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class cy6 {
    public ArrayList a = new ArrayList();
    public int b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cy6(String str) {
        by6 by6Var;
        int i;
        JSONObject jSONObject = new JSONObject(str);
        jSONObject.optString("name");
        JSONObject optJSONObject = jSONObject.optJSONObject("sources");
        int i2 = 14;
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                JSONObject optJSONObject2 = optJSONObject.optJSONObject(keys.next());
                if (optJSONObject2 != null && "vector".equals(optJSONObject2.optString(TeXSymbolParser.TYPE_ATTR))) {
                    i2 = optJSONObject2.optInt("maxzoom", i2);
                }
            }
        }
        this.b = i2;
        JSONArray optJSONArray = jSONObject.optJSONArray("layers");
        for (int i3 = 0; optJSONArray != null && i3 < optJSONArray.length(); i3++) {
            JSONObject optJSONObject3 = optJSONArray.optJSONObject(i3);
            if (optJSONObject3 != null) {
                by6Var = new by6();
                optJSONObject3.optString("id");
                String optString = optJSONObject3.optString(TeXSymbolParser.TYPE_ATTR);
                optString.getClass();
                switch (optString) {
                    case "circle":
                        by6Var.a = (byte) 3;
                        by6Var.b = optJSONObject3.optString("source-layer", null);
                        by6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        by6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                            by6Var.e = zxb.a(optJSONObject3.opt("filter"));
                        }
                        String[] strArr = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap = by6Var.g;
                            if (i >= 2) {
                                zxb zxbVar = (zxb) hashMap.get("visibility");
                                if (zxbVar != null) {
                                    Object c = zxbVar.c(new m65());
                                    if ("none".equals(c == null ? null : zxb.g(c))) {
                                        by6Var.f = false;
                                    }
                                }
                                this.a.add(by6Var);
                                break;
                            } else {
                                JSONObject optJSONObject4 = optJSONObject3.optJSONObject(strArr[i]);
                                if (optJSONObject4 != null) {
                                    Iterator<String> keys2 = optJSONObject4.keys();
                                    while (keys2.hasNext()) {
                                        String next = keys2.next();
                                        hashMap.put(next, zxb.a(optJSONObject4.opt(next)));
                                    }
                                }
                                i++;
                            }
                        }
                    case "background":
                        by6Var.a = (byte) 0;
                        by6Var.b = optJSONObject3.optString("source-layer", null);
                        by6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        by6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr2 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap2 = by6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "symbol":
                        by6Var.a = (byte) 4;
                        by6Var.b = optJSONObject3.optString("source-layer", null);
                        by6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        by6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr22 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap22 = by6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "fill":
                        by6Var.a = (byte) 1;
                        by6Var.b = optJSONObject3.optString("source-layer", null);
                        by6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        by6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr222 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap222 = by6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "line":
                        by6Var.a = (byte) 2;
                        by6Var.b = optJSONObject3.optString("source-layer", null);
                        by6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        by6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr2222 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap2222 = by6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                }
            }
        }
    }
}
