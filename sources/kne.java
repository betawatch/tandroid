// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kne extends wh6 {
    public final /* synthetic */ tj2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kne(tj2 tj2Var, Context context) {
        super(context);
        this.r = tj2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((an.M(21.0f) + r6.getRight()) > ((pne) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // wh6, mo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, lo9 lo9Var) {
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
        int max = Math.max(q28.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            lo9Var.b(-j, -k, max, this.j);
        }
    }
}
