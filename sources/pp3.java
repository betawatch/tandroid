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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pp3 implements mo4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ yp3 b;

    public pp3(yp3 yp3Var, Context context) {
        this.b = yp3Var;
        this.a = context;
    }

    @Override // mo4
    public final void a(float f) {
        yp3 yp3Var = this.b;
        if (f != 1.0f || yp3Var.i0[1].getVisibility() == 0 || yp3Var.o2) {
            boolean z = yp3Var.n3;
            xp3[] xp3VarArr = yp3Var.i0;
            if (z) {
                xp3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                yp3Var.i0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * yp3Var.i0[0].getMeasuredWidth()));
            } else {
                xp3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                yp3Var.i0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - yp3Var.i0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                xp3[] xp3VarArr2 = yp3Var.i0;
                xp3 xp3Var = xp3VarArr2[0];
                xp3VarArr2[0] = xp3VarArr2[1];
                xp3VarArr2[1] = xp3Var;
                xp3Var.setVisibility(8);
                yp3Var.r5(true);
                yp3Var.x5(false);
                yp3Var.N5(-1, true);
                yp3Var.D0.T = false;
                yp3Var.T2(yp3Var.i0[0]);
                yp3Var.i0[0].d.getClass();
                yp3Var.i0[1].d.getClass();
            }
        }
    }

    @Override // mo4
    public final boolean b() {
        return !this.b.o2;
    }

    public final void c(cp7 cp7Var) {
        boolean c = cp7Var.c();
        yp3 yp3Var = this.b;
        if (c) {
            gw4.X0(yp3Var, cp7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yp3Var.getParentActivity());
        String M0 = oo6.M0(2131750713, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131750712, null);
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.j(oo6.M0(2131751521, null), new db2(this, cp7Var, (byte) 29));
        yp3Var.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, yp3Var.getResourceProvider());
        }
    }

    @Override // mo4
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
    @Override // mo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(po4 po4Var) {
        a aVar;
        cp7 cp7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        cp7 cp7Var2;
        cp7 cp7Var3;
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
        yp3 yp3Var = this.b;
        if (yp3Var.W0 == 0) {
            aVar = ((e) yp3Var).actionBar;
            if (!aVar.D() && yp3Var.X == 0.0f) {
                w66 w66Var = yp3Var.P0;
                if (w66Var != null && w66Var.G()) {
                    yp3Var.P0.v();
                    yp3Var.P0 = null;
                    return false;
                }
                if (po4Var.getId() != yp3Var.D0.getDefaultTabId()) {
                    ArrayList V0 = yp3Var.getMessagesController().V0();
                    int id = po4Var.getId();
                    if (V0 != null && id >= 0 && id < V0.size()) {
                        cp7Var = (cp7) V0.get(po4Var.getId());
                        z = cp7Var != null;
                        boolean[] zArr = {true};
                        wp7 messagesController = yp3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.Y0(yp3Var.b3) : messagesController.y);
                        if (cp7Var == null) {
                            cp7Var2 = (cp7) yp3Var.getMessagesController().V0().get(po4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (cp7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!cp7Var2.a(yp3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!cp7Var2.c()) {
                                    if (cp7Var2.i.isEmpty()) {
                                        int i8 = cp7Var2.g;
                                        int i9 = wp7.A5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= cp7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) cp7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (O0 = yp3Var.getMessagesController().O0(Long.valueOf(-longValue))) != null && yn4.r0(O0)) {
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
                                    if (!yp3Var.getMessagesController().t2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            cp7Var2 = null;
                        }
                        if (z) {
                            yp3Var.getMessagesController().getClass();
                            if (cp7Var2 != null && (cp7Var2.g & 64) == 0) {
                                cp7Var3 = cp7Var2;
                            }
                            cp7Var3 = null;
                        } else {
                            ArrayList V02 = yp3Var.getMessagesController().V0();
                            for (int i12 = 0; i12 < V02.size(); i12++) {
                                if (((cp7) V02.get(i12)).d()) {
                                    cp7Var3 = (cp7) V02.get(i12);
                                    break;
                                }
                            }
                            cp7Var3 = null;
                        }
                        z4 = cp7Var3 == null && yp3Var.getMessagesController().w0(cp7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        w66 K = w66.K(yp3Var, po4Var);
                        op3 op3Var = new op3((byte) 0);
                        Paint paint = new Paint(1);
                        op3Var.b = paint;
                        op3Var.c = new RectF();
                        paint.setColor(yp3Var.getThemedColor(fqd.A8));
                        K.Z(op3Var);
                        K.l(R.drawable.tabs_reorder, oo6.M0(2131750628, null), new ag3(this, (byte) 14), yp3Var.getMessagesController().V0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750704;
                        } else {
                            i2 = 2131750703;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, oo6.M0(i2, str), new np3(this, z, cp7Var), false);
                        boolean z7 = cp7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = oo6.M0(2131750618, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = oo6.M0(2131750660, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new an7(this, arrayList, z3, (byte) 17), z7);
                        K.l(R.drawable.msg_markread, oo6.M0(2131748321, null), new tj3(this, arrayList, (byte) 7), z6);
                        boolean z9 = cp7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750620;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750624;
                        }
                        K.l(i4, oo6.M0(i5, null), new np3(this, cp7Var3, z4), z9);
                        K.l(R.drawable.msg_share, yn4.M0((cp7Var2 == null && cp7Var2.e()) ? -1 : 0, oo6.M0(2131748564, null), true), new o33(this, zArr, cp7Var2, (byte) 4), z2);
                        K.m(R.drawable.msg_delete, new tj3(this, cp7Var, (byte) 8), oo6.M0(2131750710, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(an.M(-12.0f), an.M(-4.0f));
                        K.c0();
                        yp3Var.P0 = K;
                        return true;
                    }
                }
                cp7Var = null;
                if (cp7Var != null) {
                }
                boolean[] zArr2 = {true};
                wp7 messagesController2 = yp3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.Y0(yp3Var.b3) : messagesController2.y);
                if (cp7Var == null) {
                }
                if (z) {
                }
                if (cp7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                w66 K2 = w66.K(yp3Var, po4Var);
                op3 op3Var2 = new op3((byte) 0);
                Paint paint2 = new Paint(1);
                op3Var2.b = paint2;
                op3Var2.c = new RectF();
                paint2.setColor(yp3Var.getThemedColor(fqd.A8));
                K2.Z(op3Var2);
                K2.l(R.drawable.tabs_reorder, oo6.M0(2131750628, null), new ag3(this, (byte) 14), yp3Var.getMessagesController().V0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, oo6.M0(i2, str), new np3(this, z, cp7Var), false);
                if (cp7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new an7(this, arrayList, z3, (byte) 17), z7);
                K2.l(R.drawable.msg_markread, oo6.M0(2131748321, null), new tj3(this, arrayList, (byte) 7), z62);
                if (cp7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, oo6.M0(i5, null), new np3(this, cp7Var3, z4), z9);
                K2.l(R.drawable.msg_share, yn4.M0((cp7Var2 == null && cp7Var2.e()) ? -1 : 0, oo6.M0(2131748564, null), true), new o33(this, zArr2, cp7Var2, (byte) 4), z2);
                K2.m(R.drawable.msg_delete, new tj3(this, cp7Var, (byte) 8), oo6.M0(2131750710, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(an.M(-12.0f), an.M(-4.0f));
                K2.c0();
                yp3Var.P0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // mo4
    public final boolean l() {
        w66 w66Var = this.b.P0;
        return w66Var != null && w66Var.G();
    }

    @Override // mo4
    public final void n(int i) {
        c((cp7) this.b.getMessagesController().V0().get(i));
    }

    @Override // mo4
    public final void q(int i, int i2) {
        int i3 = 0;
        while (true) {
            xp3[] xp3VarArr = this.b.i0;
            if (i3 >= xp3VarArr.length) {
                return;
            }
            xp3 xp3Var = xp3VarArr[i3];
            int i4 = xp3Var.h;
            if (i4 == i) {
                xp3Var.h = i2;
            } else if (i4 == i2) {
                xp3Var.h = i;
            }
            i3++;
        }
    }

    @Override // mo4
    public final int r(int i) {
        yp3 yp3Var = this.b;
        if (yp3Var.W0 == 3) {
            return 0;
        }
        if (i == yp3Var.D0.getDefaultTabId()) {
            return yp3Var.getMessagesStorage().O;
        }
        ArrayList V0 = yp3Var.getMessagesController().V0();
        if (i < 0 || i >= V0.size()) {
            return 0;
        }
        return ((cp7) yp3Var.getMessagesController().V0().get(i)).d;
    }

    @Override // mo4
    public final void t(no4 no4Var, boolean z) {
        int i;
        int i2;
        yp3 yp3Var = this.b;
        int i3 = yp3Var.i0[0].h;
        int i4 = no4Var.a;
        if (i3 != i4) {
            if (no4Var.f) {
                yp3Var.D0.n(i4);
                i2 = ((e) yp3Var).currentAccount;
                yp3Var.showDialog(new ih6(3, i2, null, this.a, yp3Var));
                return;
            }
            ArrayList V0 = yp3Var.getMessagesController().V0();
            if (no4Var.e || ((i = no4Var.a) >= 0 && i < V0.size())) {
                xp3 xp3Var = yp3Var.i0[1];
                xp3Var.h = no4Var.a;
                xp3Var.setVisibility(0);
                yp3Var.i0[1].setTranslationX(r6[0].getMeasuredWidth());
                yp3Var.r5(false);
                yp3Var.v5(true);
                yp3Var.N5(no4Var.a, true);
                yp3Var.n3 = z;
            }
        }
    }
}
