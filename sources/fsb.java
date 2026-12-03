// default package

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class fsb extends Path {
    public static ArrayList d;
    public float a;
    public final ArrayList b;
    public int c;

    private fsb() {
        this.a = 0.0f;
        this.b = new ArrayList(1);
        this.c = 0;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        ArrayList arrayList = d;
        RectF rectF = (arrayList == null || arrayList.size() <= 0) ? new RectF() : (RectF) d.remove(0);
        rectF.set(f, f2, f3, f4);
        this.b.add(rectF);
        this.c++;
        super.addRect(f, f2, f3, f4, direction);
        if (f4 > this.a) {
            this.a = f4;
        }
    }

    @Override // android.graphics.Path
    public final void reset() {
        super.reset();
        ArrayList arrayList = d;
        ArrayList arrayList2 = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList(arrayList2.size());
            d = arrayList;
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.c = 0;
        this.a = 0.0f;
    }

    public /* synthetic */ fsb(int i) {
        this();
    }
}
