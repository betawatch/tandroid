// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rl3 extends ul8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ om3 b;

    public rl3(om3 om3Var, boolean[] zArr) {
        this.b = om3Var;
        this.a = zArr;
    }

    @Override // ul8, am8
    public final CharSequence B(int i) {
        om3 om3Var = this.b;
        if (i < 0 || i >= om3Var.F2.size() || !((wu6) om3Var.F2.get(i)).b) {
            return om3Var.E2();
        }
        return null;
    }

    @Override // ul8, am8
    public final void C() {
        int i;
        om3 om3Var = this.b;
        eoa eoaVar = om3Var.I2;
        if (eoaVar != null) {
            i = ((e) om3Var).currentAccount;
            eoaVar.i(i, om3Var.F2);
        }
    }

    @Override // ul8, am8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // ul8, am8
    public final boolean H() {
        return this.b.G2();
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        om3 om3Var = this.b;
        ArrayList arrayList2 = om3Var.K2;
        if (om3Var.D1 != null && (arrayList = om3Var.F2) != null && !arrayList.isEmpty()) {
            wu6 wu6Var = (wu6) om3Var.F2.get(0);
            wk3 wk3Var = om3Var.D1;
            CharSequence charSequence = wu6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            wk3Var.setFieldText(charSequence);
        }
        eoa eoaVar = om3Var.I2;
        if (eoaVar != null) {
            i4 = ((e) om3Var).currentAccount;
            eoaVar.i(i4, om3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || om3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().A(true, false);
            return;
        }
        om3Var.L2 = z;
        om3Var.M2 = i2;
        om3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(bm7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().A(true, false);
        om3Var.E2.r(om3Var, arrayList3, om3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // ul8, am8
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        om3 om3Var = this.b;
        eoa eoaVar = om3Var.I2;
        mf0 f = eoaVar != null ? eoaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        bm8 bm8Var = new bm8();
        bm8Var.b = iArr[0];
        bm8Var.c = iArr[1];
        bm8Var.d = om3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        bm8Var.a = imageReceiver;
        bm8Var.e = imageReceiver.p();
        bm8Var.k = f.getScaleX();
        bm8Var.h = new int[]{bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f)};
        return bm8Var;
    }

    @Override // ul8, am8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // ul8, am8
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
                if (!si3.B(longValue) && om3Var.getMessagesController().M1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ul8, am8
    public final CharSequence d0(int i) {
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = om3Var.F2.size();
        ArrayList arrayList2 = om3Var.F2;
        if (size == 1) {
            return ki6.M0(((wu6) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((wu6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? ki6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? ki6.G(size, "ShareSendVideos", new Object[0]) : ki6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // ul8, am8
    public final void f(CharSequence charSequence) {
        om3 om3Var = this.b;
        wk3 wk3Var = om3Var.D1;
        if (wk3Var != null) {
            wk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = om3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wu6) obj).a = charSequence;
            }
        }
    }

    @Override // ul8, am8
    public final boolean i() {
        TLRPC.User X1;
        om3 om3Var = this.b;
        ArrayList arrayList = om3Var.K2;
        if (!arrayList.isEmpty()) {
            oj7 messagesController = om3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (si3.D(l.longValue()) && (X1 = messagesController.X1(l)) != null && !X1.bot && !wlc.D(X1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ul8, am8
    public final yt5 k(int i) {
        eoa eoaVar = this.b.I2;
        mf0 f = eoaVar != null ? eoaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().p();
        }
        return null;
    }

    @Override // ul8, am8
    public final void r() {
        wk3 wk3Var;
        hd1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        om3 om3Var = this.b;
        if (charSequence != null && (wk3Var = om3Var.D1) != null) {
            wk3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = om3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wu6) obj).a = charSequence;
            }
        }
    }

    @Override // ul8, am8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // ul8, am8
    public final int D(int i, bpc bpcVar) {
        return i;
    }
}
