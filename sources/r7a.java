// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r7a {
    public final fv9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public r7a(fv9 fv9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = fv9Var;
        paint.setStrokeWidth(bm.M(1.33f));
    }
}
