// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ti4 extends w86 {
    public final /* synthetic */ eh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti4(eh2 eh2Var, Context context) {
        super(context);
        this.r = eh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((ol.M(21.0f) + r6.getRight()) > ((aj4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // w86, ld9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, kd9 kd9Var) {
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
        int max = Math.max(es7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            kd9Var.b(-j, -k, max, this.j);
        }
    }
}
