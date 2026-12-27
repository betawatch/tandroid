// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff2 implements xn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ff2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xn
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wf2) obj).z2();
                break;
            case 1:
                Iterator it = ((el5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                zia ziaVar = (zia) obj;
                if (!tu5.b && ziaVar.getParent() != null) {
                    ((View) ziaVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
