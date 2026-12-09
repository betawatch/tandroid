// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qqa extends xk8 {
    public final /* synthetic */ rqa a;

    public qqa(rqa rqaVar) {
        this.a = rqaVar;
    }

    @Override // xk8, dl8
    public final boolean K() {
        return true;
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        vd2 vd2Var;
        pa7 messageObject;
        tqa tqaVar = this.a.c;
        ooa ooaVar = tqaVar.r;
        if (ooaVar != null) {
            int childCount = ooaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = tqaVar.r.getChildAt(i2);
                if (!(childAt instanceof vd2) || pa7Var == null || (messageObject = (vd2Var = (vd2) childAt).getMessageObject()) == null || messageObject.f1() != pa7Var.f1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? vd2Var.U1(i) : vd2Var.U1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    el8 el8Var = new el8();
                    el8Var.b = iArr[0];
                    el8Var.c = childAt.getPaddingTop() + iArr[1];
                    el8Var.d = tqaVar.r;
                    el8Var.m = null;
                    el8Var.a = imageReceiver;
                    if (z) {
                        el8Var.e = imageReceiver.p();
                    }
                    el8Var.h = imageReceiver.z();
                    el8Var.j = 0;
                    el8Var.i = 0;
                    return el8Var;
                }
            }
        }
        return null;
    }
}
