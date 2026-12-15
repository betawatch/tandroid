// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q4b extends yy0 {
    public ArrayList R1;
    public LimitPreviewView S1;

    public final void T0(long j) {
        ArrayList arrayList = this.R1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.S1.k((TL_stars.StarGiftUpgradePrice) arrayList.get(0), j, (TL_stars.StarGiftUpgradePrice) o40.h(1, arrayList));
    }
}
