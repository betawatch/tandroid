// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c7a {
    public final vm9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public c7a(vm9 vm9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = vm9Var;
        paint.setStrokeWidth(nm.M(1.33f));
    }
}
