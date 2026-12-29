// default package

import java.util.ArrayList;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t4b extends fz0 {
    public ArrayList U1;
    public LimitPreviewView V1;

    public final void U0(long j) {
        ArrayList arrayList = this.U1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.V1.k((btc) arrayList.get(0), j, (btc) h50.g(1, arrayList));
    }
}
