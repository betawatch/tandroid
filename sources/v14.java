// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v14 extends odc {
    public v14(Context context, int i, ggc ggcVar, lgc lgcVar, trb trbVar) {
        super(context, i, -1, false, ggcVar, lgcVar, null, trbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void O1(View view) {
        if (view != null) {
            float M = hl.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                hl.K(this, new lh7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
