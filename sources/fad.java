// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class fad {
    public static final had a;

    static {
        had bm2Var;
        try {
            bm2Var = new iv8((WebViewProviderFactoryBoundaryInterface) yz0.a(WebViewProviderFactoryBoundaryInterface.class, hef.a()), (byte) 27);
        } catch (ClassNotFoundException unused) {
            bm2Var = new bm2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            prb.c(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            prb.c(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            prb.c(e);
            return;
        }
        a = bm2Var;
    }
}
