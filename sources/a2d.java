// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class a2d {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static xz2 b(View view, xz2 xz2Var) {
        ContentInfo e = xz2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? xz2Var : new xz2(new vz2(performReceiveContent));
    }
}
