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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rl3 implements mj4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ am3 b;

    public rl3(am3 am3Var, Context context) {
        this.b = am3Var;
        this.a = context;
    }

    @Override // mj4
    public final void a(float f) {
        am3 am3Var = this.b;
        if (f != 1.0f || am3Var.f0[1].getVisibility() == 0 || am3Var.l2) {
            boolean z = am3Var.k3;
            zl3[] zl3VarArr = am3Var.f0;
            if (z) {
                zl3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                am3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * am3Var.f0[0].getMeasuredWidth()));
            } else {
                zl3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                am3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - am3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                zl3[] zl3VarArr2 = am3Var.f0;
                zl3 zl3Var = zl3VarArr2[0];
                zl3VarArr2[0] = zl3VarArr2[1];
                zl3VarArr2[1] = zl3Var;
                zl3Var.setVisibility(8);
                am3Var.k5(true);
                am3Var.q5(false);
                am3Var.G5(-1, true);
                am3Var.A0.Q = false;
                am3Var.M2(am3Var.f0[0]);
                am3Var.f0[0].d.getClass();
                am3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // mj4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(qh7 qh7Var) {
        boolean c = qh7Var.c();
        am3 am3Var = this.b;
        if (c) {
            xq4.W0(am3Var, qh7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(am3Var.getParentActivity());
        String M0 = jh6.M0(2131750749, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131750748, null);
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.j(jh6.M0(2131751557, null), new l92(this, qh7Var, (byte) 27));
        am3Var.showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, am3Var.getResourceProvider());
        }
    }

    @Override // mj4
    public final void d() {
        this.b.S4(true, false);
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
        qh7 qh7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        qh7 qh7Var2;
        qh7 qh7Var3;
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
        am3 am3Var = this.b;
        if (am3Var.T0 == 0) {
            aVar = ((e) am3Var).actionBar;
            if (!aVar.C() && am3Var.U == 0.0f) {
                uz5 uz5Var = am3Var.M0;
                if (uz5Var != null && uz5Var.G()) {
                    am3Var.M0.v();
                    am3Var.M0 = null;
                    return false;
                }
                if (pj4Var.getId() != am3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = am3Var.getMessagesController().T0();
                    int id = pj4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        qh7Var = (qh7) T0.get(pj4Var.getId());
                        z = qh7Var != null;
                        boolean[] zArr = {true};
                        li7 messagesController = am3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(am3Var.Y2) : messagesController.y);
                        if (qh7Var == null) {
                            qh7Var2 = (qh7) am3Var.getMessagesController().T0().get(pj4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (qh7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!qh7Var2.a(am3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!qh7Var2.c()) {
                                    if (qh7Var2.i.isEmpty()) {
                                        int i8 = qh7Var2.g;
                                        int i9 = li7.w5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= qh7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) qh7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = am3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && yi4.k0(M02)) {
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
                                    if (!am3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            qh7Var2 = null;
                        }
                        if (z) {
                            am3Var.getMessagesController().getClass();
                            if (qh7Var2 != null && (qh7Var2.g & 64) == 0) {
                                qh7Var3 = qh7Var2;
                            }
                            qh7Var3 = null;
                        } else {
                            ArrayList T02 = am3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((qh7) T02.get(i12)).d()) {
                                    qh7Var3 = (qh7) T02.get(i12);
                                    break;
                                }
                            }
                            qh7Var3 = null;
                        }
                        z4 = qh7Var3 == null && am3Var.getMessagesController().v0(qh7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        uz5 K = uz5.K(am3Var, pj4Var);
                        ql3 ql3Var = new ql3((byte) 0);
                        Paint paint = new Paint(1);
                        ql3Var.b = paint;
                        ql3Var.c = new RectF();
                        paint.setColor(am3Var.getThemedColor(jwb.G8));
                        K.Z(ql3Var);
                        K.l(R.drawable.tabs_reorder, jh6.M0(2131750664, null), new kf3(this, (byte) 10), am3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750740;
                        } else {
                            i2 = 2131750739;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, jh6.M0(i2, str), new pl3(this, z, qh7Var), false);
                        boolean z7 = qh7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = jh6.M0(2131750654, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = jh6.M0(2131750696, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new pf7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, jh6.M0(2131748409, null), new fg3(this, arrayList, (byte) 6), z6);
                        boolean z9 = qh7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750656;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750660;
                        }
                        K.l(i4, jh6.M0(i5, null), new pl3(this, qh7Var3, z4), z9);
                        K.l(R.drawable.msg_share, yi4.F0((qh7Var2 == null && qh7Var2.e()) ? -1 : 0, jh6.M0(2131748652, null), true), new d13(this, zArr, qh7Var2, (byte) 4), z2);
                        K.m(R.drawable.msg_delete, new fg3(this, qh7Var, (byte) 7), jh6.M0(2131750746, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(am.M(-12.0f), am.M(-4.0f));
                        K.c0();
                        am3Var.M0 = K;
                        return true;
                    }
                }
                qh7Var = null;
                if (qh7Var != null) {
                }
                boolean[] zArr2 = {true};
                li7 messagesController2 = am3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(am3Var.Y2) : messagesController2.y);
                if (qh7Var == null) {
                }
                if (z) {
                }
                if (qh7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                uz5 K2 = uz5.K(am3Var, pj4Var);
                ql3 ql3Var2 = new ql3((byte) 0);
                Paint paint2 = new Paint(1);
                ql3Var2.b = paint2;
                ql3Var2.c = new RectF();
                paint2.setColor(am3Var.getThemedColor(jwb.G8));
                K2.Z(ql3Var2);
                K2.l(R.drawable.tabs_reorder, jh6.M0(2131750664, null), new kf3(this, (byte) 10), am3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, jh6.M0(i2, str), new pl3(this, z, qh7Var), false);
                if (qh7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new pf7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, jh6.M0(2131748409, null), new fg3(this, arrayList, (byte) 6), z62);
                if (qh7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, jh6.M0(i5, null), new pl3(this, qh7Var3, z4), z9);
                K2.l(R.drawable.msg_share, yi4.F0((qh7Var2 == null && qh7Var2.e()) ? -1 : 0, jh6.M0(2131748652, null), true), new d13(this, zArr2, qh7Var2, (byte) 4), z2);
                K2.m(R.drawable.msg_delete, new fg3(this, qh7Var, (byte) 7), jh6.M0(2131750746, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(am.M(-12.0f), am.M(-4.0f));
                K2.c0();
                am3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // mj4
    public final boolean g() {
        uz5 uz5Var = this.b.M0;
        return uz5Var != null && uz5Var.G();
    }

    @Override // mj4
    public final void i(int i) {
        c((qh7) this.b.getMessagesController().T0().get(i));
    }

    @Override // mj4
    public final void j(int i, int i2) {
        int i3 = 0;
        while (true) {
            zl3[] zl3VarArr = this.b.f0;
            if (i3 >= zl3VarArr.length) {
                return;
            }
            zl3 zl3Var = zl3VarArr[i3];
            int i4 = zl3Var.h;
            if (i4 == i) {
                zl3Var.h = i2;
            } else if (i4 == i2) {
                zl3Var.h = i;
            }
            i3++;
        }
    }

    @Override // mj4
    public final int n(int i) {
        am3 am3Var = this.b;
        if (am3Var.T0 == 3) {
            return 0;
        }
        if (i == am3Var.A0.getDefaultTabId()) {
            return am3Var.getMessagesStorage().L;
        }
        ArrayList T0 = am3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((qh7) am3Var.getMessagesController().T0().get(i)).d;
    }

    @Override // mj4
    public final void y(nj4 nj4Var, boolean z) {
        int i;
        int i2;
        am3 am3Var = this.b;
        int i3 = am3Var.f0[0].h;
        int i4 = nj4Var.a;
        if (i3 != i4) {
            if (nj4Var.f) {
                am3Var.A0.n(i4);
                i2 = ((e) am3Var).currentAccount;
                am3Var.showDialog(new da6(3, i2, null, this.a, am3Var));
                return;
            }
            ArrayList T0 = am3Var.getMessagesController().T0();
            if (nj4Var.e || ((i = nj4Var.a) >= 0 && i < T0.size())) {
                zl3 zl3Var = am3Var.f0[1];
                zl3Var.h = nj4Var.a;
                zl3Var.setVisibility(0);
                am3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                am3Var.k5(false);
                am3Var.o5(true);
                am3Var.G5(nj4Var.a, true);
                am3Var.k3 = z;
            }
        }
    }
}
