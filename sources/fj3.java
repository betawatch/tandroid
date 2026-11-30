// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fj3 extends ye8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ dk3 b;

    public fj3(dk3 dk3Var, boolean[] zArr) {
        this.b = dk3Var;
        this.a = zArr;
    }

    @Override // ye8, ef8
    public final CharSequence B(int i) {
        dk3 dk3Var = this.b;
        if (i < 0 || i >= dk3Var.F2.size() || !((rp6) dk3Var.F2.get(i)).b) {
            return dk3Var.D2();
        }
        return null;
    }

    @Override // ye8, ef8
    public final void C() {
        int i;
        dk3 dk3Var = this.b;
        fha fhaVar = dk3Var.I2;
        if (fhaVar != null) {
            i = ((e) dk3Var).currentAccount;
            fhaVar.i(i, dk3Var.F2);
        }
    }

    @Override // ye8, ef8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // ye8, ef8
    public final boolean H() {
        return this.b.F2();
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        dk3 dk3Var = this.b;
        ArrayList arrayList2 = dk3Var.K2;
        if (dk3Var.D1 != null && (arrayList = dk3Var.F2) != null && !arrayList.isEmpty()) {
            rp6 rp6Var = (rp6) dk3Var.F2.get(0);
            ki3 ki3Var = dk3Var.D1;
            CharSequence charSequence = rp6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            ki3Var.setFieldText(charSequence);
        }
        fha fhaVar = dk3Var.I2;
        if (fhaVar != null) {
            i4 = ((e) dk3Var).currentAccount;
            fhaVar.i(i4, dk3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || dk3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.q0().A(true, false);
            return;
        }
        dk3Var.L2 = z;
        dk3Var.M2 = i2;
        dk3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(qg7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.q0().A(true, false);
        dk3Var.E2.q(dk3Var, arrayList3, dk3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // ye8, ef8
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        dk3 dk3Var = this.b;
        fha fhaVar = dk3Var.I2;
        de0 f = fhaVar != null ? fhaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        ff8 ff8Var = new ff8();
        ff8Var.b = iArr[0];
        ff8Var.c = iArr[1];
        ff8Var.d = dk3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        ff8Var.a = imageReceiver;
        ff8Var.e = imageReceiver.p();
        ff8Var.k = f.getScaleX();
        ff8Var.h = new int[]{gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f)};
        return ff8Var;
    }

    @Override // ye8, ef8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // ye8, ef8
    public final boolean b() {
        dk3 dk3Var = this.b;
        ArrayList arrayList = dk3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!fg3.B(longValue) && dk3Var.getMessagesController().M1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ye8, ef8
    public final CharSequence d0(int i) {
        dk3 dk3Var = this.b;
        ArrayList arrayList = dk3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = dk3Var.F2.size();
        ArrayList arrayList2 = dk3Var.F2;
        if (size == 1) {
            return sc6.M0(((rp6) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((rp6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? sc6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? sc6.G(size, "ShareSendVideos", new Object[0]) : sc6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // ye8, ef8
    public final void f(CharSequence charSequence) {
        dk3 dk3Var = this.b;
        ki3 ki3Var = dk3Var.D1;
        if (ki3Var != null) {
            ki3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = dk3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((rp6) obj).a = charSequence;
            }
        }
    }

    @Override // ye8, ef8
    public final boolean i() {
        TLRPC.User X1;
        dk3 dk3Var = this.b;
        ArrayList arrayList = dk3Var.K2;
        if (!arrayList.isEmpty()) {
            ce7 messagesController = dk3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (fg3.D(l.longValue()) && (X1 = messagesController.X1(l)) != null && !X1.bot && !cec.D(X1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ye8, ef8
    public final lo5 k(int i) {
        fha fhaVar = this.b.I2;
        de0 f = fhaVar != null ? fhaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().p();
        }
        return null;
    }

    @Override // ye8, ef8
    public final void r() {
        ki3 ki3Var;
        wb1 c0;
        PhotoViewer q0 = PhotoViewer.q0();
        CharSequence charSequence = null;
        if (q0.V0() && (c0 = q0.c0()) != null) {
            charSequence = c0.getText();
        }
        dk3 dk3Var = this.b;
        if (charSequence != null && (ki3Var = dk3Var.D1) != null) {
            ki3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = dk3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((rp6) obj).a = charSequence;
            }
        }
    }

    @Override // ye8, ef8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // ye8, ef8
    public final int D(int i, fhc fhcVar) {
        return i;
    }
}
