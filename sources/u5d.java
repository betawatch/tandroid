// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
