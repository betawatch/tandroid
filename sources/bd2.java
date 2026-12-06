// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd2 implements rm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bd2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rm
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qd2) obj).q2();
                break;
            case 1:
                Iterator it = ((id5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                a8a a8aVar = (a8a) obj;
                if (!an5.b && a8aVar.getParent() != null) {
                    ((View) a8aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
