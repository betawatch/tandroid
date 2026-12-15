// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class jad {
    public static final lad a;

    static {
        lad bm2Var;
        try {
            bm2Var = new lv8((WebViewProviderFactoryBoundaryInterface) yz0.a(WebViewProviderFactoryBoundaryInterface.class, lef.a()), (byte) 27);
        } catch (ClassNotFoundException unused) {
            bm2Var = new bm2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            vrb.c(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            vrb.c(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            vrb.c(e);
            return;
        }
        a = bm2Var;
    }
}
