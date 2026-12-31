// default package

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class l8i {
    public static boolean a(int i, String str) {
        int i2;
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = i3 + 1;
            char charAt = str.charAt(i3);
            if (charAt != '\"') {
                if (charAt == '#') {
                    while (i5 < str.length()) {
                        i2 = i5 + 1;
                        char charAt2 = str.charAt(i5);
                        if (charAt2 != '\n' && charAt2 != '\r') {
                            i5 = i2;
                        }
                        i5 = i2;
                    }
                } else if (charAt != '\'') {
                    if (charAt != '/') {
                        if (charAt != ':' && charAt != '=') {
                            if (charAt != '[') {
                                if (charAt != ']') {
                                    if (charAt != '{') {
                                        if (charAt != '}') {
                                            if (charAt != '\r' && charAt != '\n' && "{}[]/\\:,=;# \t\f".indexOf(charAt) < 0) {
                                                while (i5 < length) {
                                                    char charAt3 = str.charAt(i5);
                                                    if (charAt3 == '\r' || charAt3 == '\n' || "{}[]/\\:,=;# \t\f".indexOf(charAt3) >= 0) {
                                                        break;
                                                    }
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                }
                                i4--;
                                if (i4 <= 0) {
                                    break;
                                }
                            }
                            i4++;
                            if (i4 > i) {
                                return true;
                            }
                        } else if (i5 < length && str.charAt(i5) == '>') {
                            i3 += 2;
                        }
                    } else if (i5 < length) {
                        if (str.charAt(i5) == '/') {
                            i3 += 2;
                            while (i3 < str.length()) {
                                i5 = i3 + 1;
                                char charAt4 = str.charAt(i3);
                                if (charAt4 != '\n' && charAt4 != '\r') {
                                    i3 = i5;
                                }
                            }
                        } else if (str.charAt(i5) == '*') {
                            i3 = str.indexOf("*/", i3 + 2);
                            if (i3 < 0) {
                                break;
                            }
                            i3 += 2;
                        }
                    }
                }
                i3 = i5;
            }
            while (i5 < str.length()) {
                i2 = i5 + 1;
                char charAt5 = str.charAt(i5);
                if (charAt5 == charAt) {
                    i5 = i2;
                    break;
                }
                i5 = charAt5 == '\\' ? i5 + 2 : i2;
            }
            i3 = i5;
        }
        return false;
    }

    public static JSONArray b(String str) {
        if (str == null || !a(512, str)) {
            return new JSONArray(str);
        }
        throw new JSONException("JSON nests too deep");
    }

    public static JSONObject c(String str) {
        if (str == null || !a(512, str)) {
            return new JSONObject(str);
        }
        throw new JSONException("JSON nests too deep");
    }
}
