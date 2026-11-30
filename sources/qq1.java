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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qq1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ cv1 b;

    public qq1(cv1 cv1Var, Context context) {
        this.b = cv1Var;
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
        kqb kqbVar;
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
        e3c e3cVar;
        cv1 cv1Var = this.b;
        SparseArray[] sparseArrayArr = cv1Var.q6;
        SparseArray[] sparseArrayArr2 = cv1Var.p6;
        SparseArray[] sparseArrayArr3 = cv1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (e3cVar = cv1Var.n0) != null && e3cVar.y > 0.0f) {
            e3cVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (cv1Var.td.f) {
                cv1Var.Ja();
                return;
            }
            aVar = ((e) cv1Var).actionBar;
            if (aVar.z()) {
                cv1Var.K5(false);
                return;
            }
            if (cv1Var.g4 == 5 && (cv1Var.M6.isEmpty() || cv1Var.s4 == 0)) {
                cv1Var.sc();
                return;
            }
            if (cv1Var.g4 == 6 && cv1Var.a0.B()) {
                cv1Var.Wb(new Runnable(this) { // from class: nq1
                    public final /* synthetic */ qq1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        qq1 qq1Var = this.b;
                        switch (b2) {
                            case 0:
                                qq1Var.b.finishFragment();
                                break;
                            default:
                                cv1 cv1Var2 = qq1Var.b;
                                Intent intent = new Intent(cv1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", cv1Var2.e4.link);
                                cv1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (cv1Var.i5(true, true)) {
                    return;
                }
                cv1Var.finishFragment();
                return;
            }
        }
        byte b2 = 15;
        if (i == 59) {
            if (cv1Var.getUserConfig().e() == cv1Var.l6) {
                cv1Var.getMessagesController().b5(true);
                cv1Var.p1.e(false, true);
                return;
            }
            h1c h1cVar = cv1Var.getMessagesController().h4;
            long j3 = -cv1Var.l6;
            h1cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = h1cVar.getMessagesController().h1(j3);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            h1cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new is9(h1cVar, b2));
            k2c.L0(cv1Var);
            return;
        }
        y57 y57Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (cv1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    y57 y57Var2 = (y57) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) cv1.X6(j4, y57Var2, arrayList.size() != 1 && ((user2 = cv1Var.f) == null || !user2.self)));
                    j4 = y57Var2.Z0();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                gl.g(spannableStringBuilder);
                cv1Var.h6();
                cv1Var.N3.j(58, 0L, null);
            }
            cv1Var.K5(false);
            return;
        }
        if (i == 12) {
            if (cv1Var.getParentActivity() != null) {
                cv1Var.S5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            cv1Var.qa(true);
            return;
        }
        if (i == 69) {
            cv1Var.Qb();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = cv1Var.e;
            if (chat != null) {
                cv1Var.presentFragment(cv1.ga(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        byte b3 = 24;
        if (i == 72) {
            long j5 = cv1Var.l6;
            if (fd2.p0(cv1Var.e)) {
                i9 = ((e) cv1Var).currentAccount;
                if (fd2.A(i9, cv1Var.e, 24)) {
                    j5 = cv1Var.s4;
                    j2 = cv1Var.l6;
                    long j6 = j5;
                    i8 = ((e) cv1Var).currentAccount;
                    wza.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) cv1Var).currentAccount;
            wza.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = cv1Var.l6;
            if (fd2.p0(cv1Var.e)) {
                i7 = ((e) cv1Var).currentAccount;
                if (fd2.A(i7, cv1Var.e, 24)) {
                    j7 = cv1Var.s4;
                    j = cv1Var.l6;
                    long j8 = j7;
                    i6 = ((e) cv1Var).currentAccount;
                    wza.v(i6, false).z(j8, j, new um1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) cv1Var).currentAccount;
            wza.v(i6, false).z(j82, j, new um1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (cv1Var.Nb == null) {
                cv1Var.wc();
                return;
            } else {
                cv1Var.J7();
                return;
            }
        }
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((y57) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = cv1Var.x6 > 0;
            cv1Var.B7();
            cv1Var.fd(0, true);
            cv1Var.Fd(false);
            MediaController.j0(cv1Var.getParentActivity(), cv1Var.getAccountInstance(), arrayList2, new oq1(b, this, z));
            return;
        }
        if (i == 13) {
            if (cv1Var.getParentActivity() != null) {
                cv1Var.showDialog(ij.S(cv1Var.getParentActivity(), cv1Var.h, cv1Var.Ca).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (cv1Var.getParentActivity() != null) {
                if (i == 15 && fd2.p0(cv1Var.e)) {
                    if (cv1Var.s4 == 0 || (X1 = cv1Var.getMessagesController().X1(Long.valueOf(cv1Var.s4))) == null) {
                        return;
                    }
                    ij.q(cv1Var, -1, X1, cv1Var.e, true, new i01(this, X1, (byte) 17), cv1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = cv1Var.r8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (cv1Var.h != null || (((user = cv1Var.f) == null || cec.D(user) || cec.z(cv1Var.f)) && ((chatFull = cv1Var.r8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    ij.r(cv1Var, i == i2, cv1Var.e, cv1Var.f, cv1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new vg(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                ij.q(cv1Var, -1, cv1Var.f, cv1Var.e, z3, new pq1(this, z3), cv1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (cv1Var.f == null || cv1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = cv1Var.a2;
            if (textView != null && textView.getTag() != null) {
                cv1Var.Rb(((Integer) cv1Var.a2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", cv1Var.f.id);
            bundle.putBoolean("addContact", true);
            cv1Var.presentFragment(new lu2(bundle));
            return;
        }
        if (i == 18) {
            cv1Var.Gc(false);
            return;
        }
        if (i == 24) {
            try {
                ot6 mediaDataController = cv1Var.getMediaDataController();
                long j9 = cv1Var.f.id;
                Pattern pattern = ot6.U1;
                mediaDataController.z0(j9, 0, null);
                return;
            } catch (Exception e) {
                yc4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!fd2.N(cv1Var.e)) {
                cv1Var.getNotificationCenter().k(ep7.p3, Long.valueOf(cv1Var.l6));
                return;
            }
            lo0 lo0Var = new lo0(cv1Var.l6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = cv1Var.S1;
            lo0Var.U = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                lo0Var.getMessagesController().G0().b(lo0Var.S, lo0Var.U, new co0(lo0Var, (byte) 0));
            }
            cv1Var.presentFragment(lo0Var);
            return;
        }
        if (i == 21) {
            int i15 = xd9.v1;
            int currentAccount = cv1Var.getCurrentAccount();
            Activity parentActivity = cv1Var.getParentActivity();
            long a = cv1Var.a();
            if (parentActivity != null) {
                xd9.E0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    y57 y57Var3 = (y57) sparseArrayArr[i16].valueAt(i17);
                    cv1Var.getMediaDataController().d(2, y57Var3, y57Var3.F0(), (int) (System.currentTimeMillis() / 1000), !cv1Var.r6);
                }
            }
            cv1Var.K5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (y57Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    y57Var = (y57) cv1Var.G6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (y57Var == null || !y57Var.C4()) {
                cv1Var.Bc(y57Var, false);
            } else {
                cv1Var.v5 = y57Var;
                cv1Var.Ta(ep7.t1);
            }
            cv1Var.B7();
            cv1Var.fd(0, true);
            cv1Var.Fd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) cv1Var).currentAccount;
            i39 c = j39.f(i4).c(cv1Var.d7());
            Activity parentActivity2 = cv1Var.getParentActivity();
            i5 = ((e) cv1Var).currentAccount;
            f39.f0(parentActivity2, i5, cv1Var.f4, c, cv1Var.getResourceProvider(), new y0(this, c, b3));
            return;
        }
        byte b4 = 8;
        if (i == 14) {
            a8 a8Var = new a8(0, cv1Var.getResourceProvider(), this.a, true, true);
            a8Var.j(sc6.M0(2131753938, null), R.drawable.input_attach, null);
            a8Var.setOnClickListener(new t81(this, b4));
            r7 r7Var = cv1Var.j0;
            q6 q6Var = cv1Var.g0;
            q6Var.a();
            r7Var.U(a8Var, q6Var.m);
            return;
        }
        if (i == 30) {
            cv1Var.getSendMessagesHelper().q0(caa.b("/help", cv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            cv1Var.getSendMessagesHelper().q0(caa.b("/settings", cv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            cv1Var.Ba(cv1Var.i8() ? "" : null);
            return;
        }
        if (i == 62) {
            cv1Var.getMessagesController().j4.J(cv1Var.a(), false, true);
            if (cv1Var.getMessagesController().j4.K(cv1Var.a(), true)) {
                return;
            }
            cv1Var.yd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (cv1Var.f == null || cv1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = cv1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = cv1Var.s8;
            pnc.m(user3, z4, userFull != null && userFull.video_calls_available, cv1Var.getParentActivity(), cv1Var.getMessagesController().Y1(cv1Var.f.id), cv1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            cv1Var.Yb();
            return;
        }
        if (i == 60) {
            if (cv1Var.r4 != null) {
                h1c h1cVar2 = cv1Var.getMessagesController().h4;
                long j10 = cv1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = cv1Var.r4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                h1cVar2.z(i20, j10, true);
                cv1Var.zd();
                cv1Var.Oc(false);
                cv1Var.yd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            k2c.L0(cv1Var);
            return;
        }
        if (i == 65) {
            gl.g(cv1Var.e4.link);
            e31.b0(LaunchActivity.Q()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: nq1
                public final /* synthetic */ qq1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = r2;
                    qq1 qq1Var = this.b;
                    switch (b22) {
                        case 0:
                            qq1Var.b.finishFragment();
                            break;
                        default:
                            cv1 cv1Var2 = qq1Var.b;
                            Intent intent = new Intent(cv1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", cv1Var2.e4.link);
                            cv1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (cv1Var.a0.B()) {
                cv1Var.Wb(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = cv1Var.getParentActivity();
            i3 = ((e) cv1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = cv1Var.e4;
            kqbVar = ((e) cv1Var).resourceProvider;
            o41.e0(parentActivity3, i3, tL_businessChatLink, kqbVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var.getResourceProvider(), cv1Var.getParentActivity());
            String M0 = sc6.M0(2131752680, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131752681, null);
            alertDialog$Builder.j(sc6.M0(2131746040, null), new td1(this, (byte) 8));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            cv1Var.showDialog(hdVar);
            TextView textView2 = (TextView) hdVar.c(-1);
            if (textView2 != null) {
                nrb.X(textView2, pqb.q7, cv1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!cv1Var.k8() || cv1Var.B6() == null) {
                return;
            }
            gl.u1(cv1Var.m1);
            cv1Var.n0.requestLayout();
            e3c e3cVar2 = cv1Var.n0;
            e3cVar2.n();
            e3cVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            n0c d0 = n0c.d0(-cv1Var.l6, 0L);
            d0.E = cv1Var;
            cv1Var.presentFragment(d0);
        } else if (i == 888) {
            cv1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.d1;
            e31.b0(cv1Var).t("No rich message copied", null).j();
        }
    }
}
