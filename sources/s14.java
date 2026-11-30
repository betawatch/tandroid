// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s14 extends hcc {
    public s14(Context context, int i, zec zecVar, efc efcVar, kqb kqbVar) {
        super(context, i, -1, false, zecVar, efcVar, null, kqbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void O1(View view) {
        if (view != null) {
            float M = gl.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                gl.K(this, new ig7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
