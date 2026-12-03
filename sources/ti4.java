// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ti4 extends x86 {
    public final /* synthetic */ fh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti4(fh2 fh2Var, Context context) {
        super(context);
        this.r = fh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((pl.M(21.0f) + r6.getRight()) > ((aj4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // x86, ld9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, kd9 kd9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - pl.M(21.0f) < 0)) {
            j += pl.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= pl.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(es7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            kd9Var.b(-j, -k, max, this.j);
        }
    }
}
