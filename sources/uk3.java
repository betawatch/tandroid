// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uk3 extends ij8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ rl3 b;

    public uk3(rl3 rl3Var, boolean[] zArr) {
        this.b = rl3Var;
        this.a = zArr;
    }

    @Override // ij8, oj8
    public final CharSequence B(int i) {
        rl3 rl3Var = this.b;
        if (i < 0 || i >= rl3Var.F2.size() || !((ws6) rl3Var.F2.get(i)).b) {
            return rl3Var.E2();
        }
        return null;
    }

    @Override // ij8, oj8
    public final void C() {
        int i;
        rl3 rl3Var = this.b;
        nla nlaVar = rl3Var.I2;
        if (nlaVar != null) {
            i = ((e) rl3Var).currentAccount;
            nlaVar.i(i, rl3Var.F2);
        }
    }

    @Override // ij8, oj8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // ij8, oj8
    public final boolean H() {
        return this.b.G2();
    }

    @Override // ij8, oj8
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        rl3 rl3Var = this.b;
        ArrayList arrayList2 = rl3Var.K2;
        if (rl3Var.D1 != null && (arrayList = rl3Var.F2) != null && !arrayList.isEmpty()) {
            ws6 ws6Var = (ws6) rl3Var.F2.get(0);
            zj3 zj3Var = rl3Var.D1;
            CharSequence charSequence = ws6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            zj3Var.setFieldText(charSequence);
        }
        nla nlaVar = rl3Var.I2;
        if (nlaVar != null) {
            i4 = ((e) rl3Var).currentAccount;
            nlaVar.i(i4, rl3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || rl3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().B(true, false);
            return;
        }
        rl3Var.L2 = z;
        rl3Var.M2 = i2;
        rl3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(zj7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().B(true, false);
        rl3Var.E2.r(rl3Var, arrayList3, rl3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // ij8, oj8
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rl3 rl3Var = this.b;
        nla nlaVar = rl3Var.I2;
        bf0 f = nlaVar != null ? nlaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        pj8 pj8Var = new pj8();
        pj8Var.b = iArr[0];
        pj8Var.c = iArr[1];
        pj8Var.d = rl3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        pj8Var.a = imageReceiver;
        pj8Var.e = imageReceiver.p();
        pj8Var.k = f.getScaleX();
        pj8Var.h = new int[]{pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f)};
        return pj8Var;
    }

    @Override // ij8, oj8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // ij8, oj8
    public final boolean b() {
        rl3 rl3Var = this.b;
        ArrayList arrayList = rl3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!uh3.B(longValue) && rl3Var.getMessagesController().M1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ij8, oj8
    public final CharSequence d0(int i) {
        rl3 rl3Var = this.b;
        ArrayList arrayList = rl3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = rl3Var.F2.size();
        ArrayList arrayList2 = rl3Var.F2;
        if (size == 1) {
            return ag6.M0(((ws6) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((ws6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? ag6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? ag6.G(size, "ShareSendVideos", new Object[0]) : ag6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // ij8, oj8
    public final void f(CharSequence charSequence) {
        rl3 rl3Var = this.b;
        zj3 zj3Var = rl3Var.D1;
        if (zj3Var != null) {
            zj3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = rl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ws6) obj).a = charSequence;
            }
        }
    }

    @Override // ij8, oj8
    public final boolean i() {
        TLRPC.User X1;
        rl3 rl3Var = this.b;
        ArrayList arrayList = rl3Var.K2;
        if (!arrayList.isEmpty()) {
            kh7 messagesController = rl3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (uh3.D(l.longValue()) && (X1 = messagesController.X1(l)) != null && !X1.bot && !bjc.D(X1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ij8, oj8
    public final or5 k(int i) {
        nla nlaVar = this.b.I2;
        bf0 f = nlaVar != null ? nlaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().p();
        }
        return null;
    }

    @Override // ij8, oj8
    public final void r() {
        zj3 zj3Var;
        uc1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        rl3 rl3Var = this.b;
        if (charSequence != null && (zj3Var = rl3Var.D1) != null) {
            zj3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = rl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ws6) obj).a = charSequence;
            }
        }
    }

    @Override // ij8, oj8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // ij8, oj8
    public final int D(int i, emc emcVar) {
        return i;
    }
}
