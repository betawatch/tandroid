// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class id2 implements ym {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ id2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ym
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yd2) obj).y2();
                break;
            case 1:
                Iterator it = ((yf5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                sba sbaVar = (sba) obj;
                if (!op5.b && sbaVar.getParent() != null) {
                    ((View) sbaVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
