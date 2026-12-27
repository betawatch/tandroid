// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e84 extends cee {
    public e84(Context context, int i, jhe jheVar, ohe oheVar, krd krdVar) {
        super(context, i, -1, false, jheVar, oheVar, null, krdVar, -1, 0);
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
                an.K(this, new ps7((Object) this, (Object) view, i, (byte) 29));
            }
        }
    }
}
