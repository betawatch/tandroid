// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class i44 extends pmc {
    public i44(Context context, int i, vpc vpcVar, aqc aqcVar, k0c k0cVar) {
        super(context, i, -1, false, vpcVar, aqcVar, null, k0cVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void T1(View view) {
        if (view != null) {
            float M = bm.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                bm.K(this, new um7((Object) this, (Object) view, i, (byte) 29));
            }
        }
    }
}
