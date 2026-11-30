// default package

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class eqb extends Path {
    public static ArrayList d;
    public float a;
    public final ArrayList b;
    public int c;

    private eqb() {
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

    public /* synthetic */ eqb(int i) {
        this();
    }
}
