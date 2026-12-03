// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
