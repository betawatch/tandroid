// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s9a {
    public final gx9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public s9a(gx9 gx9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = gx9Var;
        paint.setStrokeWidth(bm.M(1.33f));
    }
}
