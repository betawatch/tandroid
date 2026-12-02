// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig0 implements nhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ig0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nhc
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
                return ((xq5) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((fv3) obj).w());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            case 6:
                return ((yv9) obj).K;
            default:
                return ((xza) obj).j();
        }
    }
}
