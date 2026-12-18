// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pn4 extends vg6 {
    public final /* synthetic */ zi2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn4(zi2 zi2Var, Context context) {
        super(context);
        this.r = zi2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((cm.M(21.0f) + r6.getRight()) > ((wn4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // vg6, yn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, xn9 xn9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - cm.M(21.0f) < 0)) {
            j += cm.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= cm.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(v18.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            xn9Var.b(-j, -k, max, this.j);
        }
    }
}
