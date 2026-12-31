// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cla extends ei8 {
    public final /* synthetic */ dla a;

    public cla(dla dlaVar) {
        this.a = dlaVar;
    }

    @Override // ei8, ki8
    public final boolean K() {
        return true;
    }

    @Override // ei8, ki8
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        hc2 hc2Var;
        z77 messageObject;
        ela elaVar = this.a.c;
        yja yjaVar = elaVar.r;
        if (yjaVar != null) {
            int childCount = yjaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = elaVar.r.getChildAt(i2);
                if (!(childAt instanceof hc2) || z77Var == null || (messageObject = (hc2Var = (hc2) childAt).getMessageObject()) == null || messageObject.j1() != z77Var.j1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? hc2Var.b2(i) : hc2Var.b2(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    li8 li8Var = new li8();
                    li8Var.b = iArr[0];
                    li8Var.c = childAt.getPaddingTop() + iArr[1];
                    li8Var.d = elaVar.r;
                    li8Var.m = null;
                    li8Var.a = imageReceiver;
                    if (z) {
                        li8Var.e = imageReceiver.o();
                    }
                    li8Var.h = imageReceiver.y();
                    li8Var.j = 0;
                    li8Var.i = 0;
                    return li8Var;
                }
            }
        }
        return null;
    }
}
