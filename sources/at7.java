// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class at7 extends sl8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ bb7 c;
    public final /* synthetic */ nt7 d;

    public at7(nt7 nt7Var, int i, bb7 bb7Var) {
        this.d = nt7Var;
        this.b = i;
        this.c = bb7Var;
    }

    @Override // sl8, yl8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        this.a = null;
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (bb7Var != null) {
            nt7 nt7Var = this.d;
            jt7[] jt7VarArr = nt7Var.b;
            int length = jt7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                it7 it7Var = jt7VarArr[i2].g;
                if (it7Var != null && it7Var.H) {
                    for (int i3 = 0; i3 < it7Var.getChildCount(); i3++) {
                        View childAt = it7Var.getChildAt(i3);
                        if (childAt instanceof fd4) {
                            fd4 fd4Var = (fd4) childAt;
                            ArrayList<bb7> media = fd4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                bb7 bb7Var2 = media.get(i4);
                                if (bb7Var2.f1() == bb7Var.f1() && bb7.B0(bb7Var2.k) == bb7.B0(bb7Var.k)) {
                                    ArrayList arrayList = fd4Var.M;
                                    mf0 mf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (mf0) arrayList.get(i4);
                                    if (mf0Var != null && mf0Var.isAttachedToWindow() && mf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        mf0Var.getLocationInWindow(iArr);
                                        zl8 zl8Var = new zl8();
                                        zl8Var.b = iArr[0];
                                        zl8Var.c = iArr[1];
                                        zl8Var.d = it7Var;
                                        it7Var.getLocationInWindow(iArr);
                                        zl8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                                        zl8Var.a = imageReceiver;
                                        zl8Var.e = imageReceiver.p();
                                        zl8Var.h = zl8Var.a.z();
                                        zl8Var.f = bb7.B0(bb7Var.k);
                                        zl8Var.j = nt7Var.N0();
                                        this.a = zl8Var.a;
                                        return zl8Var;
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

    @Override // sl8, yl8
    public final void Y(gw1 gw1Var) {
        this.d.F1(gw1Var, this.b, this.c);
    }
}
