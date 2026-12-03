// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class inc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static zx2 b(View view, zx2 zx2Var) {
        ContentInfo e = zx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? zx2Var : new zx2(new xx2(performReceiveContent));
    }
}
