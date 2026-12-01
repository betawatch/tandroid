// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class jmc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static fx2 b(View view, fx2 fx2Var) {
        ContentInfo e = fx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? fx2Var : new fx2(new dx2(performReceiveContent));
    }
}
