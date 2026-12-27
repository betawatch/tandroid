// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lo4 extends yh6 {
    public final /* synthetic */ uj2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo4(uj2 uj2Var, Context context) {
        super(context);
        this.r = uj2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((an.M(21.0f) + r6.getRight()) > ((so4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // yh6, lp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, kp9 kp9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - an.M(21.0f) < 0)) {
            j += an.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= an.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(e38.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            kp9Var.b(-j, -k, max, this.j);
        }
    }
}
