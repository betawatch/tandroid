// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eo3 extends js8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ bp3 b;

    public eo3(bp3 bp3Var, boolean[] zArr) {
        this.b = bp3Var;
        this.a = zArr;
    }

    @Override // js8, ps8
    public final CharSequence B(int i) {
        bp3 bp3Var = this.b;
        if (i < 0 || i >= bp3Var.I2.size() || !((p07) bp3Var.I2.get(i)).b) {
            return bp3Var.L2();
        }
        return null;
    }

    @Override // js8, ps8
    public final void C() {
        int i;
        bp3 bp3Var = this.b;
        cwa cwaVar = bp3Var.L2;
        if (cwaVar != null) {
            i = ((e) bp3Var).currentAccount;
            cwaVar.i(i, bp3Var.I2);
        }
    }

    @Override // js8, ps8
    public final int G() {
        ArrayList arrayList = this.b.I2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // js8, ps8
    public final boolean H() {
        return this.b.N2();
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        bp3 bp3Var = this.b;
        ArrayList arrayList2 = bp3Var.N2;
        if (bp3Var.G1 != null && (arrayList = bp3Var.I2) != null && !arrayList.isEmpty()) {
            p07 p07Var = (p07) bp3Var.I2.get(0);
            jn3 jn3Var = bp3Var.G1;
            CharSequence charSequence = p07Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            jn3Var.setFieldText(charSequence);
        }
        cwa cwaVar = bp3Var.L2;
        if (cwaVar != null) {
            i4 = ((e) bp3Var).currentAccount;
            cwaVar.i(i4, bp3Var.I2);
        }
        if ((z && i2 == 0 && !z2) || bp3Var.H2 == null || arrayList2.isEmpty()) {
            PhotoViewer.q0().A(true, false);
            return;
        }
        bp3Var.O2 = z;
        bp3Var.P2 = i2;
        bp3Var.R2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(rr7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.q0().A(true, false);
        bp3Var.H2.t(bp3Var, arrayList3, bp3Var.G1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // js8, ps8
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bp3 bp3Var = this.b;
        cwa cwaVar = bp3Var.L2;
        xf0 f = cwaVar != null ? cwaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        qs8 qs8Var = new qs8();
        qs8Var.b = iArr[0];
        qs8Var.c = iArr[1];
        qs8Var.d = bp3Var.L2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        qs8Var.a = imageReceiver;
        qs8Var.e = imageReceiver.o();
        qs8Var.k = f.getScaleX();
        qs8Var.h = new int[]{cm.M(6.0f), cm.M(6.0f), cm.M(6.0f), cm.M(6.0f)};
        return qs8Var;
    }

    @Override // js8, ps8
    public final long a() {
        ArrayList arrayList = this.b.N2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // js8, ps8
    public final boolean b() {
        bp3 bp3Var = this.b;
        ArrayList arrayList = bp3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!gl3.B(longValue) && bp3Var.getMessagesController().M1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // js8, ps8
    public final CharSequence d0(int i) {
        bp3 bp3Var = this.b;
        ArrayList arrayList = bp3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = bp3Var.I2.size();
        ArrayList arrayList2 = bp3Var.I2;
        if (size == 1) {
            return on6.M0(((p07) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((p07) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? on6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? on6.G(size, "ShareSendVideos", new Object[0]) : on6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // js8, ps8
    public final void f(CharSequence charSequence) {
        bp3 bp3Var = this.b;
        jn3 jn3Var = bp3Var.G1;
        if (jn3Var != null) {
            jn3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((p07) obj).a = charSequence;
            }
        }
    }

    @Override // js8, ps8
    public final boolean i() {
        TLRPC.User X1;
        bp3 bp3Var = this.b;
        ArrayList arrayList = bp3Var.N2;
        if (!arrayList.isEmpty()) {
            ep7 messagesController = bp3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (gl3.D(l.longValue()) && (X1 = messagesController.X1(l)) != null && !X1.bot && !muc.D(X1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // js8, ps8
    public final sy5 k(int i) {
        cwa cwaVar = this.b.L2;
        xf0 f = cwaVar != null ? cwaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().o();
        }
        return null;
    }

    @Override // js8, ps8
    public final void r() {
        jn3 jn3Var;
        yd1 c0;
        PhotoViewer q0 = PhotoViewer.q0();
        CharSequence charSequence = null;
        if (q0.V0() && (c0 = q0.c0()) != null) {
            charSequence = c0.getText();
        }
        bp3 bp3Var = this.b;
        if (charSequence != null && (jn3Var = bp3Var.G1) != null) {
            jn3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bp3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((p07) obj).a = charSequence;
            }
        }
    }

    @Override // js8, ps8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // js8, ps8
    public final int D(int i, byc bycVar) {
        return i;
    }
}
