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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cc extends e35 implements hq7 {
    public final long S;
    public FrameLayout T;
    public ku4 U;
    public LinearLayout V;
    public ub W;
    public v86 X;
    public boolean Z;
    public TL_payments.starRefProgram a0;
    public TL_payments.starRefProgram b0;
    public boolean e0;
    public wb f0;
    public final pb Y = new pb(this, 1);
    public String[] c0 = null;
    public final List d0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public cc(long j) {
        this.S = j;
        this.N = true;
        this.M = hl.M(60.0f);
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
            zm5 parentLayout = getParentLayout();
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
                e31.b0(eVar).I(R.raw.linkbroken, xd6.M0(2131754324, null), hl.T2(xd6.M0(2131754325, null))).j();
            } else {
                e31.b0(eVar).I(R.raw.contact_check, xd6.M0(2131754310, null), xd6.M0(2131754311, null)).j();
            }
        }
    }

    public final void C0(ArrayList arrayList, jdc jdcVar) {
        if (getParentActivity() == null) {
            return;
        }
        tb tbVar = (tb) super.n0(getParentActivity());
        acc accVar = new acc(-2);
        accVar.c = tbVar;
        arrayList.add(accVar);
        arrayList.add(ac.i(R.drawable.menu_feature_premium, xd6.M0(2131753136, null), xd6.M0(2131753137, null)));
        arrayList.add(ac.i(R.drawable.msg_channel, xd6.M0(2131753134, null), xd6.M0(2131753135, null)));
        arrayList.add(ac.i(R.drawable.menu_feature_links2, xd6.M0(2131753132, null), xd6.M0(2131753133, null)));
        arrayList.add(acc.B(1, null));
        arrayList.add(acc.u(xd6.M0(2131754329, null)));
        int f = getMessagesController().l4.M2.f();
        int i = this.b0.commission_permille;
        int f2 = getMessagesController().l4.N2.f();
        sb sbVar = new sb((byte) 0);
        ob obVar = new ob(this, (byte) 1);
        acc accVar2 = new acc(15);
        accVar2.A = i;
        accVar2.D = obVar;
        vqa vqaVar = new vqa();
        vqaVar.a = f;
        vqaVar.b = f2;
        byte b = 2;
        vqaVar.e = new bna(sbVar, b);
        accVar2.H = vqaVar;
        accVar2.C = -1L;
        accVar2.C = this.a0 == null ? -1 : r4.commission_permille;
        arrayList.add(accVar2);
        arrayList.add(acc.C(xd6.M0(2131754328, null)));
        dp1.o(2131754327, null, arrayList);
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.c0[i2] = xd6.M0(2131748944, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.c0[i2] = xd6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.c0[i2] = xd6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        ob obVar2 = new ob(this, b);
        acc accVar3 = new acc(14);
        accVar3.q = strArr2;
        accVar3.A = indexOf;
        accVar3.D = obVar2;
        accVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        accVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                accVar3.C = list.size() - 1;
            }
        }
        arrayList.add(accVar3);
        arrayList.add(acc.C(xd6.M0(2131754326, null)));
        arrayList.add(yb.i(2, getThemedColor(xrb.lk), xd6.M0(2131754322, null), xd6.M0(2131754323, null)));
        arrayList.add(acc.B(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            acc e = acc.e(4, xd6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(acc.B(5, null));
        }
        arrayList.add(acc.B(6, null));
        arrayList.add(acc.B(7, null));
    }

    public final TL_payments.starRefProgram D0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().l4.N2.f(), getMessagesController().l4.M2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void E0(id idVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        idVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                e31.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        ef7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            Y1.starref_program = starrefprogram;
            getMessagesStorage().l2(Y1, false);
            lq7.f(this.currentAccount).k(lq7.E0, Long.valueOf(j), Y1);
        }
        B0(false);
    }

    public final void F0(Context context) {
        if (this.W.e0) {
            FrameLayout frameLayout = new FrameLayout(context);
            fnb fnbVar = new fnb(context, this.resourceProvider);
            pb pbVar = new pb(this, (byte) 2);
            fnbVar.g(xd6.M0(2131754329, null), I0(this.b0.commission_permille), null, null);
            String M0 = xd6.M0(2131754327, null);
            int i = this.b0.duration_months;
            fnbVar.g(M0, i <= 0 ? xd6.M0(2131748944, null) : (i < 12 || i % 12 != 0) ? xd6.G(i, "Months", new Object[0]) : xd6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(fnbVar, rwe.d(-1, -2.0f, lq7.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = xd6.M0(2131754332, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M02;
            idVar.U = xd6.M0(this.Z ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(xd6.M0(this.Z ? 2131754316 : 2131754302, null), new m0(pbVar, (byte) 7));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void G0(int i) {
        wb wbVar = this.f0;
        if (wbVar != null) {
            int i2 = wbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new yib(this.S));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = xrb.G6;
            vsb.X(textView, i3, this.resourceProvider);
            textView.setText(hl.T2(xd6.M0(2131754307, null)));
            linearLayout.addView(textView, rwe.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            xb xbVar = new xb(getParentActivity(), (byte) 0);
            xbVar.setPadding(hl.M(15.0f), 0, 0, 0);
            xbVar.setTextSize(1, 16.0f);
            vsb.X(xbVar, i3, this.resourceProvider);
            xbVar.setText(hl.T2(xd6.M0(2131754306, null)));
            linearLayout.addView(xbVar, rwe.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            xb xbVar2 = new xb(getParentActivity(), (byte) 0);
            xbVar2.setPadding(hl.M(15.0f), 0, 0, 0);
            xbVar2.setTextSize(1, 16.0f);
            vsb.X(xbVar2, i3, this.resourceProvider);
            xbVar2.setText(hl.T2(xd6.M0(2131754305, null)));
            linearLayout.addView(xbVar2, rwe.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            xb xbVar3 = new xb(getParentActivity(), (byte) 0);
            xbVar3.setPadding(hl.M(15.0f), 0, 0, 0);
            xbVar3.setTextSize(1, 16.0f);
            vsb.X(xbVar3, i3, this.resourceProvider);
            xbVar3.setText(hl.T2(xd6.M0(2131754304, null)));
            linearLayout.addView(xbVar3, rwe.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.S = xd6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(xd6.M0(2131754308, null), new m0(this, (byte) 6));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void H0(id idVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        idVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                e31.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        ef7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.b0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? lq7.W4 : 86400);
            Y1.starref_program = starrefprogram;
            getMessagesStorage().l2(Y1, false);
            lq7.f(this.currentAccount).k(lq7.E0, Long.valueOf(j), Y1);
        }
        B0(true);
    }

    public final void J0(boolean z) {
        this.W.i(xd6.M0((this.Z || this.b0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        pb pbVar = this.Y;
        hl.r(pbVar);
        pbVar.run();
        this.X.setText(hl.O2(xd6.M0((this.Z || this.b0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new pb(this, (byte) 0), null));
        K0();
        wb wbVar = this.f0;
        if (wbVar != null) {
            wbVar.O(z);
        }
    }

    public final void K0() {
        TL_payments.starRefProgram starrefprogram;
        ub ubVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        ubVar.setEnabled(starrefprogram2.end_date == 0 && !((starrefprogram = this.a0) != null && starrefprogram.commission_permille == starrefprogram2.commission_permille && starrefprogram.duration_months == starrefprogram2.duration_months));
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.H = false;
        this.F = hl.M(238.0f);
        vsb.h(xrb.i5, null, new tb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        ku4 ku4Var = new ku4(context, 1, 3);
        this.U = ku4Var;
        au4 au4Var = ku4Var.b;
        au4Var.z = xrb.Wk;
        au4Var.A = xrb.Xk;
        au4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, rwe.d(lq7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        i0(xd6.M0(2131753128, null), xd6.M0(2131753129, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        vsb.h(xrb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        vsb.h(xrb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(rwe.z(-1.0f), rwe.z(1.0f / hl.p)));
        ub ubVar = new ub(context, true, this.resourceProvider, b);
        ubVar.setRoundRadius(24);
        this.W = ubVar;
        ubVar.i(xd6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, rwe.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        v86 v86Var = new v86(context, this.resourceProvider);
        this.X = v86Var;
        vsb.X(v86Var, xrb.z6, getResourceProvider());
        vsb.G(this.X, xrb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, rwe.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        J0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, rwe.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, hl.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.c.setItemAnimator(lc3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(xrb.d6);
    }

    @Override // e35
    public final xa9 j0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = wbVar;
        return wbVar;
    }

    @Override // e35
    public final zya l0() {
        vb vbVar = new vb(getParentActivity(), (byte) 0);
        vbVar.c();
        return vbVar;
    }

    @Override // e35
    public final View n0(Context context) {
        throw null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e0 = true;
        this.Z = true;
        this.b0 = D0();
        this.a0 = null;
        ef7 messagesController = getMessagesController();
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
                getMessagesController().f3(X1, getClassGuid(), true, new ob(this, b));
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.e0 = false;
        hl.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, hl.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ku4 ku4Var = this.U;
        if (ku4Var != null) {
            ku4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
