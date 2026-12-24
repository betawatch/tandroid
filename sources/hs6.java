// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class hs6 {
    public ArrayList a = new ArrayList();
    public int b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hs6(String str) {
        gs6 gs6Var;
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
                gs6Var = new gs6();
                optJSONObject3.optString("id");
                String optString = optJSONObject3.optString(TeXSymbolParser.TYPE_ATTR);
                optString.getClass();
                switch (optString) {
                    case "circle":
                        gs6Var.a = (byte) 3;
                        gs6Var.b = optJSONObject3.optString("source-layer", null);
                        gs6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        gs6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                            gs6Var.e = mqb.a(optJSONObject3.opt("filter"));
                        }
                        String[] strArr = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap = gs6Var.g;
                            if (i >= 2) {
                                mqb mqbVar = (mqb) hashMap.get("visibility");
                                if (mqbVar != null) {
                                    Object c = mqbVar.c(new r15());
                                    if ("none".equals(c == null ? null : mqb.g(c))) {
                                        gs6Var.f = false;
                                    }
                                }
                                this.a.add(gs6Var);
                                break;
                            } else {
                                JSONObject optJSONObject4 = optJSONObject3.optJSONObject(strArr[i]);
                                if (optJSONObject4 != null) {
                                    Iterator<String> keys2 = optJSONObject4.keys();
                                    while (keys2.hasNext()) {
                                        String next = keys2.next();
                                        hashMap.put(next, mqb.a(optJSONObject4.opt(next)));
                                    }
                                }
                                i++;
                            }
                        }
                    case "background":
                        gs6Var.a = (byte) 0;
                        gs6Var.b = optJSONObject3.optString("source-layer", null);
                        gs6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        gs6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr2 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap2 = gs6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "symbol":
                        gs6Var.a = (byte) 4;
                        gs6Var.b = optJSONObject3.optString("source-layer", null);
                        gs6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        gs6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr22 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap22 = gs6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "fill":
                        gs6Var.a = (byte) 1;
                        gs6Var.b = optJSONObject3.optString("source-layer", null);
                        gs6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        gs6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr222 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap222 = gs6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "line":
                        gs6Var.a = (byte) 2;
                        gs6Var.b = optJSONObject3.optString("source-layer", null);
                        gs6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        gs6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr2222 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap2222 = gs6Var.g;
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
