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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qs1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ zw1 b;

    public qs1(zw1 zw1Var, Context context) {
        this.b = zw1Var;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d6
    public final void b(int i) {
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        int i2;
        f6c f6cVar;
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
        fjc fjcVar;
        zw1 zw1Var = this.b;
        SparseArray[] sparseArrayArr = zw1Var.t6;
        SparseArray[] sparseArrayArr2 = zw1Var.s6;
        SparseArray[] sparseArrayArr3 = zw1Var.r6;
        if (i != -2 && i != 75 && i != -1 && (fjcVar = zw1Var.q0) != null && fjcVar.y > 0.0f) {
            fjcVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (zw1Var.Id.f) {
                zw1Var.Na();
                return;
            }
            aVar = ((e) zw1Var).actionBar;
            if (aVar.B()) {
                zw1Var.R5(false);
                return;
            }
            if (zw1Var.j4 == 5 && (zw1Var.P6.isEmpty() || zw1Var.v4 == 0)) {
                zw1Var.zc();
                return;
            }
            if (zw1Var.j4 == 6 && zw1Var.d0.B()) {
                zw1Var.ec(new Runnable(this) { // from class: ns1
                    public final /* synthetic */ qs1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        qs1 qs1Var = this.b;
                        switch (b2) {
                            case 0:
                                qs1Var.b.finishFragment();
                                break;
                            default:
                                zw1 zw1Var2 = qs1Var.b;
                                Intent intent = new Intent(zw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", zw1Var2.h4.link);
                                zw1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (zw1Var.p5(true, true)) {
                    return;
                }
                zw1Var.finishFragment();
                return;
            }
        }
        byte b2 = 16;
        if (i == 59) {
            if (zw1Var.getUserConfig().e() == zw1Var.o6) {
                zw1Var.getMessagesController().c5(true);
                zw1Var.s1.e(false, true);
                return;
            }
            khc khcVar = zw1Var.getMessagesController().m4;
            long j3 = -zw1Var.o6;
            khcVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = khcVar.getMessagesController().h1(j3);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            khcVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new u2a(khcVar, b2));
            lic.U0(zw1Var);
            return;
        }
        ug7 ug7Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i9 = 1; i9 >= 0; i9--) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                }
                if (zw1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ug7 ug7Var2 = (ug7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) zw1.e7(j4, ug7Var2, arrayList.size() != 1 && ((user2 = zw1Var.f) == null || !user2.self)));
                    j4 = ug7Var2.a1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                cm.g(spannableStringBuilder);
                zw1Var.o6();
                zw1Var.Q3.j(58, 0L, null);
            }
            zw1Var.R5(false);
            return;
        }
        if (i == 12) {
            if (zw1Var.getParentActivity() != null) {
                zw1Var.Z5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            zw1Var.ua(true);
            return;
        }
        if (i == 69) {
            zw1Var.Yb();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = zw1Var.e;
            if (chat != null) {
                zw1Var.presentFragment(zw1.ka(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = zw1Var.o6;
            if (dg2.p0(zw1Var.e)) {
                i8 = ((e) zw1Var).currentAccount;
                if (dg2.A(i8, zw1Var.e, 24)) {
                    j5 = zw1Var.v4;
                    j2 = zw1Var.o6;
                    long j6 = j5;
                    i7 = ((e) zw1Var).currentAccount;
                    afb.v(i7, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i7 = ((e) zw1Var).currentAccount;
            afb.v(i7, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = zw1Var.o6;
            if (dg2.p0(zw1Var.e)) {
                i6 = ((e) zw1Var).currentAccount;
                if (dg2.A(i6, zw1Var.e, 24)) {
                    j7 = zw1Var.v4;
                    j = zw1Var.o6;
                    long j8 = j7;
                    i5 = ((e) zw1Var).currentAccount;
                    afb.v(i5, false).z(j8, j, new ip1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i5 = ((e) zw1Var).currentAccount;
            afb.v(i5, false).z(j82, j, new ip1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (zw1Var.cc == null) {
                zw1Var.Dc();
                return;
            } else {
                zw1Var.N7();
                return;
            }
        }
        byte b3 = 25;
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i12 = 1; i12 >= 0; i12--) {
                for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                    arrayList2.add((ug7) sparseArrayArr3[i12].valueAt(i13));
                }
                sparseArrayArr3[i12].clear();
                sparseArrayArr2[i12].clear();
                sparseArrayArr[i12].clear();
            }
            boolean z = zw1Var.A6 > 0;
            zw1Var.F7();
            zw1Var.od(0, true);
            zw1Var.Od(false);
            MediaController.d0(zw1Var.getParentActivity(), zw1Var.getAccountInstance(), arrayList2, new os1(b, this, z));
            return;
        }
        if (i == 13) {
            if (zw1Var.getParentActivity() != null) {
                zw1Var.showDialog(ek.S(zw1Var.getParentActivity(), zw1Var.h, zw1Var.Ka).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (zw1Var.getParentActivity() != null) {
                if (i == 15 && dg2.p0(zw1Var.e)) {
                    if (zw1Var.v4 == 0 || (X1 = zw1Var.getMessagesController().X1(Long.valueOf(zw1Var.v4))) == null) {
                        return;
                    }
                    ek.q(zw1Var, -1, X1, zw1Var.e, true, new g21(this, X1, (byte) 17), zw1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = zw1Var.v8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26 && (i != 15 || zw1Var.h != null || (((user = zw1Var.f) == null || muc.D(user) || muc.z(zw1Var.f)) && ((chatFull = zw1Var.v8) == null || !chatFull.can_delete_channel)))) {
                    ek.r(zw1Var, i == 15, zw1Var.e, zw1Var.f, zw1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new rh(this, i, z2));
                    return;
                } else {
                    boolean z3 = z2;
                    ek.q(zw1Var, -1, zw1Var.f, zw1Var.e, z3, new ps1(this, z3), zw1Var.getResourceProvider());
                    return;
                }
            }
            return;
        }
        if (i == 17) {
            if (zw1Var.f == null || zw1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = zw1Var.d2;
            if (textView != null && textView.getTag() != null) {
                zw1Var.Zb(((Integer) zw1Var.d2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", zw1Var.f.id);
            bundle.putBoolean("addContact", true);
            zw1Var.presentFragment(new yx2(bundle));
            return;
        }
        if (i == 18) {
            zw1Var.Nc(false);
            return;
        }
        if (i == 24) {
            try {
                l47 mediaDataController = zw1Var.getMediaDataController();
                long j9 = zw1Var.f.id;
                Pattern pattern = l47.X1;
                mediaDataController.z0(j9, 0, null);
                return;
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!dg2.N(zw1Var.e)) {
                zw1Var.getNotificationCenter().k(v18.q3, Long.valueOf(zw1Var.o6));
                return;
            }
            kq0 kq0Var = new kq0(zw1Var.o6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = zw1Var.V1;
            kq0Var.X = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                kq0Var.getMessagesController().G0().b(kq0Var.V, kq0Var.X, new bq0(kq0Var, (byte) 0));
            }
            zw1Var.presentFragment(kq0Var);
            return;
        }
        if (i == 21) {
            int i14 = or9.u1;
            int currentAccount = zw1Var.getCurrentAccount();
            Activity parentActivity = zw1Var.getParentActivity();
            long a = zw1Var.a();
            if (parentActivity != null) {
                or9.x0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i15 = 0; i15 < 2; i15++) {
                for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                    ug7 ug7Var3 = (ug7) sparseArrayArr[i15].valueAt(i16);
                    zw1Var.getMediaDataController().d(2, ug7Var3, ug7Var3.F0(), (int) (System.currentTimeMillis() / 1000), !zw1Var.u6);
                }
            }
            zw1Var.R5(false);
            return;
        }
        if (i == 23) {
            for (int i17 = 1; i17 >= 0; i17--) {
                if (ug7Var == null && sparseArrayArr3[i17].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                    }
                    ug7Var = (ug7) zw1Var.J6[i17].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i17].clear();
                sparseArrayArr2[i17].clear();
                sparseArrayArr[i17].clear();
            }
            if (ug7Var == null || !ug7Var.H4()) {
                zw1Var.Ic(ug7Var, false);
            } else {
                zw1Var.y5 = ug7Var;
                zw1Var.Xa(v18.t1);
            }
            zw1Var.F7();
            zw1Var.od(0, true);
            zw1Var.Od(false);
            return;
        }
        if (i == 64) {
            i3 = ((e) zw1Var).currentAccount;
            ah9 c = bh9.f(i3).c(zw1Var.j7());
            Activity parentActivity2 = zw1Var.getParentActivity();
            i4 = ((e) zw1Var).currentAccount;
            xg9.o0(parentActivity2, i4, zw1Var.i4, c, zw1Var.getResourceProvider(), new x0(this, c, b3));
            return;
        }
        if (i == 14) {
            c8 c8Var = new c8(0, zw1Var.getResourceProvider(), this.a, true, true);
            c8Var.k(on6.M0(2131753938, null), R.drawable.input_attach, null);
            c8Var.setOnClickListener(new o91(this, (byte) 9));
            t7 t7Var = zw1Var.m0;
            r6 r6Var = zw1Var.j0;
            r6Var.a();
            t7Var.U(c8Var, r6Var.m);
            return;
        }
        if (i == 30) {
            zw1Var.getSendMessagesHelper().q0(loa.b("/help", zw1Var.o6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            zw1Var.getSendMessagesHelper().q0(loa.b("/settings", zw1Var.o6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            zw1Var.Fa(zw1Var.m8() ? "" : null);
            return;
        }
        if (i == 62) {
            zw1Var.getMessagesController().o4.K(zw1Var.a(), false, true);
            if (zw1Var.getMessagesController().o4.L(zw1Var.a(), true)) {
                return;
            }
            zw1Var.Hd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (zw1Var.f == null || zw1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = zw1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = zw1Var.w8;
            u5d.m(user3, z4, userFull != null && userFull.video_calls_available, zw1Var.getParentActivity(), zw1Var.getMessagesController().Y1(zw1Var.f.id), zw1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            zw1Var.gc();
            return;
        }
        if (i == 60) {
            if (zw1Var.u4 != null) {
                khc khcVar2 = zw1Var.getMessagesController().m4;
                long j10 = zw1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = zw1Var.u4;
                int i19 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                khcVar2.z(i19, j10, true);
                zw1Var.Id();
                zw1Var.Vc(false);
                zw1Var.Hd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            lic.U0(zw1Var);
            return;
        }
        if (i == 65) {
            cm.g(zw1Var.h4.link);
            d51.b0(LaunchActivity.Q()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: ns1
                public final /* synthetic */ qs1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = r2;
                    qs1 qs1Var = this.b;
                    switch (b22) {
                        case 0:
                            qs1Var.b.finishFragment();
                            break;
                        default:
                            zw1 zw1Var2 = qs1Var.b;
                            Intent intent = new Intent(zw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", zw1Var2.h4.link);
                            zw1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (zw1Var.d0.B()) {
                zw1Var.ec(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = zw1Var.getParentActivity();
            i2 = ((e) zw1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = zw1Var.h4;
            f6cVar = ((e) zw1Var).resourceProvider;
            n61.n0(parentActivity3, i2, tL_businessChatLink, f6cVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var.getResourceProvider(), zw1Var.getParentActivity());
            String M0 = on6.M0(2131752682, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131752683, null);
            alertDialog$Builder.j(on6.M0(2131745927, null), new wf1(this, (byte) 7));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            zw1Var.showDialog(eeVar);
            TextView textView2 = (TextView) eeVar.d(-1);
            if (textView2 != null) {
                m7c.X(textView2, j6c.k7, zw1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!zw1Var.o8() || zw1Var.I6() == null) {
                return;
            }
            cm.w1(zw1Var.p1);
            zw1Var.q0.requestLayout();
            fjc fjcVar2 = zw1Var.q0;
            fjcVar2.n();
            fjcVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            qgc m0 = qgc.m0(-zw1Var.o6, 0L);
            m0.H = zw1Var;
            zw1Var.presentFragment(m0);
        } else if (i == 888) {
            zw1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.g1;
            d51.b0(zw1Var).t("No rich message copied", null).j();
        }
    }
}
