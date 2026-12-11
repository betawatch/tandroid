// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class n9f {
    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != ' ' && charAt != '\"' && charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}' && charAt != '(' && charAt != ')') {
                switch (charAt) {
                    case ru7.u0 /* 58 */:
                    case ru7.v0 /* 59 */:
                    case ru7.w0 /* 60 */:
                    case ru7.x0 /* 61 */:
                    case ru7.y0 /* 62 */:
                    case ru7.z0 /* 63 */:
                    case '@':
                        break;
                    default:
                        switch (charAt) {
                            case ru7.b1 /* 91 */:
                            case ru7.c1 /* 92 */:
                            case ru7.d1 /* 93 */:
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
