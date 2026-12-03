// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i81 extends ai8 {
    public lc9 a;
    public final /* synthetic */ u81 b;

    public i81(u81 u81Var) {
        this.b = u81Var;
    }

    @Override // ai8, gi8
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xoa xoaVar;
        lc9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                xoaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.S(childAt) == i && (childAt instanceof xoa)) {
                xoaVar = (xoa) childAt;
                break;
            }
            i2++;
        }
        if (xoaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        xoaVar.getLocationInWindow(iArr);
        hi8 hi8Var = new hi8();
        hi8Var.b = iArr[0];
        hi8Var.c = iArr[1];
        hi8Var.d = this.a;
        ImageReceiver imageReceiver = xoaVar.c;
        hi8Var.a = imageReceiver;
        hi8Var.e = imageReceiver.p();
        hi8Var.k = xoaVar.getScaleX();
        return hi8Var;
    }
}
