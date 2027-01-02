// default package

import android.view.ContentInfo;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cqf {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static mv2 b(View view, mv2 mv2Var) {
        ContentInfo e = mv2Var.a.e();
        Objects.requireNonNull(e);
        ContentInfo performReceiveContent = view.performReceiveContent(e);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == e ? mv2Var : new mv2(new kv2(performReceiveContent));
    }
}
