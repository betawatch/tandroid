// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class t81 extends kn8 {
    public bi9 a;
    public final /* synthetic */ g91 b;

    public t81(g91 g91Var) {
        this.b = g91Var;
    }

    @Override // kn8, qn8
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        nua nuaVar;
        bi9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                nuaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.U(childAt) == i && (childAt instanceof nua)) {
                nuaVar = (nua) childAt;
                break;
            }
            i2++;
        }
        if (nuaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        nuaVar.getLocationInWindow(iArr);
        rn8 rn8Var = new rn8();
        rn8Var.b = iArr[0];
        rn8Var.c = iArr[1];
        rn8Var.d = this.a;
        ImageReceiver imageReceiver = nuaVar.c;
        rn8Var.a = imageReceiver;
        rn8Var.e = imageReceiver.o();
        rn8Var.k = nuaVar.getScaleX();
        return rn8Var;
    }
}
