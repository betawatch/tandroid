// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d91 extends hl8 {
    public kf9 a;
    public final /* synthetic */ p91 b;

    public d91(p91 p91Var) {
        this.b = p91Var;
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xqa xqaVar;
        kf9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                xqaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.U(childAt) == i && (childAt instanceof xqa)) {
                xqaVar = (xqa) childAt;
                break;
            }
            i2++;
        }
        if (xqaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        xqaVar.getLocationInWindow(iArr);
        ol8 ol8Var = new ol8();
        ol8Var.b = iArr[0];
        ol8Var.c = iArr[1];
        ol8Var.d = this.a;
        ImageReceiver imageReceiver = xqaVar.c;
        ol8Var.a = imageReceiver;
        ol8Var.e = imageReceiver.o();
        ol8Var.k = xqaVar.getScaleX();
        return ol8Var;
    }
}
