// default package

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class d8g {
    public static final f8g a;

    static {
        f8g fh5Var;
        try {
            fh5Var = new abb(pz0.a(WebViewProviderFactoryBoundaryInterface.class, qfi.a()), (byte) 8);
        } catch (ClassNotFoundException unused) {
            fh5Var = new fh5((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            o7f.i(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            o7f.i(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            o7f.i(e);
            return;
        }
        a = fh5Var;
    }
}
