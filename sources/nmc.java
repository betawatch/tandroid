// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class nmc {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static fx2 b(View view, fx2 fx2Var) {
        ContentInfo e = fx2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? fx2Var : new fx2(new dx2(performReceiveContent));
    }
}
