// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jga extends kf8 {
    public final /* synthetic */ yq a;

    public jga(yq yqVar) {
        this.a = yqVar;
    }

    @Override // kf8, qf8
    public final boolean K() {
        return true;
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        nb2 nb2Var;
        n57 messageObject;
        kga kgaVar = (kga) this.a.d;
        ifa ifaVar = kgaVar.r;
        if (ifaVar != null) {
            int childCount = ifaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = kgaVar.r.getChildAt(i2);
                if (!(childAt instanceof nb2) || n57Var == null || (messageObject = (nb2Var = (nb2) childAt).getMessageObject()) == null || messageObject.j1() != n57Var.j1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? nb2Var.b2(i) : nb2Var.b2(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    rf8 rf8Var = new rf8();
                    rf8Var.b = iArr[0];
                    rf8Var.c = childAt.getPaddingTop() + iArr[1];
                    rf8Var.d = kgaVar.r;
                    rf8Var.m = null;
                    rf8Var.a = imageReceiver;
                    if (z) {
                        rf8Var.e = imageReceiver.o();
                    }
                    rf8Var.h = imageReceiver.y();
                    rf8Var.j = 0;
                    rf8Var.i = 0;
                    return rf8Var;
                }
            }
        }
        return null;
    }
}
