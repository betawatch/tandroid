// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fu7 extends kn8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ fc7 c;
    public final /* synthetic */ su7 d;

    public fu7(su7 su7Var, int i, fc7 fc7Var) {
        this.d = su7Var;
        this.b = i;
        this.c = fc7Var;
    }

    @Override // kn8, qn8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        this.a = null;
    }

    @Override // kn8, qn8
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (fc7Var != null) {
            su7 su7Var = this.d;
            ou7[] ou7VarArr = su7Var.b;
            int length = ou7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                nu7 nu7Var = ou7VarArr[i2].h;
                if (nu7Var != null && nu7Var.H) {
                    for (int i3 = 0; i3 < nu7Var.getChildCount(); i3++) {
                        View childAt = nu7Var.getChildAt(i3);
                        if (childAt instanceof cd4) {
                            cd4 cd4Var = (cd4) childAt;
                            ArrayList<fc7> media = cd4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                fc7 fc7Var2 = media.get(i4);
                                if (fc7Var2.i1() == fc7Var.i1() && fc7.E0(fc7Var2.k) == fc7.E0(fc7Var.k)) {
                                    ArrayList arrayList = cd4Var.N;
                                    mf0 mf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (mf0) arrayList.get(i4);
                                    if (mf0Var != null && mf0Var.isAttachedToWindow() && mf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        mf0Var.getLocationInWindow(iArr);
                                        rn8 rn8Var = new rn8();
                                        rn8Var.b = iArr[0];
                                        rn8Var.c = iArr[1];
                                        rn8Var.d = nu7Var;
                                        nu7Var.getLocationInWindow(iArr);
                                        rn8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                                        rn8Var.a = imageReceiver;
                                        rn8Var.e = imageReceiver.o();
                                        rn8Var.h = rn8Var.a.y();
                                        rn8Var.f = fc7.E0(fc7Var.k);
                                        rn8Var.j = su7Var.K0();
                                        this.a = rn8Var.a;
                                        return rn8Var;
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

    @Override // kn8, qn8
    public final void Y(zv1 zv1Var) {
        this.d.D1(zv1Var, this.b, this.c);
    }
}
