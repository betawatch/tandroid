// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class n34 extends qfc {
    public n34(Context context, int i, jic jicVar, oic oicVar, stb stbVar) {
        super(context, i, -1, false, jicVar, oicVar, null, stbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        if (view != null) {
            float M = pl.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                pl.K(this, new fj7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
