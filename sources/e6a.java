// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e6a extends uy9 {
    public op9 f;
    public final /* synthetic */ r6a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6a(r6a r6aVar, Context context, f73 f73Var) {
        super(context, 13.0f, f73Var);
        this.h = r6aVar;
    }

    @Override // uy9
    public final void a(String str) {
        op9 op9Var = this.f;
        if (op9Var != null) {
            hm.r(op9Var);
        }
        this.f = new op9(this, str, (byte) 24);
        boolean isEmpty = TextUtils.isEmpty(str);
        op9 op9Var2 = this.f;
        if (isEmpty) {
            op9Var2.run();
        } else {
            hm.d3(op9Var2, 300L);
        }
        if (this.f != null) {
            r6a r6aVar = this.h;
            if (r6aVar.R) {
                return;
            }
            r6aVar.R = true;
            r6aVar.x.E();
            r6aVar.y.g1(0, -r6aVar.r.getPaddingTop());
        }
    }
}
