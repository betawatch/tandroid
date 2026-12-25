// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i84 extends ptc {
    public i84(Context context, int i, vwc vwcVar, axc axcVar, z6c z6cVar) {
        super(context, i, -1, false, vwcVar, axcVar, null, z6cVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void U1(View view) {
        if (view != null) {
            float M = cn.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                cn.K(this, new gs7((Object) this, (Object) view, i, (byte) 29));
            }
        }
    }
}
