// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh0 implements rmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gh0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rmc
    public final Object run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((e) obj).getSimpleMenuOverlay();
            case 1:
                return ((b32) obj).n0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).x());
            case 3:
                return ((iu5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((yw3) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            default:
                return ((d0a) obj).K;
        }
    }
}
