// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc2 implements dm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dm
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yc2) obj).r2();
                break;
            case 1:
                Iterator it = ((yb5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                r5a r5aVar = (r5a) obj;
                if (!rl5.b && r5aVar.getParent() != null) {
                    ((View) r5aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
