// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
