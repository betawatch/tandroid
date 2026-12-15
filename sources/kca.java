// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kca extends z4a {
    public ty9 f;
    public final /* synthetic */ xca h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kca(xca xcaVar, Context context, s83 s83Var) {
        super(context, 13.0f, s83Var);
        this.h = xcaVar;
    }

    @Override // z4a
    public final void a(String str) {
        ty9 ty9Var = this.f;
        if (ty9Var != null) {
            bm.r(ty9Var);
        }
        this.f = new ty9(this, str, (byte) 17);
        boolean isEmpty = TextUtils.isEmpty(str);
        ty9 ty9Var2 = this.f;
        if (isEmpty) {
            ty9Var2.run();
        } else {
            bm.g3(ty9Var2, 300L);
        }
        if (this.f != null) {
            xca xcaVar = this.h;
            if (xcaVar.R) {
                return;
            }
            xcaVar.R = true;
            xcaVar.x.E();
            xcaVar.y.g1(0, -xcaVar.r.getPaddingTop());
        }
    }
}
