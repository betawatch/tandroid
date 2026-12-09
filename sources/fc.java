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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fc extends p65 implements zu7 {
    public final long S;
    public FrameLayout T;
    public tw4 U;
    public LinearLayout V;
    public xb W;
    public ic6 X;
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

    public static String J0(int i) {
        float f = i / 10.0f;
        if (((int) f) != f) {
            return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
        }
        Locale locale = Locale.US;
        return nq1.p(i / 10, "%");
    }

    public final void C0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            jq5 parentLayout = getParentLayout();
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
                m41.b0(eVar).I(R.raw.linkbroken, kh6.M0(2131754324, null), bm.V2(kh6.M0(2131754325, null))).j();
            } else {
                m41.b0(eVar).I(R.raw.contact_check, kh6.M0(2131754310, null), kh6.M0(2131754311, null)).j();
            }
        }
    }

    public final void D0(ArrayList arrayList, bic bicVar) {
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) super.o0(getParentActivity());
        sgc sgcVar = new sgc(-2);
        sgcVar.c = wbVar;
        arrayList.add(sgcVar);
        arrayList.add(dc.i(R.drawable.menu_feature_premium, kh6.M0(2131753137, null), kh6.M0(2131753138, null)));
        arrayList.add(dc.i(R.drawable.msg_channel, kh6.M0(2131753135, null), kh6.M0(2131753136, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_links2, kh6.M0(2131753133, null), kh6.M0(2131753134, null)));
        arrayList.add(sgc.C(1, null));
        arrayList.add(sgc.v(kh6.M0(2131754329, null)));
        int f = getMessagesController().n4.O2.f();
        int i = this.b0.commission_permille;
        int f2 = getMessagesController().n4.P2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        sgc sgcVar2 = new sgc(15);
        sgcVar2.A = i;
        sgcVar2.D = rbVar;
        lva lvaVar = new lva();
        lvaVar.a = f;
        lvaVar.b = f2;
        lvaVar.e = new hoa(vbVar, (byte) 3);
        sgcVar2.H = lvaVar;
        sgcVar2.C = -1L;
        sgcVar2.C = this.a0 == null ? -1 : r4.commission_permille;
        arrayList.add(sgcVar2);
        arrayList.add(sgc.D(kh6.M0(2131754328, null)));
        arrayList.add(sgc.v(kh6.M0(2131754327, null)));
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.c0[i2] = kh6.M0(2131748936, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.c0[i2] = kh6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.c0[i2] = kh6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        sgc sgcVar3 = new sgc(14);
        sgcVar3.q = strArr2;
        sgcVar3.A = indexOf;
        sgcVar3.D = rbVar2;
        sgcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        sgcVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                sgcVar3.C = list.size() - 1;
            }
        }
        arrayList.add(sgcVar3);
        arrayList.add(sgc.D(kh6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(nwb.jk), kh6.M0(2131754322, null), kh6.M0(2131754323, null)));
        arrayList.add(sgc.C(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            sgc e = sgc.e(4, kh6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(sgc.C(5, null));
        }
        arrayList.add(sgc.C(6, null));
        arrayList.add(sgc.C(7, null));
    }

    public final TL_payments.starRefProgram E0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().n4.P2.f(), getMessagesController().n4.O2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void F0(de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                m41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        xi7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            Y1.starref_program = starrefprogram;
            getMessagesStorage().m2(Y1, false);
            dv7.f(this.currentAccount).k(dv7.G0, Long.valueOf(j), Y1);
        }
        C0(false);
    }

    public final void G0(Context context) {
        if (this.W.e0) {
            FrameLayout frameLayout = new FrameLayout(context);
            urb urbVar = new urb(context, this.resourceProvider);
            sb sbVar = new sb(this, (byte) 2);
            urbVar.g(kh6.M0(2131754329, null), J0(this.b0.commission_permille), null, null);
            String M0 = kh6.M0(2131754327, null);
            int i = this.b0.duration_months;
            urbVar.g(M0, i <= 0 ? kh6.M0(2131748936, null) : (i < 12 || i % 12 != 0) ? kh6.G(i, "Months", new Object[0]) : kh6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(urbVar, k1f.d(-1, -2.0f, dv7.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = kh6.M0(2131754332, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            deVar.U = kh6.M0(this.Z ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(kh6.M0(this.Z ? 2131754316 : 2131754302, null), new m0(sbVar, (byte) 7));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void H0(int i) {
        zb zbVar = this.f0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new onb(this.S));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = nwb.G6;
            lxb.X(textView, i3, this.resourceProvider);
            textView.setText(bm.V2(kh6.M0(2131754307, null)));
            linearLayout.addView(textView, k1f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar = new ac(getParentActivity(), (byte) 0);
            acVar.setPadding(bm.M(15.0f), 0, 0, 0);
            acVar.setTextSize(1, 16.0f);
            lxb.X(acVar, i3, this.resourceProvider);
            acVar.setText(bm.V2(kh6.M0(2131754306, null)));
            linearLayout.addView(acVar, k1f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar2 = new ac(getParentActivity(), (byte) 0);
            acVar2.setPadding(bm.M(15.0f), 0, 0, 0);
            acVar2.setTextSize(1, 16.0f);
            lxb.X(acVar2, i3, this.resourceProvider);
            acVar2.setText(bm.V2(kh6.M0(2131754305, null)));
            linearLayout.addView(acVar2, k1f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar3 = new ac(getParentActivity(), (byte) 0);
            acVar3.setPadding(bm.M(15.0f), 0, 0, 0);
            acVar3.setTextSize(1, 16.0f);
            lxb.X(acVar3, i3, this.resourceProvider);
            acVar3.setText(bm.V2(kh6.M0(2131754304, null)));
            linearLayout.addView(acVar3, k1f.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.S = kh6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(kh6.M0(2131754308, null), new m0(this, (byte) 6));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void I0(de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                m41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        xi7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.b0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? dv7.W4 : 86400);
            Y1.starref_program = starrefprogram;
            getMessagesStorage().m2(Y1, false);
            dv7.f(this.currentAccount).k(dv7.G0, Long.valueOf(j), Y1);
        }
        C0(true);
    }

    public final void K0(boolean z) {
        this.W.i(kh6.M0((this.Z || this.b0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        sb sbVar = this.Y;
        bm.r(sbVar);
        sbVar.run();
        this.X.setText(bm.Q2(kh6.M0((this.Z || this.b0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new sb(this, (byte) 0), null));
        L0();
        zb zbVar = this.f0;
        if (zbVar != null) {
            zbVar.O(z);
        }
    }

    public final void L0() {
        TL_payments.starRefProgram starrefprogram;
        xb xbVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        xbVar.setEnabled(starrefprogram2.end_date == 0 && !((starrefprogram = this.a0) != null && starrefprogram.commission_permille == starrefprogram2.commission_permille && starrefprogram.duration_months == starrefprogram2.duration_months));
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.H = false;
        this.F = bm.M(238.0f);
        lxb.h(nwb.i5, null, new wb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        tw4 tw4Var = new tw4(context, 1, 3);
        this.U = tw4Var;
        jw4 jw4Var = tw4Var.b;
        jw4Var.z = nwb.Uk;
        jw4Var.A = nwb.Vk;
        jw4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, k1f.d(dv7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        j0(kh6.M0(2131753129, null), kh6.M0(2131753130, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        lxb.h(nwb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        lxb.h(nwb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(k1f.z(-1.0f), k1f.z(1.0f / bm.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, b);
        xbVar.setRoundRadius(24);
        this.W = xbVar;
        xbVar.i(kh6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, k1f.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        ic6 ic6Var = new ic6(context, this.resourceProvider);
        this.X = ic6Var;
        lxb.X(ic6Var, nwb.z6, getResourceProvider());
        lxb.G(this.X, nwb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, k1f.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        K0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, k1f.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, bm.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.c.setItemAnimator(je3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(nwb.d6);
    }

    @Override // p65
    public final mf9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = zbVar;
        return zbVar;
    }

    @Override // p65
    public final o3b m0() {
        yb ybVar = new yb(getParentActivity(), (byte) 0);
        ybVar.c();
        return ybVar;
    }

    @Override // p65
    public final View o0(Context context) {
        throw null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e0 = true;
        this.Z = true;
        this.b0 = E0();
        this.a0 = null;
        xi7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        byte b = 0;
        if (Y1 != null) {
            this.Z = false;
            TL_payments.starRefProgram starrefprogram = Y1.starref_program;
            this.b0 = starrefprogram;
            if (starrefprogram == null) {
                this.Z = true;
                this.b0 = E0();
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

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, bm.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        tw4 tw4Var = this.U;
        if (tw4Var != null) {
            tw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        tw4 tw4Var = this.U;
        if (tw4Var != null) {
            tw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
