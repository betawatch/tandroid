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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rk3 implements fh4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ bl3 b;

    public rk3(bl3 bl3Var, Context context) {
        this.b = bl3Var;
        this.a = context;
    }

    @Override // fh4
    public final void a(float f) {
        bl3 bl3Var = this.b;
        if (f != 1.0f || bl3Var.f0[1].getVisibility() == 0 || bl3Var.l2) {
            boolean z = bl3Var.k3;
            al3[] al3VarArr = bl3Var.f0;
            if (z) {
                al3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                bl3Var.f0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * bl3Var.f0[0].getMeasuredWidth()));
            } else {
                al3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                bl3Var.f0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - bl3Var.f0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                al3[] al3VarArr2 = bl3Var.f0;
                al3 al3Var = al3VarArr2[0];
                al3VarArr2[0] = al3VarArr2[1];
                al3VarArr2[1] = al3Var;
                al3Var.setVisibility(8);
                bl3Var.j5(true);
                bl3Var.p5(false);
                bl3Var.F5(-1, true);
                bl3Var.A0.Q = false;
                bl3Var.M2(bl3Var.f0[0]);
                bl3Var.f0[0].d.getClass();
                bl3Var.f0[1].d.getClass();
            }
        }
    }

    @Override // fh4
    public final boolean b() {
        return !this.b.l2;
    }

    public final void c(ee7 ee7Var) {
        boolean c = ee7Var.c();
        bl3 bl3Var = this.b;
        if (c) {
            so4.c1(bl3Var, ee7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getParentActivity());
        String M0 = nd6.M0(2131750723, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131750722, null);
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131751531, null), new t82(this, ee7Var, (byte) 27));
        bl3Var.showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, bl3Var.getResourceProvider());
        }
    }

    @Override // fh4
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
    @Override // fh4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(ih4 ih4Var) {
        a aVar;
        ee7 ee7Var;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        ee7 ee7Var2;
        ee7 ee7Var3;
        boolean z4;
        int i;
        String str;
        int i2;
        CharSequence M0;
        int i3;
        int i4;
        int i5;
        boolean z5;
        TLRPC.Chat N0;
        bl3 bl3Var = this.b;
        if (bl3Var.T0 == 0) {
            aVar = ((e) bl3Var).actionBar;
            if (!aVar.z() && bl3Var.U == 0.0f) {
                bw5 bw5Var = bl3Var.M0;
                if (bw5Var != null && bw5Var.E()) {
                    bl3Var.M0.u();
                    bl3Var.M0 = null;
                    return false;
                }
                if (ih4Var.getId() != bl3Var.A0.getDefaultTabId()) {
                    ArrayList U0 = bl3Var.getMessagesController().U0();
                    int id = ih4Var.getId();
                    if (U0 != null && id >= 0 && id < U0.size()) {
                        ee7Var = (ee7) U0.get(ih4Var.getId());
                        z = ee7Var != null;
                        boolean[] zArr = {true};
                        ye7 messagesController = bl3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.X0(bl3Var.Y2) : messagesController.y);
                        if (ee7Var == null) {
                            ee7Var2 = (ee7) bl3Var.getMessagesController().U0().get(ih4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (ee7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!ee7Var2.a(bl3Var.getAccountInstance(), ((TLRPC.Dialog) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!ee7Var2.c()) {
                                    if (ee7Var2.i.isEmpty()) {
                                        int i8 = ee7Var2.g;
                                        int i9 = ye7.t5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= ee7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) ee7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (N0 = bl3Var.getMessagesController().N0(Long.valueOf(-longValue))) != null && rg4.j0(N0)) {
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
                                    if (!bl3Var.getMessagesController().q2(((TLRPC.Dialog) arrayList.get(i11)).id, 0L, null)) {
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
                            ee7Var2 = null;
                        }
                        if (z) {
                            bl3Var.getMessagesController().getClass();
                            if (ee7Var2 != null && (ee7Var2.g & 64) == 0) {
                                ee7Var3 = ee7Var2;
                            }
                            ee7Var3 = null;
                        } else {
                            ArrayList U02 = bl3Var.getMessagesController().U0();
                            for (int i12 = 0; i12 < U02.size(); i12++) {
                                if (((ee7) U02.get(i12)).d()) {
                                    ee7Var3 = (ee7) U02.get(i12);
                                    break;
                                }
                            }
                            ee7Var3 = null;
                        }
                        z4 = ee7Var3 == null && bl3Var.getMessagesController().v0(ee7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((TLRPC.Dialog) arrayList.get(i)).unread_mark || ((TLRPC.Dialog) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        bw5 I = bw5.I(bl3Var, ih4Var);
                        qk3 qk3Var = new qk3((byte) 0);
                        Paint paint = new Paint(1);
                        qk3Var.b = paint;
                        qk3Var.c = new RectF();
                        paint.setColor(bl3Var.getThemedColor(brb.G8));
                        I.X(qk3Var);
                        I.k(R.drawable.tabs_reorder, nd6.M0(2131750638, null), new ke3(this, (byte) 10), bl3Var.getMessagesController().U0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750714;
                        } else {
                            i2 = 2131750713;
                            str = null;
                        }
                        I.b(R.drawable.msg_edit, nd6.M0(i2, str), new pk3(this, z, ee7Var), false);
                        boolean z7 = ee7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = nd6.M0(2131750628, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = nd6.M0(2131750670, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        I.k(i3, M0, new ec7(this, arrayList, z3, (byte) 16), z7);
                        I.k(R.drawable.msg_markread, nd6.M0(2131748404, null), new ye3(this, arrayList, (byte) 7), z6);
                        boolean z9 = ee7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750630;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750634;
                        }
                        I.k(i4, nd6.M0(i5, null), new pk3(this, ee7Var3, z4), z9);
                        I.k(R.drawable.msg_share, rg4.E0((ee7Var2 == null && ee7Var2.e()) ? -1 : 0, nd6.M0(2131748647, null), true), new iw2(this, zArr, ee7Var2, (byte) 6), z2);
                        I.l(R.drawable.msg_delete, new ye3(this, ee7Var, (byte) 8), nd6.M0(2131750720, null), !z8, true);
                        I.s = (short) 96;
                        I.i = (byte) 3;
                        I.b0(hm.L(-12.0f), hm.L(-4.0f));
                        I.a0();
                        bl3Var.M0 = I;
                        return true;
                    }
                }
                ee7Var = null;
                if (ee7Var != null) {
                }
                boolean[] zArr2 = {true};
                ye7 messagesController2 = bl3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.X0(bl3Var.Y2) : messagesController2.y);
                if (ee7Var == null) {
                }
                if (z) {
                }
                if (ee7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                bw5 I2 = bw5.I(bl3Var, ih4Var);
                qk3 qk3Var2 = new qk3((byte) 0);
                Paint paint2 = new Paint(1);
                qk3Var2.b = paint2;
                qk3Var2.c = new RectF();
                paint2.setColor(bl3Var.getThemedColor(brb.G8));
                I2.X(qk3Var2);
                I2.k(R.drawable.tabs_reorder, nd6.M0(2131750638, null), new ke3(this, (byte) 10), bl3Var.getMessagesController().U0().size() <= 1);
                if (z) {
                }
                I2.b(R.drawable.msg_edit, nd6.M0(i2, str), new pk3(this, z, ee7Var), false);
                if (ee7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                I2.k(i3, M0, new ec7(this, arrayList, z3, (byte) 16), z7);
                I2.k(R.drawable.msg_markread, nd6.M0(2131748404, null), new ye3(this, arrayList, (byte) 7), z62);
                if (ee7Var3 == null) {
                }
                if (z4) {
                }
                I2.k(i4, nd6.M0(i5, null), new pk3(this, ee7Var3, z4), z9);
                I2.k(R.drawable.msg_share, rg4.E0((ee7Var2 == null && ee7Var2.e()) ? -1 : 0, nd6.M0(2131748647, null), true), new iw2(this, zArr2, ee7Var2, (byte) 6), z2);
                I2.l(R.drawable.msg_delete, new ye3(this, ee7Var, (byte) 8), nd6.M0(2131750720, null), !z82, true);
                I2.s = (short) 96;
                I2.i = (byte) 3;
                I2.b0(hm.L(-12.0f), hm.L(-4.0f));
                I2.a0();
                bl3Var.M0 = I2;
                return true;
            }
        }
        return false;
    }

    @Override // fh4
    public final boolean i() {
        bw5 bw5Var = this.b.M0;
        return bw5Var != null && bw5Var.E();
    }

    @Override // fh4
    public final void j(int i) {
        c((ee7) this.b.getMessagesController().U0().get(i));
    }

    @Override // fh4
    public final void k(int i, int i2) {
        int i3 = 0;
        while (true) {
            al3[] al3VarArr = this.b.f0;
            if (i3 >= al3VarArr.length) {
                return;
            }
            al3 al3Var = al3VarArr[i3];
            int i4 = al3Var.h;
            if (i4 == i) {
                al3Var.h = i2;
            } else if (i4 == i2) {
                al3Var.h = i;
            }
            i3++;
        }
    }

    @Override // fh4
    public final int m(int i) {
        bl3 bl3Var = this.b;
        if (bl3Var.T0 == 3) {
            return 0;
        }
        if (i == bl3Var.A0.getDefaultTabId()) {
            return bl3Var.getMessagesStorage().L;
        }
        ArrayList U0 = bl3Var.getMessagesController().U0();
        if (i < 0 || i >= U0.size()) {
            return 0;
        }
        return ((ee7) bl3Var.getMessagesController().U0().get(i)).d;
    }

    @Override // fh4
    public final void p(gh4 gh4Var, boolean z) {
        int i;
        int i2;
        bl3 bl3Var = this.b;
        int i3 = bl3Var.f0[0].h;
        int i4 = gh4Var.a;
        if (i3 != i4) {
            if (gh4Var.f) {
                bl3Var.A0.n(i4);
                i2 = ((e) bl3Var).currentAccount;
                bl3Var.showDialog(new j66(3, i2, null, this.a, bl3Var));
                return;
            }
            ArrayList U0 = bl3Var.getMessagesController().U0();
            if (gh4Var.e || ((i = gh4Var.a) >= 0 && i < U0.size())) {
                al3 al3Var = bl3Var.f0[1];
                al3Var.h = gh4Var.a;
                al3Var.setVisibility(0);
                bl3Var.f0[1].setTranslationX(r6[0].getMeasuredWidth());
                bl3Var.j5(false);
                bl3Var.n5(true);
                bl3Var.F5(gh4Var.a, true);
                bl3Var.k3 = z;
            }
        }
    }
}
