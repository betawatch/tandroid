// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qta extends kn8 {
    public final /* synthetic */ rta a;

    public qta(rta rtaVar) {
        this.a = rtaVar;
    }

    @Override // kn8, qn8
    public final boolean K() {
        return true;
    }

    @Override // kn8, qn8
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        yd2 yd2Var;
        fc7 messageObject;
        tta ttaVar = this.a.c;
        tra traVar = ttaVar.r;
        if (traVar != null) {
            int childCount = traVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ttaVar.r.getChildAt(i2);
                if (!(childAt instanceof yd2) || fc7Var == null || (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) == null || messageObject.i1() != fc7Var.i1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? yd2Var.Y1(i) : yd2Var.Y1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    rn8 rn8Var = new rn8();
                    rn8Var.b = iArr[0];
                    rn8Var.c = childAt.getPaddingTop() + iArr[1];
                    rn8Var.d = ttaVar.r;
                    rn8Var.m = null;
                    rn8Var.a = imageReceiver;
                    if (z) {
                        rn8Var.e = imageReceiver.o();
                    }
                    rn8Var.h = imageReceiver.y();
                    rn8Var.j = 0;
                    rn8Var.i = 0;
                    return rn8Var;
                }
            }
        }
        return null;
    }
}
