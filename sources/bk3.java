// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bk3 extends kh8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ yk3 b;

    public bk3(yk3 yk3Var, boolean[] zArr) {
        this.b = yk3Var;
        this.a = zArr;
    }

    @Override // kh8, qh8
    public final CharSequence B(int i) {
        yk3 yk3Var = this.b;
        if (i < 0 || i >= yk3Var.F2.size() || !((sr6) yk3Var.F2.get(i)).b) {
            return yk3Var.D2();
        }
        return null;
    }

    @Override // kh8, qh8
    public final void C() {
        int i;
        yk3 yk3Var = this.b;
        qja qjaVar = yk3Var.I2;
        if (qjaVar != null) {
            i = ((e) yk3Var).currentAccount;
            qjaVar.i(i, yk3Var.F2);
        }
    }

    @Override // kh8, qh8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // kh8, qh8
    public final boolean H() {
        return this.b.F2();
    }

    @Override // kh8, qh8
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        yk3 yk3Var = this.b;
        ArrayList arrayList2 = yk3Var.K2;
        if (yk3Var.D1 != null && (arrayList = yk3Var.F2) != null && !arrayList.isEmpty()) {
            sr6 sr6Var = (sr6) yk3Var.F2.get(0);
            gj3 gj3Var = yk3Var.D1;
            CharSequence charSequence = sr6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            gj3Var.setFieldText(charSequence);
        }
        qja qjaVar = yk3Var.I2;
        if (qjaVar != null) {
            i4 = ((e) yk3Var).currentAccount;
            qjaVar.i(i4, yk3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || yk3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().A(true, false);
            return;
        }
        yk3Var.L2 = z;
        yk3Var.M2 = i2;
        yk3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(ui7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().A(true, false);
        yk3Var.E2.q(yk3Var, arrayList3, yk3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // kh8, qh8
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yk3 yk3Var = this.b;
        qja qjaVar = yk3Var.I2;
        ne0 f = qjaVar != null ? qjaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        rh8 rh8Var = new rh8();
        rh8Var.b = iArr[0];
        rh8Var.c = iArr[1];
        rh8Var.d = yk3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        rh8Var.a = imageReceiver;
        rh8Var.e = imageReceiver.p();
        rh8Var.k = f.getScaleX();
        rh8Var.h = new int[]{gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f)};
        return rh8Var;
    }

    @Override // kh8, qh8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // kh8, qh8
    public final boolean b() {
        yk3 yk3Var = this.b;
        ArrayList arrayList = yk3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!bh3.B(longValue) && yk3Var.getMessagesController().M1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kh8, qh8
    public final CharSequence d0(int i) {
        yk3 yk3Var = this.b;
        ArrayList arrayList = yk3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = yk3Var.F2.size();
        ArrayList arrayList2 = yk3Var.F2;
        if (size == 1) {
            return ve6.M0(((sr6) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((sr6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? ve6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? ve6.G(size, "ShareSendVideos", new Object[0]) : ve6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // kh8, qh8
    public final void f(CharSequence charSequence) {
        yk3 yk3Var = this.b;
        gj3 gj3Var = yk3Var.D1;
        if (gj3Var != null) {
            gj3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = yk3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((sr6) obj).a = charSequence;
            }
        }
    }

    @Override // kh8, qh8
    public final boolean i() {
        TLRPC.User X1;
        yk3 yk3Var = this.b;
        ArrayList arrayList = yk3Var.K2;
        if (!arrayList.isEmpty()) {
            fg7 messagesController = yk3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (bh3.D(l.longValue()) && (X1 = messagesController.X1(l)) != null && !X1.bot && !ogc.D(X1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kh8, qh8
    public final mq5 k(int i) {
        qja qjaVar = this.b.I2;
        ne0 f = qjaVar != null ? qjaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().p();
        }
        return null;
    }

    @Override // kh8, qh8
    public final void r() {
        gj3 gj3Var;
        hc1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        yk3 yk3Var = this.b;
        if (charSequence != null && (gj3Var = yk3Var.D1) != null) {
            gj3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = yk3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((sr6) obj).a = charSequence;
            }
        }
    }

    @Override // kh8, qh8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // kh8, qh8
    public final int D(int i, sjc sjcVar) {
        return i;
    }
}
