// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jkd {
    public final Context a;
    public final String b;
    public final wid c;
    public final re1 d;
    public final upd e;

    public jkd(Context context, re1 re1Var, upd updVar) {
        String j;
        boolean isEmpty = DesugarCollections.unmodifiableList(re1Var.b).isEmpty();
        String str = re1Var.a;
        if (isEmpty) {
            j = w3e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(re1Var.b);
            if (str == null) {
                eg6.i("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                eg6.i("namespaces cannot be null");
                throw null;
            }
            j = cxa.j(new cxa(str, unmodifiableList));
        }
        this.c = new wid(this);
        this.a = context.getApplicationContext();
        r4f.f(j);
        this.b = j;
        this.d = re1Var;
        this.e = updVar;
    }
}
