// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class epc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static dy2 b(View view, dy2 dy2Var) {
        ContentInfo e = dy2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? dy2Var : new dy2(new by2(performReceiveContent));
    }
}
