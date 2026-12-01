// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                q5a q5aVar = (q5a) obj;
                if (!sl5.b && q5aVar.getParent() != null) {
                    ((View) q5aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
