// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class flc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static mw2 b(View view, mw2 mw2Var) {
        ContentInfo e = mw2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? mw2Var : new mw2(new kw2(performReceiveContent));
    }
}
