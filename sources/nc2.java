// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc2 implements en {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // en
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bd2) obj).r2();
                break;
            case 1:
                Iterator it = ((sa5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                p3a p3aVar = (p3a) obj;
                if (!lk5.b && p3aVar.getParent() != null) {
                    ((View) p3aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
