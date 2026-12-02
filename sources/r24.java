// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class r24 extends vec {
    public r24(Context context, int i, ohc ohcVar, thc thcVar, atb atbVar) {
        super(context, i, -1, false, ohcVar, thcVar, null, atbVar, -1, 0);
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
                gl.K(this, new li7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
