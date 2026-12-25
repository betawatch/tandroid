// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class so4 extends ci6 {
    public final /* synthetic */ bk2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so4(bk2 bk2Var, Context context) {
        super(context);
        this.r = bk2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((cn.M(21.0f) + r6.getRight()) > ((ap4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // ci6, ro9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, qo9 qo9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - cn.M(21.0f) < 0)) {
            j += cn.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= cn.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(v28.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            qo9Var.b(-j, -k, max, this.j);
        }
    }
}
