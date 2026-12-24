// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf2 implements zn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zn
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((eg2) obj).y2();
                break;
            case 1:
                Iterator it = ((nl5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                hja hjaVar = (hja) obj;
                if (!cv5.b && hjaVar.getParent() != null) {
                    ((View) hjaVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
