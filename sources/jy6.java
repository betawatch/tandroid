// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jy6 {
    public ArrayList a = new ArrayList();
    public int b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jy6(String str) {
        iy6 iy6Var;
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
                iy6Var = new iy6();
                optJSONObject3.optString("id");
                String optString = optJSONObject3.optString(TeXSymbolParser.TYPE_ATTR);
                optString.getClass();
                switch (optString) {
                    case "circle":
                        iy6Var.a = (byte) 3;
                        iy6Var.b = optJSONObject3.optString("source-layer", null);
                        iy6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        iy6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                            iy6Var.e = gyb.a(optJSONObject3.opt("filter"));
                        }
                        String[] strArr = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap = iy6Var.g;
                            if (i >= 2) {
                                gyb gybVar = (gyb) hashMap.get("visibility");
                                if (gybVar != null) {
                                    Object c = gybVar.c(new s65());
                                    if ("none".equals(c == null ? null : gyb.g(c))) {
                                        iy6Var.f = false;
                                    }
                                }
                                this.a.add(iy6Var);
                                break;
                            } else {
                                JSONObject optJSONObject4 = optJSONObject3.optJSONObject(strArr[i]);
                                if (optJSONObject4 != null) {
                                    Iterator<String> keys2 = optJSONObject4.keys();
                                    while (keys2.hasNext()) {
                                        String next = keys2.next();
                                        hashMap.put(next, gyb.a(optJSONObject4.opt(next)));
                                    }
                                }
                                i++;
                            }
                        }
                    case "background":
                        iy6Var.a = (byte) 0;
                        iy6Var.b = optJSONObject3.optString("source-layer", null);
                        iy6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        iy6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr2 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap2 = iy6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "symbol":
                        iy6Var.a = (byte) 4;
                        iy6Var.b = optJSONObject3.optString("source-layer", null);
                        iy6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        iy6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr22 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap22 = iy6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "fill":
                        iy6Var.a = (byte) 1;
                        iy6Var.b = optJSONObject3.optString("source-layer", null);
                        iy6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        iy6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr222 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap222 = iy6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "line":
                        iy6Var.a = (byte) 2;
                        iy6Var.b = optJSONObject3.optString("source-layer", null);
                        iy6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        iy6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr2222 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap2222 = iy6Var.g;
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
