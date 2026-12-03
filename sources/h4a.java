// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class h4a {
    public final d1a a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public h4a(d1a d1aVar) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = d1aVar;
        paint.setStrokeWidth(pl.M(1.33f));
    }
}
