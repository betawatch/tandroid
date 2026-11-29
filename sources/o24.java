// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o24 extends scc {
    public o24(Context context, int i, kfc kfcVar, pfc pfcVar, wqb wqbVar) {
        super(context, i, -1, false, kfcVar, pfcVar, null, wqbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void N1(View view) {
        if (view != null) {
            float L = hm.L(92.0f);
            float width = getWidth() - L;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < L ? (int) (x - L) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                hm.J(this, new eh7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
