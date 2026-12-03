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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qr1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ cw1 b;

    public qr1(cw1 cw1Var, Context context) {
        this.b = cw1Var;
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
        stb stbVar;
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
        l6c l6cVar;
        cw1 cw1Var = this.b;
        SparseArray[] sparseArrayArr = cw1Var.q6;
        SparseArray[] sparseArrayArr2 = cw1Var.p6;
        SparseArray[] sparseArrayArr3 = cw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (l6cVar = cw1Var.n0) != null && l6cVar.y > 0.0f) {
            l6cVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (cw1Var.wd.f) {
                cw1Var.Ja();
                return;
            }
            aVar = ((e) cw1Var).actionBar;
            if (aVar.B()) {
                cw1Var.L5(false);
                return;
            }
            if (cw1Var.g4 == 5 && (cw1Var.M6.isEmpty() || cw1Var.s4 == 0)) {
                cw1Var.sc();
                return;
            }
            if (cw1Var.g4 == 6 && cw1Var.a0.A()) {
                cw1Var.Xb(new Runnable(this) { // from class: nr1
                    public final /* synthetic */ qr1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        qr1 qr1Var = this.b;
                        switch (b2) {
                            case 0:
                                qr1Var.b.finishFragment();
                                break;
                            default:
                                cw1 cw1Var2 = qr1Var.b;
                                Intent intent = new Intent(cw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", cw1Var2.e4.link);
                                cw1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (cw1Var.j5(true, true)) {
                    return;
                }
                cw1Var.finishFragment();
                return;
            }
        }
        byte b2 = 15;
        if (i == 59) {
            if (cw1Var.getUserConfig().e() == cw1Var.l6) {
                cw1Var.getMessagesController().c5(true);
                cw1Var.p1.e(false, true);
                return;
            }
            q4c q4cVar = cw1Var.getMessagesController().j4;
            long j3 = -cw1Var.l6;
            q4cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = q4cVar.getMessagesController().h1(j3);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            q4cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new iv9(q4cVar, b2));
            r5c.M0(cw1Var);
            return;
        }
        u87 u87Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (cw1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    u87 u87Var2 = (u87) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) cw1.Y6(j4, u87Var2, arrayList.size() != 1 && ((user2 = cw1Var.f) == null || !user2.self)));
                    j4 = u87Var2.a1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                pl.g(spannableStringBuilder);
                cw1Var.i6();
                cw1Var.N3.j(58, 0L, null);
            }
            cw1Var.L5(false);
            return;
        }
        if (i == 12) {
            if (cw1Var.getParentActivity() != null) {
                cw1Var.T5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            cw1Var.qa(true);
            return;
        }
        if (i == 69) {
            cw1Var.Rb();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = cw1Var.e;
            if (chat != null) {
                cw1Var.presentFragment(cw1.ga(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        byte b3 = 24;
        if (i == 72) {
            long j5 = cw1Var.l6;
            if (oe2.p0(cw1Var.e)) {
                i9 = ((e) cw1Var).currentAccount;
                if (oe2.A(i9, cw1Var.e, 24)) {
                    j5 = cw1Var.s4;
                    j2 = cw1Var.l6;
                    long j6 = j5;
                    i8 = ((e) cw1Var).currentAccount;
                    c3b.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) cw1Var).currentAccount;
            c3b.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = cw1Var.l6;
            if (oe2.p0(cw1Var.e)) {
                i7 = ((e) cw1Var).currentAccount;
                if (oe2.A(i7, cw1Var.e, 24)) {
                    j7 = cw1Var.s4;
                    j = cw1Var.l6;
                    long j8 = j7;
                    i6 = ((e) cw1Var).currentAccount;
                    c3b.v(i6, false).z(j8, j, new un1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) cw1Var).currentAccount;
            c3b.v(i6, false).z(j82, j, new un1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (cw1Var.Qb == null) {
                cw1Var.wc();
                return;
            } else {
                cw1Var.J7();
                return;
            }
        }
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((u87) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = cw1Var.x6 > 0;
            cw1Var.B7();
            cw1Var.gd(0, true);
            cw1Var.Gd(false);
            MediaController.i0(cw1Var.getParentActivity(), cw1Var.getAccountInstance(), arrayList2, new or1(b, this, z));
            return;
        }
        if (i == 13) {
            if (cw1Var.getParentActivity() != null) {
                cw1Var.showDialog(rj.S(cw1Var.getParentActivity(), cw1Var.h, cw1Var.Da).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (cw1Var.getParentActivity() != null) {
                if (i == 15 && oe2.p0(cw1Var.e)) {
                    if (cw1Var.s4 == 0 || (X1 = cw1Var.getMessagesController().X1(Long.valueOf(cw1Var.s4))) == null) {
                        return;
                    }
                    rj.q(cw1Var, -1, X1, cw1Var.e, true, new g11(this, X1, (byte) 17), cw1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = cw1Var.s8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (cw1Var.h != null || (((user = cw1Var.f) == null || mhc.D(user) || mhc.z(cw1Var.f)) && ((chatFull = cw1Var.s8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    rj.r(cw1Var, i == i2, cw1Var.e, cw1Var.f, cw1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new eh(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                rj.q(cw1Var, -1, cw1Var.f, cw1Var.e, z3, new pr1(this, z3), cw1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (cw1Var.f == null || cw1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = cw1Var.a2;
            if (textView != null && textView.getTag() != null) {
                cw1Var.Sb(((Integer) cw1Var.a2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", cw1Var.f.id);
            bundle.putBoolean("addContact", true);
            cw1Var.presentFragment(new zv2(bundle));
            return;
        }
        if (i == 18) {
            cw1Var.Gc(false);
            return;
        }
        if (i == 24) {
            try {
                iw6 mediaDataController = cw1Var.getMediaDataController();
                long j9 = cw1Var.f.id;
                Pattern pattern = iw6.U1;
                mediaDataController.z0(j9, 0, null);
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!oe2.N(cw1Var.e)) {
                cw1Var.getNotificationCenter().k(es7.o3, Long.valueOf(cw1Var.l6));
                return;
            }
            jp0 jp0Var = new jp0(cw1Var.l6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = cw1Var.S1;
            jp0Var.U = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                jp0Var.getMessagesController().G0().b(jp0Var.S, jp0Var.U, new ap0(jp0Var, (byte) 0));
            }
            cw1Var.presentFragment(jp0Var);
            return;
        }
        if (i == 21) {
            int i15 = yg9.r1;
            int currentAccount = cw1Var.getCurrentAccount();
            Activity parentActivity = cw1Var.getParentActivity();
            long a = cw1Var.a();
            if (parentActivity != null) {
                yg9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    u87 u87Var3 = (u87) sparseArrayArr[i16].valueAt(i17);
                    cw1Var.getMediaDataController().d(2, u87Var3, u87Var3.F0(), (int) (System.currentTimeMillis() / 1000), !cw1Var.r6);
                }
            }
            cw1Var.L5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (u87Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    u87Var = (u87) cw1Var.G6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (u87Var == null || !u87Var.D4()) {
                cw1Var.Bc(u87Var, false);
            } else {
                cw1Var.v5 = u87Var;
                cw1Var.Ta(es7.t1);
            }
            cw1Var.B7();
            cw1Var.gd(0, true);
            cw1Var.Gd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) cw1Var).currentAccount;
            k69 c = l69.f(i4).c(cw1Var.d7());
            Activity parentActivity2 = cw1Var.getParentActivity();
            i5 = ((e) cw1Var).currentAccount;
            h69.h0(parentActivity2, i5, cw1Var.f4, c, cw1Var.getResourceProvider(), new y0(this, c, b3));
            return;
        }
        byte b4 = 8;
        if (i == 14) {
            a8 a8Var = new a8(0, cw1Var.getResourceProvider(), this.a, true, true);
            a8Var.j(qf6.M0(2131753938, null), R.drawable.input_attach, null);
            a8Var.setOnClickListener(new s91(this, b4));
            r7 r7Var = cw1Var.j0;
            q6 q6Var = cw1Var.g0;
            q6Var.a();
            r7Var.U(a8Var, q6Var.m);
            return;
        }
        if (i == 30) {
            cw1Var.getSendMessagesHelper().q0(bda.b("/help", cw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            cw1Var.getSendMessagesHelper().q0(bda.b("/settings", cw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            cw1Var.Ba(cw1Var.i8() ? "" : null);
            return;
        }
        if (i == 62) {
            cw1Var.getMessagesController().l4.J(cw1Var.a(), false, true);
            if (cw1Var.getMessagesController().l4.K(cw1Var.a(), true)) {
                return;
            }
            cw1Var.zd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (cw1Var.f == null || cw1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = cw1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = cw1Var.t8;
            brc.m(user3, z4, userFull != null && userFull.video_calls_available, cw1Var.getParentActivity(), cw1Var.getMessagesController().Y1(cw1Var.f.id), cw1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            cw1Var.Zb();
            return;
        }
        if (i == 60) {
            if (cw1Var.r4 != null) {
                q4c q4cVar2 = cw1Var.getMessagesController().j4;
                long j10 = cw1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = cw1Var.r4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                q4cVar2.z(i20, j10, true);
                cw1Var.Ad();
                cw1Var.Oc(false);
                cw1Var.zd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            r5c.M0(cw1Var);
            return;
        }
        if (i == 65) {
            pl.g(cw1Var.e4.link);
            c41.b0(LaunchActivity.Q()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: nr1
                public final /* synthetic */ qr1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = r2;
                    qr1 qr1Var = this.b;
                    switch (b22) {
                        case 0:
                            qr1Var.b.finishFragment();
                            break;
                        default:
                            cw1 cw1Var2 = qr1Var.b;
                            Intent intent = new Intent(cw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", cw1Var2.e4.link);
                            cw1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (cw1Var.a0.A()) {
                cw1Var.Xb(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = cw1Var.getParentActivity();
            i3 = ((e) cw1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = cw1Var.e4;
            stbVar = ((e) cw1Var).resourceProvider;
            m51.g0(parentActivity3, i3, tL_businessChatLink, stbVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var.getResourceProvider(), cw1Var.getParentActivity());
            String M0 = qf6.M0(2131752680, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131752681, null);
            alertDialog$Builder.j(qf6.M0(2131746035, null), new se1(this, (byte) 8));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            cw1Var.showDialog(qdVar);
            TextView textView2 = (TextView) qdVar.c(-1);
            if (textView2 != null) {
                uub.X(textView2, wtb.q7, cw1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!cw1Var.k8() || cw1Var.C6() == null) {
                return;
            }
            pl.v1(cw1Var.m1);
            cw1Var.n0.requestLayout();
            l6c l6cVar2 = cw1Var.n0;
            l6cVar2.n();
            l6cVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            w3c f0 = w3c.f0(-cw1Var.l6, 0L);
            f0.E = cw1Var;
            cw1Var.presentFragment(f0);
        } else if (i == 888) {
            cw1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.d1;
            c41.b0(cw1Var).t("No rich message copied", null).j();
        }
    }
}
