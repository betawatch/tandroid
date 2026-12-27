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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qp3 implements no4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ zp3 b;

    public qp3(zp3 zp3Var, Context context) {
        this.b = zp3Var;
        this.a = context;
    }

    @Override // no4
    public final void a(float f) {
        zp3 zp3Var = this.b;
        if (f != 1.0f || zp3Var.i0[1].getVisibility() == 0 || zp3Var.o2) {
            boolean z = zp3Var.n3;
            yp3[] yp3VarArr = zp3Var.i0;
            if (z) {
                yp3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                zp3Var.i0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * zp3Var.i0[0].getMeasuredWidth()));
            } else {
                yp3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                zp3Var.i0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - zp3Var.i0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                yp3[] yp3VarArr2 = zp3Var.i0;
                yp3 yp3Var = yp3VarArr2[0];
                yp3VarArr2[0] = yp3VarArr2[1];
                yp3VarArr2[1] = yp3Var;
                yp3Var.setVisibility(8);
                zp3Var.r5(true);
                zp3Var.x5(false);
                zp3Var.N5(-1, true);
                zp3Var.D0.T = false;
                zp3Var.T2(zp3Var.i0[0]);
                zp3Var.i0[0].d.getClass();
                zp3Var.i0[1].d.getClass();
            }
        }
    }

    @Override // no4
    public final boolean b() {
        return !this.b.o2;
    }

    public final void c(qp7 qp7Var) {
        boolean c = qp7Var.c();
        zp3 zp3Var = this.b;
        if (c) {
            hw4.X0(zp3Var, qp7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zp3Var.getParentActivity());
        String M0 = qo6.M0(2131750713, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131750712, null);
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.j(qo6.M0(2131751521, null), new eb2(this, qp7Var, (byte) 29));
        zp3Var.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, zp3Var.getResourceProvider());
        }
    }

    @Override // no4
    public final void f() {
        this.b.Z4(true, false);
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
    @Override // no4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(qo4 qo4Var) {
        a aVar;
        qp7 qp7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        qp7 qp7Var2;
        qp7 qp7Var3;
        boolean z4;
        int i;
        String str;
        int i2;
        CharSequence M0;
        int i3;
        int i4;
        int i5;
        boolean z5;
        TLRPC.Chat O0;
        zp3 zp3Var = this.b;
        if (zp3Var.W0 == 0) {
            aVar = ((e) zp3Var).actionBar;
            if (!aVar.D() && zp3Var.X == 0.0f) {
                y66 y66Var = zp3Var.P0;
                if (y66Var != null && y66Var.G()) {
                    zp3Var.P0.v();
                    zp3Var.P0 = null;
                    return false;
                }
                if (qo4Var.getId() != zp3Var.D0.getDefaultTabId()) {
                    ArrayList V0 = zp3Var.getMessagesController().V0();
                    int id = qo4Var.getId();
                    if (V0 != null && id >= 0 && id < V0.size()) {
                        qp7Var = (qp7) V0.get(qo4Var.getId());
                        z = qp7Var != null;
                        boolean[] zArr = {true};
                        kq7 messagesController = zp3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.Y0(zp3Var.b3) : messagesController.y);
                        if (qp7Var == null) {
                            qp7Var2 = (qp7) zp3Var.getMessagesController().V0().get(qo4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (qp7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!qp7Var2.a(zp3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!qp7Var2.c()) {
                                    if (qp7Var2.i.isEmpty()) {
                                        int i8 = qp7Var2.g;
                                        int i9 = kq7.A5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= qp7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) qp7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (O0 = zp3Var.getMessagesController().O0(Long.valueOf(-longValue))) != null && zn4.r0(O0)) {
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
                                    if (!zp3Var.getMessagesController().t2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            qp7Var2 = null;
                        }
                        if (z) {
                            zp3Var.getMessagesController().getClass();
                            if (qp7Var2 != null && (qp7Var2.g & 64) == 0) {
                                qp7Var3 = qp7Var2;
                            }
                            qp7Var3 = null;
                        } else {
                            ArrayList V02 = zp3Var.getMessagesController().V0();
                            for (int i12 = 0; i12 < V02.size(); i12++) {
                                if (((qp7) V02.get(i12)).d()) {
                                    qp7Var3 = (qp7) V02.get(i12);
                                    break;
                                }
                            }
                            qp7Var3 = null;
                        }
                        z4 = qp7Var3 == null && zp3Var.getMessagesController().w0(qp7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        y66 K = y66.K(zp3Var, qo4Var);
                        pp3 pp3Var = new pp3((byte) 0);
                        Paint paint = new Paint(1);
                        pp3Var.b = paint;
                        pp3Var.c = new RectF();
                        paint.setColor(zp3Var.getThemedColor(ord.A8));
                        K.Z(pp3Var);
                        K.l(R.drawable.tabs_reorder, qo6.M0(2131750628, null), new bg3(this, (byte) 14), zp3Var.getMessagesController().V0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750704;
                        } else {
                            i2 = 2131750703;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, qo6.M0(i2, str), new op3(this, z, qp7Var), false);
                        boolean z7 = qp7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = qo6.M0(2131750618, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = qo6.M0(2131750660, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new pn7(this, arrayList, z3, (byte) 17), z7);
                        K.l(R.drawable.msg_markread, qo6.M0(2131748321, null), new uj3(this, arrayList, (byte) 7), z6);
                        boolean z9 = qp7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750620;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750624;
                        }
                        K.l(i4, qo6.M0(i5, null), new op3(this, qp7Var3, z4), z9);
                        K.l(R.drawable.msg_share, zn4.M0((qp7Var2 == null && qp7Var2.e()) ? -1 : 0, qo6.M0(2131748564, null), true), new p33(this, zArr, qp7Var2, (byte) 4), z2);
                        K.m(R.drawable.msg_delete, new uj3(this, qp7Var, (byte) 8), qo6.M0(2131750710, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(an.M(-12.0f), an.M(-4.0f));
                        K.c0();
                        zp3Var.P0 = K;
                        return true;
                    }
                }
                qp7Var = null;
                if (qp7Var != null) {
                }
                boolean[] zArr2 = {true};
                kq7 messagesController2 = zp3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.Y0(zp3Var.b3) : messagesController2.y);
                if (qp7Var == null) {
                }
                if (z) {
                }
                if (qp7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                y66 K2 = y66.K(zp3Var, qo4Var);
                pp3 pp3Var2 = new pp3((byte) 0);
                Paint paint2 = new Paint(1);
                pp3Var2.b = paint2;
                pp3Var2.c = new RectF();
                paint2.setColor(zp3Var.getThemedColor(ord.A8));
                K2.Z(pp3Var2);
                K2.l(R.drawable.tabs_reorder, qo6.M0(2131750628, null), new bg3(this, (byte) 14), zp3Var.getMessagesController().V0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, qo6.M0(i2, str), new op3(this, z, qp7Var), false);
                if (qp7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new pn7(this, arrayList, z3, (byte) 17), z7);
                K2.l(R.drawable.msg_markread, qo6.M0(2131748321, null), new uj3(this, arrayList, (byte) 7), z62);
                if (qp7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, qo6.M0(i5, null), new op3(this, qp7Var3, z4), z9);
                K2.l(R.drawable.msg_share, zn4.M0((qp7Var2 == null && qp7Var2.e()) ? -1 : 0, qo6.M0(2131748564, null), true), new p33(this, zArr2, qp7Var2, (byte) 4), z2);
                K2.m(R.drawable.msg_delete, new uj3(this, qp7Var, (byte) 8), qo6.M0(2131750710, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(an.M(-12.0f), an.M(-4.0f));
                K2.c0();
                zp3Var.P0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // no4
    public final boolean l() {
        y66 y66Var = this.b.P0;
        return y66Var != null && y66Var.G();
    }

    @Override // no4
    public final void n(int i) {
        c((qp7) this.b.getMessagesController().V0().get(i));
    }

    @Override // no4
    public final void q(int i, int i2) {
        int i3 = 0;
        while (true) {
            yp3[] yp3VarArr = this.b.i0;
            if (i3 >= yp3VarArr.length) {
                return;
            }
            yp3 yp3Var = yp3VarArr[i3];
            int i4 = yp3Var.h;
            if (i4 == i) {
                yp3Var.h = i2;
            } else if (i4 == i2) {
                yp3Var.h = i;
            }
            i3++;
        }
    }

    @Override // no4
    public final int r(int i) {
        zp3 zp3Var = this.b;
        if (zp3Var.W0 == 3) {
            return 0;
        }
        if (i == zp3Var.D0.getDefaultTabId()) {
            return zp3Var.getMessagesStorage().O;
        }
        ArrayList V0 = zp3Var.getMessagesController().V0();
        if (i < 0 || i >= V0.size()) {
            return 0;
        }
        return ((qp7) zp3Var.getMessagesController().V0().get(i)).d;
    }

    @Override // no4
    public final void t(oo4 oo4Var, boolean z) {
        int i;
        int i2;
        zp3 zp3Var = this.b;
        int i3 = zp3Var.i0[0].h;
        int i4 = oo4Var.a;
        if (i3 != i4) {
            if (oo4Var.f) {
                zp3Var.D0.n(i4);
                i2 = ((e) zp3Var).currentAccount;
                zp3Var.showDialog(new kh6(3, i2, null, this.a, zp3Var));
                return;
            }
            ArrayList V0 = zp3Var.getMessagesController().V0();
            if (oo4Var.e || ((i = oo4Var.a) >= 0 && i < V0.size())) {
                yp3 yp3Var = zp3Var.i0[1];
                yp3Var.h = oo4Var.a;
                yp3Var.setVisibility(0);
                zp3Var.i0[1].setTranslationX(r6[0].getMeasuredWidth());
                zp3Var.r5(false);
                zp3Var.v5(true);
                zp3Var.N5(oo4Var.a, true);
                zp3Var.n3 = z;
            }
        }
    }
}
