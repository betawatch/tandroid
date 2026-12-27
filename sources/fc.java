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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fc extends bd5 implements a38 {
    public final long V;
    public FrameLayout W;
    public k25 X;
    public LinearLayout Y;
    public xb Z;
    public pj6 a0;
    public boolean c0;
    public TL_payments.starRefProgram d0;
    public TL_payments.starRefProgram e0;
    public boolean h0;
    public zb i0;
    public final sb b0 = new sb(this, 1);
    public String[] f0 = null;
    public final List g0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public fc(long j) {
        this.V = j;
        this.Q = true;
        this.P = an.M(60.0f);
    }

    public static String R0(int i) {
        float f = i / 10.0f;
        if (((int) f) != f) {
            return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
        }
        Locale locale = Locale.US;
        return xr1.o(i / 10, "%");
    }

    public final void K0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            yw5 parentLayout = getParentLayout();
            List fragmentStack = parentLayout.getFragmentStack();
            int size = fragmentStack.size() - 1;
            while (true) {
                if (size <= 0) {
                    size = -1;
                    eVar = null;
                    break;
                } else {
                    eVar = (e) fragmentStack.get(size);
                    if ((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).a() == this.V) {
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
                x51.b0(eVar).I(R.raw.linkbroken, qo6.M0(2131754324, null), an.X2(qo6.M0(2131754325, null))).j();
            } else {
                x51.b0(eVar).I(R.raw.contact_check, qo6.M0(2131754310, null), qo6.M0(2131754311, null)).j();
            }
        }
    }

    public final void L0(ArrayList arrayList, wde wdeVar) {
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) super.w0(getParentActivity());
        lce lceVar = new lce(-2);
        lceVar.c = wbVar;
        arrayList.add(lceVar);
        arrayList.add(dc.i(R.drawable.menu_feature_premium, qo6.M0(2131753106, null), qo6.M0(2131753107, null)));
        arrayList.add(dc.i(R.drawable.msg_channel, qo6.M0(2131753104, null), qo6.M0(2131753105, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_links2, qo6.M0(2131753102, null), qo6.M0(2131753103, null)));
        arrayList.add(lce.D(1, null));
        arrayList.add(lce.v(qo6.M0(2131754329, null)));
        int f = getMessagesController().r4.U2.f();
        int i = this.e0.commission_permille;
        int f2 = getMessagesController().r4.V2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        lce lceVar2 = new lce(15);
        lceVar2.A = i;
        lceVar2.D = rbVar;
        f6b f6bVar = new f6b();
        f6bVar.a = f;
        f6bVar.b = f2;
        f6bVar.e = new qha(vbVar, (byte) 10);
        lceVar2.H = f6bVar;
        lceVar2.C = -1L;
        lceVar2.C = this.d0 == null ? -1 : r3.commission_permille;
        arrayList.add(lceVar2);
        arrayList.add(lce.E(qo6.M0(2131754328, null)));
        arrayList.add(lce.v(qo6.M0(2131754327, null)));
        String[] strArr = this.f0;
        List list = this.g0;
        if (strArr == null) {
            this.f0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.f0[i2] = qo6.M0(2131748840, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.f0[i2] = qo6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.f0[i2] = qo6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.f0;
        int indexOf = list.indexOf(Integer.valueOf(this.e0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        lce lceVar3 = new lce(14);
        lceVar3.q = strArr2;
        lceVar3.A = indexOf;
        lceVar3.D = rbVar2;
        lceVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.d0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.d0.duration_months) {
                        lceVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                lceVar3.C = list.size() - 1;
            }
        }
        arrayList.add(lceVar3);
        arrayList.add(lce.E(qo6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(ord.dk), qo6.M0(2131754322, null), qo6.M0(2131754323, null)));
        arrayList.add(lce.D(3, null));
        if (!this.c0 && this.e0.end_date == 0) {
            lce e = lce.e(4, qo6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(lce.D(5, null));
        }
        arrayList.add(lce.D(6, null));
        arrayList.add(lce.D(7, null));
    }

    public final TL_payments.starRefProgram M0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().r4.V2.f(), getMessagesController().r4.U2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void N0(df dfVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        dfVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                x51.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        kq7 messagesController = getMessagesController();
        long j = this.V;
        TLRPC.UserFull c2 = messagesController.c2(j);
        if (c2 != null) {
            c2.starref_program = starrefprogram;
            getMessagesStorage().q2(c2, false);
            e38.f(this.currentAccount).k(e38.G0, Long.valueOf(j), c2);
        }
        K0(false);
    }

    public final void O0(Context context) {
        if (this.Z.h0) {
            FrameLayout frameLayout = new FrameLayout(context);
            wmd wmdVar = new wmd(context, this.resourceProvider);
            sb sbVar = new sb(this, (byte) 2);
            wmdVar.g(qo6.M0(2131754329, null), R0(this.e0.commission_permille), null, null);
            String M0 = qo6.M0(2131754327, null);
            int i = this.e0.duration_months;
            wmdVar.g(M0, i <= 0 ? qo6.M0(2131748840, null) : (i < 12 || i % 12 != 0) ? qo6.G(i, "Months", new Object[0]) : qo6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(wmdVar, tzg.d(-1, -2.0f, e38.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = qo6.M0(2131754332, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M02;
            dfVar.X = qo6.M0(this.c0 ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(qo6.M0(this.c0 ? 2131754316 : 2131754302, null), new l0(sbVar, (byte) 7));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void P0(int i) {
        zb zbVar = this.i0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new dzb(this.V));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = ord.A6;
            qsd.X(textView, i3, this.resourceProvider);
            textView.setText(an.X2(qo6.M0(2131754307, null)));
            linearLayout.addView(textView, tzg.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar = new ac(getParentActivity(), (byte) 0);
            acVar.setPadding(an.M(15.0f), 0, 0, 0);
            acVar.setTextSize(1, 16.0f);
            qsd.X(acVar, i3, this.resourceProvider);
            acVar.setText(an.X2(qo6.M0(2131754306, null)));
            linearLayout.addView(acVar, tzg.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar2 = new ac(getParentActivity(), (byte) 0);
            acVar2.setPadding(an.M(15.0f), 0, 0, 0);
            acVar2.setTextSize(1, 16.0f);
            qsd.X(acVar2, i3, this.resourceProvider);
            acVar2.setText(an.X2(qo6.M0(2131754305, null)));
            linearLayout.addView(acVar2, tzg.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar3 = new ac(getParentActivity(), (byte) 0);
            acVar3.setPadding(an.M(15.0f), 0, 0, 0);
            acVar3.setTextSize(1, 16.0f);
            qsd.X(acVar3, i3, this.resourceProvider);
            acVar3.setText(an.X2(qo6.M0(2131754304, null)));
            linearLayout.addView(acVar3, tzg.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.V = qo6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(qo6.M0(2131754308, null), new l0(this, (byte) 6));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void Q0(df dfVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        dfVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                x51.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        kq7 messagesController = getMessagesController();
        long j = this.V;
        TLRPC.UserFull c2 = messagesController.c2(j);
        if (c2 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.e0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? e38.W4 : 86400);
            c2.starref_program = starrefprogram;
            getMessagesStorage().q2(c2, false);
            e38.f(this.currentAccount).k(e38.G0, Long.valueOf(j), c2);
        }
        K0(true);
    }

    public final void S0(boolean z) {
        this.Z.i(qo6.M0((this.c0 || this.e0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        sb sbVar = this.b0;
        an.r(sbVar);
        sbVar.run();
        this.a0.setText(an.S2(qo6.M0((this.c0 || this.e0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new sb(this, (byte) 0), null));
        T0();
        zb zbVar = this.i0;
        if (zbVar != null) {
            zbVar.O(z);
        }
    }

    public final void T0() {
        TL_payments.starRefProgram starrefprogram;
        xb xbVar = this.Z;
        TL_payments.starRefProgram starrefprogram2 = this.e0;
        xbVar.setEnabled(starrefprogram2.end_date == 0 && !((starrefprogram = this.d0) != null && starrefprogram.commission_permille == starrefprogram2.commission_permille && starrefprogram.duration_months == starrefprogram2.duration_months));
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.K = false;
        this.I = an.M(238.0f);
        qsd.h(ord.c5, null, new wb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClickable(true);
        k25 k25Var = new k25(context, 1, 3);
        this.X = k25Var;
        a25 a25Var = k25Var.b;
        a25Var.z = ord.Ok;
        a25Var.A = ord.Pk;
        a25Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, tzg.d(e38.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        r0(qo6.M0(2131753098, null), qo6.M0(2131753099, null), this.W, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(1);
        qsd.h(ord.X5, getResourceProvider(), this.Y);
        View view = new View(context);
        qsd.h(ord.X6, getResourceProvider(), view);
        this.Y.addView(view, new LinearLayout.LayoutParams(tzg.z(-1.0f), tzg.z(1.0f / an.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, b);
        xbVar.setRoundRadius(24);
        this.Z = xbVar;
        xbVar.i(qo6.M0(2131754317, null), false, true);
        this.Z.setOnClickListener(new s(this, context, (byte) 7));
        this.Y.addView(this.Z, tzg.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        pj6 pj6Var = new pj6(context, this.resourceProvider);
        this.a0 = pj6Var;
        qsd.X(pj6Var, ord.t6, getResourceProvider());
        qsd.G(this.a0, ord.Rc, getResourceProvider());
        this.a0.setTextSize(1, 12.0f);
        this.a0.setGravity(17);
        this.Y.addView(this.a0, tzg.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        S0(false);
        ((FrameLayout) this.fragmentView).addView(this.Y, tzg.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, an.M(84.0f));
        this.c.setOnItemClickListener(new t(this, (byte) 2));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.c.setItemAnimator(lh3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(ord.X5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.h0 = true;
        this.c0 = true;
        this.e0 = M0();
        this.d0 = null;
        kq7 messagesController = getMessagesController();
        long j = this.V;
        TLRPC.UserFull c2 = messagesController.c2(j);
        byte b = 0;
        if (c2 != null) {
            this.c0 = false;
            TL_payments.starRefProgram starrefprogram = c2.starref_program;
            this.e0 = starrefprogram;
            if (starrefprogram == null) {
                this.c0 = true;
                this.e0 = M0();
                this.d0 = null;
            } else {
                TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                this.d0 = starrefprogram2;
                TL_payments.starRefProgram starrefprogram3 = this.e0;
                starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                starrefprogram2.duration_months = starrefprogram3.duration_months;
            }
        } else {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                getMessagesController().k3(b2, getClassGuid(), true, new rb(this, b));
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.h0 = false;
        an.r(this.b0);
        super.onFragmentDestroy();
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, an.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.Y.setPadding(0, 0, 0, i4);
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        k25 k25Var = this.X;
        if (k25Var != null) {
            k25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        k25 k25Var = this.X;
        if (k25Var != null) {
            k25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // bd5
    public final to9 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.i0 = zbVar;
        return zbVar;
    }

    @Override // bd5
    public final neb u0() {
        yb ybVar = new yb(getParentActivity(), (byte) 0);
        ybVar.c();
        return ybVar;
    }

    @Override // bd5
    public final View w0(Context context) {
        throw null;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
