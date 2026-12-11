// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class dba extends r3a {
    public nx9 f;
    public final /* synthetic */ qba h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dba(qba qbaVar, Context context, e83 e83Var) {
        super(context, 13.0f, e83Var);
        this.h = qbaVar;
    }

    @Override // r3a
    public final void a(String str) {
        nx9 nx9Var = this.f;
        if (nx9Var != null) {
            am.r(nx9Var);
        }
        this.f = new nx9(this, str, (byte) 16);
        boolean isEmpty = TextUtils.isEmpty(str);
        nx9 nx9Var2 = this.f;
        if (isEmpty) {
            nx9Var2.run();
        } else {
            am.g3(nx9Var2, 300L);
        }
        if (this.f != null) {
            qba qbaVar = this.h;
            if (qbaVar.R) {
                return;
            }
            qbaVar.R = true;
            qbaVar.x.E();
            qbaVar.y.g1(0, -qbaVar.r.getPaddingTop());
        }
    }
}
