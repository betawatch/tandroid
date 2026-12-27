// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bp3 extends ss8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ yp3 b;

    public bp3(yp3 yp3Var, boolean[] zArr) {
        this.b = yp3Var;
        this.a = zArr;
    }

    @Override // ss8, ys8
    public final CharSequence B(int i) {
        yp3 yp3Var = this.b;
        if (i < 0 || i >= yp3Var.I2.size() || !((f17) yp3Var.I2.get(i)).b) {
            return yp3Var.L2();
        }
        return null;
    }

    @Override // ss8, ys8
    public final void C() {
        int i;
        yp3 yp3Var = this.b;
        kwa kwaVar = yp3Var.L2;
        if (kwaVar != null) {
            i = ((e) yp3Var).currentAccount;
            kwaVar.i(i, yp3Var.I2);
        }
    }

    @Override // ss8, ys8
    public final int G() {
        ArrayList arrayList = this.b.I2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // ss8, ys8
    public final boolean H() {
        return this.b.N2();
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        yp3 yp3Var = this.b;
        ArrayList arrayList2 = yp3Var.N2;
        if (yp3Var.G1 != null && (arrayList = yp3Var.I2) != null && !arrayList.isEmpty()) {
            f17 f17Var = (f17) yp3Var.I2.get(0);
            go3 go3Var = yp3Var.G1;
            CharSequence charSequence = f17Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            go3Var.setFieldText(charSequence);
        }
        kwa kwaVar = yp3Var.L2;
        if (kwaVar != null) {
            i4 = ((e) yp3Var).currentAccount;
            kwaVar.i(i4, yp3Var.I2);
        }
        if ((z && i2 == 0 && !z2) || yp3Var.H2 == null || arrayList2.isEmpty()) {
            PhotoViewer.s0().B(true, false);
            return;
        }
        yp3Var.O2 = z;
        yp3Var.P2 = i2;
        yp3Var.R2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(ls7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.s0().B(true, false);
        yp3Var.H2.s(yp3Var, arrayList3, yp3Var.G1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yp3 yp3Var = this.b;
        kwa kwaVar = yp3Var.L2;
        vg0 f = kwaVar != null ? kwaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        zs8 zs8Var = new zs8();
        zs8Var.b = iArr[0];
        zs8Var.c = iArr[1];
        zs8Var.d = yp3Var.L2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        zs8Var.a = imageReceiver;
        zs8Var.e = imageReceiver.o();
        zs8Var.k = f.getScaleX();
        zs8Var.h = new int[]{an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f)};
        return zs8Var;
    }

    @Override // ss8, ys8
    public final long a() {
        ArrayList arrayList = this.b.N2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // ss8, ys8
    public final boolean b() {
        yp3 yp3Var = this.b;
        ArrayList arrayList = yp3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!cm3.B(longValue) && yp3Var.getMessagesController().Q1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ss8, ys8
    public final CharSequence d0(int i) {
        yp3 yp3Var = this.b;
        ArrayList arrayList = yp3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = yp3Var.I2.size();
        ArrayList arrayList2 = yp3Var.I2;
        if (size == 1) {
            return oo6.M0(((f17) arrayList2.get(0)).b ? 2131753886 : 2131753901, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((f17) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? oo6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? oo6.G(size, "ShareSendVideos", new Object[0]) : oo6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // ss8, ys8
    public final void f(CharSequence charSequence) {
        yp3 yp3Var = this.b;
        go3 go3Var = yp3Var.G1;
        if (go3Var != null) {
            go3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = yp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((f17) obj).a = charSequence;
            }
        }
    }

    @Override // ss8, ys8
    public final boolean i() {
        TLRPC.User b2;
        yp3 yp3Var = this.b;
        ArrayList arrayList = yp3Var.N2;
        if (!arrayList.isEmpty()) {
            wp7 messagesController = yp3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (cm3.D(l.longValue()) && (b2 = messagesController.b2(l)) != null && !b2.bot && !nee.D(b2)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ss8, ys8
    public final oz5 k(int i) {
        kwa kwaVar = this.b.L2;
        vg0 f = kwaVar != null ? kwaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().o();
        }
        return null;
    }

    @Override // ss8, ys8
    public final void r() {
        go3 go3Var;
        qe1 d0;
        PhotoViewer s0 = PhotoViewer.s0();
        CharSequence charSequence = null;
        if (s0.W0() && (d0 = s0.d0()) != null) {
            charSequence = d0.getText();
        }
        yp3 yp3Var = this.b;
        if (charSequence != null && (go3Var = yp3Var.G1) != null) {
            go3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = yp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((f17) obj).a = charSequence;
            }
        }
    }

    @Override // ss8, ys8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // ss8, ys8
    public final int D(int i, die dieVar) {
        return i;
    }
}
