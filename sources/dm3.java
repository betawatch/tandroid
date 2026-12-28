// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dm3 extends hl8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ zm3 b;

    public dm3(zm3 zm3Var, boolean[] zArr) {
        this.b = zm3Var;
        this.a = zArr;
    }

    @Override // hl8, nl8
    public final CharSequence B(int i) {
        zm3 zm3Var = this.b;
        if (i < 0 || i >= zm3Var.I2.size() || !((uu6) zm3Var.I2.get(i)).b) {
            return zm3Var.L2();
        }
        return null;
    }

    @Override // hl8, nl8
    public final void C() {
        int i;
        zm3 zm3Var = this.b;
        ana anaVar = zm3Var.L2;
        if (anaVar != null) {
            i = ((e) zm3Var).currentAccount;
            anaVar.i(i, zm3Var.I2);
        }
    }

    @Override // hl8, nl8
    public final int G() {
        ArrayList arrayList = this.b.I2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // hl8, nl8
    public final boolean H() {
        return this.b.N2();
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        zm3 zm3Var = this.b;
        ArrayList arrayList2 = zm3Var.N2;
        if (zm3Var.G1 != null && (arrayList = zm3Var.I2) != null && !arrayList.isEmpty()) {
            uu6 uu6Var = (uu6) zm3Var.I2.get(0);
            jl3 jl3Var = zm3Var.G1;
            CharSequence charSequence = uu6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            jl3Var.setFieldText(charSequence);
        }
        ana anaVar = zm3Var.L2;
        if (anaVar != null) {
            i4 = ((e) zm3Var).currentAccount;
            anaVar.i(i4, zm3Var.I2);
        }
        if ((z && i2 == 0 && !z2) || zm3Var.H2 == null || arrayList2.isEmpty()) {
            PhotoViewer.s0().A(true, false);
            return;
        }
        zm3Var.O2 = z;
        zm3Var.P2 = i2;
        zm3Var.R2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(wl7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.s0().A(true, false);
        zm3Var.H2.t(zm3Var, arrayList3, zm3Var.G1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        zm3 zm3Var = this.b;
        ana anaVar = zm3Var.L2;
        cg0 f = anaVar != null ? anaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        ol8 ol8Var = new ol8();
        ol8Var.b = iArr[0];
        ol8Var.c = iArr[1];
        ol8Var.d = zm3Var.L2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        ol8Var.a = imageReceiver;
        ol8Var.e = imageReceiver.o();
        ol8Var.k = f.getScaleX();
        ol8Var.h = new int[]{nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f)};
        return ol8Var;
    }

    @Override // hl8, nl8
    public final long a() {
        ArrayList arrayList = this.b.N2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // hl8, nl8
    public final boolean b() {
        zm3 zm3Var = this.b;
        ArrayList arrayList = zm3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!fj3.B(longValue) && zm3Var.getMessagesController().Q1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // hl8, nl8
    public final CharSequence d0(int i) {
        zm3 zm3Var = this.b;
        ArrayList arrayList = zm3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = zm3Var.I2.size();
        ArrayList arrayList2 = zm3Var.I2;
        if (size == 1) {
            return ki6.M0(((uu6) arrayList2.get(0)).b ? 2131753886 : 2131753901, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((uu6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? ki6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? ki6.G(size, "ShareSendVideos", new Object[0]) : ki6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // hl8, nl8
    public final void f(CharSequence charSequence) {
        zm3 zm3Var = this.b;
        jl3 jl3Var = zm3Var.G1;
        if (jl3Var != null) {
            jl3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = zm3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((uu6) obj).a = charSequence;
            }
        }
    }

    @Override // hl8, nl8
    public final boolean i() {
        qzc b2;
        zm3 zm3Var = this.b;
        ArrayList arrayList = zm3Var.N2;
        if (!arrayList.isEmpty()) {
            gj7 messagesController = zm3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (fj3.D(l.longValue()) && (b2 = messagesController.b2(l)) != null && !b2.bot && !n6f.D(b2)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // hl8, nl8
    public final au5 k(int i) {
        ana anaVar = this.b.L2;
        cg0 f = anaVar != null ? anaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().o();
        }
        return null;
    }

    @Override // hl8, nl8
    public final void r() {
        jl3 jl3Var;
        id1 e0;
        PhotoViewer s0 = PhotoViewer.s0();
        CharSequence charSequence = null;
        if (s0.W0() && (e0 = s0.e0()) != null) {
            charSequence = e0.getText();
        }
        zm3 zm3Var = this.b;
        if (charSequence != null && (jl3Var = zm3Var.G1) != null) {
            jl3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = zm3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((uu6) obj).a = charSequence;
            }
        }
    }

    @Override // hl8, nl8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // hl8, nl8
    public final int D(int i, daf dafVar) {
        return i;
    }
}
