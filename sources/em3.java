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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class em3 implements yj4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ nm3 b;

    public em3(nm3 nm3Var, Context context) {
        this.b = nm3Var;
        this.a = context;
    }

    @Override // yj4
    public final void M(int i, int i2) {
        int i3 = 0;
        while (true) {
            mm3[] mm3VarArr = this.b.f0;
            if (i3 >= mm3VarArr.length) {
                return;
            }
            mm3 mm3Var = mm3VarArr[i3];
            int i4 = mm3Var.h;
            if (i4 == i) {
                mm3Var.h = i2;
            } else if (i4 == i2) {
                mm3Var.h = i;
            }
            i3++;
        }
    }

    @Override // yj4
    public final int N(int i) {
        nm3 nm3Var = this.b;
        if (nm3Var.T0 == 3) {
            return 0;
        }
        if (i == nm3Var.A0.getDefaultTabId()) {
            return nm3Var.getMessagesStorage().L;
        }
        ArrayList T0 = nm3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((ni7) nm3Var.getMessagesController().T0().get(i)).d;
    }

    @Override // yj4
    public final void O(zj4 zj4Var, boolean z) {
        int i;
        int i2;
        nm3 nm3Var = this.b;
        int i3 = nm3Var.f0[0].h;
        int i4 = zj4Var.a;
        if (i3 != i4) {
            if (zj4Var.f) {
                nm3Var.A0.n(i4);
                i2 = ((e) nm3Var).currentAccount;
                nm3Var.showDialog(new za6(3, i2, null, this.a, nm3Var));
                return;
            }
            ArrayList T0 = nm3Var.getMessagesController().T0();
            if (zj4Var.e || ((i = zj4Var.a) >= 0 && i < T0.size())) {
                mm3 mm3Var = nm3Var.f0[1];
                mm3Var.h = zj4Var.a;
                mm3Var.setVisibility(0);
                nm3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                nm3Var.k5(false);
                nm3Var.o5(true);
                nm3Var.G5(zj4Var.a, true);
                nm3Var.k3 = z;
            }
        }
    }

    @Override // yj4
    public final void a(float f) {
        nm3 nm3Var = this.b;
        if (f != 1.0f || nm3Var.f0[1].getVisibility() == 0 || nm3Var.l2) {
            boolean z = nm3Var.k3;
            mm3[] mm3VarArr = nm3Var.f0;
            if (z) {
                mm3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                nm3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * nm3Var.f0[0].getMeasuredWidth()));
            } else {
                mm3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                nm3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - nm3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                mm3[] mm3VarArr2 = nm3Var.f0;
                mm3 mm3Var = mm3VarArr2[0];
                mm3VarArr2[0] = mm3VarArr2[1];
                mm3VarArr2[1] = mm3Var;
                mm3Var.setVisibility(8);
                nm3Var.k5(true);
                nm3Var.q5(false);
                nm3Var.G5(-1, true);
                nm3Var.A0.Q = false;
                nm3Var.M2(nm3Var.f0[0]);
                nm3Var.f0[0].d.getClass();
                nm3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // yj4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(ni7 ni7Var) {
        boolean c = ni7Var.c();
        nm3 nm3Var = this.b;
        if (c) {
            kr4.W0(nm3Var, ni7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nm3Var.getParentActivity());
        String M0 = fi6.M0(2131750749, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131750748, null);
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.j(fi6.M0(2131751557, null), new l92(this, ni7Var, (byte) 27));
        nm3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            xyb.X(textView, vxb.k7, nm3Var.getResourceProvider());
        }
    }

    @Override // yj4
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
    @Override // yj4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(bk4 bk4Var) {
        a aVar;
        ni7 ni7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        ni7 ni7Var2;
        ni7 ni7Var3;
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
        nm3 nm3Var = this.b;
        if (nm3Var.T0 == 0) {
            aVar = ((e) nm3Var).actionBar;
            if (!aVar.C() && nm3Var.U == 0.0f) {
                q06 q06Var = nm3Var.M0;
                if (q06Var != null && q06Var.G()) {
                    nm3Var.M0.v();
                    nm3Var.M0 = null;
                    return false;
                }
                if (bk4Var.getId() != nm3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = nm3Var.getMessagesController().T0();
                    int id = bk4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        ni7Var = (ni7) T0.get(bk4Var.getId());
                        z = ni7Var != null;
                        boolean[] zArr = {true};
                        ij7 messagesController = nm3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(nm3Var.Y2) : messagesController.y);
                        if (ni7Var == null) {
                            ni7Var2 = (ni7) nm3Var.getMessagesController().T0().get(bk4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (ni7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!ni7Var2.a(nm3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!ni7Var2.c()) {
                                    if (ni7Var2.i.isEmpty()) {
                                        int i8 = ni7Var2.g;
                                        int i9 = ij7.w5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= ni7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) ni7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = nm3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && kj4.k0(M02)) {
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
                                    if (!nm3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            ni7Var2 = null;
                        }
                        if (z) {
                            nm3Var.getMessagesController().getClass();
                            if (ni7Var2 != null && (ni7Var2.g & 64) == 0) {
                                ni7Var3 = ni7Var2;
                            }
                            ni7Var3 = null;
                        } else {
                            ArrayList T02 = nm3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((ni7) T02.get(i12)).d()) {
                                    ni7Var3 = (ni7) T02.get(i12);
                                    break;
                                }
                            }
                            ni7Var3 = null;
                        }
                        z4 = ni7Var3 == null && nm3Var.getMessagesController().v0(ni7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        q06 K = q06.K(nm3Var, bk4Var);
                        dm3 dm3Var = new dm3((byte) 0);
                        Paint paint = new Paint(1);
                        dm3Var.b = paint;
                        dm3Var.c = new RectF();
                        paint.setColor(nm3Var.getThemedColor(vxb.A8));
                        K.Z(dm3Var);
                        K.l(R.drawable.tabs_reorder, fi6.M0(2131750664, null), new xf3(this, (byte) 10), nm3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750740;
                        } else {
                            i2 = 2131750739;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, fi6.M0(i2, str), new cm3(this, z, ni7Var), false);
                        boolean z7 = ni7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = fi6.M0(2131750654, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = fi6.M0(2131750696, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new mg7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, fi6.M0(2131748400, null), new uj3(this, arrayList, (byte) 4), z6);
                        boolean z9 = ni7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750656;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750660;
                        }
                        K.l(i4, fi6.M0(i5, null), new cm3(this, ni7Var3, z4), z9);
                        K.l(R.drawable.msg_share, kj4.F0((ni7Var2 == null && ni7Var2.e()) ? -1 : 0, fi6.M0(2131748643, null), true), new g33(this, zArr, ni7Var2, (byte) 3), z2);
                        K.m(R.drawable.msg_delete, new uj3(this, ni7Var, (byte) 5), fi6.M0(2131750746, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(bm.M(-12.0f), bm.M(-4.0f));
                        K.c0();
                        nm3Var.M0 = K;
                        return true;
                    }
                }
                ni7Var = null;
                if (ni7Var != null) {
                }
                boolean[] zArr2 = {true};
                ij7 messagesController2 = nm3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(nm3Var.Y2) : messagesController2.y);
                if (ni7Var == null) {
                }
                if (z) {
                }
                if (ni7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                q06 K2 = q06.K(nm3Var, bk4Var);
                dm3 dm3Var2 = new dm3((byte) 0);
                Paint paint2 = new Paint(1);
                dm3Var2.b = paint2;
                dm3Var2.c = new RectF();
                paint2.setColor(nm3Var.getThemedColor(vxb.A8));
                K2.Z(dm3Var2);
                K2.l(R.drawable.tabs_reorder, fi6.M0(2131750664, null), new xf3(this, (byte) 10), nm3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, fi6.M0(i2, str), new cm3(this, z, ni7Var), false);
                if (ni7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new mg7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, fi6.M0(2131748400, null), new uj3(this, arrayList, (byte) 4), z62);
                if (ni7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, fi6.M0(i5, null), new cm3(this, ni7Var3, z4), z9);
                K2.l(R.drawable.msg_share, kj4.F0((ni7Var2 == null && ni7Var2.e()) ? -1 : 0, fi6.M0(2131748643, null), true), new g33(this, zArr2, ni7Var2, (byte) 3), z2);
                K2.m(R.drawable.msg_delete, new uj3(this, ni7Var, (byte) 5), fi6.M0(2131750746, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(bm.M(-12.0f), bm.M(-4.0f));
                K2.c0();
                nm3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // yj4
    public final boolean k() {
        q06 q06Var = this.b.M0;
        return q06Var != null && q06Var.G();
    }

    @Override // yj4
    public final void v(int i) {
        c((ni7) this.b.getMessagesController().T0().get(i));
    }
}
