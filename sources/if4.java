// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class if4 {
    public static volatile if4 a;
    public static final if4 b;

    static {
        if4 if4Var = new if4();
        Map map = Collections.EMPTY_MAP;
        b = if4Var;
    }

    public static if4 a() {
        if4 if4Var;
        ge9 ge9Var = ge9.c;
        if4 if4Var2 = a;
        if (if4Var2 != null) {
            return if4Var2;
        }
        synchronized (if4.class) {
            if4Var = a;
            if (if4Var == null) {
                Class cls = hf4.a;
                if4 if4Var3 = null;
                if (cls != null) {
                    try {
                        if4Var3 = (if4) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                if4Var = if4Var3 != null ? if4Var3 : b;
                a = if4Var;
            }
        }
        return if4Var;
    }
}
