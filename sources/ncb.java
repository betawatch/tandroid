// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ncb extends mz0 {
    public ArrayList U1;
    public LimitPreviewView V1;

    public final void T0(long j) {
        ArrayList arrayList = this.U1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.V1.k((TL_stars.StarGiftUpgradePrice) arrayList.get(0), j, (TL_stars.StarGiftUpgradePrice) y40.g(1, arrayList));
    }
}
