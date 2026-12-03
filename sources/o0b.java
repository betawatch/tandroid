// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class o0b extends oy0 {
    public ArrayList R1;
    public LimitPreviewView S1;

    public final void T0(long j) {
        ArrayList arrayList = this.R1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.S1.k((TL_stars.StarGiftUpgradePrice) arrayList.get(0), j, (TL_stars.StarGiftUpgradePrice) a10.g(1, arrayList));
    }
}
