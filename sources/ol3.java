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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ol3 implements ij4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ xl3 b;

    public ol3(xl3 xl3Var, Context context) {
        this.b = xl3Var;
        this.a = context;
    }

    @Override // ij4
    public final int A(int i) {
        xl3 xl3Var = this.b;
        if (xl3Var.T0 == 3) {
            return 0;
        }
        if (i == xl3Var.A0.getDefaultTabId()) {
            return xl3Var.getMessagesStorage().L;
        }
        ArrayList T0 = xl3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((wg7) xl3Var.getMessagesController().T0().get(i)).d;
    }

    @Override // ij4
    public final void E(jj4 jj4Var, boolean z) {
        int i;
        int i2;
        xl3 xl3Var = this.b;
        int i3 = xl3Var.f0[0].h;
        int i4 = jj4Var.a;
        if (i3 != i4) {
            if (jj4Var.f) {
                xl3Var.A0.n(i4);
                i2 = ((e) xl3Var).currentAccount;
                xl3Var.showDialog(new z86(3, i2, null, this.a, xl3Var));
                return;
            }
            ArrayList T0 = xl3Var.getMessagesController().T0();
            if (jj4Var.e || ((i = jj4Var.a) >= 0 && i < T0.size())) {
                wl3 wl3Var = xl3Var.f0[1];
                wl3Var.h = jj4Var.a;
                wl3Var.setVisibility(0);
                xl3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                xl3Var.j5(false);
                xl3Var.n5(true);
                xl3Var.F5(jj4Var.a, true);
                xl3Var.k3 = z;
            }
        }
    }

    @Override // ij4
    public final void a(float f) {
        xl3 xl3Var = this.b;
        if (f != 1.0f || xl3Var.f0[1].getVisibility() == 0 || xl3Var.l2) {
            boolean z = xl3Var.k3;
            wl3[] wl3VarArr = xl3Var.f0;
            if (z) {
                wl3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                xl3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * xl3Var.f0[0].getMeasuredWidth()));
            } else {
                wl3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                xl3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - xl3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                wl3[] wl3VarArr2 = xl3Var.f0;
                wl3 wl3Var = wl3VarArr2[0];
                wl3VarArr2[0] = wl3VarArr2[1];
                wl3VarArr2[1] = wl3Var;
                wl3Var.setVisibility(8);
                xl3Var.j5(true);
                xl3Var.p5(false);
                xl3Var.F5(-1, true);
                xl3Var.A0.Q = false;
                xl3Var.L2(xl3Var.f0[0]);
                xl3Var.f0[0].d.getClass();
                xl3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // ij4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(wg7 wg7Var) {
        boolean c = wg7Var.c();
        xl3 xl3Var = this.b;
        if (c) {
            tq4.W0(xl3Var, wg7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xl3Var.getParentActivity());
        String M0 = fg6.M0(2131750748, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131750747, null);
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131751556, null), new j92(this, wg7Var, (byte) 27));
        xl3Var.showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, xl3Var.getResourceProvider());
        }
    }

    @Override // ij4
    public final void d() {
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
    @Override // ij4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(lj4 lj4Var) {
        a aVar;
        wg7 wg7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        wg7 wg7Var2;
        wg7 wg7Var3;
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
        xl3 xl3Var = this.b;
        if (xl3Var.T0 == 0) {
            aVar = ((e) xl3Var).actionBar;
            if (!aVar.C() && xl3Var.U == 0.0f) {
                sy5 sy5Var = xl3Var.M0;
                if (sy5Var != null && sy5Var.G()) {
                    xl3Var.M0.v();
                    xl3Var.M0 = null;
                    return false;
                }
                if (lj4Var.getId() != xl3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = xl3Var.getMessagesController().T0();
                    int id = lj4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        wg7Var = (wg7) T0.get(lj4Var.getId());
                        z = wg7Var != null;
                        boolean[] zArr = {true};
                        qh7 messagesController = xl3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(xl3Var.Y2) : messagesController.y);
                        if (wg7Var == null) {
                            wg7Var2 = (wg7) xl3Var.getMessagesController().T0().get(lj4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (wg7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!wg7Var2.a(xl3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!wg7Var2.c()) {
                                    if (wg7Var2.i.isEmpty()) {
                                        int i8 = wg7Var2.g;
                                        int i9 = qh7.w5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= wg7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) wg7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = xl3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && vi4.j0(M02)) {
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
                                    if (!xl3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            wg7Var2 = null;
                        }
                        if (z) {
                            xl3Var.getMessagesController().getClass();
                            if (wg7Var2 != null && (wg7Var2.g & 64) == 0) {
                                wg7Var3 = wg7Var2;
                            }
                            wg7Var3 = null;
                        } else {
                            ArrayList T02 = xl3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((wg7) T02.get(i12)).d()) {
                                    wg7Var3 = (wg7) T02.get(i12);
                                    break;
                                }
                            }
                            wg7Var3 = null;
                        }
                        z4 = wg7Var3 == null && xl3Var.getMessagesController().v0(wg7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        sy5 K = sy5.K(xl3Var, lj4Var);
                        nl3 nl3Var = new nl3((byte) 0);
                        Paint paint = new Paint(1);
                        nl3Var.b = paint;
                        nl3Var.c = new RectF();
                        paint.setColor(xl3Var.getThemedColor(svb.G8));
                        K.Z(nl3Var);
                        K.l(R.drawable.tabs_reorder, fg6.M0(2131750663, null), new hf3(this, (byte) 10), xl3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750739;
                        } else {
                            i2 = 2131750738;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, fg6.M0(i2, str), new ml3(this, z, wg7Var), false);
                        boolean z7 = wg7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = fg6.M0(2131750653, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = fg6.M0(2131750695, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new we7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, fg6.M0(2131748426, null), new aj3(this, arrayList, (byte) 5), z6);
                        boolean z9 = wg7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750655;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750659;
                        }
                        K.l(i4, fg6.M0(i5, null), new ml3(this, wg7Var3, z4), z9);
                        K.l(R.drawable.msg_share, vi4.E0((wg7Var2 == null && wg7Var2.e()) ? -1 : 0, fg6.M0(2131748669, null), true), new ix2(this, zArr, wg7Var2, (byte) 5), z2);
                        K.m(R.drawable.msg_delete, new aj3(this, wg7Var, (byte) 6), fg6.M0(2131750745, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(ul.M(-12.0f), ul.M(-4.0f));
                        K.c0();
                        xl3Var.M0 = K;
                        return true;
                    }
                }
                wg7Var = null;
                if (wg7Var != null) {
                }
                boolean[] zArr2 = {true};
                qh7 messagesController2 = xl3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(xl3Var.Y2) : messagesController2.y);
                if (wg7Var == null) {
                }
                if (z) {
                }
                if (wg7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                sy5 K2 = sy5.K(xl3Var, lj4Var);
                nl3 nl3Var2 = new nl3((byte) 0);
                Paint paint2 = new Paint(1);
                nl3Var2.b = paint2;
                nl3Var2.c = new RectF();
                paint2.setColor(xl3Var.getThemedColor(svb.G8));
                K2.Z(nl3Var2);
                K2.l(R.drawable.tabs_reorder, fg6.M0(2131750663, null), new hf3(this, (byte) 10), xl3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, fg6.M0(i2, str), new ml3(this, z, wg7Var), false);
                if (wg7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new we7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, fg6.M0(2131748426, null), new aj3(this, arrayList, (byte) 5), z62);
                if (wg7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, fg6.M0(i5, null), new ml3(this, wg7Var3, z4), z9);
                K2.l(R.drawable.msg_share, vi4.E0((wg7Var2 == null && wg7Var2.e()) ? -1 : 0, fg6.M0(2131748669, null), true), new ix2(this, zArr2, wg7Var2, (byte) 5), z2);
                K2.m(R.drawable.msg_delete, new aj3(this, wg7Var, (byte) 6), fg6.M0(2131750745, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(ul.M(-12.0f), ul.M(-4.0f));
                K2.c0();
                xl3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // ij4
    public final boolean g() {
        sy5 sy5Var = this.b.M0;
        return sy5Var != null && sy5Var.G();
    }

    @Override // ij4
    public final void q(int i) {
        c((wg7) this.b.getMessagesController().T0().get(i));
    }

    @Override // ij4
    public final void w(int i, int i2) {
        int i3 = 0;
        while (true) {
            wl3[] wl3VarArr = this.b.f0;
            if (i3 >= wl3VarArr.length) {
                return;
            }
            wl3 wl3Var = wl3VarArr[i3];
            int i4 = wl3Var.h;
            if (i4 == i) {
                wl3Var.h = i2;
            } else if (i4 == i2) {
                wl3Var.h = i;
            }
            i3++;
        }
    }
}
