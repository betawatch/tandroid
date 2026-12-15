// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd2 implements ym {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ym
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yd2) obj).s2();
                break;
            case 1:
                Iterator it = ((kf5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                v9a v9aVar = (v9a) obj;
                if (!bp5.b && v9aVar.getParent() != null) {
                    ((View) v9aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
