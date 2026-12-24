// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class fnd {
    public static final hnd a;

    static {
        hnd bs5Var;
        try {
            bs5Var = new eg9((WebViewProviderFactoryBoundaryInterface) m11.a(WebViewProviderFactoryBoundaryInterface.class, trf.a()), (byte) 26);
        } catch (ClassNotFoundException unused) {
            bs5Var = new bs5();
        } catch (IllegalAccessException e) {
            e = e;
            w5c.m(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            w5c.m(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            w5c.m(e);
            return;
        }
        a = bs5Var;
    }
}
