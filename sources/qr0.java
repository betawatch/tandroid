// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class qr0 {
    public ArrayList a = new ArrayList();
    public int b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qr0(String str) {
        mm6 mm6Var;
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
                mm6Var = new mm6();
                optJSONObject3.optString("id");
                String optString = optJSONObject3.optString(TeXSymbolParser.TYPE_ATTR);
                optString.getClass();
                switch (optString) {
                    case "circle":
                        mm6Var.a = (byte) 3;
                        mm6Var.b = optJSONObject3.optString("source-layer", null);
                        mm6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        mm6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                            mm6Var.e = tbb.a(optJSONObject3.opt("filter"));
                        }
                        String[] strArr = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap = mm6Var.g;
                            if (i >= 2) {
                                tbb tbbVar = (tbb) hashMap.get("visibility");
                                if (tbbVar != null) {
                                    Object c = tbbVar.c(new by4());
                                    if ("none".equals(c == null ? null : tbb.g(c))) {
                                        mm6Var.f = false;
                                    }
                                }
                                this.a.add(mm6Var);
                                break;
                            } else {
                                JSONObject optJSONObject4 = optJSONObject3.optJSONObject(strArr[i]);
                                if (optJSONObject4 != null) {
                                    Iterator<String> keys2 = optJSONObject4.keys();
                                    while (keys2.hasNext()) {
                                        String next = keys2.next();
                                        hashMap.put(next, tbb.a(optJSONObject4.opt(next)));
                                    }
                                }
                                i++;
                            }
                        }
                    case "background":
                        mm6Var.a = (byte) 0;
                        mm6Var.b = optJSONObject3.optString("source-layer", null);
                        mm6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        mm6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr2 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap2 = mm6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "symbol":
                        mm6Var.a = (byte) 4;
                        mm6Var.b = optJSONObject3.optString("source-layer", null);
                        mm6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        mm6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr22 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap22 = mm6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "fill":
                        mm6Var.a = (byte) 1;
                        mm6Var.b = optJSONObject3.optString("source-layer", null);
                        mm6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        mm6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr222 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap222 = mm6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                    case "line":
                        mm6Var.a = (byte) 2;
                        mm6Var.b = optJSONObject3.optString("source-layer", null);
                        mm6Var.c = (float) optJSONObject3.optDouble("minzoom", 0.0d);
                        mm6Var.d = (float) optJSONObject3.optDouble("maxzoom", 24.0d);
                        if (optJSONObject3.has("filter")) {
                        }
                        String[] strArr2222 = {"paint", "layout"};
                        i = 0;
                        while (true) {
                            HashMap hashMap2222 = mm6Var.g;
                            if (i >= 2) {
                            }
                            i++;
                        }
                        break;
                }
            }
        }
    }

    public final void a() {
        this.a.add(new rr0[]{new tr0(4, 2131753020, 0)});
    }

    public final void b(pe peVar) {
        ArrayList arrayList = this.a;
        if (peVar != null) {
            rr0[][] rr0VarArr = (rr0[][]) peVar.c;
            int length = rr0VarArr.length;
            for (int i = 0; i < length; i++) {
                int length2 = rr0VarArr[i].length;
                rr0[] rr0VarArr2 = new rr0[length2];
                for (int i2 = 0; i2 < length2; i2++) {
                    rr0VarArr2[i2] = rr0VarArr[i][i2];
                }
                arrayList.add(rr0VarArr2);
                if ((peVar.b & (1 << i)) != 0 && !arrayList.isEmpty()) {
                    this.b |= 1 << (arrayList.size() - 1);
                }
            }
        }
    }

    public final pe c() {
        ArrayList arrayList = this.a;
        return new pe(arrayList.toArray(new rr0[arrayList.size()][]), this.b, (byte) 2);
    }

    public qr0() {
    }
}
