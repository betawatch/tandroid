// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
