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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pr1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ bw1 b;

    public pr1(bw1 bw1Var, Context context) {
        this.b = bw1Var;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        int i3;
        rtb rtbVar;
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
        k6c k6cVar;
        bw1 bw1Var = this.b;
        SparseArray[] sparseArrayArr = bw1Var.q6;
        SparseArray[] sparseArrayArr2 = bw1Var.p6;
        SparseArray[] sparseArrayArr3 = bw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (k6cVar = bw1Var.n0) != null && k6cVar.y > 0.0f) {
            k6cVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (bw1Var.wd.f) {
                bw1Var.Ja();
                return;
            }
            aVar = ((e) bw1Var).actionBar;
            if (aVar.B()) {
                bw1Var.L5(false);
                return;
            }
            if (bw1Var.g4 == 5 && (bw1Var.M6.isEmpty() || bw1Var.s4 == 0)) {
                bw1Var.tc();
                return;
            }
            if (bw1Var.g4 == 6 && bw1Var.a0.A()) {
                bw1Var.Xb(new Runnable(this) { // from class: mr1
                    public final /* synthetic */ pr1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        pr1 pr1Var = this.b;
                        switch (b2) {
                            case 0:
                                pr1Var.b.finishFragment();
                                break;
                            default:
                                bw1 bw1Var2 = pr1Var.b;
                                Intent intent = new Intent(bw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", bw1Var2.e4.link);
                                bw1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (bw1Var.j5(true, true)) {
                    return;
                }
                bw1Var.finishFragment();
                return;
            }
        }
        byte b2 = 15;
        if (i == 59) {
            if (bw1Var.getUserConfig().e() == bw1Var.l6) {
                bw1Var.getMessagesController().a5(true);
                bw1Var.p1.e(false, true);
                return;
            }
            p4c p4cVar = bw1Var.getMessagesController().h4;
            long j3 = -bw1Var.l6;
            p4cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = p4cVar.getMessagesController().h1(j3);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            p4cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new hv9(p4cVar, b2));
            q5c.M0(bw1Var);
            return;
        }
        s87 s87Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (bw1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    s87 s87Var2 = (s87) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) bw1.Y6(j4, s87Var2, arrayList.size() != 1 && ((user2 = bw1Var.f) == null || !user2.self)));
                    j4 = s87Var2.Z0();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                ol.g(spannableStringBuilder);
                bw1Var.i6();
                bw1Var.N3.j(58, 0L, null);
            }
            bw1Var.L5(false);
            return;
        }
        if (i == 12) {
            if (bw1Var.getParentActivity() != null) {
                bw1Var.T5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            bw1Var.qa(true);
            return;
        }
        if (i == 69) {
            bw1Var.Rb();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = bw1Var.e;
            if (chat != null) {
                bw1Var.presentFragment(bw1.ga(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        byte b3 = 24;
        if (i == 72) {
            long j5 = bw1Var.l6;
            if (ne2.p0(bw1Var.e)) {
                i9 = ((e) bw1Var).currentAccount;
                if (ne2.A(i9, bw1Var.e, 24)) {
                    j5 = bw1Var.s4;
                    j2 = bw1Var.l6;
                    long j6 = j5;
                    i8 = ((e) bw1Var).currentAccount;
                    b3b.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) bw1Var).currentAccount;
            b3b.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = bw1Var.l6;
            if (ne2.p0(bw1Var.e)) {
                i7 = ((e) bw1Var).currentAccount;
                if (ne2.A(i7, bw1Var.e, 24)) {
                    j7 = bw1Var.s4;
                    j = bw1Var.l6;
                    long j8 = j7;
                    i6 = ((e) bw1Var).currentAccount;
                    b3b.v(i6, false).z(j8, j, new tn1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) bw1Var).currentAccount;
            b3b.v(i6, false).z(j82, j, new tn1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (bw1Var.Qb == null) {
                bw1Var.xc();
                return;
            } else {
                bw1Var.J7();
                return;
            }
        }
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((s87) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = bw1Var.x6 > 0;
            bw1Var.B7();
            bw1Var.gd(0, true);
            bw1Var.Gd(false);
            MediaController.h0(bw1Var.getParentActivity(), bw1Var.getAccountInstance(), arrayList2, new nr1(b, this, z));
            return;
        }
        if (i == 13) {
            if (bw1Var.getParentActivity() != null) {
                bw1Var.showDialog(qj.S(bw1Var.getParentActivity(), bw1Var.h, bw1Var.Da).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (bw1Var.getParentActivity() != null) {
                if (i == 15 && ne2.p0(bw1Var.e)) {
                    if (bw1Var.s4 == 0 || (X1 = bw1Var.getMessagesController().X1(Long.valueOf(bw1Var.s4))) == null) {
                        return;
                    }
                    qj.q(bw1Var, -1, X1, bw1Var.e, true, new f11(this, X1, (byte) 17), bw1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = bw1Var.s8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (bw1Var.h != null || (((user = bw1Var.f) == null || lhc.D(user) || lhc.z(bw1Var.f)) && ((chatFull = bw1Var.s8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    qj.r(bw1Var, i == i2, bw1Var.e, bw1Var.f, bw1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new dh(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                qj.q(bw1Var, -1, bw1Var.f, bw1Var.e, z3, new or1(this, z3), bw1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (bw1Var.f == null || bw1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = bw1Var.a2;
            if (textView != null && textView.getTag() != null) {
                bw1Var.Sb(((Integer) bw1Var.a2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", bw1Var.f.id);
            bundle.putBoolean("addContact", true);
            bw1Var.presentFragment(new yv2(bundle));
            return;
        }
        if (i == 18) {
            bw1Var.Hc(false);
            return;
        }
        if (i == 24) {
            try {
                gw6 mediaDataController = bw1Var.getMediaDataController();
                long j9 = bw1Var.f.id;
                Pattern pattern = gw6.U1;
                mediaDataController.z0(j9, 0, null);
                return;
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!ne2.N(bw1Var.e)) {
                bw1Var.getNotificationCenter().k(ds7.o3, Long.valueOf(bw1Var.l6));
                return;
            }
            ip0 ip0Var = new ip0(bw1Var.l6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = bw1Var.S1;
            ip0Var.U = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                ip0Var.getMessagesController().G0().b(ip0Var.S, ip0Var.U, new zo0(ip0Var, (byte) 0));
            }
            bw1Var.presentFragment(ip0Var);
            return;
        }
        if (i == 21) {
            int i15 = xg9.r1;
            int currentAccount = bw1Var.getCurrentAccount();
            Activity parentActivity = bw1Var.getParentActivity();
            long a = bw1Var.a();
            if (parentActivity != null) {
                xg9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    s87 s87Var3 = (s87) sparseArrayArr[i16].valueAt(i17);
                    bw1Var.getMediaDataController().d(2, s87Var3, s87Var3.F0(), (int) (System.currentTimeMillis() / 1000), !bw1Var.r6);
                }
            }
            bw1Var.L5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (s87Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    s87Var = (s87) bw1Var.G6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (s87Var == null || !s87Var.C4()) {
                bw1Var.Cc(s87Var, false);
            } else {
                bw1Var.v5 = s87Var;
                bw1Var.Ta(ds7.t1);
            }
            bw1Var.B7();
            bw1Var.gd(0, true);
            bw1Var.Gd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) bw1Var).currentAccount;
            j69 c = k69.f(i4).c(bw1Var.d7());
            Activity parentActivity2 = bw1Var.getParentActivity();
            i5 = ((e) bw1Var).currentAccount;
            g69.h0(parentActivity2, i5, bw1Var.f4, c, bw1Var.getResourceProvider(), new y0(this, c, b3));
            return;
        }
        byte b4 = 8;
        if (i == 14) {
            a8 a8Var = new a8(0, bw1Var.getResourceProvider(), this.a, true, true);
            a8Var.j(of6.M0(2131753938, null), R.drawable.input_attach, null);
            a8Var.setOnClickListener(new r91(this, b4));
            r7 r7Var = bw1Var.j0;
            q6 q6Var = bw1Var.g0;
            q6Var.a();
            r7Var.U(a8Var, q6Var.m);
            return;
        }
        if (i == 30) {
            bw1Var.getSendMessagesHelper().q0(ada.b("/help", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            bw1Var.getSendMessagesHelper().q0(ada.b("/settings", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            bw1Var.Ba(bw1Var.i8() ? "" : null);
            return;
        }
        if (i == 62) {
            bw1Var.getMessagesController().j4.J(bw1Var.a(), false, true);
            if (bw1Var.getMessagesController().j4.K(bw1Var.a(), true)) {
                return;
            }
            bw1Var.zd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (bw1Var.f == null || bw1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = bw1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = bw1Var.t8;
            arc.m(user3, z4, userFull != null && userFull.video_calls_available, bw1Var.getParentActivity(), bw1Var.getMessagesController().Y1(bw1Var.f.id), bw1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            bw1Var.Zb();
            return;
        }
        if (i == 60) {
            if (bw1Var.r4 != null) {
                p4c p4cVar2 = bw1Var.getMessagesController().h4;
                long j10 = bw1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = bw1Var.r4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                p4cVar2.z(i20, j10, true);
                bw1Var.Ad();
                bw1Var.Pc(false);
                bw1Var.zd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            q5c.M0(bw1Var);
            return;
        }
        if (i == 65) {
            ol.g(bw1Var.e4.link);
            b41.b0(LaunchActivity.Q()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: mr1
                public final /* synthetic */ pr1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = r2;
                    pr1 pr1Var = this.b;
                    switch (b22) {
                        case 0:
                            pr1Var.b.finishFragment();
                            break;
                        default:
                            bw1 bw1Var2 = pr1Var.b;
                            Intent intent = new Intent(bw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", bw1Var2.e4.link);
                            bw1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (bw1Var.a0.A()) {
                bw1Var.Xb(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = bw1Var.getParentActivity();
            i3 = ((e) bw1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = bw1Var.e4;
            rtbVar = ((e) bw1Var).resourceProvider;
            l51.g0(parentActivity3, i3, tL_businessChatLink, rtbVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.getResourceProvider(), bw1Var.getParentActivity());
            String M0 = of6.M0(2131752680, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.M0(2131752681, null);
            alertDialog$Builder.j(of6.M0(2131746035, null), new re1(this, (byte) 8));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
            bw1Var.showDialog(pdVar);
            TextView textView2 = (TextView) pdVar.c(-1);
            if (textView2 != null) {
                uub.X(textView2, wtb.q7, bw1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!bw1Var.k8() || bw1Var.C6() == null) {
                return;
            }
            ol.u1(bw1Var.m1);
            bw1Var.n0.requestLayout();
            k6c k6cVar2 = bw1Var.n0;
            k6cVar2.n();
            k6cVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            v3c f0 = v3c.f0(-bw1Var.l6, 0L);
            f0.E = bw1Var;
            bw1Var.presentFragment(f0);
        } else if (i == 888) {
            bw1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.d1;
            b41.b0(bw1Var).t("No rich message copied", null).j();
        }
    }
}
