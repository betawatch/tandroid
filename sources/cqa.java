// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cqa extends hl8 {
    public final /* synthetic */ dqa a;

    public cqa(dqa dqaVar) {
        this.a = dqaVar;
    }

    @Override // hl8, nl8
    public final boolean K() {
        return true;
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        od2 od2Var;
        xa7 messageObject;
        eqa eqaVar = this.a.c;
        roa roaVar = eqaVar.r;
        if (roaVar != null) {
            int childCount = roaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = eqaVar.r.getChildAt(i2);
                if (!(childAt instanceof od2) || xa7Var == null || (messageObject = (od2Var = (od2) childAt).getMessageObject()) == null || messageObject.j1() != xa7Var.j1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? od2Var.Z1(i) : od2Var.Z1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    ol8 ol8Var = new ol8();
                    ol8Var.b = iArr[0];
                    ol8Var.c = childAt.getPaddingTop() + iArr[1];
                    ol8Var.d = eqaVar.r;
                    ol8Var.m = null;
                    ol8Var.a = imageReceiver;
                    if (z) {
                        ol8Var.e = imageReceiver.o();
                    }
                    ol8Var.h = imageReceiver.y();
                    ol8Var.j = 0;
                    ol8Var.i = 0;
                    return ol8Var;
                }
            }
        }
        return null;
    }
}
