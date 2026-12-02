// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ku {
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public final /* synthetic */ lu c;

    public ku(lu luVar) {
        this.c = luVar;
    }

    public final float a(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return 1000.0f / f;
    }
}
