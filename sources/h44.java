// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h44 extends pjc {
    public h44(Context context, int i, jmc jmcVar, omc omcVar, rxb rxbVar) {
        super(context, i, -1, false, jmcVar, omcVar, null, rxbVar, -1, 0);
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
                bm.K(this, new ml7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
