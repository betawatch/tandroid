// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi0 implements ihe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pi0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ihe
    public final Object run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((e) obj).getSimpleMenuOverlay();
            case 1:
                return ((t42) obj).n0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).x());
            case 3:
                return ((d06) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((o04) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            case 6:
                return ((y8a) obj).N;
            default:
                return ((pxe) obj).Q0();
        }
    }
}
