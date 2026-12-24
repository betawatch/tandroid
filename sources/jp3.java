// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jp3 extends wt8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ gq3 b;

    public jp3(gq3 gq3Var, boolean[] zArr) {
        this.b = gq3Var;
        this.a = zArr;
    }

    @Override // wt8, cu8
    public final CharSequence B(int i) {
        gq3 gq3Var = this.b;
        if (i < 0 || i >= gq3Var.I2.size() || !((a27) gq3Var.I2.get(i)).b) {
            return gq3Var.L2();
        }
        return null;
    }

    @Override // wt8, cu8
    public final void C() {
        int i;
        gq3 gq3Var = this.b;
        txa txaVar = gq3Var.L2;
        if (txaVar != null) {
            i = ((e) gq3Var).currentAccount;
            txaVar.i(i, gq3Var.I2);
        }
    }

    @Override // wt8, cu8
    public final int G() {
        ArrayList arrayList = this.b.I2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // wt8, cu8
    public final boolean H() {
        return this.b.N2();
    }

    @Override // wt8, cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        gq3 gq3Var = this.b;
        ArrayList arrayList2 = gq3Var.N2;
        if (gq3Var.G1 != null && (arrayList = gq3Var.I2) != null && !arrayList.isEmpty()) {
            a27 a27Var = (a27) gq3Var.I2.get(0);
            oo3 oo3Var = gq3Var.G1;
            CharSequence charSequence = a27Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            oo3Var.setFieldText(charSequence);
        }
        txa txaVar = gq3Var.L2;
        if (txaVar != null) {
            i4 = ((e) gq3Var).currentAccount;
            txaVar.i(i4, gq3Var.I2);
        }
        if ((z && i2 == 0 && !z2) || gq3Var.H2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().C(true, false);
            return;
        }
        gq3Var.O2 = z;
        gq3Var.P2 = i2;
        gq3Var.R2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(dt7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().C(true, false);
        gq3Var.H2.t(gq3Var, arrayList3, gq3Var.G1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // wt8, cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        gq3 gq3Var = this.b;
        txa txaVar = gq3Var.L2;
        yg0 f = txaVar != null ? txaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        du8 du8Var = new du8();
        du8Var.b = iArr[0];
        du8Var.c = iArr[1];
        du8Var.d = gq3Var.L2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        du8Var.a = imageReceiver;
        du8Var.e = imageReceiver.o();
        du8Var.k = f.getScaleX();
        du8Var.h = new int[]{cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f)};
        return du8Var;
    }

    @Override // wt8, cu8
    public final long a() {
        ArrayList arrayList = this.b.N2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // wt8, cu8
    public final boolean b() {
        gq3 gq3Var = this.b;
        ArrayList arrayList = gq3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!km3.B(longValue) && gq3Var.getMessagesController().P1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // wt8, cu8
    public final CharSequence d0(int i) {
        gq3 gq3Var = this.b;
        ArrayList arrayList = gq3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = gq3Var.I2.size();
        ArrayList arrayList2 = gq3Var.I2;
        if (size == 1) {
            return xo6.M0(((a27) arrayList2.get(0)).b ? 2131753886 : 2131753901, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((a27) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? xo6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? xo6.G(size, "ShareSendVideos", new Object[0]) : xo6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // wt8, cu8
    public final void f(CharSequence charSequence) {
        gq3 gq3Var = this.b;
        oo3 oo3Var = gq3Var.G1;
        if (oo3Var != null) {
            oo3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = gq3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((a27) obj).a = charSequence;
            }
        }
    }

    @Override // wt8, cu8
    public final boolean i() {
        TLRPC.User a2;
        gq3 gq3Var = this.b;
        ArrayList arrayList = gq3Var.N2;
        if (!arrayList.isEmpty()) {
            pq7 messagesController = gq3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (km3.D(l.longValue()) && (a2 = messagesController.a2(l)) != null && !a2.bot && !uwc.D(a2)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // wt8, cu8
    public final zz5 k(int i) {
        txa txaVar = this.b.L2;
        yg0 f = txaVar != null ? txaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().o();
        }
        return null;
    }

    @Override // wt8, cu8
    public final void r() {
        oo3 oo3Var;
        xe1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.W0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        gq3 gq3Var = this.b;
        if (charSequence != null && (oo3Var = gq3Var.G1) != null) {
            oo3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = gq3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((a27) obj).a = charSequence;
            }
        }
    }

    @Override // wt8, cu8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // wt8, cu8
    public final int D(int i, n0d n0dVar) {
        return i;
    }
}
