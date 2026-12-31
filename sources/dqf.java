// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class dqf {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static kw2 b(View view, kw2 kw2Var) {
        ContentInfo e = kw2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? kw2Var : new kw2(new iw2(performReceiveContent));
    }
}
