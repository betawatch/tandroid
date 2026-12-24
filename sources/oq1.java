// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class oq1 extends kn8 {
    public final /* synthetic */ zv1 a;

    public oq1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            zv1 zv1Var = this.a;
            if (i < zv1Var.mb.size()) {
                zv1Var.yb((TLRPC.BotInlineResult) zv1Var.mb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // kn8, qn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hs1 hs1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            zv1 zv1Var = this.a;
            if (i < zv1Var.mb.size() && (hs1Var = zv1Var.Y1) != null && hs1Var.getListView() != null) {
                int childCount = zv1Var.Y1.getListView().getChildCount();
                Object obj = zv1Var.mb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = zv1Var.Y1.getListView().getChildAt(i2);
                    if (childAt instanceof jz2) {
                        jz2 jz2Var = (jz2) childAt;
                        if (jz2Var.getResult() == obj) {
                            imageReceiver = jz2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                rn8 rn8Var = new rn8();
                                rn8Var.b = iArr[0];
                                rn8Var.c = iArr[1];
                                rn8Var.d = zv1Var.Y1.getListView();
                                rn8Var.a = imageReceiver;
                                rn8Var.e = imageReceiver.o();
                                rn8Var.h = imageReceiver.y();
                                return rn8Var;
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
