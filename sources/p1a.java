// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p1a {
    public final xy9 a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public p1a(xy9 xy9Var) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = xy9Var;
        paint.setStrokeWidth(hm.L(1.33f));
    }
}
