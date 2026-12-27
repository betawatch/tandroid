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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class it1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ rx1 b;

    public it1(rx1 rx1Var, Context context) {
        this.b = rx1Var;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User b2;
        int i3;
        krd krdVar;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        long j2;
        int i8;
        int i9;
        TLRPC.User user2;
        a aVar;
        n4e n4eVar;
        rx1 rx1Var = this.b;
        SparseArray[] sparseArrayArr = rx1Var.v6;
        SparseArray[] sparseArrayArr2 = rx1Var.u6;
        SparseArray[] sparseArrayArr3 = rx1Var.t6;
        if (i != -2 && i != 75 && i != -1 && (n4eVar = rx1Var.r0) != null && n4eVar.y > 0.0f) {
            n4eVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (rx1Var.Nd.f) {
                rx1Var.Ua();
                return;
            }
            aVar = ((e) rx1Var).actionBar;
            if (aVar.D()) {
                rx1Var.S5(false);
                return;
            }
            if (rx1Var.k4 == 5 && (rx1Var.R6.isEmpty() || rx1Var.w4 == 0)) {
                rx1Var.Ic();
                return;
            }
            if (rx1Var.k4 == 6 && rx1Var.e0.C()) {
                rx1Var.mc(new Runnable(this) { // from class: ft1
                    public final /* synthetic */ it1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        it1 it1Var = this.b;
                        switch (b3) {
                            case 0:
                                it1Var.b.finishFragment();
                                break;
                            default:
                                rx1 rx1Var2 = it1Var.b;
                                Intent intent = new Intent(rx1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", rx1Var2.i4.link);
                                rx1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (rx1Var.q5(true, true)) {
                    return;
                }
                rx1Var.finishFragment();
                return;
            }
        }
        byte b3 = 14;
        if (i == 59) {
            if (rx1Var.getUserConfig().e() == rx1Var.q6) {
                rx1Var.getMessagesController().i5(true);
                rx1Var.t1.e(false, true);
                return;
            }
            u2e u2eVar = rx1Var.getMessagesController().m4;
            long j3 = -rx1Var.q6;
            u2eVar.getClass();
            xzc xzcVar = new xzc();
            xzcVar.channel = u2eVar.getMessagesController().j1(j3);
            xzcVar.enabled = false;
            u2eVar.getConnectionsManager().sendRequest(xzcVar, new sja(u2eVar, b3));
            u3e.U0(rx1Var);
            return;
        }
        byte b4 = 10;
        vh7 vh7Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (rx1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    vh7 vh7Var2 = (vh7) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) rx1.i7(j4, vh7Var2, arrayList.size() != 1 && ((user2 = rx1Var.f) == null || !user2.self)));
                    j4 = vh7Var2.d1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                an.g(spannableStringBuilder);
                rx1Var.o6();
                rx1Var.R3.j(58, 0L, null);
            }
            rx1Var.S5(false);
            return;
        }
        if (i == 12) {
            if (rx1Var.getParentActivity() != null) {
                rx1Var.a6(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            rx1Var.Ba(true);
            return;
        }
        if (i == 69) {
            rx1Var.fc();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = rx1Var.e;
            if (chat != null) {
                rx1Var.presentFragment(rx1.ra(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = rx1Var.q6;
            if (yg2.p0(rx1Var.e)) {
                i9 = ((e) rx1Var).currentAccount;
                if (yg2.A(i9, rx1Var.e, 24)) {
                    j5 = rx1Var.w4;
                    j2 = rx1Var.q6;
                    long j6 = j5;
                    i8 = ((e) rx1Var).currentAccount;
                    sgb.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) rx1Var).currentAccount;
            sgb.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = rx1Var.q6;
            if (yg2.p0(rx1Var.e)) {
                i7 = ((e) rx1Var).currentAccount;
                if (yg2.A(i7, rx1Var.e, 24)) {
                    j7 = rx1Var.w4;
                    j = rx1Var.q6;
                    long j8 = j7;
                    i6 = ((e) rx1Var).currentAccount;
                    sgb.v(i6, false).z(j8, j, new aq1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) rx1Var).currentAccount;
            sgb.v(i6, false).z(j82, j, new aq1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (rx1Var.fc == null) {
                rx1Var.Mc();
                return;
            } else {
                rx1Var.S7();
                return;
            }
        }
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((vh7) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = rx1Var.C6 > 0;
            rx1Var.K7();
            rx1Var.zd(0, true);
            rx1Var.Zd(false);
            MediaController.d0(rx1Var.getParentActivity(), rx1Var.getAccountInstance(), arrayList2, new gt1(b, this, z));
            return;
        }
        if (i == 13) {
            if (rx1Var.getParentActivity() != null) {
                rx1Var.showDialog(dl.S(rx1Var.getParentActivity(), rx1Var.h, rx1Var.Na).a);
                return;
            }
            return;
        }
        byte b5 = 26;
        if (i == 15 || i == 16 || i == 26) {
            if (rx1Var.getParentActivity() != null) {
                if (i == 15 && yg2.p0(rx1Var.e)) {
                    if (rx1Var.w4 == 0 || (b2 = rx1Var.getMessagesController().b2(Long.valueOf(rx1Var.w4))) == null) {
                        return;
                    }
                    dl.q(rx1Var, -1, b2, rx1Var.e, true, new a31(this, b2, (byte) 17), rx1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = rx1Var.y8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (rx1Var.h != null || (((user = rx1Var.f) == null || zfe.D(user) || zfe.z(rx1Var.f)) && ((chatFull = rx1Var.y8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    dl.r(rx1Var, i == i2, rx1Var.e, rx1Var.f, rx1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new qi(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                dl.q(rx1Var, -1, rx1Var.f, rx1Var.e, z3, new ht1(this, z3), rx1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (rx1Var.f == null || rx1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = rx1Var.e2;
            if (textView != null && textView.getTag() != null) {
                rx1Var.gc(((Integer) rx1Var.e2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", rx1Var.f.id);
            bundle.putBoolean("addContact", true);
            rx1Var.presentFragment(new ty2(bundle));
            return;
        }
        if (i == 18) {
            rx1Var.Xc(false);
            return;
        }
        if (i == 24) {
            try {
                q57 mediaDataController = rx1Var.getMediaDataController();
                long j9 = rx1Var.f.id;
                Pattern pattern = q57.X1;
                mediaDataController.A0(j9, 0, null);
                return;
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!yg2.N(rx1Var.e)) {
                rx1Var.getNotificationCenter().k(e38.t3, Long.valueOf(rx1Var.q6));
                return;
            }
            fr0 fr0Var = new fr0(rx1Var.q6);
            opc opcVar = rx1Var.W1;
            fr0Var.X = opcVar;
            if (opcVar != null) {
                fr0Var.getMessagesController().I0().b(fr0Var.V, fr0Var.X, new xq0(fr0Var, (byte) 0));
            }
            rx1Var.presentFragment(fr0Var);
            return;
        }
        if (i == 21) {
            int i15 = zs9.u1;
            int currentAccount = rx1Var.getCurrentAccount();
            Activity parentActivity = rx1Var.getParentActivity();
            long a = rx1Var.a();
            if (parentActivity != null) {
                zs9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    vh7 vh7Var3 = (vh7) sparseArrayArr[i16].valueAt(i17);
                    rx1Var.getMediaDataController().d(2, vh7Var3, vh7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !rx1Var.w6);
                }
            }
            rx1Var.S5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (vh7Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    vh7Var = (vh7) rx1Var.L6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (vh7Var == null || !vh7Var.O4()) {
                rx1Var.Sc(vh7Var, false);
            } else {
                rx1Var.A5 = vh7Var;
                rx1Var.eb(e38.t1);
            }
            rx1Var.K7();
            rx1Var.zd(0, true);
            rx1Var.Zd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) rx1Var).currentAccount;
            oi9 c = pi9.f(i4).c(rx1Var.n7());
            Activity parentActivity2 = rx1Var.getParentActivity();
            i5 = ((e) rx1Var).currentAccount;
            li9.p0(parentActivity2, i5, rx1Var.j4, c, rx1Var.getResourceProvider(), new x0(this, c, b5));
            return;
        }
        if (i == 14) {
            c8 c8Var = new c8(0, rx1Var.getResourceProvider(), this.a, true, true);
            c8Var.k(qo6.M0(2131753906, null), R.drawable.input_attach, null);
            c8Var.setOnClickListener(new t91(this, b4));
            t7 t7Var = rx1Var.n0;
            r6 r6Var = rx1Var.k0;
            r6Var.a();
            t7Var.U(c8Var, r6Var.m);
            return;
        }
        if (i == 30) {
            rx1Var.getSendMessagesHelper().q0(upa.b("/help", rx1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            rx1Var.getSendMessagesHelper().q0(upa.b("/settings", rx1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            rx1Var.Ma(rx1Var.t8() ? "" : null);
            return;
        }
        if (i == 62) {
            rx1Var.getMessagesController().o4.L(rx1Var.a(), false, true);
            if (rx1Var.getMessagesController().o4.M(rx1Var.a(), true)) {
                return;
            }
            rx1Var.Sd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (rx1Var.f == null || rx1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = rx1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = rx1Var.z8;
            lre.m(user3, z4, userFull != null && userFull.video_calls_available, rx1Var.getParentActivity(), rx1Var.getMessagesController().c2(rx1Var.f.id), rx1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            rx1Var.oc();
            return;
        }
        if (i == 60) {
            if (rx1Var.v4 != null) {
                u2e u2eVar2 = rx1Var.getMessagesController().m4;
                long j10 = rx1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = rx1Var.v4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                u2eVar2.A(i20, j10, true);
                rx1Var.Td();
                rx1Var.fd(false);
                rx1Var.Sd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            u3e.U0(rx1Var);
            return;
        }
        if (i == 65) {
            an.g(rx1Var.i4.link);
            x51.b0(LaunchActivity.R()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: ft1
                public final /* synthetic */ it1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = r2;
                    it1 it1Var = this.b;
                    switch (b32) {
                        case 0:
                            it1Var.b.finishFragment();
                            break;
                        default:
                            rx1 rx1Var2 = it1Var.b;
                            Intent intent = new Intent(rx1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", rx1Var2.i4.link);
                            rx1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (rx1Var.e0.C()) {
                rx1Var.mc(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = rx1Var.getParentActivity();
            i3 = ((e) rx1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = rx1Var.i4;
            krdVar = ((e) rx1Var).resourceProvider;
            h71.o0(parentActivity3, i3, tL_businessChatLink, krdVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.getResourceProvider(), rx1Var.getParentActivity());
            String M0 = qo6.M0(2131752650, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131752651, null);
            alertDialog$Builder.j(qo6.M0(2131745885, null), new ue1(this, (byte) 9));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            rx1Var.showDialog(dfVar);
            TextView textView2 = (TextView) dfVar.d(-1);
            if (textView2 != null) {
                qsd.X(textView2, ord.k7, rx1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!rx1Var.v8() || rx1Var.K6() == null) {
                return;
            }
            an.x1(rx1Var.q1);
            rx1Var.r0.requestLayout();
            n4e n4eVar2 = rx1Var.r0;
            n4eVar2.n();
            n4eVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            a2e n0 = a2e.n0(-rx1Var.q6, 0L);
            n0.H = rx1Var;
            rx1Var.presentFragment(n0);
        } else if (i == 888) {
            rx1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.g1;
            x51.b0(rx1Var).t("No rich message copied", null).j();
        }
    }
}
