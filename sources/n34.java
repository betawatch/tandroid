// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n34 extends fhc {
    public n34(Context context, int i, yjc yjcVar, dkc dkcVar, hvb hvbVar) {
        super(context, i, -1, false, yjcVar, dkcVar, null, hvbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void R1(View view) {
        if (view != null) {
            float M = pl.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                pl.K(this, new qj7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
