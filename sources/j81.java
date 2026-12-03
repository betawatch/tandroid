// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class j81 extends bi8 {
    public mc9 a;
    public final /* synthetic */ v81 b;

    public j81(v81 v81Var) {
        this.b = v81Var;
    }

    @Override // bi8, hi8
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yoa yoaVar;
        mc9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                yoaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.S(childAt) == i && (childAt instanceof yoa)) {
                yoaVar = (yoa) childAt;
                break;
            }
            i2++;
        }
        if (yoaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        yoaVar.getLocationInWindow(iArr);
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = this.a;
        ImageReceiver imageReceiver = yoaVar.c;
        ii8Var.a = imageReceiver;
        ii8Var.e = imageReceiver.p();
        ii8Var.k = yoaVar.getScaleX();
        return ii8Var;
    }
}
