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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uj3 implements xg4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ dk3 b;

    public uj3(dk3 dk3Var, Context context) {
        this.b = dk3Var;
        this.a = context;
    }

    @Override // xg4
    public final void a(float f) {
        dk3 dk3Var = this.b;
        if (f != 1.0f || dk3Var.f0[1].getVisibility() == 0 || dk3Var.l2) {
            boolean z = dk3Var.k3;
            ck3[] ck3VarArr = dk3Var.f0;
            if (z) {
                ck3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                dk3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * dk3Var.f0[0].getMeasuredWidth()));
            } else {
                ck3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                dk3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - dk3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                ck3[] ck3VarArr2 = dk3Var.f0;
                ck3 ck3Var = ck3VarArr2[0];
                ck3VarArr2[0] = ck3VarArr2[1];
                ck3VarArr2[1] = ck3Var;
                ck3Var.setVisibility(8);
                dk3Var.i5(true);
                dk3Var.o5(false);
                dk3Var.E5(-1, true);
                dk3Var.A0.Q = false;
                dk3Var.L2(dk3Var.f0[0]);
                dk3Var.f0[0].d.getClass();
                dk3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // xg4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(id7 id7Var) {
        boolean c = id7Var.c();
        dk3 dk3Var = this.b;
        if (c) {
            no4.c1(dk3Var, id7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
        String M0 = sc6.M0(2131750747, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131750746, null);
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131751555, null), new w72(this, id7Var, (byte) 27));
        dk3Var.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, dk3Var.getResourceProvider());
        }
    }

    @Override // xg4
    public final void e() {
        this.b.Q4(true, false);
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
    @Override // xg4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(ah4 ah4Var) {
        a aVar;
        id7 id7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        id7 id7Var2;
        id7 id7Var3;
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
        dk3 dk3Var = this.b;
        if (dk3Var.T0 == 0) {
            aVar = ((e) dk3Var).actionBar;
            if (!aVar.z() && dk3Var.U == 0.0f) {
                gv5 gv5Var = dk3Var.M0;
                if (gv5Var != null && gv5Var.G()) {
                    dk3Var.M0.v();
                    dk3Var.M0 = null;
                    return false;
                }
                if (ah4Var.getId() != dk3Var.A0.getDefaultTabId()) {
                    ArrayList T0 = dk3Var.getMessagesController().T0();
                    int id = ah4Var.getId();
                    if (T0 != null && id >= 0 && id < T0.size()) {
                        id7Var = (id7) T0.get(ah4Var.getId());
                        z = id7Var != null;
                        boolean[] zArr = {true};
                        ce7 messagesController = dk3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.W0(dk3Var.Y2) : messagesController.y);
                        if (id7Var == null) {
                            id7Var2 = (id7) dk3Var.getMessagesController().T0().get(ah4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (id7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!id7Var2.a(dk3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!id7Var2.c()) {
                                    if (id7Var2.i.isEmpty()) {
                                        int i8 = id7Var2.g;
                                        int i9 = ce7.s5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= id7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) id7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (M02 = dk3Var.getMessagesController().M0(Long.valueOf(-longValue))) != null && kg4.h0(M02)) {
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
                                    if (!dk3Var.getMessagesController().p2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            id7Var2 = null;
                        }
                        if (z) {
                            dk3Var.getMessagesController().getClass();
                            if (id7Var2 != null && (id7Var2.g & 64) == 0) {
                                id7Var3 = id7Var2;
                            }
                            id7Var3 = null;
                        } else {
                            ArrayList T02 = dk3Var.getMessagesController().T0();
                            for (int i12 = 0; i12 < T02.size(); i12++) {
                                if (((id7) T02.get(i12)).d()) {
                                    id7Var3 = (id7) T02.get(i12);
                                    break;
                                }
                            }
                            id7Var3 = null;
                        }
                        z4 = id7Var3 == null && dk3Var.getMessagesController().v0(id7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        gv5 K = gv5.K(dk3Var, ah4Var);
                        tj3 tj3Var = new tj3((byte) 0);
                        Paint paint = new Paint(1);
                        tj3Var.b = paint;
                        tj3Var.c = new RectF();
                        paint.setColor(dk3Var.getThemedColor(pqb.G8));
                        K.Z(tj3Var);
                        K.l(R.drawable.tabs_reorder, sc6.M0(2131750662, null), new ih3(this, (byte) 8), dk3Var.getMessagesController().T0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750738;
                        } else {
                            i2 = 2131750737;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, sc6.M0(i2, str), new sj3(this, z, id7Var), false);
                        boolean z7 = id7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = sc6.M0(2131750652, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = sc6.M0(2131750694, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new hb7(this, arrayList, z3, (byte) 16), z7);
                        K.l(R.drawable.msg_markread, sc6.M0(2131748428, null), new fe3(this, arrayList, (byte) 6), z6);
                        boolean z9 = id7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750654;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750658;
                        }
                        K.l(i4, sc6.M0(i5, null), new sj3(this, id7Var3, z4), z9);
                        K.l(R.drawable.msg_share, kg4.D0((id7Var2 == null && id7Var2.e()) ? -1 : 0, sc6.M0(2131748671, null), true), new lv2(this, zArr, id7Var2, (byte) 6), z2);
                        K.m(R.drawable.msg_delete, new fe3(this, id7Var, (byte) 7), sc6.M0(2131750744, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(gl.M(-12.0f), gl.M(-4.0f));
                        K.c0();
                        dk3Var.M0 = K;
                        return true;
                    }
                }
                id7Var = null;
                if (id7Var != null) {
                }
                boolean[] zArr2 = {true};
                ce7 messagesController2 = dk3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.W0(dk3Var.Y2) : messagesController2.y);
                if (id7Var == null) {
                }
                if (z) {
                }
                if (id7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                gv5 K2 = gv5.K(dk3Var, ah4Var);
                tj3 tj3Var2 = new tj3((byte) 0);
                Paint paint2 = new Paint(1);
                tj3Var2.b = paint2;
                tj3Var2.c = new RectF();
                paint2.setColor(dk3Var.getThemedColor(pqb.G8));
                K2.Z(tj3Var2);
                K2.l(R.drawable.tabs_reorder, sc6.M0(2131750662, null), new ih3(this, (byte) 8), dk3Var.getMessagesController().T0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, sc6.M0(i2, str), new sj3(this, z, id7Var), false);
                if (id7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new hb7(this, arrayList, z3, (byte) 16), z7);
                K2.l(R.drawable.msg_markread, sc6.M0(2131748428, null), new fe3(this, arrayList, (byte) 6), z62);
                if (id7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, sc6.M0(i5, null), new sj3(this, id7Var3, z4), z9);
                K2.l(R.drawable.msg_share, kg4.D0((id7Var2 == null && id7Var2.e()) ? -1 : 0, sc6.M0(2131748671, null), true), new lv2(this, zArr2, id7Var2, (byte) 6), z2);
                K2.m(R.drawable.msg_delete, new fe3(this, id7Var, (byte) 7), sc6.M0(2131750744, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(gl.M(-12.0f), gl.M(-4.0f));
                K2.c0();
                dk3Var.M0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // xg4
    public final boolean i() {
        gv5 gv5Var = this.b.M0;
        return gv5Var != null && gv5Var.G();
    }

    @Override // xg4
    public final void l(int i) {
        c((id7) this.b.getMessagesController().T0().get(i));
    }

    @Override // xg4
    public final void p(int i, int i2) {
        int i3 = 0;
        while (true) {
            ck3[] ck3VarArr = this.b.f0;
            if (i3 >= ck3VarArr.length) {
                return;
            }
            ck3 ck3Var = ck3VarArr[i3];
            int i4 = ck3Var.h;
            if (i4 == i) {
                ck3Var.h = i2;
            } else if (i4 == i2) {
                ck3Var.h = i;
            }
            i3++;
        }
    }

    @Override // xg4
    public final int q(int i) {
        dk3 dk3Var = this.b;
        if (dk3Var.T0 == 3) {
            return 0;
        }
        if (i == dk3Var.A0.getDefaultTabId()) {
            return dk3Var.getMessagesStorage().L;
        }
        ArrayList T0 = dk3Var.getMessagesController().T0();
        if (i < 0 || i >= T0.size()) {
            return 0;
        }
        return ((id7) dk3Var.getMessagesController().T0().get(i)).d;
    }

    @Override // xg4
    public final void s(yg4 yg4Var, boolean z) {
        int i;
        int i2;
        dk3 dk3Var = this.b;
        int i3 = dk3Var.f0[0].h;
        int i4 = yg4Var.a;
        if (i3 != i4) {
            if (yg4Var.f) {
                dk3Var.A0.n(i4);
                i2 = ((e) dk3Var).currentAccount;
                dk3Var.showDialog(new o56(3, i2, null, this.a, dk3Var));
                return;
            }
            ArrayList T0 = dk3Var.getMessagesController().T0();
            if (yg4Var.e || ((i = yg4Var.a) >= 0 && i < T0.size())) {
                ck3 ck3Var = dk3Var.f0[1];
                ck3Var.h = yg4Var.a;
                ck3Var.setVisibility(0);
                dk3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                dk3Var.i5(false);
                dk3Var.m5(true);
                dk3Var.E5(yg4Var.a, true);
                dk3Var.k3 = z;
            }
        }
    }
}
