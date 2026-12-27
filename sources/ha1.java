// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ha1 extends ss8 {
    public pn9 a;
    public final /* synthetic */ ta1 b;

    public ha1(ta1 ta1Var) {
        this.b = ta1Var;
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        w0b w0bVar;
        pn9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                w0bVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.U(childAt) == i && (childAt instanceof w0b)) {
                w0bVar = (w0b) childAt;
                break;
            }
            i2++;
        }
        if (w0bVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        w0bVar.getLocationInWindow(iArr);
        zs8 zs8Var = new zs8();
        zs8Var.b = iArr[0];
        zs8Var.c = iArr[1];
        zs8Var.d = this.a;
        ImageReceiver imageReceiver = w0bVar.c;
        zs8Var.a = imageReceiver;
        zs8Var.e = imageReceiver.o();
        zs8Var.k = w0bVar.getScaleX();
        return zs8Var;
    }
}
