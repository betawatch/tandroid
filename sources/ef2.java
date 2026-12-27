// default package

import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef2 implements xn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ef2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xn
    public final void invalidate() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vf2) obj).z2();
                break;
            case 1:
                Iterator it = ((cl5) obj).i.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                break;
            default:
                zha zhaVar = (zha) obj;
                if (!ru5.b && zhaVar.getParent() != null) {
                    ((View) zhaVar.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
