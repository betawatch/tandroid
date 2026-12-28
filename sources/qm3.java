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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qm3 implements vk4 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ zm3 b;

    public qm3(zm3 zm3Var, Context context) {
        this.b = zm3Var;
        this.a = context;
    }

    @Override // vk4
    public final void a(float f) {
        zm3 zm3Var = this.b;
        if (f != 1.0f || zm3Var.i0[1].getVisibility() == 0 || zm3Var.o2) {
            boolean z = zm3Var.n3;
            ym3[] ym3VarArr = zm3Var.i0;
            if (z) {
                ym3VarArr[0].setTranslationX((-f) * r2.getMeasuredWidth());
                zm3Var.i0[1].setTranslationX(r2[0].getMeasuredWidth() - (f * zm3Var.i0[0].getMeasuredWidth()));
            } else {
                ym3VarArr[0].setTranslationX(r2.getMeasuredWidth() * f);
                zm3Var.i0[1].setTranslationX((f * r2[0].getMeasuredWidth()) - zm3Var.i0[0].getMeasuredWidth());
            }
            if (f == 1.0f) {
                ym3[] ym3VarArr2 = zm3Var.i0;
                ym3 ym3Var = ym3VarArr2[0];
                ym3VarArr2[0] = ym3VarArr2[1];
                ym3VarArr2[1] = ym3Var;
                ym3Var.setVisibility(8);
                zm3Var.r5(true);
                zm3Var.x5(false);
                zm3Var.N5(-1, true);
                zm3Var.D0.T = false;
                zm3Var.T2(zm3Var.i0[0]);
                zm3Var.i0[0].d.getClass();
                zm3Var.i0[1].d.getClass();
            }
        }
    }

    public final void b(ni7 ni7Var) {
        boolean c = ni7Var.c();
        zm3 zm3Var = this.b;
        if (c) {
            is4.X0(zm3Var, ni7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zm3Var.getParentActivity());
        String M0 = ki6.M0(2131750713, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131750712, null);
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.j(ki6.M0(2131751521, null), new e92(this, ni7Var, (byte) 29));
        zm3Var.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, zm3Var.getResourceProvider());
        }
    }

    @Override // vk4
    public final boolean c() {
        return !this.b.o2;
    }

    @Override // vk4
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
    @Override // vk4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(yk4 yk4Var) {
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
        tub O0;
        zm3 zm3Var = this.b;
        if (zm3Var.W0 == 0) {
            aVar = ((e) zm3Var).actionBar;
            if (!aVar.D() && zm3Var.X == 0.0f) {
                g16 g16Var = zm3Var.P0;
                if (g16Var != null && g16Var.G()) {
                    zm3Var.P0.v();
                    zm3Var.P0 = null;
                    return false;
                }
                if (yk4Var.getId() != zm3Var.D0.getDefaultTabId()) {
                    ArrayList V0 = zm3Var.getMessagesController().V0();
                    int id = yk4Var.getId();
                    if (V0 != null && id >= 0 && id < V0.size()) {
                        ni7Var = (ni7) V0.get(yk4Var.getId());
                        z = ni7Var != null;
                        boolean[] zArr = {true};
                        gj7 messagesController = zm3Var.getMessagesController();
                        arrayList = new ArrayList(!z ? messagesController.Y0(zm3Var.b3) : messagesController.y);
                        if (ni7Var == null) {
                            ni7Var2 = (ni7) zm3Var.getMessagesController().V0().get(yk4Var.getId());
                            int i6 = 0;
                            int i7 = i6;
                            if (ni7Var2 != null) {
                                while (i7 < arrayList.size()) {
                                    if (!ni7Var2.a(zm3Var.getAccountInstance(), ((yxb) arrayList.get(i7)).id)) {
                                        arrayList.remove(i7);
                                        i7--;
                                    }
                                    i7++;
                                }
                                if (!ni7Var2.c()) {
                                    if (ni7Var2.i.isEmpty()) {
                                        int i8 = ni7Var2.g;
                                        int i9 = gj7.A5;
                                    }
                                    i6 = 0;
                                    if (i6 != 0) {
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= ni7Var2.h.size()) {
                                                break;
                                            }
                                            long longValue = ((Long) ni7Var2.h.get(i10)).longValue();
                                            if (longValue < 0 && (O0 = zm3Var.getMessagesController().O0(Long.valueOf(-longValue))) != null && hk4.r0(O0)) {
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
                                    if (!zm3Var.getMessagesController().t2(((yxb) arrayList.get(i11)).id, 0L, null)) {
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
                            zm3Var.getMessagesController().getClass();
                            if (ni7Var2 != null && (ni7Var2.g & 64) == 0) {
                                ni7Var3 = ni7Var2;
                            }
                            ni7Var3 = null;
                        } else {
                            ArrayList V02 = zm3Var.getMessagesController().V0();
                            for (int i12 = 0; i12 < V02.size(); i12++) {
                                if (((ni7) V02.get(i12)).d()) {
                                    ni7Var3 = (ni7) V02.get(i12);
                                    break;
                                }
                            }
                            ni7Var3 = null;
                        }
                        z4 = ni7Var3 == null && zm3Var.getMessagesController().w0(ni7Var3);
                        boolean z6 = false;
                        for (i = 0; i < arrayList.size(); i++) {
                            if (((yxb) arrayList.get(i)).unread_mark || ((yxb) arrayList.get(i)).unread_count > 0) {
                                z6 = true;
                            }
                        }
                        g16 K = g16.K(zm3Var, yk4Var);
                        pm3 pm3Var = new pm3((byte) 0);
                        Paint paint = new Paint(1);
                        pm3Var.b = paint;
                        pm3Var.c = new RectF();
                        paint.setColor(zm3Var.getThemedColor(aje.A8));
                        K.Z(pm3Var);
                        K.l(R.drawable.tabs_reorder, ki6.M0(2131750628, null), new ed3(this, (byte) 14), zm3Var.getMessagesController().V0().size() <= 1);
                        if (z) {
                            str = null;
                            i2 = 2131750704;
                        } else {
                            i2 = 2131750703;
                            str = null;
                        }
                        K.b(R.drawable.msg_edit, ki6.M0(i2, str), new om3(this, z, ni7Var), false);
                        boolean z7 = ni7Var == null && !arrayList.isEmpty();
                        if (z3) {
                            M0 = ki6.M0(2131750618, null);
                            i3 = R.drawable.msg_unmute;
                        } else {
                            M0 = ki6.M0(2131750660, null);
                            i3 = R.drawable.msg_mute;
                        }
                        boolean z8 = z;
                        K.l(i3, M0, new eg7(this, arrayList, z3, (byte) 17), z7);
                        K.l(R.drawable.msg_markread, ki6.M0(2131748321, null), new zg3(this, arrayList, (byte) 7), z6);
                        boolean z9 = ni7Var3 == null;
                        if (z4) {
                            i4 = R.drawable.msg_markunread;
                            i5 = 2131750620;
                        } else {
                            i4 = R.drawable.msg_discussion;
                            i5 = 2131750624;
                        }
                        K.l(i4, ki6.M0(i5, null), new om3(this, ni7Var3, z4), z9);
                        K.l(R.drawable.msg_share, hk4.M0((ni7Var2 == null && ni7Var2.e()) ? -1 : 0, ki6.M0(2131748564, null), true), new u03(this, zArr, ni7Var2, (byte) 4), z2);
                        K.m(R.drawable.msg_delete, new zg3(this, ni7Var, (byte) 8), ki6.M0(2131750710, null), !z8, true);
                        K.s = (short) 96;
                        K.i = (byte) 3;
                        K.d0(nm.M(-12.0f), nm.M(-4.0f));
                        K.c0();
                        zm3Var.P0 = K;
                        return true;
                    }
                }
                ni7Var = null;
                if (ni7Var != null) {
                }
                boolean[] zArr2 = {true};
                gj7 messagesController2 = zm3Var.getMessagesController();
                arrayList = new ArrayList(!z ? messagesController2.Y0(zm3Var.b3) : messagesController2.y);
                if (ni7Var == null) {
                }
                if (z) {
                }
                if (ni7Var3 == null) {
                }
                boolean z62 = false;
                while (i < arrayList.size()) {
                }
                g16 K2 = g16.K(zm3Var, yk4Var);
                pm3 pm3Var2 = new pm3((byte) 0);
                Paint paint2 = new Paint(1);
                pm3Var2.b = paint2;
                pm3Var2.c = new RectF();
                paint2.setColor(zm3Var.getThemedColor(aje.A8));
                K2.Z(pm3Var2);
                K2.l(R.drawable.tabs_reorder, ki6.M0(2131750628, null), new ed3(this, (byte) 14), zm3Var.getMessagesController().V0().size() <= 1);
                if (z) {
                }
                K2.b(R.drawable.msg_edit, ki6.M0(i2, str), new om3(this, z, ni7Var), false);
                if (ni7Var == null) {
                }
                if (z3) {
                }
                boolean z82 = z;
                K2.l(i3, M0, new eg7(this, arrayList, z3, (byte) 17), z7);
                K2.l(R.drawable.msg_markread, ki6.M0(2131748321, null), new zg3(this, arrayList, (byte) 7), z62);
                if (ni7Var3 == null) {
                }
                if (z4) {
                }
                K2.l(i4, ki6.M0(i5, null), new om3(this, ni7Var3, z4), z9);
                K2.l(R.drawable.msg_share, hk4.M0((ni7Var2 == null && ni7Var2.e()) ? -1 : 0, ki6.M0(2131748564, null), true), new u03(this, zArr2, ni7Var2, (byte) 4), z2);
                K2.m(R.drawable.msg_delete, new zg3(this, ni7Var, (byte) 8), ki6.M0(2131750710, null), !z82, true);
                K2.s = (short) 96;
                K2.i = (byte) 3;
                K2.d0(nm.M(-12.0f), nm.M(-4.0f));
                K2.c0();
                zm3Var.P0 = K2;
                return true;
            }
        }
        return false;
    }

    @Override // vk4
    public final boolean h() {
        g16 g16Var = this.b.P0;
        return g16Var != null && g16Var.G();
    }

    @Override // vk4
    public final void i(int i) {
        b((ni7) this.b.getMessagesController().V0().get(i));
    }

    @Override // vk4
    public final void j(int i, int i2) {
        int i3 = 0;
        while (true) {
            ym3[] ym3VarArr = this.b.i0;
            if (i3 >= ym3VarArr.length) {
                return;
            }
            ym3 ym3Var = ym3VarArr[i3];
            int i4 = ym3Var.h;
            if (i4 == i) {
                ym3Var.h = i2;
            } else if (i4 == i2) {
                ym3Var.h = i;
            }
            i3++;
        }
    }

    @Override // vk4
    public final int l(int i) {
        zm3 zm3Var = this.b;
        if (zm3Var.W0 == 3) {
            return 0;
        }
        if (i == zm3Var.D0.getDefaultTabId()) {
            return zm3Var.getMessagesStorage().O;
        }
        ArrayList V0 = zm3Var.getMessagesController().V0();
        if (i < 0 || i >= V0.size()) {
            return 0;
        }
        return ((ni7) zm3Var.getMessagesController().V0().get(i)).d;
    }

    @Override // vk4
    public final void r(wk4 wk4Var, boolean z) {
        int i;
        int i2;
        zm3 zm3Var = this.b;
        int i3 = zm3Var.i0[0].h;
        int i4 = wk4Var.a;
        if (i3 != i4) {
            if (wk4Var.f) {
                zm3Var.D0.n(i4);
                i2 = ((e) zm3Var).currentAccount;
                zm3Var.showDialog(new gb6(3, i2, null, this.a, zm3Var));
                return;
            }
            ArrayList V0 = zm3Var.getMessagesController().V0();
            if (wk4Var.e || ((i = wk4Var.a) >= 0 && i < V0.size())) {
                ym3 ym3Var = zm3Var.i0[1];
                ym3Var.h = wk4Var.a;
                ym3Var.setVisibility(0);
                zm3Var.i0[1].setTranslationX(r6[0].getMeasuredWidth());
                zm3Var.r5(false);
                zm3Var.v5(true);
                zm3Var.N5(wk4Var.a, true);
                zm3Var.n3 = z;
            }
        }
    }
}
