// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qne {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static r03 b(View view, r03 r03Var) {
        ContentInfo e = r03Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? r03Var : new r03(new p03(performReceiveContent));
    }
}
