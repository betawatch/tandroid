// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hp3 extends ws8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ eq3 b;

    public hp3(eq3 eq3Var, boolean[] zArr) {
        this.b = eq3Var;
        this.a = zArr;
    }

    @Override // ws8, ct8
    public final CharSequence B(int i) {
        eq3 eq3Var = this.b;
        if (i < 0 || i >= eq3Var.I2.size() || !((l17) eq3Var.I2.get(i)).b) {
            return eq3Var.L2();
        }
        return null;
    }

    @Override // ws8, ct8
    public final void C() {
        int i;
        eq3 eq3Var = this.b;
        swa swaVar = eq3Var.L2;
        if (swaVar != null) {
            i = ((e) eq3Var).currentAccount;
            swaVar.i(i, eq3Var.I2);
        }
    }

    @Override // ws8, ct8
    public final int G() {
        ArrayList arrayList = this.b.I2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // ws8, ct8
    public final boolean H() {
        return this.b.N2();
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        eq3 eq3Var = this.b;
        ArrayList arrayList2 = eq3Var.N2;
        if (eq3Var.G1 != null && (arrayList = eq3Var.I2) != null && !arrayList.isEmpty()) {
            l17 l17Var = (l17) eq3Var.I2.get(0);
            mo3 mo3Var = eq3Var.G1;
            CharSequence charSequence = l17Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            mo3Var.setFieldText(charSequence);
        }
        swa swaVar = eq3Var.L2;
        if (swaVar != null) {
            i4 = ((e) eq3Var).currentAccount;
            swaVar.i(i4, eq3Var.I2);
        }
        if ((z && i2 == 0 && !z2) || eq3Var.H2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().C(true, false);
            return;
        }
        eq3Var.O2 = z;
        eq3Var.P2 = i2;
        eq3Var.R2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(ps7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().C(true, false);
        eq3Var.H2.t(eq3Var, arrayList3, eq3Var.G1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // ws8, ct8
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        eq3 eq3Var = this.b;
        swa swaVar = eq3Var.L2;
        yg0 f = swaVar != null ? swaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        dt8 dt8Var = new dt8();
        dt8Var.b = iArr[0];
        dt8Var.c = iArr[1];
        dt8Var.d = eq3Var.L2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        dt8Var.a = imageReceiver;
        dt8Var.e = imageReceiver.o();
        dt8Var.k = f.getScaleX();
        dt8Var.h = new int[]{cn.M(6.0f), cn.M(6.0f), cn.M(6.0f), cn.M(6.0f)};
        return dt8Var;
    }

    @Override // ws8, ct8
    public final long a() {
        ArrayList arrayList = this.b.N2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // ws8, ct8
    public final boolean b() {
        eq3 eq3Var = this.b;
        ArrayList arrayList = eq3Var.N2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!im3.B(longValue) && eq3Var.getMessagesController().Q1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ws8, ct8
    public final CharSequence d0(int i) {
        eq3 eq3Var = this.b;
        ArrayList arrayList = eq3Var.I2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = eq3Var.I2.size();
        ArrayList arrayList2 = eq3Var.I2;
        if (size == 1) {
            return uo6.M0(((l17) arrayList2.get(0)).b ? 2131753886 : 2131753901, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((l17) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? uo6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? uo6.G(size, "ShareSendVideos", new Object[0]) : uo6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // ws8, ct8
    public final void f(CharSequence charSequence) {
        eq3 eq3Var = this.b;
        mo3 mo3Var = eq3Var.G1;
        if (mo3Var != null) {
            mo3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = eq3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((l17) obj).a = charSequence;
            }
        }
    }

    @Override // ws8, ct8
    public final boolean i() {
        TLRPC.User b2;
        eq3 eq3Var = this.b;
        ArrayList arrayList = eq3Var.N2;
        if (!arrayList.isEmpty()) {
            cq7 messagesController = eq3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (im3.D(l.longValue()) && (b2 = messagesController.b2(l)) != null && !b2.bot && !lvc.D(b2)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ws8, ct8
    public final vz5 k(int i) {
        swa swaVar = this.b.L2;
        yg0 f = swaVar != null ? swaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().o();
        }
        return null;
    }

    @Override // ws8, ct8
    public final void r() {
        mo3 mo3Var;
        ve1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.W0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        eq3 eq3Var = this.b;
        if (charSequence != null && (mo3Var = eq3Var.G1) != null) {
            mo3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = eq3Var.I2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((l17) obj).a = charSequence;
            }
        }
    }

    @Override // ws8, ct8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // ws8, ct8
    public final int D(int i, bzc bzcVar) {
        return i;
    }
}
