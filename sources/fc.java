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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fc extends s75 implements tw7 {
    public final long S;
    public FrameLayout T;
    public ox4 U;
    public LinearLayout V;
    public xb W;
    public ud6 X;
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
        return xr1.q(i / 10, "%");
    }

    public final void D0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            tr5 parentLayout = getParentLayout();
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
                j41.b0(eVar).I(R.raw.linkbroken, wi6.M0(2131754324, null), bm.W2(wi6.M0(2131754325, null))).j();
            } else {
                j41.b0(eVar).I(R.raw.contact_check, wi6.M0(2131754310, null), wi6.M0(2131754311, null)).j();
            }
        }
    }

    public final void E0(ArrayList arrayList, jmc jmcVar) {
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) super.p0(getParentActivity());
        ykc ykcVar = new ykc(-2);
        ykcVar.c = wbVar;
        arrayList.add(ykcVar);
        arrayList.add(dc.i(R.drawable.menu_feature_premium, wi6.M0(2131753138, null), wi6.M0(2131753139, null)));
        arrayList.add(dc.i(R.drawable.msg_channel, wi6.M0(2131753136, null), wi6.M0(2131753137, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_links2, wi6.M0(2131753134, null), wi6.M0(2131753135, null)));
        arrayList.add(ykc.D(1, null));
        arrayList.add(ykc.v(wi6.M0(2131754329, null)));
        int f = getMessagesController().n4.S2.f();
        int i = this.b0.commission_permille;
        int f2 = getMessagesController().n4.T2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        ykc ykcVar2 = new ykc(15);
        ykcVar2.A = i;
        ykcVar2.D = rbVar;
        sya syaVar = new sya();
        syaVar.a = f;
        syaVar.b = f2;
        syaVar.e = new eea(vbVar, (byte) 7);
        ykcVar2.H = syaVar;
        ykcVar2.C = -1L;
        ykcVar2.C = this.a0 == null ? -1 : r4.commission_permille;
        arrayList.add(ykcVar2);
        arrayList.add(ykc.E(wi6.M0(2131754328, null)));
        arrayList.add(ykc.v(wi6.M0(2131754327, null)));
        String[] strArr = this.c0;
        List list = this.d0;
        if (strArr == null) {
            this.c0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.c0[i2] = wi6.M0(2131748870, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.c0[i2] = wi6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.c0[i2] = wi6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.c0;
        int indexOf = list.indexOf(Integer.valueOf(this.b0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        ykc ykcVar3 = new ykc(14);
        ykcVar3.q = strArr2;
        ykcVar3.A = indexOf;
        ykcVar3.D = rbVar2;
        ykcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.a0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.a0.duration_months) {
                        ykcVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                ykcVar3.C = list.size() - 1;
            }
        }
        arrayList.add(ykcVar3);
        arrayList.add(ykc.E(wi6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(p0c.dk), wi6.M0(2131754322, null), wi6.M0(2131754323, null)));
        arrayList.add(ykc.D(3, null));
        if (!this.Z && this.b0.end_date == 0) {
            ykc e = ykc.e(4, wi6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(ykc.D(5, null));
        }
        arrayList.add(ykc.D(6, null));
        arrayList.add(ykc.D(7, null));
    }

    public final TL_payments.starRefProgram F0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().n4.T2.f(), getMessagesController().n4.S2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void G0(de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                j41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        pk7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull a2 = messagesController.a2(j);
        if (a2 != null) {
            a2.starref_program = starrefprogram;
            getMessagesStorage().p2(a2, false);
            xw7.f(this.currentAccount).k(xw7.G0, Long.valueOf(j), a2);
        }
        D0(false);
    }

    public final void H0(Context context) {
        if (this.W.e0) {
            FrameLayout frameLayout = new FrameLayout(context);
            vvb vvbVar = new vvb(context, this.resourceProvider);
            sb sbVar = new sb(this, (byte) 2);
            vvbVar.g(wi6.M0(2131754329, null), K0(this.b0.commission_permille), null, null);
            String M0 = wi6.M0(2131754327, null);
            int i = this.b0.duration_months;
            vvbVar.g(M0, i <= 0 ? wi6.M0(2131748870, null) : (i < 12 || i % 12 != 0) ? wi6.G(i, "Months", new Object[0]) : wi6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(vvbVar, o6f.d(-1, -2.0f, xw7.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = wi6.M0(2131754332, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M02;
            deVar.U = wi6.M0(this.Z ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(wi6.M0(this.Z ? 2131754316 : 2131754302, null), new m0(sbVar, (byte) 7));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void I0(int i) {
        zb zbVar = this.f0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new orb(this.S));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = p0c.A6;
            r1c.X(textView, i3, this.resourceProvider);
            textView.setText(bm.W2(wi6.M0(2131754307, null)));
            linearLayout.addView(textView, o6f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar = new ac(getParentActivity(), (byte) 0);
            acVar.setPadding(bm.M(15.0f), 0, 0, 0);
            acVar.setTextSize(1, 16.0f);
            r1c.X(acVar, i3, this.resourceProvider);
            acVar.setText(bm.W2(wi6.M0(2131754306, null)));
            linearLayout.addView(acVar, o6f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar2 = new ac(getParentActivity(), (byte) 0);
            acVar2.setPadding(bm.M(15.0f), 0, 0, 0);
            acVar2.setTextSize(1, 16.0f);
            r1c.X(acVar2, i3, this.resourceProvider);
            acVar2.setText(bm.W2(wi6.M0(2131754305, null)));
            linearLayout.addView(acVar2, o6f.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar3 = new ac(getParentActivity(), (byte) 0);
            acVar3.setPadding(bm.M(15.0f), 0, 0, 0);
            acVar3.setTextSize(1, 16.0f);
            r1c.X(acVar3, i3, this.resourceProvider);
            acVar3.setText(bm.W2(wi6.M0(2131754304, null)));
            linearLayout.addView(acVar3, o6f.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.S = wi6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(wi6.M0(2131754308, null), new m0(this, (byte) 6));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void J0(de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                j41.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        pk7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull a2 = messagesController.a2(j);
        if (a2 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.b0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? xw7.W4 : 86400);
            a2.starref_program = starrefprogram;
            getMessagesStorage().p2(a2, false);
            xw7.f(this.currentAccount).k(xw7.G0, Long.valueOf(j), a2);
        }
        D0(true);
    }

    public final void L0(boolean z) {
        this.W.i(wi6.M0((this.Z || this.b0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        sb sbVar = this.Y;
        bm.r(sbVar);
        sbVar.run();
        this.X.setText(bm.R2(wi6.M0((this.Z || this.b0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new sb(this, (byte) 0), null));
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

    @Override // s75, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.H = false;
        this.F = bm.M(238.0f);
        r1c.h(p0c.c5, null, new wb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.T = frameLayout;
        frameLayout.setClickable(true);
        ox4 ox4Var = new ox4(context, 1, 3);
        this.U = ox4Var;
        ex4 ex4Var = ox4Var.b;
        ex4Var.z = p0c.Ok;
        ex4Var.A = p0c.Pk;
        ex4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, o6f.d(xw7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        j0(wi6.M0(2131753130, null), wi6.M0(2131753131, null), this.T, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.V = linearLayout;
        linearLayout.setOrientation(1);
        r1c.h(p0c.X5, getResourceProvider(), this.V);
        View view = new View(context);
        r1c.h(p0c.X6, getResourceProvider(), view);
        this.V.addView(view, new LinearLayout.LayoutParams(o6f.z(-1.0f), o6f.z(1.0f / bm.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, b);
        xbVar.setRoundRadius(24);
        this.W = xbVar;
        xbVar.i(wi6.M0(2131754317, null), false, true);
        this.W.setOnClickListener(new t(this, context, (byte) 7));
        this.V.addView(this.W, o6f.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        ud6 ud6Var = new ud6(context, this.resourceProvider);
        this.X = ud6Var;
        r1c.X(ud6Var, p0c.t6, getResourceProvider());
        r1c.G(this.X, p0c.Rc, getResourceProvider());
        this.X.setTextSize(1, 12.0f);
        this.X.setGravity(17);
        this.V.addView(this.X, o6f.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        L0(false);
        ((FrameLayout) this.fragmentView).addView(this.V, o6f.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, bm.M(84.0f));
        this.c.setOnItemClickListener(new u(this, (byte) 2));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(p0c.X5);
    }

    @Override // s75
    public final gi9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.f0 = zbVar;
        return zbVar;
    }

    @Override // s75
    public final v6b m0() {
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
        pk7 messagesController = getMessagesController();
        long j = this.S;
        TLRPC.UserFull a2 = messagesController.a2(j);
        byte b = 0;
        if (a2 != null) {
            this.Z = false;
            TL_payments.starRefProgram starrefprogram = a2.starref_program;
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
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j));
            if (Z1 != null) {
                getMessagesController().h3(Z1, getClassGuid(), true, new rb(this, b));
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

    @Override // s75, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, bm.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.V.setPadding(0, 0, 0, i4);
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ox4 ox4Var = this.U;
        if (ox4Var != null) {
            ox4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ox4 ox4Var = this.U;
        if (ox4Var != null) {
            ox4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }

    @Override // s75
    public final View p0(Context context) {
        throw null;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
