// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ij3 extends kf8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ dk3 b;

    public ij3(dk3 dk3Var, boolean[] zArr) {
        this.b = dk3Var;
        this.a = zArr;
    }

    @Override // kf8, qf8
    public final CharSequence B(int i) {
        dk3 dk3Var = this.b;
        if (i < 0 || i >= dk3Var.I2.size() || !((vp6) dk3Var.I2.get(i)).b) {
            return dk3Var.L2();
        }
        return null;
    }

    @Override // kf8, qf8
    public final void C() {
        int i;
        dk3 dk3Var = this.b;
        tda tdaVar = dk3Var.L2;
        if (tdaVar != null) {
            i = ((e) dk3Var).currentAccount;
            tdaVar.i(i, dk3Var.I2);
        }
    }

    @Override // kf8, qf8
    public final int G() {
        ArrayList arrayList = this.b.I2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // kf8, qf8
    public final boolean H() {
        return this.b.N2();
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        dk3 dk3Var = this.b;
        ArrayList arrayList2 = dk3Var.N2;
        if (dk3Var.G1 != null && (arrayList = dk3Var.I2) != null && !arrayList.isEmpty()) {
            vp6 vp6Var = (vp6) dk3Var.I2.get(0);
            qi3 qi3Var = dk3Var.G1;
            CharSequence charSequence = vp6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            qi3Var.setFieldText(charSequence);
        }
        tda tdaVar = dk3Var.L2;
        if (tdaVar != null) {
            i4 = ((e) dk3Var).currentAccount;
            tdaVar.i(i4, dk3Var.I2);
        }
        if ((z && i2 == 0 && !z2) || dk3Var.H2 == null || arrayList2.isEmpty()) {
            PhotoViewer.s0().A(true, false);
            return;
        }
        dk3Var.O2 = z;
        dk3Var.P2 = i2;
        dk3Var.R2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(gg7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.s0().A(true, false);
        dk3Var.H2.s(dk3Var, arrayList3, dk3Var.G1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        dk3 dk3Var = this.b;
        tda tdaVar = dk3Var.L2;
        vf0 f = tdaVar != null ? tdaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        rf8 rf8Var = new rf8();
        rf8Var.b = iArr[0];
        rf8Var.c = iArr[1];
        rf8Var.d = dk3Var.L2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        rf8Var.a = imageReceiver;
        rf8Var.e = imageReceiver.o();
        rf8Var.k = f.getScaleX();
        rf8Var.h = new int[]{pm.M(6.0f), pm.M(6.0f), pm.M(6.0f), pm.M(6.0f)};
        return rf8Var;
    }

    @Override // kf8, qf8
    public final long a() {
        ArrayList arrayList = this.b.N2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // kf8, qf8
    public final boolean b() {
        dk3 dk3Var = this.b;
        ArrayList arrayList = dk3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!pth.B(longValue) && dk3Var.getMessagesController().Q1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kf8, qf8
    public final CharSequence d0(int i) {
        dk3 dk3Var = this.b;
        ArrayList arrayList = dk3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = dk3Var.I2.size();
        ArrayList arrayList2 = dk3Var.I2;
        if (size == 1) {
            return md6.M0(((vp6) arrayList2.get(0)).b ? 2131753886 : 2131753901, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((vp6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? md6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? md6.G(size, "ShareSendVideos", new Object[0]) : md6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // kf8, qf8
    public final void f(CharSequence charSequence) {
        dk3 dk3Var = this.b;
        qi3 qi3Var = dk3Var.G1;
        if (qi3Var != null) {
            qi3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = dk3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((vp6) obj).a = charSequence;
            }
        }
    }

    @Override // kf8, qf8
    public final boolean i() {
        w8d b2;
        dk3 dk3Var = this.b;
        ArrayList arrayList = dk3Var.N2;
        if (!arrayList.isEmpty()) {
            rd7 messagesController = dk3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (pth.D(l.longValue()) && (b2 = messagesController.b2(l)) != null && !b2.bot && !hif.D(b2)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kf8, qf8
    public final xo5 k(int i) {
        tda tdaVar = this.b.L2;
        vf0 f = tdaVar != null ? tdaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().o();
        }
        return null;
    }

    @Override // kf8, qf8
    public final void r() {
        qi3 qi3Var;
        oc1 d0;
        PhotoViewer s0 = PhotoViewer.s0();
        CharSequence charSequence = null;
        if (s0.W0() && (d0 = s0.d0()) != null) {
            charSequence = d0.getText();
        }
        dk3 dk3Var = this.b;
        if (charSequence != null && (qi3Var = dk3Var.G1) != null) {
            qi3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = dk3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((vp6) obj).a = charSequence;
            }
        }
    }

    @Override // kf8, qf8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // kf8, qf8
    public final int D(int i, bmf bmfVar) {
        return i;
    }
}
