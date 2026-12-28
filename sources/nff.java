// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nff extends ub6 {
    public final /* synthetic */ ih2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nff(ih2 ih2Var, Context context) {
        super(context);
        this.r = ih2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((nm.M(21.0f) + r6.getRight()) > ((sff) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // ub6, gg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, fg9 fg9Var) {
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
        int max = Math.max(yv7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            fg9Var.b(-j, -k, max, this.j);
        }
    }
}
