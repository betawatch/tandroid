// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class hbf {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case ov7.u0 /* 58 */:
                    case ov7.v0 /* 59 */:
                    case ov7.w0 /* 60 */:
                    case ov7.x0 /* 61 */:
                    case ov7.y0 /* 62 */:
                    case ov7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case ov7.b1 /* 91 */:
                            case ov7.c1 /* 92 */:
                            case ov7.d1 /* 93 */:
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
