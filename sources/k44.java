// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k44 extends yjc {
    public k44(Context context, int i, smc smcVar, xmc xmcVar, ayb aybVar) {
        super(context, i, -1, false, smcVar, xmcVar, null, aybVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        if (view != null) {
            float M = bm.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                bm.K(this, new ql7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
