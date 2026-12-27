// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class l6f {
    public static final n6f a;

    static {
        n6f sr5Var;
        try {
            sr5Var = new tee(g11.a(WebViewProviderFactoryBoundaryInterface.class, ibh.a()), (byte) 2);
        } catch (ClassNotFoundException unused) {
            sr5Var = new sr5();
        } catch (IllegalAccessException e) {
            e = e;
            zwd.j(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            zwd.j(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            zwd.j(e);
            return;
        }
        a = sr5Var;
    }
}
