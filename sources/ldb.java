// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ldb extends k01 {
    public ArrayList U1;
    public LimitPreviewView V1;

    public final void U0(long j) {
        ArrayList arrayList = this.U1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.V1.k((TL_stars.StarGiftUpgradePrice) arrayList.get(0), j, (TL_stars.StarGiftUpgradePrice) y50.g(1, arrayList));
    }
}
