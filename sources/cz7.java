// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cz7 extends js8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ug7 c;
    public final /* synthetic */ pz7 d;

    public cz7(pz7 pz7Var, int i, ug7 ug7Var) {
        this.d = pz7Var;
        this.b = i;
        this.c = ug7Var;
    }

    @Override // js8, ps8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.u0(true, true);
        }
        this.a = null;
    }

    @Override // js8, ps8
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (ug7Var != null) {
            pz7 pz7Var = this.d;
            lz7[] lz7VarArr = pz7Var.b;
            int length = lz7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                kz7 kz7Var = lz7VarArr[i2].g;
                if (kz7Var != null && kz7Var.K) {
                    for (int i3 = 0; i3 < kz7Var.getChildCount(); i3++) {
                        View childAt = kz7Var.getChildAt(i3);
                        if (childAt instanceof tg4) {
                            tg4 tg4Var = (tg4) childAt;
                            ArrayList<ug7> media = tg4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                ug7 ug7Var2 = media.get(i4);
                                if (ug7Var2.f1() == ug7Var.f1() && ug7.B0(ug7Var2.k) == ug7.B0(ug7Var.k)) {
                                    ArrayList arrayList = tg4Var.P;
                                    xf0 xf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (xf0) arrayList.get(i4);
                                    if (xf0Var != null && xf0Var.isAttachedToWindow() && xf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        xf0Var.getLocationInWindow(iArr);
                                        qs8 qs8Var = new qs8();
                                        qs8Var.b = iArr[0];
                                        qs8Var.c = iArr[1];
                                        qs8Var.d = kz7Var;
                                        kz7Var.getLocationInWindow(iArr);
                                        qs8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                                        qs8Var.a = imageReceiver;
                                        qs8Var.e = imageReceiver.o();
                                        qs8Var.h = qs8Var.a.y();
                                        qs8Var.f = ug7.B0(ug7Var.k);
                                        qs8Var.j = pz7Var.U0();
                                        this.a = qs8Var.a;
                                        return qs8Var;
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

    @Override // js8, ps8
    public final void Y(zw1 zw1Var) {
        this.d.M1(zw1Var, this.b, this.c);
    }
}
