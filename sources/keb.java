// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class keb extends l01 {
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
