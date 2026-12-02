// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class u5d {
    public static final w5d a;

    static {
        w5d gl2Var;
        try {
            gl2Var = new v59((WebViewProviderFactoryBoundaryInterface) nz0.a(WebViewProviderFactoryBoundaryInterface.class, u9f.a()), (byte) 20);
        } catch (ClassNotFoundException unused) {
            gl2Var = new gl2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            knb.h(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            knb.h(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            knb.h(e);
            return;
        }
        a = gl2Var;
    }
}
