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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        hvb hvbVar;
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
        z7c z7cVar;
        bw1 bw1Var = this.b;
        SparseArray[] sparseArrayArr = bw1Var.q6;
        SparseArray[] sparseArrayArr2 = bw1Var.p6;
        SparseArray[] sparseArrayArr3 = bw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (z7cVar = bw1Var.n0) != null && z7cVar.y > 0.0f) {
            z7cVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (bw1Var.Bd.f) {
                bw1Var.Ja();
                return;
            }
            aVar = ((e) bw1Var).actionBar;
            if (aVar.C()) {
                bw1Var.L5(false);
                return;
            }
            if (bw1Var.g4 == 5 && (bw1Var.M6.isEmpty() || bw1Var.s4 == 0)) {
                bw1Var.tc();
                return;
            }
            if (bw1Var.g4 == 6 && bw1Var.a0.B()) {
                bw1Var.Yb(new Runnable(this) { // from class: mr1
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
        byte b2 = 17;
        if (i == 59) {
            if (bw1Var.getUserConfig().e() == bw1Var.l6) {
                bw1Var.getMessagesController().c5(true);
                bw1Var.p1.e(false, true);
                return;
            }
            e6c e6cVar = bw1Var.getMessagesController().j4;
            long j3 = -bw1Var.l6;
            e6cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = e6cVar.getMessagesController().h1(j3);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            e6cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new lt9(e6cVar, b2));
            f7c.M0(bw1Var);
            return;
        }
        e97 e97Var = null;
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
                    e97 e97Var2 = (e97) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) bw1.Y6(j4, e97Var2, arrayList.size() != 1 && ((user2 = bw1Var.f) == null || !user2.self)));
                    j4 = e97Var2.a1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                pl.g(spannableStringBuilder);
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
            bw1Var.Sb();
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
                    o4b.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) bw1Var).currentAccount;
            o4b.v(i8, false).h0(j62, j2, false, false);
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
                    o4b.v(i6, false).z(j8, j, new go1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) bw1Var).currentAccount;
            o4b.v(i6, false).z(j82, j, new go1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (bw1Var.Vb == null) {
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
                    arrayList2.add((e97) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = bw1Var.x6 > 0;
            bw1Var.B7();
            bw1Var.hd(0, true);
            bw1Var.Hd(false);
            MediaController.i0(bw1Var.getParentActivity(), bw1Var.getAccountInstance(), arrayList2, new nr1(b, this, z));
            return;
        }
        if (i == 13) {
            if (bw1Var.getParentActivity() != null) {
                bw1Var.showDialog(rj.S(bw1Var.getParentActivity(), bw1Var.h, bw1Var.Da).a);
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
                    rj.q(bw1Var, -1, X1, bw1Var.e, true, new g11(this, X1, (byte) 17), bw1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = bw1Var.s8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (bw1Var.h != null || (((user = bw1Var.f) == null || bjc.D(user) || bjc.z(bw1Var.f)) && ((chatFull = bw1Var.s8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    rj.r(bw1Var, i == i2, bw1Var.e, bw1Var.f, bw1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new eh(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                rj.q(bw1Var, -1, bw1Var.f, bw1Var.e, z3, new or1(this, z3), bw1Var.getResourceProvider());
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
                bw1Var.Tb(((Integer) bw1Var.a2.getTag()).intValue(), null);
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
                sw6 mediaDataController = bw1Var.getMediaDataController();
                long j9 = bw1Var.f.id;
                Pattern pattern = sw6.U1;
                mediaDataController.z0(j9, 0, null);
                return;
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!ne2.N(bw1Var.e)) {
                bw1Var.getNotificationCenter().k(rt7.q3, Long.valueOf(bw1Var.l6));
                return;
            }
            jp0 jp0Var = new jp0(bw1Var.l6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = bw1Var.S1;
            jp0Var.U = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                jp0Var.getMessagesController().G0().b(jp0Var.S, jp0Var.U, new ap0(jp0Var, (byte) 0));
            }
            bw1Var.presentFragment(jp0Var);
            return;
        }
        if (i == 21) {
            int i15 = di9.r1;
            int currentAccount = bw1Var.getCurrentAccount();
            Activity parentActivity = bw1Var.getParentActivity();
            long a = bw1Var.a();
            if (parentActivity != null) {
                di9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    e97 e97Var3 = (e97) sparseArrayArr[i16].valueAt(i17);
                    bw1Var.getMediaDataController().d(2, e97Var3, e97Var3.F0(), (int) (System.currentTimeMillis() / 1000), !bw1Var.r6);
                }
            }
            bw1Var.L5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (e97Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    e97Var = (e97) bw1Var.G6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (e97Var == null || !e97Var.D4()) {
                bw1Var.Cc(e97Var, false);
            } else {
                bw1Var.v5 = e97Var;
                bw1Var.Ta(rt7.t1);
            }
            bw1Var.B7();
            bw1Var.hd(0, true);
            bw1Var.Hd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) bw1Var).currentAccount;
            t79 c = u79.f(i4).c(bw1Var.d7());
            Activity parentActivity2 = bw1Var.getParentActivity();
            i5 = ((e) bw1Var).currentAccount;
            q79.h0(parentActivity2, i5, bw1Var.f4, c, bw1Var.getResourceProvider(), new y0(this, c, b3));
            return;
        }
        byte b4 = 8;
        if (i == 14) {
            b8 b8Var = new b8(0, bw1Var.getResourceProvider(), this.a, true, true);
            b8Var.j(ag6.M0(2131753938, null), R.drawable.input_attach, null);
            b8Var.setOnClickListener(new s91(this, b4));
            s7 s7Var = bw1Var.j0;
            q6 q6Var = bw1Var.g0;
            q6Var.a();
            s7Var.U(b8Var, q6Var.m);
            return;
        }
        if (i == 30) {
            bw1Var.getSendMessagesHelper().q0(iea.b("/help", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            bw1Var.getSendMessagesHelper().q0(iea.b("/settings", bw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            bw1Var.Ba(bw1Var.i8() ? "" : null);
            return;
        }
        if (i == 62) {
            bw1Var.getMessagesController().l4.K(bw1Var.a(), false, true);
            if (bw1Var.getMessagesController().l4.L(bw1Var.a(), true)) {
                return;
            }
            bw1Var.Ad(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (bw1Var.f == null || bw1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = bw1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = bw1Var.t8;
            psc.m(user3, z4, userFull != null && userFull.video_calls_available, bw1Var.getParentActivity(), bw1Var.getMessagesController().Y1(bw1Var.f.id), bw1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            bw1Var.ac();
            return;
        }
        if (i == 60) {
            if (bw1Var.r4 != null) {
                e6c e6cVar2 = bw1Var.getMessagesController().j4;
                long j10 = bw1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = bw1Var.r4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                e6cVar2.z(i20, j10, true);
                bw1Var.Bd();
                bw1Var.Pc(false);
                bw1Var.Ad(true);
                return;
            }
            return;
        }
        if (i == 61) {
            f7c.M0(bw1Var);
            return;
        }
        if (i == 65) {
            pl.g(bw1Var.e4.link);
            c41.b0(LaunchActivity.Q()).k(false).j();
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
            if (bw1Var.a0.B()) {
                bw1Var.Yb(runnable);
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
            hvbVar = ((e) bw1Var).resourceProvider;
            m51.g0(parentActivity3, i3, tL_businessChatLink, hvbVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.getResourceProvider(), bw1Var.getParentActivity());
            String M0 = ag6.M0(2131752680, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131752681, null);
            alertDialog$Builder.j(ag6.M0(2131745995, null), new se1(this, (byte) 8));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            bw1Var.showDialog(qdVar);
            TextView textView2 = (TextView) qdVar.c(-1);
            if (textView2 != null) {
                jwb.X(textView2, lvb.q7, bw1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!bw1Var.k8() || bw1Var.C6() == null) {
                return;
            }
            pl.v1(bw1Var.m1);
            bw1Var.n0.requestLayout();
            z7c z7cVar2 = bw1Var.n0;
            z7cVar2.n();
            z7cVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            k5c f0 = k5c.f0(-bw1Var.l6, 0L);
            f0.E = bw1Var;
            bw1Var.presentFragment(f0);
        } else if (i == 888) {
            bw1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.d1;
            c41.b0(bw1Var).t("No rich message copied", null).j();
        }
    }
}
