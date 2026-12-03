// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class inc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static yx2 b(View view, yx2 yx2Var) {
        ContentInfo e = yx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? yx2Var : new yx2(new wx2(performReceiveContent));
    }
}
