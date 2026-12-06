// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class b9f {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case yt7.u0 /* 58 */:
                    case yt7.v0 /* 59 */:
                    case yt7.w0 /* 60 */:
                    case yt7.x0 /* 61 */:
                    case yt7.y0 /* 62 */:
                    case yt7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case yt7.b1 /* 91 */:
                            case yt7.c1 /* 92 */:
                            case yt7.d1 /* 93 */:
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
