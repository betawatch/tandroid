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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fc extends i45 implements fq7 {
    public final long V;
    public FrameLayout W;
    public bu4 X;
    public LinearLayout Y;
    public xb Z;
    public x76 a0;
    public boolean c0;
    public zxc d0;
    public zxc e0;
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
        return op1.o(i / 10, "%");
    }

    public final void K0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            hm5 parentLayout = getParentLayout();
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
                d41.b0(eVar).I(R.raw.linkbroken, md6.M0(2131754324, null), pm.X2(md6.M0(2131754325, null))).j();
            } else {
                d41.b0(eVar).I(R.raw.contact_check, md6.M0(2131754310, null), md6.M0(2131754311, null)).j();
            }
        }
    }

    public final void L0(ArrayList arrayList, jgf jgfVar) {
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) super.w0(getParentActivity());
        zef zefVar = new zef(-2);
        zefVar.c = wbVar;
        arrayList.add(zefVar);
        arrayList.add(dc.i(R.drawable.menu_feature_premium, md6.M0(2131753106, null), md6.M0(2131753107, null)));
        arrayList.add(dc.i(R.drawable.msg_channel, md6.M0(2131753104, null), md6.M0(2131753105, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_links2, md6.M0(2131753102, null), md6.M0(2131753103, null)));
        arrayList.add(zef.D(1, null));
        arrayList.add(zef.v(md6.M0(2131754329, null)));
        int f = getMessagesController().r4.V2.f();
        int i = this.e0.commission_permille;
        int f2 = getMessagesController().r4.W2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        zef zefVar2 = new zef(15);
        zefVar2.A = i;
        zefVar2.D = rbVar;
        kla klaVar = new kla();
        klaVar.a = f;
        klaVar.b = f2;
        klaVar.e = new mr9(vbVar, (byte) 14);
        zefVar2.H = klaVar;
        zefVar2.C = -1L;
        zefVar2.C = this.d0 == null ? -1 : r4.commission_permille;
        arrayList.add(zefVar2);
        arrayList.add(zef.E(md6.M0(2131754328, null)));
        arrayList.add(zef.v(md6.M0(2131754327, null)));
        String[] strArr = this.f0;
        List list = this.g0;
        if (strArr == null) {
            this.f0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.f0[i2] = md6.M0(2131748840, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.f0[i2] = md6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.f0[i2] = md6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.f0;
        int indexOf = list.indexOf(Integer.valueOf(this.e0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        zef zefVar3 = new zef(14);
        zefVar3.q = strArr2;
        zefVar3.A = indexOf;
        zefVar3.D = rbVar2;
        zefVar3.C = -1L;
        zxc zxcVar = this.d0;
        if (zxcVar != null) {
            if (zxcVar.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.d0.duration_months) {
                        zefVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                zefVar3.C = list.size() - 1;
            }
        }
        arrayList.add(zefVar3);
        arrayList.add(zef.E(md6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(eve.dk), md6.M0(2131754322, null), md6.M0(2131754323, null)));
        arrayList.add(zef.D(3, null));
        if (!this.c0 && this.e0.end_date == 0) {
            zef e = zef.e(4, md6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(zef.D(5, null));
        }
        arrayList.add(zef.D(6, null));
        arrayList.add(zef.D(7, null));
    }

    public final zxc M0() {
        zxc zxcVar = new zxc();
        zxcVar.commission_permille = Utilities.j(50, getMessagesController().r4.W2.f(), getMessagesController().r4.V2.f());
        zxcVar.duration_months = 1;
        return zxcVar;
    }

    public final /* synthetic */ void N0(bf bfVar, TLObject tLObject, bvb bvbVar) {
        bfVar.dismiss();
        if (!(tLObject instanceof zxc)) {
            if (bvbVar != null) {
                d41.c0(bvbVar);
                return;
            }
            return;
        }
        zxc zxcVar = (zxc) tLObject;
        rd7 messagesController = getMessagesController();
        long j = this.V;
        x8d c2 = messagesController.c2(j);
        if (c2 != null) {
            c2.starref_program = zxcVar;
            getMessagesStorage().r2(c2, false);
            jq7.f(this.currentAccount).k(jq7.G0, Long.valueOf(j), c2);
        }
        K0(false);
    }

    public final void O0(Context context) {
        if (this.Z.h0) {
            FrameLayout frameLayout = new FrameLayout(context);
            rqe rqeVar = new rqe(context, this.resourceProvider);
            sb sbVar = new sb(this, (byte) 2);
            rqeVar.g(md6.M0(2131754329, null), R0(this.e0.commission_permille), null, null);
            String M0 = md6.M0(2131754327, null);
            int i = this.e0.duration_months;
            rqeVar.g(M0, i <= 0 ? md6.M0(2131748840, null) : (i < 12 || i % 12 != 0) ? md6.G(i, "Months", new Object[0]) : md6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(rqeVar, f2i.d(-1, -2.0f, jq7.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = md6.M0(2131754332, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M02;
            bfVar.X = md6.M0(this.c0 ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(md6.M0(this.c0 ? 2131754316 : 2131754302, null), new l0(sbVar, (byte) 6));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void P0(int i) {
        zb zbVar = this.i0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new ucb(this.V));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = eve.A6;
            fwe.X(textView, i3, this.resourceProvider);
            textView.setText(pm.X2(md6.M0(2131754307, null)));
            linearLayout.addView(textView, f2i.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar = new ac(getParentActivity(), (byte) 0);
            acVar.setPadding(pm.M(15.0f), 0, 0, 0);
            acVar.setTextSize(1, 16.0f);
            fwe.X(acVar, i3, this.resourceProvider);
            acVar.setText(pm.X2(md6.M0(2131754306, null)));
            linearLayout.addView(acVar, f2i.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar2 = new ac(getParentActivity(), (byte) 0);
            acVar2.setPadding(pm.M(15.0f), 0, 0, 0);
            acVar2.setTextSize(1, 16.0f);
            fwe.X(acVar2, i3, this.resourceProvider);
            acVar2.setText(pm.X2(md6.M0(2131754305, null)));
            linearLayout.addView(acVar2, f2i.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar3 = new ac(getParentActivity(), (byte) 0);
            acVar3.setPadding(pm.M(15.0f), 0, 0, 0);
            acVar3.setTextSize(1, 16.0f);
            fwe.X(acVar3, i3, this.resourceProvider);
            acVar3.setText(pm.X2(md6.M0(2131754304, null)));
            linearLayout.addView(acVar3, f2i.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.V = md6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(md6.M0(2131754308, null), new l0(this, (byte) 7));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void Q0(bf bfVar, TLObject tLObject, bvb bvbVar) {
        bfVar.dismiss();
        if (!(tLObject instanceof zxc)) {
            if (bvbVar != null) {
                d41.c0(bvbVar);
                return;
            }
            return;
        }
        zxc zxcVar = (zxc) tLObject;
        rd7 messagesController = getMessagesController();
        long j = this.V;
        x8d c2 = messagesController.c2(j);
        if (c2 != null) {
            zxc zxcVar2 = this.e0;
            zxcVar2.flags |= 2;
            zxcVar2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? jq7.W4 : 86400);
            c2.starref_program = zxcVar;
            getMessagesStorage().r2(c2, false);
            jq7.f(this.currentAccount).k(jq7.G0, Long.valueOf(j), c2);
        }
        K0(true);
    }

    public final void S0(boolean z) {
        this.Z.i(md6.M0((this.c0 || this.e0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        sb sbVar = this.b0;
        pm.r(sbVar);
        sbVar.run();
        this.a0.setText(pm.S2(md6.M0((this.c0 || this.e0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new sb(this, (byte) 0), null));
        T0();
        zb zbVar = this.i0;
        if (zbVar != null) {
            zbVar.O(z);
        }
    }

    public final void T0() {
        zxc zxcVar;
        xb xbVar = this.Z;
        zxc zxcVar2 = this.e0;
        xbVar.setEnabled(zxcVar2.end_date == 0 && !((zxcVar = this.d0) != null && zxcVar.commission_permille == zxcVar2.commission_permille && zxcVar.duration_months == zxcVar2.duration_months));
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.K = false;
        this.I = pm.M(238.0f);
        fwe.h(eve.c5, null, new wb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClickable(true);
        bu4 bu4Var = new bu4(context, 1, 3);
        this.X = bu4Var;
        rt4 rt4Var = bu4Var.b;
        rt4Var.z = eve.Ok;
        rt4Var.A = eve.Pk;
        rt4Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, f2i.d(jq7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        r0(md6.M0(2131753098, null), md6.M0(2131753099, null), this.W, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(1);
        fwe.h(eve.X5, getResourceProvider(), this.Y);
        View view = new View(context);
        fwe.h(eve.X6, getResourceProvider(), view);
        this.Y.addView(view, new LinearLayout.LayoutParams(f2i.z(-1.0f), f2i.z(1.0f / pm.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, b);
        xbVar.setRoundRadius(24);
        this.Z = xbVar;
        xbVar.i(md6.M0(2131754317, null), false, true);
        this.Z.setOnClickListener(new s(this, context, (byte) 7));
        this.Y.addView(this.Z, f2i.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        x76 x76Var = new x76(context, this.resourceProvider);
        this.a0 = x76Var;
        fwe.X(x76Var, eve.t6, getResourceProvider());
        fwe.G(this.a0, eve.Rc, getResourceProvider());
        this.a0.setTextSize(1, 12.0f);
        this.a0.setGravity(17);
        this.Y.addView(this.a0, f2i.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        S0(false);
        ((FrameLayout) this.fragmentView).addView(this.Y, f2i.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, pm.M(84.0f));
        this.c.setOnItemClickListener(new t(this, (byte) 2));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.c.setItemAnimator(wb3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(eve.X5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.h0 = true;
        this.c0 = true;
        this.e0 = M0();
        this.d0 = null;
        rd7 messagesController = getMessagesController();
        long j = this.V;
        x8d c2 = messagesController.c2(j);
        byte b = 0;
        if (c2 != null) {
            this.c0 = false;
            zxc zxcVar = c2.starref_program;
            this.e0 = zxcVar;
            if (zxcVar == null) {
                this.c0 = true;
                this.e0 = M0();
                this.d0 = null;
            } else {
                zxc zxcVar2 = new zxc();
                this.d0 = zxcVar2;
                zxc zxcVar3 = this.e0;
                zxcVar2.commission_permille = zxcVar3.commission_permille;
                zxcVar2.duration_months = zxcVar3.duration_months;
            }
        } else {
            w8d b2 = getMessagesController().b2(Long.valueOf(j));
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

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, pm.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.Y.setPadding(0, 0, 0, i4);
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bu4 bu4Var = this.X;
        if (bu4Var != null) {
            bu4Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bu4 bu4Var = this.X;
        if (bu4Var != null) {
            bu4Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // i45
    public final d89 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.i0 = zbVar;
        return zbVar;
    }

    @Override // i45
    public final ita u0() {
        yb ybVar = new yb(getParentActivity(), (byte) 0);
        ybVar.c();
        return ybVar;
    }

    @Override // i45
    public final View w0(Context context) {
        throw null;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
