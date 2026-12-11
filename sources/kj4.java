// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kj4 extends qa6 {
    public final /* synthetic */ mh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj4(mh2 mh2Var, Context context) {
        super(context);
        this.r = mh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((am.M(21.0f) + r6.getRight()) > ((rj4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // qa6, vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, uf9 uf9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - am.M(21.0f) < 0)) {
            j += am.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= am.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(ru7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            uf9Var.b(-j, -k, max, this.j);
        }
    }
}
