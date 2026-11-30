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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bc extends j25 implements ap7 {
    public final long S;
    public FrameLayout T;
    public fu4 U;
    public LinearLayout V;
    public tb W;
    public s76 X;
    public boolean Z;
    public TL_payments.starRefProgram a0;
    public TL_payments.starRefProgram b0;
    public boolean e0;
    public vb f0;
    public final ob Y = new ob(this, 1);
    public String[] c0 = null;
    public final List d0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public bc(long j) {
        this.S = j;
        this.N = true;
        this.M = gl.M(60.0f);
    }

    public static String I0(int i) {
        float f = i / 10.0f;
        if (((int) f) != f) {
            return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
        }
        Locale locale = Locale.US;
        return dp1.n(i / 10, "%");
    }

    public final void B0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            vl5 parentLayout = getParentLayout();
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
                    ((ActionBarLayout) parentLayout).c0((e) fragmentStack.get(size2), false);
                }
                finishFragment();
            } else {
                finishFragment();
                eVar = parentLayout.getBackgroundFragment();
            }
        }
        if (eVar != null) {
            if (z) {
                e31.b0(eVar).I(R.raw.linkbroken, sc6.M0(2131754324, null), gl.T2(sc6.M0(2131754325, null))).j();
            } else {
                e31.b0(eVar).I(R.raw.contact_check, sc6.M0(2131754310, null), sc6.M0(2131754311, null)).j();
            }
        }
    }

    public final void C0(ArrayList arrayList, ccc cccVar) {
        if (getParentActivity() == null) {
            return;
        }
        sb sbVar = (sb) super.m0(getParentActivity());
        tac tacVar = new tac(-2);
        tacVar.c = sbVar;
        arrayList.add(tacVar);
        arrayList.add(zb.i(R.drawable.menu_feature_premium, sc6.M0(2131753136, null), sc6.M0(2131753137, null)));
        arrayList.add(zb.i(R.drawable.msg_channel, sc6.M0(2131753134, null), sc6.M0(2131753135, null)));
        arrayList.add(zb.i(R.drawable.menu_feature_links2, sc6.M0(2131753132, null), sc6.M0(2131753133, null)));
        arrayList.add(tac.B(1, null));
        arrayList.add(tac.u(sc6.M0(2131754329, null)));
        int f = getMessagesController().l4.L2.f();
        int i = this.b0.commission_permille;
        int f2 = getMessagesController().l4.M2.f();
        rb rbVar = new rb((byte) 0);
        nb nbVar = new nb(this, (byte) 1);
        tac tacVar2 = new tac(15);
        tacVar2.A = i;
        tacVar2.D = nbVar;
        npa npaVar = new npa();
        npaVar.a = f;
        npaVar.b = f2;
        npaVar.e = new qia(rbVar, (byte) 3);
        tacVar2.H = npaVar;
        tacVar2.C = -1L;
        tacVar2.C = this.a0 == null ? -1 : r4.commission_permille;
        arrayList.add(tacVar2);
        arrayList.add(tac.C(sc6.M0(2131754328, null)));
        dp1.o(2131754327, null, arrayList);
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.c0[i2] = sc6.M0(2131748944, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.c0[i2] = sc6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.c0[i2] = sc6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        nb nbVar2 = new nb(this, (byte) 2);
        tac tacVar3 = new tac(14);
        tacVar3.q = strArr2;
        tacVar3.A = indexOf;
        tacVar3.D = nbVar2;
        tacVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        tacVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                tacVar3.C = list.size() - 1;
            }
        }
        arrayList.add(tacVar3);
        arrayList.add(tac.C(sc6.M0(2131754326, null)));
        arrayList.add(xb.i(2, getThemedColor(pqb.lk), sc6.M0(2131754322, null), sc6.M0(2131754323, null)));
        arrayList.add(tac.B(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            tac e = tac.e(4, sc6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(tac.B(5, null));
        }
        arrayList.add(tac.B(6, null));
        arrayList.add(tac.B(7, null));
    }

    public final TL_payments.starRefProgram D0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().l4.M2.f(), getMessagesController().l4.L2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void E0(hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        hdVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                e31.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        ce7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            Y1.starref_program = starrefprogram;
            getMessagesStorage().l2(Y1, false);
            ep7.f(this.currentAccount).k(ep7.E0, Long.valueOf(j), Y1);
        }
        B0(false);
    }

    public final void F0(Context context) {
        if (this.W.e0) {
            FrameLayout frameLayout = new FrameLayout(context);
            xlb xlbVar = new xlb(context, this.resourceProvider);
            ob obVar = new ob(this, (byte) 2);
            xlbVar.g(sc6.M0(2131754329, null), I0(this.b0.commission_permille), null, null);
            String M0 = sc6.M0(2131754327, null);
            int i = this.b0.duration_months;
            xlbVar.g(M0, i <= 0 ? sc6.M0(2131748944, null) : (i < 12 || i % 12 != 0) ? sc6.G(i, "Months", new Object[0]) : sc6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(xlbVar, que.d(-1, -2.0f, ep7.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = sc6.M0(2131754332, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M02;
            hdVar.U = sc6.M0(this.Z ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(sc6.M0(this.Z ? 2131754316 : 2131754302, null), new m0(obVar, (byte) 7));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void G0(int i) {
        vb vbVar = this.f0;
        if (vbVar != null) {
            int i2 = vbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new rhb(this.S));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = pqb.G6;
            nrb.X(textView, i3, this.resourceProvider);
            textView.setText(gl.T2(sc6.M0(2131754307, null)));
            linearLayout.addView(textView, que.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            wb wbVar = new wb(getParentActivity(), (byte) 0);
            wbVar.setPadding(gl.M(15.0f), 0, 0, 0);
            wbVar.setTextSize(1, 16.0f);
            nrb.X(wbVar, i3, this.resourceProvider);
            wbVar.setText(gl.T2(sc6.M0(2131754306, null)));
            linearLayout.addView(wbVar, que.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            wb wbVar2 = new wb(getParentActivity(), (byte) 0);
            wbVar2.setPadding(gl.M(15.0f), 0, 0, 0);
            wbVar2.setTextSize(1, 16.0f);
            nrb.X(wbVar2, i3, this.resourceProvider);
            wbVar2.setText(gl.T2(sc6.M0(2131754305, null)));
            linearLayout.addView(wbVar2, que.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            wb wbVar3 = new wb(getParentActivity(), (byte) 0);
            wbVar3.setPadding(gl.M(15.0f), 0, 0, 0);
            wbVar3.setTextSize(1, 16.0f);
            nrb.X(wbVar3, i3, this.resourceProvider);
            wbVar3.setText(gl.T2(sc6.M0(2131754304, null)));
            linearLayout.addView(wbVar3, que.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.S = sc6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(sc6.M0(2131754308, null), new m0(this, (byte) 6));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void H0(hd hdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        hdVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                e31.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        ce7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.b0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? ep7.W4 : 86400);
            Y1.starref_program = starrefprogram;
            getMessagesStorage().l2(Y1, false);
            ep7.f(this.currentAccount).k(ep7.E0, Long.valueOf(j), Y1);
        }
        B0(true);
    }

    public final void J0(boolean z) {
        this.W.i(sc6.M0((this.Z || this.b0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        ob obVar = this.Y;
        gl.r(obVar);
        obVar.run();
        this.X.setText(gl.O2(sc6.M0((this.Z || this.b0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new ob(this, (byte) 0), null));
        K0();
        vb vbVar = this.f0;
        if (vbVar != null) {
            vbVar.O(z);
        }
    }

    public final void K0() {
        TL_payments.starRefProgram starrefprogram;
        tb tbVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        tbVar.setEnabled(starrefprogram2.end_date == 0 && !((starrefprogram = this.a0) != null && starrefprogram.commission_permille == starrefprogram2.commission_permille && starrefprogram.duration_months == starrefprogram2.duration_months));
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.H = false;
        this.F = gl.M(238.0f);
        nrb.h(pqb.i5, null, new sb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        fu4 fu4Var = new fu4(context, 1, 3);
        this.U = fu4Var;
        vt4 vt4Var = fu4Var.b;
        vt4Var.z = pqb.Wk;
        vt4Var.A = pqb.Xk;
        vt4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, que.d(ep7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        h0(sc6.M0(2131753128, null), sc6.M0(2131753129, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        nrb.h(pqb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        nrb.h(pqb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(que.z(-1.0f), que.z(1.0f / gl.p)));
        tb tbVar = new tb(context, true, this.resourceProvider, b);
        tbVar.setRoundRadius(24);
        this.W = tbVar;
        tbVar.i(sc6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, que.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        s76 s76Var = new s76(context, this.resourceProvider);
        this.X = s76Var;
        nrb.X(s76Var, pqb.z6, getResourceProvider());
        nrb.G(this.X, pqb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, que.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        J0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, que.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, gl.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.c.setItemAnimator(ic3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(pqb.d6);
    }

    @Override // j25
    public final r99 i0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = vbVar;
        return vbVar;
    }

    @Override // j25
    public final sxa k0() {
        ub ubVar = new ub(getParentActivity(), (byte) 0);
        ubVar.c();
        return ubVar;
    }

    @Override // j25
    public final View m0(Context context) {
        throw null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e0 = true;
        this.Z = true;
        this.b0 = D0();
        this.a0 = null;
        ce7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        byte b = 0;
        if (Y1 != null) {
            this.Z = false;
            TL_payments.starRefProgram starrefprogram = Y1.starref_program;
            this.b0 = starrefprogram;
            if (starrefprogram == null) {
                this.Z = true;
                this.b0 = D0();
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
                getMessagesController().f3(X1, getClassGuid(), true, new nb(this, b));
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.e0 = false;
        gl.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, gl.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        fu4 fu4Var = this.U;
        if (fu4Var != null) {
            fu4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // j25, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        fu4 fu4Var = this.U;
        if (fu4Var != null) {
            fu4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
