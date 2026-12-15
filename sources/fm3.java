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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fm3 implements bk4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ om3 b;

    public fm3(om3 om3Var, Context context) {
        this.b = om3Var;
        this.a = context;
    }

    @Override // bk4
    public final void M(int i, int i2) {
        int i3 = 0;
        while (true) {
            nm3[] nm3VarArr = this.b.f0;
            if (i3 >= nm3VarArr.length) {
                return;
            }
            nm3 nm3Var = nm3VarArr[i3];
            int i4 = nm3Var.h;
            if (i4 == i) {
                nm3Var.h = i2;
            } else if (i4 == i2) {
                nm3Var.h = i;
            }
            i3++;
        }
    }

    @Override // bk4
    public final int N(int i) {
        om3 om3Var = this.b;
        if (om3Var.T0 == 3) {
            return 0;
        }
        if (i == om3Var.A0.getDefaultTabId()) {
            return om3Var.getMessagesStorage().L;
        }
        ArrayList T0 = om3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((ti7) om3Var.getMessagesController().T0().get(i)).d;
    }

    @Override // bk4
    public final void O(ck4 ck4Var, boolean z) {
        int i;
        int i2;
        om3 om3Var = this.b;
        int i3 = om3Var.f0[0].h;
        int i4 = ck4Var.a;
        if (i3 != i4) {
            if (ck4Var.f) {
                om3Var.A0.n(i4);
                i2 = ((e) om3Var).currentAccount;
                om3Var.showDialog(new eb6(3, i2, null, this.a, om3Var));
                return;
            }
            ArrayList T0 = om3Var.getMessagesController().T0();
            if (ck4Var.e || ((i = ck4Var.a) >= 0 && i < T0.size())) {
                nm3 nm3Var = om3Var.f0[1];
                nm3Var.h = ck4Var.a;
                nm3Var.setVisibility(0);
                om3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                om3Var.k5(false);
                om3Var.o5(true);
                om3Var.G5(ck4Var.a, true);
                om3Var.k3 = z;
            }
        }
    }

    @Override // bk4
    public final void a(float f) {
        om3 om3Var = this.b;
        if (f != 1.0f || om3Var.f0[1].getVisibility() == 0 || om3Var.l2) {
            boolean z = om3Var.k3;
            nm3[] nm3VarArr = om3Var.f0;
            if (z) {
                nm3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                om3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * om3Var.f0[0].getMeasuredWidth()));
            } else {
                nm3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                om3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - om3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                nm3[] nm3VarArr2 = om3Var.f0;
                nm3 nm3Var = nm3VarArr2[0];
                nm3VarArr2[0] = nm3VarArr2[1];
                nm3VarArr2[1] = nm3Var;
                nm3Var.setVisibility(8);
                om3Var.k5(true);
                om3Var.q5(false);
                om3Var.G5(-1, true);
                om3Var.A0.Q = false;
                om3Var.M2(om3Var.f0[0]);
                om3Var.f0[0].d.getClass();
                om3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // bk4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(ti7 ti7Var) {
        boolean c = ti7Var.c();
        om3 om3Var = this.b;
        if (c) {
            nr4.W0(om3Var, ti7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(om3Var.getParentActivity());
        String M0 = ki6.M0(2131750749, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131750748, null);
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        alertDialog$Builder.j(ki6.M0(2131751557, null), new l92(this, ti7Var, (byte) 27));
        om3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            izb.X(textView, gyb.k7, om3Var.getResourceProvider());
        }
    }

    @Override // bk4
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
    @Override // bk4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(ek4 ek4Var) {
        a aVar;
        ti7 ti7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        ti7 ti7Var2;
        ti7 ti7Var3;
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
        om3 om3Var = this.b;
        if (om3Var.T0 == 0) {
            aVar = ((e) om3Var).actionBar;
            if (!aVar.C() && om3Var.U == 0.0f) {
                v06 v06Var = om3Var.M0;
                if (v06Var != null && v06Var.G()) {
                    om3Var.M0.v();
                    om3Var.M0 = null;
                    return false;
                }
                if (ek4Var.getId() != om3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = om3Var.getMessagesController().T0();
                    int id = ek4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        ti7Var = (ti7) T0.get(ek4Var.getId());
                        z = ti7Var != null;
                        boolean[] zArr = {true};
                        oj7 messagesController = om3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(om3Var.Y2) : messagesController.y);
                        if (ti7Var == null) {
                            ti7Var2 = (ti7) om3Var.getMessagesController().T0().get(ek4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (ti7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!ti7Var2.a(om3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!ti7Var2.c()) {
                                    if (ti7Var2.i.isEmpty()) {
                                        int i8 = ti7Var2.g;
                                        int i9 = oj7.w5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= ti7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) ti7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = om3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && nj4.k0(M02)) {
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
                                    if (!om3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            ti7Var2 = null;
                        }
                        if (z) {
                            om3Var.getMessagesController().getClass();
                            if (ti7Var2 != null && (ti7Var2.g & 64) == 0) {
                                ti7Var3 = ti7Var2;
                            }
                            ti7Var3 = null;
                        } else {
                            ArrayList T02 = om3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((ti7) T02.get(i12)).d()) {
                                    ti7Var3 = (ti7) T02.get(i12);
                                    break;
                                }
                            }
                            ti7Var3 = null;
                        }
                        z4 = ti7Var3 == null && om3Var.getMessagesController().v0(ti7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        v06 K = v06.K(om3Var, ek4Var);
                        em3 em3Var = new em3((byte) 0);
                        Paint paint = new Paint(1);
                        em3Var.b = paint;
                        em3Var.c = new RectF();
                        paint.setColor(om3Var.getThemedColor(gyb.A8));
                        K.Z(em3Var);
                        K.l(R.drawable.tabs_reorder, ki6.M0(2131750664, null), new xf3(this, (byte) 10), om3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750740;
                        } else {
                            i2 = 2131750739;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, ki6.M0(i2, str), new dm3(this, z, ti7Var), false);
                        boolean z7 = ti7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = ki6.M0(2131750654, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = ki6.M0(2131750696, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new sg7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, ki6.M0(2131748400, null), new vj3(this, arrayList, (byte) 4), z6);
                        boolean z9 = ti7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750656;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750660;
                        }
                        K.l(i4, ki6.M0(i5, null), new dm3(this, ti7Var3, z4), z9);
                        K.l(R.drawable.msg_share, nj4.F0((ti7Var2 == null && ti7Var2.e()) ? -1 : 0, ki6.M0(2131748643, null), true), new g33(this, zArr, ti7Var2, (byte) 3), z2);
                        K.m(R.drawable.msg_delete, new vj3(this, ti7Var, (byte) 5), ki6.M0(2131750746, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(bm.M(-12.0f), bm.M(-4.0f));
                        K.c0();
                        om3Var.M0 = K;
                        return true;
                    }
                }
                ti7Var = null;
                if (ti7Var != null) {
                }
                boolean[] zArr2 = {true};
                oj7 messagesController2 = om3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(om3Var.Y2) : messagesController2.y);
                if (ti7Var == null) {
                }
                if (z) {
                }
                if (ti7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                v06 K2 = v06.K(om3Var, ek4Var);
                em3 em3Var2 = new em3((byte) 0);
                Paint paint2 = new Paint(1);
                em3Var2.b = paint2;
                em3Var2.c = new RectF();
                paint2.setColor(om3Var.getThemedColor(gyb.A8));
                K2.Z(em3Var2);
                K2.l(R.drawable.tabs_reorder, ki6.M0(2131750664, null), new xf3(this, (byte) 10), om3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, ki6.M0(i2, str), new dm3(this, z, ti7Var), false);
                if (ti7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new sg7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, ki6.M0(2131748400, null), new vj3(this, arrayList, (byte) 4), z62);
                if (ti7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, ki6.M0(i5, null), new dm3(this, ti7Var3, z4), z9);
                K2.l(R.drawable.msg_share, nj4.F0((ti7Var2 == null && ti7Var2.e()) ? -1 : 0, ki6.M0(2131748643, null), true), new g33(this, zArr2, ti7Var2, (byte) 3), z2);
                K2.m(R.drawable.msg_delete, new vj3(this, ti7Var, (byte) 5), ki6.M0(2131750746, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(bm.M(-12.0f), bm.M(-4.0f));
                K2.c0();
                om3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // bk4
    public final boolean k() {
        v06 v06Var = this.b.M0;
        return v06Var != null && v06Var.G();
    }

    @Override // bk4
    public final void v(int i) {
        c((ti7) this.b.getMessagesController().T0().get(i));
    }
}
