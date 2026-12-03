// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class hnc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static yx2 b(View view, yx2 yx2Var) {
        ContentInfo e = yx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? yx2Var : new yx2(new wx2(performReceiveContent));
    }
}
