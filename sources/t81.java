// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t81 extends xk8 {
    public hf9 a;
    public final /* synthetic */ g91 b;

    public t81(g91 g91Var) {
        this.b = g91Var;
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ora oraVar;
        hf9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                oraVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.S(childAt) == i && (childAt instanceof ora)) {
                oraVar = (ora) childAt;
                break;
            }
            i2++;
        }
        if (oraVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        oraVar.getLocationInWindow(iArr);
        el8 el8Var = new el8();
        el8Var.b = iArr[0];
        el8Var.c = iArr[1];
        el8Var.d = this.a;
        ImageReceiver imageReceiver = oraVar.c;
        el8Var.a = imageReceiver;
        el8Var.e = imageReceiver.p();
        el8Var.k = oraVar.getScaleX();
        return el8Var;
    }
}
