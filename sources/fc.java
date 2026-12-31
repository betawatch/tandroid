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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fc extends e65 implements ss7 {
    public final long V;
    public FrameLayout W;
    public vv4 X;
    public LinearLayout Y;
    public xb Z;
    public aa6 a0;
    public boolean c0;
    public wxc d0;
    public wxc e0;
    public boolean h0;
    public zb i0;
    public final sb b0 = new sb(this, 1);
    public String[] f0 = null;
    public final List g0 = Arrays.asList(1, 3, 6, 12, 24, 36, 0);

    public fc(long j) {
        this.V = j;
        this.Q = true;
        this.P = pm.M(60.0f);
    }

    public static String R0(int i) {
        float f = i / 10.0f;
        if (((int) f) != f) {
            return String.format(Locale.US, "%.1f%%", Float.valueOf(f));
        }
        Locale locale = Locale.US;
        return vp1.o(i / 10, "%");
    }

    public final void K0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            fo5 parentLayout = getParentLayout();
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
                j41.b0(eVar).I(R.raw.linkbroken, rf6.M0(2131754324, null), pm.X2(rf6.M0(2131754325, null))).j();
            } else {
                j41.b0(eVar).I(R.raw.contact_check, rf6.M0(2131754310, null), rf6.M0(2131754311, null)).j();
            }
        }
    }

    public final void L0(ArrayList arrayList, kgf kgfVar) {
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) super.v0(getParentActivity());
        aff affVar = new aff(-2);
        affVar.c = wbVar;
        arrayList.add(affVar);
        arrayList.add(dc.i(R.drawable.menu_feature_premium, rf6.M0(2131753106, null), rf6.M0(2131753107, null)));
        arrayList.add(dc.i(R.drawable.msg_channel, rf6.M0(2131753104, null), rf6.M0(2131753105, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_links2, rf6.M0(2131753102, null), rf6.M0(2131753103, null)));
        arrayList.add(aff.D(1, null));
        arrayList.add(aff.v(rf6.M0(2131754329, null)));
        int f = getMessagesController().r4.V2.f();
        int i = this.e0.commission_permille;
        int f2 = getMessagesController().r4.W2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        aff affVar2 = new aff(15);
        affVar2.A = i;
        affVar2.D = rbVar;
        gqa gqaVar = new gqa();
        gqaVar.a = f;
        gqaVar.b = f2;
        gqaVar.e = new uv9(vbVar, (byte) 14);
        affVar2.H = gqaVar;
        affVar2.C = -1L;
        affVar2.C = this.d0 == null ? -1 : r4.commission_permille;
        arrayList.add(affVar2);
        arrayList.add(aff.E(rf6.M0(2131754328, null)));
        arrayList.add(aff.v(rf6.M0(2131754327, null)));
        String[] strArr = this.f0;
        List list = this.g0;
        if (strArr == null) {
            this.f0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.f0[i2] = rf6.M0(2131748840, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.f0[i2] = rf6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.f0[i2] = rf6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.f0;
        int indexOf = list.indexOf(Integer.valueOf(this.e0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        aff affVar3 = new aff(14);
        affVar3.q = strArr2;
        affVar3.A = indexOf;
        affVar3.D = rbVar2;
        affVar3.C = -1L;
        wxc wxcVar = this.d0;
        if (wxcVar != null) {
            if (wxcVar.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.d0.duration_months) {
                        affVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                affVar3.C = list.size() - 1;
            }
        }
        arrayList.add(affVar3);
        arrayList.add(aff.E(rf6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(ave.dk), rf6.M0(2131754322, null), rf6.M0(2131754323, null)));
        arrayList.add(aff.D(3, null));
        if (!this.c0 && this.e0.end_date == 0) {
            aff e = aff.e(4, rf6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(aff.D(5, null));
        }
        arrayList.add(aff.D(6, null));
        arrayList.add(aff.D(7, null));
    }

    public final wxc M0() {
        wxc wxcVar = new wxc();
        wxcVar.commission_permille = Utilities.j(50, getMessagesController().r4.W2.f(), getMessagesController().r4.V2.f());
        wxcVar.duration_months = 1;
        return wxcVar;
    }

    public final /* synthetic */ void N0(bf bfVar, TLObject tLObject, jxb jxbVar) {
        bfVar.dismiss();
        if (!(tLObject instanceof wxc)) {
            if (jxbVar != null) {
                j41.c0(jxbVar);
                return;
            }
            return;
        }
        wxc wxcVar = (wxc) tLObject;
        gg7 messagesController = getMessagesController();
        long j = this.V;
        t8d c2 = messagesController.c2(j);
        if (c2 != null) {
            c2.starref_program = wxcVar;
            getMessagesStorage().r2(c2, false);
            ws7.f(this.currentAccount).k(ws7.G0, Long.valueOf(j), c2);
        }
        K0(false);
    }

    public final void O0(Context context) {
        if (this.Z.h0) {
            FrameLayout frameLayout = new FrameLayout(context);
            mqe mqeVar = new mqe(context, this.resourceProvider);
            sb sbVar = new sb(this, (byte) 2);
            mqeVar.g(rf6.M0(2131754329, null), R0(this.e0.commission_permille), null, null);
            String M0 = rf6.M0(2131754327, null);
            int i = this.e0.duration_months;
            mqeVar.g(M0, i <= 0 ? rf6.M0(2131748840, null) : (i < 12 || i % 12 != 0) ? rf6.G(i, "Months", new Object[0]) : rf6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(mqeVar, g2i.d(-1, -2.0f, ws7.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = rf6.M0(2131754332, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M02;
            bfVar.X = rf6.M0(this.c0 ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(rf6.M0(this.c0 ? 2131754316 : 2131754302, null), new l0(sbVar, (byte) 6));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void P0(int i) {
        zb zbVar = this.i0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new cib(this.V));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = ave.A6;
            bwe.X(textView, i3, this.resourceProvider);
            textView.setText(pm.X2(rf6.M0(2131754307, null)));
            linearLayout.addView(textView, g2i.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar = new ac(getParentActivity(), (byte) 0);
            acVar.setPadding(pm.M(15.0f), 0, 0, 0);
            acVar.setTextSize(1, 16.0f);
            bwe.X(acVar, i3, this.resourceProvider);
            acVar.setText(pm.X2(rf6.M0(2131754306, null)));
            linearLayout.addView(acVar, g2i.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar2 = new ac(getParentActivity(), (byte) 0);
            acVar2.setPadding(pm.M(15.0f), 0, 0, 0);
            acVar2.setTextSize(1, 16.0f);
            bwe.X(acVar2, i3, this.resourceProvider);
            acVar2.setText(pm.X2(rf6.M0(2131754305, null)));
            linearLayout.addView(acVar2, g2i.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar3 = new ac(getParentActivity(), (byte) 0);
            acVar3.setPadding(pm.M(15.0f), 0, 0, 0);
            acVar3.setTextSize(1, 16.0f);
            bwe.X(acVar3, i3, this.resourceProvider);
            acVar3.setText(pm.X2(rf6.M0(2131754304, null)));
            linearLayout.addView(acVar3, g2i.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.V = rf6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(rf6.M0(2131754308, null), new l0(this, (byte) 7));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void Q0(bf bfVar, TLObject tLObject, jxb jxbVar) {
        bfVar.dismiss();
        if (!(tLObject instanceof wxc)) {
            if (jxbVar != null) {
                j41.c0(jxbVar);
                return;
            }
            return;
        }
        wxc wxcVar = (wxc) tLObject;
        gg7 messagesController = getMessagesController();
        long j = this.V;
        t8d c2 = messagesController.c2(j);
        if (c2 != null) {
            wxc wxcVar2 = this.e0;
            wxcVar2.flags |= 2;
            wxcVar2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? ws7.W4 : 86400);
            c2.starref_program = wxcVar;
            getMessagesStorage().r2(c2, false);
            ws7.f(this.currentAccount).k(ws7.G0, Long.valueOf(j), c2);
        }
        K0(true);
    }

    public final void S0(boolean z) {
        this.Z.i(rf6.M0((this.c0 || this.e0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        sb sbVar = this.b0;
        pm.r(sbVar);
        sbVar.run();
        this.a0.setText(pm.S2(rf6.M0((this.c0 || this.e0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new sb(this, (byte) 0), null));
        T0();
        zb zbVar = this.i0;
        if (zbVar != null) {
            zbVar.O(z);
        }
    }

    public final void T0() {
        wxc wxcVar;
        xb xbVar = this.Z;
        wxc wxcVar2 = this.e0;
        xbVar.setEnabled(wxcVar2.end_date == 0 && !((wxcVar = this.d0) != null && wxcVar.commission_permille == wxcVar2.commission_permille && wxcVar.duration_months == wxcVar2.duration_months));
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.K = false;
        this.I = pm.M(238.0f);
        bwe.h(ave.c5, null, new wb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClickable(true);
        vv4 vv4Var = new vv4(context, 1, 3);
        this.X = vv4Var;
        lv4 lv4Var = vv4Var.b;
        lv4Var.z = ave.Ok;
        lv4Var.A = ave.Pk;
        lv4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, g2i.d(ws7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        q0(rf6.M0(2131753098, null), rf6.M0(2131753099, null), this.W, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(1);
        bwe.h(ave.X5, getResourceProvider(), this.Y);
        View view = new View(context);
        bwe.h(ave.X6, getResourceProvider(), view);
        this.Y.addView(view, new LinearLayout.LayoutParams(g2i.z(-1.0f), g2i.z(1.0f / pm.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, b);
        xbVar.setRoundRadius(24);
        this.Z = xbVar;
        xbVar.i(rf6.M0(2131754317, null), false, true);
        this.Z.setOnClickListener(new s(this, context, (byte) 7));
        this.Y.addView(this.Z, g2i.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        aa6 aa6Var = new aa6(context, this.resourceProvider);
        this.a0 = aa6Var;
        bwe.X(aa6Var, ave.t6, getResourceProvider());
        bwe.G(this.a0, ave.Rc, getResourceProvider());
        this.a0.setTextSize(1, 12.0f);
        this.a0.setGravity(17);
        this.Y.addView(this.a0, g2i.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        S0(false);
        ((FrameLayout) this.fragmentView).addView(this.Y, g2i.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, pm.M(84.0f));
        this.c.setOnItemClickListener(new t(this, (byte) 2));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.c.setItemAnimator(ad3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(ave.X5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.h0 = true;
        this.c0 = true;
        this.e0 = M0();
        this.d0 = null;
        gg7 messagesController = getMessagesController();
        long j = this.V;
        t8d c2 = messagesController.c2(j);
        byte b = 0;
        if (c2 != null) {
            this.c0 = false;
            wxc wxcVar = c2.starref_program;
            this.e0 = wxcVar;
            if (wxcVar == null) {
                this.c0 = true;
                this.e0 = M0();
                this.d0 = null;
            } else {
                wxc wxcVar2 = new wxc();
                this.d0 = wxcVar2;
                wxc wxcVar3 = this.e0;
                wxcVar2.commission_permille = wxcVar3.commission_permille;
                wxcVar2.duration_months = wxcVar3.duration_months;
            }
        } else {
            s8d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 != null) {
                getMessagesController().i3(b2, getClassGuid(), true, new rb(this, b));
            }
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.h0 = false;
        pm.r(this.b0);
        super.onFragmentDestroy();
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, pm.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.Y.setPadding(0, 0, 0, i4);
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vv4 vv4Var = this.X;
        if (vv4Var != null) {
            vv4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        vv4 vv4Var = this.X;
        if (vv4Var != null) {
            vv4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // e65
    public final vb9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.i0 = zbVar;
        return zbVar;
    }

    @Override // e65
    public final gya t0() {
        yb ybVar = new yb(getParentActivity(), (byte) 0);
        ybVar.c();
        return ybVar;
    }

    @Override // e65
    public final View v0(Context context) {
        throw null;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
