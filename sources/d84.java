// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d84 extends qce {
    public d84(Context context, int i, xfe xfeVar, cge cgeVar, bqd bqdVar) {
        super(context, i, -1, false, xfeVar, cgeVar, null, bqdVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void U1(View view) {
        if (view != null) {
            float M = an.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                an.K(this, new bs7((Object) this, (Object) view, i, (byte) 29));
            }
        }
    }
}
