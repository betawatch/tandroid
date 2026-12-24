// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class si0 implements cyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ si0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cyc
    public final Object run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((e) obj).getSimpleMenuOverlay();
            case 1:
                return ((a52) obj).m0();
            case 2:
                return Boolean.valueOf(((EditTextBoldCursor) obj).x());
            case 3:
                return ((l06) obj).getCloseIntoObject();
            case 4:
                return Boolean.valueOf(((t04) obj).x());
            case 5:
                return ((ProfileActivity) obj).getSimpleMenuOverlay();
            default:
                return ((f9a) obj).N;
        }
    }
}
