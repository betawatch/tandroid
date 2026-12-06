// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class al3 extends qj8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ xl3 b;

    public al3(xl3 xl3Var, boolean[] zArr) {
        this.b = xl3Var;
        this.a = zArr;
    }

    @Override // qj8, wj8
    public final CharSequence B(int i) {
        xl3 xl3Var = this.b;
        if (i < 0 || i >= xl3Var.F2.size() || !((ct6) xl3Var.F2.get(i)).b) {
            return xl3Var.D2();
        }
        return null;
    }

    @Override // qj8, wj8
    public final void C() {
        int i;
        xl3 xl3Var = this.b;
        zla zlaVar = xl3Var.I2;
        if (zlaVar != null) {
            i = ((e) xl3Var).currentAccount;
            zlaVar.i(i, xl3Var.F2);
        }
    }

    @Override // qj8, wj8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // qj8, wj8
    public final boolean H() {
        return this.b.F2();
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        xl3 xl3Var = this.b;
        ArrayList arrayList2 = xl3Var.K2;
        if (xl3Var.D1 != null && (arrayList = xl3Var.F2) != null && !arrayList.isEmpty()) {
            ct6 ct6Var = (ct6) xl3Var.F2.get(0);
            fk3 fk3Var = xl3Var.D1;
            CharSequence charSequence = ct6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            fk3Var.setFieldText(charSequence);
        }
        zla zlaVar = xl3Var.I2;
        if (zlaVar != null) {
            i4 = ((e) xl3Var).currentAccount;
            zlaVar.i(i4, xl3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || xl3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().B(true, false);
            return;
        }
        xl3Var.L2 = z;
        xl3Var.M2 = i2;
        xl3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(fk7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().B(true, false);
        xl3Var.E2.s(xl3Var, arrayList3, xl3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // qj8, wj8
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        xl3 xl3Var = this.b;
        zla zlaVar = xl3Var.I2;
        gf0 f = zlaVar != null ? zlaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        xj8 xj8Var = new xj8();
        xj8Var.b = iArr[0];
        xj8Var.c = iArr[1];
        xj8Var.d = xl3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        xj8Var.a = imageReceiver;
        xj8Var.e = imageReceiver.p();
        xj8Var.k = f.getScaleX();
        xj8Var.h = new int[]{ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f)};
        return xj8Var;
    }

    @Override // qj8, wj8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // qj8, wj8
    public final boolean b() {
        xl3 xl3Var = this.b;
        ArrayList arrayList = xl3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!ai3.B(longValue) && xl3Var.getMessagesController().M1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // qj8, wj8
    public final CharSequence d0(int i) {
        xl3 xl3Var = this.b;
        ArrayList arrayList = xl3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = xl3Var.F2.size();
        ArrayList arrayList2 = xl3Var.F2;
        if (size == 1) {
            return fg6.M0(((ct6) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((ct6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? fg6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? fg6.G(size, "ShareSendVideos", new Object[0]) : fg6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // qj8, wj8
    public final void f(CharSequence charSequence) {
        xl3 xl3Var = this.b;
        fk3 fk3Var = xl3Var.D1;
        if (fk3Var != null) {
            fk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = xl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ct6) obj).a = charSequence;
            }
        }
    }

    @Override // qj8, wj8
    public final boolean i() {
        TLRPC.User X1;
        xl3 xl3Var = this.b;
        ArrayList arrayList = xl3Var.K2;
        if (!arrayList.isEmpty()) {
            qh7 messagesController = xl3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (ai3.D(l.longValue()) && (X1 = messagesController.X1(l)) != null && !X1.bot && !ijc.D(X1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // qj8, wj8
    public final vr5 k(int i) {
        zla zlaVar = this.b.I2;
        gf0 f = zlaVar != null ? zlaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().p();
        }
        return null;
    }

    @Override // qj8, wj8
    public final void r() {
        fk3 fk3Var;
        zc1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        xl3 xl3Var = this.b;
        if (charSequence != null && (fk3Var = xl3Var.D1) != null) {
            fk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = xl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ct6) obj).a = charSequence;
            }
        }
    }

    @Override // qj8, wj8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // qj8, wj8
    public final int D(int i, lmc lmcVar) {
        return i;
    }
}
