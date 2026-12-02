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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class pk3 implements ai4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ yk3 b;

    public pk3(yk3 yk3Var, Context context) {
        this.b = yk3Var;
        this.a = context;
    }

    @Override // ai4
    public final void a(float f) {
        yk3 yk3Var = this.b;
        if (f != 1.0f || yk3Var.f0[1].getVisibility() == 0 || yk3Var.l2) {
            boolean z = yk3Var.k3;
            xk3[] xk3VarArr = yk3Var.f0;
            if (z) {
                xk3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                yk3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * yk3Var.f0[0].getMeasuredWidth()));
            } else {
                xk3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                yk3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - yk3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                xk3[] xk3VarArr2 = yk3Var.f0;
                xk3 xk3Var = xk3VarArr2[0];
                xk3VarArr2[0] = xk3VarArr2[1];
                xk3VarArr2[1] = xk3Var;
                xk3Var.setVisibility(8);
                yk3Var.j5(true);
                yk3Var.p5(false);
                yk3Var.F5(-1, true);
                yk3Var.A0.Q = false;
                yk3Var.M2(yk3Var.f0[0]);
                yk3Var.f0[0].d.getClass();
                yk3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // ai4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(lf7 lf7Var) {
        boolean c = lf7Var.c();
        yk3 yk3Var = this.b;
        if (c) {
            op4.W0(yk3Var, lf7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk3Var.getParentActivity());
        String M0 = ue6.M0(2131750747, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131750746, null);
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131751555, null), new r82(this, lf7Var, (byte) 27));
        yk3Var.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            cub.X(textView, etb.q7, yk3Var.getResourceProvider());
        }
    }

    @Override // ai4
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
    @Override // ai4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(di4 di4Var) {
        a aVar;
        lf7 lf7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        lf7 lf7Var2;
        lf7 lf7Var3;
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
        yk3 yk3Var = this.b;
        if (yk3Var.T0 == 0) {
            aVar = ((e) yk3Var).actionBar;
            if (!aVar.C() && yk3Var.U == 0.0f) {
                hx5 hx5Var = yk3Var.M0;
                if (hx5Var != null && hx5Var.G()) {
                    yk3Var.M0.v();
                    yk3Var.M0 = null;
                    return false;
                }
                if (di4Var.getId() != yk3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = yk3Var.getMessagesController().T0();
                    int id = di4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        lf7Var = (lf7) T0.get(di4Var.getId());
                        z = lf7Var != null;
                        boolean[] zArr = {true};
                        fg7 messagesController = yk3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(yk3Var.Y2) : messagesController.y);
                        if (lf7Var == null) {
                            lf7Var2 = (lf7) yk3Var.getMessagesController().T0().get(di4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (lf7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!lf7Var2.a(yk3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!lf7Var2.c()) {
                                    if (lf7Var2.i.isEmpty()) {
                                        int i8 = lf7Var2.g;
                                        int i9 = fg7.s5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= lf7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) lf7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = yk3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && lh4.j0(M02)) {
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
                                    if (!yk3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            lf7Var2 = null;
                        }
                        if (z) {
                            yk3Var.getMessagesController().getClass();
                            if (lf7Var2 != null && (lf7Var2.g & 64) == 0) {
                                lf7Var3 = lf7Var2;
                            }
                            lf7Var3 = null;
                        } else {
                            ArrayList T02 = yk3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((lf7) T02.get(i12)).d()) {
                                    lf7Var3 = (lf7) T02.get(i12);
                                    break;
                                }
                            }
                            lf7Var3 = null;
                        }
                        z4 = lf7Var3 == null && yk3Var.getMessagesController().v0(lf7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        hx5 K = hx5.K(yk3Var, di4Var);
                        ok3 ok3Var = new ok3((byte) 0);
                        Paint paint = new Paint(1);
                        ok3Var.b = paint;
                        ok3Var.c = new RectF();
                        paint.setColor(yk3Var.getThemedColor(etb.G8));
                        K.Z(ok3Var);
                        K.l(R.drawable.tabs_reorder, ue6.M0(2131750662, null), new ie3(this, (byte) 10), yk3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750738;
                        } else {
                            i2 = 2131750737;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, ue6.M0(i2, str), new nk3(this, z, lf7Var), false);
                        boolean z7 = lf7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = ue6.M0(2131750652, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = ue6.M0(2131750694, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new kd7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, ue6.M0(2131748425, null), new bi3(this, arrayList, (byte) 5), z6);
                        boolean z9 = lf7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750654;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750658;
                        }
                        K.l(i4, ue6.M0(i5, null), new nk3(this, lf7Var3, z4), z9);
                        K.l(R.drawable.msg_share, lh4.E0((lf7Var2 == null && lf7Var2.e()) ? -1 : 0, ue6.M0(2131748668, null), true), new kw2(this, zArr, lf7Var2, (byte) 5), z2);
                        K.m(R.drawable.msg_delete, new bi3(this, lf7Var, (byte) 6), ue6.M0(2131750744, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(gl.M(-12.0f), gl.M(-4.0f));
                        K.c0();
                        yk3Var.M0 = K;
                        return true;
                    }
                }
                lf7Var = null;
                if (lf7Var != null) {
                }
                boolean[] zArr2 = {true};
                fg7 messagesController2 = yk3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(yk3Var.Y2) : messagesController2.y);
                if (lf7Var == null) {
                }
                if (z) {
                }
                if (lf7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                hx5 K2 = hx5.K(yk3Var, di4Var);
                ok3 ok3Var2 = new ok3((byte) 0);
                Paint paint2 = new Paint(1);
                ok3Var2.b = paint2;
                ok3Var2.c = new RectF();
                paint2.setColor(yk3Var.getThemedColor(etb.G8));
                K2.Z(ok3Var2);
                K2.l(R.drawable.tabs_reorder, ue6.M0(2131750662, null), new ie3(this, (byte) 10), yk3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, ue6.M0(i2, str), new nk3(this, z, lf7Var), false);
                if (lf7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new kd7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, ue6.M0(2131748425, null), new bi3(this, arrayList, (byte) 5), z62);
                if (lf7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, ue6.M0(i5, null), new nk3(this, lf7Var3, z4), z9);
                K2.l(R.drawable.msg_share, lh4.E0((lf7Var2 == null && lf7Var2.e()) ? -1 : 0, ue6.M0(2131748668, null), true), new kw2(this, zArr2, lf7Var2, (byte) 5), z2);
                K2.m(R.drawable.msg_delete, new bi3(this, lf7Var, (byte) 6), ue6.M0(2131750744, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(gl.M(-12.0f), gl.M(-4.0f));
                K2.c0();
                yk3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // ai4
    public final boolean o() {
        hx5 hx5Var = this.b.M0;
        return hx5Var != null && hx5Var.G();
    }

    @Override // ai4
    public final void r(int i) {
        c((lf7) this.b.getMessagesController().T0().get(i));
    }

    @Override // ai4
    public final void s(int i, int i2) {
        int i3 = 0;
        while (true) {
            xk3[] xk3VarArr = this.b.f0;
            if (i3 >= xk3VarArr.length) {
                return;
            }
            xk3 xk3Var = xk3VarArr[i3];
            int i4 = xk3Var.h;
            if (i4 == i) {
                xk3Var.h = i2;
            } else if (i4 == i2) {
                xk3Var.h = i;
            }
            i3++;
        }
    }

    @Override // ai4
    public final int u(int i) {
        yk3 yk3Var = this.b;
        if (yk3Var.T0 == 3) {
            return 0;
        }
        if (i == yk3Var.A0.getDefaultTabId()) {
            return yk3Var.getMessagesStorage().L;
        }
        ArrayList T0 = yk3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((lf7) yk3Var.getMessagesController().T0().get(i)).d;
    }

    @Override // ai4
    public final void z(bi4 bi4Var, boolean z) {
        int i;
        int i2;
        yk3 yk3Var = this.b;
        int i3 = yk3Var.f0[0].h;
        int i4 = bi4Var.a;
        if (i3 != i4) {
            if (bi4Var.f) {
                yk3Var.A0.n(i4);
                i2 = ((e) yk3Var).currentAccount;
                yk3Var.showDialog(new o76(3, i2, null, this.a, yk3Var));
                return;
            }
            ArrayList T0 = yk3Var.getMessagesController().T0();
            if (bi4Var.e || ((i = bi4Var.a) >= 0 && i < T0.size())) {
                xk3 xk3Var = yk3Var.f0[1];
                xk3Var.h = bi4Var.a;
                xk3Var.setVisibility(0);
                yk3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                yk3Var.j5(false);
                yk3Var.n5(true);
                yk3Var.F5(bi4Var.a, true);
                yk3Var.k3 = z;
            }
        }
    }
}
