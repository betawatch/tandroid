// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class r3d {
    public static final t3d a;

    static {
        t3d ak2Var;
        try {
            ak2Var = new d39((WebViewProviderFactoryBoundaryInterface) qy0.a(WebViewProviderFactoryBoundaryInterface.class, q7f.a()), (byte) 21);
        } catch (ClassNotFoundException unused) {
            ak2Var = new ak2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            llb.h(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            llb.h(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            llb.h(e);
            return;
        }
        a = ak2Var;
    }
}
