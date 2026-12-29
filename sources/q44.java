// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q44 extends l8f {
    public q44(Context context, int i, nbf nbfVar, sbf sbfVar, ule uleVar) {
        super(context, i, -1, false, nbfVar, sbfVar, null, uleVar, -1, 0);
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
                nm.K(this, new qm7((Object) this, (Object) view, i, (byte) 29));
            }
        }
    }
}
