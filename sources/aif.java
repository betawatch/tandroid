// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class aif {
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
