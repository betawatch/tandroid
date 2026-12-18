// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me2 implements zm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ me2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zm
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bf2) obj).t2();
                break;
            case 1:
                Iterator it = ((gk5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                rha rhaVar = (rha) obj;
                if (!vt5.b && rhaVar.getParent() != null) {
                    ((View) rhaVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
