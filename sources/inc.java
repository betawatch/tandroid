// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
