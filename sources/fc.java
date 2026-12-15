// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fc extends h75 implements nv7 {
    public final long S;
    public FrameLayout T;
    public gx4 U;
    public LinearLayout V;
    public xb W;
    public fd6 X;
    public boolean Z;
    public TL_payments.starRefProgram a0;
    public TL_payments.starRefProgram b0;
    public boolean e0;
    public zb f0;
    public final sb Y = new sb(this, 1);
    public String[] c0 = null;
    public final List d0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public fc(long j) {
        this.S = j;
        this.N = true;
        this.M = bm.M(60.0f);
    }

    public static String K0(int i) {
        float f = i / 10.0f;
        if (((int) f) != f) {
            return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
        }
        Locale locale = Locale.US;
        return ds1.q(i / 10, "%");
    }

    public final void D0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            fr5 parentLayout = getParentLayout();
            List fragmentStack = parentLayout.getFragmentStack();
            int size = fragmentStack.size() - 1;
            while (true) {
                if (size <= 0) {
                    size = -1;
                    eVar = null;
                    break;
                } else {
                    eVar = (e) fragmentStack.get(size);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).a() == this.S) {
                        break;
                    } else {
                        size--;
                    }
                }
            }
            if (eVar != null) {
                for (int size2 = fragmentStack.size() - 1; size2 > size; size2--) {
                    ((ActionBarLayout) parentLayout).b0((e) fragmentStack.get(size2), false);
                }
                finishFragment();
            } else {
                finishFragment();
                eVar = parentLayout.getBackgroundFragment();
            }
        }
        if (eVar != null) {
            if (z) {
                m41.b0(eVar).I(R.raw.linkbroken, hi6.M0(2131754324, null), bm.V2(hi6.M0(2131754325, null))).j();
            } else {
                m41.b0(eVar).I(R.raw.contact_check, hi6.M0(2131754310, null), hi6.M0(2131754311, null)).j();
            }
        }
    }

    public final void E0(ArrayList arrayList, rjc rjcVar) {
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) super.p0(getParentActivity());
        gic gicVar = new gic(-2);
        gicVar.c = wbVar;
        arrayList.add(gicVar);
        arrayList.add(dc.i(R.drawable.menu_feature_premium, hi6.M0(2131753138, null), hi6.M0(2131753139, null)));
        arrayList.add(dc.i(R.drawable.msg_channel, hi6.M0(2131753136, null), hi6.M0(2131753137, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_links2, hi6.M0(2131753134, null), hi6.M0(2131753135, null)));
        arrayList.add(gic.D(1, null));
        arrayList.add(gic.v(hi6.M0(2131754329, null)));
        int f = getMessagesController().n4.M2.f();
        int i = this.b0.commission_permille;
        int f2 = getMessagesController().n4.N2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        gic gicVar2 = new gic(15);
        gicVar2.A = i;
        gicVar2.D = rbVar;
        qwa qwaVar = new qwa();
        qwaVar.a = f;
        qwaVar.b = f2;
        qwaVar.e = new mpa(vbVar, (byte) 3);
        gicVar2.H = qwaVar;
        gicVar2.C = -1L;
        gicVar2.C = this.a0 == null ? -1 : r4.commission_permille;
        arrayList.add(gicVar2);
        arrayList.add(gic.E(hi6.M0(2131754328, null)));
        arrayList.add(gic.v(hi6.M0(2131754327, null)));
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.c0[i2] = hi6.M0(2131748919, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.c0[i2] = hi6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.c0[i2] = hi6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        gic gicVar3 = new gic(14);
        gicVar3.q = strArr2;
        gicVar3.A = indexOf;
        gicVar3.D = rbVar2;
        gicVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        gicVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                gicVar3.C = list.size() - 1;
            }
        }
        arrayList.add(gicVar3);
        arrayList.add(gic.E(hi6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(cyb.dk), hi6.M0(2131754322, null), hi6.M0(2131754323, null)));
        arrayList.add(gic.D(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            gic e = gic.e(4, hi6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(gic.D(5, null));
        }
        arrayList.add(gic.D(6, null));
        arrayList.add(gic.D(7, null));
    }

    public final TL_payments.starRefProgram F0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().n4.N2.f(), getMessagesController().n4.M2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void G0(de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                m41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        lj7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            Y1.starref_program = starrefprogram;
            getMessagesStorage().p2(Y1, false);
            rv7.f(this.currentAccount).k(rv7.G0, Long.valueOf(j), Y1);
        }
        D0(false);
    }

    public final void H0(Context context) {
        if (this.W.e0) {
            FrameLayout frameLayout = new FrameLayout(context);
            jtb jtbVar = new jtb(context, this.resourceProvider);
            sb sbVar = new sb(this, (byte) 2);
            jtbVar.g(hi6.M0(2131754329, null), K0(this.b0.commission_permille), null, null);
            String M0 = hi6.M0(2131754327, null);
            int i = this.b0.duration_months;
            jtbVar.g(M0, i <= 0 ? hi6.M0(2131748919, null) : (i < 12 || i % 12 != 0) ? hi6.G(i, "Months", new Object[0]) : hi6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(jtbVar, h3f.d(-1, -2.0f, rv7.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = hi6.M0(2131754332, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            deVar.U = hi6.M0(this.Z ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(hi6.M0(this.Z ? 2131754316 : 2131754302, null), new m0(sbVar, (byte) 7));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void I0(int i) {
        zb zbVar = this.f0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new cpb(this.S));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = cyb.A6;
            ezb.X(textView, i3, this.resourceProvider);
            textView.setText(bm.V2(hi6.M0(2131754307, null)));
            linearLayout.addView(textView, h3f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar = new ac(getParentActivity(), (byte) 0);
            acVar.setPadding(bm.M(15.0f), 0, 0, 0);
            acVar.setTextSize(1, 16.0f);
            ezb.X(acVar, i3, this.resourceProvider);
            acVar.setText(bm.V2(hi6.M0(2131754306, null)));
            linearLayout.addView(acVar, h3f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar2 = new ac(getParentActivity(), (byte) 0);
            acVar2.setPadding(bm.M(15.0f), 0, 0, 0);
            acVar2.setTextSize(1, 16.0f);
            ezb.X(acVar2, i3, this.resourceProvider);
            acVar2.setText(bm.V2(hi6.M0(2131754305, null)));
            linearLayout.addView(acVar2, h3f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar3 = new ac(getParentActivity(), (byte) 0);
            acVar3.setPadding(bm.M(15.0f), 0, 0, 0);
            acVar3.setTextSize(1, 16.0f);
            ezb.X(acVar3, i3, this.resourceProvider);
            acVar3.setText(bm.V2(hi6.M0(2131754304, null)));
            linearLayout.addView(acVar3, h3f.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.S = hi6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(hi6.M0(2131754308, null), new m0(this, (byte) 6));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void J0(de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                m41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        lj7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.b0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? rv7.W4 : 86400);
            Y1.starref_program = starrefprogram;
            getMessagesStorage().p2(Y1, false);
            rv7.f(this.currentAccount).k(rv7.G0, Long.valueOf(j), Y1);
        }
        D0(true);
    }

    public final void L0(boolean z) {
        this.W.i(hi6.M0((this.Z || this.b0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        sb sbVar = this.Y;
        bm.r(sbVar);
        sbVar.run();
        this.X.setText(bm.Q2(hi6.M0((this.Z || this.b0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new sb(this, (byte) 0), null));
        M0();
        zb zbVar = this.f0;
        if (zbVar != null) {
            zbVar.O(z);
        }
    }

    public final void M0() {
        TL_payments.starRefProgram starrefprogram;
        xb xbVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        xbVar.setEnabled(starrefprogram2.end_date == 0 && !((starrefprogram = this.a0) != null && starrefprogram.commission_permille == starrefprogram2.commission_permille && starrefprogram.duration_months == starrefprogram2.duration_months));
    }

    @Override // h75, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.H = false;
        this.F = bm.M(238.0f);
        ezb.h(cyb.c5, null, new wb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        gx4 gx4Var = new gx4(context, 1, 3);
        this.U = gx4Var;
        ww4 ww4Var = gx4Var.b;
        ww4Var.z = cyb.Ok;
        ww4Var.A = cyb.Pk;
        ww4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, h3f.d(rv7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        k0(hi6.M0(2131753130, null), hi6.M0(2131753131, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        ezb.h(cyb.X5, getResourceProvider(), this.V);
        View view = new View(context);
        ezb.h(cyb.X6, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(h3f.z(-1.0f), h3f.z(1.0f / bm.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, b);
        xbVar.setRoundRadius(24);
        this.W = xbVar;
        xbVar.i(hi6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, h3f.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        fd6 fd6Var = new fd6(context, this.resourceProvider);
        this.X = fd6Var;
        ezb.X(fd6Var, cyb.t6, getResourceProvider());
        ezb.G(this.X, cyb.Rc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, h3f.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        L0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, h3f.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, bm.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(cyb.X5);
    }

    @Override // h75
    public final ig9 l0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = zbVar;
        return zbVar;
    }

    @Override // h75
    public final z4b n0() {
        yb ybVar = new yb(getParentActivity(), (byte) 0);
        ybVar.c();
        return ybVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e0 = true;
        this.Z = true;
        this.b0 = F0();
        this.a0 = null;
        lj7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        byte b = 0;
        if (Y1 != null) {
            this.Z = false;
            TL_payments.starRefProgram starrefprogram = Y1.starref_program;
            this.b0 = starrefprogram;
            if (starrefprogram == null) {
                this.Z = true;
                this.b0 = F0();
                this.a0 = null;
            } else {
                TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                this.a0 = starrefprogram2;
                TL_payments.starRefProgram starrefprogram3 = this.b0;
                starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                starrefprogram2.duration_months = starrefprogram3.duration_months;
            }
        } else {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                getMessagesController().f3(X1, getClassGuid(), true, new rb(this, b));
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.e0 = false;
        bm.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override // h75, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, bm.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override // h75, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gx4 gx4Var = this.U;
        if (gx4Var != null) {
            gx4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // h75, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gx4 gx4Var = this.U;
        if (gx4Var != null) {
            gx4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override // h75
    public final View p0(Context context) {
        throw null;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
