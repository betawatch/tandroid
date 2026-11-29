// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dk3 extends if8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ bl3 b;

    public dk3(bl3 bl3Var, boolean[] zArr) {
        this.b = bl3Var;
        this.a = zArr;
    }

    @Override // if8, of8
    public final CharSequence B(int i) {
        bl3 bl3Var = this.b;
        if (i < 0 || i >= bl3Var.F2.size() || !((lq6) bl3Var.F2.get(i)).b) {
            return bl3Var.E2();
        }
        return null;
    }

    @Override // if8, of8
    public final void C() {
        int i;
        bl3 bl3Var = this.b;
        mha mhaVar = bl3Var.I2;
        if (mhaVar != null) {
            i = ((e) bl3Var).currentAccount;
            mhaVar.i(i, bl3Var.F2);
        }
    }

    @Override // if8, of8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // if8, of8
    public final boolean H() {
        return this.b.G2();
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        bl3 bl3Var = this.b;
        ArrayList arrayList2 = bl3Var.K2;
        if (bl3Var.D1 != null && (arrayList = bl3Var.F2) != null && !arrayList.isEmpty()) {
            lq6 lq6Var = (lq6) bl3Var.F2.get(0);
            ij3 ij3Var = bl3Var.D1;
            CharSequence charSequence = lq6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            ij3Var.setFieldText(charSequence);
        }
        mha mhaVar = bl3Var.I2;
        if (mhaVar != null) {
            i4 = ((e) bl3Var).currentAccount;
            mhaVar.i(i4, bl3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || bl3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().z(true, false);
            return;
        }
        bl3Var.L2 = z;
        bl3Var.M2 = i2;
        bl3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(mh7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().z(true, false);
        bl3Var.E2.q(bl3Var, arrayList3, bl3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bl3 bl3Var = this.b;
        mha mhaVar = bl3Var.I2;
        df0 f = mhaVar != null ? mhaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        pf8 pf8Var = new pf8();
        pf8Var.b = iArr[0];
        pf8Var.c = iArr[1];
        pf8Var.d = bl3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        pf8Var.a = imageReceiver;
        pf8Var.e = imageReceiver.p();
        pf8Var.k = f.getScaleX();
        pf8Var.h = new int[]{hm.L(6.0f), hm.L(6.0f), hm.L(6.0f), hm.L(6.0f)};
        return pf8Var;
    }

    @Override // if8, of8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // if8, of8
    public final boolean b() {
        bl3 bl3Var = this.b;
        ArrayList arrayList = bl3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!fh3.B(longValue) && bl3Var.getMessagesController().N1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // if8, of8
    public final CharSequence d0(int i) {
        bl3 bl3Var = this.b;
        ArrayList arrayList = bl3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = bl3Var.F2.size();
        ArrayList arrayList2 = bl3Var.F2;
        if (size == 1) {
            return nd6.M0(((lq6) arrayList2.get(0)).b ? 2131753894 : 2131753909, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((lq6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? nd6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? nd6.G(size, "ShareSendVideos", new Object[0]) : nd6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // if8, of8
    public final void f(CharSequence charSequence) {
        bl3 bl3Var = this.b;
        ij3 ij3Var = bl3Var.D1;
        if (ij3Var != null) {
            ij3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((lq6) obj).a = charSequence;
            }
        }
    }

    @Override // if8, of8
    public final boolean i() {
        TLRPC.User Y1;
        bl3 bl3Var = this.b;
        ArrayList arrayList = bl3Var.K2;
        if (!arrayList.isEmpty()) {
            ye7 messagesController = bl3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (fh3.D(l.longValue()) && (Y1 = messagesController.Y1(l)) != null && !Y1.bot && !nec.D(Y1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // if8, of8
    public final hp5 k(int i) {
        mha mhaVar = this.b.I2;
        df0 f = mhaVar != null ? mhaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().p();
        }
        return null;
    }

    @Override // if8, of8
    public final void r() {
        ij3 ij3Var;
        vc1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        bl3 bl3Var = this.b;
        if (charSequence != null && (ij3Var = bl3Var.D1) != null) {
            ij3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = bl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((lq6) obj).a = charSequence;
            }
        }
    }

    @Override // if8, of8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // if8, of8
    public final int D(int i, qhc qhcVar) {
        return i;
    }
}
