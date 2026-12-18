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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class so3 implements rn4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ bp3 b;

    public so3(bp3 bp3Var, Context context) {
        this.b = bp3Var;
        this.a = context;
    }

    @Override // rn4
    public final void a(float f) {
        bp3 bp3Var = this.b;
        if (f != 1.0f || bp3Var.i0[1].getVisibility() == 0 || bp3Var.o2) {
            boolean z = bp3Var.n3;
            ap3[] ap3VarArr = bp3Var.i0;
            if (z) {
                ap3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                bp3Var.i0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * bp3Var.i0[0].getMeasuredWidth()));
            } else {
                ap3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                bp3Var.i0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - bp3Var.i0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                ap3[] ap3VarArr2 = bp3Var.i0;
                ap3 ap3Var = ap3VarArr2[0];
                ap3VarArr2[0] = ap3VarArr2[1];
                ap3VarArr2[1] = ap3Var;
                ap3Var.setVisibility(8);
                bp3Var.r5(true);
                bp3Var.y5(false);
                bp3Var.O5(-1, true);
                bp3Var.D0.T = false;
                bp3Var.T2(bp3Var.i0[0]);
                bp3Var.i0[0].d.getClass();
                bp3Var.i0[1].d.getClass();
            }
        }
    }

    @Override // rn4
    public final boolean b() {
        return !this.b.o2;
    }

    public final void c(ko7 ko7Var) {
        boolean c = ko7Var.c();
        bp3 bp3Var = this.b;
        if (c) {
            jv4.W0(bp3Var, ko7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bp3Var.getParentActivity());
        String M0 = on6.M0(2131750749, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131750748, null);
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131751557, null), new oa2(this, ko7Var, (byte) 28));
        bp3Var.showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, bp3Var.getResourceProvider());
        }
    }

    @Override // rn4
    public final void e() {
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
    @Override // rn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(un4 un4Var) {
        a aVar;
        ko7 ko7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        ko7 ko7Var2;
        ko7 ko7Var3;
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
        bp3 bp3Var = this.b;
        if (bp3Var.W0 == 0) {
            aVar = ((e) bp3Var).actionBar;
            if (!aVar.B() && bp3Var.X == 0.0f) {
                y56 y56Var = bp3Var.P0;
                if (y56Var != null && y56Var.G()) {
                    bp3Var.P0.v();
                    bp3Var.P0 = null;
                    return false;
                }
                if (un4Var.getId() != bp3Var.D0.getDefaultTabId()) {
                    ArrayList T0 = bp3Var.getMessagesController().T0();
                    int id = un4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        ko7Var = (ko7) T0.get(un4Var.getId());
                        z = ko7Var != null;
                        boolean[] zArr = {true};
                        ep7 messagesController = bp3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(bp3Var.b3) : messagesController.y);
                        if (ko7Var == null) {
                            ko7Var2 = (ko7) bp3Var.getMessagesController().T0().get(un4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (ko7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!ko7Var2.a(bp3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!ko7Var2.c()) {
                                    if (ko7Var2.i.isEmpty()) {
                                        int i8 = ko7Var2.g;
                                        int i9 = ep7.z5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= ko7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) ko7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = bp3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && bn4.q0(M02)) {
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
                                    if (!bp3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            ko7Var2 = null;
                        }
                        if (z) {
                            bp3Var.getMessagesController().getClass();
                            if (ko7Var2 != null && (ko7Var2.g & 64) == 0) {
                                ko7Var3 = ko7Var2;
                            }
                            ko7Var3 = null;
                        } else {
                            ArrayList T02 = bp3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((ko7) T02.get(i12)).d()) {
                                    ko7Var3 = (ko7) T02.get(i12);
                                    break;
                                }
                            }
                            ko7Var3 = null;
                        }
                        z4 = ko7Var3 == null && bp3Var.getMessagesController().v0(ko7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        y56 K = y56.K(bp3Var, un4Var);
                        ro3 ro3Var = new ro3((byte) 0);
                        Paint paint = new Paint(1);
                        ro3Var.b = paint;
                        ro3Var.c = new RectF();
                        paint.setColor(bp3Var.getThemedColor(j6c.A8));
                        K.Z(ro3Var);
                        K.l(R.drawable.tabs_reorder, on6.M0(2131750664, null), new pi3(this, (byte) 11), bp3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750740;
                        } else {
                            i2 = 2131750739;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, on6.M0(i2, str), new qo3(this, z, ko7Var), false);
                        boolean z7 = ko7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = on6.M0(2131750654, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = on6.M0(2131750696, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new hm7(this, arrayList, z3, (byte) 17), z7);
                        K.l(R.drawable.msg_markread, on6.M0(2131748364, null), new gj3(this, arrayList, (byte) 6), z6);
                        boolean z9 = ko7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750656;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750660;
                        }
                        K.l(i4, on6.M0(i5, null), new qo3(this, ko7Var3, z4), z9);
                        K.l(R.drawable.msg_share, bn4.M0((ko7Var2 == null && ko7Var2.e()) ? -1 : 0, on6.M0(2131748607, null), true), new l43(this, zArr, ko7Var2, (byte) 3), z2);
                        K.m(R.drawable.msg_delete, new gj3(this, ko7Var, (byte) 7), on6.M0(2131750746, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(cm.M(-12.0f), cm.M(-4.0f));
                        K.c0();
                        bp3Var.P0 = K;
                        return true;
                    }
                }
                ko7Var = null;
                if (ko7Var != null) {
                }
                boolean[] zArr2 = {true};
                ep7 messagesController2 = bp3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(bp3Var.b3) : messagesController2.y);
                if (ko7Var == null) {
                }
                if (z) {
                }
                if (ko7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                y56 K2 = y56.K(bp3Var, un4Var);
                ro3 ro3Var2 = new ro3((byte) 0);
                Paint paint2 = new Paint(1);
                ro3Var2.b = paint2;
                ro3Var2.c = new RectF();
                paint2.setColor(bp3Var.getThemedColor(j6c.A8));
                K2.Z(ro3Var2);
                K2.l(R.drawable.tabs_reorder, on6.M0(2131750664, null), new pi3(this, (byte) 11), bp3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, on6.M0(i2, str), new qo3(this, z, ko7Var), false);
                if (ko7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new hm7(this, arrayList, z3, (byte) 17), z7);
                K2.l(R.drawable.msg_markread, on6.M0(2131748364, null), new gj3(this, arrayList, (byte) 6), z62);
                if (ko7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, on6.M0(i5, null), new qo3(this, ko7Var3, z4), z9);
                K2.l(R.drawable.msg_share, bn4.M0((ko7Var2 == null && ko7Var2.e()) ? -1 : 0, on6.M0(2131748607, null), true), new l43(this, zArr2, ko7Var2, (byte) 3), z2);
                K2.m(R.drawable.msg_delete, new gj3(this, ko7Var, (byte) 7), on6.M0(2131750746, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(cm.M(-12.0f), cm.M(-4.0f));
                K2.c0();
                bp3Var.P0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // rn4
    public final boolean h() {
        y56 y56Var = this.b.P0;
        return y56Var != null && y56Var.G();
    }

    @Override // rn4
    public final void j(int i) {
        c((ko7) this.b.getMessagesController().T0().get(i));
    }

    @Override // rn4
    public final void l(int i, int i2) {
        int i3 = 0;
        while (true) {
            ap3[] ap3VarArr = this.b.i0;
            if (i3 >= ap3VarArr.length) {
                return;
            }
            ap3 ap3Var = ap3VarArr[i3];
            int i4 = ap3Var.h;
            if (i4 == i) {
                ap3Var.h = i2;
            } else if (i4 == i2) {
                ap3Var.h = i;
            }
            i3++;
        }
    }

    @Override // rn4
    public final int m(int i) {
        bp3 bp3Var = this.b;
        if (bp3Var.W0 == 3) {
            return 0;
        }
        if (i == bp3Var.D0.getDefaultTabId()) {
            return bp3Var.getMessagesStorage().O;
        }
        ArrayList T0 = bp3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((ko7) bp3Var.getMessagesController().T0().get(i)).d;
    }

    @Override // rn4
    public final void p(sn4 sn4Var, boolean z) {
        int i;
        int i2;
        bp3 bp3Var = this.b;
        int i3 = bp3Var.i0[0].h;
        int i4 = sn4Var.a;
        if (i3 != i4) {
            if (sn4Var.f) {
                bp3Var.D0.n(i4);
                i2 = ((e) bp3Var).currentAccount;
                bp3Var.showDialog(new ig6(3, i2, null, this.a, bp3Var));
                return;
            }
            ArrayList T0 = bp3Var.getMessagesController().T0();
            if (sn4Var.e || ((i = sn4Var.a) >= 0 && i < T0.size())) {
                ap3 ap3Var = bp3Var.i0[1];
                ap3Var.h = sn4Var.a;
                ap3Var.setVisibility(0);
                bp3Var.i0[1].setTranslationX(r6[0].getMeasuredWidth());
                bp3Var.r5(false);
                bp3Var.w5(true);
                bp3Var.O5(sn4Var.a, true);
                bp3Var.n3 = z;
            }
        }
    }
}
