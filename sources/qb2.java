// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb2 implements dm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qb2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dm
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ec2) obj).r2();
                break;
            case 1:
                Iterator it = ((w95) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                h3a h3aVar = (h3a) obj;
                if (!qj5.b && h3aVar.getParent() != null) {
                    ((View) h3aVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
