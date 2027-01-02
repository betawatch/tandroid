// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e14 extends ogf {
    public e14(Context context, int i, qjf qjfVar, vjf vjfVar, ave aveVar) {
        super(context, i, -1, false, qjfVar, vjfVar, null, aveVar, -1, 0);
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
                pm.K(this, new ce7((Object) this, (Object) view, i, (byte) 29));
            }
        }
    }
}
