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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ec extends p65 implements nu7 {
    public final long S;
    public FrameLayout T;
    public rw4 U;
    public LinearLayout V;
    public wb W;
    public hc6 X;
    public boolean Z;
    public TL_payments.starRefProgram a0;
    public TL_payments.starRefProgram b0;
    public boolean e0;
    public yb f0;
    public final rb Y = new rb(this, 1);
    public String[] c0 = null;
    public final List d0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public ec(long j) {
        this.S = j;
        this.N = true;
        this.M = am.M(60.0f);
    }

    public static String K0(int i) {
        float f = i / 10.0f;
        if (((int) f) != f) {
            return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
        }
        Locale locale = Locale.US;
        return kq1.p(i / 10, "%");
    }

    public final void D0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            iq5 parentLayout = getParentLayout();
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
                m41.b0(eVar).I(R.raw.linkbroken, jh6.M0(2131754324, null), am.V2(jh6.M0(2131754325, null))).j();
            } else {
                m41.b0(eVar).I(R.raw.contact_check, jh6.M0(2131754310, null), jh6.M0(2131754311, null)).j();
            }
        }
    }

    public final void E0(ArrayList arrayList, rhc rhcVar) {
        if (getParentActivity() == null) {
            return;
        }
        vb vbVar = (vb) super.p0(getParentActivity());
        ggc ggcVar = new ggc(-2);
        ggcVar.c = vbVar;
        arrayList.add(ggcVar);
        arrayList.add(cc.i(R.drawable.menu_feature_premium, jh6.M0(2131753138, null), jh6.M0(2131753139, null)));
        arrayList.add(cc.i(R.drawable.msg_channel, jh6.M0(2131753136, null), jh6.M0(2131753137, null)));
        arrayList.add(cc.i(R.drawable.menu_feature_links2, jh6.M0(2131753134, null), jh6.M0(2131753135, null)));
        arrayList.add(ggc.C(1, null));
        arrayList.add(ggc.v(jh6.M0(2131754329, null)));
        int f = getMessagesController().n4.N2.f();
        int i = this.b0.commission_permille;
        int f2 = getMessagesController().n4.O2.f();
        ub ubVar = new ub((byte) 0);
        qb qbVar = new qb(this, (byte) 1);
        ggc ggcVar2 = new ggc(15);
        ggcVar2.A = i;
        ggcVar2.D = qbVar;
        fva fvaVar = new fva();
        fvaVar.a = f;
        fvaVar.b = f2;
        fvaVar.e = new una(ubVar, (byte) 4);
        ggcVar2.H = fvaVar;
        ggcVar2.C = -1L;
        ggcVar2.C = this.a0 == null ? -1 : r4.commission_permille;
        arrayList.add(ggcVar2);
        arrayList.add(ggc.D(jh6.M0(2131754328, null)));
        arrayList.add(ggc.v(jh6.M0(2131754327, null)));
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.c0[i2] = jh6.M0(2131748928, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.c0[i2] = jh6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.c0[i2] = jh6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        qb qbVar2 = new qb(this, (byte) 2);
        ggc ggcVar3 = new ggc(14);
        ggcVar3.q = strArr2;
        ggcVar3.A = indexOf;
        ggcVar3.D = qbVar2;
        ggcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        ggcVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                ggcVar3.C = list.size() - 1;
            }
        }
        arrayList.add(ggcVar3);
        arrayList.add(ggc.D(jh6.M0(2131754326, null)));
        arrayList.add(ac.i(2, getThemedColor(jwb.jk), jh6.M0(2131754322, null), jh6.M0(2131754323, null)));
        arrayList.add(ggc.C(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            ggc e = ggc.e(4, jh6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(ggc.C(5, null));
        }
        arrayList.add(ggc.C(6, null));
        arrayList.add(ggc.C(7, null));
    }

    public final TL_payments.starRefProgram F0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().n4.O2.f(), getMessagesController().n4.N2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void G0(ce ceVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        ceVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                m41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        li7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            Y1.starref_program = starrefprogram;
            getMessagesStorage().m2(Y1, false);
            ru7.f(this.currentAccount).k(ru7.G0, Long.valueOf(j), Y1);
        }
        D0(false);
    }

    public final void H0(Context context) {
        if (this.W.e0) {
            FrameLayout frameLayout = new FrameLayout(context);
            qrb qrbVar = new qrb(context, this.resourceProvider);
            rb rbVar = new rb(this, (byte) 2);
            qrbVar.g(jh6.M0(2131754329, null), K0(this.b0.commission_permille), null, null);
            String M0 = jh6.M0(2131754327, null);
            int i = this.b0.duration_months;
            qrbVar.g(M0, i <= 0 ? jh6.M0(2131748928, null) : (i < 12 || i % 12 != 0) ? jh6.G(i, "Months", new Object[0]) : jh6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(qrbVar, b1f.d(-1, -2.0f, ru7.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = jh6.M0(2131754332, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M02;
            ceVar.U = jh6.M0(this.Z ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(jh6.M0(this.Z ? 2131754316 : 2131754302, null), new m0(rbVar, (byte) 7));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void I0(int i) {
        yb ybVar = this.f0;
        if (ybVar != null) {
            int i2 = ybVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new knb(this.S));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = jwb.G6;
            hxb.X(textView, i3, this.resourceProvider);
            textView.setText(am.V2(jh6.M0(2131754307, null)));
            linearLayout.addView(textView, b1f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            zb zbVar = new zb(getParentActivity(), (byte) 0);
            zbVar.setPadding(am.M(15.0f), 0, 0, 0);
            zbVar.setTextSize(1, 16.0f);
            hxb.X(zbVar, i3, this.resourceProvider);
            zbVar.setText(am.V2(jh6.M0(2131754306, null)));
            linearLayout.addView(zbVar, b1f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            zb zbVar2 = new zb(getParentActivity(), (byte) 0);
            zbVar2.setPadding(am.M(15.0f), 0, 0, 0);
            zbVar2.setTextSize(1, 16.0f);
            hxb.X(zbVar2, i3, this.resourceProvider);
            zbVar2.setText(am.V2(jh6.M0(2131754305, null)));
            linearLayout.addView(zbVar2, b1f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            zb zbVar3 = new zb(getParentActivity(), (byte) 0);
            zbVar3.setPadding(am.M(15.0f), 0, 0, 0);
            zbVar3.setTextSize(1, 16.0f);
            hxb.X(zbVar3, i3, this.resourceProvider);
            zbVar3.setText(am.V2(jh6.M0(2131754304, null)));
            linearLayout.addView(zbVar3, b1f.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.S = jh6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(jh6.M0(2131754308, null), new m0(this, (byte) 6));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void J0(ce ceVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        ceVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                m41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        li7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.b0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? ru7.W4 : 86400);
            Y1.starref_program = starrefprogram;
            getMessagesStorage().m2(Y1, false);
            ru7.f(this.currentAccount).k(ru7.G0, Long.valueOf(j), Y1);
        }
        D0(true);
    }

    public final void L0(boolean z) {
        this.W.i(jh6.M0((this.Z || this.b0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        rb rbVar = this.Y;
        am.r(rbVar);
        rbVar.run();
        this.X.setText(am.Q2(jh6.M0((this.Z || this.b0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new rb(this, (byte) 0), null));
        M0();
        yb ybVar = this.f0;
        if (ybVar != null) {
            ybVar.O(z);
        }
    }

    public final void M0() {
        TL_payments.starRefProgram starrefprogram;
        wb wbVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        wbVar.setEnabled(starrefprogram2.end_date == 0 && !((starrefprogram = this.a0) != null && starrefprogram.commission_permille == starrefprogram2.commission_permille && starrefprogram.duration_months == starrefprogram2.duration_months));
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.H = false;
        this.F = am.M(238.0f);
        hxb.h(jwb.i5, null, new vb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        rw4 rw4Var = new rw4(context, 1, 3);
        this.U = rw4Var;
        hw4 hw4Var = rw4Var.b;
        hw4Var.z = jwb.Uk;
        hw4Var.A = jwb.Vk;
        hw4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, b1f.d(ru7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        k0(jh6.M0(2131753130, null), jh6.M0(2131753131, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        hxb.h(jwb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        hxb.h(jwb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(b1f.z(-1.0f), b1f.z(1.0f / am.p)));
        wb wbVar = new wb(context, true, this.resourceProvider, b);
        wbVar.setRoundRadius(24);
        this.W = wbVar;
        wbVar.i(jh6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, b1f.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        hc6 hc6Var = new hc6(context, this.resourceProvider);
        this.X = hc6Var;
        hxb.X(hc6Var, jwb.z6, getResourceProvider());
        hxb.G(this.X, jwb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, b1f.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        L0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, b1f.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, am.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.c.setItemAnimator(he3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(jwb.d6);
    }

    @Override // p65
    public final df9 l0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = ybVar;
        return ybVar;
    }

    @Override // p65
    public final k3b n0() {
        xb xbVar = new xb(getParentActivity(), (byte) 0);
        xbVar.c();
        return xbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e0 = true;
        this.Z = true;
        this.b0 = F0();
        this.a0 = null;
        li7 messagesController = getMessagesController();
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
                getMessagesController().f3(X1, getClassGuid(), true, new qb(this, b));
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.e0 = false;
        am.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, am.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        rw4 rw4Var = this.U;
        if (rw4Var != null) {
            rw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        rw4 rw4Var = this.U;
        if (rw4Var != null) {
            rw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override // p65
    public final View p0(Context context) {
        throw null;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
