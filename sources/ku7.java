// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ku7 extends zm8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dc7 c;
    public final /* synthetic */ xu7 d;

    public ku7(xu7 xu7Var, int i, dc7 dc7Var) {
        this.d = xu7Var;
        this.b = i;
        this.c = dc7Var;
    }

    @Override // zm8, fn8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        this.a = null;
    }

    @Override // zm8, fn8
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (dc7Var != null) {
            xu7 xu7Var = this.d;
            tu7[] tu7VarArr = xu7Var.b;
            int length = tu7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                su7 su7Var = tu7VarArr[i2].h;
                if (su7Var != null && su7Var.K) {
                    for (int i3 = 0; i3 < su7Var.getChildCount(); i3++) {
                        View childAt = su7Var.getChildAt(i3);
                        if (childAt instanceof yd4) {
                            yd4 yd4Var = (yd4) childAt;
                            ArrayList<dc7> media = yd4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                dc7 dc7Var2 = media.get(i4);
                                if (dc7Var2.j1() == dc7Var.j1() && dc7.E0(dc7Var2.k) == dc7.E0(dc7Var.k)) {
                                    ArrayList arrayList = yd4Var.Q;
                                    cg0 cg0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (cg0) arrayList.get(i4);
                                    if (cg0Var != null && cg0Var.isAttachedToWindow() && cg0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        cg0Var.getLocationInWindow(iArr);
                                        gn8 gn8Var = new gn8();
                                        gn8Var.b = iArr[0];
                                        gn8Var.c = iArr[1];
                                        gn8Var.d = su7Var;
                                        su7Var.getLocationInWindow(iArr);
                                        gn8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                                        gn8Var.a = imageReceiver;
                                        gn8Var.e = imageReceiver.o();
                                        gn8Var.h = gn8Var.a.y();
                                        gn8Var.f = dc7.E0(dc7Var.k);
                                        gn8Var.j = xu7Var.R0();
                                        this.a = gn8Var.a;
                                        return gn8Var;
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

    @Override // zm8, fn8
    public final void Y(yv1 yv1Var) {
        this.d.K1(yv1Var, this.b, this.c);
    }
}
