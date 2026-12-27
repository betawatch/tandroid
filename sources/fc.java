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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fc extends ad5 implements m28 {
    public final long V;
    public FrameLayout W;
    public j25 X;
    public LinearLayout Y;
    public xb Z;
    public nj6 a0;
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
        return wr1.o(i / 10, "%");
    }

    public final void K0(boolean z) {
        e eVar;
        if (getParentLayout() == null || getParentLayout().getFragmentStack() == null) {
            finishFragment();
            eVar = null;
        } else {
            ww5 parentLayout = getParentLayout();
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
                w51.b0(eVar).I(R.raw.linkbroken, oo6.M0(2131754324, null), an.X2(oo6.M0(2131754325, null))).j();
            } else {
                w51.b0(eVar).I(R.raw.contact_check, oo6.M0(2131754310, null), oo6.M0(2131754311, null)).j();
            }
        }
    }

    public final void L0(ArrayList arrayList, kce kceVar) {
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) super.w0(getParentActivity());
        zae zaeVar = new zae(-2);
        zaeVar.c = wbVar;
        arrayList.add(zaeVar);
        arrayList.add(dc.i(R.drawable.menu_feature_premium, oo6.M0(2131753106, null), oo6.M0(2131753107, null)));
        arrayList.add(dc.i(R.drawable.msg_channel, oo6.M0(2131753104, null), oo6.M0(2131753105, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_links2, oo6.M0(2131753102, null), oo6.M0(2131753103, null)));
        arrayList.add(zae.D(1, null));
        arrayList.add(zae.v(oo6.M0(2131754329, null)));
        int f = getMessagesController().r4.T2.f();
        int i = this.e0.commission_permille;
        int f2 = getMessagesController().r4.U2.f();
        vb vbVar = new vb((byte) 0);
        rb rbVar = new rb(this, (byte) 1);
        zae zaeVar2 = new zae(15);
        zaeVar2.A = i;
        zaeVar2.D = rbVar;
        g5b g5bVar = new g5b();
        g5bVar.a = f;
        g5bVar.b = f2;
        g5bVar.e = new vja(vbVar, (byte) 8);
        zaeVar2.H = g5bVar;
        zaeVar2.C = -1L;
        zaeVar2.C = this.d0 == null ? -1 : r3.commission_permille;
        arrayList.add(zaeVar2);
        arrayList.add(zae.E(oo6.M0(2131754328, null)));
        arrayList.add(zae.v(oo6.M0(2131754327, null)));
        String[] strArr = this.f0;
        List list = this.g0;
        if (strArr == null) {
            this.f0 = new String[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                int intValue = ((Integer) list.get(i2)).intValue();
                if (intValue == 0) {
                    this.f0[i2] = oo6.M0(2131748840, null);
                } else if (intValue < 12 || intValue % 12 != 0) {
                    this.f0[i2] = oo6.G(intValue, "MonthsShort", new Object[0]);
                } else {
                    this.f0[i2] = oo6.G(intValue / 12, "YearsShort", new Object[0]);
                }
            }
        }
        String[] strArr2 = this.f0;
        int indexOf = list.indexOf(Integer.valueOf(this.e0.duration_months));
        rb rbVar2 = new rb(this, (byte) 2);
        zae zaeVar3 = new zae(14);
        zaeVar3.q = strArr2;
        zaeVar3.A = indexOf;
        zaeVar3.D = rbVar2;
        zaeVar3.C = -1L;
        TL_payments.starRefProgram starrefprogram = this.d0;
        if (starrefprogram != null) {
            if (starrefprogram.duration_months > 0) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    if (((Integer) list.get(size)).intValue() > 0 && ((Integer) list.get(size)).intValue() <= this.d0.duration_months) {
                        zaeVar3.C = size;
                        break;
                    }
                    size--;
                }
            } else {
                zaeVar3.C = list.size() - 1;
            }
        }
        arrayList.add(zaeVar3);
        arrayList.add(zae.E(oo6.M0(2131754326, null)));
        arrayList.add(bc.i(2, getThemedColor(fqd.dk), oo6.M0(2131754322, null), oo6.M0(2131754323, null)));
        arrayList.add(zae.D(3, null));
        if (!this.c0 && this.e0.end_date == 0) {
            zae e = zae.e(4, oo6.M0(2131754309, null));
            e.s = true;
            arrayList.add(e);
            arrayList.add(zae.D(5, null));
        }
        arrayList.add(zae.D(6, null));
        arrayList.add(zae.D(7, null));
    }

    public final TL_payments.starRefProgram M0() {
        TL_payments.starRefProgram starrefprogram = new TL_payments.starRefProgram();
        starrefprogram.commission_permille = Utilities.j(50, getMessagesController().r4.U2.f(), getMessagesController().r4.T2.f());
        starrefprogram.duration_months = 1;
        return starrefprogram;
    }

    public final /* synthetic */ void N0(df dfVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        dfVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                w51.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        wp7 messagesController = getMessagesController();
        long j = this.V;
        TLRPC.UserFull c2 = messagesController.c2(j);
        if (c2 != null) {
            c2.starref_program = starrefprogram;
            getMessagesStorage().q2(c2, false);
            q28.f(this.currentAccount).k(q28.G0, Long.valueOf(j), c2);
        }
        K0(false);
    }

    public final void O0(Context context) {
        if (this.Z.h0) {
            FrameLayout frameLayout = new FrameLayout(context);
            nld nldVar = new nld(context, this.resourceProvider);
            sb sbVar = new sb(this, (byte) 2);
            nldVar.g(oo6.M0(2131754329, null), R0(this.e0.commission_permille), null, null);
            String M0 = oo6.M0(2131754327, null);
            int i = this.e0.duration_months;
            nldVar.g(M0, i <= 0 ? oo6.M0(2131748840, null) : (i < 12 || i % 12 != 0) ? oo6.G(i, "Months", new Object[0]) : oo6.G(i / 12, "Years", new Object[0]), null, null);
            frameLayout.addView(nldVar, hyg.d(-1, -2.0f, q28.D1, 24.0f, 0.0f, 24.0f, 0.0f));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
            String M02 = oo6.M0(2131754332, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M02;
            dfVar.X = oo6.M0(this.c0 ? 2131754315 : 2131754301, null);
            alertDialog$Builder.n(frameLayout);
            alertDialog$Builder.j(oo6.M0(this.c0 ? 2131754316 : 2131754302, null), new l0(sbVar, (byte) 7));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder.o();
        }
    }

    public final void P0(int i) {
        zb zbVar = this.i0;
        if (zbVar != null) {
            int i2 = zbVar.G(i).d;
            if (i2 != 4) {
                if (i2 == 2) {
                    presentFragment(new wxb(this.V));
                    return;
                }
                return;
            }
            LinearLayout linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 16.0f);
            int i3 = fqd.A6;
            hrd.X(textView, i3, this.resourceProvider);
            textView.setText(an.X2(oo6.M0(2131754307, null)));
            linearLayout.addView(textView, hyg.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar = new ac(getParentActivity(), (byte) 0);
            acVar.setPadding(an.M(15.0f), 0, 0, 0);
            acVar.setTextSize(1, 16.0f);
            hrd.X(acVar, i3, this.resourceProvider);
            acVar.setText(an.X2(oo6.M0(2131754306, null)));
            linearLayout.addView(acVar, hyg.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar2 = new ac(getParentActivity(), (byte) 0);
            acVar2.setPadding(an.M(15.0f), 0, 0, 0);
            acVar2.setTextSize(1, 16.0f);
            hrd.X(acVar2, i3, this.resourceProvider);
            acVar2.setText(an.X2(oo6.M0(2131754305, null)));
            linearLayout.addView(acVar2, hyg.k(0.0f, 0.0f, 0.0f, 17.0f, -1, -2));
            ac acVar3 = new ac(getParentActivity(), (byte) 0);
            acVar3.setPadding(an.M(15.0f), 0, 0, 0);
            acVar3.setTextSize(1, 16.0f);
            hrd.X(acVar3, i3, this.resourceProvider);
            acVar3.setText(an.X2(oo6.M0(2131754304, null)));
            linearLayout.addView(acVar3, hyg.k(0.0f, 0.0f, 0.0f, 10.0f, -1, -2));
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
            alertDialog$Builder.a.V = oo6.M0(2131754332, null);
            alertDialog$Builder.n(linearLayout);
            alertDialog$Builder.j(oo6.M0(2131754308, null), new l0(this, (byte) 6));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
        }
    }

    public final /* synthetic */ void Q0(df dfVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        dfVar.dismiss();
        if (!(tLObject instanceof TL_payments.starRefProgram)) {
            if (tL_error != null) {
                w51.e0(tL_error);
                return;
            }
            return;
        }
        TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) tLObject;
        wp7 messagesController = getMessagesController();
        long j = this.V;
        TLRPC.UserFull c2 = messagesController.c2(j);
        if (c2 != null) {
            TL_payments.starRefProgram starrefprogram2 = this.e0;
            starrefprogram2.flags |= 2;
            starrefprogram2.end_date = getConnectionsManager().getCurrentTime() + (getConnectionsManager().isTestBackend() ? q28.W4 : 86400);
            c2.starref_program = starrefprogram;
            getMessagesStorage().q2(c2, false);
            q28.f(this.currentAccount).k(q28.G0, Long.valueOf(j), c2);
        }
        K0(true);
    }

    public final void S0(boolean z) {
        this.Z.i(oo6.M0((this.c0 || this.e0.end_date != 0) ? 2131754317 : 2131754303, null), z, true);
        sb sbVar = this.b0;
        an.r(sbVar);
        sbVar.run();
        this.a0.setText(an.S2(oo6.M0((this.c0 || this.e0.end_date != 0) ? 2131754313 : 2131754300, null), -1, 0, new sb(this, (byte) 0), null));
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

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.K = false;
        this.I = an.M(238.0f);
        hrd.h(fqd.c5, null, new wb(b, context, this));
        super.createView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setClickable(true);
        j25 j25Var = new j25(context, 1, 3);
        this.X = j25Var;
        z15 z15Var = j25Var.b;
        z15Var.z = fqd.Ok;
        z15Var.A = fqd.Pk;
        z15Var.b();
        this.X.setStarParticlesView(this.e);
        this.W.addView(this.X, hyg.d(q28.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        r0(oo6.M0(2131753098, null), oo6.M0(2131753099, null), this.W, null);
        LinearLayout linearLayout = new LinearLayout(context);
        this.Y = linearLayout;
        linearLayout.setOrientation(1);
        hrd.h(fqd.X5, getResourceProvider(), this.Y);
        View view = new View(context);
        hrd.h(fqd.X6, getResourceProvider(), view);
        this.Y.addView(view, new LinearLayout.LayoutParams(hyg.z(-1.0f), hyg.z(1.0f / an.p)));
        xb xbVar = new xb(context, true, this.resourceProvider, b);
        xbVar.setRoundRadius(24);
        this.Z = xbVar;
        xbVar.i(oo6.M0(2131754317, null), false, true);
        this.Z.setOnClickListener(new s(this, context, (byte) 7));
        this.Y.addView(this.Z, hyg.k(10.0f, 10.0f, 10.0f, 7.0f, -1, 48));
        nj6 nj6Var = new nj6(context, this.resourceProvider);
        this.a0 = nj6Var;
        hrd.X(nj6Var, fqd.t6, getResourceProvider());
        hrd.G(this.a0, fqd.Rc, getResourceProvider());
        this.a0.setTextSize(1, 12.0f);
        this.a0.setGravity(17);
        this.Y.addView(this.a0, hyg.k(32.0f, 1.0f, 32.0f, 8.0f, -1, -2));
        S0(false);
        ((FrameLayout) this.fragmentView).addView(this.Y, hyg.e(-1, -2, 87));
        this.c.setPadding(0, 0, 0, an.M(84.0f));
        this.c.setOnItemClickListener(new t(this, (byte) 2));
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93.h);
        kh3Var.n(350L);
        this.c.setItemAnimator(kh3Var);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return getThemedColor(fqd.X5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.h0 = true;
        this.c0 = true;
        this.e0 = M0();
        this.d0 = null;
        wp7 messagesController = getMessagesController();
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

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, an.M(84.0f) + i4);
        this.c.setClipToPadding(false);
        this.Y.setPadding(0, 0, 0, i4);
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        j25 j25Var = this.X;
        if (j25Var != null) {
            j25Var.setPaused(true);
            this.X.setDialogVisible(true);
        }
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        j25 j25Var = this.X;
        if (j25Var != null) {
            j25Var.setPaused(false);
            this.X.setDialogVisible(false);
        }
    }

    @Override // ad5
    public final un9 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new d(this, (byte) 7), getResourceProvider(), (byte) 0);
        this.i0 = zbVar;
        return zbVar;
    }

    @Override // ad5
    public final odb u0() {
        yb ybVar = new yb(getParentActivity(), (byte) 0);
        ybVar.c();
        return ybVar;
    }

    @Override // ad5
    public final View w0(Context context) {
        throw null;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
    }
}
