// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class k4d {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static z03 b(View view, z03 z03Var) {
        ContentInfo e = z03Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? z03Var : new z03(new x03(performReceiveContent));
    }
}
