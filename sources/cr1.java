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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class cr1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ov1 b;

    public cr1(ov1 ov1Var, Context context) {
        this.b = ov1Var;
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
        atb atbVar;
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
        s5c s5cVar;
        ov1 ov1Var = this.b;
        SparseArray[] sparseArrayArr = ov1Var.q6;
        SparseArray[] sparseArrayArr2 = ov1Var.p6;
        SparseArray[] sparseArrayArr3 = ov1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (s5cVar = ov1Var.n0) != null && s5cVar.y > 0.0f) {
            s5cVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (ov1Var.wd.f) {
                ov1Var.Ja();
                return;
            }
            aVar = ((e) ov1Var).actionBar;
            if (aVar.C()) {
                ov1Var.L5(false);
                return;
            }
            if (ov1Var.g4 == 5 && (ov1Var.M6.isEmpty() || ov1Var.s4 == 0)) {
                ov1Var.sc();
                return;
            }
            if (ov1Var.g4 == 6 && ov1Var.a0.B()) {
                ov1Var.Xb(new Runnable(this) { // from class: zq1
                    public final /* synthetic */ cr1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        cr1 cr1Var = this.b;
                        switch (b2) {
                            case 0:
                                cr1Var.b.finishFragment();
                                break;
                            default:
                                ov1 ov1Var2 = cr1Var.b;
                                Intent intent = new Intent(ov1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", ov1Var2.e4.link);
                                ov1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (ov1Var.j5(true, true)) {
                    return;
                }
                ov1Var.finishFragment();
                return;
            }
        }
        byte b2 = 15;
        if (i == 59) {
            if (ov1Var.getUserConfig().e() == ov1Var.l6) {
                ov1Var.getMessagesController().b5(true);
                ov1Var.p1.e(false, true);
                return;
            }
            x3c x3cVar = ov1Var.getMessagesController().h4;
            long j3 = -ov1Var.l6;
            x3cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = x3cVar.getMessagesController().h1(j3);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            x3cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new su9(x3cVar, b2));
            y4c.M0(ov1Var);
            return;
        }
        z77 z77Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (ov1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    z77 z77Var2 = (z77) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) ov1.Y6(j4, z77Var2, arrayList.size() != 1 && ((user2 = ov1Var.f) == null || !user2.self)));
                    j4 = z77Var2.Z0();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                gl.g(spannableStringBuilder);
                ov1Var.i6();
                ov1Var.N3.j(58, 0L, null);
            }
            ov1Var.L5(false);
            return;
        }
        if (i == 12) {
            if (ov1Var.getParentActivity() != null) {
                ov1Var.T5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            ov1Var.qa(true);
            return;
        }
        if (i == 69) {
            ov1Var.Rb();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = ov1Var.e;
            if (chat != null) {
                ov1Var.presentFragment(ov1.ga(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        byte b3 = 24;
        if (i == 72) {
            long j5 = ov1Var.l6;
            if (ae2.p0(ov1Var.e)) {
                i9 = ((e) ov1Var).currentAccount;
                if (ae2.A(i9, ov1Var.e, 24)) {
                    j5 = ov1Var.s4;
                    j2 = ov1Var.l6;
                    long j6 = j5;
                    i8 = ((e) ov1Var).currentAccount;
                    j2b.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) ov1Var).currentAccount;
            j2b.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = ov1Var.l6;
            if (ae2.p0(ov1Var.e)) {
                i7 = ((e) ov1Var).currentAccount;
                if (ae2.A(i7, ov1Var.e, 24)) {
                    j7 = ov1Var.s4;
                    j = ov1Var.l6;
                    long j8 = j7;
                    i6 = ((e) ov1Var).currentAccount;
                    j2b.v(i6, false).z(j8, j, new gn1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) ov1Var).currentAccount;
            j2b.v(i6, false).z(j82, j, new gn1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (ov1Var.Qb == null) {
                ov1Var.wc();
                return;
            } else {
                ov1Var.J7();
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
            boolean z = ov1Var.x6 > 0;
            ov1Var.B7();
            ov1Var.fd(0, true);
            ov1Var.Fd(false);
            MediaController.i0(ov1Var.getParentActivity(), ov1Var.getAccountInstance(), arrayList2, new ar1(b, this, z));
            return;
        }
        if (i == 13) {
            if (ov1Var.getParentActivity() != null) {
                ov1Var.showDialog(ij.S(ov1Var.getParentActivity(), ov1Var.h, ov1Var.Da).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (ov1Var.getParentActivity() != null) {
                if (i == 15 && ae2.p0(ov1Var.e)) {
                    if (ov1Var.s4 == 0 || (X1 = ov1Var.getMessagesController().X1(Long.valueOf(ov1Var.s4))) == null) {
                        return;
                    }
                    ij.q(ov1Var, -1, X1, ov1Var.e, true, new t01(this, X1, (byte) 17), ov1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = ov1Var.s8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (ov1Var.h != null || (((user = ov1Var.f) == null || rgc.D(user) || rgc.z(ov1Var.f)) && ((chatFull = ov1Var.s8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    ij.r(ov1Var, i == i2, ov1Var.e, ov1Var.f, ov1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new vg(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                ij.q(ov1Var, -1, ov1Var.f, ov1Var.e, z3, new br1(this, z3), ov1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (ov1Var.f == null || ov1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = ov1Var.a2;
            if (textView != null && textView.getTag() != null) {
                ov1Var.Sb(((Integer) ov1Var.a2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", ov1Var.f.id);
            bundle.putBoolean("addContact", true);
            ov1Var.presentFragment(new fv2(bundle));
            return;
        }
        if (i == 18) {
            ov1Var.Gc(false);
            return;
        }
        if (i == 24) {
            try {
                nv6 mediaDataController = ov1Var.getMediaDataController();
                long j9 = ov1Var.f.id;
                Pattern pattern = nv6.U1;
                mediaDataController.z0(j9, 0, null);
                return;
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!ae2.N(ov1Var.e)) {
                ov1Var.getNotificationCenter().k(or7.o3, Long.valueOf(ov1Var.l6));
                return;
            }
            wo0 wo0Var = new wo0(ov1Var.l6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ov1Var.S1;
            wo0Var.U = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                wo0Var.getMessagesController().G0().b(wo0Var.S, wo0Var.U, new no0(wo0Var, (byte) 0));
            }
            ov1Var.presentFragment(wo0Var);
            return;
        }
        if (i == 21) {
            int i15 = ig9.r1;
            int currentAccount = ov1Var.getCurrentAccount();
            Activity parentActivity = ov1Var.getParentActivity();
            long a = ov1Var.a();
            if (parentActivity != null) {
                ig9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    z77 z77Var3 = (z77) sparseArrayArr[i16].valueAt(i17);
                    ov1Var.getMediaDataController().d(2, z77Var3, z77Var3.F0(), (int) (System.currentTimeMillis() / 1000), !ov1Var.r6);
                }
            }
            ov1Var.L5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (z77Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    z77Var = (z77) ov1Var.G6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (z77Var == null || !z77Var.C4()) {
                ov1Var.Bc(z77Var, false);
            } else {
                ov1Var.v5 = z77Var;
                ov1Var.Ta(or7.t1);
            }
            ov1Var.B7();
            ov1Var.fd(0, true);
            ov1Var.Fd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) ov1Var).currentAccount;
            s59 c = t59.f(i4).c(ov1Var.d7());
            Activity parentActivity2 = ov1Var.getParentActivity();
            i5 = ((e) ov1Var).currentAccount;
            p59.h0(parentActivity2, i5, ov1Var.f4, c, ov1Var.getResourceProvider(), new y0(this, c, b3));
            return;
        }
        byte b4 = 8;
        if (i == 14) {
            a8 a8Var = new a8(0, ov1Var.getResourceProvider(), this.a, true, true);
            a8Var.j(ue6.M0(2131753938, null), R.drawable.input_attach, null);
            a8Var.setOnClickListener(new f91(this, b4));
            r7 r7Var = ov1Var.j0;
            q6 q6Var = ov1Var.g0;
            q6Var.a();
            r7Var.U(a8Var, q6Var.m);
            return;
        }
        if (i == 30) {
            ov1Var.getSendMessagesHelper().q0(mca.b("/help", ov1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            ov1Var.getSendMessagesHelper().q0(mca.b("/settings", ov1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            ov1Var.Ba(ov1Var.i8() ? "" : null);
            return;
        }
        if (i == 62) {
            ov1Var.getMessagesController().j4.J(ov1Var.a(), false, true);
            if (ov1Var.getMessagesController().j4.K(ov1Var.a(), true)) {
                return;
            }
            ov1Var.yd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (ov1Var.f == null || ov1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = ov1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = ov1Var.t8;
            gqc.m(user3, z4, userFull != null && userFull.video_calls_available, ov1Var.getParentActivity(), ov1Var.getMessagesController().Y1(ov1Var.f.id), ov1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            ov1Var.Zb();
            return;
        }
        if (i == 60) {
            if (ov1Var.r4 != null) {
                x3c x3cVar2 = ov1Var.getMessagesController().h4;
                long j10 = ov1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = ov1Var.r4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                x3cVar2.z(i20, j10, true);
                ov1Var.zd();
                ov1Var.Oc(false);
                ov1Var.yd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            y4c.M0(ov1Var);
            return;
        }
        if (i == 65) {
            gl.g(ov1Var.e4.link);
            p31.b0(LaunchActivity.Q()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: zq1
                public final /* synthetic */ cr1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = r2;
                    cr1 cr1Var = this.b;
                    switch (b22) {
                        case 0:
                            cr1Var.b.finishFragment();
                            break;
                        default:
                            ov1 ov1Var2 = cr1Var.b;
                            Intent intent = new Intent(ov1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", ov1Var2.e4.link);
                            ov1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (ov1Var.a0.B()) {
                ov1Var.Xb(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = ov1Var.getParentActivity();
            i3 = ((e) ov1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = ov1Var.e4;
            atbVar = ((e) ov1Var).resourceProvider;
            z41.g0(parentActivity3, i3, tL_businessChatLink, atbVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.getResourceProvider(), ov1Var.getParentActivity());
            String M0 = ue6.M0(2131752680, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131752681, null);
            alertDialog$Builder.j(ue6.M0(2131746035, null), new fe1(this, (byte) 8));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            ov1Var.showDialog(hdVar);
            TextView textView2 = (TextView) hdVar.c(-1);
            if (textView2 != null) {
                cub.X(textView2, etb.q7, ov1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!ov1Var.k8() || ov1Var.C6() == null) {
                return;
            }
            gl.u1(ov1Var.m1);
            ov1Var.n0.requestLayout();
            s5c s5cVar2 = ov1Var.n0;
            s5cVar2.n();
            s5cVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            d3c f0 = d3c.f0(-ov1Var.l6, 0L);
            f0.E = ov1Var;
            ov1Var.presentFragment(f0);
        } else if (i == 888) {
            ov1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.d1;
            p31.b0(ov1Var).t("No rich message copied", null).j();
        }
    }
}
