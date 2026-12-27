// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ia1 extends st8 {
    public oo9 a;
    public final /* synthetic */ ua1 b;

    public ia1(ua1 ua1Var) {
        this.b = ua1Var;
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        v1b v1bVar;
        oo9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                v1bVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.U(childAt) == i && (childAt instanceof v1b)) {
                v1bVar = (v1b) childAt;
                break;
            }
            i2++;
        }
        if (v1bVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        v1bVar.getLocationInWindow(iArr);
        zt8 zt8Var = new zt8();
        zt8Var.b = iArr[0];
        zt8Var.c = iArr[1];
        zt8Var.d = this.a;
        ImageReceiver imageReceiver = v1bVar.c;
        zt8Var.a = imageReceiver;
        zt8Var.e = imageReceiver.o();
        zt8Var.k = v1bVar.getScaleX();
        return zt8Var;
    }
}
