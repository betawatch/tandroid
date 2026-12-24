// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class odd {
    public static final qdd a;

    static {
        qdd bm2Var;
        try {
            bm2Var = new rdd(uz0.a(WebViewProviderFactoryBoundaryInterface.class, qhf.a()), (byte) 0);
        } catch (ClassNotFoundException unused) {
            bm2Var = new bm2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            cub.c(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            cub.c(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            cub.c(e);
            return;
        }
        a = bm2Var;
    }
}
