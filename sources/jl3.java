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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jl3 implements vi4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ sl3 b;

    public jl3(sl3 sl3Var, Context context) {
        this.b = sl3Var;
        this.a = context;
    }

    @Override // vi4
    public final void I(wi4 wi4Var, boolean z) {
        int i;
        int i2;
        sl3 sl3Var = this.b;
        int i3 = sl3Var.f0[0].h;
        int i4 = wi4Var.a;
        if (i3 != i4) {
            if (wi4Var.f) {
                sl3Var.A0.n(i4);
                i2 = ((e) sl3Var).currentAccount;
                sl3Var.showDialog(new k86(3, i2, null, this.a, sl3Var));
                return;
            }
            ArrayList T0 = sl3Var.getMessagesController().T0();
            if (wi4Var.e || ((i = wi4Var.a) >= 0 && i < T0.size())) {
                rl3 rl3Var = sl3Var.f0[1];
                rl3Var.h = wi4Var.a;
                rl3Var.setVisibility(0);
                sl3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                sl3Var.j5(false);
                sl3Var.n5(true);
                sl3Var.F5(wi4Var.a, true);
                sl3Var.k3 = z;
            }
        }
    }

    @Override // vi4
    public final void a(float f) {
        sl3 sl3Var = this.b;
        if (f != 1.0f || sl3Var.f0[1].getVisibility() == 0 || sl3Var.l2) {
            boolean z = sl3Var.k3;
            rl3[] rl3VarArr = sl3Var.f0;
            if (z) {
                rl3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                sl3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * sl3Var.f0[0].getMeasuredWidth()));
            } else {
                rl3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                sl3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - sl3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                rl3[] rl3VarArr2 = sl3Var.f0;
                rl3 rl3Var = rl3VarArr2[0];
                rl3VarArr2[0] = rl3VarArr2[1];
                rl3VarArr2[1] = rl3Var;
                rl3Var.setVisibility(8);
                sl3Var.j5(true);
                sl3Var.p5(false);
                sl3Var.F5(-1, true);
                sl3Var.A0.Q = false;
                sl3Var.M2(sl3Var.f0[0]);
                sl3Var.f0[0].d.getClass();
                sl3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // vi4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(gg7 gg7Var) {
        boolean c = gg7Var.c();
        sl3 sl3Var = this.b;
        if (c) {
            jq4.W0(sl3Var, gg7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl3Var.getParentActivity());
        String M0 = qf6.M0(2131750747, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131750746, null);
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        alertDialog$Builder.j(qf6.M0(2131751555, null), new f92(this, gg7Var, (byte) 27));
        sl3Var.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, sl3Var.getResourceProvider());
        }
    }

    @Override // vi4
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
    @Override // vi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(yi4 yi4Var) {
        a aVar;
        gg7 gg7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        gg7 gg7Var2;
        gg7 gg7Var3;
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
        sl3 sl3Var = this.b;
        if (sl3Var.T0 == 0) {
            aVar = ((e) sl3Var).actionBar;
            if (!aVar.B() && sl3Var.U == 0.0f) {
                dy5 dy5Var = sl3Var.M0;
                if (dy5Var != null && dy5Var.G()) {
                    sl3Var.M0.v();
                    sl3Var.M0 = null;
                    return false;
                }
                if (yi4Var.getId() != sl3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = sl3Var.getMessagesController().T0();
                    int id = yi4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        gg7Var = (gg7) T0.get(yi4Var.getId());
                        z = gg7Var != null;
                        boolean[] zArr = {true};
                        ah7 messagesController = sl3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(sl3Var.Y2) : messagesController.y);
                        if (gg7Var == null) {
                            gg7Var2 = (gg7) sl3Var.getMessagesController().T0().get(yi4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (gg7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!gg7Var2.a(sl3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!gg7Var2.c()) {
                                    if (gg7Var2.i.isEmpty()) {
                                        int i8 = gg7Var2.g;
                                        int i9 = ah7.u5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= gg7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) gg7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = sl3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && hi4.j0(M02)) {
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
                                    if (!sl3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            gg7Var2 = null;
                        }
                        if (z) {
                            sl3Var.getMessagesController().getClass();
                            if (gg7Var2 != null && (gg7Var2.g & 64) == 0) {
                                gg7Var3 = gg7Var2;
                            }
                            gg7Var3 = null;
                        } else {
                            ArrayList T02 = sl3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((gg7) T02.get(i12)).d()) {
                                    gg7Var3 = (gg7) T02.get(i12);
                                    break;
                                }
                            }
                            gg7Var3 = null;
                        }
                        z4 = gg7Var3 == null && sl3Var.getMessagesController().v0(gg7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        dy5 K = dy5.K(sl3Var, yi4Var);
                        il3 il3Var = new il3((byte) 0);
                        Paint paint = new Paint(1);
                        il3Var.b = paint;
                        il3Var.c = new RectF();
                        paint.setColor(sl3Var.getThemedColor(wtb.G8));
                        K.Z(il3Var);
                        K.l(R.drawable.tabs_reorder, qf6.M0(2131750662, null), new cf3(this, (byte) 10), sl3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750738;
                        } else {
                            i2 = 2131750737;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, qf6.M0(i2, str), new hl3(this, z, gg7Var), false);
                        boolean z7 = gg7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = qf6.M0(2131750652, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = qf6.M0(2131750694, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new ie7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, qf6.M0(2131748425, null), new vi3(this, arrayList, (byte) 5), z6);
                        boolean z9 = gg7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750654;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750658;
                        }
                        K.l(i4, qf6.M0(i5, null), new hl3(this, gg7Var3, z4), z9);
                        K.l(R.drawable.msg_share, hi4.E0((gg7Var2 == null && gg7Var2.e()) ? -1 : 0, qf6.M0(2131748668, null), true), new ex2(this, zArr, gg7Var2, (byte) 5), z2);
                        K.m(R.drawable.msg_delete, new vi3(this, gg7Var, (byte) 6), qf6.M0(2131750744, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(pl.M(-12.0f), pl.M(-4.0f));
                        K.c0();
                        sl3Var.M0 = K;
                        return true;
                    }
                }
                gg7Var = null;
                if (gg7Var != null) {
                }
                boolean[] zArr2 = {true};
                ah7 messagesController2 = sl3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(sl3Var.Y2) : messagesController2.y);
                if (gg7Var == null) {
                }
                if (z) {
                }
                if (gg7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                dy5 K2 = dy5.K(sl3Var, yi4Var);
                il3 il3Var2 = new il3((byte) 0);
                Paint paint2 = new Paint(1);
                il3Var2.b = paint2;
                il3Var2.c = new RectF();
                paint2.setColor(sl3Var.getThemedColor(wtb.G8));
                K2.Z(il3Var2);
                K2.l(R.drawable.tabs_reorder, qf6.M0(2131750662, null), new cf3(this, (byte) 10), sl3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, qf6.M0(i2, str), new hl3(this, z, gg7Var), false);
                if (gg7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new ie7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, qf6.M0(2131748425, null), new vi3(this, arrayList, (byte) 5), z62);
                if (gg7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, qf6.M0(i5, null), new hl3(this, gg7Var3, z4), z9);
                K2.l(R.drawable.msg_share, hi4.E0((gg7Var2 == null && gg7Var2.e()) ? -1 : 0, qf6.M0(2131748668, null), true), new ex2(this, zArr2, gg7Var2, (byte) 5), z2);
                K2.m(R.drawable.msg_delete, new vi3(this, gg7Var, (byte) 6), qf6.M0(2131750744, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(pl.M(-12.0f), pl.M(-4.0f));
                K2.c0();
                sl3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // vi4
    public final boolean o() {
        dy5 dy5Var = this.b.M0;
        return dy5Var != null && dy5Var.G();
    }

    @Override // vi4
    public final void p(int i) {
        c((gg7) this.b.getMessagesController().T0().get(i));
    }

    @Override // vi4
    public final void r(int i, int i2) {
        int i3 = 0;
        while (true) {
            rl3[] rl3VarArr = this.b.f0;
            if (i3 >= rl3VarArr.length) {
                return;
            }
            rl3 rl3Var = rl3VarArr[i3];
            int i4 = rl3Var.h;
            if (i4 == i) {
                rl3Var.h = i2;
            } else if (i4 == i2) {
                rl3Var.h = i;
            }
            i3++;
        }
    }

    @Override // vi4
    public final int u(int i) {
        sl3 sl3Var = this.b;
        if (sl3Var.T0 == 3) {
            return 0;
        }
        if (i == sl3Var.A0.getDefaultTabId()) {
            return sl3Var.getMessagesStorage().L;
        }
        ArrayList T0 = sl3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((gg7) sl3Var.getMessagesController().T0().get(i)).d;
    }
}
