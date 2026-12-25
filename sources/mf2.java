// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf2 implements zn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zn
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dg2) obj).y2();
                break;
            case 1:
                Iterator it = ((jl5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                gia giaVar = (gia) obj;
                if (!yu5.b && giaVar.getParent() != null) {
                    ((View) giaVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
