// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class bme {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static q03 b(View view, q03 q03Var) {
        ContentInfo e = q03Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? q03Var : new q03(new o03(performReceiveContent));
    }
}
