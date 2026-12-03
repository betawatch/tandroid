// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m34 extends pfc {
    public m34(Context context, int i, iic iicVar, nic nicVar, rtb rtbVar) {
        super(context, i, -1, false, iicVar, nicVar, null, rtbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        if (view != null) {
            float M = ol.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                ol.K(this, new ej7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
