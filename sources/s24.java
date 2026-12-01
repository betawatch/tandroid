// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s24 extends tec {
    public s24(Context context, int i, lhc lhcVar, qhc qhcVar, ysb ysbVar) {
        super(context, i, -1, false, lhcVar, qhcVar, null, ysbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void R1(View view) {
        if (view != null) {
            float M = gl.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                gl.K(this, new mi7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
