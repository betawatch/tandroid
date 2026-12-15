// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class j44 extends wjc {
    public j44(Context context, int i, qmc qmcVar, vmc vmcVar, yxb yxbVar) {
        super(context, i, -1, false, qmcVar, vmcVar, null, yxbVar, -1, 0);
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
                bm.K(this, new pl7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
