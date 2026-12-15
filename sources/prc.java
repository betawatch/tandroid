// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class prc {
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
