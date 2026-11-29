// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class k81 extends if8 {
    public u99 a;
    public final /* synthetic */ x81 b;

    public k81(x81 x81Var) {
        this.b = x81Var;
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        dma dmaVar;
        u99 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                dmaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.S(childAt) == i && (childAt instanceof dma)) {
                dmaVar = (dma) childAt;
                break;
            }
            i2++;
        }
        if (dmaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        dmaVar.getLocationInWindow(iArr);
        pf8 pf8Var = new pf8();
        pf8Var.b = iArr[0];
        pf8Var.c = iArr[1];
        pf8Var.d = this.a;
        ImageReceiver imageReceiver = dmaVar.c;
        pf8Var.a = imageReceiver;
        pf8Var.e = imageReceiver.p();
        pf8Var.k = dmaVar.getScaleX();
        return pf8Var;
    }
}
