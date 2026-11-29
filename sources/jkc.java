// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class jkc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static hx2 b(View view, hx2 hx2Var) {
        ContentInfo e = hx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? hx2Var : new hx2(new fx2(performReceiveContent));
    }
}
