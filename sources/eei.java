// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class eei {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case jq7.u0 /* 58 */:
                    case jq7.v0 /* 59 */:
                    case jq7.w0 /* 60 */:
                    case jq7.x0 /* 61 */:
                    case jq7.y0 /* 62 */:
                    case jq7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case jq7.b1 /* 91 */:
                            case jq7.c1 /* 92 */:
                            case jq7.d1 /* 93 */:
                                break;
                            default:
                        }
                }
            }
            return false;
        }
        return true;
    }
}
