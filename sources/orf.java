// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class orf extends m86 {
    public final /* synthetic */ wf2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public orf(wf2 wf2Var, Context context) {
        super(context);
        this.r = wf2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((pm.M(21.0f) + r6.getRight()) > ((trf) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // m86, nc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, mc9 mc9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - pm.M(21.0f) < 0)) {
            j += pm.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= pm.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(ws7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            mc9Var.b(-j, -k, max, this.j);
        }
    }
}
