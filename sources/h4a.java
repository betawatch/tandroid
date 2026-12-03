// default package

import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class h4a {
    public final f1a a;
    public final ArrayList b = new ArrayList(50);
    public final ArrayList c = new ArrayList(50);
    public final Paint d;
    public RectF e;
    public long f;

    public h4a(f1a f1aVar) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = f1aVar;
        paint.setStrokeWidth(ol.M(1.33f));
    }
}
