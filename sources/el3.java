// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class el3 extends xk8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ bm3 b;

    public el3(bm3 bm3Var, boolean[] zArr) {
        this.b = bm3Var;
        this.a = zArr;
    }

    @Override // xk8, dl8
    public final CharSequence B(int i) {
        bm3 bm3Var = this.b;
        if (i < 0 || i >= bm3Var.F2.size() || !((hu6) bm3Var.F2.get(i)).b) {
            return bm3Var.D2();
        }
        return null;
    }

    @Override // xk8, dl8
    public final void C() {
        int i;
        bm3 bm3Var = this.b;
        vma vmaVar = bm3Var.I2;
        if (vmaVar != null) {
            i = ((e) bm3Var).currentAccount;
            vmaVar.i(i, bm3Var.F2);
        }
    }

    @Override // xk8, dl8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // xk8, dl8
    public final boolean H() {
        return this.b.F2();
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        bm3 bm3Var = this.b;
        ArrayList arrayList2 = bm3Var.K2;
        if (bm3Var.D1 != null && (arrayList = bm3Var.F2) != null && !arrayList.isEmpty()) {
            hu6 hu6Var = (hu6) bm3Var.F2.get(0);
            jk3 jk3Var = bm3Var.D1;
            CharSequence charSequence = hu6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            jk3Var.setFieldText(charSequence);
        }
        vma vmaVar = bm3Var.I2;
        if (vmaVar != null) {
            i4 = ((e) bm3Var).currentAccount;
            vmaVar.i(i4, bm3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || bm3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().B(true, false);
            return;
        }
        bm3Var.L2 = z;
        bm3Var.M2 = i2;
        bm3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(ll7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().B(true, false);
        bm3Var.E2.r(bm3Var, arrayList3, bm3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bm3 bm3Var = this.b;
        vma vmaVar = bm3Var.I2;
        lf0 f = vmaVar != null ? vmaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        el8 el8Var = new el8();
        el8Var.b = iArr[0];
        el8Var.c = iArr[1];
        el8Var.d = bm3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        el8Var.a = imageReceiver;
        el8Var.e = imageReceiver.p();
        el8Var.k = f.getScaleX();
        el8Var.h = new int[]{bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f)};
        return el8Var;
    }

    @Override // xk8, dl8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // xk8, dl8
    public final boolean b() {
        bm3 bm3Var = this.b;
        ArrayList arrayList = bm3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!gi3.B(longValue) && bm3Var.getMessagesController().M1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // xk8, dl8
    public final CharSequence d0(int i) {
        bm3 bm3Var = this.b;
        ArrayList arrayList = bm3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = bm3Var.F2.size();
        ArrayList arrayList2 = bm3Var.F2;
        if (size == 1) {
            return kh6.M0(((hu6) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((hu6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? kh6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? kh6.G(size, "ShareSendVideos", new Object[0]) : kh6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // xk8, dl8
    public final void f(CharSequence charSequence) {
        bm3 bm3Var = this.b;
        jk3 jk3Var = bm3Var.D1;
        if (jk3Var != null) {
            jk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bm3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hu6) obj).a = charSequence;
            }
        }
    }

    @Override // xk8, dl8
    public final boolean i() {
        TLRPC.User X1;
        bm3 bm3Var = this.b;
        ArrayList arrayList = bm3Var.K2;
        if (!arrayList.isEmpty()) {
            xi7 messagesController = bm3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (gi3.D(l.longValue()) && (X1 = messagesController.X1(l)) != null && !X1.bot && !bkc.D(X1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // xk8, dl8
    public final zs5 k(int i) {
        vma vmaVar = this.b.I2;
        lf0 f = vmaVar != null ? vmaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().p();
        }
        return null;
    }

    @Override // xk8, dl8
    public final void r() {
        jk3 jk3Var;
        ed1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        bm3 bm3Var = this.b;
        if (charSequence != null && (jk3Var = bm3Var.D1) != null) {
            jk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bm3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((hu6) obj).a = charSequence;
            }
        }
    }

    @Override // xk8, dl8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // xk8, dl8
    public final int D(int i, gnc gncVar) {
        return i;
    }
}
