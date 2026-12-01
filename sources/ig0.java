// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig0 implements khc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ig0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // khc
    public final Object run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((e) obj).getSimpleMenuOverlay();
            case 1:
                return ((j22) obj).n0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).w());
            case 3:
                return ((yq5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((gv3) obj).w());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            case 6:
                return ((xv9) obj).K;
            default:
                return ((wza) obj).j();
        }
    }
}
