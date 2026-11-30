// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class omc extends f76 {
    public final /* synthetic */ yf2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omc(yf2 yf2Var, Context context) {
        super(context);
        this.r = yf2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((hl.M(21.0f) + r6.getRight()) > ((tmc) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // f76, qb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, pb9 pb9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - hl.M(21.0f) < 0)) {
            j += hl.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= hl.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(lq7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            pb9Var.b(-j, -k, max, this.j);
        }
    }
}
