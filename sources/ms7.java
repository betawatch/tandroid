// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ms7 extends xk8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ pa7 c;
    public final /* synthetic */ zs7 d;

    public ms7(zs7 zs7Var, int i, pa7 pa7Var) {
        this.d = zs7Var;
        this.b = i;
        this.c = pa7Var;
    }

    @Override // xk8, dl8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        this.a = null;
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (pa7Var != null) {
            zs7 zs7Var = this.d;
            vs7[] vs7VarArr = zs7Var.b;
            int length = vs7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                us7 us7Var = vs7VarArr[i2].g;
                if (us7Var != null && us7Var.H) {
                    for (int i3 = 0; i3 < us7Var.getChildCount(); i3++) {
                        View childAt = us7Var.getChildAt(i3);
                        if (childAt instanceof qc4) {
                            qc4 qc4Var = (qc4) childAt;
                            ArrayList<pa7> media = qc4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                pa7 pa7Var2 = media.get(i4);
                                if (pa7Var2.f1() == pa7Var.f1() && pa7.B0(pa7Var2.k) == pa7.B0(pa7Var.k)) {
                                    ArrayList arrayList = qc4Var.M;
                                    lf0 lf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (lf0) arrayList.get(i4);
                                    if (lf0Var != null && lf0Var.isAttachedToWindow() && lf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        lf0Var.getLocationInWindow(iArr);
                                        el8 el8Var = new el8();
                                        el8Var.b = iArr[0];
                                        el8Var.c = iArr[1];
                                        el8Var.d = us7Var;
                                        us7Var.getLocationInWindow(iArr);
                                        el8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                                        el8Var.a = imageReceiver;
                                        el8Var.e = imageReceiver.p();
                                        el8Var.h = el8Var.a.z();
                                        el8Var.f = pa7.B0(pa7Var.k);
                                        el8Var.j = zs7Var.M0();
                                        this.a = el8Var.a;
                                        return el8Var;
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

    @Override // xk8, dl8
    public final void Y(kw1 kw1Var) {
        this.d.E1(kw1Var, this.b, this.c);
    }
}
