// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                Iterator it = ((jf5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                u9a u9aVar = (u9a) obj;
                if (!ap5.b && u9aVar.getParent() != null) {
                    ((View) u9aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
