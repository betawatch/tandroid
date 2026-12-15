// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class trc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static ry2 b(View view, ry2 ry2Var) {
        ContentInfo e = ry2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? ry2Var : new ry2(new py2(performReceiveContent));
    }
}
