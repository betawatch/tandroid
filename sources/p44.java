// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p44 extends t4f {
    public p44(Context context, int i, w7f w7fVar, b8f b8fVar, wie wieVar) {
        super(context, i, -1, false, w7fVar, b8fVar, null, wieVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void U1(View view) {
        if (view != null) {
            float M = nm.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                nm.K(this, new ll7((Object) this, (Object) view, i, (byte) 29));
            }
        }
    }
}
