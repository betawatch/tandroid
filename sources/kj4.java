// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kj4 extends sa6 {
    public final /* synthetic */ nh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj4(nh2 nh2Var, Context context) {
        super(context);
        this.r = nh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((bm.M(21.0f) + r6.getRight()) > ((rj4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // sa6, eg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, dg9 dg9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - bm.M(21.0f) < 0)) {
            j += bm.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= bm.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(dv7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            dg9Var.b(-j, -k, max, this.j);
        }
    }
}
