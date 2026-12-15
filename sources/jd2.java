// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                Iterator it = ((mf5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                x9a x9aVar = (x9a) obj;
                if (!dp5.b && x9aVar.getParent() != null) {
                    ((View) x9aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
