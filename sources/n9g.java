// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n9g {
    public final Context a;
    public final String b;
    public final d8g c;
    public final bf1 d;
    public final ueg e;

    public n9g(Context context, bf1 bf1Var, ueg uegVar) {
        String s;
        boolean isEmpty = DesugarCollections.unmodifiableList(bf1Var.b).isEmpty();
        String str = bf1Var.a;
        if (isEmpty) {
            s = eug.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(bf1Var.b);
            if (str == null) {
                ji6.l("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                ji6.l("namespaces cannot be null");
                throw null;
            }
            s = ck9.s(new ck9(str, unmodifiableList));
        }
        this.c = new d8g(this);
        this.a = context.getApplicationContext();
        dvh.f(s);
        this.b = s;
        this.d = bf1Var;
        this.e = uegVar;
    }
}
