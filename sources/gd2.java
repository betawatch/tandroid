// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd2 implements ym {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ym
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vd2) obj).q2();
                break;
            case 1:
                Iterator it = ((me5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                u8a u8aVar = (u8a) obj;
                if (!eo5.b && u8aVar.getParent() != null) {
                    ((View) u8aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
