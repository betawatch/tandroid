// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dh4 extends w66 {
    public final /* synthetic */ ug2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dh4(ug2 ug2Var, Context context) {
        super(context);
        this.r = ug2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((hm.L(21.0f) + r6.getRight()) > ((kh4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // w66, ta9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, sa9 sa9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - hm.L(21.0f) < 0)) {
            j += hm.L(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= hm.L(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(op7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            sa9Var.b(-j, -k, max, this.j);
        }
    }
}
