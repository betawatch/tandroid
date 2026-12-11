// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t34 extends whc {
    public t34(Context context, int i, qkc qkcVar, vkc vkcVar, ewb ewbVar) {
        super(context, i, -1, false, qkcVar, vkcVar, null, ewbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        if (view != null) {
            float M = am.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                am.K(this, new pk7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
