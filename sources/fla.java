// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fla extends if8 {
    public final /* synthetic */ gla a;

    public fla(gla glaVar) {
        this.a = glaVar;
    }

    @Override // if8, of8
    public final boolean K() {
        return true;
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        bd2 bd2Var;
        s67 messageObject;
        ila ilaVar = this.a.c;
        eja ejaVar = ilaVar.r;
        if (ejaVar != null) {
            int childCount = ejaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ilaVar.r.getChildAt(i2);
                if (!(childAt instanceof bd2) || s67Var == null || (messageObject = (bd2Var = (bd2) childAt).getMessageObject()) == null || messageObject.e1() != s67Var.e1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? bd2Var.V1(i) : bd2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    pf8 pf8Var = new pf8();
                    pf8Var.b = iArr[0];
                    pf8Var.c = childAt.getPaddingTop() + iArr[1];
                    pf8Var.d = ilaVar.r;
                    pf8Var.m = null;
                    pf8Var.a = imageReceiver;
                    if (z) {
                        pf8Var.e = imageReceiver.p();
                    }
                    pf8Var.h = imageReceiver.z();
                    pf8Var.j = 0;
                    pf8Var.i = 0;
                    return pf8Var;
                }
            }
        }
        return null;
    }
}
