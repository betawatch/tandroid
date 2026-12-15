// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lca extends a5a {
    public uy9 f;
    public final /* synthetic */ yca h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lca(yca ycaVar, Context context, s83 s83Var) {
        super(context, 13.0f, s83Var);
        this.h = ycaVar;
    }

    @Override // a5a
    public final void a(String str) {
        uy9 uy9Var = this.f;
        if (uy9Var != null) {
            bm.r(uy9Var);
        }
        this.f = new uy9(this, str, (byte) 17);
        boolean isEmpty = TextUtils.isEmpty(str);
        uy9 uy9Var2 = this.f;
        if (isEmpty) {
            uy9Var2.run();
        } else {
            bm.g3(uy9Var2, 300L);
        }
        if (this.f != null) {
            yca ycaVar = this.h;
            if (ycaVar.R) {
                return;
            }
            ycaVar.R = true;
            ycaVar.x.E();
            ycaVar.y.g1(0, -ycaVar.r.getPaddingTop());
        }
    }
}
