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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ec extends l55 implements ut7 {
    public final long S;
    public FrameLayout T;
    public ow4 U;
    public LinearLayout V;
    public wb W;
    public db6 X;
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
        this.M = ul.M(60.0f);
    }

    public static String J0(int i) {
        float f = i / 10.0f;
        if (((int) f) != f) {
            return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
        }
        Locale locale = Locale.US;
        return iq1.p(i / 10, "%");
    }

    public final void C0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            fp5 parentLayout = getParentLayout();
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
                h41.b0(eVar).I(R.raw.linkbroken, fg6.M0(2131754324, null), ul.U2(fg6.M0(2131754325, null))).j();
            } else {
                h41.b0(eVar).I(R.raw.contact_check, fg6.M0(2131754310, null), fg6.M0(2131754311, null)).j();
            }
        }
    }

    public final void D0(ArrayList arrayList, hhc hhcVar) {
        if (getParentActivity() == null) {
            return;
        }
        vb vbVar = (vb) super.o0(getParentActivity());
        yfc yfcVar = new yfc(-2);
        yfcVar.c = vbVar;
        arrayList.add(yfcVar);
        arrayList.add(cc.i(R.drawable.menu_feature_premium, fg6.M0(2131753137, null), fg6.M0(2131753138, null)));
        arrayList.add(cc.i(R.drawable.msg_channel, fg6.M0(2131753135, null), fg6.M0(2131753136, null)));
        arrayList.add(cc.i(R.drawable.menu_feature_links2, fg6.M0(2131753133, null), fg6.M0(2131753134, null)));
        arrayList.add(yfc.C(1, null));
        arrayList.add(yfc.v(fg6.M0(2131754329, null)));
        int f = getMessagesController().n4.O2.f();
        int i = this.b0.commission_permille;
        int f2 = getMessagesController().n4.P2.f();
        ub ubVar = new ub((byte) 0);
        qb qbVar = new qb(this, (byte) 1);
        yfc yfcVar2 = new yfc(15);
        yfcVar2.A = i;
        yfcVar2.D = qbVar;
        oua ouaVar = new oua();
        ouaVar.a = f;
        ouaVar.b = f2;
        byte b = 2;
        ouaVar.e = new rqa(ubVar, b);
        yfcVar2.H = ouaVar;
        yfcVar2.C = -1L;
        yfcVar2.C = this.a0 == null ? -1 : r4.commission_permille;
        arrayList.add(yfcVar2);
        arrayList.add(yfc.D(fg6.M0(2131754328, null)));
        arrayList.add(yfc.v(fg6.M0(2131754327, null)));
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.c0[i2] = fg6.M0(2131748945, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.c0[i2] = fg6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.c0[i2] = fg6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        qb qbVar2 = new qb(this, b);
        yfc yfcVar3 = new yfc(14);
        yfcVar3.q = strArr2;
        yfcVar3.A = indexOf;
        yfcVar3.D = qbVar2;
        yfcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        yfcVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                yfcVar3.C = list.size() - 1;
            }
        }
        arrayList.add(yfcVar3);
        arrayList.add(yfc.D(fg6.M0(2131754326, null)));
        arrayList.add(ac.i(2, getThemedColor(svb.jk), fg6.M0(2131754322, null), fg6.M0(2131754323, null)));
        arrayList.add(yfc.C(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            yfc e = yfc.e(4, fg6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(yfc.C(5, null));
        }
        arrayList.add(yfc.C(6, null));
        arrayList.add(yfc.C(7, null));
    }

    public final TL_payments.starRefProgram E0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().n4.P2.f(), getMessagesController().n4.O2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void F0(wd wdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        wdVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                h41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        qh7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            Y1.starref_program = starrefprogram;
            getMessagesStorage().m2(Y1, false);
            yt7.f(this.currentAccount).k(yt7.G0, Long.valueOf(j), Y1);
        }
        C0(false);
    }

    public final void G0(Context context) {
        if (this.W.e0) {
            FrameLayout frameLayout = new FrameLayout(context);
            zqb zqbVar = new zqb(context, this.resourceProvider);
            rb rbVar = new rb(this, (byte) 2);
            zqbVar.g(fg6.M0(2131754329, null), J0(this.b0.commission_permille), null, null);
            String M0 = fg6.M0(2131754327, null);
            int i = this.b0.duration_months;
            zqbVar.g(M0, i <= 0 ? fg6.M0(2131748945, null) : (i < 12 || i % 12 != 0) ? fg6.G(i, "Months", new Object[0]) : fg6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(zqbVar, n0f.d(-1, -2.0f, yt7.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = fg6.M0(2131754332, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M02;
            wdVar.U = fg6.M0(this.Z ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(fg6.M0(this.Z ? 2131754316 : 2131754302, null), new m0(rbVar, (byte) 7));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void H0(int i) {
        yb ybVar = this.f0;
        if (ybVar != null) {
            int i2 = ybVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new smb(this.S));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = svb.G6;
            qwb.X(textView, i3, this.resourceProvider);
            textView.setText(ul.U2(fg6.M0(2131754307, null)));
            linearLayout.addView(textView, n0f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            zb zbVar = new zb(getParentActivity(), (byte) 0);
            zbVar.setPadding(ul.M(15.0f), 0, 0, 0);
            zbVar.setTextSize(1, 16.0f);
            qwb.X(zbVar, i3, this.resourceProvider);
            zbVar.setText(ul.U2(fg6.M0(2131754306, null)));
            linearLayout.addView(zbVar, n0f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            zb zbVar2 = new zb(getParentActivity(), (byte) 0);
            zbVar2.setPadding(ul.M(15.0f), 0, 0, 0);
            zbVar2.setTextSize(1, 16.0f);
            qwb.X(zbVar2, i3, this.resourceProvider);
            zbVar2.setText(ul.U2(fg6.M0(2131754305, null)));
            linearLayout.addView(zbVar2, n0f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            zb zbVar3 = new zb(getParentActivity(), (byte) 0);
            zbVar3.setPadding(ul.M(15.0f), 0, 0, 0);
            zbVar3.setTextSize(1, 16.0f);
            qwb.X(zbVar3, i3, this.resourceProvider);
            zbVar3.setText(ul.U2(fg6.M0(2131754304, null)));
            linearLayout.addView(zbVar3, n0f.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.S = fg6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(fg6.M0(2131754308, null), new m0(this, (byte) 6));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void I0(wd wdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        wdVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                h41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        qh7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.b0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? yt7.W4 : 86400);
            Y1.starref_program = starrefprogram;
            getMessagesStorage().m2(Y1, false);
            yt7.f(this.currentAccount).k(yt7.G0, Long.valueOf(j), Y1);
        }
        C0(true);
    }

    public final void K0(boolean z) {
        this.W.i(fg6.M0((this.Z || this.b0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        rb rbVar = this.Y;
        ul.r(rbVar);
        rbVar.run();
        this.X.setText(ul.P2(fg6.M0((this.Z || this.b0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new rb(this, (byte) 0), null));
        L0();
        yb ybVar = this.f0;
        if (ybVar != null) {
            ybVar.O(z);
        }
    }

    public final void L0() {
        TL_payments.starRefProgram starrefprogram;
        wb wbVar = this.W;
        TL_payments.starRefProgram starrefprogram2 = this.b0;
        wbVar.setEnabled(starrefprogram2.end_date == 0 && !((starrefprogram = this.a0) != null && starrefprogram.commission_permille == starrefprogram2.commission_permille && starrefprogram.duration_months == starrefprogram2.duration_months));
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.H = false;
        this.F = ul.M(238.0f);
        qwb.h(svb.i5, null, new vb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        ow4 ow4Var = new ow4(context, 1, 3);
        this.U = ow4Var;
        ew4 ew4Var = ow4Var.b;
        ew4Var.z = svb.Uk;
        ew4Var.A = svb.Vk;
        ew4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, n0f.d(yt7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        j0(fg6.M0(2131753129, null), fg6.M0(2131753130, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        qwb.h(svb.d6, getResourceProvider(), this.V);
        View view = new View(context);
        qwb.h(svb.d7, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(n0f.z(-1.0f), n0f.z(1.0f / ul.p)));
        wb wbVar = new wb(context, true, this.resourceProvider, b);
        wbVar.setRoundRadius(24);
        this.W = wbVar;
        wbVar.i(fg6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, n0f.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        db6 db6Var = new db6(context, this.resourceProvider);
        this.X = db6Var;
        qwb.X(db6Var, svb.z6, getResourceProvider());
        qwb.G(this.X, svb.Xc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, n0f.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        K0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, n0f.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, ul.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.c.setItemAnimator(ee3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(svb.d6);
    }

    @Override // l55
    public final ie9 k0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = ybVar;
        return ybVar;
    }

    @Override // l55
    public final t2b m0() {
        xb xbVar = new xb(getParentActivity(), (byte) 0);
        xbVar.c();
        return xbVar;
    }

    @Override // l55
    public final View o0(Context context) {
        throw null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.e0 = true;
        this.Z = true;
        this.b0 = E0();
        this.a0 = null;
        qh7 messagesController = getMessagesController();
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
                getMessagesController().f3(X1, getClassGuid(), true, new qb(this, b));
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.e0 = false;
        ul.r(this.Y);
        super.onFragmentDestroy();
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, ul.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ow4 ow4Var = this.U;
        if (ow4Var != null) {
            ow4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // l55, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ow4 ow4Var = this.U;
        if (ow4Var != null) {
            ow4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
