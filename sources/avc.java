// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class avc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static oy2 b(View view, oy2 oy2Var) {
        ContentInfo e = oy2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? oy2Var : new oy2(new my2(performReceiveContent));
    }
}
