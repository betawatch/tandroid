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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fc extends yb5 implements r18 {
    public final long V;
    public FrameLayout W;
    public m15 X;
    public LinearLayout Y;
    public xb Z;
    public mi6 a0;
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
        this.P = cm.M(60.0f);
    }

    public static String R0(int i) {
        float f = i / 10.0f;
        if (((int) f) != f) {
            return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
        }
        Locale locale = Locale.US;
        return fr1.o(i / 10, "%");
    }

    public final void K0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            aw5 parentLayout = getParentLayout();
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
                d51.b0(eVar).I(R.raw.linkbroken, on6.M0(2131754324, null), cm.V2(on6.M0(2131754325, null))).j();
            } else {
                d51.b0(eVar).I(R.raw.contact_check, on6.M0(2131754310, null), on6.M0(2131754311, null)).j();
            }
        }
    }

    public final void L0(ArrayList arrayList, ksc kscVar) {
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) super.v0(getParentActivity());
        zqc zqcVar = new zqc(-2);
        zqcVar.c = wbVar;
        arrayList.add(zqcVar);
        arrayList.add(dc.i(R.drawable.menu_feature_premium, on6.M0(2131753138, null), on6.M0(2131753139, null)));
        arrayList.add(dc.i(R.drawable.msg_channel, on6.M0(2131753136, null), on6.M0(2131753137, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_links2, on6.M0(2131753134, null), on6.M0(2131753135, null)));
        arrayList.add(zqc.D(1, null));
        arrayList.add(zqc.v(on6.M0(2131754329, null)));
        int f = getMessagesController().q4.N2.f();
        int i = this.e0.commission_permille;
        int f2 = getMessagesController().q4.O2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        zqc zqcVar2 = new zqc(15);
        zqcVar2.A = i;
        zqcVar2.D = rbVar;
        p4b p4bVar = new p4b();
        p4bVar.a = f;
        p4bVar.b = f2;
        p4bVar.e = new uva(vbVar, (byte) 5);
        zqcVar2.H = p4bVar;
        zqcVar2.C = -1L;
        zqcVar2.C = this.d0 == null ? -1 : r4.commission_permille;
        arrayList.add(zqcVar2);
        arrayList.add(zqc.E(on6.M0(2131754328, null)));
        arrayList.add(zqc.v(on6.M0(2131754327, null)));
        String[] strArr = this.f0;
        List list = this.g0;
        if (strArr == null) {
            this.f0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.f0[i2] = on6.M0(2131748883, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.f0[i2] = on6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.f0[i2] = on6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.f0;
        int indexOf = list.indexOf(Integer.valueOf(this.e0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        zqc zqcVar3 = new zqc(14);
        zqcVar3.q = strArr2;
        zqcVar3.A = indexOf;
        zqcVar3.D = rbVar2;
        zqcVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.d0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.d0.duration_months) {
                        zqcVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                zqcVar3.C = list.size() - 1;
            }
        }
        arrayList.add(zqcVar3);
        arrayList.add(zqc.E(on6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(j6c.dk), on6.M0(2131754322, null), on6.M0(2131754323, null)));
        arrayList.add(zqc.D(3, null));
        if (!this.c0 && this.e0.end_date == 0) {
            zqc e = zqc.e(4, on6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(zqc.D(5, null));
        }
        arrayList.add(zqc.D(6, null));
        arrayList.add(zqc.D(7, null));
    }

    public final TL_payments.starRefProgram M0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().q4.O2.f(), getMessagesController().q4.N2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void N0(ee eeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        eeVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                d51.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        ep7 messagesController = getMessagesController();
        long j = this.V;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            Y1.starref_program = starrefprogram;
            getMessagesStorage().p2(Y1, false);
            v18.f(this.currentAccount).k(v18.G0, Long.valueOf(j), Y1);
        }
        K0(false);
    }

    public final void O0(Context context) {
        if (this.Z.h0) {
            FrameLayout frameLayout = new FrameLayout(context);
            q1c q1cVar = new q1c(context, this.resourceProvider);
            sb sbVar = new sb(this, (byte) 2);
            q1cVar.g(on6.M0(2131754329, null), R0(this.e0.commission_permille), null, null);
            String M0 = on6.M0(2131754327, null);
            int i = this.e0.duration_months;
            q1cVar.g(M0, i <= 0 ? on6.M0(2131748883, null) : (i < 12 || i % 12 != 0) ? on6.G(i, "Months", new Object[0]) : on6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(q1cVar, zdf.d(-1, -2.0f, v18.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = on6.M0(2131754332, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M02;
            eeVar.X = on6.M0(this.c0 ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(on6.M0(this.c0 ? 2131754316 : 2131754302, null), new l0(sbVar, (byte) 7));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void P0(int i) {
        zb zbVar = this.i0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new hxb(this.V));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = j6c.A6;
            m7c.X(textView, i3, this.resourceProvider);
            textView.setText(cm.V2(on6.M0(2131754307, null)));
            linearLayout.addView(textView, zdf.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar = new ac(getParentActivity(), (byte) 0);
            acVar.setPadding(cm.M(15.0f), 0, 0, 0);
            acVar.setTextSize(1, 16.0f);
            m7c.X(acVar, i3, this.resourceProvider);
            acVar.setText(cm.V2(on6.M0(2131754306, null)));
            linearLayout.addView(acVar, zdf.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar2 = new ac(getParentActivity(), (byte) 0);
            acVar2.setPadding(cm.M(15.0f), 0, 0, 0);
            acVar2.setTextSize(1, 16.0f);
            m7c.X(acVar2, i3, this.resourceProvider);
            acVar2.setText(cm.V2(on6.M0(2131754305, null)));
            linearLayout.addView(acVar2, zdf.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar3 = new ac(getParentActivity(), (byte) 0);
            acVar3.setPadding(cm.M(15.0f), 0, 0, 0);
            acVar3.setTextSize(1, 16.0f);
            m7c.X(acVar3, i3, this.resourceProvider);
            acVar3.setText(cm.V2(on6.M0(2131754304, null)));
            linearLayout.addView(acVar3, zdf.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.V = on6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(on6.M0(2131754308, null), new l0(this, (byte) 6));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void Q0(ee eeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        eeVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                d51.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        ep7 messagesController = getMessagesController();
        long j = this.V;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        if (Y1 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.e0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? v18.W4 : 86400);
            Y1.starref_program = starrefprogram;
            getMessagesStorage().p2(Y1, false);
            v18.f(this.currentAccount).k(v18.G0, Long.valueOf(j), Y1);
        }
        K0(true);
    }

    public final void S0(boolean z) {
        this.Z.i(on6.M0((this.c0 || this.e0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        sb sbVar = this.b0;
        cm.r(sbVar);
        sbVar.run();
        this.a0.setText(cm.Q2(on6.M0((this.c0 || this.e0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new sb(this, (byte) 0), null));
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

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.K = false;
        this.I = cm.M(238.0f);
        m7c.h(j6c.c5, null, new wb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClickable(true);
        m15 m15Var = new m15(context, 1, 3);
        this.X = m15Var;
        b15 b15Var = m15Var.b;
        b15Var.z = j6c.Ok;
        b15Var.A = j6c.Pk;
        b15Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, zdf.d(v18.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        q0(on6.M0(2131753130, null), on6.M0(2131753131, null), this.W, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(1);
        m7c.h(j6c.X5, getResourceProvider(), this.Y);
        View view = new View(context);
        m7c.h(j6c.X6, getResourceProvider(), view);
        this.Y.addView(view, new LinearLayout.LayoutParams(zdf.z(-1.0f), zdf.z(1.0f / cm.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, b);
        xbVar.setRoundRadius(24);
        this.Z = xbVar;
        xbVar.i(on6.M0(2131754317, null), false, true);
        this.Z.setOnClickListener(new s(this, context, (byte) 7));
        this.Y.addView(this.Z, zdf.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        mi6 mi6Var = new mi6(context, this.resourceProvider);
        this.a0 = mi6Var;
        m7c.X(mi6Var, j6c.t6, getResourceProvider());
        m7c.G(this.a0, j6c.Rc, getResourceProvider());
        this.a0.setTextSize(1, 12.0f);
        this.a0.setGravity(17);
        this.Y.addView(this.a0, zdf.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        S0(false);
        ((FrameLayout) this.fragmentView).addView(this.Y, zdf.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, cm.M(84.0f));
        this.c.setOnItemClickListener(new t(this, (byte) 2));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.c.setItemAnimator(pg3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(j6c.X5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.h0 = true;
        this.c0 = true;
        this.e0 = M0();
        this.d0 = null;
        ep7 messagesController = getMessagesController();
        long j = this.V;
        TLRPC.UserFull Y1 = messagesController.Y1(j);
        byte b = 0;
        if (Y1 != null) {
            this.c0 = false;
            TL_payments.starRefProgram starrefprogram = Y1.starref_program;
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
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 != null) {
                getMessagesController().f3(X1, getClassGuid(), true, new rb(this, b));
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.h0 = false;
        cm.r(this.b0);
        super.onFragmentDestroy();
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, cm.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.Y.setPadding(0, 0, 0, i4);
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        m15 m15Var = this.X;
        if (m15Var != null) {
            m15Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        m15 m15Var = this.X;
        if (m15Var != null) {
            m15Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // yb5
    public final gn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.i0 = zbVar;
        return zbVar;
    }

    @Override // yb5
    public final wcb t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 0);
        ybVar.c();
        return ybVar;
    }

    @Override // yb5
    public final View v0(Context context) {
        throw null;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
