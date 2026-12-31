// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eq7 extends ei8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ rq7 d;

    public eq7(rq7 rq7Var, int i, z77 z77Var) {
        this.d = rq7Var;
        this.b = i;
        this.c = z77Var;
    }

    @Override // ei8, ki8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        this.a = null;
    }

    @Override // ei8, ki8
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (z77Var != null) {
            rq7 rq7Var = this.d;
            nq7[] nq7VarArr = rq7Var.b;
            int length = nq7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                mq7 mq7Var = nq7VarArr[i2].h;
                if (mq7Var != null && mq7Var.K) {
                    for (int i3 = 0; i3 < mq7Var.getChildCount(); i3++) {
                        View childAt = mq7Var.getChildAt(i3);
                        if (childAt instanceof xb4) {
                            xb4 xb4Var = (xb4) childAt;
                            ArrayList<z77> media = xb4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                z77 z77Var2 = media.get(i4);
                                if (z77Var2.j1() == z77Var.j1() && z77.E0(z77Var2.k) == z77.E0(z77Var.k)) {
                                    ArrayList arrayList = xb4Var.Q;
                                    wf0 wf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (wf0) arrayList.get(i4);
                                    if (wf0Var != null && wf0Var.isAttachedToWindow() && wf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        wf0Var.getLocationInWindow(iArr);
                                        li8 li8Var = new li8();
                                        li8Var.b = iArr[0];
                                        li8Var.c = iArr[1];
                                        li8Var.d = mq7Var;
                                        mq7Var.getLocationInWindow(iArr);
                                        li8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = wf0Var.getImageReceiver();
                                        li8Var.a = imageReceiver;
                                        li8Var.e = imageReceiver.o();
                                        li8Var.h = li8Var.a.y();
                                        li8Var.f = z77.E0(z77Var.k);
                                        li8Var.j = rq7Var.R0();
                                        this.a = li8Var.a;
                                        return li8Var;
                                    }
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                }
                i2++;
            }
        }
        return null;
    }

    @Override // ei8, ki8
    public final void Y(wu1 wu1Var) {
        this.d.K1(wu1Var, this.b, this.c);
    }
}
