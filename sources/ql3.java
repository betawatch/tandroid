// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ql3 extends kn8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ om3 b;

    public ql3(om3 om3Var, boolean[] zArr) {
        this.b = om3Var;
        this.a = zArr;
    }

    @Override // kn8, qn8
    public final CharSequence B(int i) {
        om3 om3Var = this.b;
        if (i < 0 || i >= om3Var.F2.size() || !((xv6) om3Var.F2.get(i)).b) {
            return om3Var.E2();
        }
        return null;
    }

    @Override // kn8, qn8
    public final void C() {
        int i;
        om3 om3Var = this.b;
        cqa cqaVar = om3Var.I2;
        if (cqaVar != null) {
            i = ((e) om3Var).currentAccount;
            cqaVar.i(i, om3Var.F2);
        }
    }

    @Override // kn8, qn8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // kn8, qn8
    public final boolean H() {
        return this.b.G2();
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        om3 om3Var = this.b;
        ArrayList arrayList2 = om3Var.K2;
        if (om3Var.D1 != null && (arrayList = om3Var.F2) != null && !arrayList.isEmpty()) {
            xv6 xv6Var = (xv6) om3Var.F2.get(0);
            vk3 vk3Var = om3Var.D1;
            CharSequence charSequence = xv6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            vk3Var.setFieldText(charSequence);
        }
        cqa cqaVar = om3Var.I2;
        if (cqaVar != null) {
            i4 = ((e) om3Var).currentAccount;
            cqaVar.i(i4, om3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || om3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.s0().C(true, false);
            return;
        }
        om3Var.L2 = z;
        om3Var.M2 = i2;
        om3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(dn7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.s0().C(true, false);
        om3Var.E2.r(om3Var, arrayList3, om3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // kn8, qn8
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        om3 om3Var = this.b;
        cqa cqaVar = om3Var.I2;
        mf0 f = cqaVar != null ? cqaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        rn8 rn8Var = new rn8();
        rn8Var.b = iArr[0];
        rn8Var.c = iArr[1];
        rn8Var.d = om3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        rn8Var.a = imageReceiver;
        rn8Var.e = imageReceiver.o();
        rn8Var.k = f.getScaleX();
        rn8Var.h = new int[]{bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f)};
        return rn8Var;
    }

    @Override // kn8, qn8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // kn8, qn8
    public final boolean b() {
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!qi3.B(longValue) && om3Var.getMessagesController().O1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kn8, qn8
    public final CharSequence d0(int i) {
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = om3Var.F2.size();
        ArrayList arrayList2 = om3Var.F2;
        if (size == 1) {
            return wi6.M0(((xv6) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((xv6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? wi6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? wi6.G(size, "ShareSendVideos", new Object[0]) : wi6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // kn8, qn8
    public final void f(CharSequence charSequence) {
        om3 om3Var = this.b;
        vk3 vk3Var = om3Var.D1;
        if (vk3Var != null) {
            vk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = om3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((xv6) obj).a = charSequence;
            }
        }
    }

    @Override // kn8, qn8
    public final boolean i() {
        TLRPC.User Z1;
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.K2;
        if (!arrayList.isEmpty()) {
            pk7 messagesController = om3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (qi3.D(l.longValue()) && (Z1 = messagesController.Z1(l)) != null && !Z1.bot && !moc.D(Z1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kn8, qn8
    public final iu5 k(int i) {
        cqa cqaVar = this.b.I2;
        mf0 f = cqaVar != null ? cqaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().o();
        }
        return null;
    }

    @Override // kn8, qn8
    public final void r() {
        vk3 vk3Var;
        ed1 d0;
        PhotoViewer s0 = PhotoViewer.s0();
        CharSequence charSequence = null;
        if (s0.W0() && (d0 = s0.d0()) != null) {
            charSequence = d0.getText();
        }
        om3 om3Var = this.b;
        if (charSequence != null && (vk3Var = om3Var.D1) != null) {
            vk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = om3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((xv6) obj).a = charSequence;
            }
        }
    }

    @Override // kn8, qn8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // kn8, qn8
    public final int D(int i, fsc fscVar) {
        return i;
    }
}
