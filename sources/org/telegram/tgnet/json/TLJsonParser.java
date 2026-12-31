package org.telegram.tgnet.json;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class TLJsonParser {
    private final JSONObject jsonObject;

    /* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
    public interface Deserializable {
        void deserializeFromJson(TLJsonParser tLJsonParser);
    }

    public TLJsonParser(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
    }

    public static <T extends Deserializable> T deserialize(T t, TLJsonParser tLJsonParser) {
        if (t == null) {
            return null;
        }
        try {
            t.deserializeFromJson(tLJsonParser);
            return t;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    private static <T extends Deserializable> T parse(TLJsonParser tLJsonParser, zjf zjfVar) {
        try {
            return (T) zjfVar.a(tLJsonParser);
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    private boolean parseBoolean(Object obj, boolean z) {
        try {
            return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : obj instanceof String ? Boolean.parseBoolean((String) obj) : z;
        } catch (Exception e) {
            qe4.g(e, true);
            return z;
        }
    }

    private int parseInt32(Object obj, int i) {
        try {
            return obj instanceof Number ? ((Number) obj).intValue() : obj instanceof String ? Integer.parseInt((String) obj, 10) : i;
        } catch (Exception e) {
            qe4.g(e, true);
            return i;
        }
    }

    private long parseInt64(Object obj, long j) {
        try {
            return obj instanceof Number ? ((Number) obj).intValue() : obj instanceof String ? Long.parseLong((String) obj, 10) : j;
        } catch (Exception e) {
            qe4.g(e, true);
            return j;
        }
    }

    private String parseString(Object obj, String str) {
        return obj instanceof String ? (String) obj : str;
    }

    public boolean readBoolean(String str, boolean z) {
        return parseBoolean(this.jsonObject.opt(str), z);
    }

    public int readInt32(String str, int i) {
        return parseInt32(this.jsonObject.opt(str), i);
    }

    public long readInt64(String str, long j) {
        return parseInt64(this.jsonObject.opt(str), j);
    }

    public <T extends Deserializable> T readObject(String str, zjf zjfVar) {
        JSONObject optJSONObject = this.jsonObject.optJSONObject(str);
        if (optJSONObject != null) {
            return (T) parse(new TLJsonParser(optJSONObject), zjfVar);
        }
        return null;
    }

    public String readString(String str, String str2) {
        return parseString(this.jsonObject.opt(str), str2);
    }

    public <T extends Deserializable> ArrayList<T> readVector(String str, zjf zjfVar) {
        vpe vpeVar = (ArrayList<T>) new ArrayList();
        JSONArray optJSONArray = this.jsonObject.optJSONArray(str);
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    Deserializable parse = parse(new TLJsonParser(optJSONArray.getJSONObject(i)), zjfVar);
                    if (parse != null) {
                        vpeVar.add(parse);
                    }
                } catch (JSONException e) {
                    qe4.g(e, true);
                }
            }
        }
        return vpeVar;
    }

    public String readString(String str) {
        return readString(str, null);
    }
}
