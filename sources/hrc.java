// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class hrc {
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
