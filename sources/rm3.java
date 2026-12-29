// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rm3 implements wk4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ an3 b;

    public rm3(an3 an3Var, Context context) {
        this.b = an3Var;
        this.a = context;
    }

    @Override // wk4
    public final void a(float f) {
        an3 an3Var = this.b;
        if (f != 1.0f || an3Var.i0[1].getVisibility() == 0 || an3Var.o2) {
            boolean z = an3Var.n3;
            zm3[] zm3VarArr = an3Var.i0;
            if (z) {
                zm3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                an3Var.i0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * an3Var.i0[0].getMeasuredWidth()));
            } else {
                zm3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                an3Var.i0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - an3Var.i0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                zm3[] zm3VarArr2 = an3Var.i0;
                zm3 zm3Var = zm3VarArr2[0];
                zm3VarArr2[0] = zm3VarArr2[1];
                zm3VarArr2[1] = zm3Var;
                zm3Var.setVisibility(8);
                an3Var.r5(true);
                an3Var.x5(false);
                an3Var.N5(-1, true);
                an3Var.D0.T = false;
                an3Var.T2(an3Var.i0[0]);
                an3Var.i0[0].d.getClass();
                an3Var.i0[1].d.getClass();
            }
        }
    }

    public final void b(sj7 sj7Var) {
        boolean c = sj7Var.c();
        an3 an3Var = this.b;
        if (c) {
            js4.X0(an3Var, sj7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(an3Var.getParentActivity());
        String M0 = fj6.M0(2131750713, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131750712, null);
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.j(fj6.M0(2131751521, null), new f92(this, sj7Var, (byte) 29));
        an3Var.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, an3Var.getResourceProvider());
        }
    }

    @Override // wk4
    public final boolean c() {
        return !this.b.o2;
    }

    @Override // wk4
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
    @Override // wk4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(zk4 zk4Var) {
        a aVar;
        sj7 sj7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        sj7 sj7Var2;
        sj7 sj7Var3;
        boolean z4;
        int i;
        String str;
        int i2;
        CharSequence M0;
        int i3;
        int i4;
        int i5;
        boolean z5;
        bxb O0;
        an3 an3Var = this.b;
        if (an3Var.W0 == 0) {
            aVar = ((e) an3Var).actionBar;
            if (!aVar.D() && an3Var.X == 0.0f) {
                h16 h16Var = an3Var.P0;
                if (h16Var != null && h16Var.G()) {
                    an3Var.P0.v();
                    an3Var.P0 = null;
                    return false;
                }
                if (zk4Var.getId() != an3Var.D0.getDefaultTabId()) {
                    ArrayList V0 = an3Var.getMessagesController().V0();
                    int id = zk4Var.getId();
                    if (V0 != null && id >= 0 && id < V0.size()) {
                        sj7Var = (sj7) V0.get(zk4Var.getId());
                        z = sj7Var != null;
                        boolean[] zArr = {true};
                        mk7 messagesController = an3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.Y0(an3Var.b3) : messagesController.y);
                        if (sj7Var == null) {
                            sj7Var2 = (sj7) an3Var.getMessagesController().V0().get(zk4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (sj7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!sj7Var2.a(an3Var.getAccountInstance(), ((g0c) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!sj7Var2.c()) {
                                    if (sj7Var2.i.isEmpty()) {
                                        int i8 = sj7Var2.g;
                                        int i9 = mk7.A5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= sj7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) sj7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (O0 = an3Var.getMessagesController().O0(Long.valueOf(-longValue))) != null && ik4.r0(O0)) {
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
                                    if (!an3Var.getMessagesController().t2(((g0c) arrayList.get(i11)).id, 0L, null)) {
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
                            sj7Var2 = null;
                        }
                        if (z) {
                            an3Var.getMessagesController().getClass();
                            if (sj7Var2 != null && (sj7Var2.g & 64) == 0) {
                                sj7Var3 = sj7Var2;
                            }
                            sj7Var3 = null;
                        } else {
                            ArrayList V02 = an3Var.getMessagesController().V0();
                            for (int i12 = 0; i12 < V02.size(); i12++) {
                                if (((sj7) V02.get(i12)).d()) {
                                    sj7Var3 = (sj7) V02.get(i12);
                                    break;
                                }
                            }
                            sj7Var3 = null;
                        }
                        z4 = sj7Var3 == null && an3Var.getMessagesController().w0(sj7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((g0c) arrayList.get(i)).unread_mark || ((g0c) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        h16 K = h16.K(an3Var, zk4Var);
                        qm3 qm3Var = new qm3((byte) 0);
                        Paint paint = new Paint(1);
                        qm3Var.b = paint;
                        qm3Var.c = new RectF();
                        paint.setColor(an3Var.getThemedColor(yle.A8));
                        K.Z(qm3Var);
                        K.l(R.drawable.tabs_reorder, fj6.M0(2131750628, null), new fd3(this, (byte) 14), an3Var.getMessagesController().V0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750704;
                        } else {
                            i2 = 2131750703;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, fj6.M0(i2, str), new pm3(this, z, sj7Var), false);
                        boolean z7 = sj7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = fj6.M0(2131750618, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = fj6.M0(2131750660, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new lh7(this, arrayList, z3, (byte) 17), z7);
                        K.l(R.drawable.msg_markread, fj6.M0(2131748288, null), new ah3(this, arrayList, (byte) 7), z6);
                        boolean z9 = sj7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750620;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750624;
                        }
                        K.l(i4, fj6.M0(i5, null), new pm3(this, sj7Var3, z4), z9);
                        K.l(R.drawable.msg_share, ik4.M0((sj7Var2 == null && sj7Var2.e()) ? -1 : 0, fj6.M0(2131748561, null), true), new ex2(this, zArr, sj7Var2, (byte) 5), z2);
                        K.m(R.drawable.msg_delete, new ah3(this, sj7Var, (byte) 8), fj6.M0(2131750710, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(nm.M(-12.0f), nm.M(-4.0f));
                        K.c0();
                        an3Var.P0 = K;
                        return true;
                    }
                }
                sj7Var = null;
                if (sj7Var != null) {
                }
                boolean[] zArr2 = {true};
                mk7 messagesController2 = an3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.Y0(an3Var.b3) : messagesController2.y);
                if (sj7Var == null) {
                }
                if (z) {
                }
                if (sj7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                h16 K2 = h16.K(an3Var, zk4Var);
                qm3 qm3Var2 = new qm3((byte) 0);
                Paint paint2 = new Paint(1);
                qm3Var2.b = paint2;
                qm3Var2.c = new RectF();
                paint2.setColor(an3Var.getThemedColor(yle.A8));
                K2.Z(qm3Var2);
                K2.l(R.drawable.tabs_reorder, fj6.M0(2131750628, null), new fd3(this, (byte) 14), an3Var.getMessagesController().V0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, fj6.M0(i2, str), new pm3(this, z, sj7Var), false);
                if (sj7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new lh7(this, arrayList, z3, (byte) 17), z7);
                K2.l(R.drawable.msg_markread, fj6.M0(2131748288, null), new ah3(this, arrayList, (byte) 7), z62);
                if (sj7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, fj6.M0(i5, null), new pm3(this, sj7Var3, z4), z9);
                K2.l(R.drawable.msg_share, ik4.M0((sj7Var2 == null && sj7Var2.e()) ? -1 : 0, fj6.M0(2131748561, null), true), new ex2(this, zArr2, sj7Var2, (byte) 5), z2);
                K2.m(R.drawable.msg_delete, new ah3(this, sj7Var, (byte) 8), fj6.M0(2131750710, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(nm.M(-12.0f), nm.M(-4.0f));
                K2.c0();
                an3Var.P0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // wk4
    public final boolean h() {
        h16 h16Var = this.b.P0;
        return h16Var != null && h16Var.G();
    }

    @Override // wk4
    public final void i(int i) {
        b((sj7) this.b.getMessagesController().V0().get(i));
    }

    @Override // wk4
    public final void j(int i, int i2) {
        int i3 = 0;
        while (true) {
            zm3[] zm3VarArr = this.b.i0;
            if (i3 >= zm3VarArr.length) {
                return;
            }
            zm3 zm3Var = zm3VarArr[i3];
            int i4 = zm3Var.h;
            if (i4 == i) {
                zm3Var.h = i2;
            } else if (i4 == i2) {
                zm3Var.h = i;
            }
            i3++;
        }
    }

    @Override // wk4
    public final int l(int i) {
        an3 an3Var = this.b;
        if (an3Var.W0 == 3) {
            return 0;
        }
        if (i == an3Var.D0.getDefaultTabId()) {
            return an3Var.getMessagesStorage().O;
        }
        ArrayList V0 = an3Var.getMessagesController().V0();
        if (i < 0 || i >= V0.size()) {
            return 0;
        }
        return ((sj7) an3Var.getMessagesController().V0().get(i)).d;
    }

    @Override // wk4
    public final void r(xk4 xk4Var, boolean z) {
        int i;
        int i2;
        an3 an3Var = this.b;
        int i3 = an3Var.i0[0].h;
        int i4 = xk4Var.a;
        if (i3 != i4) {
            if (xk4Var.f) {
                an3Var.D0.n(i4);
                i2 = ((e) an3Var).currentAccount;
                an3Var.showDialog(new kb6(3, i2, null, this.a, an3Var));
                return;
            }
            ArrayList V0 = an3Var.getMessagesController().V0();
            if (xk4Var.e || ((i = xk4Var.a) >= 0 && i < V0.size())) {
                zm3 zm3Var = an3Var.i0[1];
                zm3Var.h = xk4Var.a;
                zm3Var.setVisibility(0);
                an3Var.i0[1].setTranslationX(r6[0].getMeasuredWidth());
                an3Var.r5(false);
                an3Var.v5(true);
                an3Var.N5(xk4Var.a, true);
                an3Var.n3 = z;
            }
        }
    }
}
