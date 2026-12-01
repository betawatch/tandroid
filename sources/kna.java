// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kna extends kh8 {
    public final /* synthetic */ lna a;

    public kna(lna lnaVar) {
        this.a = lnaVar;
    }

    @Override // kh8, qh8
    public final boolean K() {
        return true;
    }

    @Override // kh8, qh8
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        yc2 yc2Var;
        a87 messageObject;
        nna nnaVar = this.a.c;
        jla jlaVar = nnaVar.r;
        if (jlaVar != null) {
            int childCount = jlaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = nnaVar.r.getChildAt(i2);
                if (!(childAt instanceof yc2) || a87Var == null || (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) == null || messageObject.e1() != a87Var.e1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? yc2Var.V1(i) : yc2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    rh8 rh8Var = new rh8();
                    rh8Var.b = iArr[0];
                    rh8Var.c = childAt.getPaddingTop() + iArr[1];
                    rh8Var.d = nnaVar.r;
                    rh8Var.m = null;
                    rh8Var.a = imageReceiver;
                    if (z) {
                        rh8Var.e = imageReceiver.p();
                    }
                    rh8Var.h = imageReceiver.z();
                    rh8Var.j = 0;
                    rh8Var.i = 0;
                    return rh8Var;
                }
            }
        }
        return null;
    }
}
