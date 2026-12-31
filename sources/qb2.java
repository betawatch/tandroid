// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb2 implements mn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mn
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hc2) obj).B2();
                break;
            case 1:
                Iterator it = ((gd5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                z4a z4aVar = (z4a) obj;
                if (!cm5.b && z4aVar.getParent() != null) {
                    ((View) z4aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
