// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sl3 implements mj4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ bm3 b;

    public sl3(bm3 bm3Var, Context context) {
        this.b = bm3Var;
        this.a = context;
    }

    @Override // mj4
    public final int E(int i) {
        bm3 bm3Var = this.b;
        if (bm3Var.T0 == 3) {
            return 0;
        }
        if (i == bm3Var.A0.getDefaultTabId()) {
            return bm3Var.getMessagesStorage().L;
        }
        ArrayList T0 = bm3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((di7) bm3Var.getMessagesController().T0().get(i)).d;
    }

    @Override // mj4
    public final void L(nj4 nj4Var, boolean z) {
        int i;
        int i2;
        bm3 bm3Var = this.b;
        int i3 = bm3Var.f0[0].h;
        int i4 = nj4Var.a;
        if (i3 != i4) {
            if (nj4Var.f) {
                bm3Var.A0.n(i4);
                i2 = ((e) bm3Var).currentAccount;
                bm3Var.showDialog(new fa6(3, i2, null, this.a, bm3Var));
                return;
            }
            ArrayList T0 = bm3Var.getMessagesController().T0();
            if (nj4Var.e || ((i = nj4Var.a) >= 0 && i < T0.size())) {
                am3 am3Var = bm3Var.f0[1];
                am3Var.h = nj4Var.a;
                am3Var.setVisibility(0);
                bm3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                bm3Var.j5(false);
                bm3Var.n5(true);
                bm3Var.F5(nj4Var.a, true);
                bm3Var.k3 = z;
            }
        }
    }

    @Override // mj4
    public final void a(float f) {
        bm3 bm3Var = this.b;
        if (f != 1.0f || bm3Var.f0[1].getVisibility() == 0 || bm3Var.l2) {
            boolean z = bm3Var.k3;
            am3[] am3VarArr = bm3Var.f0;
            if (z) {
                am3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                bm3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * bm3Var.f0[0].getMeasuredWidth()));
            } else {
                am3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                bm3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - bm3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                am3[] am3VarArr2 = bm3Var.f0;
                am3 am3Var = am3VarArr2[0];
                am3VarArr2[0] = am3VarArr2[1];
                am3VarArr2[1] = am3Var;
                am3Var.setVisibility(8);
                bm3Var.j5(true);
                bm3Var.p5(false);
                bm3Var.F5(-1, true);
                bm3Var.A0.Q = false;
                bm3Var.L2(bm3Var.f0[0]);
                bm3Var.f0[0].d.getClass();
                bm3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // mj4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(di7 di7Var) {
        boolean c = di7Var.c();
        bm3 bm3Var = this.b;
        if (c) {
            zq4.W0(bm3Var, di7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bm3Var.getParentActivity());
        String M0 = kh6.M0(2131750748, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131750747, null);
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131751556, null), new n92(this, di7Var, (byte) 27));
        bm3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            lxb.X(textView, nwb.q7, bm3Var.getResourceProvider());
        }
    }

    @Override // mj4
    public final void d() {
        this.b.R4(true, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c3, code lost:
    
        if ((r10 & (-1537)) != 0) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0180  */
    @Override // mj4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(pj4 pj4Var) {
        a aVar;
        di7 di7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        di7 di7Var2;
        di7 di7Var3;
        boolean z4;
        int i;
        String str;
        int i2;
        CharSequence M0;
        int i3;
        int i4;
        int i5;
        boolean z5;
        TLRPC.Chat M02;
        bm3 bm3Var = this.b;
        if (bm3Var.T0 == 0) {
            aVar = ((e) bm3Var).actionBar;
            if (!aVar.C() && bm3Var.U == 0.0f) {
                wz5 wz5Var = bm3Var.M0;
                if (wz5Var != null && wz5Var.G()) {
                    bm3Var.M0.v();
                    bm3Var.M0 = null;
                    return false;
                }
                if (pj4Var.getId() != bm3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = bm3Var.getMessagesController().T0();
                    int id = pj4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        di7Var = (di7) T0.get(pj4Var.getId());
                        z = di7Var != null;
                        boolean[] zArr = {true};
                        xi7 messagesController = bm3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(bm3Var.Y2) : messagesController.y);
                        if (di7Var == null) {
                            di7Var2 = (di7) bm3Var.getMessagesController().T0().get(pj4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (di7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!di7Var2.a(bm3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!di7Var2.c()) {
                                    if (di7Var2.i.isEmpty()) {
                                        int i8 = di7Var2.g;
                                        int i9 = xi7.w5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= di7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) di7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = bm3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && zi4.j0(M02)) {
                                                zArr[0] = false;
                                                break;
                                            }
                                            i10++;
                                        }
                                    }
                                }
                                i6 = 1;
                                if (i6 != 0) {
                                }
                            }
                            if (arrayList.isEmpty()) {
                                z3 = false;
                                z2 = i6;
                            } else {
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= arrayList.size()) {
                                        z5 = true;
                                        break;
                                    }
                                    if (!bm3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
                                        z5 = false;
                                        break;
                                    }
                                    i11++;
                                }
                                z3 = !z5;
                                z2 = i6;
                            }
                        } else {
                            z2 = 0;
                            z3 = false;
                            di7Var2 = null;
                        }
                        if (z) {
                            bm3Var.getMessagesController().getClass();
                            if (di7Var2 != null && (di7Var2.g & 64) == 0) {
                                di7Var3 = di7Var2;
                            }
                            di7Var3 = null;
                        } else {
                            ArrayList T02 = bm3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((di7) T02.get(i12)).d()) {
                                    di7Var3 = (di7) T02.get(i12);
                                    break;
                                }
                            }
                            di7Var3 = null;
                        }
                        z4 = di7Var3 == null && bm3Var.getMessagesController().v0(di7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        wz5 K = wz5.K(bm3Var, pj4Var);
                        rl3 rl3Var = new rl3((byte) 0);
                        Paint paint = new Paint(1);
                        rl3Var.b = paint;
                        rl3Var.c = new RectF();
                        paint.setColor(bm3Var.getThemedColor(nwb.G8));
                        K.Z(rl3Var);
                        K.l(R.drawable.tabs_reorder, kh6.M0(2131750663, null), new ed3(this, (byte) 12), bm3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750739;
                        } else {
                            i2 = 2131750738;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, kh6.M0(i2, str), new ql3(this, z, di7Var), false);
                        boolean z7 = di7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = kh6.M0(2131750653, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = kh6.M0(2131750695, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new bg7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, kh6.M0(2131748417, null), new gg3(this, arrayList, (byte) 6), z6);
                        boolean z9 = di7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750655;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750659;
                        }
                        K.l(i4, kh6.M0(i5, null), new ql3(this, di7Var3, z4), z9);
                        K.l(R.drawable.msg_share, zi4.E0((di7Var2 == null && di7Var2.e()) ? -1 : 0, kh6.M0(2131748660, null), true), new nx2(this, zArr, di7Var2, (byte) 5), z2);
                        K.m(R.drawable.msg_delete, new gg3(this, di7Var, (byte) 7), kh6.M0(2131750745, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(bm.M(-12.0f), bm.M(-4.0f));
                        K.c0();
                        bm3Var.M0 = K;
                        return true;
                    }
                }
                di7Var = null;
                if (di7Var != null) {
                }
                boolean[] zArr2 = {true};
                xi7 messagesController2 = bm3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(bm3Var.Y2) : messagesController2.y);
                if (di7Var == null) {
                }
                if (z) {
                }
                if (di7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                wz5 K2 = wz5.K(bm3Var, pj4Var);
                rl3 rl3Var2 = new rl3((byte) 0);
                Paint paint2 = new Paint(1);
                rl3Var2.b = paint2;
                rl3Var2.c = new RectF();
                paint2.setColor(bm3Var.getThemedColor(nwb.G8));
                K2.Z(rl3Var2);
                K2.l(R.drawable.tabs_reorder, kh6.M0(2131750663, null), new ed3(this, (byte) 12), bm3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, kh6.M0(i2, str), new ql3(this, z, di7Var), false);
                if (di7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new bg7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, kh6.M0(2131748417, null), new gg3(this, arrayList, (byte) 6), z62);
                if (di7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, kh6.M0(i5, null), new ql3(this, di7Var3, z4), z9);
                K2.l(R.drawable.msg_share, zi4.E0((di7Var2 == null && di7Var2.e()) ? -1 : 0, kh6.M0(2131748660, null), true), new nx2(this, zArr2, di7Var2, (byte) 5), z2);
                K2.m(R.drawable.msg_delete, new gg3(this, di7Var, (byte) 7), kh6.M0(2131750745, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(bm.M(-12.0f), bm.M(-4.0f));
                K2.c0();
                bm3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // mj4
    public final boolean g() {
        wz5 wz5Var = this.b.M0;
        return wz5Var != null && wz5Var.G();
    }

    @Override // mj4
    public final void i(int i) {
        c((di7) this.b.getMessagesController().T0().get(i));
    }

    @Override // mj4
    public final void z(int i, int i2) {
        int i3 = 0;
        while (true) {
            am3[] am3VarArr = this.b.f0;
            if (i3 >= am3VarArr.length) {
                return;
            }
            am3 am3Var = am3VarArr[i3];
            int i4 = am3Var.h;
            if (i4 == i) {
                am3Var.h = i2;
            } else if (i4 == i2) {
                am3Var.h = i;
            }
            i3++;
        }
    }
}
