// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m34 extends qfc {
    public m34(Context context, int i, jic jicVar, oic oicVar, stb stbVar) {
        super(context, i, -1, false, jicVar, oicVar, null, stbVar, -1, 0);
        this.z2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        if (view != null) {
            float M = ol.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                ol.K(this, new fj7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
