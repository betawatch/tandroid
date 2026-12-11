// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class opc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static fy2 b(View view, fy2 fy2Var) {
        ContentInfo e = fy2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? fy2Var : new fy2(new dy2(performReceiveContent));
    }
}
