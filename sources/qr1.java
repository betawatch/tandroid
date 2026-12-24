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
import org.telegram.tlgen.TLMethod_channels_toggleViewForumAsMessages;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qr1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ zv1 b;

    public qr1(zv1 zv1Var, Context context) {
        this.b = zv1Var;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d6
    public final void b(int i) {
        int i2;
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User Z1;
        int i3;
        k0c k0cVar;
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
        ldc ldcVar;
        zv1 zv1Var = this.b;
        SparseArray[] sparseArrayArr = zv1Var.r6;
        SparseArray[] sparseArrayArr2 = zv1Var.q6;
        SparseArray[] sparseArrayArr3 = zv1Var.p6;
        if (i != -2 && i != 75 && i != -1 && (ldcVar = zv1Var.o0) != null && ldcVar.y > 0.0f) {
            ldcVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (zv1Var.Hd.f) {
                zv1Var.Ia();
                return;
            }
            aVar = ((e) zv1Var).actionBar;
            if (aVar.C()) {
                zv1Var.K5(false);
                return;
            }
            if (zv1Var.h4 == 5 && (zv1Var.N6.isEmpty() || zv1Var.t4 == 0)) {
                zv1Var.vc();
                return;
            }
            if (zv1Var.h4 == 6 && zv1Var.b0.C()) {
                zv1Var.Zb(new Runnable(this) { // from class: nr1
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
                                zv1 zv1Var2 = qr1Var.b;
                                Intent intent = new Intent(zv1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", zv1Var2.f4.link);
                                zv1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (zv1Var.i5(true, true)) {
                    return;
                }
                zv1Var.finishFragment();
                return;
            }
        }
        byte b2 = 14;
        if (i == 59) {
            if (zv1Var.getUserConfig().e() == zv1Var.m6) {
                zv1Var.getMessagesController().e5(true);
                zv1Var.q1.e(false, true);
                return;
            }
            sbc sbcVar = zv1Var.getMessagesController().j4;
            long j3 = -zv1Var.m6;
            sbcVar.getClass();
            TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
            tLMethod_channels_toggleViewForumAsMessages.channel = sbcVar.getMessagesController().h1(j3);
            tLMethod_channels_toggleViewForumAsMessages.enabled = false;
            sbcVar.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new mca(sbcVar, b2));
            scc.N0(zv1Var);
            return;
        }
        fc7 fc7Var = null;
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
                    fc7 fc7Var2 = (fc7) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) zv1.X6(j4, fc7Var2, arrayList.size() != 1 && ((user2 = zv1Var.f) == null || !user2.self)));
                    j4 = fc7Var2.d1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                bm.g(spannableStringBuilder);
                zv1Var.h6();
                zv1Var.O3.j(58, 0L, null);
            }
            zv1Var.K5(false);
            return;
        }
        if (i == 12) {
            if (zv1Var.getParentActivity() != null) {
                zv1Var.S5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            zv1Var.pa(true);
            return;
        }
        if (i == 69) {
            zv1Var.Tb();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat != null) {
                zv1Var.presentFragment(zv1.fa(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = zv1Var.m6;
            if (bf2.p0(zv1Var.e)) {
                i9 = ((e) zv1Var).currentAccount;
                if (bf2.A(i9, zv1Var.e, 24)) {
                    j5 = zv1Var.t4;
                    j2 = zv1Var.m6;
                    long j6 = j5;
                    i8 = ((e) zv1Var).currentAccount;
                    a9b.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) zv1Var).currentAccount;
            a9b.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = zv1Var.m6;
            if (bf2.p0(zv1Var.e)) {
                i7 = ((e) zv1Var).currentAccount;
                if (bf2.A(i7, zv1Var.e, 24)) {
                    j7 = zv1Var.t4;
                    j = zv1Var.m6;
                    long j8 = j7;
                    i6 = ((e) zv1Var).currentAccount;
                    a9b.v(i6, false).z(j8, j, new jo1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) zv1Var).currentAccount;
            a9b.v(i6, false).z(j82, j, new jo1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (zv1Var.bc == null) {
                zv1Var.zc();
                return;
            } else {
                zv1Var.H7();
                return;
            }
        }
        byte b3 = 25;
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((fc7) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = zv1Var.y6 > 0;
            zv1Var.z7();
            zv1Var.ld(0, true);
            zv1Var.Ld(false);
            MediaController.d0(zv1Var.getParentActivity(), zv1Var.getAccountInstance(), arrayList2, new or1(b, this, z));
            return;
        }
        if (i == 13) {
            if (zv1Var.getParentActivity() != null) {
                zv1Var.showDialog(dk.S(zv1Var.getParentActivity(), zv1Var.h, zv1Var.Ia).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (zv1Var.getParentActivity() != null) {
                if (i == 15 && bf2.p0(zv1Var.e)) {
                    if (zv1Var.t4 == 0 || (Z1 = zv1Var.getMessagesController().Z1(Long.valueOf(zv1Var.t4))) == null) {
                        return;
                    }
                    dk.q(zv1Var, -1, Z1, zv1Var.e, true, new n11(this, Z1, (byte) 17), zv1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = zv1Var.u8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (zv1Var.h != null || (((user = zv1Var.f) == null || moc.D(user) || moc.z(zv1Var.f)) && ((chatFull = zv1Var.u8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    dk.r(zv1Var, i == i2, zv1Var.e, zv1Var.f, zv1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new qh(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                dk.q(zv1Var, -1, zv1Var.f, zv1Var.e, z3, new pr1(this, z3), zv1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (zv1Var.f == null || zv1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = zv1Var.b2;
            if (textView != null && textView.getTag() != null) {
                zv1Var.Ub(((Integer) zv1Var.b2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", zv1Var.f.id);
            bundle.putBoolean("addContact", true);
            zv1Var.presentFragment(new qw2(bundle));
            return;
        }
        if (i == 18) {
            zv1Var.Kc(false);
            return;
        }
        if (i == 24) {
            try {
                uz6 mediaDataController = zv1Var.getMediaDataController();
                long j9 = zv1Var.f.id;
                Pattern pattern = uz6.U1;
                mediaDataController.A0(j9, 0, null);
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!bf2.N(zv1Var.e)) {
                zv1Var.getNotificationCenter().k(xw7.t3, Long.valueOf(zv1Var.m6));
                return;
            }
            sp0 sp0Var = new sp0(zv1Var.m6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = zv1Var.T1;
            sp0Var.U = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                sp0Var.getMessagesController().G0().b(sp0Var.S, sp0Var.U, new jp0(sp0Var, (byte) 0));
            }
            zv1Var.presentFragment(sp0Var);
            return;
        }
        if (i == 21) {
            int i15 = mm9.r1;
            int currentAccount = zv1Var.getCurrentAccount();
            Activity parentActivity = zv1Var.getParentActivity();
            long a = zv1Var.a();
            if (parentActivity != null) {
                mm9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    fc7 fc7Var3 = (fc7) sparseArrayArr[i16].valueAt(i17);
                    zv1Var.getMediaDataController().d(2, fc7Var3, fc7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !zv1Var.s6);
                }
            }
            zv1Var.K5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (fc7Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    fc7Var = (fc7) zv1Var.H6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (fc7Var == null || !fc7Var.M4()) {
                zv1Var.Fc(fc7Var, false);
            } else {
                zv1Var.w5 = fc7Var;
                zv1Var.Sa(xw7.t1);
            }
            zv1Var.z7();
            zv1Var.ld(0, true);
            zv1Var.Ld(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) zv1Var).currentAccount;
            ac9 c = bc9.f(i4).c(zv1Var.c7());
            Activity parentActivity2 = zv1Var.getParentActivity();
            i5 = ((e) zv1Var).currentAccount;
            xb9.h0(parentActivity2, i5, zv1Var.g4, c, zv1Var.getResourceProvider(), new y0(this, c, b3));
            return;
        }
        if (i == 14) {
            c8 c8Var = new c8(0, zv1Var.getResourceProvider(), this.a, true, true);
            c8Var.k(wi6.M0(2131753938, null), R.drawable.input_attach, null);
            c8Var.setOnClickListener(new u81(this, (byte) 9));
            t7 t7Var = zv1Var.k0;
            r6 r6Var = zv1Var.h0;
            r6Var.a();
            t7Var.U(c8Var, r6Var.m);
            return;
        }
        if (i == 30) {
            zv1Var.getSendMessagesHelper().q0(nia.b("/help", zv1Var.m6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            zv1Var.getSendMessagesHelper().q0(nia.b("/settings", zv1Var.m6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            zv1Var.Aa(zv1Var.h8() ? "" : null);
            return;
        }
        if (i == 62) {
            zv1Var.getMessagesController().l4.K(zv1Var.a(), false, true);
            if (zv1Var.getMessagesController().l4.L(zv1Var.a(), true)) {
                return;
            }
            zv1Var.Ed(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (zv1Var.f == null || zv1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = zv1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = zv1Var.v8;
            syc.m(user3, z4, userFull != null && userFull.video_calls_available, zv1Var.getParentActivity(), zv1Var.getMessagesController().a2(zv1Var.f.id), zv1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            zv1Var.bc();
            return;
        }
        if (i == 60) {
            if (zv1Var.s4 != null) {
                sbc sbcVar2 = zv1Var.getMessagesController().j4;
                long j10 = zv1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = zv1Var.s4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                sbcVar2.A(i20, j10, true);
                zv1Var.Fd();
                zv1Var.Sc(false);
                zv1Var.Ed(true);
                return;
            }
            return;
        }
        if (i == 61) {
            scc.N0(zv1Var);
            return;
        }
        if (i == 65) {
            bm.g(zv1Var.f4.link);
            j41.b0(LaunchActivity.R()).k(false).j();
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
                            zv1 zv1Var2 = qr1Var.b;
                            Intent intent = new Intent(zv1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", zv1Var2.f4.link);
                            zv1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (zv1Var.b0.C()) {
                zv1Var.Zb(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = zv1Var.getParentActivity();
            i3 = ((e) zv1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = zv1Var.f4;
            k0cVar = ((e) zv1Var).resourceProvider;
            t51.g0(parentActivity3, i3, tL_businessChatLink, k0cVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
            String M0 = wi6.M0(2131752682, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131752683, null);
            alertDialog$Builder.j(wi6.M0(2131745913, null), new bf1(this, (byte) 7));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            zv1Var.showDialog(deVar);
            TextView textView2 = (TextView) deVar.d(-1);
            if (textView2 != null) {
                r1c.X(textView2, p0c.k7, zv1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!zv1Var.j8() || zv1Var.B6() == null) {
                return;
            }
            bm.x1(zv1Var.n1);
            zv1Var.o0.requestLayout();
            ldc ldcVar2 = zv1Var.o0;
            ldcVar2.n();
            ldcVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            yac f0 = yac.f0(-zv1Var.m6, 0L);
            f0.E = zv1Var;
            zv1Var.presentFragment(f0);
        } else if (i == 888) {
            zv1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.d1;
            j41.b0(zv1Var).t("No rich message copied", null).j();
        }
    }
}
