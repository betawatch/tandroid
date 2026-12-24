// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k84 extends yuc {
    public k84(Context context, int i, dyc dycVar, iyc iycVar, h8c h8cVar) {
        super(context, i, -1, false, dycVar, iycVar, null, h8cVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void T1(View view) {
        if (view != null) {
            float M = cn.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                cn.K(this, new us7((Object) this, (Object) view, i, (byte) 29));
            }
        }
    }
}
