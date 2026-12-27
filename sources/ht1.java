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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ht1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ qx1 b;

    public ht1(qx1 qx1Var, Context context) {
        this.b = qx1Var;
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
        bqd bqdVar;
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
        a3e a3eVar;
        qx1 qx1Var = this.b;
        SparseArray[] sparseArrayArr = qx1Var.v6;
        SparseArray[] sparseArrayArr2 = qx1Var.u6;
        SparseArray[] sparseArrayArr3 = qx1Var.t6;
        if (i != -2 && i != 75 && i != -1 && (a3eVar = qx1Var.r0) != null && a3eVar.y > 0.0f) {
            a3eVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (qx1Var.Nd.f) {
                qx1Var.Ua();
                return;
            }
            aVar = ((e) qx1Var).actionBar;
            if (aVar.D()) {
                qx1Var.S5(false);
                return;
            }
            if (qx1Var.k4 == 5 && (qx1Var.R6.isEmpty() || qx1Var.w4 == 0)) {
                qx1Var.Ic();
                return;
            }
            if (qx1Var.k4 == 6 && qx1Var.e0.C()) {
                qx1Var.mc(new Runnable(this) { // from class: et1
                    public final /* synthetic */ ht1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        ht1 ht1Var = this.b;
                        switch (b3) {
                            case 0:
                                ht1Var.b.finishFragment();
                                break;
                            default:
                                qx1 qx1Var2 = ht1Var.b;
                                Intent intent = new Intent(qx1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", qx1Var2.i4.link);
                                qx1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (qx1Var.q5(true, true)) {
                    return;
                }
                qx1Var.finishFragment();
                return;
            }
        }
        byte b3 = 14;
        if (i == 59) {
            if (qx1Var.getUserConfig().e() == qx1Var.q6) {
                qx1Var.getMessagesController().i5(true);
                qx1Var.t1.e(false, true);
                return;
            }
            h1e h1eVar = qx1Var.getMessagesController().m4;
            long j3 = -qx1Var.q6;
            h1eVar.getClass();
            pyc pycVar = new pyc();
            pycVar.channel = h1eVar.getMessagesController().j1(j3);
            pycVar.enabled = false;
            h1eVar.getConnectionsManager().sendRequest(pycVar, new sia(h1eVar, b3));
            h2e.U0(qx1Var);
            return;
        }
        byte b4 = 10;
        hh7 hh7Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (qx1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    hh7 hh7Var2 = (hh7) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) qx1.i7(j4, hh7Var2, arrayList.size() != 1 && ((user2 = qx1Var.f) == null || !user2.self)));
                    j4 = hh7Var2.d1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                an.g(spannableStringBuilder);
                qx1Var.o6();
                qx1Var.R3.j(58, 0L, null);
            }
            qx1Var.S5(false);
            return;
        }
        if (i == 12) {
            if (qx1Var.getParentActivity() != null) {
                qx1Var.a6(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            qx1Var.Ba(true);
            return;
        }
        if (i == 69) {
            qx1Var.fc();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = qx1Var.e;
            if (chat != null) {
                qx1Var.presentFragment(qx1.ra(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = qx1Var.q6;
            if (xg2.p0(qx1Var.e)) {
                i9 = ((e) qx1Var).currentAccount;
                if (xg2.A(i9, qx1Var.e, 24)) {
                    j5 = qx1Var.w4;
                    j2 = qx1Var.q6;
                    long j6 = j5;
                    i8 = ((e) qx1Var).currentAccount;
                    tfb.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) qx1Var).currentAccount;
            tfb.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = qx1Var.q6;
            if (xg2.p0(qx1Var.e)) {
                i7 = ((e) qx1Var).currentAccount;
                if (xg2.A(i7, qx1Var.e, 24)) {
                    j7 = qx1Var.w4;
                    j = qx1Var.q6;
                    long j8 = j7;
                    i6 = ((e) qx1Var).currentAccount;
                    tfb.v(i6, false).z(j8, j, new zp1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) qx1Var).currentAccount;
            tfb.v(i6, false).z(j82, j, new zp1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (qx1Var.fc == null) {
                qx1Var.Mc();
                return;
            } else {
                qx1Var.S7();
                return;
            }
        }
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((hh7) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = qx1Var.C6 > 0;
            qx1Var.K7();
            qx1Var.zd(0, true);
            qx1Var.Zd(false);
            MediaController.d0(qx1Var.getParentActivity(), qx1Var.getAccountInstance(), arrayList2, new ft1(b, this, z));
            return;
        }
        if (i == 13) {
            if (qx1Var.getParentActivity() != null) {
                qx1Var.showDialog(dl.S(qx1Var.getParentActivity(), qx1Var.h, qx1Var.Na).a);
                return;
            }
            return;
        }
        byte b5 = 26;
        if (i == 15 || i == 16 || i == 26) {
            if (qx1Var.getParentActivity() != null) {
                if (i == 15 && xg2.p0(qx1Var.e)) {
                    if (qx1Var.w4 == 0 || (b2 = qx1Var.getMessagesController().b2(Long.valueOf(qx1Var.w4))) == null) {
                        return;
                    }
                    dl.q(qx1Var, -1, b2, qx1Var.e, true, new z21(this, b2, (byte) 17), qx1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = qx1Var.y8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (qx1Var.h != null || (((user = qx1Var.f) == null || nee.D(user) || nee.z(qx1Var.f)) && ((chatFull = qx1Var.y8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    dl.r(qx1Var, i == i2, qx1Var.e, qx1Var.f, qx1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new qi(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                dl.q(qx1Var, -1, qx1Var.f, qx1Var.e, z3, new gt1(this, z3), qx1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (qx1Var.f == null || qx1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = qx1Var.e2;
            if (textView != null && textView.getTag() != null) {
                qx1Var.gc(((Integer) qx1Var.e2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", qx1Var.f.id);
            bundle.putBoolean("addContact", true);
            qx1Var.presentFragment(new sy2(bundle));
            return;
        }
        if (i == 18) {
            qx1Var.Xc(false);
            return;
        }
        if (i == 24) {
            try {
                c57 mediaDataController = qx1Var.getMediaDataController();
                long j9 = qx1Var.f.id;
                Pattern pattern = c57.X1;
                mediaDataController.A0(j9, 0, null);
                return;
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!xg2.N(qx1Var.e)) {
                qx1Var.getNotificationCenter().k(q28.t3, Long.valueOf(qx1Var.q6));
                return;
            }
            fr0 fr0Var = new fr0(qx1Var.q6);
            goc gocVar = qx1Var.W1;
            fr0Var.X = gocVar;
            if (gocVar != null) {
                fr0Var.getMessagesController().I0().b(fr0Var.V, fr0Var.X, new xq0(fr0Var, (byte) 0));
            }
            qx1Var.presentFragment(fr0Var);
            return;
        }
        if (i == 21) {
            int i15 = as9.u1;
            int currentAccount = qx1Var.getCurrentAccount();
            Activity parentActivity = qx1Var.getParentActivity();
            long a = qx1Var.a();
            if (parentActivity != null) {
                as9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    hh7 hh7Var3 = (hh7) sparseArrayArr[i16].valueAt(i17);
                    qx1Var.getMediaDataController().d(2, hh7Var3, hh7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !qx1Var.w6);
                }
            }
            qx1Var.S5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (hh7Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    hh7Var = (hh7) qx1Var.L6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (hh7Var == null || !hh7Var.O4()) {
                qx1Var.Sc(hh7Var, false);
            } else {
                qx1Var.A5 = hh7Var;
                qx1Var.eb(q28.t1);
            }
            qx1Var.K7();
            qx1Var.zd(0, true);
            qx1Var.Zd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) qx1Var).currentAccount;
            ph9 c = qh9.f(i4).c(qx1Var.n7());
            Activity parentActivity2 = qx1Var.getParentActivity();
            i5 = ((e) qx1Var).currentAccount;
            mh9.p0(parentActivity2, i5, qx1Var.j4, c, qx1Var.getResourceProvider(), new x0(this, c, b5));
            return;
        }
        if (i == 14) {
            c8 c8Var = new c8(0, qx1Var.getResourceProvider(), this.a, true, true);
            c8Var.k(oo6.M0(2131753906, null), R.drawable.input_attach, null);
            c8Var.setOnClickListener(new s91(this, b4));
            t7 t7Var = qx1Var.n0;
            r6 r6Var = qx1Var.k0;
            r6Var.a();
            t7Var.U(c8Var, r6Var.m);
            return;
        }
        if (i == 30) {
            qx1Var.getSendMessagesHelper().q0(voa.b("/help", qx1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            qx1Var.getSendMessagesHelper().q0(voa.b("/settings", qx1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            qx1Var.Ma(qx1Var.t8() ? "" : null);
            return;
        }
        if (i == 62) {
            qx1Var.getMessagesController().o4.L(qx1Var.a(), false, true);
            if (qx1Var.getMessagesController().o4.M(qx1Var.a(), true)) {
                return;
            }
            qx1Var.Sd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (qx1Var.f == null || qx1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = qx1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = qx1Var.z8;
            wpe.m(user3, z4, userFull != null && userFull.video_calls_available, qx1Var.getParentActivity(), qx1Var.getMessagesController().c2(qx1Var.f.id), qx1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            qx1Var.oc();
            return;
        }
        if (i == 60) {
            if (qx1Var.v4 != null) {
                h1e h1eVar2 = qx1Var.getMessagesController().m4;
                long j10 = qx1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = qx1Var.v4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                h1eVar2.A(i20, j10, true);
                qx1Var.Td();
                qx1Var.fd(false);
                qx1Var.Sd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            h2e.U0(qx1Var);
            return;
        }
        if (i == 65) {
            an.g(qx1Var.i4.link);
            w51.b0(LaunchActivity.R()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: et1
                public final /* synthetic */ ht1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = r2;
                    ht1 ht1Var = this.b;
                    switch (b32) {
                        case 0:
                            ht1Var.b.finishFragment();
                            break;
                        default:
                            qx1 qx1Var2 = ht1Var.b;
                            Intent intent = new Intent(qx1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", qx1Var2.i4.link);
                            qx1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (qx1Var.e0.C()) {
                qx1Var.mc(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = qx1Var.getParentActivity();
            i3 = ((e) qx1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = qx1Var.i4;
            bqdVar = ((e) qx1Var).resourceProvider;
            g71.o0(parentActivity3, i3, tL_businessChatLink, bqdVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var.getResourceProvider(), qx1Var.getParentActivity());
            String M0 = oo6.M0(2131752650, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131752651, null);
            alertDialog$Builder.j(oo6.M0(2131745885, null), new te1(this, (byte) 9));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            qx1Var.showDialog(dfVar);
            TextView textView2 = (TextView) dfVar.d(-1);
            if (textView2 != null) {
                hrd.X(textView2, fqd.k7, qx1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!qx1Var.v8() || qx1Var.K6() == null) {
                return;
            }
            an.x1(qx1Var.q1);
            qx1Var.r0.requestLayout();
            a3e a3eVar2 = qx1Var.r0;
            a3eVar2.n();
            a3eVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            n0e n0 = n0e.n0(-qx1Var.q6, 0L);
            n0.H = qx1Var;
            qx1Var.presentFragment(n0);
        } else if (i == 888) {
            qx1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.g1;
            w51.b0(qx1Var).t("No rich message copied", null).j();
        }
    }
}
