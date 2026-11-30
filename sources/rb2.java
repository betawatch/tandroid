// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb2 implements em {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // em
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fc2) obj).r2();
                break;
            case 1:
                Iterator it = ((ab5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                o4a o4aVar = (o4a) obj;
                if (!uk5.b && o4aVar.getParent() != null) {
                    ((View) o4aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
