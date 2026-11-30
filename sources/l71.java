// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l71 extends ye8 {
    public l99 a;
    public final /* synthetic */ x71 b;

    public l71(x71 x71Var) {
        this.b = x71Var;
    }

    @Override // ye8, ef8
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vla vlaVar;
        l99 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                vlaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.S(childAt) == i && (childAt instanceof vla)) {
                vlaVar = (vla) childAt;
                break;
            }
            i2++;
        }
        if (vlaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        vlaVar.getLocationInWindow(iArr);
        ff8 ff8Var = new ff8();
        ff8Var.b = iArr[0];
        ff8Var.c = iArr[1];
        ff8Var.d = this.a;
        ImageReceiver imageReceiver = vlaVar.c;
        ff8Var.a = imageReceiver;
        ff8Var.e = imageReceiver.p();
        ff8Var.k = vlaVar.getScaleX();
        return ff8Var;
    }
}
