// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class had {
    public static final jad a;

    static {
        jad bm2Var;
        try {
            bm2Var = new jv8((WebViewProviderFactoryBoundaryInterface) yz0.a(WebViewProviderFactoryBoundaryInterface.class, jef.a()), (byte) 27);
        } catch (ClassNotFoundException unused) {
            bm2Var = new bm2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            trb.c(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            trb.c(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            trb.c(e);
            return;
        }
        a = bm2Var;
    }
}
