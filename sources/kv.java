// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kv {
    public final ArrayList a = new ArrayList();
    public final HashMap b = new HashMap();
    public final /* synthetic */ lv c;

    public kv(lv lvVar) {
        this.c = lvVar;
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
