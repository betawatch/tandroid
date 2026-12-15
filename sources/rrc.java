// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class rrc {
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
