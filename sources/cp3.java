// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cp3 extends st8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ zp3 b;

    public cp3(zp3 zp3Var, boolean[] zArr) {
        this.b = zp3Var;
        this.a = zArr;
    }

    @Override // st8, yt8
    public final CharSequence B(int i) {
        zp3 zp3Var = this.b;
        if (i < 0 || i >= zp3Var.I2.size() || !((t17) zp3Var.I2.get(i)).b) {
            return zp3Var.L2();
        }
        return null;
    }

    @Override // st8, yt8
    public final void C() {
        int i;
        zp3 zp3Var = this.b;
        kxa kxaVar = zp3Var.L2;
        if (kxaVar != null) {
            i = ((e) zp3Var).currentAccount;
            kxaVar.i(i, zp3Var.I2);
        }
    }

    @Override // st8, yt8
    public final int G() {
        ArrayList arrayList = this.b.I2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // st8, yt8
    public final boolean H() {
        return this.b.N2();
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        zp3 zp3Var = this.b;
        ArrayList arrayList2 = zp3Var.N2;
        if (zp3Var.G1 != null && (arrayList = zp3Var.I2) != null && !arrayList.isEmpty()) {
            t17 t17Var = (t17) zp3Var.I2.get(0);
            ho3 ho3Var = zp3Var.G1;
            CharSequence charSequence = t17Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            ho3Var.setFieldText(charSequence);
        }
        kxa kxaVar = zp3Var.L2;
        if (kxaVar != null) {
            i4 = ((e) zp3Var).currentAccount;
            kxaVar.i(i4, zp3Var.I2);
        }
        if ((z && i2 == 0 && !z2) || zp3Var.H2 == null || arrayList2.isEmpty()) {
            PhotoViewer.s0().B(true, false);
            return;
        }
        zp3Var.O2 = z;
        zp3Var.P2 = i2;
        zp3Var.R2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(zs7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.s0().B(true, false);
        zp3Var.H2.s(zp3Var, arrayList3, zp3Var.G1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        zp3 zp3Var = this.b;
        kxa kxaVar = zp3Var.L2;
        vg0 f = kxaVar != null ? kxaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        zt8 zt8Var = new zt8();
        zt8Var.b = iArr[0];
        zt8Var.c = iArr[1];
        zt8Var.d = zp3Var.L2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        zt8Var.a = imageReceiver;
        zt8Var.e = imageReceiver.o();
        zt8Var.k = f.getScaleX();
        zt8Var.h = new int[]{an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f)};
        return zt8Var;
    }

    @Override // st8, yt8
    public final long a() {
        ArrayList arrayList = this.b.N2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // st8, yt8
    public final boolean b() {
        zp3 zp3Var = this.b;
        ArrayList arrayList = zp3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!dm3.B(longValue) && zp3Var.getMessagesController().Q1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // st8, yt8
    public final CharSequence d0(int i) {
        zp3 zp3Var = this.b;
        ArrayList arrayList = zp3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = zp3Var.I2.size();
        ArrayList arrayList2 = zp3Var.I2;
        if (size == 1) {
            return qo6.M0(((t17) arrayList2.get(0)).b ? 2131753886 : 2131753901, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((t17) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? qo6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? qo6.G(size, "ShareSendVideos", new Object[0]) : qo6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // st8, yt8
    public final void f(CharSequence charSequence) {
        zp3 zp3Var = this.b;
        ho3 ho3Var = zp3Var.G1;
        if (ho3Var != null) {
            ho3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = zp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((t17) obj).a = charSequence;
            }
        }
    }

    @Override // st8, yt8
    public final boolean i() {
        TLRPC.User b2;
        zp3 zp3Var = this.b;
        ArrayList arrayList = zp3Var.N2;
        if (!arrayList.isEmpty()) {
            kq7 messagesController = zp3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (dm3.D(l.longValue()) && (b2 = messagesController.b2(l)) != null && !b2.bot && !zfe.D(b2)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // st8, yt8
    public final qz5 k(int i) {
        kxa kxaVar = this.b.L2;
        vg0 f = kxaVar != null ? kxaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().o();
        }
        return null;
    }

    @Override // st8, yt8
    public final void r() {
        ho3 ho3Var;
        re1 d0;
        PhotoViewer s0 = PhotoViewer.s0();
        CharSequence charSequence = null;
        if (s0.W0() && (d0 = s0.d0()) != null) {
            charSequence = d0.getText();
        }
        zp3 zp3Var = this.b;
        if (charSequence != null && (ho3Var = zp3Var.G1) != null) {
            ho3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = zp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((t17) obj).a = charSequence;
            }
        }
    }

    @Override // st8, yt8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // st8, yt8
    public final int D(int i, sje sjeVar) {
        return i;
    }
}
