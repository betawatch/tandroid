// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hca extends w4a {
    public ty9 f;
    public final /* synthetic */ uca h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hca(uca ucaVar, Context context, s83 s83Var) {
        super(context, 13.0f, s83Var);
        this.h = ucaVar;
    }

    @Override // w4a
    public final void a(String str) {
        ty9 ty9Var = this.f;
        if (ty9Var != null) {
            bm.r(ty9Var);
        }
        this.f = new ty9(this, str, (byte) 16);
        boolean isEmpty = TextUtils.isEmpty(str);
        ty9 ty9Var2 = this.f;
        if (isEmpty) {
            ty9Var2.run();
        } else {
            bm.g3(ty9Var2, 300L);
        }
        if (this.f != null) {
            uca ucaVar = this.h;
            if (ucaVar.R) {
                return;
            }
            ucaVar.R = true;
            ucaVar.x.E();
            ucaVar.y.g1(0, -ucaVar.r.getPaddingTop());
        }
    }
}
