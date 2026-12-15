// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f87 extends ul8 {
    public final /* synthetic */ j87 a;

    public f87(j87 j87Var) {
        this.a = j87Var;
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            j87 j87Var = this.a;
            if (i < j87Var.R.size()) {
                j87Var.y.f((TLRPC.BotInlineResult) j87Var.R.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // ul8, am8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            j87 j87Var = this.a;
            if (i < j87Var.R.size()) {
                int childCount = j87Var.getListView().getChildCount();
                Object obj = j87Var.R.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = j87Var.getListView().getChildAt(i2);
                    if (childAt instanceof mz2) {
                        mz2 mz2Var = (mz2) childAt;
                        if (mz2Var.getResult() == obj) {
                            imageReceiver = mz2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                bm8 bm8Var = new bm8();
                                bm8Var.b = iArr[0];
                                bm8Var.c = iArr[1];
                                bm8Var.d = j87Var.getListView();
                                bm8Var.a = imageReceiver;
                                bm8Var.e = imageReceiver.p();
                                bm8Var.h = imageReceiver.z();
                                return bm8Var;
                            }
                        }
                    }
                    imageReceiver = null;
                    if (imageReceiver == null) {
                    }
                }
            }
        }
        return null;
    }
}
