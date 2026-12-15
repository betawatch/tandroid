// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u7a {
    public final iv9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public u7a(iv9 iv9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = iv9Var;
        paint.setStrokeWidth(bm.M(1.33f));
    }
}
