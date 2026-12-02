// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class nmc {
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
