// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rn7 extends kf8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ n57 c;
    public final /* synthetic */ eo7 d;

    public rn7(eo7 eo7Var, int i, n57 n57Var) {
        this.d = eo7Var;
        this.b = i;
        this.c = n57Var;
    }

    @Override // kf8, qf8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.t0(true, true);
        }
        this.a = null;
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (n57Var != null) {
            eo7 eo7Var = this.d;
            ao7[] ao7VarArr = eo7Var.b;
            int length = ao7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                zn7 zn7Var = ao7VarArr[i2].h;
                if (zn7Var != null && zn7Var.K) {
                    for (int i3 = 0; i3 < zn7Var.getChildCount(); i3++) {
                        View childAt = zn7Var.getChildAt(i3);
                        if (childAt instanceof ea4) {
                            ea4 ea4Var = (ea4) childAt;
                            ArrayList<n57> media = ea4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                n57 n57Var2 = media.get(i4);
                                if (n57Var2.j1() == n57Var.j1() && n57.E0(n57Var2.k) == n57.E0(n57Var.k)) {
                                    ArrayList arrayList = ea4Var.Q;
                                    vf0 vf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (vf0) arrayList.get(i4);
                                    if (vf0Var != null && vf0Var.isAttachedToWindow() && vf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        vf0Var.getLocationInWindow(iArr);
                                        rf8 rf8Var = new rf8();
                                        rf8Var.b = iArr[0];
                                        rf8Var.c = iArr[1];
                                        rf8Var.d = zn7Var;
                                        zn7Var.getLocationInWindow(iArr);
                                        rf8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = vf0Var.getImageReceiver();
                                        rf8Var.a = imageReceiver;
                                        rf8Var.e = imageReceiver.o();
                                        rf8Var.h = rf8Var.a.y();
                                        rf8Var.f = n57.E0(n57Var.k);
                                        rf8Var.j = eo7Var.R0();
                                        this.a = rf8Var.a;
                                        return rf8Var;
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

    @Override // kf8, qf8
    public final void Y(ku1 ku1Var) {
        this.d.K1(ku1Var, this.b, this.c);
    }
}
