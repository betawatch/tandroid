// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dl3 extends nk8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ am3 b;

    public dl3(am3 am3Var, boolean[] zArr) {
        this.b = am3Var;
        this.a = zArr;
    }

    @Override // nk8, uk8
    public final CharSequence B(int i) {
        am3 am3Var = this.b;
        if (i < 0 || i >= am3Var.F2.size() || !((vt6) am3Var.F2.get(i)).b) {
            return am3Var.E2();
        }
        return null;
    }

    @Override // nk8, uk8
    public final void C() {
        int i;
        am3 am3Var = this.b;
        oma omaVar = am3Var.I2;
        if (omaVar != null) {
            i = ((e) am3Var).currentAccount;
            omaVar.i(i, am3Var.F2);
        }
    }

    @Override // nk8, uk8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // nk8, uk8
    public final boolean H() {
        return this.b.G2();
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        am3 am3Var = this.b;
        ArrayList arrayList2 = am3Var.K2;
        if (am3Var.D1 != null && (arrayList = am3Var.F2) != null && !arrayList.isEmpty()) {
            vt6 vt6Var = (vt6) am3Var.F2.get(0);
            ik3 ik3Var = am3Var.D1;
            CharSequence charSequence = vt6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            ik3Var.setFieldText(charSequence);
        }
        oma omaVar = am3Var.I2;
        if (omaVar != null) {
            i4 = ((e) am3Var).currentAccount;
            omaVar.i(i4, am3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || am3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().A(true, false);
            return;
        }
        am3Var.L2 = z;
        am3Var.M2 = i2;
        am3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(yk7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().A(true, false);
        am3Var.E2.t(am3Var, arrayList3, am3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // nk8, uk8
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        am3 am3Var = this.b;
        oma omaVar = am3Var.I2;
        lf0 f = omaVar != null ? omaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        vk8 vk8Var = new vk8();
        vk8Var.b = iArr[0];
        vk8Var.c = iArr[1];
        vk8Var.d = am3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        vk8Var.a = imageReceiver;
        vk8Var.e = imageReceiver.p();
        vk8Var.k = f.getScaleX();
        vk8Var.h = new int[]{am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f)};
        return vk8Var;
    }

    @Override // nk8, uk8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // nk8, uk8
    public final boolean b() {
        am3 am3Var = this.b;
        ArrayList arrayList = am3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!fi3.B(longValue) && am3Var.getMessagesController().M1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // nk8, uk8
    public final CharSequence d0(int i) {
        am3 am3Var = this.b;
        ArrayList arrayList = am3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = am3Var.F2.size();
        ArrayList arrayList2 = am3Var.F2;
        if (size == 1) {
            return jh6.M0(((vt6) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((vt6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? jh6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? jh6.G(size, "ShareSendVideos", new Object[0]) : jh6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // nk8, uk8
    public final void f(CharSequence charSequence) {
        am3 am3Var = this.b;
        ik3 ik3Var = am3Var.D1;
        if (ik3Var != null) {
            ik3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = am3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((vt6) obj).a = charSequence;
            }
        }
    }

    @Override // nk8, uk8
    public final boolean i() {
        TLRPC.User X1;
        am3 am3Var = this.b;
        ArrayList arrayList = am3Var.K2;
        if (!arrayList.isEmpty()) {
            li7 messagesController = am3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (fi3.D(l.longValue()) && (X1 = messagesController.X1(l)) != null && !X1.bot && !rjc.D(X1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // nk8, uk8
    public final ys5 k(int i) {
        oma omaVar = this.b.I2;
        lf0 f = omaVar != null ? omaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().p();
        }
        return null;
    }

    @Override // nk8, uk8
    public final void r() {
        ik3 ik3Var;
        ed1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        am3 am3Var = this.b;
        if (charSequence != null && (ik3Var = am3Var.D1) != null) {
            ik3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = am3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((vt6) obj).a = charSequence;
            }
        }
    }

    @Override // nk8, uk8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // nk8, uk8
    public final int D(int i, wmc wmcVar) {
        return i;
    }
}
