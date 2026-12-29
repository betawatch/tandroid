// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kjf extends yb6 {
    public final /* synthetic */ jh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjf(jh2 jh2Var, Context context) {
        super(context);
        this.r = jh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((nm.M(21.0f) + r6.getRight()) > ((pjf) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // yb6, yh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, xh9 xh9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - nm.M(21.0f) < 0)) {
            j += nm.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= nm.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(ex7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            xh9Var.b(-j, -k, max, this.j);
        }
    }
}
