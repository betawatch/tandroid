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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class as1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ kw1 b;

    public as1(kw1 kw1Var, Context context) {
        this.b = kw1Var;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d6
    public final void b(int i) {
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        int i2;
        iwb iwbVar;
        int i3;
        int i4;
        long j;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        TLRPC.User user2;
        a aVar;
        z8c z8cVar;
        kw1 kw1Var = this.b;
        SparseArray[] sparseArrayArr = kw1Var.q6;
        SparseArray[] sparseArrayArr2 = kw1Var.p6;
        SparseArray[] sparseArrayArr3 = kw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (z8cVar = kw1Var.n0) != null && z8cVar.y > 0.0f) {
            z8cVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (kw1Var.Bd.f) {
                kw1Var.Ja();
                return;
            }
            aVar = ((e) kw1Var).actionBar;
            if (aVar.C()) {
                kw1Var.L5(false);
                return;
            }
            if (kw1Var.g4 == 5 && (kw1Var.M6.isEmpty() || kw1Var.s4 == 0)) {
                kw1Var.uc();
                return;
            }
            if (kw1Var.g4 == 6 && kw1Var.a0.B()) {
                kw1Var.Yb(new Runnable(this) { // from class: xr1
                    public final /* synthetic */ as1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        as1 as1Var = this.b;
                        switch (b2) {
                            case 0:
                                as1Var.b.finishFragment();
                                break;
                            default:
                                kw1 kw1Var2 = as1Var.b;
                                Intent intent = new Intent(kw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", kw1Var2.e4.link);
                                kw1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (kw1Var.j5(true, true)) {
                    return;
                }
                kw1Var.finishFragment();
                return;
            }
        }
        byte b2 = 16;
        if (i == 59) {
            if (kw1Var.getUserConfig().e() == kw1Var.l6) {
                kw1Var.getMessagesController().c5(true);
                kw1Var.p1.e(false, true);
                return;
            }
            f7c f7cVar = kw1Var.getMessagesController().j4;
            long j3 = -kw1Var.l6;
            f7cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = f7cVar.getMessagesController().h1(j3);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            f7cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new uu9(f7cVar, b2));
            f8c.M0(kw1Var);
            return;
        }
        pa7 pa7Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i9 = 1; i9 >= 0; i9--) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                }
                if (kw1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    pa7 pa7Var2 = (pa7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) kw1.Y6(j4, pa7Var2, arrayList.size() != 1 && ((user2 = kw1Var.f) == null || !user2.self)));
                    j4 = pa7Var2.a1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                bm.g(spannableStringBuilder);
                kw1Var.i6();
                kw1Var.N3.j(58, 0L, null);
            }
            kw1Var.L5(false);
            return;
        }
        if (i == 12) {
            if (kw1Var.getParentActivity() != null) {
                kw1Var.T5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            kw1Var.qa(true);
            return;
        }
        if (i == 69) {
            kw1Var.Sb();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = kw1Var.e;
            if (chat != null) {
                kw1Var.presentFragment(kw1.ga(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = kw1Var.l6;
            if (we2.p0(kw1Var.e)) {
                i8 = ((e) kw1Var).currentAccount;
                if (we2.A(i8, kw1Var.e, 24)) {
                    j5 = kw1Var.s4;
                    j2 = kw1Var.l6;
                    long j6 = j5;
                    i7 = ((e) kw1Var).currentAccount;
                    s5b.v(i7, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i7 = ((e) kw1Var).currentAccount;
            s5b.v(i7, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = kw1Var.l6;
            if (we2.p0(kw1Var.e)) {
                i6 = ((e) kw1Var).currentAccount;
                if (we2.A(i6, kw1Var.e, 24)) {
                    j7 = kw1Var.s4;
                    j = kw1Var.l6;
                    long j8 = j7;
                    i5 = ((e) kw1Var).currentAccount;
                    s5b.v(i5, false).z(j8, j, new ro1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i5 = ((e) kw1Var).currentAccount;
            s5b.v(i5, false).z(j82, j, new ro1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (kw1Var.Vb == null) {
                kw1Var.yc();
                return;
            } else {
                kw1Var.J7();
                return;
            }
        }
        byte b3 = 25;
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i12 = 1; i12 >= 0; i12--) {
                for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                    arrayList2.add((pa7) sparseArrayArr3[i12].valueAt(i13));
                }
                sparseArrayArr3[i12].clear();
                sparseArrayArr2[i12].clear();
                sparseArrayArr[i12].clear();
            }
            boolean z = kw1Var.x6 > 0;
            kw1Var.B7();
            kw1Var.id(0, true);
            kw1Var.Id(false);
            MediaController.i0(kw1Var.getParentActivity(), kw1Var.getAccountInstance(), arrayList2, new yr1(b, this, z));
            return;
        }
        if (i == 13) {
            if (kw1Var.getParentActivity() != null) {
                kw1Var.showDialog(dk.S(kw1Var.getParentActivity(), kw1Var.h, kw1Var.Da).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (kw1Var.getParentActivity() != null) {
                if (i == 15 && we2.p0(kw1Var.e)) {
                    if (kw1Var.s4 == 0 || (X1 = kw1Var.getMessagesController().X1(Long.valueOf(kw1Var.s4))) == null) {
                        return;
                    }
                    dk.q(kw1Var, -1, X1, kw1Var.e, true, new q11(this, X1, (byte) 17), kw1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = kw1Var.s8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26 && (i != 15 || kw1Var.h != null || (((user = kw1Var.f) == null || bkc.D(user) || bkc.z(kw1Var.f)) && ((chatFull = kw1Var.s8) == null || !chatFull.can_delete_channel)))) {
                    dk.r(kw1Var, i == 15, kw1Var.e, kw1Var.f, kw1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new qh(this, i, z2));
                    return;
                } else {
                    boolean z3 = z2;
                    dk.q(kw1Var, -1, kw1Var.f, kw1Var.e, z3, new zr1(this, z3), kw1Var.getResourceProvider());
                    return;
                }
            }
            return;
        }
        if (i == 17) {
            if (kw1Var.f == null || kw1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = kw1Var.a2;
            if (textView != null && textView.getTag() != null) {
                kw1Var.Tb(((Integer) kw1Var.a2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", kw1Var.f.id);
            bundle.putBoolean("addContact", true);
            kw1Var.presentFragment(new iw2(bundle));
            return;
        }
        if (i == 18) {
            kw1Var.Ic(false);
            return;
        }
        if (i == 24) {
            try {
                dy6 mediaDataController = kw1Var.getMediaDataController();
                long j9 = kw1Var.f.id;
                Pattern pattern = dy6.U1;
                mediaDataController.z0(j9, 0, null);
                return;
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!we2.N(kw1Var.e)) {
                kw1Var.getNotificationCenter().k(dv7.q3, Long.valueOf(kw1Var.l6));
                return;
            }
            tp0 tp0Var = new tp0(kw1Var.l6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = kw1Var.S1;
            tp0Var.U = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                tp0Var.getMessagesController().G0().b(tp0Var.S, tp0Var.U, new kp0(tp0Var, (byte) 0));
            }
            kw1Var.presentFragment(tp0Var);
            return;
        }
        if (i == 21) {
            int i14 = tj9.r1;
            int currentAccount = kw1Var.getCurrentAccount();
            Activity parentActivity = kw1Var.getParentActivity();
            long a = kw1Var.a();
            if (parentActivity != null) {
                tj9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i15 = 0; i15 < 2; i15++) {
                for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                    pa7 pa7Var3 = (pa7) sparseArrayArr[i15].valueAt(i16);
                    kw1Var.getMediaDataController().d(2, pa7Var3, pa7Var3.F0(), (int) (System.currentTimeMillis() / 1000), !kw1Var.r6);
                }
            }
            kw1Var.L5(false);
            return;
        }
        if (i == 23) {
            for (int i17 = 1; i17 >= 0; i17--) {
                if (pa7Var == null && sparseArrayArr3[i17].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                    }
                    pa7Var = (pa7) kw1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i17].clear();
                sparseArrayArr2[i17].clear();
                sparseArrayArr[i17].clear();
            }
            if (pa7Var == null || !pa7Var.D4()) {
                kw1Var.Dc(pa7Var, false);
            } else {
                kw1Var.v5 = pa7Var;
                kw1Var.Ta(dv7.t1);
            }
            kw1Var.B7();
            kw1Var.id(0, true);
            kw1Var.Id(false);
            return;
        }
        if (i == 64) {
            i3 = ((e) kw1Var).currentAccount;
            h99 c = i99.f(i3).c(kw1Var.d7());
            Activity parentActivity2 = kw1Var.getParentActivity();
            i4 = ((e) kw1Var).currentAccount;
            e99.h0(parentActivity2, i4, kw1Var.f4, c, kw1Var.getResourceProvider(), new y0(this, c, b3));
            return;
        }
        if (i == 14) {
            c8 c8Var = new c8(0, kw1Var.getResourceProvider(), this.a, true, true);
            c8Var.k(kh6.M0(2131753938, null), R.drawable.input_attach, null);
            c8Var.setOnClickListener(new u81(this, (byte) 9));
            t7 t7Var = kw1Var.j0;
            r6 r6Var = kw1Var.g0;
            r6Var.a();
            t7Var.U(c8Var, r6Var.m);
            return;
        }
        if (i == 30) {
            kw1Var.getSendMessagesHelper().q0(ofa.b("/help", kw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            kw1Var.getSendMessagesHelper().q0(ofa.b("/settings", kw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            kw1Var.Ba(kw1Var.i8() ? "" : null);
            return;
        }
        if (i == 62) {
            kw1Var.getMessagesController().l4.K(kw1Var.a(), false, true);
            if (kw1Var.getMessagesController().l4.L(kw1Var.a(), true)) {
                return;
            }
            kw1Var.Bd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (kw1Var.f == null || kw1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = kw1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = kw1Var.t8;
            ptc.m(user3, z4, userFull != null && userFull.video_calls_available, kw1Var.getParentActivity(), kw1Var.getMessagesController().Y1(kw1Var.f.id), kw1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            kw1Var.ac();
            return;
        }
        if (i == 60) {
            if (kw1Var.r4 != null) {
                f7c f7cVar2 = kw1Var.getMessagesController().j4;
                long j10 = kw1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = kw1Var.r4;
                int i19 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                f7cVar2.z(i19, j10, true);
                kw1Var.Cd();
                kw1Var.Qc(false);
                kw1Var.Bd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            f8c.M0(kw1Var);
            return;
        }
        if (i == 65) {
            bm.g(kw1Var.e4.link);
            m41.b0(LaunchActivity.Q()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: xr1
                public final /* synthetic */ as1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = r2;
                    as1 as1Var = this.b;
                    switch (b22) {
                        case 0:
                            as1Var.b.finishFragment();
                            break;
                        default:
                            kw1 kw1Var2 = as1Var.b;
                            Intent intent = new Intent(kw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", kw1Var2.e4.link);
                            kw1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (kw1Var.a0.B()) {
                kw1Var.Yb(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = kw1Var.getParentActivity();
            i2 = ((e) kw1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = kw1Var.e4;
            iwbVar = ((e) kw1Var).resourceProvider;
            w51.g0(parentActivity3, i2, tL_businessChatLink, iwbVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var.getResourceProvider(), kw1Var.getParentActivity());
            String M0 = kh6.M0(2131752681, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131752682, null);
            alertDialog$Builder.j(kh6.M0(2131745987, null), new cf1(this, (byte) 8));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            kw1Var.showDialog(deVar);
            TextView textView2 = (TextView) deVar.d(-1);
            if (textView2 != null) {
                lxb.X(textView2, nwb.q7, kw1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!kw1Var.k8() || kw1Var.C6() == null) {
                return;
            }
            bm.w1(kw1Var.m1);
            kw1Var.n0.requestLayout();
            z8c z8cVar2 = kw1Var.n0;
            z8cVar2.n();
            z8cVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            l6c f0 = l6c.f0(-kw1Var.l6, 0L);
            f0.E = kw1Var;
            kw1Var.presentFragment(f0);
        } else if (i == 888) {
            kw1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.d1;
            m41.b0(kw1Var).t("No rich message copied", null).j();
        }
    }
}
