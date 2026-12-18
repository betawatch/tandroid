// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hka extends tca {
    public gka f;
    public final /* synthetic */ uka h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hka(uka ukaVar, Context context, y93 y93Var) {
        super(context, 13.0f, y93Var);
        this.h = ukaVar;
    }

    @Override // tca
    public final void a(String str) {
        gka gkaVar = this.f;
        if (gkaVar != null) {
            cm.r(gkaVar);
        }
        this.f = new gka(this, str, (byte) 0);
        boolean isEmpty = TextUtils.isEmpty(str);
        gka gkaVar2 = this.f;
        if (isEmpty) {
            gkaVar2.run();
        } else {
            cm.g3(gkaVar2, 300L);
        }
        if (this.f != null) {
            uka ukaVar = this.h;
            if (ukaVar.U) {
                return;
            }
            ukaVar.U = true;
            ukaVar.x.E();
            ukaVar.y.g1(0, -ukaVar.r.getPaddingTop());
        }
    }
}
