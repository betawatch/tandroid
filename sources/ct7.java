// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ct7 extends ul8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ db7 c;
    public final /* synthetic */ pt7 d;

    public ct7(pt7 pt7Var, int i, db7 db7Var) {
        this.d = pt7Var;
        this.b = i;
        this.c = db7Var;
    }

    @Override // ul8, am8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        this.a = null;
    }

    @Override // ul8, am8
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (db7Var != null) {
            pt7 pt7Var = this.d;
            lt7[] lt7VarArr = pt7Var.b;
            int length = lt7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                kt7 kt7Var = lt7VarArr[i2].g;
                if (kt7Var != null && kt7Var.H) {
                    for (int i3 = 0; i3 < kt7Var.getChildCount(); i3++) {
                        View childAt = kt7Var.getChildAt(i3);
                        if (childAt instanceof fd4) {
                            fd4 fd4Var = (fd4) childAt;
                            ArrayList<db7> media = fd4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                db7 db7Var2 = media.get(i4);
                                if (db7Var2.f1() == db7Var.f1() && db7.B0(db7Var2.k) == db7.B0(db7Var.k)) {
                                    ArrayList arrayList = fd4Var.M;
                                    mf0 mf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (mf0) arrayList.get(i4);
                                    if (mf0Var != null && mf0Var.isAttachedToWindow() && mf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        mf0Var.getLocationInWindow(iArr);
                                        bm8 bm8Var = new bm8();
                                        bm8Var.b = iArr[0];
                                        bm8Var.c = iArr[1];
                                        bm8Var.d = kt7Var;
                                        kt7Var.getLocationInWindow(iArr);
                                        bm8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                                        bm8Var.a = imageReceiver;
                                        bm8Var.e = imageReceiver.p();
                                        bm8Var.h = bm8Var.a.z();
                                        bm8Var.f = db7.B0(db7Var.k);
                                        bm8Var.j = pt7Var.N0();
                                        this.a = bm8Var.a;
                                        return bm8Var;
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

    @Override // ul8, am8
    public final void Y(gw1 gw1Var) {
        this.d.F1(gw1Var, this.b, this.c);
    }
}
