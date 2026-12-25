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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mt1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ wx1 b;

    public mt1(wx1 wx1Var, Context context) {
        this.b = wx1Var;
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
        z6c z6cVar;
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
        zjc zjcVar;
        wx1 wx1Var = this.b;
        SparseArray[] sparseArrayArr = wx1Var.u6;
        SparseArray[] sparseArrayArr2 = wx1Var.t6;
        SparseArray[] sparseArrayArr3 = wx1Var.s6;
        if (i != -2 && i != 75 && i != -1 && (zjcVar = wx1Var.r0) != null && zjcVar.y > 0.0f) {
            zjcVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (wx1Var.Md.f) {
                wx1Var.Ra();
                return;
            }
            aVar = ((e) wx1Var).actionBar;
            if (aVar.E()) {
                wx1Var.R5(false);
                return;
            }
            if (wx1Var.k4 == 5 && (wx1Var.Q6.isEmpty() || wx1Var.w4 == 0)) {
                wx1Var.Fc();
                return;
            }
            if (wx1Var.k4 == 6 && wx1Var.e0.D()) {
                wx1Var.jc(new Runnable(this) { // from class: jt1
                    public final /* synthetic */ mt1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        mt1 mt1Var = this.b;
                        switch (b3) {
                            case 0:
                                mt1Var.b.finishFragment();
                                break;
                            default:
                                wx1 wx1Var2 = mt1Var.b;
                                Intent intent = new Intent(wx1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", wx1Var2.i4.link);
                                wx1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (wx1Var.p5(true, true)) {
                    return;
                }
                wx1Var.finishFragment();
                return;
            }
        }
        byte b3 = 14;
        if (i == 59) {
            if (wx1Var.getUserConfig().e() == wx1Var.p6) {
                wx1Var.getMessagesController().h5(true);
                wx1Var.t1.e(false, true);
                return;
            }
            gic gicVar = wx1Var.getMessagesController().m4;
            long j3 = -wx1Var.p6;
            gicVar.getClass();
            TLMethod_channels_toggleViewForumAsMessages tLMethod_channels_toggleViewForumAsMessages = new TLMethod_channels_toggleViewForumAsMessages();
            tLMethod_channels_toggleViewForumAsMessages.channel = gicVar.getMessagesController().j1(j3);
            tLMethod_channels_toggleViewForumAsMessages.enabled = false;
            gicVar.getConnectionsManager().sendRequest(tLMethod_channels_toggleViewForumAsMessages, new aja(gicVar, b3));
            gjc.U0(wx1Var);
            return;
        }
        byte b4 = 10;
        qh7 qh7Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (wx1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    qh7 qh7Var2 = (qh7) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) wx1.f7(j4, qh7Var2, arrayList.size() != 1 && ((user2 = wx1Var.f) == null || !user2.self)));
                    j4 = qh7Var2.d1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                cn.g(spannableStringBuilder);
                wx1Var.o6();
                wx1Var.R3.j(58, 0L, null);
            }
            wx1Var.R5(false);
            return;
        }
        if (i == 12) {
            if (wx1Var.getParentActivity() != null) {
                wx1Var.Z5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            wx1Var.ya(true);
            return;
        }
        if (i == 69) {
            wx1Var.cc();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = wx1Var.e;
            if (chat != null) {
                wx1Var.presentFragment(wx1.oa(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = wx1Var.p6;
            if (fh2.p0(wx1Var.e)) {
                i9 = ((e) wx1Var).currentAccount;
                if (fh2.A(i9, wx1Var.e, 24)) {
                    j5 = wx1Var.w4;
                    j2 = wx1Var.p6;
                    long j6 = j5;
                    i8 = ((e) wx1Var).currentAccount;
                    zfb.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) wx1Var).currentAccount;
            zfb.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = wx1Var.p6;
            if (fh2.p0(wx1Var.e)) {
                i7 = ((e) wx1Var).currentAccount;
                if (fh2.A(i7, wx1Var.e, 24)) {
                    j7 = wx1Var.w4;
                    j = wx1Var.p6;
                    long j8 = j7;
                    i6 = ((e) wx1Var).currentAccount;
                    zfb.v(i6, false).z(j8, j, new eq1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) wx1Var).currentAccount;
            zfb.v(i6, false).z(j82, j, new eq1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (wx1Var.ec == null) {
                wx1Var.Jc();
                return;
            } else {
                wx1Var.P7();
                return;
            }
        }
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((qh7) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = wx1Var.B6 > 0;
            wx1Var.H7();
            wx1Var.vd(0, true);
            wx1Var.Vd(false);
            MediaController.d0(wx1Var.getParentActivity(), wx1Var.getAccountInstance(), arrayList2, new kt1(b, this, z));
            return;
        }
        if (i == 13) {
            if (wx1Var.getParentActivity() != null) {
                wx1Var.showDialog(el.S(wx1Var.getParentActivity(), wx1Var.h, wx1Var.Ma).a);
                return;
            }
            return;
        }
        byte b5 = 26;
        if (i == 15 || i == 16 || i == 26) {
            if (wx1Var.getParentActivity() != null) {
                if (i == 15 && fh2.p0(wx1Var.e)) {
                    if (wx1Var.w4 == 0 || (b2 = wx1Var.getMessagesController().b2(Long.valueOf(wx1Var.w4))) == null) {
                        return;
                    }
                    el.q(wx1Var, -1, b2, wx1Var.e, true, new e31(this, b2, (byte) 17), wx1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = wx1Var.x8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (wx1Var.h != null || (((user = wx1Var.f) == null || lvc.D(user) || lvc.z(wx1Var.f)) && ((chatFull = wx1Var.x8) == null || !chatFull.can_delete_channel))) ? 15 : 15;
                    }
                    el.r(wx1Var, i == i2, wx1Var.e, wx1Var.f, wx1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new ri(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                el.q(wx1Var, -1, wx1Var.f, wx1Var.e, z3, new lt1(this, z3), wx1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (wx1Var.f == null || wx1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = wx1Var.e2;
            if (textView != null && textView.getTag() != null) {
                wx1Var.dc(((Integer) wx1Var.e2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", wx1Var.f.id);
            bundle.putBoolean("addContact", true);
            wx1Var.presentFragment(new zy2(bundle));
            return;
        }
        if (i == 18) {
            wx1Var.Uc(false);
            return;
        }
        if (i == 24) {
            try {
                i57 mediaDataController = wx1Var.getMediaDataController();
                long j9 = wx1Var.f.id;
                Pattern pattern = i57.X1;
                mediaDataController.A0(j9, 0, null);
                return;
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!fh2.N(wx1Var.e)) {
                wx1Var.getNotificationCenter().k(v28.t3, Long.valueOf(wx1Var.p6));
                return;
            }
            jr0 jr0Var = new jr0(wx1Var.p6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = wx1Var.W1;
            jr0Var.X = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                jr0Var.getMessagesController().I0().b(jr0Var.V, jr0Var.X, new ar0(jr0Var, (byte) 0));
            }
            wx1Var.presentFragment(jr0Var);
            return;
        }
        if (i == 21) {
            int i15 = gs9.u1;
            int currentAccount = wx1Var.getCurrentAccount();
            Activity parentActivity = wx1Var.getParentActivity();
            long a = wx1Var.a();
            if (parentActivity != null) {
                gs9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    qh7 qh7Var3 = (qh7) sparseArrayArr[i16].valueAt(i17);
                    wx1Var.getMediaDataController().d(2, qh7Var3, qh7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !wx1Var.v6);
                }
            }
            wx1Var.R5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (qh7Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    qh7Var = (qh7) wx1Var.K6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (qh7Var == null || !qh7Var.O4()) {
                wx1Var.Pc(qh7Var, false);
            } else {
                wx1Var.z5 = qh7Var;
                wx1Var.bb(v28.t1);
            }
            wx1Var.H7();
            wx1Var.vd(0, true);
            wx1Var.Vd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) wx1Var).currentAccount;
            uh9 c = vh9.f(i4).c(wx1Var.k7());
            Activity parentActivity2 = wx1Var.getParentActivity();
            i5 = ((e) wx1Var).currentAccount;
            rh9.o0(parentActivity2, i5, wx1Var.j4, c, wx1Var.getResourceProvider(), new x0(this, c, b5));
            return;
        }
        if (i == 14) {
            c8 c8Var = new c8(0, wx1Var.getResourceProvider(), this.a, true, true);
            c8Var.k(uo6.M0(2131753906, null), R.drawable.input_attach, null);
            c8Var.setOnClickListener(new x91(this, b4));
            t7 t7Var = wx1Var.n0;
            r6 r6Var = wx1Var.k0;
            r6Var.a();
            t7Var.U(c8Var, r6Var.m);
            return;
        }
        if (i == 30) {
            wx1Var.getSendMessagesHelper().q0(cpa.b("/help", wx1Var.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            wx1Var.getSendMessagesHelper().q0(cpa.b("/settings", wx1Var.p6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            wx1Var.Ja(wx1Var.q8() ? "" : null);
            return;
        }
        if (i == 62) {
            wx1Var.getMessagesController().o4.K(wx1Var.a(), false, true);
            if (wx1Var.getMessagesController().o4.L(wx1Var.a(), true)) {
                return;
            }
            wx1Var.Od(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (wx1Var.f == null || wx1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = wx1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = wx1Var.y8;
            t6d.m(user3, z4, userFull != null && userFull.video_calls_available, wx1Var.getParentActivity(), wx1Var.getMessagesController().c2(wx1Var.f.id), wx1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            wx1Var.lc();
            return;
        }
        if (i == 60) {
            if (wx1Var.v4 != null) {
                gic gicVar2 = wx1Var.getMessagesController().m4;
                long j10 = wx1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = wx1Var.v4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                gicVar2.A(i20, j10, true);
                wx1Var.Pd();
                wx1Var.cd(false);
                wx1Var.Od(true);
                return;
            }
            return;
        }
        if (i == 61) {
            gjc.U0(wx1Var);
            return;
        }
        if (i == 65) {
            cn.g(wx1Var.i4.link);
            b61.b0(LaunchActivity.R()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: jt1
                public final /* synthetic */ mt1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = r2;
                    mt1 mt1Var = this.b;
                    switch (b32) {
                        case 0:
                            mt1Var.b.finishFragment();
                            break;
                        default:
                            wx1 wx1Var2 = mt1Var.b;
                            Intent intent = new Intent(wx1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", wx1Var2.i4.link);
                            wx1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (wx1Var.e0.D()) {
                wx1Var.jc(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = wx1Var.getParentActivity();
            i3 = ((e) wx1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = wx1Var.i4;
            z6cVar = ((e) wx1Var).resourceProvider;
            l71.n0(parentActivity3, i3, tL_businessChatLink, z6cVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var.getResourceProvider(), wx1Var.getParentActivity());
            String M0 = uo6.M0(2131752650, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131752651, null);
            alertDialog$Builder.j(uo6.M0(2131745885, null), new ye1(this, (byte) 9));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            wx1Var.showDialog(efVar);
            TextView textView2 = (TextView) efVar.d(-1);
            if (textView2 != null) {
                f8c.X(textView2, d7c.k7, wx1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!wx1Var.s8() || wx1Var.J6() == null) {
                return;
            }
            cn.x1(wx1Var.q1);
            wx1Var.r0.requestLayout();
            zjc zjcVar2 = wx1Var.r0;
            zjcVar2.n();
            zjcVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            mhc m0 = mhc.m0(-wx1Var.p6, 0L);
            m0.H = wx1Var;
            wx1Var.presentFragment(m0);
        } else if (i == 888) {
            wx1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.g1;
            b61.b0(wx1Var).t("No rich message copied", null).j();
        }
    }
}
