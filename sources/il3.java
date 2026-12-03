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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class il3 implements ui4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ rl3 b;

    public il3(rl3 rl3Var, Context context) {
        this.b = rl3Var;
        this.a = context;
    }

    @Override // ui4
    public final void I(vi4 vi4Var, boolean z) {
        int i;
        int i2;
        rl3 rl3Var = this.b;
        int i3 = rl3Var.f0[0].h;
        int i4 = vi4Var.a;
        if (i3 != i4) {
            if (vi4Var.f) {
                rl3Var.A0.n(i4);
                i2 = ((e) rl3Var).currentAccount;
                rl3Var.showDialog(new i86(3, i2, null, this.a, rl3Var));
                return;
            }
            ArrayList T0 = rl3Var.getMessagesController().T0();
            if (vi4Var.e || ((i = vi4Var.a) >= 0 && i < T0.size())) {
                ql3 ql3Var = rl3Var.f0[1];
                ql3Var.h = vi4Var.a;
                ql3Var.setVisibility(0);
                rl3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                rl3Var.j5(false);
                rl3Var.n5(true);
                rl3Var.F5(vi4Var.a, true);
                rl3Var.k3 = z;
            }
        }
    }

    @Override // ui4
    public final void a(float f) {
        rl3 rl3Var = this.b;
        if (f != 1.0f || rl3Var.f0[1].getVisibility() == 0 || rl3Var.l2) {
            boolean z = rl3Var.k3;
            ql3[] ql3VarArr = rl3Var.f0;
            if (z) {
                ql3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                rl3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * rl3Var.f0[0].getMeasuredWidth()));
            } else {
                ql3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                rl3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - rl3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                ql3[] ql3VarArr2 = rl3Var.f0;
                ql3 ql3Var = ql3VarArr2[0];
                ql3VarArr2[0] = ql3VarArr2[1];
                ql3VarArr2[1] = ql3Var;
                ql3Var.setVisibility(8);
                rl3Var.j5(true);
                rl3Var.p5(false);
                rl3Var.F5(-1, true);
                rl3Var.A0.Q = false;
                rl3Var.M2(rl3Var.f0[0]);
                rl3Var.f0[0].d.getClass();
                rl3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // ui4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(eg7 eg7Var) {
        boolean c = eg7Var.c();
        rl3 rl3Var = this.b;
        if (c) {
            hq4.W0(rl3Var, eg7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
        String M0 = of6.M0(2131750747, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.M0(2131750746, null);
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(of6.M0(2131751555, null), new e92(this, eg7Var, (byte) 27));
        rl3Var.showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, rl3Var.getResourceProvider());
        }
    }

    @Override // ui4
    public final void e() {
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
    @Override // ui4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(xi4 xi4Var) {
        a aVar;
        eg7 eg7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        eg7 eg7Var2;
        eg7 eg7Var3;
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
        rl3 rl3Var = this.b;
        if (rl3Var.T0 == 0) {
            aVar = ((e) rl3Var).actionBar;
            if (!aVar.B() && rl3Var.U == 0.0f) {
                by5 by5Var = rl3Var.M0;
                if (by5Var != null && by5Var.G()) {
                    rl3Var.M0.v();
                    rl3Var.M0 = null;
                    return false;
                }
                if (xi4Var.getId() != rl3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = rl3Var.getMessagesController().T0();
                    int id = xi4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        eg7Var = (eg7) T0.get(xi4Var.getId());
                        z = eg7Var != null;
                        boolean[] zArr = {true};
                        yg7 messagesController = rl3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(rl3Var.Y2) : messagesController.y);
                        if (eg7Var == null) {
                            eg7Var2 = (eg7) rl3Var.getMessagesController().T0().get(xi4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (eg7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!eg7Var2.a(rl3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!eg7Var2.c()) {
                                    if (eg7Var2.i.isEmpty()) {
                                        int i8 = eg7Var2.g;
                                        int i9 = yg7.s5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= eg7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) eg7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = rl3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && gi4.j0(M02)) {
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
                                    if (!rl3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            eg7Var2 = null;
                        }
                        if (z) {
                            rl3Var.getMessagesController().getClass();
                            if (eg7Var2 != null && (eg7Var2.g & 64) == 0) {
                                eg7Var3 = eg7Var2;
                            }
                            eg7Var3 = null;
                        } else {
                            ArrayList T02 = rl3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((eg7) T02.get(i12)).d()) {
                                    eg7Var3 = (eg7) T02.get(i12);
                                    break;
                                }
                            }
                            eg7Var3 = null;
                        }
                        z4 = eg7Var3 == null && rl3Var.getMessagesController().v0(eg7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        by5 K = by5.K(rl3Var, xi4Var);
                        hl3 hl3Var = new hl3((byte) 0);
                        Paint paint = new Paint(1);
                        hl3Var.b = paint;
                        hl3Var.c = new RectF();
                        paint.setColor(rl3Var.getThemedColor(wtb.G8));
                        K.Z(hl3Var);
                        K.l(R.drawable.tabs_reorder, of6.M0(2131750662, null), new bf3(this, (byte) 10), rl3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750738;
                        } else {
                            i2 = 2131750737;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, of6.M0(i2, str), new gl3(this, z, eg7Var), false);
                        boolean z7 = eg7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = of6.M0(2131750652, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = of6.M0(2131750694, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new ce7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, of6.M0(2131748425, null), new ui3(this, arrayList, (byte) 5), z6);
                        boolean z9 = eg7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750654;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750658;
                        }
                        K.l(i4, of6.M0(i5, null), new gl3(this, eg7Var3, z4), z9);
                        K.l(R.drawable.msg_share, gi4.E0((eg7Var2 == null && eg7Var2.e()) ? -1 : 0, of6.M0(2131748668, null), true), new dx2(this, zArr, eg7Var2, (byte) 5), z2);
                        K.m(R.drawable.msg_delete, new ui3(this, eg7Var, (byte) 6), of6.M0(2131750744, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(ol.M(-12.0f), ol.M(-4.0f));
                        K.c0();
                        rl3Var.M0 = K;
                        return true;
                    }
                }
                eg7Var = null;
                if (eg7Var != null) {
                }
                boolean[] zArr2 = {true};
                yg7 messagesController2 = rl3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(rl3Var.Y2) : messagesController2.y);
                if (eg7Var == null) {
                }
                if (z) {
                }
                if (eg7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                by5 K2 = by5.K(rl3Var, xi4Var);
                hl3 hl3Var2 = new hl3((byte) 0);
                Paint paint2 = new Paint(1);
                hl3Var2.b = paint2;
                hl3Var2.c = new RectF();
                paint2.setColor(rl3Var.getThemedColor(wtb.G8));
                K2.Z(hl3Var2);
                K2.l(R.drawable.tabs_reorder, of6.M0(2131750662, null), new bf3(this, (byte) 10), rl3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, of6.M0(i2, str), new gl3(this, z, eg7Var), false);
                if (eg7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new ce7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, of6.M0(2131748425, null), new ui3(this, arrayList, (byte) 5), z62);
                if (eg7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, of6.M0(i5, null), new gl3(this, eg7Var3, z4), z9);
                K2.l(R.drawable.msg_share, gi4.E0((eg7Var2 == null && eg7Var2.e()) ? -1 : 0, of6.M0(2131748668, null), true), new dx2(this, zArr2, eg7Var2, (byte) 5), z2);
                K2.m(R.drawable.msg_delete, new ui3(this, eg7Var, (byte) 6), of6.M0(2131750744, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(ol.M(-12.0f), ol.M(-4.0f));
                K2.c0();
                rl3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // ui4
    public final boolean o() {
        by5 by5Var = this.b.M0;
        return by5Var != null && by5Var.G();
    }

    @Override // ui4
    public final void p(int i) {
        c((eg7) this.b.getMessagesController().T0().get(i));
    }

    @Override // ui4
    public final void r(int i, int i2) {
        int i3 = 0;
        while (true) {
            ql3[] ql3VarArr = this.b.f0;
            if (i3 >= ql3VarArr.length) {
                return;
            }
            ql3 ql3Var = ql3VarArr[i3];
            int i4 = ql3Var.h;
            if (i4 == i) {
                ql3Var.h = i2;
            } else if (i4 == i2) {
                ql3Var.h = i;
            }
            i3++;
        }
    }

    @Override // ui4
    public final int u(int i) {
        rl3 rl3Var = this.b;
        if (rl3Var.T0 == 3) {
            return 0;
        }
        if (i == rl3Var.A0.getDefaultTabId()) {
            return rl3Var.getMessagesStorage().L;
        }
        ArrayList T0 = rl3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((eg7) rl3Var.getMessagesController().T0().get(i)).d;
    }
}
