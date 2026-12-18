// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class qkd {
    public static final skd a;

    static {
        skd uq5Var;
        try {
            uq5Var = new zzb(m01.a(WebViewProviderFactoryBoundaryInterface.class, gpf.a()), (byte) 6);
        } catch (ClassNotFoundException unused) {
            uq5Var = new uq5();
        } catch (IllegalAccessException e) {
            e = e;
            nhc.n(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            nhc.n(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            nhc.n(e);
            return;
        }
        a = uq5Var;
    }
}
