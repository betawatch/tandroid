// default package

import android.graphics.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class mqb {
    public static final HashMap a = new HashMap();
    public static final HashMap b;

    static {
        String[] strArr = {"get", "has", "literal", "match", "case", "coalesce", "interpolate", "step", "zoom", "geometry-type", "in", "boolean", "number", "string", "to-string", "to-number", "to-boolean", "!", "==", "!=", "<", "<=", ">", ">=", "all", "any", "+", "-", "*", "/", "%", "min", "max", "upcase", "downcase", "concat", "to-color", "id"};
        for (int i = 0; i < 38; i++) {
            a.put(strArr[i], 0);
        }
        b = new HashMap();
    }

    public static mqb a(Object obj) {
        String optString;
        double d = 1.0d;
        int i = 0;
        if (!(obj instanceof JSONArray)) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.has("stops")) {
                    JSONArray optJSONArray = jSONObject.optJSONArray("stops");
                    int length = optJSONArray == null ? 0 : optJSONArray.length();
                    double[] dArr = new double[length];
                    mqb[] mqbVarArr = new mqb[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        JSONArray optJSONArray2 = optJSONArray.optJSONArray(i2);
                        dArr[i2] = optJSONArray2.optDouble(0);
                        mqbVarArr[i2] = a(optJSONArray2.opt(1));
                    }
                    return new hqb(new lqb(), jSONObject.optDouble("base", 1.0d), dArr, mqbVarArr);
                }
            }
            if (!(obj instanceof String)) {
                return new iqb(e(obj));
            }
            String str = (String) obj;
            gqb d2 = (str.startsWith("#") || str.startsWith("rgb") || str.startsWith("hsl")) ? d(str) : null;
            if (d2 != null) {
                obj = d2;
            }
            return new iqb(obj);
        }
        JSONArray jSONArray = (JSONArray) obj;
        if (jSONArray.length() <= 0 || !(jSONArray.opt(0) instanceof String) || !a.containsKey(jSONArray.optString(0))) {
            return new iqb(e(jSONArray));
        }
        optString = jSONArray.optString(0);
        optString.getClass();
        switch (optString) {
            case "interpolate":
                JSONArray optJSONArray3 = jSONArray.optJSONArray(1);
                if (optJSONArray3 != null && "exponential".equals(optJSONArray3.optString(0))) {
                    d = optJSONArray3.optDouble(1, 1.0d);
                }
                double d3 = d;
                mqb a2 = a(jSONArray.opt(2));
                int length2 = (jSONArray.length() - 3) / 2;
                double[] dArr2 = new double[length2];
                mqb[] mqbVarArr2 = new mqb[length2];
                while (i < length2) {
                    int i3 = i << 1;
                    dArr2[i] = jSONArray.optDouble(i3 + 3);
                    mqbVarArr2[i] = a(jSONArray.opt(i3 + 4));
                    i++;
                }
                return new hqb(a2, d3, dArr2, mqbVarArr2);
            case "step":
                mqb a3 = a(jSONArray.opt(1));
                mqb a4 = a(jSONArray.opt(2));
                int length3 = (jSONArray.length() - 3) / 2;
                double[] dArr3 = new double[length3];
                mqb[] mqbVarArr3 = new mqb[length3];
                while (i < length3) {
                    int i4 = i << 1;
                    dArr3[i] = jSONArray.optDouble(i4 + 3);
                    mqbVarArr3[i] = a(jSONArray.opt(i4 + 4));
                    i++;
                }
                return new kqb(a3, a4, dArr3, mqbVarArr3);
            case "zoom":
                return new lqb();
            case "match":
                mqb a5 = a(jSONArray.opt(1));
                int length4 = (jSONArray.length() - 3) / 2;
                Object[][] objArr = new Object[length4][];
                mqb[] mqbVarArr4 = new mqb[length4];
                for (int i5 = 0; i5 < length4; i5++) {
                    int i6 = i5 << 1;
                    Object opt = jSONArray.opt(i6 + 2);
                    if (opt instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) opt;
                        objArr[i5] = new Object[jSONArray2.length()];
                        for (int i7 = 0; i7 < jSONArray2.length(); i7++) {
                            objArr[i5][i7] = e(jSONArray2.opt(i7));
                        }
                    } else {
                        objArr[i5] = new Object[]{e(opt)};
                    }
                    mqbVarArr4[i5] = a(jSONArray.opt(i6 + 3));
                }
                return new jqb(a5, objArr, mqbVarArr4, a(jSONArray.opt(jSONArray.length() - 1)));
            case "literal":
                return new iqb(e(jSONArray.opt(1)));
            default:
                mqb[] mqbVarArr5 = new mqb[jSONArray.length() - 1];
                for (int i8 = 1; i8 < jSONArray.length(); i8++) {
                    mqbVarArr5[i8 - 1] = a(jSONArray.opt(i8));
                }
                return new fqb(optString, mqbVarArr5);
        }
    }

    public static boolean b(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? obj == obj2 : ((obj instanceof Double) && (obj2 instanceof Double)) ? ((Double) obj).doubleValue() == ((Double) obj2).doubleValue() : obj.equals(obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static gqb d(String str) {
        String lowerCase;
        int i;
        gqb gqbVar;
        gqb gqbVar2;
        HashMap hashMap = b;
        synchronized (hashMap) {
            gqb gqbVar3 = (gqb) hashMap.get(str);
            if (gqbVar3 != null) {
                return gqbVar3;
            }
            gqb gqbVar4 = null;
            try {
                lowerCase = str.trim().toLowerCase(Locale.ROOT);
            } catch (Exception unused) {
            }
            if (!lowerCase.startsWith("#")) {
                if (lowerCase.startsWith("rgb")) {
                    String[] split = lowerCase.substring(lowerCase.indexOf(40) + 1, lowerCase.indexOf(41)).split(",");
                    gqbVar = new gqb(Color.argb(Math.round((split.length > 3 ? Float.parseFloat(split[3].trim()) : 1.0f) * 255.0f), Math.round(Float.parseFloat(split[0].trim())), Math.round(Float.parseFloat(split[1].trim())), Math.round(Float.parseFloat(split[2].trim()))));
                } else if (lowerCase.startsWith("hsl")) {
                    String[] split2 = lowerCase.substring(lowerCase.indexOf(40) + 1, lowerCase.indexOf(41)).split(",");
                    gqbVar2 = new gqb((fp2.a(new float[]{Float.parseFloat(split2[0].trim()), Float.parseFloat(split2[1].trim().replace("%", "")) / 100.0f, Float.parseFloat(split2[2].trim().replace("%", "")) / 100.0f}) & 16777215) | (Math.round((split2.length > 3 ? Float.parseFloat(split2[3].trim()) : 1.0f) * 255.0f) << 24));
                } else if ("transparent".equals(lowerCase)) {
                    gqbVar = new gqb(0);
                } else {
                    if (!"white".equals(lowerCase)) {
                        if ("black".equals(lowerCase)) {
                            gqbVar = new gqb(-16777216);
                        }
                        if (gqbVar4 != null) {
                        }
                        return gqbVar4;
                    }
                    gqbVar = new gqb(-1);
                }
                gqbVar4 = gqbVar;
                if (gqbVar4 != null) {
                }
                return gqbVar4;
            }
            String substring = lowerCase.substring(1);
            if (substring.length() == 3 || substring.length() == 4) {
                StringBuilder sb = new StringBuilder();
                for (char c : substring.toCharArray()) {
                    sb.append(c);
                    sb.append(c);
                }
                substring = sb.toString();
            }
            if (substring.length() != 6) {
                if (substring.length() == 8) {
                    long parseLong = Long.parseLong(substring, 16);
                    gqbVar4 = new gqb((int) (((255 & parseLong) << 24) | (parseLong >> 8)));
                }
                if (gqbVar4 != null) {
                    HashMap hashMap2 = b;
                    synchronized (hashMap2) {
                        hashMap2.put(str, gqbVar4);
                    }
                }
                return gqbVar4;
            }
            gqbVar2 = new gqb(((int) Long.parseLong(substring, 16)) | (-16777216));
            gqbVar4 = gqbVar2;
            if (gqbVar4 != null) {
            }
            return gqbVar4;
        }
    }

    public static Object e(Object obj) {
        if (obj == null || obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(e(jSONArray.opt(i)));
        }
        return arrayList;
    }

    public static float f(Object obj, float f) {
        return obj instanceof Double ? ((Double) obj).floatValue() : obj instanceof Boolean ? ((Boolean) obj).booleanValue() ? 1.0f : 0.0f : f;
    }

    public static String g(Object obj) {
        if (!(obj instanceof Double)) {
            return String.valueOf(obj);
        }
        double doubleValue = ((Double) obj).doubleValue();
        return (doubleValue != Math.rint(doubleValue) || Math.abs(doubleValue) >= 1.0E15d) ? Double.toString(doubleValue) : Long.toString((long) doubleValue);
    }

    public static boolean h(Object obj) {
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : obj instanceof Double ? ((Double) obj).doubleValue() != 0.0d : obj instanceof String ? !((String) obj).isEmpty() : obj != null;
    }

    public Object c(r15 r15Var) {
        return Double.valueOf(r15Var.a);
    }
}
