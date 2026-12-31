// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v24 extends pgf {
    public v24(Context context, int i, rjf rjfVar, wjf wjfVar, wue wueVar) {
        super(context, i, -1, false, rjfVar, wjfVar, null, wueVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void U1(View view) {
        if (view != null) {
            float M = pm.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                pm.K(this, new rg7((Object) this, (Object) view, i, (byte) 29));
            }
        }
    }
}
