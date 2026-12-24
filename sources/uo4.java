// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uo4 extends ei6 {
    public final /* synthetic */ dk2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo4(dk2 dk2Var, Context context) {
        super(context);
        this.r = dk2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((cn.M(21.0f) + r6.getRight()) > ((bp4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // ei6, rp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, qp9 qp9Var) {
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
        int max = Math.max(j38.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            qp9Var.b(-j, -k, max, this.j);
        }
    }
}
