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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class or1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ zv1 b;

    public or1(zv1 zv1Var, Context context) {
        this.b = zv1Var;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User Y1;
        int i3;
        wqb wqbVar;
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
        o3c o3cVar;
        zv1 zv1Var = this.b;
        SparseArray[] sparseArrayArr = zv1Var.q6;
        SparseArray[] sparseArrayArr2 = zv1Var.p6;
        SparseArray[] sparseArrayArr3 = zv1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (o3cVar = zv1Var.n0) != null && o3cVar.y > 0.0f) {
            o3cVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (zv1Var.vd.f) {
                zv1Var.Ka();
                return;
            }
            aVar = ((e) zv1Var).actionBar;
            if (aVar.z()) {
                zv1Var.L5(false);
                return;
            }
            if (zv1Var.g4 == 5 && (zv1Var.M6.isEmpty() || zv1Var.s4 == 0)) {
                zv1Var.uc();
                return;
            }
            if (zv1Var.g4 == 6 && zv1Var.a0.A()) {
                zv1Var.Yb(new Runnable(this) { // from class: lr1
                    public final /* synthetic */ or1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        or1 or1Var = this.b;
                        switch (b2) {
                            case 0:
                                or1Var.b.finishFragment();
                                break;
                            default:
                                zv1 zv1Var2 = or1Var.b;
                                Intent intent = new Intent(zv1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", zv1Var2.e4.link);
                                zv1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (zv1Var.j5(true, true)) {
                    return;
                }
                zv1Var.finishFragment();
                return;
            }
        }
        byte b2 = 15;
        if (i == 59) {
            if (zv1Var.getUserConfig().e() == zv1Var.l6) {
                zv1Var.getMessagesController().c5(true);
                zv1Var.p1.e(false, true);
                return;
            }
            s1c s1cVar = zv1Var.getMessagesController().h4;
            long j3 = -zv1Var.l6;
            s1cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = s1cVar.getMessagesController().i1(j3);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            s1cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new qs9(s1cVar, b2));
            u2c.M0(zv1Var);
            return;
        }
        s67 s67Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (zv1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    s67 s67Var2 = (s67) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) zv1.Y6(j4, s67Var2, arrayList.size() != 1 && ((user2 = zv1Var.f) == null || !user2.self)));
                    j4 = s67Var2.Z0();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                hm.g(spannableStringBuilder);
                zv1Var.i6();
                zv1Var.N3.j(58, 0L, null);
            }
            zv1Var.L5(false);
            return;
        }
        if (i == 12) {
            if (zv1Var.getParentActivity() != null) {
                zv1Var.T5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            zv1Var.ra(true);
            return;
        }
        if (i == 69) {
            zv1Var.Rb();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat != null) {
                zv1Var.presentFragment(zv1.ha(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = zv1Var.l6;
            if (de2.p0(zv1Var.e)) {
                i9 = ((e) zv1Var).currentAccount;
                if (de2.A(i9, zv1Var.e, 24)) {
                    j5 = zv1Var.s4;
                    j2 = zv1Var.l6;
                    long j6 = j5;
                    i8 = ((e) zv1Var).currentAccount;
                    e0b.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) zv1Var).currentAccount;
            e0b.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = zv1Var.l6;
            if (de2.p0(zv1Var.e)) {
                i7 = ((e) zv1Var).currentAccount;
                if (de2.A(i7, zv1Var.e, 24)) {
                    j7 = zv1Var.s4;
                    j = zv1Var.l6;
                    long j8 = j7;
                    i6 = ((e) zv1Var).currentAccount;
                    e0b.v(i6, false).z(j8, j, new sn1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) zv1Var).currentAccount;
            e0b.v(i6, false).z(j82, j, new sn1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (zv1Var.Nb == null) {
                zv1Var.yc();
                return;
            } else {
                zv1Var.K7();
                return;
            }
        }
        byte b3 = 25;
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((s67) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = zv1Var.x6 > 0;
            zv1Var.C7();
            zv1Var.hd(0, true);
            zv1Var.Hd(false);
            MediaController.i0(zv1Var.getParentActivity(), zv1Var.getAccountInstance(), arrayList2, new mr1(b, this, z));
            return;
        }
        if (i == 13) {
            if (zv1Var.getParentActivity() != null) {
                zv1Var.showDialog(jk.S(zv1Var.getParentActivity(), zv1Var.h, zv1Var.Ca).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (zv1Var.getParentActivity() != null) {
                if (i == 15 && de2.p0(zv1Var.e)) {
                    if (zv1Var.s4 == 0 || (Y1 = zv1Var.getMessagesController().Y1(Long.valueOf(zv1Var.s4))) == null) {
                        return;
                    }
                    jk.q(zv1Var, -1, Y1, zv1Var.e, true, new h11(this, Y1, (byte) 17), zv1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = zv1Var.r8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (zv1Var.h != null || (((user = zv1Var.f) == null || nec.D(user) || nec.z(zv1Var.f)) && ((chatFull = zv1Var.r8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    jk.r(zv1Var, i == i2, zv1Var.e, zv1Var.f, zv1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new wh(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                jk.q(zv1Var, -1, zv1Var.f, zv1Var.e, z3, new nr1(this, z3), zv1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (zv1Var.f == null || zv1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = zv1Var.a2;
            if (textView != null && textView.getTag() != null) {
                zv1Var.Sb(((Integer) zv1Var.a2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", zv1Var.f.id);
            bundle.putBoolean("addContact", true);
            zv1Var.presentFragment(new hv2(bundle));
            return;
        }
        if (i == 18) {
            zv1Var.Ic(false);
            return;
        }
        if (i == 24) {
            try {
                iu6 mediaDataController = zv1Var.getMediaDataController();
                long j9 = zv1Var.f.id;
                Pattern pattern = iu6.U1;
                mediaDataController.z0(j9, 0, null);
                return;
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!de2.N(zv1Var.e)) {
                zv1Var.getNotificationCenter().k(op7.o3, Long.valueOf(zv1Var.l6));
                return;
            }
            lp0 lp0Var = new lp0(zv1Var.l6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = zv1Var.S1;
            lp0Var.U = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                lp0Var.getMessagesController().H0().b(lp0Var.S, lp0Var.U, new cp0(lp0Var, (byte) 0));
            }
            zv1Var.presentFragment(lp0Var);
            return;
        }
        if (i == 21) {
            int i15 = he9.v1;
            int currentAccount = zv1Var.getCurrentAccount();
            Activity parentActivity = zv1Var.getParentActivity();
            long a = zv1Var.a();
            if (parentActivity != null) {
                he9.E0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    s67 s67Var3 = (s67) sparseArrayArr[i16].valueAt(i17);
                    zv1Var.getMediaDataController().d(2, s67Var3, s67Var3.F0(), (int) (System.currentTimeMillis() / 1000), !zv1Var.r6);
                }
            }
            zv1Var.L5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (s67Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    s67Var = (s67) zv1Var.G6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (s67Var == null || !s67Var.C4()) {
                zv1Var.Dc(s67Var, false);
            } else {
                zv1Var.v5 = s67Var;
                zv1Var.Ua(op7.t1);
            }
            zv1Var.C7();
            zv1Var.hd(0, true);
            zv1Var.Hd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) zv1Var).currentAccount;
            p39 c = q39.f(i4).c(zv1Var.e7());
            Activity parentActivity2 = zv1Var.getParentActivity();
            i5 = ((e) zv1Var).currentAccount;
            m39.h0(parentActivity2, i5, zv1Var.f4, c, zv1Var.getResourceProvider(), new y0(this, c, b3));
            return;
        }
        if (i == 14) {
            a8 a8Var = new a8(0, zv1Var.getResourceProvider(), this.a, true, true);
            a8Var.j(nd6.M0(2131753914, null), R.drawable.input_attach, null);
            a8Var.setOnClickListener(new l81(this, (byte) 9));
            r7 r7Var = zv1Var.j0;
            q6 q6Var = zv1Var.g0;
            q6Var.a();
            r7Var.U(a8Var, q6Var.m);
            return;
        }
        if (i == 30) {
            zv1Var.getSendMessagesHelper().q0(haa.b("/help", zv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            zv1Var.getSendMessagesHelper().q0(haa.b("/settings", zv1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            zv1Var.Ca(zv1Var.j8() ? "" : null);
            return;
        }
        if (i == 62) {
            zv1Var.getMessagesController().j4.J(zv1Var.a(), false, true);
            if (zv1Var.getMessagesController().j4.K(zv1Var.a(), true)) {
                return;
            }
            zv1Var.Ad(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (zv1Var.f == null || zv1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = zv1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = zv1Var.s8;
            aoc.m(user3, z4, userFull != null && userFull.video_calls_available, zv1Var.getParentActivity(), zv1Var.getMessagesController().Z1(zv1Var.f.id), zv1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            zv1Var.ac();
            return;
        }
        if (i == 60) {
            if (zv1Var.r4 != null) {
                s1c s1cVar2 = zv1Var.getMessagesController().h4;
                long j10 = zv1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = zv1Var.r4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                s1cVar2.z(i20, j10, true);
                zv1Var.Bd();
                zv1Var.Qc(false);
                zv1Var.Ad(true);
                return;
            }
            return;
        }
        if (i == 61) {
            u2c.M0(zv1Var);
            return;
        }
        if (i == 65) {
            hm.g(zv1Var.e4.link);
            d41.b0(LaunchActivity.Q()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: lr1
                public final /* synthetic */ or1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = r2;
                    or1 or1Var = this.b;
                    switch (b22) {
                        case 0:
                            or1Var.b.finishFragment();
                            break;
                        default:
                            zv1 zv1Var2 = or1Var.b;
                            Intent intent = new Intent(zv1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", zv1Var2.e4.link);
                            zv1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (zv1Var.a0.A()) {
                zv1Var.Yb(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = zv1Var.getParentActivity();
            i3 = ((e) zv1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = zv1Var.e4;
            wqbVar = ((e) zv1Var).resourceProvider;
            n51.g0(parentActivity3, i3, tL_businessChatLink, wqbVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
            String M0 = nd6.M0(2131752656, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131752657, null);
            alertDialog$Builder.j(nd6.M0(2131746016, null), new yc1(this, (byte) 10));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            zv1Var.showDialog(ieVar);
            TextView textView2 = (TextView) ieVar.c(-1);
            if (textView2 != null) {
                asb.X(textView2, brb.q7, zv1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!zv1Var.l8() || zv1Var.C6() == null) {
                return;
            }
            hm.t1(zv1Var.m1);
            zv1Var.n0.requestLayout();
            o3c o3cVar2 = zv1Var.n0;
            o3cVar2.n();
            o3cVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            y0c f0 = y0c.f0(-zv1Var.l6, 0L);
            f0.E = zv1Var;
            zv1Var.presentFragment(f0);
        } else if (i == 888) {
            zv1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.d1;
            d41.b0(zv1Var).t("No rich message copied", null).j();
        }
    }
}
