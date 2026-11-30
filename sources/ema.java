// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ema extends gg8 {
    public final /* synthetic */ fma a;

    public ema(fma fmaVar) {
        this.a = fmaVar;
    }

    @Override // gg8, mg8
    public final boolean K() {
        return true;
    }

    @Override // gg8, mg8
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        fc2 fc2Var;
        a77 messageObject;
        hma hmaVar = this.a.c;
        dka dkaVar = hmaVar.r;
        if (dkaVar != null) {
            int childCount = dkaVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = hmaVar.r.getChildAt(i2);
                if (!(childAt instanceof fc2) || a77Var == null || (messageObject = (fc2Var = (fc2) childAt).getMessageObject()) == null || messageObject.e1() != a77Var.e1()) {
                    imageReceiver = null;
                } else {
                    ArrayList arrayList = messageObject.s0;
                    imageReceiver = (arrayList == null || i < 0 || i >= arrayList.size()) ? fc2Var.V1(i) : fc2Var.V1(((Integer) messageObject.s0.get(i)).intValue());
                }
                if (imageReceiver != null) {
                    int[] iArr = new int[2];
                    childAt.getLocationInWindow(iArr);
                    ng8 ng8Var = new ng8();
                    ng8Var.b = iArr[0];
                    ng8Var.c = childAt.getPaddingTop() + iArr[1];
                    ng8Var.d = hmaVar.r;
                    ng8Var.m = null;
                    ng8Var.a = imageReceiver;
                    if (z) {
                        ng8Var.e = imageReceiver.p();
                    }
                    ng8Var.h = imageReceiver.z();
                    ng8Var.j = 0;
                    ng8Var.i = 0;
                    return ng8Var;
                }
            }
        }
        return null;
    }
}
