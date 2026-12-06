// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r34 extends mhc {
    public r34(Context context, int i, fkc fkcVar, kkc kkcVar, nvb nvbVar) {
        super(context, i, -1, false, fkcVar, kkcVar, null, nvbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        if (view != null) {
            float M = ul.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                ul.K(this, new wj7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
