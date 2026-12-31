// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dr1 extends e6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ wu1 b;

    public dr1(wu1 wu1Var, Context context) {
        this.b = wu1Var;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e6
    public final void b(int i) {
        int i2;
        s8d s8dVar;
        lqb lqbVar;
        s8d b2;
        int i3;
        wue wueVar;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        long j2;
        int i8;
        int i9;
        s8d s8dVar2;
        a aVar;
        b7f b7fVar;
        wu1 wu1Var = this.b;
        SparseArray[] sparseArrayArr = wu1Var.v6;
        SparseArray[] sparseArrayArr2 = wu1Var.u6;
        SparseArray[] sparseArrayArr3 = wu1Var.t6;
        if (i != -2 && i != 75 && i != -1 && (b7fVar = wu1Var.r0) != null && b7fVar.y > 0.0f) {
            b7fVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (wu1Var.Nd.f) {
                wu1Var.Ua();
                return;
            }
            aVar = ((e) wu1Var).actionBar;
            if (aVar.D()) {
                wu1Var.S5(false);
                return;
            }
            if (wu1Var.k4 == 5 && (wu1Var.R6.isEmpty() || wu1Var.w4 == 0)) {
                wu1Var.Kc();
                return;
            }
            if (wu1Var.k4 == 6 && wu1Var.e0.C()) {
                wu1Var.oc(new Runnable(this) { // from class: br1
                    public final /* synthetic */ dr1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        dr1 dr1Var = this.b;
                        switch (b3) {
                            case 0:
                                dr1Var.b.finishFragment();
                                break;
                            default:
                                wu1 wu1Var2 = dr1Var.b;
                                Intent intent = new Intent(wu1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", wu1Var2.i4.link);
                                wu1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (wu1Var.q5(true, true)) {
                    return;
                }
                wu1Var.finishFragment();
                return;
            }
        }
        byte b3 = 13;
        if (i == 59) {
            if (wu1Var.getUserConfig().e() == wu1Var.q6) {
                wu1Var.getMessagesController().g5(true);
                wu1Var.t1.e(false, true);
                return;
            }
            r5f r5fVar = wu1Var.getMessagesController().m4;
            long j3 = -wu1Var.q6;
            r5fVar.getClass();
            x3e x3eVar = new x3e();
            x3eVar.channel = r5fVar.getMessagesController().j1(j3);
            x3eVar.enabled = false;
            r5fVar.getConnectionsManager().sendRequest(x3eVar, new oka(r5fVar, b3));
            l6f.U0(wu1Var);
            return;
        }
        byte b4 = 10;
        z77 z77Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (wu1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    z77 z77Var2 = (z77) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) wu1.i7(j4, z77Var2, arrayList.size() != 1 && ((s8dVar2 = wu1Var.f) == null || !s8dVar2.self)));
                    j4 = z77Var2.d1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                pm.g(spannableStringBuilder);
                wu1Var.o6();
                wu1Var.R3.j(58, 0L, null);
            }
            wu1Var.S5(false);
            return;
        }
        if (i == 12) {
            if (wu1Var.getParentActivity() != null) {
                wu1Var.a6(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            wu1Var.Ba(true);
            return;
        }
        if (i == 69) {
            wu1Var.hc();
            return;
        }
        if (i == 70) {
            iqb iqbVar = wu1Var.e;
            if (iqbVar != null) {
                wu1Var.presentFragment(wu1.ra(-iqbVar.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = wu1Var.q6;
            if (gd2.p0(wu1Var.e)) {
                i9 = ((e) wu1Var).currentAccount;
                if (gd2.A(i9, wu1Var.e, 24)) {
                    j5 = wu1Var.w4;
                    j2 = wu1Var.q6;
                    long j6 = j5;
                    i8 = ((e) wu1Var).currentAccount;
                    l0b.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) wu1Var).currentAccount;
            l0b.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = wu1Var.q6;
            if (gd2.p0(wu1Var.e)) {
                i7 = ((e) wu1Var).currentAccount;
                if (gd2.A(i7, wu1Var.e, 24)) {
                    j7 = wu1Var.w4;
                    j = wu1Var.q6;
                    long j8 = j7;
                    i6 = ((e) wu1Var).currentAccount;
                    l0b.v(i6, false).z(j8, j, new yn1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) wu1Var).currentAccount;
            l0b.v(i6, false).z(j82, j, new yn1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (wu1Var.fc == null) {
                wu1Var.Oc();
                return;
            } else {
                wu1Var.S7();
                return;
            }
        }
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((z77) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = wu1Var.C6 > 0;
            wu1Var.K7();
            wu1Var.Bd(0, true);
            wu1Var.be(false);
            MediaController.d0(wu1Var.getParentActivity(), wu1Var.getAccountInstance(), arrayList2, new cr1(this, z, b));
            return;
        }
        if (i == 13) {
            if (wu1Var.getParentActivity() != null) {
                wu1Var.showDialog(sk.S(wu1Var.getParentActivity(), wu1Var.h, wu1Var.Na).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (wu1Var.getParentActivity() != null) {
                if (i == 15 && gd2.p0(wu1Var.e)) {
                    if (wu1Var.w4 == 0 || (b2 = wu1Var.getMessagesController().b2(Long.valueOf(wu1Var.w4))) == null) {
                        return;
                    }
                    sk.q(wu1Var, -1, b2, wu1Var.e, true, new o11(this, b2, (byte) 17), wu1Var.getResourceProvider());
                    return;
                }
                lqb lqbVar2 = wu1Var.y8;
                boolean z2 = lqbVar2 != null && lqbVar2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (wu1Var.h != null || (((s8dVar = wu1Var.f) == null || iif.D(s8dVar) || iif.z(wu1Var.f)) && ((lqbVar = wu1Var.y8) == null || !lqbVar.can_delete_channel))) ? 15 : 15;
                    }
                    sk.r(wu1Var, i == i2, wu1Var.e, wu1Var.f, wu1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new qi(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                sk.q(wu1Var, -1, wu1Var.f, wu1Var.e, z3, new t41(this, z3, (byte) 2), wu1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (wu1Var.f == null || wu1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = wu1Var.e2;
            if (textView != null && textView.getTag() != null) {
                wu1Var.ic(((Integer) wu1Var.e2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", wu1Var.f.id);
            bundle.putBoolean("addContact", true);
            wu1Var.presentFragment(new nu2(bundle));
            return;
        }
        if (i == 18) {
            wu1Var.Zc(false);
            return;
        }
        if (i == 24) {
            try {
                cw6 mediaDataController = wu1Var.getMediaDataController();
                long j9 = wu1Var.f.id;
                Pattern pattern = cw6.X1;
                mediaDataController.A0(j9, 0, null);
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!gd2.N(wu1Var.e)) {
                wu1Var.getNotificationCenter().k(ws7.t3, Long.valueOf(wu1Var.q6));
                return;
            }
            zp0 zp0Var = new zp0(wu1Var.q6);
            osd osdVar = wu1Var.W1;
            zp0Var.X = osdVar;
            if (osdVar != null) {
                zp0Var.getMessagesController().I0().G(zp0Var.V, zp0Var.X, new tp0(zp0Var, (byte) 0));
            }
            wu1Var.presentFragment(zp0Var);
            return;
        }
        if (i == 21) {
            int i15 = bg9.u1;
            int currentAccount = wu1Var.getCurrentAccount();
            Activity parentActivity = wu1Var.getParentActivity();
            long a = wu1Var.a();
            if (parentActivity != null) {
                bg9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    z77 z77Var3 = (z77) sparseArrayArr[i16].valueAt(i17);
                    wu1Var.getMediaDataController().d(2, z77Var3, z77Var3.I0(), (int) (System.currentTimeMillis() / 1000), !wu1Var.w6);
                }
            }
            wu1Var.S5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (z77Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    z77Var = (z77) wu1Var.L6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (z77Var == null || !z77Var.Q4()) {
                wu1Var.Uc(z77Var, false);
            } else {
                wu1Var.A5 = z77Var;
                wu1Var.eb(ws7.t1);
            }
            wu1Var.K7();
            wu1Var.Bd(0, true);
            wu1Var.be(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) wu1Var).currentAccount;
            b69 c = c69.f(i4).c(wu1Var.n7());
            Activity parentActivity2 = wu1Var.getParentActivity();
            i5 = ((e) wu1Var).currentAccount;
            y59.o0(parentActivity2, i5, wu1Var.j4, c, wu1Var.getResourceProvider(), new x0(this, c, (byte) 25));
            return;
        }
        if (i == 14) {
            c8 c8Var = new c8(0, wu1Var.getResourceProvider(), this.a, true, true);
            c8Var.k(rf6.M0(2131753906, null), R.drawable.input_attach, null);
            c8Var.setOnClickListener(new d81(this, b4));
            t7 t7Var = wu1Var.n0;
            s6 s6Var = wu1Var.k0;
            s6Var.a();
            t7Var.V(c8Var, s6Var.m);
            return;
        }
        if (i == 30) {
            wu1Var.getSendMessagesHelper().q0(fba.d("/help", wu1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            wu1Var.getSendMessagesHelper().q0(fba.d("/settings", wu1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            wu1Var.Ma(wu1Var.t8() ? "" : null);
            return;
        }
        if (i == 62) {
            wu1Var.getMessagesController().o4.T(wu1Var.a(), false, true);
            if (wu1Var.getMessagesController().o4.U(wu1Var.a(), true)) {
                return;
            }
            wu1Var.Ud(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (wu1Var.f == null || wu1Var.getParentActivity() == null) {
                return;
            }
            s8d s8dVar3 = wu1Var.f;
            boolean z4 = i == 33;
            t8d t8dVar = wu1Var.z8;
            pei.m(s8dVar3, z4, t8dVar != null && t8dVar.video_calls_available, wu1Var.getParentActivity(), wu1Var.getMessagesController().c2(wu1Var.f.id), wu1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            wu1Var.qc();
            return;
        }
        if (i == 60) {
            if (wu1Var.v4 != null) {
                r5f r5fVar2 = wu1Var.getMessagesController().m4;
                long j10 = wu1Var.e.id;
                fyb fybVar = wu1Var.v4;
                int i20 = fybVar.id;
                fybVar.closed = true;
                r5fVar2.A(i20, j10, true);
                wu1Var.Vd();
                wu1Var.hd(false);
                wu1Var.Ud(true);
                return;
            }
            return;
        }
        if (i == 61) {
            l6f.U0(wu1Var);
            return;
        }
        if (i == 65) {
            pm.g(wu1Var.i4.link);
            j41.b0(LaunchActivity.R()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: br1
                public final /* synthetic */ dr1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = r2;
                    dr1 dr1Var = this.b;
                    switch (b32) {
                        case 0:
                            dr1Var.b.finishFragment();
                            break;
                        default:
                            wu1 wu1Var2 = dr1Var.b;
                            Intent intent = new Intent(wu1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", wu1Var2.i4.link);
                            wu1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (wu1Var.e0.C()) {
                wu1Var.oc(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = wu1Var.getParentActivity();
            i3 = ((e) wu1Var).currentAccount;
            lnb lnbVar = wu1Var.i4;
            wueVar = ((e) wu1Var).resourceProvider;
            t51.o0(parentActivity3, i3, lnbVar, wueVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var.getResourceProvider(), wu1Var.getParentActivity());
            String M0 = rf6.M0(2131752650, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131752651, null);
            alertDialog$Builder.j(rf6.M0(2131745852, null), new xc1(this, (byte) 9));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            wu1Var.showDialog(bfVar);
            TextView textView2 = (TextView) bfVar.d(-1);
            if (textView2 != null) {
                bwe.X(textView2, ave.k7, wu1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!wu1Var.v8() || wu1Var.K6() == null) {
                return;
            }
            pm.x1(wu1Var.q1);
            wu1Var.r0.requestLayout();
            b7f b7fVar2 = wu1Var.r0;
            b7fVar2.n();
            b7fVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            y4f m0 = y4f.m0(-wu1Var.q6, 0L);
            m0.H = wu1Var;
            wu1Var.presentFragment(m0);
        } else if (i == 888) {
            wu1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = l.g1;
            j41.b0(wu1Var).t("No rich message copied", null).j();
        }
    }
}
