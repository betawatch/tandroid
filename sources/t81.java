// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t81 extends nk8 {
    public ye9 a;
    public final /* synthetic */ g91 b;

    public t81(g91 g91Var) {
        this.b = g91Var;
    }

    @Override // nk8, uk8
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hra hraVar;
        ye9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                hraVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.S(childAt) == i && (childAt instanceof hra)) {
                hraVar = (hra) childAt;
                break;
            }
            i2++;
        }
        if (hraVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        hraVar.getLocationInWindow(iArr);
        vk8 vk8Var = new vk8();
        vk8Var.b = iArr[0];
        vk8Var.c = iArr[1];
        vk8Var.d = this.a;
        ImageReceiver imageReceiver = hraVar.c;
        vk8Var.a = imageReceiver;
        vk8Var.e = imageReceiver.p();
        vk8Var.k = hraVar.getScaleX();
        return vk8Var;
    }
}
