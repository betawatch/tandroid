// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d74 extends qsc {
    public d74(Context context, int i, rvc rvcVar, wvc wvcVar, f6c f6cVar) {
        super(context, i, -1, false, rvcVar, wvcVar, null, f6cVar, -1, 0);
        this.C2 = true;
        setOverScrollMode(2);
    }

    public final void S1(View view) {
        if (view != null) {
            float M = cm.M(92.0f);
            float width = getWidth() - M;
            float x = view.getX();
            float width2 = view.getWidth() + x;
            int i = x < M ? (int) (x - M) : width2 > width ? (int) (width2 - width) : 0;
            if (i != 0) {
                cm.K(this, new ir7((Object) this, (Object) view, i, (byte) 28));
            }
        }
    }
}
