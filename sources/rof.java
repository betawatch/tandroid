// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rof {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case v28.u0 /* 58 */:
                    case v28.v0 /* 59 */:
                    case v28.w0 /* 60 */:
                    case v28.x0 /* 61 */:
                    case v28.y0 /* 62 */:
                    case v28.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case v28.b1 /* 91 */:
                            case v28.c1 /* 92 */:
                            case v28.d1 /* 93 */:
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
