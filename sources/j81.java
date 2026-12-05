// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j81 extends ij8 {
    public td9 a;
    public final /* synthetic */ v81 b;

    public j81(v81 v81Var) {
        this.b = v81Var;
    }

    @Override // ij8, oj8
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        fqa fqaVar;
        td9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                fqaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.S(childAt) == i && (childAt instanceof fqa)) {
                fqaVar = (fqa) childAt;
                break;
            }
            i2++;
        }
        if (fqaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        fqaVar.getLocationInWindow(iArr);
        pj8 pj8Var = new pj8();
        pj8Var.b = iArr[0];
        pj8Var.c = iArr[1];
        pj8Var.d = this.a;
        ImageReceiver imageReceiver = fqaVar.c;
        pj8Var.a = imageReceiver;
        pj8Var.e = imageReceiver.p();
        pj8Var.k = fqaVar.getScaleX();
        return pj8Var;
    }
}
