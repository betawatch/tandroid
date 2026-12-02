// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class r3a {
    public final n0a a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public r3a(n0a n0aVar) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = n0aVar;
        paint.setStrokeWidth(gl.M(1.33f));
    }
}
