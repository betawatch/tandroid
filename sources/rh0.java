// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh0 implements qvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qvc
    public final Object run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((e) obj).getSimpleMenuOverlay();
            case 1:
                return ((d42) obj).m0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).x());
            case 3:
                return ((ez5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((lz3) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            default:
                return ((r7a) obj).N;
        }
    }
}
