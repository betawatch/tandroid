// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class q0g {
    public static final s0g a;

    static {
        s0g fm5Var;
        try {
            fm5Var = new q8b(f01.a(WebViewProviderFactoryBoundaryInterface.class, g6i.a()), (byte) 10);
        } catch (ClassNotFoundException unused) {
            fm5Var = new fm5((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            cze.i(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            cze.i(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            cze.i(e);
            return;
        }
        a = fm5Var;
    }
}
