// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class poc extends v86 {
    public final /* synthetic */ eh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public poc(eh2 eh2Var, Context context) {
        super(context);
        this.r = eh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((ol.M(21.0f) + r6.getRight()) > ((uoc) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // v86, kd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, jd9 jd9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - ol.M(21.0f) < 0)) {
            j += ol.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= ol.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(ds7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            jd9Var.b(-j, -k, max, this.j);
        }
    }
}
